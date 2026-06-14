package io.bidmachine.media3.exoplayer.offline;

import android.app.Notification;
import android.app.NotificationManager;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import androidx.annotation.Nullable;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.common.util.Log;
import io.bidmachine.media3.common.util.NotificationUtil;
import io.bidmachine.media3.common.util.Util;
import io.bidmachine.media3.exoplayer.offline.n;
import io.bidmachine.media3.exoplayer.scheduler.Requirements;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public abstract class DownloadService extends Service {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final HashMap f60210l = new HashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f60211a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f60212b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f60213c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f60214e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private b f60215f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f60216g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f60217h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f60218i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f60219j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f60220k;

    /* JADX INFO: Access modifiers changed from: private */
    static final class b implements n.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f60221a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final n f60222b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final boolean f60223c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final Class f60224d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private DownloadService f60225e;

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void c(DownloadService downloadService) {
            downloadService.r(this.f60222b.getCurrentDownloads());
        }

        private void d() {
            if (this.f60223c) {
                try {
                    Util.startForegroundService(this.f60221a, DownloadService.k(this.f60221a, this.f60224d, "io.bidmachine.media3.exoplayer.downloadService.action.RESTART"));
                    return;
                } catch (IllegalStateException unused) {
                    Log.w("DownloadService", "Failed to restart (foreground launch restriction)");
                    return;
                }
            }
            try {
                this.f60221a.startService(DownloadService.k(this.f60221a, this.f60224d, "io.bidmachine.media3.exoplayer.downloadService.action.INIT"));
            } catch (IllegalStateException unused2) {
                Log.w("DownloadService", "Failed to restart (process is idle)");
            }
        }

        private boolean e() {
            DownloadService downloadService = this.f60225e;
            return downloadService == null || downloadService.n();
        }

        public void attachService(final DownloadService downloadService) {
            Assertions.checkState(this.f60225e == null);
            this.f60225e = downloadService;
            if (this.f60222b.isInitialized()) {
                Util.createHandlerForCurrentOrMainLooper().postAtFrontOfQueue(new Runnable() { // from class: io.bidmachine.media3.exoplayer.offline.q
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f60303a.c(downloadService);
                    }
                });
            }
        }

        public void detachService(DownloadService downloadService) {
            Assertions.checkState(this.f60225e == downloadService);
            this.f60225e = null;
        }

        @Override // io.bidmachine.media3.exoplayer.offline.n.d
        public void onDownloadChanged(n nVar, io.bidmachine.media3.exoplayer.offline.c cVar, @Nullable Exception exc) {
            DownloadService downloadService = this.f60225e;
            if (downloadService != null) {
                downloadService.p(cVar);
            }
            if (e() && DownloadService.o(cVar.f60243b)) {
                Log.w("DownloadService", "DownloadService wasn't running. Restarting.");
                d();
            }
        }

        @Override // io.bidmachine.media3.exoplayer.offline.n.d
        public void onDownloadRemoved(n nVar, io.bidmachine.media3.exoplayer.offline.c cVar) {
            DownloadService downloadService = this.f60225e;
            if (downloadService != null) {
                downloadService.q();
            }
        }

        @Override // io.bidmachine.media3.exoplayer.offline.n.d
        public /* bridge */ /* synthetic */ void onDownloadsPausedChanged(n nVar, boolean z10) {
            super.onDownloadsPausedChanged(nVar, z10);
        }

        @Override // io.bidmachine.media3.exoplayer.offline.n.d
        public final void onIdle(n nVar) {
            DownloadService downloadService = this.f60225e;
            if (downloadService != null) {
                downloadService.s();
            }
        }

        @Override // io.bidmachine.media3.exoplayer.offline.n.d
        public void onInitialized(n nVar) {
            DownloadService downloadService = this.f60225e;
            if (downloadService != null) {
                downloadService.r(nVar.getCurrentDownloads());
            }
        }

        @Override // io.bidmachine.media3.exoplayer.offline.n.d
        public void onRequirementsStateChanged(n nVar, Requirements requirements, int i10) {
            updateScheduler();
        }

        @Override // io.bidmachine.media3.exoplayer.offline.n.d
        public void onWaitingForRequirementsChanged(n nVar, boolean z10) {
            if (z10 || nVar.getDownloadsPaused() || !e()) {
                return;
            }
            List<io.bidmachine.media3.exoplayer.offline.c> currentDownloads = nVar.getCurrentDownloads();
            for (int i10 = 0; i10 < currentDownloads.size(); i10++) {
                if (currentDownloads.get(i10).f60243b == 0) {
                    d();
                    return;
                }
            }
        }

        public boolean updateScheduler() {
            return !this.f60222b.isWaitingForRequirements();
        }

        private b(Context context, n nVar, boolean z10, y7.d dVar, Class cls) {
            this.f60221a = context;
            this.f60222b = nVar;
            this.f60223c = z10;
            this.f60224d = cls;
            nVar.addListener(this);
            updateScheduler();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f60226a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f60227b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Handler f60228c = new Handler(Looper.getMainLooper());

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f60229d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f60230e;

        public c(int i10, long j10) {
            this.f60226a = i10;
            this.f60227b = j10;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void b() {
            n nVar = ((b) Assertions.checkNotNull(DownloadService.this.f60215f)).f60222b;
            Notification notificationJ = DownloadService.this.j(nVar.getCurrentDownloads(), nVar.getNotMetRequirements());
            if (this.f60230e) {
                ((NotificationManager) DownloadService.this.getSystemService("notification")).notify(this.f60226a, notificationJ);
            } else {
                Util.setForegroundServiceNotification(DownloadService.this, this.f60226a, notificationJ, 1, "dataSync");
                this.f60230e = true;
            }
            if (this.f60229d) {
                this.f60228c.removeCallbacksAndMessages(null);
                this.f60228c.postDelayed(new Runnable() { // from class: io.bidmachine.media3.exoplayer.offline.r
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f60305a.b();
                    }
                }, this.f60227b);
            }
        }

        public void invalidate() {
            if (this.f60230e) {
                b();
            }
        }

        public void showNotificationIfNotAlready() {
            if (this.f60230e) {
                return;
            }
            b();
        }

        public void startPeriodicUpdates() {
            this.f60229d = true;
            b();
        }

        public void stopPeriodicUpdates() {
            this.f60229d = false;
            this.f60228c.removeCallbacksAndMessages(null);
        }
    }

    public static Intent buildAddDownloadIntent(Context context, Class<? extends DownloadService> cls, DownloadRequest downloadRequest, boolean z10) {
        return buildAddDownloadIntent(context, cls, downloadRequest, 0, z10);
    }

    public static Intent buildPauseDownloadsIntent(Context context, Class<? extends DownloadService> cls, boolean z10) {
        return l(context, cls, "io.bidmachine.media3.exoplayer.downloadService.action.PAUSE_DOWNLOADS", z10);
    }

    public static Intent buildRemoveAllDownloadsIntent(Context context, Class<? extends DownloadService> cls, boolean z10) {
        return l(context, cls, "io.bidmachine.media3.exoplayer.downloadService.action.REMOVE_ALL_DOWNLOADS", z10);
    }

    public static Intent buildRemoveDownloadIntent(Context context, Class<? extends DownloadService> cls, String str, boolean z10) {
        return l(context, cls, "io.bidmachine.media3.exoplayer.downloadService.action.REMOVE_DOWNLOAD", z10).putExtra("content_id", str);
    }

    public static Intent buildResumeDownloadsIntent(Context context, Class<? extends DownloadService> cls, boolean z10) {
        return l(context, cls, "io.bidmachine.media3.exoplayer.downloadService.action.RESUME_DOWNLOADS", z10);
    }

    public static Intent buildSetRequirementsIntent(Context context, Class<? extends DownloadService> cls, Requirements requirements, boolean z10) {
        return l(context, cls, "io.bidmachine.media3.exoplayer.downloadService.action.SET_REQUIREMENTS", z10).putExtra(androidx.media3.exoplayer.offline.DownloadService.KEY_REQUIREMENTS, requirements);
    }

    public static Intent buildSetStopReasonIntent(Context context, Class<? extends DownloadService> cls, @Nullable String str, int i10, boolean z10) {
        return l(context, cls, "io.bidmachine.media3.exoplayer.downloadService.action.SET_STOP_REASON", z10).putExtra("content_id", str).putExtra(androidx.media3.exoplayer.offline.DownloadService.KEY_STOP_REASON, i10);
    }

    public static void clearDownloadManagerHelpers() {
        f60210l.clear();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Intent k(Context context, Class cls, String str) {
        return new Intent(context, (Class<?>) cls).setAction(str);
    }

    private static Intent l(Context context, Class cls, String str, boolean z10) {
        return k(context, cls, str).putExtra("foreground", z10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean n() {
        return this.f60219j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean o(int i10) {
        return i10 == 2 || i10 == 5 || i10 == 7;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void p(io.bidmachine.media3.exoplayer.offline.c cVar) {
        if (this.f60211a != null) {
            if (o(cVar.f60243b)) {
                this.f60211a.startPeriodicUpdates();
            } else {
                this.f60211a.invalidate();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void q() {
        c cVar = this.f60211a;
        if (cVar != null) {
            cVar.invalidate();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void r(List list) {
        if (this.f60211a != null) {
            for (int i10 = 0; i10 < list.size(); i10++) {
                if (o(((io.bidmachine.media3.exoplayer.offline.c) list.get(i10)).f60243b)) {
                    this.f60211a.startPeriodicUpdates();
                    return;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void s() {
        c cVar = this.f60211a;
        if (cVar != null) {
            cVar.stopPeriodicUpdates();
        }
        if (((b) Assertions.checkNotNull(this.f60215f)).updateScheduler()) {
            if (Util.f58026a >= 28 || !this.f60218i) {
                this.f60219j |= stopSelfResult(this.f60216g);
            } else {
                stopSelf();
                this.f60219j = true;
            }
        }
    }

    public static void sendAddDownload(Context context, Class<? extends DownloadService> cls, DownloadRequest downloadRequest, boolean z10) {
        t(context, buildAddDownloadIntent(context, cls, downloadRequest, z10), z10);
    }

    public static void sendPauseDownloads(Context context, Class<? extends DownloadService> cls, boolean z10) {
        t(context, buildPauseDownloadsIntent(context, cls, z10), z10);
    }

    public static void sendRemoveAllDownloads(Context context, Class<? extends DownloadService> cls, boolean z10) {
        t(context, buildRemoveAllDownloadsIntent(context, cls, z10), z10);
    }

    public static void sendRemoveDownload(Context context, Class<? extends DownloadService> cls, String str, boolean z10) {
        t(context, buildRemoveDownloadIntent(context, cls, str, z10), z10);
    }

    public static void sendResumeDownloads(Context context, Class<? extends DownloadService> cls, boolean z10) {
        t(context, buildResumeDownloadsIntent(context, cls, z10), z10);
    }

    public static void sendSetRequirements(Context context, Class<? extends DownloadService> cls, Requirements requirements, boolean z10) {
        t(context, buildSetRequirementsIntent(context, cls, requirements, z10), z10);
    }

    public static void sendSetStopReason(Context context, Class<? extends DownloadService> cls, @Nullable String str, int i10, boolean z10) {
        t(context, buildSetStopReasonIntent(context, cls, str, i10, z10), z10);
    }

    public static void start(Context context, Class<? extends DownloadService> cls) {
        context.startService(k(context, cls, "io.bidmachine.media3.exoplayer.downloadService.action.INIT"));
    }

    public static void startForeground(Context context, Class<? extends DownloadService> cls) {
        Util.startForegroundService(context, l(context, cls, "io.bidmachine.media3.exoplayer.downloadService.action.INIT", true));
    }

    private static void t(Context context, Intent intent, boolean z10) {
        if (z10) {
            Util.startForegroundService(context, intent);
        } else {
            context.startService(intent);
        }
    }

    protected abstract n i();

    protected abstract Notification j(List list, int i10);

    protected abstract y7.d m();

    @Override // android.app.Service
    @Nullable
    public final IBinder onBind(Intent intent) {
        throw new UnsupportedOperationException();
    }

    @Override // android.app.Service
    public void onCreate() {
        String str = this.f60212b;
        if (str != null) {
            NotificationUtil.createNotificationChannel(this, str, this.f60213c, this.f60214e, 2);
        }
        Class<?> cls = getClass();
        HashMap map = f60210l;
        b bVar = (b) map.get(cls);
        if (bVar == null) {
            boolean z10 = this.f60211a != null;
            boolean z11 = Util.f58026a < 31;
            if (z10 && z11) {
                m();
            }
            n nVarI = i();
            nVarI.resumeDownloads();
            bVar = new b(getApplicationContext(), nVarI, z10, null, cls);
            map.put(cls, bVar);
        }
        this.f60215f = bVar;
        bVar.attachService(this);
    }

    @Override // android.app.Service
    public void onDestroy() {
        this.f60220k = true;
        ((b) Assertions.checkNotNull(this.f60215f)).detachService(this);
        c cVar = this.f60211a;
        if (cVar != null) {
            cVar.stopPeriodicUpdates();
        }
    }

    @Override // android.app.Service
    public int onStartCommand(@Nullable Intent intent, int i10, int i11) {
        String action;
        String stringExtra;
        n nVar;
        c cVar;
        this.f60216g = i11;
        this.f60218i = false;
        if (intent != null) {
            action = intent.getAction();
            stringExtra = intent.getStringExtra("content_id");
            this.f60217h |= intent.getBooleanExtra("foreground", false) || "io.bidmachine.media3.exoplayer.downloadService.action.RESTART".equals(action);
        } else {
            action = null;
            stringExtra = null;
        }
        if (action == null) {
            action = "io.bidmachine.media3.exoplayer.downloadService.action.INIT";
        }
        nVar = ((b) Assertions.checkNotNull(this.f60215f)).f60222b;
        switch (action) {
            case "io.bidmachine.media3.exoplayer.downloadService.action.ADD_DOWNLOAD":
                DownloadRequest downloadRequest = (DownloadRequest) ((Intent) Assertions.checkNotNull(intent)).getParcelableExtra(androidx.media3.exoplayer.offline.DownloadService.KEY_DOWNLOAD_REQUEST);
                if (downloadRequest != null) {
                    nVar.addDownload(downloadRequest, intent.getIntExtra(androidx.media3.exoplayer.offline.DownloadService.KEY_STOP_REASON, 0));
                    break;
                } else {
                    Log.e("DownloadService", "Ignored ADD_DOWNLOAD: Missing download_request extra");
                    break;
                }
                break;
            case "io.bidmachine.media3.exoplayer.downloadService.action.PAUSE_DOWNLOADS":
                nVar.pauseDownloads();
                break;
            case "io.bidmachine.media3.exoplayer.downloadService.action.RESUME_DOWNLOADS":
                nVar.resumeDownloads();
                break;
            case "io.bidmachine.media3.exoplayer.downloadService.action.SET_STOP_REASON":
                if (!((Intent) Assertions.checkNotNull(intent)).hasExtra(androidx.media3.exoplayer.offline.DownloadService.KEY_STOP_REASON)) {
                    Log.e("DownloadService", "Ignored SET_STOP_REASON: Missing stop_reason extra");
                    break;
                } else {
                    nVar.setStopReason(stringExtra, intent.getIntExtra(androidx.media3.exoplayer.offline.DownloadService.KEY_STOP_REASON, 0));
                    break;
                }
                break;
            case "io.bidmachine.media3.exoplayer.downloadService.action.REMOVE_ALL_DOWNLOADS":
                nVar.removeAllDownloads();
                break;
            case "io.bidmachine.media3.exoplayer.downloadService.action.RESTART":
            case "io.bidmachine.media3.exoplayer.downloadService.action.INIT":
                break;
            case "io.bidmachine.media3.exoplayer.downloadService.action.SET_REQUIREMENTS":
                Requirements requirements = (Requirements) ((Intent) Assertions.checkNotNull(intent)).getParcelableExtra(androidx.media3.exoplayer.offline.DownloadService.KEY_REQUIREMENTS);
                if (requirements != null) {
                    nVar.setRequirements(requirements);
                    break;
                } else {
                    Log.e("DownloadService", "Ignored SET_REQUIREMENTS: Missing requirements extra");
                    break;
                }
                break;
            case "io.bidmachine.media3.exoplayer.downloadService.action.REMOVE_DOWNLOAD":
                if (stringExtra != null) {
                    nVar.removeDownload(stringExtra);
                    break;
                } else {
                    Log.e("DownloadService", "Ignored REMOVE_DOWNLOAD: Missing content_id extra");
                    break;
                }
                break;
            default:
                Log.e("DownloadService", "Ignored unrecognized action: " + action);
                break;
        }
        if (Util.f58026a >= 26 && this.f60217h && (cVar = this.f60211a) != null) {
            cVar.showNotificationIfNotAlready();
        }
        this.f60219j = false;
        if (nVar.isIdle()) {
            s();
        }
        return 1;
    }

    @Override // android.app.Service
    public void onTaskRemoved(Intent intent) {
        this.f60218i = true;
    }

    public static Intent buildAddDownloadIntent(Context context, Class<? extends DownloadService> cls, DownloadRequest downloadRequest, int i10, boolean z10) {
        return l(context, cls, "io.bidmachine.media3.exoplayer.downloadService.action.ADD_DOWNLOAD", z10).putExtra(androidx.media3.exoplayer.offline.DownloadService.KEY_DOWNLOAD_REQUEST, downloadRequest).putExtra(androidx.media3.exoplayer.offline.DownloadService.KEY_STOP_REASON, i10);
    }

    public static void sendAddDownload(Context context, Class<? extends DownloadService> cls, DownloadRequest downloadRequest, int i10, boolean z10) {
        t(context, buildAddDownloadIntent(context, cls, downloadRequest, i10, z10), z10);
    }
}
