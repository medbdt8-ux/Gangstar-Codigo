package com.fyber.inneractive.sdk.player.exoplayer2.video;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.view.Choreographer;

/* JADX INFO: loaded from: classes5.dex */
public final class g implements Choreographer.FrameCallback, Handler.Callback {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final g f18140e = new g();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile long f18141a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Handler f18142b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Choreographer f18143c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f18144d;

    public g() {
        HandlerThread handlerThread = new HandlerThread("ChoreographerOwner:Handler");
        handlerThread.start();
        Handler handler = new Handler(handlerThread.getLooper(), this);
        this.f18142b = handler;
        handler.sendEmptyMessage(0);
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j10) {
        this.f18141a = j10;
        this.f18143c.postFrameCallbackDelayed(this, 500L);
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        int i10 = message.what;
        if (i10 == 0) {
            this.f18143c = Choreographer.getInstance();
            return true;
        }
        if (i10 == 1) {
            int i11 = this.f18144d + 1;
            this.f18144d = i11;
            if (i11 == 1) {
                this.f18143c.postFrameCallback(this);
            }
            return true;
        }
        if (i10 != 2) {
            return false;
        }
        int i12 = this.f18144d - 1;
        this.f18144d = i12;
        if (i12 == 0) {
            this.f18143c.removeFrameCallback(this);
            this.f18141a = 0L;
        }
        return true;
    }
}
