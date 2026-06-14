package com.google.firebase.crashlytics.internal.common;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.tasks.Task;
import com.google.firebase.FirebaseApp;
import com.google.firebase.crashlytics.internal.CrashlyticsNativeComponent;
import com.google.firebase.crashlytics.internal.Logger;
import com.google.firebase.crashlytics.internal.RemoteConfigDeferredProxy;
import com.google.firebase.crashlytics.internal.analytics.AnalyticsEventLogger;
import com.google.firebase.crashlytics.internal.breadcrumbs.BreadcrumbHandler;
import com.google.firebase.crashlytics.internal.breadcrumbs.BreadcrumbSource;
import com.google.firebase.crashlytics.internal.concurrency.CrashlyticsWorkers;
import com.google.firebase.crashlytics.internal.metadata.LogFileManager;
import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import com.google.firebase.crashlytics.internal.persistence.FileStore;
import com.google.firebase.crashlytics.internal.settings.SettingsProvider;
import com.google.firebase.crashlytics.internal.stacktrace.MiddleOutFallbackStrategy;
import com.google.firebase.crashlytics.internal.stacktrace.RemoveRepeatsStrategy;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes5.dex */
public class CrashlyticsCore {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f28827a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final FirebaseApp f28828b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final DataCollectionArbiter f28829c;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private CrashlyticsFileMarker f28832f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private CrashlyticsFileMarker f28833g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f28834h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private CrashlyticsController f28835i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final IdManager f28836j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final FileStore f28837k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final BreadcrumbSource f28838l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final AnalyticsEventLogger f28839m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final CrashlyticsAppQualitySessionsSubscriber f28840n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final CrashlyticsNativeComponent f28841o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final RemoteConfigDeferredProxy f28842p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final CrashlyticsWorkers f28843q;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f28831e = System.currentTimeMillis();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final OnDemandCounter f28830d = new OnDemandCounter();

