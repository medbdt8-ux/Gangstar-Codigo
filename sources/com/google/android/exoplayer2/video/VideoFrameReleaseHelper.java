package com.google.android.exoplayer2.video;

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
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.Util;

/* JADX INFO: loaded from: classes5.dex */
public final class VideoFrameReleaseHelper {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b f25462a = new b();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f25463b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final VSyncSampler f25464c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f25465d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Surface f25466e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f25467f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f25468g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private float f25469h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private float f25470i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f25471j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f25472k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private long f25473l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private long f25474m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private long f25475n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private long f25476o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private long f25477p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private long f25478q;

    @RequiresApi(30)
    private static final class Api30 {
        @DoNotInline
        public static void setSurfaceFrameRate(Surface surface, float f10) {
            try {
                surface.setFrameRate(f10, f10 == 0.0f ? 0 : 1);
            } catch (IllegalStateException e10) {
                Log.e("VideoFrameReleaseHelper", "Failed to call Surface.setFrameRate", e10);
            }
        }
    }

    private static final class DisplayHelperV16 implements a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final WindowManager f25479a;

        private DisplayHelperV16(WindowManager windowManager) {
            this.f25479a = windowManager;
        }

        @Nullable
        public static a maybeBuildNewInstance(Context context) {
            WindowManager windowManager = (WindowManager) context.getSystemService("window");
            if (windowManager != null) {
                return new DisplayHelperV16(windowManager);
            }
            return null;
        }

        @Override // com.google.android.exoplayer2.video.VideoFrameReleaseHelper.a
        public void register(a.InterfaceC0321a interfaceC0321a) {
            interfaceC0321a.onDefaultDisplayChanged(this.f25479a.getDefaultDisplay());
        }

