package io.bidmachine.media3.exoplayer.video;

import android.content.Context;
import android.hardware.display.DisplayManager;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.view.Choreographer;
import android.view.Display;
import android.view.Surface;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.common.util.Log;
import io.bidmachine.media3.common.util.Util;

/* JADX INFO: loaded from: classes9.dex */
public final class VideoFrameReleaseHelper {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final h f61174a = new h();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f61175b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final VSyncSampler f61176c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f61177d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Surface f61178e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f61179f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f61180g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private float f61181h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private float f61182i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f61183j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f61184k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private long f61185l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private long f61186m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private long f61187n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private long f61188o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private long f61189p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private long f61190q;

    @RequiresApi(30)
    private static final class Api30 {
        public static void setSurfaceFrameRate(Surface surface, float f10) {
            try {
                surface.setFrameRate(f10, f10 == 0.0f ? 0 : 1);
            } catch (IllegalStateException e10) {
                Log.e("VideoFrameReleaseHelper", "Failed to call Surface.setFrameRate", e10);
            }
        }
    }

    private static final class VSyncSampler implements Choreographer.FrameCallback, Handler.Callback {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final VSyncSampler f61191g = new VSyncSampler();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public volatile long f61192a = -9223372036854775807L;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Handler f61193b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final HandlerThread f61194c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Choreographer f61195e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f61196f;

        private VSyncSampler() {
            HandlerThread handlerThread = new HandlerThread("ExoPlayer:FrameReleaseChoreographer");
            this.f61194c = handlerThread;
            handlerThread.start();
            Handler handlerCreateHandler = Util.createHandler(handlerThread.getLooper(), this);
            this.f61193b = handlerCreateHandler;
            handlerCreateHandler.sendEmptyMessage(1);
        }

        private void a() {
            Choreographer choreographer = this.f61195e;
            if (choreographer != null) {
                int i10 = this.f61196f + 1;
                this.f61196f = i10;
                if (i10 == 1) {
                    choreographer.postFrameCallback(this);
                }
            }
        }

        private void b() {
            try {
                this.f61195e = Choreographer.getInstance();
            } catch (RuntimeException e10) {
                Log.w("VideoFrameReleaseHelper", "Vsync sampling disabled due to platform error", e10);
            }
        }

        private void c() {
            Choreographer choreographer = this.f61195e;
            if (choreographer != null) {
                int i10 = this.f61196f - 1;
                this.f61196f = i10;
                if (i10 == 0) {
                    choreographer.removeFrameCallback(this);
                    this.f61192a = -9223372036854775807L;
                }
            }
        }

        public static VSyncSampler getInstance() {
            return f61191g;
        }

        public void addObserver() {
            this.f61193b.sendEmptyMessage(2);
        }

        @Override // android.view.Choreographer.FrameCallback
        public void doFrame(long j10) {
            this.f61192a = j10;
            ((Choreographer) Assertions.checkNotNull(this.f61195e)).postFrameCallbackDelayed(this, 500L);
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i10 = message.what;
            if (i10 == 1) {
                b();
                return true;
            }
            if (i10 == 2) {
                a();
                return true;
            }
            if (i10 != 3) {
                return false;
            }
            c();
            return true;
        }

        public void removeObserver() {
            this.f61193b.sendEmptyMessage(3);
        }
    }

    private final class a implements DisplayManager.DisplayListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final DisplayManager f61197a;

        public a(DisplayManager displayManager) {
            this.f61197a = displayManager;
        }