    public CrashlyticsCore(FirebaseApp firebaseApp, IdManager idManager, CrashlyticsNativeComponent crashlyticsNativeComponent, DataCollectionArbiter dataCollectionArbiter, BreadcrumbSource breadcrumbSource, AnalyticsEventLogger analyticsEventLogger, FileStore fileStore, CrashlyticsAppQualitySessionsSubscriber crashlyticsAppQualitySessionsSubscriber, RemoteConfigDeferredProxy remoteConfigDeferredProxy, CrashlyticsWorkers crashlyticsWorkers) {
        this.f28828b = firebaseApp;
        this.f28829c = dataCollectionArbiter;
        this.f28827a = firebaseApp.getApplicationContext();
        this.f28836j = idManager;
        this.f28841o = crashlyticsNativeComponent;
        this.f28838l = breadcrumbSource;
        this.f28839m = analyticsEventLogger;
        this.f28837k = fileStore;
        this.f28840n = crashlyticsAppQualitySessionsSubscriber;
        this.f28842p = remoteConfigDeferredProxy;
        this.f28843q = crashlyticsWorkers;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void A(String str) {
        this.f28835i.a0(str);
    }

    public static String getVersion() {
        return "19.3.0";
    }

    private void l() {
        try {
            this.f28834h = Boolean.TRUE.equals((Boolean) this.f28843q.f28945a.getExecutor().submit(new Callable() { // from class: com.google.firebase.crashlytics.internal.common.m
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return this.f28925a.q();
                }
            }).get(3L, TimeUnit.SECONDS));
        } catch (Exception unused) {
            this.f28834h = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public void s(SettingsProvider settingsProvider) {
        CrashlyticsWorkers.checkBackgroundThread();
        C();
        try {
            try {
                this.f28838l.registerBreadcrumbHandler(new BreadcrumbHandler() { // from class: com.google.firebase.crashlytics.internal.common.f
                    @Override // com.google.firebase.crashlytics.internal.breadcrumbs.BreadcrumbHandler
                    public final void handleBreadcrumb(String str) {
                        this.f28909a.log(str);
                    }
                });
                this.f28835i.V();
            } catch (Exception e10) {
                Logger.getLogger().e("Crashlytics encountered a problem during asynchronous initialization.", e10);
            }
            if (!settingsProvider.getSettingsSync().f29511b.f29518a) {
                Logger.getLogger().d("Collection of crash reports disabled in Crashlytics settings.");
                throw new RuntimeException("Collection of crash reports disabled in Crashlytics settings.");
            }
            if (!this.f28835i.A(settingsProvider)) {
                Logger.getLogger().w("Previous sessions could not be finalized.");
            }
            this.f28835i.b0(settingsProvider.getSettingsAsync());
            B();
        } catch (Throwable th) {
            B();
            throw th;
        }
    }

    private void o(final SettingsProvider settingsProvider) {
        Future<?> futureSubmit = this.f28843q.f28945a.getExecutor().submit(new Runnable() { // from class: com.google.firebase.crashlytics.internal.common.p
            @Override // java.lang.Runnable
            public final void run() {
                this.f28931a.s(settingsProvider);
            }
        });
        Logger.getLogger().d("Crashlytics detected incomplete initialization on previous app launch. Will initialize synchronously.");
        try {
            futureSubmit.get(3L, TimeUnit.SECONDS);
        } catch (InterruptedException e10) {
            Logger.getLogger().e("Crashlytics was interrupted during initialization.", e10);
            Thread.currentThread().interrupt();
        } catch (ExecutionException e11) {
            Logger.getLogger().e("Crashlytics encountered a problem during initialization.", e11);
        } catch (TimeoutException e12) {
            Logger.getLogger().e("Crashlytics timed out during initialization.", e12);
        }
    }

    static boolean p(String str, boolean z10) {
        if (!z10) {
            Logger.getLogger().v("Configured not to require a build ID.");
            return true;
        }
        if (!TextUtils.isEmpty(str)) {
            return true;
        }
        Log.e("FirebaseCrashlytics", ".");
        Log.e("FirebaseCrashlytics", ".     |  | ");
        Log.e("FirebaseCrashlytics", ".     |  |");
        Log.e("FirebaseCrashlytics", ".     |  |");
        Log.e("FirebaseCrashlytics", ".   \\ |  | /");
        Log.e("FirebaseCrashlytics", ".    \\    /");
        Log.e("FirebaseCrashlytics", ".     \\  /");
        Log.e("FirebaseCrashlytics", ".      \\/");
        Log.e("FirebaseCrashlytics", ".");
        Log.e("FirebaseCrashlytics", "The Crashlytics build ID is missing. This occurs when the Crashlytics Gradle plugin is missing from your app's build configuration. Please review the Firebase Crashlytics onboarding instructions at https://firebase.google.com/docs/crashlytics/get-started?platform=android#add-plugin");
        Log.e("FirebaseCrashlytics", ".");
        Log.e("FirebaseCrashlytics", ".      /\\");
        Log.e("FirebaseCrashlytics", ".     /  \\");
        Log.e("FirebaseCrashlytics", ".    /    \\");
        Log.e("FirebaseCrashlytics", ".   / |  | \\");
        Log.e("FirebaseCrashlytics", ".     |  |");
        Log.e("FirebaseCrashlytics", ".     |  |");
        Log.e("FirebaseCrashlytics", ".     |  |");
        Log.e("FirebaseCrashlytics", ".");
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Boolean q() {
        return Boolean.valueOf(this.f28835i.t());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void t(long j10, String str) {
        this.f28835i.f0(j10, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void u(final long j10, final String str) {
        this.f28843q.f28946b.submit(new Runnable() { // from class: com.google.firebase.crashlytics.internal.common.g
            @Override // java.lang.Runnable
            public final void run() {
                this.f28910a.t(j10, str);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void v(Throwable th) {
        this.f28835i.e0(Thread.currentThread(), th);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void w(Throwable th) {
        this.f28835i.Z("com.crashlytics.on-demand.recorded-exceptions", Integer.toString(this.f28830d.getRecordedOnDemandExceptions()));
        this.f28835i.Z("com.crashlytics.on-demand.dropped-exceptions", Integer.toString(this.f28830d.getDroppedOnDemandExceptions()));
        this.f28835i.Q(Thread.currentThread(), th);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void x(String str, String str2) {
        this.f28835i.X(str, str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void y(Map map) {
        this.f28835i.Y(map);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void z(String str, String str2) {
        this.f28835i.Z(str, str2);
    }

    void B() {
        CrashlyticsWorkers.checkBackgroundThread();
        try {
            if (this.f28832f.remove()) {
                return;
            }
            Logger.getLogger().w("Initialization marker file was not properly removed.");
        } catch (Exception e10) {
            Logger.getLogger().e("Problem encountered deleting Crashlytics initialization marker.", e10);
        }
    }

    void C() {
        CrashlyticsWorkers.checkBackgroundThread();
        this.f28832f.create();
        Logger.getLogger().v("Initialization marker file was created.");
    }

    @NonNull
    public Task<Boolean> checkForUnsentReports() {
        return this.f28835i.n();
    }

    public Task<Void> deleteUnsentReports() {
        return this.f28835i.s();
    }

    public boolean didCrashOnPreviousExecution() {
        return this.f28834h;
    }

    public Task<Void> doBackgroundInitializationAsync(final SettingsProvider settingsProvider) {
        return this.f28843q.f28945a.submit(new Runnable() { // from class: com.google.firebase.crashlytics.internal.common.e
            @Override // java.lang.Runnable
            public final void run() {
                this.f28907a.r(settingsProvider);
            }
        });
    }

    public boolean isCrashlyticsCollectionEnabled() {
        return this.f28829c.isAutomaticDataCollectionEnabled();
    }

    public void log(final String str) {
        final long jCurrentTimeMillis = System.currentTimeMillis() - this.f28831e;
        this.f28843q.f28945a.submit(new Runnable() { // from class: com.google.firebase.crashlytics.internal.common.n
            @Override // java.lang.Runnable
            public final void run() {
                this.f28926a.u(jCurrentTimeMillis, str);
            }
        });
    }

    public void logException(@NonNull final Throwable th) {
        this.f28843q.f28945a.submit(new Runnable() { // from class: com.google.firebase.crashlytics.internal.common.h
            @Override // java.lang.Runnable
            public final void run() {
                this.f28913a.v(th);
            }
        });
    }

    public void logFatalException(final Throwable th) {
        Logger.getLogger().d("Recorded on-demand fatal events: " + this.f28830d.getRecordedOnDemandExceptions());
        Logger.getLogger().d("Dropped on-demand fatal events: " + this.f28830d.getDroppedOnDemandExceptions());
        this.f28843q.f28945a.submit(new Runnable() { // from class: com.google.firebase.crashlytics.internal.common.i
            @Override // java.lang.Runnable
            public final void run() {
                this.f28915a.w(th);
            }
        });
    }

    boolean m() {
        return this.f28832f.isPresent();
    }

    public boolean onPreExecute(AppData appData, SettingsProvider settingsProvider) {
        if (!p(appData.f28748b, CommonUtils.getBooleanResourceValue(this.f28827a, "com.crashlytics.RequireBuildId", true))) {
            throw new IllegalStateException("The Crashlytics build ID is missing. This occurs when the Crashlytics Gradle plugin is missing from your app's build configuration. Please review the Firebase Crashlytics onboarding instructions at https://firebase.google.com/docs/crashlytics/get-started?platform=android#add-plugin");
        }
        String sessionId = new CLSUUID().getSessionId();
        try {
            this.f28833g = new CrashlyticsFileMarker("crash_marker", this.f28837k);
            this.f28832f = new CrashlyticsFileMarker("initialization_marker", this.f28837k);
            UserMetadata userMetadata = new UserMetadata(sessionId, this.f28837k, this.f28843q);
            LogFileManager logFileManager = new LogFileManager(this.f28837k);
            MiddleOutFallbackStrategy middleOutFallbackStrategy = new MiddleOutFallbackStrategy(1024, new RemoveRepeatsStrategy(10));
            this.f28842p.setupListener(userMetadata);
            this.f28835i = new CrashlyticsController(this.f28827a, this.f28836j, this.f28829c, this.f28837k, this.f28833g, appData, userMetadata, logFileManager, SessionReportingCoordinator.create(this.f28827a, this.f28836j, this.f28837k, appData, logFileManager, userMetadata, middleOutFallbackStrategy, settingsProvider, this.f28830d, this.f28840n, this.f28843q), this.f28841o, this.f28839m, this.f28840n, this.f28843q);
            boolean zM = m();
            l();
            this.f28835i.y(sessionId, Thread.getDefaultUncaughtExceptionHandler(), settingsProvider);
            if (!zM || !CommonUtils.canTryConnection(this.f28827a)) {
                Logger.getLogger().d("Successfully configured exception handler.");
                return true;
            }
            Logger.getLogger().d("Crashlytics did not finish previous background initialization. Initializing synchronously.");
            o(settingsProvider);
            return false;
        } catch (Exception e10) {
            Logger.getLogger().e("Crashlytics was not started due to an exception during initialization", e10);
            this.f28835i = null;
            return false;
        }
    }

    public Task<Void> sendUnsentReports() {
        return this.f28835i.W();
    }

    public void setCrashlyticsCollectionEnabled(@Nullable Boolean bool) {
        this.f28829c.setCrashlyticsDataCollectionEnabled(bool);
    }

    public void setCustomKey(final String str, final String str2) {
        this.f28843q.f28945a.submit(new Runnable() { // from class: com.google.firebase.crashlytics.internal.common.k
            @Override // java.lang.Runnable
            public final void run() {
                this.f28919a.x(str, str2);
            }
        });
    }

    public void setCustomKeys(final Map<String, String> map) {
        if (map.isEmpty()) {
            return;
        }
        this.f28843q.f28945a.submit(new Runnable() { // from class: com.google.firebase.crashlytics.internal.common.o
            @Override // java.lang.Runnable
            public final void run() {
                this.f28929a.y(map);
            }
        });
    }

    public void setInternalKey(final String str, final String str2) {
        this.f28843q.f28945a.submit(new Runnable() { // from class: com.google.firebase.crashlytics.internal.common.l
            @Override // java.lang.Runnable
            public final void run() {
                this.f28922a.z(str, str2);
            }
        });
    }

    public void setUserId(final String str) {
        this.f28843q.f28945a.submit(new Runnable() { // from class: com.google.firebase.crashlytics.internal.common.j
            @Override // java.lang.Runnable
            public final void run() {
                this.f28917a.A(str);
            }
        });
    }
}