        @Override // com.google.android.exoplayer2.video.VideoFrameReleaseHelper.a
        public void unregister() {
        }
    }

    @RequiresApi(17)
    private static final class DisplayHelperV17 implements a, DisplayManager.DisplayListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final DisplayManager f25480a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private a.InterfaceC0321a f25481b;

        private DisplayHelperV17(DisplayManager displayManager) {
            this.f25480a = displayManager;
        }

        private Display a() {
            return this.f25480a.getDisplay(0);
        }

        @Nullable
        public static a maybeBuildNewInstance(Context context) {
            DisplayManager displayManager = (DisplayManager) context.getSystemService("display");
            if (displayManager != null) {
                return new DisplayHelperV17(displayManager);
            }
            return null;
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayAdded(int i10) {
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayChanged(int i10) {
            a.InterfaceC0321a interfaceC0321a = this.f25481b;
            if (interfaceC0321a == null || i10 != 0) {
                return;
            }
            interfaceC0321a.onDefaultDisplayChanged(a());
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayRemoved(int i10) {
        }

        @Override // com.google.android.exoplayer2.video.VideoFrameReleaseHelper.a
        public void register(a.InterfaceC0321a interfaceC0321a) {
            this.f25481b = interfaceC0321a;
            this.f25480a.registerDisplayListener(this, Util.createHandlerForCurrentLooper());
            interfaceC0321a.onDefaultDisplayChanged(a());
        }

        @Override // com.google.android.exoplayer2.video.VideoFrameReleaseHelper.a
        public void unregister() {
            this.f25480a.unregisterDisplayListener(this);
            this.f25481b = null;
        }
    }

    private static final class VSyncSampler implements Choreographer.FrameCallback, Handler.Callback {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final VSyncSampler f25482g = new VSyncSampler();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public volatile long f25483a = -9223372036854775807L;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Handler f25484b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final HandlerThread f25485c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Choreographer f25486e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f25487f;

        private VSyncSampler() {
            HandlerThread handlerThread = new HandlerThread("ExoPlayer:FrameReleaseChoreographer");
            this.f25485c = handlerThread;
            handlerThread.start();
            Handler handlerCreateHandler = Util.createHandler(handlerThread.getLooper(), this);
            this.f25484b = handlerCreateHandler;
            handlerCreateHandler.sendEmptyMessage(0);
        }

        private void a() {
            Choreographer choreographer = this.f25486e;
            if (choreographer != null) {
                int i10 = this.f25487f + 1;
                this.f25487f = i10;
                if (i10 == 1) {
                    choreographer.postFrameCallback(this);
                }
            }
        }

        private void b() {
            try {
                this.f25486e = Choreographer.getInstance();
            } catch (RuntimeException e10) {
                Log.w("VideoFrameReleaseHelper", "Vsync sampling disabled due to platform error", e10);
            }
        }

        private void c() {
            Choreographer choreographer = this.f25486e;
            if (choreographer != null) {
                int i10 = this.f25487f - 1;
                this.f25487f = i10;
                if (i10 == 0) {
                    choreographer.removeFrameCallback(this);
                    this.f25483a = -9223372036854775807L;
                }
            }
        }

        public static VSyncSampler getInstance() {
            return f25482g;
        }

        public void addObserver() {
            this.f25484b.sendEmptyMessage(1);
        }

        @Override // android.view.Choreographer.FrameCallback
        public void doFrame(long j10) {
            this.f25483a = j10;
            ((Choreographer) Assertions.checkNotNull(this.f25486e)).postFrameCallbackDelayed(this, 500L);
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
            this.f25484b.sendEmptyMessage(2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    interface a {

        /* JADX INFO: renamed from: com.google.android.exoplayer2.video.VideoFrameReleaseHelper$a$a, reason: collision with other inner class name */
        public interface InterfaceC0321a {
            void onDefaultDisplayChanged(@Nullable Display display);
        }

        void register(InterfaceC0321a interfaceC0321a);

        void unregister();
    }

    public VideoFrameReleaseHelper(@Nullable Context context) {
        a aVarE = e(context);
        this.f25463b = aVarE;
        this.f25464c = aVarE != null ? VSyncSampler.getInstance() : null;
        this.f25472k = -9223372036854775807L;
        this.f25473l = -9223372036854775807L;
        this.f25467f = -1.0f;
        this.f25470i = 1.0f;
        this.f25471j = 0;
    }

    private static boolean b(long j10, long j11) {
        return Math.abs(j10 - j11) <= 20000000;
    }

    private void c() {
        Surface surface;
        if (Util.f25287a < 30 || (surface = this.f25466e) == null || this.f25471j == Integer.MIN_VALUE || this.f25469h == 0.0f) {
            return;
        }
        this.f25469h = 0.0f;
        Api30.setSurfaceFrameRate(surface, 0.0f);
    }

    private static long d(long j10, long j11, long j12) {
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

    private static a e(Context context) {
        if (context == null) {
            return null;
        }
        Context applicationContext = context.getApplicationContext();
        a aVarMaybeBuildNewInstance = Util.f25287a >= 17 ? DisplayHelperV17.maybeBuildNewInstance(applicationContext) : null;
        return aVarMaybeBuildNewInstance == null ? DisplayHelperV16.maybeBuildNewInstance(applicationContext) : aVarMaybeBuildNewInstance;
    }

    private void f() {
        this.f25474m = 0L;
        this.f25477p = -1L;
        this.f25475n = -1L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g(Display display) {
        if (display != null) {
            long refreshRate = (long) (1.0E9d / ((double) display.getRefreshRate()));
            this.f25472k = refreshRate;
            this.f25473l = (refreshRate * 80) / 100;
        } else {
            Log.w("VideoFrameReleaseHelper", "Unable to query display refresh rate");
            this.f25472k = -9223372036854775807L;
            this.f25473l = -9223372036854775807L;
        }
    }

    private void h() {
        if (Util.f25287a < 30 || this.f25466e == null) {
            return;
        }
        float frameRate = this.f25462a.isSynced() ? this.f25462a.getFrameRate() : this.f25467f;
        float f10 = this.f25468g;
        if (frameRate == f10) {
            return;
        }
        if (frameRate != -1.0f && f10 != -1.0f) {
            if (Math.abs(frameRate - this.f25468g) < ((!this.f25462a.isSynced() || this.f25462a.getMatchingFrameDurationSumNs() < 5000000000L) ? 1.0f : 0.02f)) {
                return;
            }
        } else if (frameRate == -1.0f && this.f25462a.getFramesWithoutSyncCount() < 30) {
            return;
        }
        this.f25468g = frameRate;
        i(false);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void i(boolean r4) {
        /*
            r3 = this;
            int r0 = com.google.android.exoplayer2.util.Util.f25287a
            r1 = 30
            if (r0 < r1) goto L30
            android.view.Surface r0 = r3.f25466e
            if (r0 == 0) goto L30
            int r1 = r3.f25471j
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r1 != r2) goto L11
            goto L30
        L11:
            boolean r1 = r3.f25465d
            if (r1 == 0) goto L21
            float r1 = r3.f25468g
            r2 = -1082130432(0xffffffffbf800000, float:-1.0)
            int r2 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r2 == 0) goto L21
            float r2 = r3.f25470i
            float r1 = r1 * r2
            goto L22
        L21:
            r1 = 0
        L22:
            if (r4 != 0) goto L2b
            float r4 = r3.f25469h
            int r4 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r4 != 0) goto L2b
            return
        L2b:
            r3.f25469h = r1
            com.google.android.exoplayer2.video.VideoFrameReleaseHelper.Api30.setSurfaceFrameRate(r0, r1)
        L30:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.video.VideoFrameReleaseHelper.i(boolean):void");
    }

    public long adjustReleaseTime(long j10) {
        long j11;
        if (this.f25477p == -1 || !this.f25462a.isSynced()) {
            j11 = j10;
        } else {
            long frameDurationNs = this.f25478q + ((long) ((this.f25462a.getFrameDurationNs() * (this.f25474m - this.f25477p)) / this.f25470i));
            if (b(j10, frameDurationNs)) {
                j11 = frameDurationNs;
            } else {
                f();
                j11 = j10;
            }
        }
        this.f25475n = this.f25474m;
        this.f25476o = j11;
        VSyncSampler vSyncSampler = this.f25464c;
        if (vSyncSampler == null || this.f25472k == -9223372036854775807L) {
            return j11;
        }
        long j12 = vSyncSampler.f25483a;
        return j12 == -9223372036854775807L ? j11 : d(j11, j12, this.f25472k) - this.f25473l;
    }

    public void onFormatChanged(float f10) {
        this.f25467f = f10;
        this.f25462a.reset();
        h();
    }

    public void onNextFrame(long j10) {
        long j11 = this.f25475n;
        if (j11 != -1) {
            this.f25477p = j11;
            this.f25478q = this.f25476o;
        }
        this.f25474m++;
        this.f25462a.onNextFrame(j10 * 1000);
        h();
    }

    public void onPlaybackSpeed(float f10) {
        this.f25470i = f10;
        f();
        i(false);
    }

    public void onPositionReset() {
        f();
    }

    public void onStarted() {
        this.f25465d = true;
        f();
        if (this.f25463b != null) {
            ((VSyncSampler) Assertions.checkNotNull(this.f25464c)).addObserver();
            this.f25463b.register(new a.InterfaceC0321a() { // from class: com.google.android.exoplayer2.video.e
                @Override // com.google.android.exoplayer2.video.VideoFrameReleaseHelper.a.InterfaceC0321a
                public final void onDefaultDisplayChanged(Display display) {
                    this.f25502a.g(display);
                }
            });
        }
        i(false);
    }

    public void onStopped() {
        this.f25465d = false;
        a aVar = this.f25463b;
        if (aVar != null) {
            aVar.unregister();
            ((VSyncSampler) Assertions.checkNotNull(this.f25464c)).removeObserver();
        }
        c();
    }

    public void onSurfaceChanged(@Nullable Surface surface) {
        if (surface instanceof PlaceholderSurface) {
            surface = null;
        }
        if (this.f25466e == surface) {
            return;
        }
        c();
        this.f25466e = surface;
        i(true);
    }

    public void setChangeFrameRateStrategy(int i10) {
        if (this.f25471j == i10) {
            return;
        }
        this.f25471j = i10;
        i(true);
    }
}
