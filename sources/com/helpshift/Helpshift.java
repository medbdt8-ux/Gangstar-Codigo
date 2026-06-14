package com.helpshift;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.net.Uri;
import android.os.Looper;
import android.util.Base64;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.helpshift.Helpshift;
import com.helpshift.core.HSContext;
import com.helpshift.exception.HSUncaughtExceptionHandler;
import com.helpshift.internal.HelpshiftAPIInternalHandler;
import com.helpshift.lifecycle.HSAppLifeCycleController;
import com.helpshift.log.HSLogger;
import com.helpshift.log.HSPreInstallLogger;
import com.helpshift.log.LogCollector;
import com.helpshift.log.b;
import com.helpshift.proactive.ProactiveConfigMerge;
import com.helpshift.util.ApplicationUtil;
import com.helpshift.util.HSTimer;
import com.helpshift.util.JsonUtils;
import com.helpshift.util.SchemaUtil;
import com.helpshift.util.SdkURLs;
import com.helpshift.util.Utils;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executors;
import k4.c;
import org.json.JSONObject;
import q4.x;
import q4.y;
import r4.e;
import y3.a0;
import y3.z;

/* JADX INFO: loaded from: classes7.dex */
public class Helpshift {
    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void A(HSContext hSContext) {
        hSContext.getConfigManager().clearBreadCrumbs();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void B(String str, HSContext hSContext) {
        try {
            Uri uri = Uri.parse(str);
            if (!"helpshift.com".equals(uri.getHost())) {
                HSLogger.e("Helpshift", "Incorrect host for proactive link, skipping!");
                return;
            }
            JSONObject jSONObject = new JSONObject(new String(Base64.decode(uri.getQueryParameter("payload"), 0)));
            String strOptString = jSONObject.optString("action");
            if (Utils.isEmpty(strOptString)) {
                HSLogger.e("Helpshift", "No action found in proactive link, skipping!");
                return;
            }
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("chatConfig");
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("meta");
            JSONObject jSONObject2 = new JSONObject();
            if (!"chat".equals(strOptString)) {
                jSONObject2 = jSONObject.optJSONObject("hcConfig");
            }
            Map<String, Object> proactiveLocalConfig = HelpshiftAPIInternalHandler.getProactiveLocalConfig(null);
            V(proactiveLocalConfig);
            JSONObject jSONObject3 = new JSONObject(proactiveLocalConfig);
            boolean zIsEmpty = JsonUtils.isEmpty(jSONObjectOptJSONObject);
            HSLogger.d("Helpshift", "Is proactive config empty? " + zIsEmpty);
            if (!zIsEmpty) {
                jSONObject3 = ProactiveConfigMerge.mergeProactiveConfig(jSONObject3, jSONObjectOptJSONObject);
            }
            if (!JsonUtils.isEmpty(jSONObjectOptJSONObject2)) {
                jSONObject3.put("outboundSupportMeta", jSONObjectOptJSONObject2);
            }
            Map<String, Object> configDictionary = JsonUtils.parseConfigDictionary(jSONObject3.toString());
            Context context = hSContext.D;
            HSLogger.d("Helpshift", "Starting SDK with proactive support action : " + strOptString);
            U(context, strOptString, jSONObject2, configDictionary);
        } catch (Exception unused) {
            HSLogger.e("Helpshift", "Error handling proactive link : " + str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void C(HSContext hSContext, Map map) {
        hSContext.getNotificationManager().handlePush(map, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void D(HSContext hSContext, Application application, Map map) {
        hSContext.getNativeToSdkxMigrator().migrate();
        hSContext.initialiseComponents(application);
        X(application, map, hSContext);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void E(HSContext hSContext, String str, String str2, Map map, boolean z10, Application application, Map map2) {
        hSContext.getConfigManager().saveInstallKeys(str, str2);
        Object obj = map.get("enableLogging");
        boolean z11 = true;
        boolean z12 = (obj instanceof Boolean) && ((Boolean) obj).booleanValue();
        boolean enableLoggingViaWebchat = !z12 ? hSContext.getPersistentStorage().getEnableLoggingViaWebchat() : false;
        if (!z12 && !enableLoggingViaWebchat) {
            z11 = false;
        }
        hSContext.setSDKLoggingEnabled(z11);
        com.helpshift.log.a aVar = new com.helpshift.log.a(z11);
        if (z10 && z11) {
            aVar.setLogCollector(new LogCollector(application.getFilesDir(), LogCollector.getLogFileName(), Looper.getMainLooper().getThread().getId(), Executors.newSingleThreadExecutor(), z10));
            HSUncaughtExceptionHandler.init();
            hSContext.getNotificationManager().showDebugLogNotification();
        }
        HSLogger.initLogger(aVar);
        HSLogger.d("Helpshift", "Install called: Domain : " + str2 + ", Config: " + map2 + " SDK X Version: " + hSContext.getDevice().getSDKVersion());
        a.c(hSContext.getDevice(), hSContext.getNotificationManager(), map);
        hSContext.getWebchatAnalyticsManager().setAnalyticsEventsData(map);
        a.b(map, hSContext.getPersistentStorage());
        a.d(map, hSContext.getPersistentStorage(), -1);
        hSContext.getHelpcenterCacheEvictionManager().deleteOlderHelpcenterCachedFiles();
        hSContext.getNotificationResourceCacheManager().deleteOlderCachedFiles();
        hSContext.getUserManager().generateAndSaveAnonymousUserIdIfNeeded();
        if (HSPluginEventBridge.shouldCallFirstForegroundEvent()) {
            HSAppLifeCycleController.getInstance().onAppForeground();
        }
        W(application, hSContext);
        Y(hSContext);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void F(HSContext hSContext, String str) {
        hSContext.getConfigManager().pushBreadCrumb(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void G(HSContext hSContext, Map map) {
        hSContext.getUserManager().login(map);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void H(HSContext hSContext, String str, Map map, a0 a0Var) {
        hSContext.getUserManager().loginWithIdentity(str, map, a0Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void I(HSContext hSContext) {
        hSContext.getUserManager().logout(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void J() {
        HSAppLifeCycleController.getInstance().onManualAppBackgroundAPI();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void K() {
        HSAppLifeCycleController.getInstance().onManualAppForegroundAPI();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void L(HSContext hSContext, String str) {
        hSContext.getUserManager().registerPushToken(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void M(boolean z10, HSContext hSContext) {
        if (z10) {
            hSContext.getRequestUnreadMessageCountHandler().handleRemoteRequest(hSContext.getUserManager().getHashForActiveUser());
        } else {
            hSContext.getRequestUnreadMessageCountHandler().handleLocalCacheRequest();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void N(HSContext hSContext, z zVar) {
        hSContext.getHsEventProxy().setHelpshiftEventsListener(zVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void P(HSContext hSContext, String str) {
        hSContext.getConfigManager().saveLanguage(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void Q(Map map, HSContext hSContext) {
        hSContext.getPersistentStorage().setProactivePushNotificationDefaults(JsonUtils.mapToJsonString(map));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void R(HSContext hSContext, boolean z10) {
        hSContext.getNotificationManager().setShouldPauseInAppNotification(z10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void S(HSContext hSContext, Map map) {
        hSContext.getUserManager().updateAppAttributes(map);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void T(HSContext hSContext, Map map) {
        hSContext.getUserManager().updateMasterAttributes(map);
    }

    private static void U(Context context, String str, JSONObject jSONObject, Map map) {
        HSLogger.d("Helpshift", "Starting SDK with proactive support action: " + str);
        str.hashCode();
        switch (str) {
            case "hc-app":
                HelpshiftAPIInternalHandler.showFAQsInternal(context, map, true);
                break;
            case "hc-faq":
                if (!JsonUtils.isEmpty(jSONObject)) {
                    HelpshiftAPIInternalHandler.showSingleFAQInternal(context, jSONObject.optString("faqId", ""), map, true);
                    break;
                }
                break;
            case "chat":
                HelpshiftAPIInternalHandler.showConversationInternal(context, map, true);
                break;
            case "hc-section":
                if (!JsonUtils.isEmpty(jSONObject)) {
                    HelpshiftAPIInternalHandler.showFAQSectionInternal(context, jSONObject.optString("faqSectionId", ""), map, true);
                    break;
                }
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static void V(Map map) {
        if (map == null) {
            map = new HashMap();
        }
        HSContext.getInstance().getConfigManager().saveLocalProactiveConfig(map);
    }

    private static void W(Application application, HSContext hSContext) {
        new y(new x(hSContext.getNotificationManager(), hSContext.getInAppViewManager(), hSContext.getHsThreadingService()), hSContext.getHsConnectivityManager()).registerActivityCallback(application);
    }

    private static void X(Application application, Map map, HSContext hSContext) {
        Object obj = map.get("manualLifecycleTracking");
        HSAppLifeCycleController.getInstance().init(application, (obj instanceof Boolean) && ((Boolean) obj).booleanValue(), new c(hSContext));
    }

    private static void Y(HSContext hSContext) {
        r4.c persistentStorage = hSContext.getPersistentStorage();
        String sdkVersion = persistentStorage.getSdkVersion();
        String sDKVersion = hSContext.getDevice().getSDKVersion();
        if (Utils.isEmpty(sdkVersion) || !sdkVersion.equals(sDKVersion)) {
            persistentStorage.setSdkVersion(sDKVersion);
        }
    }

    public static void addUserIdentities(@NonNull final String str) {
        if (HSContext.verifyInstall()) {
            final HSContext hSContext = HSContext.getInstance();
            HSLogger.d("Helpshift", "addUserIdentities() is called with " + str);
            hSContext.getHsThreadingService().runSerial(new Runnable() { // from class: y3.k
                @Override // java.lang.Runnable
                public final void run() {
                    Helpshift.x(hSContext, str);
                }
            });
        }
    }

    public static void addUserTrail(final String str) {
        if (!HSContext.verifyInstall() || Utils.isEmpty(str)) {
            return;
        }
        HSLogger.d("Helpshift", "addUserTrail() is called for User tracking for clients");
        final HSContext hSContext = HSContext.getInstance();
        hSContext.getHsThreadingService().runSerial(new Runnable() { // from class: y3.r
            @Override // java.lang.Runnable
            public final void run() {
                Helpshift.y(hSContext, str);
            }
        });
    }

    @Deprecated
    public static void clearAnonymousUserOnLogin() {
        HSLogger.d("Helpshift", "Deprecated clearAnonymousUserOnLogin() is called.");
        clearAnonymousUserOnLogin(true);
    }

    public static void clearBreadCrumbs() {
        if (HSContext.verifyInstall()) {
            HSLogger.d("Helpshift", "Clearing Breadcrumbs");
            final HSContext hSContext = HSContext.getInstance();
            hSContext.getHsThreadingService().runSerial(new Runnable() { // from class: y3.q
                @Override // java.lang.Runnable
                public final void run() {
                    Helpshift.A(hSContext);
                }
            });
        }
    }

    public static void closeSession() {
        HSLogger.d("Helpshift", "closeSession: called");
        if (HSContext.verifyInstall()) {
            HSContext.getInstance().closeHSActivities();
        }
    }

    public static String getSDKVersion() {
        return "10.5.0";
    }

    public static void handleProactiveLink(final String str) {
        if (Utils.isEmpty(str) || !HSContext.verifyInstall()) {
            return;
        }
        HSLogger.d("Helpshift", "handleProactiveLink is called with: " + str);
        final HSContext hSContext = HSContext.getInstance();
        hSContext.getHsThreadingService().runOnUIThread(new Runnable() { // from class: y3.m
            @Override // java.lang.Runnable
            public final void run() {
                Helpshift.B(str, hSContext);
            }
        });
    }

    public static void handlePush(final Map<String, String> map) {
        if (!HSContext.verifyInstall() || map == null || map.size() == 0) {
            return;
        }
        HSLogger.d("Helpshift", "handlePush() is called.");
        final HSContext hSContext = HSContext.getInstance();
        hSContext.getHsThreadingService().runSerial(new Runnable() { // from class: y3.o
            @Override // java.lang.Runnable
            public final void run() {
                Helpshift.C(hSContext, map);
            }
        });
    }

    public static synchronized void install(@NonNull final Application application, @NonNull String str, @NonNull String str2, @Nullable final Map<String, Object> map) throws HelpshiftInstallException, UnsupportedOSVersionException {
        if (HSContext.G.get()) {
            HSLogger.d("Helpshift", "Helpshift is already initialized !");
            return;
        }
        SchemaUtil.validateInstallCredentials(str2, str);
        final boolean zIsApplicationInDebugMode = ApplicationUtil.isApplicationInDebugMode(application);
        HSPreInstallLogger.initLogger(new b(zIsApplicationInDebugMode));
        final String strTrim = str2.trim();
        final String strTrim2 = str.trim();
        final Map mapA = a.a(map);
        Object obj = mapA.get("isForChina");
        if ((obj instanceof Boolean) && ((Boolean) obj).booleanValue()) {
            SdkURLs.updateHosts("webchat.hsftcn.cn", "media.hsftcn.cn");
        }
        HSInstallCredsChangeManager.changeInstallCredentials(strTrim2, strTrim, new e(application, "__hs_install_creds_store", 0), new e(application, "__hs_lite_sdk_store", 0), new e(application, "__hs_chat_resource_cache", 0), new e(application, "__hs_helpcenter_resource_cache", 0), application.getCacheDir(), application.getFilesDir());
        HSContext.initInstance(application);
        final HSContext hSContext = HSContext.getInstance();
        hSContext.getHsThreadingService().runSync(new Runnable() { // from class: y3.c
            @Override // java.lang.Runnable
            public final void run() {
                Helpshift.D(hSContext, application, mapA);
            }
        });
        hSContext.getHsThreadingService().runSerial(new Runnable() { // from class: y3.n
            @Override // java.lang.Runnable
            public final void run() {
                Helpshift.E(hSContext, strTrim2, strTrim, mapA, zIsApplicationInDebugMode, application, map);
            }
        });
        HSContext.G.compareAndSet(false, true);
    }

    public static void leaveBreadCrumb(final String str) {
        if (HSContext.verifyInstall()) {
            HSLogger.d("Helpshift", "leaveBreadCrumb() is called with action: " + str);
            if (Utils.isEmpty(str)) {
                return;
            }
            final HSContext hSContext = HSContext.getInstance();
            hSContext.getHsThreadingService().runSerial(new Runnable() { // from class: y3.i
                @Override // java.lang.Runnable
                public final void run() {
                    Helpshift.F(hSContext, str);
                }
            });
        }
    }

    public static boolean login(Map<String, String> map) {
        if (Utils.isEmpty(map) || !HSContext.verifyInstall()) {
            return false;
        }
        final HSContext hSContext = HSContext.getInstance();
        if (hSContext.getUserManager().isLoginCallInProgress()) {
            HSLogger.d("Helpshift", "login call already in progress");
            return false;
        }
        final HashMap map2 = new HashMap(map);
        if (!Utils.validateUserIdEmailForLogin((String) map2.get("userId"), (String) map2.get("userEmail"))) {
            HSLogger.e("Helpshift", "userId/userEmail validation failed, skipping login.");
            return false;
        }
        Utils.removeEmptyKeyValues(map2);
        HSLogger.d("Helpshift", "Logging in the user: " + map2);
        hSContext.getHsThreadingService().runSerial(new Runnable() { // from class: y3.l
            @Override // java.lang.Runnable
            public final void run() {
                Helpshift.G(hSContext, map2);
            }
        });
        return true;
    }

    public static void loginWithIdentity(@Nullable final String str, @Nullable Map<String, Object> map, @NonNull final a0 a0Var) {
        if (HSContext.verifyInstall()) {
            final HSContext hSContext = HSContext.getInstance();
            final HashMap map2 = new HashMap();
            if (map != null) {
                map2.putAll(map);
            }
            HSLogger.d("Helpshift", "Logging in the User with identity: " + str + " , loginConfig " + map2);
            hSContext.getHsThreadingService().runSerial(new Runnable() { // from class: y3.g
                @Override // java.lang.Runnable
                public final void run() {
                    Helpshift.H(hSContext, str, map2, a0Var);
                }
            });
        }
    }

    public static void logout() {
        if (HSContext.verifyInstall()) {
            HSLogger.d("Helpshift", "Logging out the user");
            final HSContext hSContext = HSContext.getInstance();
            hSContext.getHsThreadingService().runSerial(new Runnable() { // from class: y3.x
                @Override // java.lang.Runnable
                public final void run() {
                    Helpshift.I(hSContext);
                }
            });
        }
    }

    public static void onAppBackground() {
        if (HSContext.verifyInstall()) {
            HSLogger.d("Helpshift", "onAppBackground() is called for Manual App lifecycle tracking");
            HSContext.getInstance().getHsThreadingService().runSerial(new Runnable() { // from class: y3.w
                @Override // java.lang.Runnable
                public final void run() {
                    Helpshift.J();
                }
            });
        }
    }

    public static void onAppForeground() {
        if (HSContext.verifyInstall()) {
            HSLogger.d("Helpshift", "onAppForeground() is called for Manual App lifecycle tracking");
            HSContext.getInstance().getHsThreadingService().runSerial(new Runnable() { // from class: y3.j
                @Override // java.lang.Runnable
                public final void run() {
                    Helpshift.K();
                }
            });
        }
    }

    public static void registerPushToken(final String str) {
        if (HSContext.verifyInstall()) {
            HSLogger.d("Helpshift", "Registering push token, token is empty?- " + Utils.isEmpty(str));
            final HSContext hSContext = HSContext.getInstance();
            hSContext.getHsThreadingService().runSerial(new Runnable() { // from class: y3.h
                @Override // java.lang.Runnable
                public final void run() {
                    Helpshift.L(hSContext, str);
                }
            });
        }
    }

    public static void requestUnreadMessageCount(final boolean z10) {
        if (HSContext.verifyInstall()) {
            HSLogger.d("Helpshift", "requestUnreadMessageCount is called with shouldFetchFromServer = " + z10);
            final HSContext hSContext = HSContext.getInstance();
            hSContext.getHsThreadingService().runSerial(new Runnable() { // from class: y3.p
                @Override // java.lang.Runnable
                public final void run() {
                    Helpshift.M(z10, hSContext);
                }
            });
        }
    }

    public static void setHelpshiftEventsListener(final z zVar) {
        if (HSContext.verifyInstall()) {
            final HSContext hSContext = HSContext.getInstance();
            HSLogger.d("Helpshift", "setHelpshiftEventsListener() is called: " + zVar);
            hSContext.getHsThreadingService().runSerial(new Runnable() { // from class: y3.u
                @Override // java.lang.Runnable
                public final void run() {
                    Helpshift.N(hSContext, zVar);
                }
            });
        }
    }

    public static void setHelpshiftProactiveConfigCollector(final q4.a aVar) {
        if (HSContext.verifyInstall()) {
            HSLogger.d("Helpshift", "setHelpshiftProactiveConfigCollector() is called.");
            HSContext.getInstance().getHsThreadingService().runSerial(new Runnable(aVar) { // from class: y3.s
                @Override // java.lang.Runnable
                public final void run() {
                    Helpshift.O(null);
                }
            });
        }
    }

    public static void setLanguage(final String str) {
        if (HSContext.verifyInstall()) {
            HSLogger.d("Helpshift", "setLanguage() is called for language - " + str);
            final HSContext hSContext = HSContext.getInstance();
            hSContext.getHsThreadingService().runSerial(new Runnable() { // from class: y3.y
                @Override // java.lang.Runnable
                public final void run() {
                    Helpshift.P(hSContext, str);
                }
            });
        }
    }

    public static void setProactivePushNotificationDefaults(final Map<String, Object> map) {
        if (!HSContext.verifyInstall() || map == null || map.size() == 0) {
            return;
        }
        HSLogger.d("Helpshift", "setProactivePushNotificationDefaults() is called.");
        final HSContext hSContext = HSContext.getInstance();
        hSContext.getHsThreadingService().runSerial(new Runnable() { // from class: y3.v
            @Override // java.lang.Runnable
            public final void run() {
                Helpshift.Q(map, hSContext);
            }
        });
    }

    public static void shouldPauseInAppNotification(final boolean z10) {
        if (HSContext.verifyInstall()) {
            HSLogger.d("Helpshift", "shouldPauseInAppNotification() is called with shouldPause = " + z10);
            final HSContext hSContext = HSContext.getInstance();
            hSContext.getHsThreadingService().runSerial(new Runnable() { // from class: y3.e
                @Override // java.lang.Runnable
                public final void run() {
                    Helpshift.R(hSContext, z10);
                }
            });
        }
    }

    public static void showConversation(@NonNull Activity activity, Map<String, Object> map) {
        if (HSContext.verifyInstall()) {
            HSTimer.setStartTime("api");
            HelpshiftAPIInternalHandler.showConversationInternal(activity, map, false);
        }
    }

    public static void showFAQSection(@NonNull Activity activity, String str, Map<String, Object> map) {
        if (HSContext.verifyInstall()) {
            HelpshiftAPIInternalHandler.showFAQSectionInternal(activity, str, map, false);
        }
    }

    public static void showFAQs(@NonNull Activity activity, Map<String, Object> map) {
        if (HSContext.verifyInstall()) {
            HelpshiftAPIInternalHandler.showFAQsInternal(activity, map, false);
        }
    }

    public static void showSingleFAQ(@NonNull Activity activity, String str, Map<String, Object> map) {
        if (HSContext.verifyInstall()) {
            HelpshiftAPIInternalHandler.showSingleFAQInternal(activity, str, map, false);
        }
    }

    public static void updateAppAttributes(@NonNull Map<String, Object> map) {
        if (HSContext.verifyInstall()) {
            final HSContext hSContext = HSContext.getInstance();
            final HashMap map2 = new HashMap();
            if (Utils.isNotEmpty(map)) {
                map2.putAll(Utils.getDeepCopy(map));
            }
            HSLogger.d("Helpshift", "updateAppAttributes() is called with " + map2);
            hSContext.getHsThreadingService().runSerial(new Runnable() { // from class: y3.f
                @Override // java.lang.Runnable
                public final void run() {
                    Helpshift.S(hSContext, map2);
                }
            });
        }
    }

    public static void updateMasterAttributes(@NonNull Map<String, Object> map) {
        if (HSContext.verifyInstall()) {
            final HSContext hSContext = HSContext.getInstance();
            final HashMap map2 = new HashMap();
            if (Utils.isNotEmpty(map)) {
                map2.putAll(Utils.getDeepCopy(map));
            }
            HSLogger.d("Helpshift", "updateMasterAttributes() is called with " + map2);
            hSContext.getHsThreadingService().runSerial(new Runnable() { // from class: y3.d
                @Override // java.lang.Runnable
                public final void run() {
                    Helpshift.T(hSContext, map2);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void x(HSContext hSContext, String str) {
        hSContext.getUserManager().addUserIdentities(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void y(HSContext hSContext, String str) {
        hSContext.getConfigManager().addUserTrail(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void z(HSContext hSContext, boolean z10) {
        hSContext.getUserManager().saveClearAnonymousUserOnLoginConfig(z10);
    }

    public static void clearAnonymousUserOnLogin(final boolean z10) {
        if (HSContext.verifyInstall()) {
            HSLogger.d("Helpshift", "clearAnonymousUserOnLogin() with param " + z10 + " is called.");
            final HSContext hSContext = HSContext.getInstance();
            hSContext.getHsThreadingService().runSerial(new Runnable() { // from class: y3.t
                @Override // java.lang.Runnable
                public final void run() {
                    Helpshift.z(hSContext, z10);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void O(q4.a aVar) {
    }
}
