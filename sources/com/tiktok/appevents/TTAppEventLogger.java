package com.tiktok.appevents;

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.ProcessLifecycleOwner;
import com.tiktok.TikTokBusinessSdk;
import com.tiktok.appevents.TTAppEvent;
import com.tiktok.appevents.edp.EDPConfig;
import com.tiktok.appevents.edp.TTEDPEventTrack;
import com.tiktok.unity.TTUnityBridge;
import com.tiktok.util.SystemInfoUtil;
import com.tiktok.util.TTConst$AutoEvents;
import com.tiktok.util.TTHandlerUtil;
import com.tiktok.util.TTUtil;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public class TTAppEventLogger {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    static final String f53594m = "com.tiktok.appevents.TTAppEventLogger";

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static int f53595n = 0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    static int f53596o = 0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static boolean f53597p = true;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static boolean f53598q = true;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    static ScheduledExecutorService f53599r = Executors.newSingleThreadScheduledExecutor(new x());

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    static ScheduledExecutorService f53600s = Executors.newSingleThreadScheduledExecutor(new x());

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    static boolean f53601t = true;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final TTLifecycleListener f53602u = new TTLifecycleListener();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f53603a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final boolean f53604b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final List f53605c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    Lifecycle f53607e;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final v f53612j;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    int f53608f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    ScheduledFuture f53609g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    ScheduledFuture f53610h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Runnable f53611i = new Runnable() { // from class: com.tiktok.appevents.o
        @Override // java.lang.Runnable
        public final void run() {
            this.f53805a.z();
        }
    };

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    Handler f53613k = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private Runnable f53614l = new a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    v5.b f53606d = new v5.b(f53594m, TikTokBusinessSdk.getLogLevel());

    public enum FlushReason {
        THRESHOLD,
        TIMER,
        START_UP,
        FORCE_FLUSH,
        IDENTIFY,
        LOGOUT
    }

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                TTAppEventLogger.this.w();
                if (!TTActivityLifecycleCallbacksListener.isBackground() && TikTokBusinessSdk.isGlobalConfigFetched().booleanValue() && TikTokBusinessSdk.isSystemActivated()) {
                    TikTokBusinessSdk.getAppEventLogger().monitorMetric("session_activity", TTUtil.getMetaWithTS(Long.valueOf(System.currentTimeMillis())), null);
                }
            } catch (Throwable unused) {
            }
        }
    }

    class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ TTActivityLifecycleCallbacksListener f53623a;

        b(TTActivityLifecycleCallbacksListener tTActivityLifecycleCallbacksListener) {
            this.f53623a = tTActivityLifecycleCallbacksListener;
        }

        @Override // java.lang.Runnable
        public void run() {
            TTAppEventLogger.this.f53607e.addObserver(this.f53623a);
        }
    }

    class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f53625a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ JSONObject f53626b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ TTAppEvent.TTAppEventType f53627c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ String f53628e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ String f53629f;

        c(boolean z10, JSONObject jSONObject, TTAppEvent.TTAppEventType tTAppEventType, String str, String str2) {
            this.f53625a = z10;
            this.f53626b = jSONObject;
            this.f53627c = tTAppEventType;
            this.f53628e = str;
            this.f53629f = str2;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (this.f53625a) {
                    this.f53626b.put("track_source", "edp");
                }
                TTAppEvent tTAppEvent = new TTAppEvent(this.f53627c, this.f53628e, this.f53626b.toString(), this.f53629f, TikTokBusinessSdk.getTTAppIds());
                tTAppEvent.setScreenShot();
                TTAppEventLogger.this.o(tTAppEvent, null, null, null, null, this.f53625a);
            } catch (Throwable unused) {
            }
        }
    }

    public TTAppEventLogger(boolean z10, List<TTConst$AutoEvents> list, int i10, boolean z11) {
        this.f53604b = z10;
        this.f53605c = list;
        f53595n = i10;
        this.f53603a = i10;
        this.f53607e = ProcessLifecycleOwner.get().getLifecycle();
        if (z11) {
            f53601t = false;
        }
        TTActivityLifecycleCallbacksListener tTActivityLifecycleCallbacksListener = new TTActivityLifecycleCallbacksListener(this);
        try {
            if (Looper.myLooper() == Looper.getMainLooper()) {
                this.f53607e.addObserver(tTActivityLifecycleCallbacksListener);
            } else {
                new Handler(Looper.getMainLooper()).post(new b(tTActivityLifecycleCallbacksListener));
            }
            TikTokBusinessSdk.getApplicationContext().registerActivityLifecycleCallbacks(f53602u);
        } catch (Throwable unused) {
        }
        this.f53612j = new v(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void B(List list) {
        if (list.isEmpty()) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            TTPurchaseInfo tTPurchaseInfo = (TTPurchaseInfo) it.next();
            JSONObject jSONObjectB = w.b(tTPurchaseInfo);
            if (jSONObjectB != null) {
                track("Purchase", jSONObjectB, tTPurchaseInfo.getEventId());
            }
        }
    }

    private void C(Runnable runnable, Throwable th) {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            runnable.run();
        } else {
            this.f53606d.error(th, "Runnable execute error", new Object[0]);
        }
    }

    private void I(TTAppEvent.TTAppEventType tTAppEventType, String str, JSONObject jSONObject, String str2, boolean z10) {
        if (!TikTokBusinessSdk.isSystemActivated() || TextUtils.isEmpty(TikTokBusinessSdk.getAppId())) {
            return;
        }
        try {
            if ("enhanced_data_postback".equals(jSONObject.optString("monitor_type", ""))) {
                TTEDPEventTrack.trackUnityEvent(str, jSONObject);
                return;
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        JSONObject jSONObject2 = jSONObject;
        if (TikTokBusinessSdk.isEnableDebugMode().booleanValue()) {
            this.f53613k.post(new c(z10, jSONObject2, tTAppEventType, str, str2));
        } else {
            o(null, tTAppEventType, str, jSONObject2, str2, z10);
        }
    }

    public static List<TTAppEvent> getSuccessfulEvents() {
        return TTRequest.getSuccessfullySentRequests();
    }

    private void m() {
        this.f53612j.trackOnAppOpenEvents();
        G();
        v(FlushReason.START_UP);
        TTEDPEventTrack.trackFirstAppLaunch();
    }

    private void n(Runnable runnable, int i10) {
        try {
            f53599r.schedule(runnable, i10, TimeUnit.SECONDS);
        } catch (Throwable th) {
            C(runnable, th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void o(final TTAppEvent tTAppEvent, final TTAppEvent.TTAppEventType tTAppEventType, final String str, final JSONObject jSONObject, final String str2, final boolean z10) {
        addToQ(new Runnable() { // from class: com.tiktok.appevents.c
            @Override // java.lang.Runnable
            public final void run() {
                this.f53708a.s(tTAppEvent, z10, jSONObject, tTAppEventType, str, str2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void p() {
        TTAppEventsQueue.clearAll();
        TTEdpAppEventsQueue.clearAll();
        TTAppEventStorage.clearAll();
    }

    private void q(int i10, boolean z10) {
        try {
            if (this.f53609g == null) {
                this.f53609g = f53599r.scheduleAtFixedRate(this.f53611i, z10 ? 0L : i10, i10, TimeUnit.SECONDS);
            }
            if (this.f53610h == null) {
                boolean z11 = TikTokBusinessSdk.f53544c;
            }
        } catch (Throwable unused) {
            TikTokBusinessSdk.setSdkGlobalSwitch(Boolean.FALSE);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void s(TTAppEvent tTAppEvent, boolean z10, JSONObject jSONObject, TTAppEvent.TTAppEventType tTAppEventType, String str, String str2) {
        if (tTAppEvent == null) {
            if (z10) {
                try {
                    jSONObject.put("track_source", "edp");
                } catch (Throwable unused) {
                    return;
                }
            }
            tTAppEvent = new TTAppEvent(tTAppEventType, str, jSONObject.toString(), str2, TikTokBusinessSdk.getTTAppIds());
        }
        if (z10) {
            TTEdpAppEventsQueue.addEvent(tTAppEvent);
        } else {
            TTAppEventsQueue.addEvent(tTAppEvent);
        }
        if (TTAppEventsQueue.size() + TTEdpAppEventsQueue.size() > 100) {
            v(FlushReason.THRESHOLD);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void t(TikTokBusinessSdk.d dVar) {
        try {
            JSONObject jSONObject = new JSONObject(TTRequest.fetchDeferredDeeplinkWithCompletion());
            int iOptInt = jSONObject.optInt("code");
            String strOptString = jSONObject.optJSONObject("data").optString("ddl");
            if (iOptInt != 0 || TextUtils.isEmpty(strOptString)) {
                dVar.a("", new com.tiktok.appevents.a(iOptInt, jSONObject.optString("message", "")));
            } else {
                dVar.a(strOptString, null);
            }
        } catch (Throwable unused) {
            dVar.a("", new com.tiktok.appevents.a(-2, "HTTP error"));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void u() {
        JSONObject businessSDKConfig;
        try {
            try {
                this.f53606d.info("Fetching global config....", new Object[0]);
                businessSDKConfig = TTRequest.getBusinessSDKConfig();
            } catch (JSONException e10) {
                e10.printStackTrace();
                this.f53606d.warn("Errors happened during initGlobalConfig because the structure of api result is not correct", new Object[0]);
                if (!TikTokBusinessSdk.isSystemActivated() || TikTokBusinessSdk.f53544c) {
                    return;
                }
            } catch (Exception e11) {
                this.f53606d.warn("Errors occurred during initGlobalConfig because of " + e11.getMessage(), new Object[0]);
                e11.printStackTrace();
                if (!TikTokBusinessSdk.isSystemActivated() || TikTokBusinessSdk.f53544c) {
                    return;
                }
            }
            if (businessSDKConfig == null) {
                this.f53606d.info("Opt out of initGlobalConfig because global config is null, api returns error", new Object[0]);
                if (!TikTokBusinessSdk.isSystemActivated() || TikTokBusinessSdk.f53544c) {
                    return;
                }
                TikTokBusinessSdk.f53544c = true;
                m();
                return;
            }
            JSONObject jSONObject = (JSONObject) businessSDKConfig.get("business_sdk_config");
            boolean z10 = jSONObject.getBoolean("enable_sdk");
            Boolean boolValueOf = Boolean.valueOf(z10);
            String string = jSONObject.getString("available_version");
            String string2 = jSONObject.getString("domain");
            boolean zOptBoolean = jSONObject.optBoolean("enable_debug_mode", false);
            TikTokBusinessSdk.setSdkGlobalSwitch(boolValueOf);
            this.f53606d.debug("enable_sdk=" + boolValueOf, new Object[0]);
            if (!z10) {
                this.f53606d.info("Clear all events and stop timers because global switch is not turned on", new Object[0]);
                p();
            }
            if (zOptBoolean) {
                TikTokBusinessSdk.enableDebugMode();
            } else {
                TikTokBusinessSdk.disableDebugMode();
            }
            TikTokBusinessSdk.setApiAvailableVersion(string);
            TikTokBusinessSdk.setApiTrackDomain(string2);
            this.f53606d.debug("available_version=" + string, new Object[0]);
            TikTokBusinessSdk.setGlobalConfigFetched();
            f53597p = jSONObject.optBoolean("auto_track_Retention_enable");
            f53598q = jSONObject.optBoolean("auto_track_Payment_enable");
            TTUnityBridge.setConfigCallback(businessSDKConfig);
            EDPConfig.optConfig(jSONObject.optJSONObject("enhanced_data_postback_native_config"));
            if (!TikTokBusinessSdk.isSystemActivated() || TikTokBusinessSdk.f53544c) {
                return;
            }
            TikTokBusinessSdk.f53544c = true;
            m();
        } catch (Throwable th) {
            if (TikTokBusinessSdk.isSystemActivated() && !TikTokBusinessSdk.f53544c) {
                TikTokBusinessSdk.f53544c = true;
                m();
            }
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void x(TikTokBusinessSdk.i iVar, AtomicBoolean atomicBoolean) {
        try {
            if (!TextUtils.isEmpty(TikTokBusinessSdk.getTTAppId()) && !TextUtils.isEmpty(TikTokBusinessSdk.getAppId())) {
                atomicBoolean.set(true);
                if (iVar != null) {
                    iVar.success();
                }
            } else if (iVar != null) {
                iVar.fail(-2, "Invalid appId or tiktokAppId");
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void y(String str, JSONObject jSONObject, JSONObject jSONObject2) {
        JSONObject jSONObject3 = new JSONObject();
        try {
            jSONObject3 = TTRequestBuilder.getHealthMonitorBase();
        } catch (Exception unused) {
        }
        JSONObject jSONObject4 = new JSONObject();
        try {
            jSONObject4.put("type", "metric");
            jSONObject4.put("name", str);
            if (jSONObject != null) {
                jSONObject4.put("meta", jSONObject);
            }
            if (jSONObject2 != null) {
                jSONObject4.put("extra", jSONObject2);
            }
            jSONObject3.put("monitor", jSONObject4);
        } catch (Exception unused2) {
        }
        TTCrashHandler.retryLater(jSONObject3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void z() {
        v(FlushReason.TIMER);
    }

    void D() {
        addToQ(new Runnable() { // from class: com.tiktok.appevents.t
            @Override // java.lang.Runnable
            public final void run() {
                TTAppEventStorage.persist(null);
            }
        });
    }

    void E() {
        addToQ(new Runnable() { // from class: com.tiktok.appevents.s
            @Override // java.lang.Runnable
            public final void run() {
                TTCrashHandler.persistToFile();
            }
        });
    }

    void F() {
        int i10 = f53595n;
        if (i10 != 0) {
            q(i10, true);
        }
    }

    void G() {
        int i10 = f53595n;
        if (i10 != 0) {
            q(i10, false);
        }
    }

    void H() {
        try {
            ScheduledFuture scheduledFuture = this.f53609g;
            if (scheduledFuture != null) {
                scheduledFuture.cancel(false);
                this.f53609g = null;
            }
            ScheduledFuture scheduledFuture2 = this.f53610h;
            if (scheduledFuture2 != null) {
                scheduledFuture2.cancel(false);
                this.f53610h = null;
            }
        } catch (Throwable th) {
            this.f53606d.error(th, "stop scheduler exception", new Object[0]);
        }
    }

    public void addToQ(Runnable runnable) {
        try {
            f53599r.execute(runnable);
        } catch (Throwable th) {
            C(runnable, th);
        }
    }

    public void clearAll() {
        addToQ(new Runnable() { // from class: com.tiktok.appevents.n
            @Override // java.lang.Runnable
            public final void run() {
                this.f53804a.p();
            }
        });
    }

    public void closeHeart() {
        TTHandlerUtil.getInstance().removeCallbacks(this.f53614l);
    }

    public void destroy() {
        TTAppEventsQueue.clearAll();
        TTEdpAppEventsQueue.clearAll();
        H();
    }

    public void fetchDeferredDeeplinkWithCompletion(final TikTokBusinessSdk.d dVar) {
        addToQ(new Runnable(dVar) { // from class: com.tiktok.appevents.k
            @Override // java.lang.Runnable
            public final void run() {
                TTAppEventLogger.t(null);
            }
        });
    }

    public void fetchGlobalConfig(int i10) {
        n(new Runnable() { // from class: com.tiktok.appevents.q
            @Override // java.lang.Runnable
            public final void run() {
                this.f53809a.u();
            }
        }, i10);
    }

    public void flushWithReason(final FlushReason flushReason) {
        this.f53606d.debug(flushReason.name() + " triggered flush", new Object[0]);
        addToQ(new Runnable() { // from class: com.tiktok.appevents.r
            @Override // java.lang.Runnable
            public final void run() {
                this.f53810a.v(flushReason);
            }
        });
    }

    public void forceFlush() {
        flushWithReason(FlushReason.FORCE_FLUSH);
    }

    public boolean identify(String str, @Nullable String str2, @Nullable String str3, @Nullable String str4) {
        TTUserInfo tTUserInfo = TTUserInfo.f53671c;
        if (tTUserInfo.isIdentified()) {
            this.f53606d.warn("SDK is already identified, if you want to switch to anotheruser account, plz call TiktokBusinessSDK.logout() first and then identify", new Object[0]);
            return false;
        }
        tTUserInfo.setIdentified();
        if (!TextUtils.isEmpty(str)) {
            tTUserInfo.setExternalId(str);
        }
        if (!TextUtils.isEmpty(str2)) {
            tTUserInfo.setExternalUserName(str2);
        }
        if (!TextUtils.isEmpty(str3)) {
            tTUserInfo.setPhoneNumber(str3);
        }
        if (!TextUtils.isEmpty(str4)) {
            tTUserInfo.setEmail(str4);
        }
        I(TTAppEvent.TTAppEventType.identify, null, null, null, false);
        flushWithReason(FlushReason.IDENTIFY);
        return true;
    }

    public void initConfig(long j10, final TikTokBusinessSdk.i iVar, final AtomicBoolean atomicBoolean) {
        addToQ(new Runnable() { // from class: com.tiktok.appevents.u
            @Override // java.lang.Runnable
            public final void run() {
                this.f53812a.w();
            }
        });
        addToQ(new Runnable() { // from class: com.tiktok.appevents.d
            @Override // java.lang.Runnable
            public final void run() {
                SystemInfoUtil.initAppSessionId();
            }
        });
        addToQ(new Runnable() { // from class: com.tiktok.appevents.e
            @Override // java.lang.Runnable
            public final void run() {
                SystemInfoUtil.initInstallReferrer();
            }
        });
        addToQ(new Runnable() { // from class: com.tiktok.appevents.f
            @Override // java.lang.Runnable
            public final void run() {
                SystemInfoUtil.updateSensigInfo();
            }
        });
        addToQ(new Runnable() { // from class: com.tiktok.appevents.g
            @Override // java.lang.Runnable
            public final void run() {
                SystemInfoUtil.initUserAgent();
            }
        });
        addToQ(new Runnable() { // from class: com.tiktok.appevents.h
            @Override // java.lang.Runnable
            public final void run() {
                TTAppEventsQueue.clearAll();
            }
        });
        addToQ(new Runnable() { // from class: com.tiktok.appevents.i
            @Override // java.lang.Runnable
            public final void run() {
                TTEdpAppEventsQueue.clearAll();
            }
        });
        addToQ(new Runnable(iVar, atomicBoolean) { // from class: com.tiktok.appevents.j

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ AtomicBoolean f53801a;

            {
                this.f53801a = atomicBoolean;
            }

            @Override // java.lang.Runnable
            public final void run() {
                TTAppEventLogger.x(null, this.f53801a);
            }
        });
        fetchGlobalConfig(0);
        monitorMetric("init_start", TTUtil.getMetaWithTS(Long.valueOf(j10)), null);
    }

    public void logout() {
        TTUserInfo.reset(TikTokBusinessSdk.getApplicationContext(), true);
        flushWithReason(FlushReason.LOGOUT);
    }

    public void monitorMetric(@NonNull final String str, @Nullable final JSONObject jSONObject, @Nullable final JSONObject jSONObject2) {
        if (f53601t) {
            addToQ(new Runnable() { // from class: com.tiktok.appevents.p
                @Override // java.lang.Runnable
                public final void run() {
                    TTAppEventLogger.y(str, jSONObject, jSONObject2);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00d1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void v(com.tiktok.appevents.TTAppEventLogger.FlushReason r10) {
        /*
            Method dump skipped, instruction units count: 266
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tiktok.appevents.TTAppEventLogger.v(com.tiktok.appevents.TTAppEventLogger$FlushReason):void");
    }

    /* JADX INFO: renamed from: startHeart, reason: merged with bridge method [inline-methods] */
    public void w() {
        TTHandlerUtil.getInstance().removeCallbacks(this.f53614l);
        TTHandlerUtil.getInstance().postDelayed(this.f53614l, 60000L);
    }

    public void track(String str, @Nullable JSONObject jSONObject) {
        I(TTAppEvent.TTAppEventType.track, str, jSONObject, null, false);
    }

    public void trackEdp(String str, @Nullable JSONObject jSONObject, String str2) {
        I(TTAppEvent.TTAppEventType.track, str, jSONObject, str2, true);
    }

    public void trackPurchase(final List<TTPurchaseInfo> list) {
        if (TikTokBusinessSdk.isSystemActivated()) {
            addToQ(new Runnable() { // from class: com.tiktok.appevents.m
                @Override // java.lang.Runnable
                public final void run() {
                    this.f53802a.B(list);
                }
            });
        } else {
            this.f53606d.info("Global switch is off, ignore track purchase", new Object[0]);
        }
    }

    public void track(String str, @Nullable JSONObject jSONObject, String str2) {
        I(TTAppEvent.TTAppEventType.track, str, jSONObject, str2, false);
    }
}
