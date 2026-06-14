package com.fyber.inneractive.sdk.player.exoplayer2.source;

import com.fyber.inneractive.sdk.player.controller.b0;
import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
public final class l implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ IOException f17787a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p f17788b;

    public l(p pVar, IOException iOException) {
        this.f17788b = pVar;
        this.f17787a = iOException;
    }

    @Override // java.lang.Runnable
    public final void run() {
        b0 b0Var = this.f17788b.f17808e;
        IOException iOException = this.f17787a;
        if (((com.fyber.inneractive.sdk.player.controller.f) b0Var.f16417a.get()) != null) {
            iOException.getCause();
        }
    }
}
