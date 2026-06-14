package com.helpshift.notification;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import android.media.AudioAttributes;
import android.net.Uri;
import android.util.Log;
import androidx.annotation.RequiresApi;
import androidx.core.app.NotificationCompat;
import com.helpshift.AndroidOSUtil;
import com.helpshift.activities.HSDebugActivity;
import com.helpshift.activities.HSMainActivity;
import com.helpshift.core.HSContext;
import com.helpshift.log.HSLogger;
import com.helpshift.proactive.HSProactiveParsingException;
import com.helpshift.proactive.InAppViewUtil;
import com.helpshift.proactive.ProactiveActions;
import com.helpshift.proactive.ProactiveAnalyticsUtil;
import com.helpshift.proactive.ProactiveNotificationParser;
import com.helpshift.util.ApplicationUtil;
import com.helpshift.util.JsonUtils;
import com.helpshift.util.Utils;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.HashSet;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;
import q4.b0;
import q4.z;

/* JADX INFO: loaded from: classes7.dex */
public class m implements a, s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f31098a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final o4.a f31099b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final r4.c f31100c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private WeakReference f31101d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final e4.e f31102e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private r f31103f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private a4.e f31104g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private f4.a f31105h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final com.helpshift.proactive.a f31106i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final com.helpshift.user.s f31107j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f31108k = false;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private AtomicBoolean f31109l = new AtomicBoolean(false);

    public m(Context context, o4.a aVar, com.helpshift.user.s sVar, r4.c cVar, e4.e eVar, com.helpshift.proactive.a aVar2) {
        this.f31098a = context;
        this.f31099b = aVar;
        this.f31100c = cVar;
        this.f31102e = eVar;
        this.f31106i = aVar2;
        this.f31107j = sVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void A(final HSContext hSContext, final z zVar, final Map map, final boolean z10) {
        this.f31102e.runOnUIThread(new Runnable() { // from class: com.helpshift.notification.l
            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                this.f31093a.z(hSContext, zVar, map, z10);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void B(boolean z10, final z zVar, final HSContext hSContext, final boolean z11, final Map map) {
        long j10 = z10 ? zVar.f81832p : 0L;
        HSLogger.d("notifMngr", "Adding a delay of " + j10 + " seconds before showing in-app notification");
        Utils.executeWithDelay(new Runnable() { // from class: com.helpshift.notification.j
            @Override // java.lang.Runnable
            public final void run() {
                this.f31082a.A(hSContext, zVar, map, z11);
            }
        }, j10 * 1000);
    }

    private boolean C(Map map, String str, String str2, long j10) throws JSONException {
        boolean z10 = Boolean.parseBoolean((String) map.get("shouldVerifyUser"));
        JSONObject jSONObject = new JSONObject(this.f31099b.decodeZlib((String) map.get("userInfo")));
        boolean zMatchUserForNotification = Utils.matchUserForNotification(this.f31107j.getCurrentUser(), this.f31099b, jSONObject.optString("appProfileId", ""), jSONObject.optString("uid", ""), jSONObject.optString("email", ""));
        if (!zMatchUserForNotification) {
            HSLogger.d("notifMngr", " User mismatch for proactive notification. Logged in user and push notification user are different.");
            this.f31104g.addEventToStorage(j10, "p_um", ProactiveAnalyticsUtil.getCommonEventData(str, str2, j10));
        }
        if (!z10 || zMatchUserForNotification) {
            return true;
        }
        HSLogger.e("notifMngr", "Logged in user and push notification user are different. Skipping proactive notification.");
        return false;
    }

    private void D(String str, Class cls) {
        NotificationCompat.Builder builderCreateNotification = HSNotification.createNotification(this.f31098a, this.f31099b, m(this.f31098a, this.f31100c.getNotificationChannelId(), "In-app Support", "", this.f31100c.getNotificationSoundId()), str, this.f31100c.getNotificationIcon(), this.f31100c.getNotificationLargeIcon(), this.f31100c.getNotificationSoundId(), cls);
        if (builderCreateNotification != null) {
            Notification notificationBuild = builderCreateNotification.build();
            HSLogger.d("notifMngr", "Notification built, trying to post now.");
            ApplicationUtil.showNotification(this.f31098a, notificationBuild, cls.getName());
        }
    }

    private void E(final z zVar) {
        this.f31102e.runOnUIThread(new Runnable() { // from class: com.helpshift.notification.f
            @Override // java.lang.Runnable
            public final void run() {
                this.f31069a.x(zVar);
            }
        });
    }

    private void F(JSONObject jSONObject) {
        HSContext hSContext = HSContext.getInstance();
        z inAppNotification = ProactiveNotificationParser.parseInAppNotification(this.f31100c, jSONObject);
        if (!hSContext.isAppInBackground()) {
            G(inAppNotification, false, true);
            return;
        }
        boolean z10 = inAppNotification.f81838v;
        HSLogger.d("notifMngr", "App is in background, is fallback push enabled? - " + z10);
        if (z10) {
            HSLogger.d("notifMngr", "Showing fallback push notification");
            E(inAppNotification);
        }
    }

    private synchronized void G(final z zVar, final boolean z10, final boolean z11) {
        try {
            if (this.f31109l.get()) {
                HSLogger.d("notifMngr", "In app notification already in progress");
                return;
            }
            if (this.f31108k) {
                HSLogger.d("notifMngr", "Not showing in-app notification since it's not allowed");
                return;
            }
            final HSContext hSContext = HSContext.getInstance();
            if (!zVar.isExpired() || this.f31104g == null) {
                this.f31109l.compareAndSet(false, true);
                HashSet hashSet = new HashSet();
                InAppViewUtil.parseProactiveDataAndGetURLs(zVar.f81823g, hashSet);
                this.f31103f.queueDownloads(hashSet, new t4.h() { // from class: com.helpshift.notification.h
                    @Override // t4.h
                    public final void update(Object obj) {
                        this.f31076a.B(z10, zVar, hSContext, z11, (Map) obj);
                    }
                });
                return;
            }
            HSLogger.d("notifMngr", "In-App notification is expired, id " + Utils.getMaskedString(zVar.f81817a));
            ProactiveAnalyticsUtil.sendInAppEventToAnalytics(this.f31104g, "p_iex", System.currentTimeMillis(), ProactiveAnalyticsUtil.getCommonEventData(zVar));
            ApplicationUtil.cancelNotification(this.f31098a, zVar.f81817a);
            this.f31100c.storeInAppNotificationData("");
            this.f31100c.storeLastProactiveNotificationData("");
        } catch (Exception e10) {
            throw new HSProactiveParsingException(e10.getMessage(), zVar, e10);
        }
    }

    private void k(Context context, String str) {
        NotificationManager notificationManager = ApplicationUtil.getNotificationManager(context);
        if (notificationManager == null || notificationManager.getNotificationChannel(str) == null) {
            return;
        }
        notificationManager.deleteNotificationChannel(str);
    }

    private void l(Context context, String str, String str2, int i10) {
        NotificationManager notificationManager = ApplicationUtil.getNotificationManager(context);
        if (notificationManager == null) {
            return;
        }
        Uri notificationSoundUri = HSNotification.getNotificationSoundUri(context, i10);
        NotificationChannel notificationChannel = notificationManager.getNotificationChannel(str);
        if (notificationChannel != null) {
            if (notificationSoundUri != null) {
                notificationChannel.setSound(notificationSoundUri, new AudioAttributes.Builder().build());
                return;
            }
            return;
        }
        NotificationChannel notificationChannelA = androidx.browser.trusted.f.a(str, str, 3);
        notificationChannelA.setDescription(str2);
        notificationChannelA.enableVibration(true);
        notificationChannelA.enableLights(true);
        if (notificationSoundUri != null) {
            notificationChannelA.setSound(notificationSoundUri, new AudioAttributes.Builder().build());
        }
        notificationManager.createNotificationChannel(notificationChannelA);
    }

    private String m(Context context, String str, String str2, String str3, int i10) {
        if (AndroidOSUtil.currentOSAPILevel() < 26) {
            return "";
        }
        if (Utils.isEmpty(str)) {
            l(context, str2, str3, i10);
            return str2;
        }
        k(context, str2);
        return str;
    }

    private String n(b0 b0Var) {
        return (b0Var.f81761h.f81801b != ProactiveActions.DEEPLINK || ProactiveNotificationParser.hasSupportAction(b0Var.f81762i)) ? m(this.f31098a, b0Var.f81766m, "Proactive Support", "Get notifications that guide you to Help Center or Chat for quick help", b0Var.f81765l) : m(this.f31098a, b0Var.f81767n, "Proactive Engage", "Get notifications that take you to app features or personalized offers", b0Var.f81765l);
    }

    private JSONObject o(String str, String str2, String str3, long j10) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("notificationId", str);
        jSONObject.put("analyticsId", str2);
        jSONObject.put("expiry", str3);
        jSONObject.put("deliveryTime", j10);
        return jSONObject;
    }

    private void p(final String str, boolean z10) {
        HSContext hSContext = HSContext.getInstance();
        if (hSContext.isSdkOpen()) {
            this.f31102e.runOnUIThread(new Runnable() { // from class: com.helpshift.notification.d
                @Override // java.lang.Runnable
                public final void run() {
                    this.f31066a.s();
                }
            });
        } else {
            if (hSContext.isWebchatUIOpen()) {
                return;
            }
            if (z10 || this.f31100c.getEnableInAppNotification()) {
                this.f31102e.runOnUIThread(new Runnable() { // from class: com.helpshift.notification.e
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f31067a.t(str);
                    }
                });
            }
        }
    }

    private void q(final String str, JSONObject jSONObject, final String str2, String str3, long j10) throws JSONException {
        final b0 pushNotification = ProactiveNotificationParser.parsePushNotification(jSONObject, this.f31099b, this.f31100c, str2, str3, j10);
        final String strN = n(pushNotification);
        if (ApplicationUtil.isNotificationAllowed(this.f31098a)) {
            HashSet hashSet = new HashSet();
            hashSet.add(pushNotification.f81760g);
            this.f31103f.queueDownloads(hashSet, new t4.h() { // from class: com.helpshift.notification.g
                @Override // t4.h
                public final void update(Object obj) {
                    this.f31071a.v(str, strN, pushNotification, str2, (Map) obj);
                }
            });
        } else {
            this.f31104g.addEventToStorage(j10, "p_nna", ProactiveAnalyticsUtil.getCommonEventData(pushNotification.f81754a, pushNotification.f81755b, pushNotification.f81756c));
            HSLogger.e("notifMngr", "Not showing proactive push notification as notification permission is not allowed");
        }
    }

    private void r(Map map) throws JSONException {
        String str;
        Exception exc;
        String str2;
        String str3;
        String str4;
        String str5 = "";
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            String strDecodeZlib = this.f31099b.decodeZlib((String) map.get("proactiveData"));
            if (JsonUtils.isValidJsonString(strDecodeZlib)) {
                String str6 = (String) map.get("id");
                try {
                    str4 = (String) map.get("analyticsId");
                } catch (Exception e10) {
                    e = e10;
                }
                try {
                    Object obj = (String) map.get("fallbackTitle");
                    Object obj2 = (String) map.get("fallbackText");
                    Object objValueOf = Boolean.valueOf((String) map.get("defaultNotificationEnabled"));
                    String str7 = (String) Utils.getOrDefault(map, "expiry", String.valueOf(jCurrentTimeMillis + 172800000));
                    HSLogger.d("notifMngr", "Preparing to show pro-active notification received from API. id " + Utils.getMaskedString(str6));
                    str = "notifMngr";
                    try {
                        if (!C(map, str6, str4, jCurrentTimeMillis)) {
                            return;
                        }
                        this.f31100c.storeLastProactiveNotificationData(o(str6, str4, str7, jCurrentTimeMillis).toString());
                        String strEncodeBase64 = this.f31099b.encodeBase64(JsonUtils.mapToJsonString(map));
                        JSONObject jSONObject = new JSONObject(strDecodeZlib);
                        String str8 = (String) map.get("subType");
                        if ("push".equalsIgnoreCase(str8)) {
                            try {
                                q(strEncodeBase64, jSONObject, str6, str4, jCurrentTimeMillis);
                                return;
                            } catch (Exception e11) {
                                exc = e11;
                                str2 = str4;
                                str5 = str6;
                            }
                        } else {
                            if (!"inapp".equalsIgnoreCase(str8)) {
                                return;
                            }
                            JSONObject jSONObject2 = new JSONObject();
                            str3 = str6;
                            try {
                                jSONObject2.put("notificationId", str3);
                                str5 = str4;
                                try {
                                    jSONObject2.put("analyticsId", str5);
                                    jSONObject2.put("deliveryTime", jCurrentTimeMillis);
                                    jSONObject2.put("fallbackText", obj2);
                                    jSONObject2.put("fallbackTitle", obj);
                                    jSONObject2.put("defaultNotificationEnabled", objValueOf);
                                    jSONObject2.put("encodedNotificationPayload", strEncodeBase64);
                                    jSONObject2.put("expiry", str7);
                                    jSONObject2.put("inAppData", jSONObject);
                                    this.f31100c.storeInAppNotificationData(jSONObject2.toString());
                                    F(jSONObject2);
                                    return;
                                } catch (Exception e12) {
                                    e = e12;
                                }
                            } catch (Exception e13) {
                                e = e13;
                                str5 = str4;
                            }
                        }
                    } catch (Exception e14) {
                        e = e14;
                        str5 = str4;
                        str3 = str6;
                    }
                } catch (Exception e15) {
                    e = e15;
                    str5 = str4;
                    str3 = str6;
                    str = "notifMngr";
                }
                exc = e;
                str2 = str5;
                str5 = str3;
            } else {
                try {
                    HSLogger.e("notifMngr", "Invalid json for proactive data! + \n" + strDecodeZlib);
                    handleExceptionInProactiveHandling("", "", jCurrentTimeMillis);
                    return;
                } catch (Exception e16) {
                    exc = e16;
                    str2 = "";
                    str = "notifMngr";
                }
            }
        } catch (Exception e17) {
            str = "notifMngr";
            exc = e17;
            str2 = "";
        }
        handleExceptionInProactiveHandling(str5, str2, jCurrentTimeMillis);
        HSLogger.e(str, "Error handling proactive JSON payload. id " + Utils.getMaskedString(str5), exc);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void s() {
        t tVar;
        WeakReference weakReference = this.f31101d;
        if (weakReference == null || (tVar = (t) weakReference.get()) == null) {
            return;
        }
        tVar.onNotificationReceived();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void t(String str) {
        D(str, HSMainActivity.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void u(String str, String str2, b0 b0Var, Map map, String str3) {
        ApplicationUtil.showNotification(this.f31098a, HSNotification.createProactiveNotification(this.f31098a, str, str2, b0Var, (File) map.get(b0Var.f81760g)).build(), str3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void v(final String str, final String str2, final b0 b0Var, final String str3, final Map map) {
        this.f31102e.runOnUIThread(new Runnable() { // from class: com.helpshift.notification.k
            @Override // java.lang.Runnable
            public final void run() {
                this.f31087a.u(str, str2, b0Var, map, str3);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void w() {
        D("Helpshift Debugger: Tap to share debug logs", HSDebugActivity.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void x(z zVar) {
        ApplicationUtil.showNotification(this.f31098a, HSNotification.createProactiveFallbackNotification(this.f31098a, this.f31099b, zVar, m(this.f31098a, zVar.f81837u, "Proactive Support", "Get notifications that guide you to Help Center or Chat for quick help", zVar.f81836t)).build(), zVar.f81817a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void y() {
        this.f31109l.set(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void z(HSContext hSContext, z zVar, Map map, boolean z10) throws JSONException {
        try {
            if (hSContext.isAppInBackground()) {
                this.f31109l.set(false);
                HSLogger.d("notifMngr", "Not showing in-app notification, app is in background");
            } else if (!this.f31099b.isOnline()) {
                this.f31109l.set(false);
                HSLogger.d("notifMngr", "Not showing in-app notification, internet is not connected");
            } else if (!hSContext.isWebchatUIOpen()) {
                this.f31106i.showInAppNotification(this.f31104g, this.f31105h, zVar, map, z10, new q4.c() { // from class: com.helpshift.notification.c
                    @Override // q4.c
                    public final void inAppViewed() {
                        this.f31065a.y();
                    }
                });
            } else {
                this.f31109l.set(false);
                HSLogger.d("notifMngr", "Not showing in-app notification, webchat is already open");
            }
        } catch (Exception unused) {
            handleExceptionInProactiveHandling(zVar.f81817a, zVar.f81818b, zVar.f81830n);
        }
    }

    @Override // com.helpshift.notification.a, com.helpshift.notification.s
    public void cancelNotifications() {
        ApplicationUtil.cancelNotification(this.f31098a);
    }

    public void handleExceptionInProactiveHandling(String str, String str2, long j10) throws JSONException {
        this.f31100c.storeInAppNotificationData("");
        this.f31100c.storeLastProactiveNotificationData("");
        this.f31109l.set(false);
        ProactiveAnalyticsUtil.sendInAppEventToAnalytics(this.f31104g, "p_irf", System.currentTimeMillis(), ProactiveAnalyticsUtil.getCommonEventData(str, str2, j10));
    }

    @Override // com.helpshift.notification.a
    @RequiresApi(api = 21)
    public void handlePush(Map<String, String> map, boolean z10) throws JSONException {
        String str = map.get("type");
        if (Utils.isEmpty(str)) {
            str = "issue_message";
        }
        if ("issue_message".equalsIgnoreCase(str)) {
            HSContext.getInstance().getUserManager().updatePushUnreadCountBy(1);
            p(map.get("alert"), z10);
        } else if ("proactive".equalsIgnoreCase(str)) {
            r(map);
        }
    }

    @Override // com.helpshift.notification.a
    public void setAnalyticsEventDM(a4.e eVar) {
        this.f31104g = eVar;
    }

    @Override // com.helpshift.notification.a
    public void setConfigManager(f4.a aVar) {
        this.f31105h = aVar;
    }

    @Override // com.helpshift.notification.a
    public void setNotificationChannelId(String str) {
        this.f31100c.setNotificationChannelId(str);
    }

    @Override // com.helpshift.notification.a
    public void setNotificationIcon(int i10) {
        this.f31100c.setNotificationIcon(i10);
    }

    @Override // com.helpshift.notification.a
    public void setNotificationLargeIcon(int i10) {
        this.f31100c.setNotificationLargeIcon(i10);
    }

    @Override // com.helpshift.notification.a
    public void setNotificationReceivedCallback(t tVar) {
        this.f31101d = new WeakReference(tVar);
    }

    @Override // com.helpshift.notification.a
    public void setNotificationSoundId(int i10) {
        this.f31100c.setNotificationSoundId(i10);
    }

    @Override // com.helpshift.notification.a
    public void setResourceCacheManager(r rVar) {
        this.f31103f = rVar;
    }

    @Override // com.helpshift.notification.a
    @RequiresApi(api = 21)
    public void setShouldPauseInAppNotification(boolean z10) throws JSONException {
        this.f31108k = z10;
        if (z10) {
            return;
        }
        showProactiveInAppNotificationIfPresent(false);
    }

    @Override // com.helpshift.notification.a
    public void showDebugLogNotification() {
        Log.d("notifMngr", "Posting debug notification");
        this.f31102e.runOnUIThread(new Runnable() { // from class: com.helpshift.notification.i
            @Override // java.lang.Runnable
            public final void run() {
                this.f31081a.w();
            }
        });
    }

    @Override // com.helpshift.notification.a
    public void showIssueMessageNotification(String str, boolean z10) {
        p(str, z10);
    }

    @Override // com.helpshift.notification.a
    @RequiresApi(api = 21)
    public void showProactiveInAppNotificationIfPresent(boolean z10) throws JSONException {
        String inAppNotificationData = this.f31100c.getInAppNotificationData();
        if (Utils.isEmpty(inAppNotificationData)) {
            HSLogger.d("notifMngr", "No in-notification present in storage ");
            return;
        }
        if (!JsonUtils.isValidJsonString(inAppNotificationData)) {
            HSLogger.e("notifMngr", "Not showing in-app notification from storage, Invalid data");
            return;
        }
        try {
            z inAppNotification = ProactiveNotificationParser.parseInAppNotification(this.f31100c, new JSONObject(inAppNotificationData));
            HSLogger.d("notifMngr", "Preparing to show stored in-app notification, id " + Utils.getMaskedString(inAppNotification.f81817a));
            G(inAppNotification, z10, false);
        } catch (HSProactiveParsingException e10) {
            handleExceptionInProactiveHandling(e10.notificationId, e10.analyticsId, e10.deliveryTime);
            HSLogger.e("notifMngr", "Error in handling stored in-app notification ", e10);
        } catch (Exception e11) {
            handleExceptionInProactiveHandling("", "", 0L);
            HSLogger.e("notifMngr", "Error in showing stored in-app notification ", e11);
        }
    }
}
