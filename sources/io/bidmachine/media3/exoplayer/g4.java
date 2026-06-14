package io.bidmachine.media3.exoplayer;

import android.os.HandlerThread;
import android.os.Looper;
import io.bidmachine.media3.common.util.Assertions;

/* JADX INFO: loaded from: classes9.dex */
public final class g4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f59400a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Looper f59401b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private HandlerThread f59402c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f59403d;

    public g4() {
        this(null);
    }

    public Looper obtainLooper() {
        Looper looper;
        synchronized (this.f59400a) {
            try {
                if (this.f59401b == null) {
                    Assertions.checkState(this.f59403d == 0 && this.f59402c == null);
                    HandlerThread handlerThread = new HandlerThread("ExoPlayer:Playback", -16);
                    this.f59402c = handlerThread;
                    handlerThread.start();
                    this.f59401b = this.f59402c.getLooper();
                }
                this.f59403d++;
                looper = this.f59401b;
            } catch (Throwable th) {
                throw th;
            }
        }
        return looper;
    }

    public void releaseLooper() {
        HandlerThread handlerThread;
        synchronized (this.f59400a) {
            try {
                Assertions.checkState(this.f59403d > 0);
                int i10 = this.f59403d - 1;
                this.f59403d = i10;
                if (i10 == 0 && (handlerThread = this.f59402c) != null) {
                    handlerThread.quit();
                    this.f59402c = null;
                    this.f59401b = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public g4(Looper looper) {
        this.f59400a = new Object();
        this.f59401b = looper;
        this.f59402c = null;
        this.f59403d = 0;
    }
}