        private Display a() {
            return this.f61197a.getDisplay(0);
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayAdded(int i10) {
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayChanged(int i10) {
            if (i10 == 0) {
                VideoFrameReleaseHelper.this.g(a());
            }
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayRemoved(int i10) {
        }

        public void register() {
            this.f61197a.registerDisplayListener(this, Util.createHandlerForCurrentLooper());
            VideoFrameReleaseHelper.this.g(a());
        }

        public void unregister() {
            this.f61197a.unregisterDisplayListener(this);
        }
    }

    public VideoFrameReleaseHelper(@Nullable Context context) {
        a aVarE = e(context);
        this.f61175b = aVarE;
        this.f61176c = aVarE != null ? VSyncSampler.getInstance() : null;
        this.f61184k = -9223372036854775807L;
        this.f61185l = -9223372036854775807L;
        this.f61179f = -1.0f;
        this.f61182i = 1.0f;
        this.f61183j = 0;
    }

    private static boolean b(long j10, long j11) {
        return Math.abs(j10 - j11) <= 20000000;
    }

    private void c() {
        Surface surface;
        if (Util.f58026a < 30 || (surface = this.f61178e) == null || this.f61183j == Integer.MIN_VALUE || this.f61181h == 0.0f) {
            return;
        }
        this.f61181h = 0.0f;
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

    private a e(Context context) {
        DisplayManager displayManager;
        if (context == null || (displayManager = (DisplayManager) context.getSystemService("display")) == null) {
            return null;
        }
        return new a(displayManager);
    }

    private void f() {
        this.f61186m = 0L;
        this.f61189p = -1L;
        this.f61187n = -1L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g(Display display) {
        if (display != null) {
            long refreshRate = (long) (1.0E9d / ((double) display.getRefreshRate()));
            this.f61184k = refreshRate;
            this.f61185l = (refreshRate * 80) / 100;
        } else {
            Log.w("VideoFrameReleaseHelper", "Unable to query display refresh rate");
            this.f61184k = -9223372036854775807L;
            this.f61185l = -9223372036854775807L;
        }
    }

    private void h() {
        if (Util.f58026a < 30 || this.f61178e == null) {
            return;
        }
        float frameRate = this.f61174a.isSynced() ? this.f61174a.getFrameRate() : this.f61179f;
        float f10 = this.f61180g;
        if (frameRate == f10) {
            return;
        }
        if (frameRate != -1.0f && f10 != -1.0f) {
            if (Math.abs(frameRate - this.f61180g) < ((!this.f61174a.isSynced() || this.f61174a.getMatchingFrameDurationSumNs() < 5000000000L) ? 1.0f : 0.02f)) {
                return;
            }
        } else if (frameRate == -1.0f && this.f61174a.getFramesWithoutSyncCount() < 30) {
            return;
        }
        this.f61180g = frameRate;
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
            int r0 = io.bidmachine.media3.common.util.Util.f58026a
            r1 = 30
            if (r0 < r1) goto L30
            android.view.Surface r0 = r3.f61178e
            if (r0 == 0) goto L30
            int r1 = r3.f61183j
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r1 != r2) goto L11
            goto L30
        L11:
            boolean r1 = r3.f61177d
            if (r1 == 0) goto L21
            float r1 = r3.f61180g
            r2 = -1082130432(0xffffffffbf800000, float:-1.0)
            int r2 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r2 == 0) goto L21
            float r2 = r3.f61182i
            float r1 = r1 * r2
            goto L22
        L21:
            r1 = 0
        L22:
            if (r4 != 0) goto L2b
            float r4 = r3.f61181h
            int r4 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r4 != 0) goto L2b
            return
        L2b:
            r3.f61181h = r1
            io.bidmachine.media3.exoplayer.video.VideoFrameReleaseHelper.Api30.setSurfaceFrameRate(r0, r1)
        L30:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.bidmachine.media3.exoplayer.video.VideoFrameReleaseHelper.i(boolean):void");
    }

    public long adjustReleaseTime(long j10) {
        long j11;
        if (this.f61189p == -1 || !this.f61174a.isSynced()) {
            j11 = j10;
        } else {
            long frameDurationNs = this.f61190q + ((long) ((this.f61174a.getFrameDurationNs() * (this.f61186m - this.f61189p)) / this.f61182i));
            if (b(j10, frameDurationNs)) {
                j11 = frameDurationNs;
            } else {
                f();
                j11 = j10;
            }
        }
        this.f61187n = this.f61186m;
        this.f61188o = j11;
        VSyncSampler vSyncSampler = this.f61176c;
        if (vSyncSampler == null || this.f61184k == -9223372036854775807L) {
            return j11;
        }
        long j12 = vSyncSampler.f61192a;
        return j12 == -9223372036854775807L ? j11 : d(j11, j12, this.f61184k) - this.f61185l;
    }

    public void onFormatChanged(float f10) {
        this.f61179f = f10;
        this.f61174a.reset();
        h();
    }

    public void onNextFrame(long j10) {
        long j11 = this.f61187n;
        if (j11 != -1) {
            this.f61189p = j11;
            this.f61190q = this.f61188o;
        }
        this.f61186m++;
        this.f61174a.onNextFrame(j10 * 1000);
        h();
    }

    public void onPlaybackSpeed(float f10) {
        this.f61182i = f10;
        f();
        i(false);
    }

    public void onPositionReset() {
        f();
    }

    public void onStarted() {
        this.f61177d = true;
        f();
        if (this.f61175b != null) {
            ((VSyncSampler) Assertions.checkNotNull(this.f61176c)).addObserver();
            this.f61175b.register();
        }
        i(false);
    }

    public void onStopped() {
        this.f61177d = false;
        a aVar = this.f61175b;
        if (aVar != null) {
            aVar.unregister();
            ((VSyncSampler) Assertions.checkNotNull(this.f61176c)).removeObserver();
        }
        c();
    }

    public void onSurfaceChanged(@Nullable Surface surface) {
        if (this.f61178e == surface) {
            return;
        }
        c();
        this.f61178e = surface;
        i(true);
    }

    public void setChangeFrameRateStrategy(int i10) {
        if (this.f61183j == i10) {
            return;
        }
        this.f61183j = i10;
        i(true);
    }
}
