package com.tiktok;

import android.app.Application;
import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.autofill.HintConstants;
import com.tiktok.appevents.TTAppEventLogger;
import com.tiktok.appevents.TTCrashHandler;
import com.tiktok.appevents.TTPurchaseInfo;
import com.tiktok.appevents.TTUserInfo;
import com.tiktok.appevents.base.EventName;
import com.tiktok.appevents.base.TTBaseEvent;
import com.tiktok.iap.TTInAppPurchaseWrapper;
import com.tiktok.util.RegexUtil;
import com.tiktok.util.TTConst$AutoEvents;
import com.tiktok.util.TTUtil;
import java.lang.Thread;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public class TikTokBusinessSdk {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final String f53542a = "com.tiktok.TikTokBusinessSdk";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static volatile TikTokBusinessSdk f53543b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static volatile boolean f53544c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static TTAppEventLogger f53545d;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static AtomicBoolean f53552k;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static h f53557p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static v5.b f53558q;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static s5.b f53560s;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final AtomicBoolean f53546e = new AtomicBoolean(false);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final AtomicBoolean f53547f = new AtomicBoolean(false);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static Boolean f53548g = Boolean.TRUE;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static String f53549h = "v1.2";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static String f53550i = "analytics.us.tiktok.com";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static LogLevel f53551j = LogLevel.INFO;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static AtomicBoolean f53553l = new AtomicBoolean(false);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static AtomicBoolean f53554m = new AtomicBoolean(false);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static AtomicBoolean f53555n = new AtomicBoolean(false);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static String f53556o = "";

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final String f53559r = UUID.randomUUID().toString();

    public enum LogLevel {
        NONE,
        INFO,
        WARN,
        DEBUG;

        public boolean log() {
            return this != NONE;
        }
    }

    static class a implements Thread.UncaughtExceptionHandler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Thread.UncaughtExceptionHandler f53566a;

        a(Thread.UncaughtExceptionHandler uncaughtExceptionHandler) {
            this.f53566a = uncaughtExceptionHandler;
        }

        @Override // java.lang.Thread.UncaughtExceptionHandler
        public void uncaughtException(@NonNull Thread thread, @NonNull Throwable th) {
            if (TTCrashHandler.isTTSDKRelatedException(th)) {
                TTCrashHandler.handleCrash(TikTokBusinessSdk.f53542a, th, 3);
            }
            TikTokBusinessSdk.getCrashListener();
            Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.f53566a;
            if (uncaughtExceptionHandler != null) {
                uncaughtExceptionHandler.uncaughtException(thread, th);
            }
        }
    }

    public interface b {
    }

    public interface c {
    }

    public interface d {
        void a(String str, com.tiktok.appevents.a aVar);
    }

    public interface e {
    }

    public interface f {
    }

    public interface g {
    }

    public interface i {
        void fail(int i10, String str);

        void success();
    }

    private TikTokBusinessSdk(h hVar) {
        LogLevel logLevel = hVar.f53573g;
        f53551j = logLevel;
        f53558q = new v5.b(f53542a, logLevel);
        if (TextUtils.isEmpty(hVar.f53568b) || !RegexUtil.validateAppId(hVar.f53568b)) {
            hVar.f53568b = "";
            f53558q.warn("Invalid App Id!", new Object[0]);
        }
        if (hVar.f53569c == null || !RegexUtil.validateTTAppId(hVar.f53569c)) {
            hVar.f53569c = "";
            hVar.f53570d = new String[]{""};
            hVar.f53571e = new BigInteger("0");
            f53558q.warn("Invalid TikTok App Id!", new Object[0]);
        }
        if (hVar.f53583q != null) {
            hVar.f53583q = hVar.f53583q.trim();
        }
        f53558q.info("appId: %s, TTAppId: %s, autoIapTrack: %s", hVar.f53568b, hVar.f53569c, Boolean.valueOf(hVar.f53581o));
        f53557p = hVar;
        s5.b bVar = f53560s;
        if (bVar != null) {
            bVar.registerFirstActivity();
        }
        registerEDPLifecycleCallback(f53557p.f53567a);
        f53552k = new AtomicBoolean(hVar.f53576j);
        f53553l.set(hVar.f53579m);
        if (f53553l.get()) {
            f53556o = a(hVar);
        }
        f53554m.set(hVar.f53580n);
    }

    private String a(h hVar) {
        return (hVar == null || hVar.f53569c == null) ? "" : hVar.f53569c.toString();
    }

    public static boolean bothIdsProvided() {
        return !onlyAppIdProvided();
    }

    public static void clearAll() {
        TTAppEventLogger tTAppEventLogger = f53545d;
        if (tTAppEventLogger == null) {
            return;
        }
        tTAppEventLogger.clearAll();
    }

    public static void crashSDK() {
        throw new RuntimeException("force crash from sdk");
    }

    public static void destroy() {
        f53543b = null;
        TTAppEventLogger tTAppEventLogger = f53545d;
        if (tTAppEventLogger != null) {
            tTAppEventLogger.destroy();
        }
    }

    public static void disableDebugMode() {
        f53547f.set(false);
    }

    public static boolean enableAutoIapTrack() {
        h hVar = f53557p;
        return hVar != null && hVar.isAutoIapTrack();
    }

    public static void enableDebugMode() {
        f53547f.set(true);
    }

    public static void fetchDeferredDeeplinkWithCompletion(d dVar) {
        if (dVar == null) {
            return;
        }
        try {
            if (f53545d == null || !isSystemActivated()) {
                dVar.a(null, new com.tiktok.appevents.a(-1, "SDK not initialized"));
            }
            f53545d.fetchDeferredDeeplinkWithCompletion(dVar);
        } catch (Throwable unused) {
        }
    }

    public static void flush() {
        TTAppEventLogger tTAppEventLogger = f53545d;
        if (tTAppEventLogger == null) {
            return;
        }
        tTAppEventLogger.forceFlush();
    }

    public static String getAccessToken() {
        return f53557p.f53583q;
    }

    public static String getApiAvailableVersion() {
        return f53549h;
    }

    public static String getApiTrackDomain() {
        return f53550i;
    }

    public static TTAppEventLogger getAppEventLogger() {
        StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
        if (TTCrashHandler.isTTSDKRelatedException((StackTraceElement[]) Arrays.copyOfRange(stackTrace, 3, stackTrace.length))) {
            return f53545d;
        }
        return null;
    }

    public static String getAppId() {
        h hVar = f53557p;
        return hVar == null ? "" : hVar.f53568b;
    }

    public static Application getApplicationContext() {
        if (f53543b == null) {
            return null;
        }
        return f53557p.f53567a;
    }

    public static b getCrashListener() {
        return null;
    }

    public static BigInteger getFirstTTAppIds() {
        h hVar = f53557p;
        return hVar == null ? new BigInteger("0") : hVar.f53571e;
    }

    public static LogLevel getLogLevel() {
        return f53551j;
    }

    public static boolean getNetworkSwitch() {
        return f53552k.get();
    }

    public static Boolean getSdkGlobalSwitch() {
        return f53548g;
    }

    public static String getSessionID() {
        return f53559r;
    }

    public static String getTTAppId() {
        h hVar = f53557p;
        return hVar == null ? "" : hVar.f53569c;
    }

    public static String[] getTTAppIds() {
        h hVar = f53557p;
        return hVar == null ? new String[0] : hVar.f53570d;
    }

    public static String getTestEventCode() {
        return f53556o;
    }

    public static void identify(String str, @Nullable String str2, @Nullable String str3, @Nullable String str4) {
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (f53545d.identify(str, str2, str3, str4)) {
                f53545d.monitorMetric("identify", TTUtil.getMetaWithTS(Long.valueOf(jCurrentTimeMillis)).put("latency", System.currentTimeMillis() - jCurrentTimeMillis).put("extid", str != null).put("username", str2 != null).put(HintConstants.AUTOFILL_HINT_PHONE, str3 != null).put("email", str4 != null), null);
            }
        } catch (Exception unused) {
        }
    }

    public static void initializeSdk(h hVar) {
        initializeSdk(hVar, null);
    }

    public static boolean isEdpEnable() {
        h hVar = f53557p;
        return hVar != null && hVar.f53582p;
    }

    public static Boolean isEnableDebugMode() {
        return Boolean.valueOf(f53547f.get());
    }

    public static boolean isGaidCollectionEnabled() {
        h hVar = f53557p;
        if (hVar == null) {
            return false;
        }
        return hVar.f53575i;
    }

    public static Boolean isGlobalConfigFetched() {
        return Boolean.valueOf(f53546e.get());
    }

    public static Boolean isInSdkDebugMode() {
        return Boolean.valueOf(f53553l.get());
    }

    public static Boolean isInSdkLDUMode() {
        return Boolean.valueOf(f53554m.get());
    }

    public static boolean isInitialized() {
        return f53543b != null && f53555n.get();
    }

    public static boolean isSystemActivated() {
        if (f53558q == null) {
            return false;
        }
        Boolean sdkGlobalSwitch = getSdkGlobalSwitch();
        if (!sdkGlobalSwitch.booleanValue()) {
            f53558q.info("Global switch is off, ignore all operations", new Object[0]);
        }
        return sdkGlobalSwitch.booleanValue();
    }

    public static void logout() {
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            f53545d.logout();
            f53545d.monitorMetric("logout", TTUtil.getMetaWithTS(Long.valueOf(jCurrentTimeMillis)).put("latency", System.currentTimeMillis() - jCurrentTimeMillis), null);
        } catch (Exception unused) {
        }
    }

    public static boolean onlyAppIdProvided() {
        h hVar = f53557p;
        return hVar == null || hVar.f53569c == null;
    }

    public static void registerEDPLifecycleCallback(Application application) {
        if (application == null || f53560s != null) {
            return;
        }
        s5.b bVar = new s5.b();
        f53560s = bVar;
        application.registerActivityLifecycleCallbacks(bVar);
    }

    public static void setApiAvailableVersion(String str) {
        f53549h = str;
    }

    public static void setApiTrackDomain(String str) {
        f53550i = str;
    }

    public static void setGlobalConfigFetched() {
        f53546e.set(true);
    }

    public static void setOnCrashListener(b bVar) {
    }

    public static void setSdkGlobalSwitch(Boolean bool) {
        f53548g = bool;
    }

    public static void setUpSdkListeners(e eVar, c cVar, f fVar, g gVar) {
        flush();
    }

    public static void startTrack() {
        if (f53545d == null || f53552k.get()) {
            return;
        }
        f53552k.set(true);
        f53545d.forceFlush();
    }

    @Deprecated
    public static void trackEvent(String str) {
        TTAppEventLogger tTAppEventLogger = f53545d;
        if (tTAppEventLogger == null) {
            return;
        }
        tTAppEventLogger.track(str, null);
    }

    public static void trackGooglePlayPurchase(List<TTPurchaseInfo> list) {
        TTAppEventLogger tTAppEventLogger = f53545d;
        if (tTAppEventLogger == null) {
            return;
        }
        tTAppEventLogger.trackPurchase(list);
    }

    public static void trackTTEvent(TTBaseEvent tTBaseEvent) {
        TTAppEventLogger tTAppEventLogger = f53545d;
        if (tTAppEventLogger == null) {
            return;
        }
        tTAppEventLogger.track(tTBaseEvent.f53703b, tTBaseEvent.f53702a, tTBaseEvent.f53704c);
    }

    public static void updateAccessToken(String str) {
        if (isInitialized() && !TextUtils.isEmpty(str)) {
            f53557p.f53583q = str.trim();
        }
    }

    public static void initializeSdk(h hVar, i iVar) {
        if (f53543b != null || hVar == null) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            Thread.setDefaultUncaughtExceptionHandler(new a(Thread.getDefaultUncaughtExceptionHandler()));
        } catch (Exception unused) {
        }
        f53543b = new TikTokBusinessSdk(hVar);
        TTUserInfo.reset(getApplicationContext(), false);
        TTAppEventLogger tTAppEventLogger = new TTAppEventLogger(hVar.f53574h, hVar.f53577k, hVar.f53572f, hVar.f53578l);
        f53545d = tTAppEventLogger;
        tTAppEventLogger.initConfig(jCurrentTimeMillis, iVar, f53555n);
        try {
            TTInAppPurchaseWrapper.registerIapTrack(f53557p.f53581o);
        } catch (Throwable unused2) {
        }
        try {
            f53545d.monitorMetric("init_end", TTUtil.getMetaWithTS(null).put("latency", System.currentTimeMillis() - jCurrentTimeMillis), null);
        } catch (Exception unused3) {
        }
    }

    @Deprecated
    public static void trackEvent(String str, String str2) {
        TTAppEventLogger tTAppEventLogger = f53545d;
        if (tTAppEventLogger == null) {
            return;
        }
        tTAppEventLogger.track(str, null, str2);
    }

    public static void trackGooglePlayPurchase(TTPurchaseInfo tTPurchaseInfo) {
        trackGooglePlayPurchase((List<TTPurchaseInfo>) Collections.singletonList(tTPurchaseInfo));
    }

    public static void trackTTEvent(EventName eventName) {
        TTAppEventLogger tTAppEventLogger = f53545d;
        if (tTAppEventLogger == null) {
            return;
        }
        tTAppEventLogger.track(eventName.toString(), null);
    }

    @Deprecated
    public static void trackEvent(String str, @Nullable JSONObject jSONObject) {
        TTAppEventLogger tTAppEventLogger = f53545d;
        if (tTAppEventLogger == null) {
            return;
        }
        tTAppEventLogger.track(str, jSONObject, "");
    }

    public static void trackTTEvent(EventName eventName, String str) {
        TTAppEventLogger tTAppEventLogger = f53545d;
        if (tTAppEventLogger == null) {
            return;
        }
        tTAppEventLogger.track(eventName.toString(), null, str);
    }

    @Deprecated
    public static void trackEvent(String str, @Nullable JSONObject jSONObject, String str2) {
        TTAppEventLogger tTAppEventLogger = f53545d;
        if (tTAppEventLogger == null) {
            return;
        }
        tTAppEventLogger.track(str, jSONObject, str2);
    }

    public static class h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Application f53567a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f53568b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f53569c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private String[] f53570d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private BigInteger f53571e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f53572f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private LogLevel f53573g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private boolean f53574h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private boolean f53575i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private boolean f53576j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private final List f53577k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private boolean f53578l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private boolean f53579m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private boolean f53580n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private boolean f53581o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private boolean f53582p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private String f53583q;

        @Deprecated
        public h(Context context) {
            this.f53568b = "";
            this.f53569c = "";
            this.f53570d = new String[]{""};
            this.f53571e = new BigInteger("0");
            this.f53572f = 15;
            this.f53573g = LogLevel.NONE;
            this.f53574h = true;
            this.f53575i = true;
            this.f53576j = true;
            this.f53578l = false;
            this.f53579m = false;
            this.f53580n = false;
            this.f53581o = false;
            this.f53582p = true;
            if (context == null) {
                throw new IllegalArgumentException("Context must not be null");
            }
            this.f53567a = (Application) context.getApplicationContext();
            this.f53577k = new ArrayList();
        }

        public h disableAdvertiserIDCollection() {
            this.f53575i = false;
            return this;
        }

        public h disableAutoEnhancedDataPostbackEvent() {
            this.f53582p = false;
            return this;
        }

        public h disableAutoEvents() {
            this.f53574h = false;
            return this;
        }

        public h disableAutoStart() {
            this.f53576j = false;
            return this;
        }

        public h disableInstallLogging() {
            this.f53577k.add(TTConst$AutoEvents.InstallApp);
            return this;
        }

        public h disableLaunchLogging() {
            this.f53577k.add(TTConst$AutoEvents.LaunchAPP);
            return this;
        }

        public h disableMonitor() {
            this.f53578l = true;
            return this;
        }

        public h disableRetentionLogging() {
            this.f53577k.add(TTConst$AutoEvents.SecondDayRetention);
            return this;
        }

        public h enableAutoIapTrack() {
            this.f53581o = true;
            return this;
        }

        public h enableLimitedDataUse() {
            this.f53580n = true;
            return this;
        }

        public boolean isAutoIapTrack() {
            return this.f53581o;
        }

        public h openDebugMode() {
            this.f53579m = true;
            return this;
        }

        public h setAppId(String str) {
            if (!TextUtils.isEmpty(str)) {
                this.f53568b = str;
            }
            return this;
        }

        public h setFlushTimeInterval(int i10) {
            if (i10 < 0) {
                throw new RuntimeException("Invalid Flush interval");
            }
            this.f53572f = i10;
            return this;
        }

        public h setIsLowPerformanceDevice(boolean z10) {
            this.f53582p = this.f53582p && !z10;
            return this;
        }

        public h setLogLevel(LogLevel logLevel) {
            this.f53573g = logLevel;
            return this;
        }

        public h setTTAppId(String str) {
            this.f53569c = str;
            try {
                this.f53570d = str.replace(" ", "").split(",");
                this.f53571e = new BigInteger(this.f53570d[0]);
            } catch (Throwable unused) {
            }
            return this;
        }

        public h(Context context, String str) {
            this(context);
            this.f53583q = str;
        }
    }
}
