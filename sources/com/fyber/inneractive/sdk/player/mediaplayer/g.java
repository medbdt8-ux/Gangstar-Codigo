package com.fyber.inneractive.sdk.player.mediaplayer;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: loaded from: classes5.dex */
public final class g implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p f18217a;

    public g(p pVar) {
        this.f18217a = pVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        p.b(this.f18217a);
        Handler handler = this.f18217a.f18239o;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.f18217a.f18239o = null;
        }
        this.f18217a.f18238n = null;
        Looper.myLooper().quit();
    }
}
