package com.google.firebase.crashlytics.internal.common;

import android.app.ActivityManager;
import android.app.ApplicationExitInfo;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.StatFs;
import android.util.Base64;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.crashlytics.internal.CrashlyticsNativeComponent;
import com.google.firebase.crashlytics.internal.Logger;
import com.google.firebase.crashlytics.internal.NativeSessionFileProvider;
import com.google.firebase.crashlytics.internal.analytics.AnalyticsEventLogger;
import com.google.firebase.crashlytics.internal.common.CrashlyticsUncaughtExceptionHandler;
import com.google.firebase.crashlytics.internal.concurrency.CrashlyticsTasks;
import com.google.firebase.crashlytics.internal.concurrency.CrashlyticsWorkers;
import com.google.firebase.crashlytics.internal.metadata.LogFileManager;
import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;
import com.google.firebase.crashlytics.internal.model.StaticSessionData;
import com.google.firebase.crashlytics.internal.persistence.FileStore;
import com.google.firebase.crashlytics.internal.settings.Settings;
import com.google.firebase.crashlytics.internal.settings.SettingsProvider;
import com.ironsource.N6;
import com.mbridge.msdk.MBridgeConstans;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FilenameFilter;
import java.io.IOException;
import java.io.InputStream;
import java.lang.Thread;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.SortedSet;
import java.util.concurrent.Callable;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes5.dex */
class CrashlyticsController {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    static final FilenameFilter f28792t = new FilenameFilter() { // from class: com.google.firebase.crashlytics.internal.common.d
        @Override // java.io.FilenameFilter
        public final boolean accept(File file, String str) {
            return CrashlyticsController.M(file, str);
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f28793a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final DataCollectionArbiter f28794b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final CrashlyticsFileMarker f28795c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final UserMetadata f28796d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final CrashlyticsWorkers f28797e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final IdManager f28798f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final FileStore f28799g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final AppData f28800h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final LogFileManager f28801i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final CrashlyticsNativeComponent f28802j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final AnalyticsEventLogger f28803k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final CrashlyticsAppQualitySessionsSubscriber f28804l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final SessionReportingCoordinator f28805m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private CrashlyticsUncaughtExceptionHandler f28806n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private SettingsProvider f28807o = null;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    final TaskCompletionSource f28808p = new TaskCompletionSource();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    final TaskCompletionSource f28809q = new TaskCompletionSource();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    final TaskCompletionSource f28810r = new TaskCompletionSource();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    final AtomicBoolean f28811s = new AtomicBoolean(false);

    CrashlyticsController(Context context, IdManager idManager, DataCollectionArbiter dataCollectionArbiter, FileStore fileStore, CrashlyticsFileMarker crashlyticsFileMarker, AppData appData, UserMetadata userMetadata, LogFileManager logFileManager, SessionReportingCoordinator sessionReportingCoordinator, CrashlyticsNativeComponent crashlyticsNativeComponent, AnalyticsEventLogger analyticsEventLogger, CrashlyticsAppQualitySessionsSubscriber crashlyticsAppQualitySessionsSubscriber, CrashlyticsWorkers crashlyticsWorkers) {
        this.f28793a = context;
        this.f28798f = idManager;
        this.f28794b = dataCollectionArbiter;
        this.f28799g = fileStore;
        this.f28795c = crashlyticsFileMarker;
        this.f28800h = appData;
        this.f28796d = userMetadata;
        this.f28801i = logFileManager;
        this.f28802j = crashlyticsNativeComponent;
        this.f28803k = analyticsEventLogger;
        this.f28804l = crashlyticsAppQualitySessionsSubscriber;
        this.f28805m = sessionReportingCoordinator;
        this.f28797e = crashlyticsWorkers;
    }

    private static boolean B() {
        try {
            Class.forName("com.google.firebase.crash.FirebaseCrash");
            return true;
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String C() {
        SortedSet<String> sortedSetListSortedOpenSessionIds = this.f28805m.listSortedOpenSessionIds();
        if (sortedSetListSortedOpenSessionIds.isEmpty()) {
            return null;
        }
        return sortedSetListSortedOpenSessionIds.first();
    }

    private static long D() {
        return G(System.currentTimeMillis());
    }

    static List E(NativeSessionFileProvider nativeSessionFileProvider, String str, FileStore fileStore, byte[] bArr) {
        File sessionFile = fileStore.getSessionFile(str, "user-data");
        File sessionFile2 = fileStore.getSessionFile(str, "keys");
        File sessionFile3 = fileStore.getSessionFile(str, "rollouts-state");
        ArrayList arrayList = new ArrayList();
        arrayList.add(new BytesBackedNativeSessionFile("logs_file", "logs", bArr));
        arrayList.add(new FileBackedNativeSessionFile("crash_meta_file", "metadata", nativeSessionFileProvider.getMetadataFile()));
        arrayList.add(new FileBackedNativeSessionFile("session_meta_file", "session", nativeSessionFileProvider.getSessionFile()));
        arrayList.add(new FileBackedNativeSessionFile("app_meta_file", MBridgeConstans.DYNAMIC_VIEW_WX_APP, nativeSessionFileProvider.getAppFile()));
        arrayList.add(new FileBackedNativeSessionFile("device_meta_file", "device", nativeSessionFileProvider.getDeviceFile()));
        arrayList.add(new FileBackedNativeSessionFile("os_meta_file", N6.F, nativeSessionFileProvider.getOsFile()));
        arrayList.add(S(nativeSessionFileProvider));
        arrayList.add(new FileBackedNativeSessionFile("user_meta_file", "user", sessionFile));
        arrayList.add(new FileBackedNativeSessionFile("keys_file", "keys", sessionFile2));
        arrayList.add(new FileBackedNativeSessionFile("rollouts_file", "rollouts", sessionFile3));
        return arrayList;
    }

    private InputStream F(String str) {
        ClassLoader classLoader = getClass().getClassLoader();
        if (classLoader == null) {
            Logger.getLogger().w("Couldn't get Class Loader");
            return null;
        }
        InputStream resourceAsStream = classLoader.getResourceAsStream(str);
        if (resourceAsStream != null) {
            return resourceAsStream;
        }
        Logger.getLogger().i("No version control information found");
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static long G(long j10) {
        return j10 / 1000;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void L(String str) {
        w(str, Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean M(File file, String str) {
        return str.startsWith(".ae");
    }

    private Task O(final long j10) {
        if (B()) {
            Logger.getLogger().w("Skipping logging Crashlytics event to Firebase, FirebaseCrash exists");
            return Tasks.forResult(null);
        }
        Logger.getLogger().d("Logging app exception event to Firebase Analytics");
        return Tasks.call(new ScheduledThreadPoolExecutor(1), new Callable<Void>() { // from class: com.google.firebase.crashlytics.internal.common.CrashlyticsController.5
            @Override // java.util.concurrent.Callable
            public Void call() throws Exception {
                Bundle bundle = new Bundle();
                bundle.putInt("fatal", 1);
                bundle.putLong("timestamp", j10);
                CrashlyticsController.this.f28803k.logEvent("_ae", bundle);
                return null;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Task P() {
        ArrayList arrayList = new ArrayList();
        for (File file : N()) {
            try {
                arrayList.add(O(Long.parseLong(file.getName().substring(3))));
            } catch (NumberFormatException unused) {
                Logger.getLogger().w("Could not parse app exception timestamp from file " + file.getName());
            }
            file.delete();
        }
        return Tasks.whenAll(arrayList);
    }

    private static boolean R(String str, File file, CrashlyticsReport.ApplicationExitInfo applicationExitInfo) {
        if (file == null || !file.exists()) {
            Logger.getLogger().w("No minidump data found for session " + str);
        }
        if (applicationExitInfo == null) {
            Logger.getLogger().i("No Tombstones data found for session " + str);
        }
        return (file == null || !file.exists()) && applicationExitInfo == null;
    }

    private static NativeSessionFile S(NativeSessionFileProvider nativeSessionFileProvider) {
        File minidumpFile = nativeSessionFileProvider.getMinidumpFile();
        return (minidumpFile == null || !minidumpFile.exists()) ? new BytesBackedNativeSessionFile("minidump_file", "minidump", new byte[]{0}) : new FileBackedNativeSessionFile("minidump_file", "minidump", minidumpFile);
    }

    private static byte[] U(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[1024];
        while (true) {
            int i10 = inputStream.read(bArr);
            if (i10 == -1) {
                return byteArrayOutputStream.toByteArray();
            }
            byteArrayOutputStream.write(bArr, 0, i10);
        }
    }

    private Task c0() {
        if (this.f28794b.isAutomaticDataCollectionEnabled()) {
            Logger.getLogger().d("Automatic data collection is enabled. Allowing upload.");
            this.f28808p.trySetResult(Boolean.FALSE);
            return Tasks.forResult(Boolean.TRUE);
        }
        Logger.getLogger().d("Automatic data collection is disabled.");
        Logger.getLogger().v("Notifying that unsent reports are available.");
        this.f28808p.trySetResult(Boolean.TRUE);
        Task<TContinuationResult> taskOnSuccessTask = this.f28794b.waitForAutomaticDataCollectionEnabled().onSuccessTask(new SuccessContinuation<Void, Boolean>() { // from class: com.google.firebase.crashlytics.internal.common.CrashlyticsController.3
            @Override // com.google.android.gms.tasks.SuccessContinuation
            @NonNull
            public Task<Boolean> then(@Nullable Void r12) throws Exception {
                return Tasks.forResult(Boolean.TRUE);
            }
        });
        Logger.getLogger().d("Waiting for send/deleteUnsentReports to be called.");
        return CrashlyticsTasks.race(taskOnSuccessTask, this.f28809q.getTask());
    }

    private void d0(String str) {
        int i10 = Build.VERSION.SDK_INT;
        if (i10 < 30) {
            Logger.getLogger().v("ANR feature enabled, but device is API " + i10);
            return;
        }
        List<ApplicationExitInfo> historicalProcessExitReasons = ((ActivityManager) this.f28793a.getSystemService("activity")).getHistoricalProcessExitReasons(null, 0, 0);
        if (historicalProcessExitReasons.size() != 0) {
            this.f28805m.persistRelevantAppExitInfoEvent(str, historicalProcessExitReasons, new LogFileManager(this.f28799g, str), UserMetadata.loadFromExistingSession(str, this.f28799g, this.f28797e));
        } else {
            Logger.getLogger().v("No ApplicationExitInfo available. Session: " + str);
        }
    }

    private static StaticSessionData.AppData o(IdManager idManager, AppData appData) {
        return StaticSessionData.AppData.create(idManager.getAppIdentifier(), appData.f28752f, appData.f28753g, idManager.getInstallIds().getCrashlyticsInstallId(), DeliveryMechanism.determineFrom(appData.f28750d).getId(), appData.f28754h);
    }

    private static StaticSessionData.DeviceData p(Context context) {
        StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
        return StaticSessionData.DeviceData.create(CommonUtils.getCpuArchitectureInt(), Build.MODEL, Runtime.getRuntime().availableProcessors(), CommonUtils.calculateTotalRamInBytes(context), ((long) statFs.getBlockCount()) * ((long) statFs.getBlockSize()), CommonUtils.isEmulator(), CommonUtils.getDeviceState(), Build.MANUFACTURER, Build.PRODUCT);
    }

    private static StaticSessionData.OsData q() {
        return StaticSessionData.OsData.create(Build.VERSION.RELEASE, Build.VERSION.CODENAME, CommonUtils.isRooted());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void r(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((File) it.next()).delete();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void v(boolean z10, SettingsProvider settingsProvider, boolean z11) {
        String str;
        CrashlyticsWorkers.checkBackgroundThread();
        ArrayList arrayList = new ArrayList(this.f28805m.listSortedOpenSessionIds());
        if (arrayList.size() <= z10) {
            Logger.getLogger().v("No open sessions to be closed.");
            return;
        }
        String str2 = (String) arrayList.get(z10 ? 1 : 0);
        if (z11 && settingsProvider.getSettingsSync().f29511b.f29519b) {
            d0(str2);
        } else {
            Logger.getLogger().v("ANR feature disabled.");
        }
        if (z11 && this.f28802j.hasCrashDataForSession(str2)) {
            z(str2);
        }
        if (z10 != 0) {
            str = (String) arrayList.get(0);
        } else {
            this.f28804l.setSessionId(null);
            str = null;
        }
        this.f28805m.finalizeSessions(D(), str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void w(String str, Boolean bool) {
        long jD = D();
        Logger.getLogger().d("Opening a new session with ID " + str);
        this.f28802j.prepareNativeSession(str, String.format(Locale.US, "Crashlytics Android SDK/%s", CrashlyticsCore.getVersion()), jD, StaticSessionData.create(o(this.f28798f, this.f28800h), q(), p(this.f28793a)));
        if (bool.booleanValue() && str != null) {
            this.f28796d.setNewSession(str);
        }
        this.f28801i.setCurrentSession(str);
        this.f28804l.setSessionId(str);
        this.f28805m.onBeginSession(str, jD);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void x(long j10) {
        try {
            if (this.f28799g.getCommonFile(".ae" + j10).createNewFile()) {
            } else {
                throw new IOException("Create new file failed.");
            }
        } catch (IOException e10) {
            Logger.getLogger().w("Could not create app exception marker file.", e10);
        }
    }

    private void z(String str) {
        Logger.getLogger().v("Finalizing native report for session " + str);
        NativeSessionFileProvider sessionFileProvider = this.f28802j.getSessionFileProvider(str);
        File minidumpFile = sessionFileProvider.getMinidumpFile();
        CrashlyticsReport.ApplicationExitInfo applicationExitInto = sessionFileProvider.getApplicationExitInto();
        if (R(str, minidumpFile, applicationExitInto)) {
            Logger.getLogger().w("No native core present");
            return;
        }
        long jLastModified = minidumpFile.lastModified();
        LogFileManager logFileManager = new LogFileManager(this.f28799g, str);
        File nativeSessionDir = this.f28799g.getNativeSessionDir(str);
        if (!nativeSessionDir.isDirectory()) {
            Logger.getLogger().w("Couldn't create directory to store native session files, aborting.");
            return;
        }
        x(jLastModified);
        List<NativeSessionFile> listE = E(sessionFileProvider, str, this.f28799g, logFileManager.getBytesForLog());
        NativeSessionFileGzipper.b(nativeSessionDir, listE);
        Logger.getLogger().d("CrashlyticsController#finalizePreviousNativeSession");
        this.f28805m.finalizeSessionWithNativeEvent(str, listE, applicationExitInto);
        logFileManager.clearLog();
    }

    boolean A(SettingsProvider settingsProvider) {
        CrashlyticsWorkers.checkBackgroundThread();
        if (K()) {
            Logger.getLogger().w("Skipping session finalization because a crash has already occurred.");
            return false;
        }
        Logger.getLogger().v("Finalizing previously open sessions.");
        try {
            v(true, settingsProvider, true);
            Logger.getLogger().v("Closed all previously open sessions.");
            return true;
        } catch (Exception e10) {
            Logger.getLogger().e("Unable to finalize previously open sessions.", e10);
            return false;
        }
    }

    String H() {
        InputStream inputStreamF = F("META-INF/version-control-info.textproto");
        if (inputStreamF == null) {
            return null;
        }
        Logger.getLogger().d("Read version control info");
        return Base64.encodeToString(U(inputStreamF), 0);
    }

    void I(SettingsProvider settingsProvider, Thread thread, Throwable th) {
        J(settingsProvider, thread, th, false);
    }

    synchronized void J(final SettingsProvider settingsProvider, final Thread thread, final Throwable th, final boolean z10) {
        Logger.getLogger().d("Handling uncaught exception \"" + th + "\" from thread " + thread.getName());
        final long jCurrentTimeMillis = System.currentTimeMillis();
        Task taskSubmitTask = this.f28797e.f28945a.submitTask(new Callable<Task<Void>>() { // from class: com.google.firebase.crashlytics.internal.common.CrashlyticsController.2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.util.concurrent.Callable
            public Task<Void> call() throws Exception {
                long jG = CrashlyticsController.G(jCurrentTimeMillis);
                final String strC = CrashlyticsController.this.C();
                if (strC == null) {
                    Logger.getLogger().e("Tried to write a fatal exception while no session was open.");
                    return Tasks.forResult(null);
                }
                CrashlyticsController.this.f28795c.create();
                CrashlyticsController.this.f28805m.persistFatalEvent(th, thread, strC, jG);
                CrashlyticsController.this.x(jCurrentTimeMillis);
                CrashlyticsController.this.u(settingsProvider);
                CrashlyticsController.this.w(new CLSUUID().getSessionId(), Boolean.valueOf(z10));
                return !CrashlyticsController.this.f28794b.isAutomaticDataCollectionEnabled() ? Tasks.forResult(null) : settingsProvider.getSettingsAsync().onSuccessTask(CrashlyticsController.this.f28797e.f28945a, new SuccessContinuation<Settings, Void>() { // from class: com.google.firebase.crashlytics.internal.common.CrashlyticsController.2.1
                    @Override // com.google.android.gms.tasks.SuccessContinuation
                    @NonNull
                    public Task<Void> then(@Nullable Settings settings) throws Exception {
                        if (settings != null) {
                            return Tasks.whenAll((Task<?>[]) new Task[]{CrashlyticsController.this.P(), CrashlyticsController.this.f28805m.sendReports(CrashlyticsController.this.f28797e.f28945a, z10 ? strC : null)});
                        }
                        Logger.getLogger().w("Received null app settings, cannot send reports at crash time.");
                        return Tasks.forResult(null);
                    }
                });
            }
        });
        if (!z10) {
            try {
                try {
                    Utils.awaitEvenIfOnMainThread(taskSubmitTask);
                } catch (TimeoutException unused) {
                    Logger.getLogger().e("Cannot send reports. Timed out while fetching settings.");
                }
            } catch (Exception e10) {
                Logger.getLogger().e("Error handling uncaught exception", e10);
            }
        }
    }

    boolean K() {
        CrashlyticsUncaughtExceptionHandler crashlyticsUncaughtExceptionHandler = this.f28806n;
        return crashlyticsUncaughtExceptionHandler != null && crashlyticsUncaughtExceptionHandler.a();
    }

    List N() {
        return this.f28799g.getCommonFiles(f28792t);
    }

    void Q(Thread thread, Throwable th) {
        SettingsProvider settingsProvider = this.f28807o;
        if (settingsProvider == null) {
            Logger.getLogger().w("settingsProvider not set");
        } else {
            J(settingsProvider, thread, th, true);
        }
    }

    void T(final String str) {
        this.f28797e.f28945a.submit(new Runnable() { // from class: com.google.firebase.crashlytics.internal.common.c
            @Override // java.lang.Runnable
            public final void run() {
                this.f28905a.L(str);
            }
        });
    }

    void V() {
        try {
            String strH = H();
            if (strH != null) {
                Z("com.crashlytics.version-control-info", strH);
                Logger.getLogger().i("Saved version control info");
            }
        } catch (IOException e10) {
            Logger.getLogger().w("Unable to save version control info", e10);
        }
    }

    Task W() {
        this.f28809q.trySetResult(Boolean.TRUE);
        return this.f28810r.getTask();
    }

    void X(String str, String str2) {
        try {
            this.f28796d.setCustomKey(str, str2);
        } catch (IllegalArgumentException e10) {
            Context context = this.f28793a;
            if (context != null && CommonUtils.isAppDebuggable(context)) {
                throw e10;
            }
            Logger.getLogger().e("Attempting to set custom attribute with null key, ignoring.");
        }
    }

    void Y(Map map) {
        this.f28796d.setCustomKeys(map);
    }

    void Z(String str, String str2) {
        try {
            this.f28796d.setInternalKey(str, str2);
        } catch (IllegalArgumentException e10) {
            Context context = this.f28793a;
            if (context != null && CommonUtils.isAppDebuggable(context)) {
                throw e10;
            }
            Logger.getLogger().e("Attempting to set custom attribute with null key, ignoring.");
        }
    }

    void a0(String str) {
        this.f28796d.setUserId(str);
    }

    void b0(final Task task) {
        if (this.f28805m.hasReportsToSend()) {
            Logger.getLogger().v("Crash reports are available to be sent.");
            c0().onSuccessTask(this.f28797e.f28945a, new SuccessContinuation<Boolean, Void>() { // from class: com.google.firebase.crashlytics.internal.common.CrashlyticsController.4
                @Override // com.google.android.gms.tasks.SuccessContinuation
                @NonNull
                public Task<Void> then(@Nullable Boolean bool) throws Exception {
                    if (bool.booleanValue()) {
                        Logger.getLogger().d("Sending cached crash reports...");
                        CrashlyticsController.this.f28794b.grantDataCollectionPermission(bool.booleanValue());
                        return task.onSuccessTask(CrashlyticsController.this.f28797e.f28945a, new SuccessContinuation<Settings, Void>() { // from class: com.google.firebase.crashlytics.internal.common.CrashlyticsController.4.1
                            @Override // com.google.android.gms.tasks.SuccessContinuation
                            @NonNull
                            public Task<Void> then(@Nullable Settings settings) throws Exception {
                                if (settings == null) {
                                    Logger.getLogger().w("Received null app settings at app startup. Cannot send cached reports");
                                    return Tasks.forResult(null);
                                }
                                CrashlyticsController.this.P();
                                CrashlyticsController.this.f28805m.sendReports(CrashlyticsController.this.f28797e.f28945a);
                                CrashlyticsController.this.f28810r.trySetResult(null);
                                return Tasks.forResult(null);
                            }
                        });
                    }
                    Logger.getLogger().v("Deleting cached crash reports...");
                    CrashlyticsController.r(CrashlyticsController.this.N());
                    CrashlyticsController.this.f28805m.removeAllReports();
                    CrashlyticsController.this.f28810r.trySetResult(null);
                    return Tasks.forResult(null);
                }
            });
        } else {
            Logger.getLogger().v("No crash reports are available to be sent.");
            this.f28808p.trySetResult(Boolean.FALSE);
        }
    }

    void e0(Thread thread, Throwable th) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (K()) {
            return;
        }
        long jG = G(jCurrentTimeMillis);
        String strC = C();
        if (strC == null) {
            Logger.getLogger().w("Tried to write a non-fatal exception while no session was open.");
        } else {
            this.f28805m.persistNonFatalEvent(th, thread, strC, jG);
        }
    }

    void f0(long j10, String str) {
        if (K()) {
            return;
        }
        this.f28801i.writeToLog(j10, str);
    }

    Task n() {
        if (this.f28811s.compareAndSet(false, true)) {
            return this.f28808p.getTask();
        }
        Logger.getLogger().w("checkForUnsentReports should only be called once per execution.");
        return Tasks.forResult(Boolean.FALSE);
    }

    Task s() {
        this.f28809q.trySetResult(Boolean.FALSE);
        return this.f28810r.getTask();
    }

    boolean t() {
        CrashlyticsWorkers.checkBackgroundThread();
        if (!this.f28795c.isPresent()) {
            String strC = C();
            return strC != null && this.f28802j.hasCrashDataForSession(strC);
        }
        Logger.getLogger().v("Found previous crash marker.");
        this.f28795c.remove();
        return true;
    }

    void u(SettingsProvider settingsProvider) {
        v(false, settingsProvider, false);
    }

    void y(String str, Thread.UncaughtExceptionHandler uncaughtExceptionHandler, SettingsProvider settingsProvider) {
        this.f28807o = settingsProvider;
        T(str);
        CrashlyticsUncaughtExceptionHandler crashlyticsUncaughtExceptionHandler = new CrashlyticsUncaughtExceptionHandler(new CrashlyticsUncaughtExceptionHandler.CrashListener() { // from class: com.google.firebase.crashlytics.internal.common.CrashlyticsController.1
            @Override // com.google.firebase.crashlytics.internal.common.CrashlyticsUncaughtExceptionHandler.CrashListener
            public void onUncaughtException(@NonNull SettingsProvider settingsProvider2, @NonNull Thread thread, @NonNull Throwable th) {
                CrashlyticsController.this.I(settingsProvider2, thread, th);
            }
        }, settingsProvider, uncaughtExceptionHandler, this.f28802j);
        this.f28806n = crashlyticsUncaughtExceptionHandler;
        Thread.setDefaultUncaughtExceptionHandler(crashlyticsUncaughtExceptionHandler);
    }
}
