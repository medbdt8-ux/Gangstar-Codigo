package io.odeeo.internal.t0;

import android.content.Context;
import android.hardware.display.DisplayManager;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.view.Choreographer;
import android.view.Display;
import android.view.Surface;
import android.view.WindowManager;
import androidx.annotation.DoNotInline;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import io.odeeo.internal.s0.g0;
import io.odeeo.internal.s0.p;

/* JADX INFO: loaded from: classes10.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final io.odeeo.internal.t0.e f75204a = new io.odeeo.internal.t0.e();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final b f75205b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public final e f75206c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f75207d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public Surface f75208e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f75209f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f75210g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f75211h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f75212i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f75213j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f75214k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f75215l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f75216m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public long f75217n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public long f75218o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public long f75219p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public long f75220q;

    @RequiresApi(30)
    public static final class a {
        @DoNotInline
        public static void setSurfaceFrameRate(Surface surface, float f10) {
            try {
                surface.setFrameRate(f10, f10 == 0.0f ? 0 : 1);
            } catch (IllegalStateException e10) {
                p.e("VideoFrameReleaseHelper", "Failed to call Surface.setFrameRate", e10);
            }
        }
    }

    public interface b {

        public interface a {
            void onDefaultDisplayChanged(@Nullable Display display);
        }

        void register(a aVar);

        void unregister();
    }

    public static final class c implements b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final WindowManager f75221a;

        public c(WindowManager windowManager) {
            this.f75221a = windowManager;
        }

        @Nullable
        public static b maybeBuildNewInstance(Context context) {
            WindowManager windowManager = (WindowManager) context.getSystemService("window");
            if (windowManager != null) {
                return new c(windowManager);
            }
            return null;
        }

        @Override // io.odeeo.internal.t0.k.b
        public void register(b.a aVar) {
            aVar.onDefaultDisplayChanged(this.f75221a.getDefaultDisplay());
        }

        @Override // io.odeeo.internal.t0.k.b
        public void unregister() {
        }
    }

    @RequiresApi(17)
    public static final class d implements b, DisplayManager.DisplayListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final DisplayManager f75222a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Nullable
        public b.a f75223b;

        public d(DisplayManager displayManager) {
            this.f75222a = displayManager;
        }

        @Nullable
        public static b maybeBuildNewInstance(Context context) {
            DisplayManager displayManager = (DisplayManager) context.getSystemService("display");
            if (displayManager != null) {
                return new d(displayManager);
            }
            return null;
        }

        public final Display a() {
            return this.f75222a.getDisplay(0);
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayAdded(int i10) {
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayChanged(int i10) {
            b.a aVar = this.f75223b;
            if (aVar == null || i10 != 0) {
                return;
            }
            aVar.onDefaultDisplayChanged(a());
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayRemoved(int i10) {
        }

        @Override // io.odeeo.internal.t0.k.b
        public void register(b.a aVar) {
            this.f75223b = aVar;
            this.f75222a.registerDisplayListener(this, g0.createHandlerForCurrentLooper());
            aVar.onDefaultDisplayChanged(a());
        }

        @Override // io.odeeo.internal.t0.k.b
        public void unregister() {
            this.f75222a.unregisterDisplayListener(this);
            this.f75223b = null;
        }
    }

    public static final class e implements Choreographer.FrameCallback, Handler.Callback {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final e f75224g = new e();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public volatile long f75225a = -9223372036854775807L;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Handler f75226b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final HandlerThread f75227c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public Choreographer f75228e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f75229f;

        public e() {
            HandlerThread handlerThread = new HandlerThread("ExoPlayer:FrameReleaseChoreographer");
            this.f75227c = handlerThread;
            handlerThread.start();
            Handler handlerCreateHandler = g0.createHandler(handlerThread.getLooper(), this);
            this.f75226b = handlerCreateHandler;
            handlerCreateHandler.sendEmptyMessage(0);
        }

        public static e getInstance() {
            return f75224g;
        }

        public final void a() {
            int i10 = this.f75229f + 1;
            this.f75229f = i10;
            if (i10 == 1) {
                ((Choreographer) io.odeeo.internal.s0.a.checkNotNull(this.f75228e)).postFrameCallback(this);
            }
        }

        public void addObserver() {
            this.f75226b.sendEmptyMessage(1);
        }

        public final void b() {
            this.f75228e = Choreographer.getInstance();
        }

        public final void c() {
            int i10 = this.f75229f - 1;
            this.f75229f = i10;
            if (i10 == 0) {
                ((Choreographer) io.odeeo.internal.s0.a.checkNotNull(this.f75228e)).removeFrameCallback(this);
                this.f75225a = -9223372036854775807L;
            }
        }

        @Override // android.view.Choreographer.FrameCallback
        public void doFrame(long j10) {
            this.f75225a = j10;
            ((Choreographer) io.odeeo.internal.s0.a.checkNotNull(this.f75228e)).postFrameCallbackDelayed(this, 500L);
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i10 = message.what;
            if (i10 == 0) {
                b();
                return true;
            }
            if (i10 == 1) {
                a();
                return true;
            }
            if (i10 != 2) {
                return false;
            }
            c();
            return true;
        }

        public void removeObserver() {
            this.f75226b.sendEmptyMessage(2);
        }
    }

    public k(@Nullable Context context) {
        b bVarA = a(context);
        this.f75205b = bVarA;
        this.f75206c = bVarA != null ? e.getInstance() : null;
        this.f75214k = -9223372036854775807L;
        this.f75215l = -9223372036854775807L;
        this.f75209f = -1.0f;
        this.f75212i = 1.0f;
        this.f75213j = 0;
    }

    public static boolean a(long j10, long j11) {
        return Math.abs(j10 - j11) <= 20000000;
    }

    public long adjustReleaseTime(long j10) {
        long j11;
        if (this.f75219p == -1 || !this.f75204a.isSynced()) {
            j11 = j10;
        } else {
            long frameDurationNs = this.f75220q + ((long) ((this.f75204a.getFrameDurationNs() * (this.f75216m - this.f75219p)) / this.f75212i));
            if (a(j10, frameDurationNs)) {
                j11 = frameDurationNs;
            } else {
                b();
                j11 = j10;
            }
        }
        this.f75217n = this.f75216m;
        this.f75218o = j11;
        e eVar = this.f75206c;
        if (eVar == null || this.f75214k == -9223372036854775807L) {
            return j11;
        }
        long j12 = eVar.f75225a;
        return j12 == -9223372036854775807L ? j11 : a(j11, j12, this.f75214k) - this.f75215l;
    }

    public final void b() {
        this.f75216m = 0L;
        this.f75219p = -1L;
        this.f75217n = -1L;
    }

    public final void c() {
        if (g0.f74881a < 30 || this.f75208e == null) {
            return;
        }
        float frameRate = this.f75204a.isSynced() ? this.f75204a.getFrameRate() : this.f75209f;
        float f10 = this.f75210g;
        if (frameRate == f10) {
            return;
        }
        if (frameRate != -1.0f && f10 != -1.0f) {
            if (Math.abs(frameRate - this.f75210g) < ((!this.f75204a.isSynced() || this.f75204a.getMatchingFrameDurationSumNs() < 5000000000L) ? 1.0f : 0.02f)) {
                return;
            }
        } else if (frameRate == -1.0f && this.f75204a.getFramesWithoutSyncCount() < 30) {
            return;
        }
        this.f75210g = frameRate;
        a(false);
    }

    public void onDisabled() {
        b bVar = this.f75205b;
        if (bVar != null) {
            bVar.unregister();
            ((e) io.odeeo.internal.s0.a.checkNotNull(this.f75206c)).removeObserver();
        }
    }

    public void onEnabled() {
        if (this.f75205b != null) {
            ((e) io.odeeo.internal.s0.a.checkNotNull(this.f75206c)).addObserver();
            this.f75205b.register(new b.a() { // from class: bc.b
                @Override // io.odeeo.internal.t0.k.b.a
                public final void onDefaultDisplayChanged(Display display) {
                    this.f4963a.a(display);
                }
            });
        }
    }

    public void onFormatChanged(float f10) {
        this.f75209f = f10;
        this.f75204a.reset();
        c();
    }

    public void onNextFrame(long j10) {
        long j11 = this.f75217n;
        if (j11 != -1) {
            this.f75219p = j11;
            this.f75220q = this.f75218o;
        }
        this.f75216m++;
        this.f75204a.onNextFrame(j10 * 1000);
        c();
    }

    public void onPlaybackSpeed(float f10) {
        this.f75212i = f10;
        b();
        a(false);
    }

    public void onPositionReset() {
        b();
    }

    public void onStarted() {
        this.f75207d = true;
        b();
        a(false);
    }

    public void onStopped() {
        this.f75207d = false;
        a();
    }

    public void onSurfaceChanged(@Nullable Surface surface) {
        if (surface instanceof io.odeeo.internal.t0.d) {
            surface = null;
        }
        if (this.f75208e == surface) {
            return;
        }
        a();
        this.f75208e = surface;
        a(true);
    }

    public void setChangeFrameRateStrategy(int i10) {
        if (this.f75213j == i10) {
            return;
        }
        this.f75213j = i10;
        a(true);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a(boolean r4) {
        /*
            r3 = this;
            int r0 = io.odeeo.internal.s0.g0.f74881a
            r1 = 30
            if (r0 < r1) goto L30
            android.view.Surface r0 = r3.f75208e
            if (r0 == 0) goto L30
            int r1 = r3.f75213j
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r1 != r2) goto L11
            goto L30
        L11:
            boolean r1 = r3.f75207d
            if (r1 == 0) goto L21
            float r1 = r3.f75210g
            r2 = -1082130432(0xffffffffbf800000, float:-1.0)
            int r2 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r2 == 0) goto L21
            float r2 = r3.f75212i
            float r1 = r1 * r2
            goto L22
        L21:
            r1 = 0
        L22:
            if (r4 != 0) goto L2b
            float r4 = r3.f75211h
            int r4 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r4 != 0) goto L2b
            return
        L2b:
            r3.f75211h = r1
            io.odeeo.internal.t0.k.a.setSurfaceFrameRate(r0, r1)
        L30:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.odeeo.internal.t0.k.a(boolean):void");
    }

    public final void a() {
        Surface surface;
        if (g0.f74881a < 30 || (surface = this.f75208e) == null || this.f75213j == Integer.MIN_VALUE || this.f75211h == 0.0f) {
            return;
        }
        this.f75211h = 0.0f;
        a.setSurfaceFrameRate(surface, 0.0f);
    }

    public final void a(@Nullable Display display) {
        if (display != null) {
            long refreshRate = (long) (1.0E9d / ((double) display.getRefreshRate()));
            this.f75214k = refreshRate;
            this.f75215l = (refreshRate * 80) / 100;
        } else {
            p.w("VideoFrameReleaseHelper", "Unable to query display refresh rate");
            this.f75214k = -9223372036854775807L;
            this.f75215l = -9223372036854775807L;
        }
    }

    public static long a(long j10, long j11, long j12) {
        long j13;
        long j14 = j11 + (((j10 - j11) / j12) * j12);
        if (j10 <= j14) {
            j13 = j14 - j12;
        } else {
            j14 = j12 + j14;
            j13 = j14;
        }
        return j14 - j10 < j10 - j13 ? j14 : j13;
    }

    @Nullable
    public static b a(@Nullable Context context) {
        if (context == null) {
            return null;
        }
        Context applicationContext = context.getApplicationContext();
        b bVarMaybeBuildNewInstance = g0.f74881a >= 17 ? d.maybeBuildNewInstance(applicationContext) : null;
        return bVarMaybeBuildNewInstance == null ? c.maybeBuildNewInstance(applicationContext) : bVarMaybeBuildNewInstance;
    }
}
