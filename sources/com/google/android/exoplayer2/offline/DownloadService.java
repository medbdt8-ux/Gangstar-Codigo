package com.google.android.exoplayer2.offline;

import android.app.Notification;
import android.app.NotificationManager;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.offline.d;
import com.google.android.exoplayer2.scheduler.Requirements;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.NotificationUtil;
import com.google.android.exoplayer2.util.Util;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public abstract class DownloadService extends Service {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final HashMap f23404l = new HashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f23405a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f23406b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f23407c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f23408e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private b f23409f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f23410g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f23411h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f23412i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f23413j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f23414k;

    /* JADX INFO: Access modifiers changed from: private */
    static final class b implements d.InterfaceC0310d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f23415a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final d f23416b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final boolean f23417c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final Class f23418d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private DownloadService f23419e;

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void c(DownloadService downloadService) {
            downloadService.r(this.f23416b.getCurrentDownloads());
        }

        private void d() {
            if (this.f23417c) {
                try {
                    Util.startForegroundService(this.f23415a, DownloadService.k(this.f23415a, this.f23418d, "com.google.android.exoplayer.downloadService.action.RESTART"));
                    return;
                } catch (IllegalStateException unused) {
                    Log.w("DownloadService", "Failed to restart (foreground launch restriction)");
                    return;
                }
            }
            try {
                this.f23415a.startService(DownloadService.k(this.f23415a, this.f23418d, com.mbridge.msdk.playercommon.exoplayer2.offline.DownloadService.ACTION_INIT));
            } catch (IllegalStateException unused2) {
                Log.w("DownloadService", "Failed to restart (process is idle)");
            }
        }

        private boolean e() {
            DownloadService downloadService = this.f23419e;
            return downloadService == null || downloadService.n();
        }

        public void attachService(final DownloadService downloadService) {
            Assertions.checkState(this.f23419e == null);
            this.f23419e = downloadService;
            if (this.f23416b.isInitialized()) {
                Util.createHandlerForCurrentOrMainLooper().postAtFrontOfQueue(new Runnable() { // from class: com.google.android.exoplayer2.offline.f
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f23489a.c(downloadService);
                    }
                });
            }
        }

        public void detachService(DownloadService downloadService) {
            Assertions.checkState(this.f23419e == downloadService);
            this.f23419e = null;
        }

        @Override // com.google.android.exoplayer2.offline.d.InterfaceC0310d
        public void onDownloadChanged(d dVar, com.google.android.exoplayer2.offline.b bVar, @Nullable Exception exc) {
            DownloadService downloadService = this.f23419e;
            if (downloadService != null) {
                downloadService.p(bVar);
            }
            if (e() && DownloadService.o(bVar.f23438b)) {
                Log.w("DownloadService", "DownloadService wasn't running. Restarting.");
                d();
            }
        }

        @Override // com.google.android.exoplayer2.offline.d.InterfaceC0310d
        public void onDownloadRemoved(d dVar, com.google.android.exoplayer2.offline.b bVar) {
            DownloadService downloadService = this.f23419e;
            if (downloadService != null) {
                downloadService.q();
            }
        }

        @Override // com.google.android.exoplayer2.offline.d.InterfaceC0310d
        public /* bridge */ /* synthetic */ void onDownloadsPausedChanged(d dVar, boolean z10) {
            super.onDownloadsPausedChanged(dVar, z10);
        }

        @Override // com.google.android.exoplayer2.offline.d.InterfaceC0310d
        public final void onIdle(d dVar) {
            DownloadService downloadService = this.f23419e;
            if (downloadService != null) {
                downloadService.s();
            }
        }

        @Override // com.google.android.exoplayer2.offline.d.InterfaceC0310d
        public void onInitialized(d dVar) {
            DownloadService downloadService = this.f23419e;
            if (downloadService != null) {
                downloadService.r(dVar.getCurrentDownloads());
            }
        }

        @Override // com.google.android.exoplayer2.offline.d.InterfaceC0310d
        public void onRequirementsStateChanged(d dVar, Requirements requirements, int i10) {
            updateScheduler();
        }

        @Override // com.google.android.exoplayer2.offline.d.InterfaceC0310d
        public void onWaitingForRequirementsChanged(d dVar, boolean z10) {
            if (z10 || dVar.getDownloadsPaused() || !e()) {
                return;
            }
            List<com.google.android.exoplayer2.offline.b> currentDownloads = dVar.getCurrentDownloads();
            for (int i10 = 0; i10 < currentDownloads.size(); i10++) {
                if (currentDownloads.get(i10).f23438b == 0) {
                    d();
                    return;
                }
            }
        }

        public boolean updateScheduler() {
            return !this.f23416b.isWaitingForRequirements();
        }

        private b(Context context, d dVar, boolean z10, w2.d dVar2, Class cls) {
            this.f23415a = context;
            this.f23416b = dVar;
            this.f23417c = z10;
            this.f23418d = cls;
            dVar.addListener(this);
            updateScheduler();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f23420a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f23421b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Handler f23422c = new Handler(Looper.getMainLooper());

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f23423d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f23424e;

        public c(int i10, long j10) {
            this.f23420a = i10;
            this.f23421b = j10;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void b() {
            d dVar = ((b) Assertions.checkNotNull(DownloadService.this.f23409f)).f23416b;
            Notification notificationJ = DownloadService.this.j(dVar.getCurrentDownloads(), dVar.getNotMetRequirements());
            if (this.f23424e) {
                ((NotificationManager) DownloadService.this.getSystemService("notification")).notify(this.f23420a, notificationJ);
            } else {
                DownloadService.this.startForeground(this.f23420a, notificationJ);
                this.f23424e = true;
            }
            if (this.f23423d) {
                this.f23422c.removeCallbacksAndMessages(null);
                this.f23422c.postDelayed(new Runnable() { // from class: com.google.android.exoplayer2.offline.g
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f23491a.b();
                    }
                }, this.f23421b);
            }
        }

        public void invalidate() {
            if (this.f23424e) {
                b();
            }
        }

        public void showNotificationIfNotAlready() {
            if (this.f23424e) {
                return;
            }
            b();
        }

        public void startPeriodicUpdates() {
            this.f23423d = true;
            b();
        }

        public void stopPeriodicUpdates() {
            this.f23423d = false;
            this.f23422c.removeCallbacksAndMessages(null);
        }
    }

    public static Intent buildAddDownloadIntent(Context context, Class<? extends DownloadService> cls, DownloadRequest downloadRequest, boolean z10) {
        return buildAddDownloadIntent(context, cls, downloadRequest, 0, z10);
    }

    public static Intent buildPauseDownloadsIntent(Context context, Class<? extends DownloadService> cls, boolean z10) {
        return l(context, cls, "com.google.android.exoplayer.downloadService.action.PAUSE_DOWNLOADS", z10);
    }

    public static Intent buildRemoveAllDownloadsIntent(Context context, Class<? extends DownloadService> cls, boolean z10) {
        return l(context, cls, "com.google.android.exoplayer.downloadService.action.REMOVE_ALL_DOWNLOADS", z10);
    }

    public static Intent buildRemoveDownloadIntent(Context context, Class<? extends DownloadService> cls, String str, boolean z10) {
        return l(context, cls, "com.google.android.exoplayer.downloadService.action.REMOVE_DOWNLOAD", z10).putExtra("content_id", str);
    }

    public static Intent buildResumeDownloadsIntent(Context context, Class<? extends DownloadService> cls, boolean z10) {
        return l(context, cls, "com.google.android.exoplayer.downloadService.action.RESUME_DOWNLOADS", z10);
    }

    public static Intent buildSetRequirementsIntent(Context context, Class<? extends DownloadService> cls, Requirements requirements, boolean z10) {
        return l(context, cls, "com.google.android.exoplayer.downloadService.action.SET_REQUIREMENTS", z10).putExtra(androidx.media3.exoplayer.offline.DownloadService.KEY_REQUIREMENTS, requirements);
    }

    public static Intent buildSetStopReasonIntent(Context context, Class<? extends DownloadService> cls, @Nullable String str, int i10, boolean z10) {
        return l(context, cls, "com.google.android.exoplayer.downloadService.action.SET_STOP_REASON", z10).putExtra("content_id", str).putExtra(androidx.media3.exoplayer.offline.DownloadService.KEY_STOP_REASON, i10);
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
        return this.f23413j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean o(int i10) {
        return i10 == 2 || i10 == 5 || i10 == 7;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void p(com.google.android.exoplayer2.offline.b bVar) {
        if (this.f23405a != null) {
            if (o(bVar.f23438b)) {
                this.f23405a.startPeriodicUpdates();
            } else {
                this.f23405a.invalidate();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void q() {
        c cVar = this.f23405a;
        if (cVar != null) {
            cVar.invalidate();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void r(List list) {
        if (this.f23405a != null) {
            for (int i10 = 0; i10 < list.size(); i10++) {
                if (o(((com.google.android.exoplayer2.offline.b) list.get(i10)).f23438b)) {
                    this.f23405a.startPeriodicUpdates();
                    return;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void s() {
        c cVar = this.f23405a;
        if (cVar != null) {
            cVar.stopPeriodicUpdates();
        }
        if (((b) Assertions.checkNotNull(this.f23409f)).updateScheduler()) {
            if (Util.f25287a >= 28 || !this.f23412i) {
                this.f23413j |= stopSelfResult(this.f23410g);
            } else {
                stopSelf();
                this.f23413j = true;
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
        context.startService(k(context, cls, com.mbridge.msdk.playercommon.exoplayer2.offline.DownloadService.ACTION_INIT));
    }

    public static void startForeground(Context context, Class<? extends DownloadService> cls) {
        Util.startForegroundService(context, l(context, cls, com.mbridge.msdk.playercommon.exoplayer2.offline.DownloadService.ACTION_INIT, true));
    }

    private static void t(Context context, Intent intent, boolean z10) {
        if (z10) {
            Util.startForegroundService(context, intent);
        } else {
            context.startService(intent);
        }
    }

    protected abstract d i();

    protected abstract Notification j(List list, int i10);

    protected abstract w2.d m();

    @Override // android.app.Service
    @Nullable
    public final IBinder onBind(Intent intent) {
        throw new UnsupportedOperationException();
    }

    @Override // android.app.Service
    public void onCreate() {
        String str = this.f23406b;
        if (str != null) {
            NotificationUtil.createNotificationChannel(this, str, this.f23407c, this.f23408e, 2);
        }
        Class<?> cls = getClass();
        HashMap map = f23404l;
        b bVar = (b) map.get(cls);
        if (bVar == null) {
            boolean z10 = this.f23405a != null;
            boolean z11 = Util.f25287a < 31;
            if (z10 && z11) {
                m();
            }
            d dVarI = i();
            dVarI.resumeDownloads();
            bVar = new b(getApplicationContext(), dVarI, z10, null, cls);
            map.put(cls, bVar);
        }
        this.f23409f = bVar;
        bVar.attachService(this);
    }

    @Override // android.app.Service
    public void onDestroy() {
        this.f23414k = true;
        ((b) Assertions.checkNotNull(this.f23409f)).detachService(this);
        c cVar = this.f23405a;
        if (cVar != null) {
            cVar.stopPeriodicUpdates();
        }
    }

    @Override // android.app.Service
    public int onStartCommand(@Nullable Intent intent, int i10, int i11) {
        String action;
        String stringExtra;
        d dVar;
        c cVar;
        this.f23410g = i11;
        this.f23412i = false;
        if (intent != null) {
            action = intent.getAction();
            stringExtra = intent.getStringExtra("content_id");
            this.f23411h |= intent.getBooleanExtra("foreground", false) || "com.google.android.exoplayer.downloadService.action.RESTART".equals(action);
        } else {
            action = null;
            stringExtra = null;
        }
        if (action == null) {
            action = com.mbridge.msdk.playercommon.exoplayer2.offline.DownloadService.ACTION_INIT;
        }
        dVar = ((b) Assertions.checkNotNull(this.f23409f)).f23416b;
        switch (action) {
            case "com.google.android.exoplayer.downloadService.action.ADD_DOWNLOAD":
                DownloadRequest downloadRequest = (DownloadRequest) ((Intent) Assertions.checkNotNull(intent)).getParcelableExtra(androidx.media3.exoplayer.offline.DownloadService.KEY_DOWNLOAD_REQUEST);
                if (downloadRequest != null) {
                    dVar.addDownload(downloadRequest, intent.getIntExtra(androidx.media3.exoplayer.offline.DownloadService.KEY_STOP_REASON, 0));
                    break;
                } else {
                    Log.e("DownloadService", "Ignored ADD_DOWNLOAD: Missing download_request extra");
                    break;
                }
                break;
            case "com.google.android.exoplayer.downloadService.action.RESUME_DOWNLOADS":
                dVar.resumeDownloads();
                break;
            case "com.google.android.exoplayer.downloadService.action.RESTART":
            case "com.google.android.exoplayer.downloadService.action.INIT":
                break;
            case "com.google.android.exoplayer.downloadService.action.REMOVE_ALL_DOWNLOADS":
                dVar.removeAllDownloads();
                break;
            case "com.google.android.exoplayer.downloadService.action.SET_REQUIREMENTS":
                Requirements requirements = (Requirements) ((Intent) Assertions.checkNotNull(intent)).getParcelableExtra(androidx.media3.exoplayer.offline.DownloadService.KEY_REQUIREMENTS);
                if (requirements != null) {
                    dVar.setRequirements(requirements);
                    break;
                } else {
                    Log.e("DownloadService", "Ignored SET_REQUIREMENTS: Missing requirements extra");
                    break;
                }
                break;
            case "com.google.android.exoplayer.downloadService.action.PAUSE_DOWNLOADS":
                dVar.pauseDownloads();
                break;
            case "com.google.android.exoplayer.downloadService.action.SET_STOP_REASON":
                if (!((Intent) Assertions.checkNotNull(intent)).hasExtra(androidx.media3.exoplayer.offline.DownloadService.KEY_STOP_REASON)) {
                    Log.e("DownloadService", "Ignored SET_STOP_REASON: Missing stop_reason extra");
                    break;
                } else {
                    dVar.setStopReason(stringExtra, intent.getIntExtra(androidx.media3.exoplayer.offline.DownloadService.KEY_STOP_REASON, 0));
                    break;
                }
                break;
            case "com.google.android.exoplayer.downloadService.action.REMOVE_DOWNLOAD":
                if (stringExtra != null) {
                    dVar.removeDownload(stringExtra);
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
        if (Util.f25287a >= 26 && this.f23411h && (cVar = this.f23405a) != null) {
            cVar.showNotificationIfNotAlready();
        }
        this.f23413j = false;
        if (dVar.isIdle()) {
            s();
        }
        return 1;
    }

    @Override // android.app.Service
    public void onTaskRemoved(Intent intent) {
        this.f23412i = true;
    }

    public static Intent buildAddDownloadIntent(Context context, Class<? extends DownloadService> cls, DownloadRequest downloadRequest, int i10, boolean z10) {
        return l(context, cls, "com.google.android.exoplayer.downloadService.action.ADD_DOWNLOAD", z10).putExtra(androidx.media3.exoplayer.offline.DownloadService.KEY_DOWNLOAD_REQUEST, downloadRequest).putExtra(androidx.media3.exoplayer.offline.DownloadService.KEY_STOP_REASON, i10);
    }

    public static void sendAddDownload(Context context, Class<? extends DownloadService> cls, DownloadRequest downloadRequest, int i10, boolean z10) {
        t(context, buildAddDownloadIntent(context, cls, downloadRequest, i10, z10), z10);
    }
}
