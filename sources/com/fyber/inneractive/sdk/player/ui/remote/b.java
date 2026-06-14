package com.fyber.inneractive.sdk.player.ui.remote;

import com.fyber.inneractive.sdk.util.IAlog;
import com.fyber.inneractive.sdk.util.r;

/* JADX INFO: loaded from: classes5.dex */
public final class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d f18309a;

    public b(d dVar) {
        this.f18309a = dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        IAlog.a("%s : remote UI load timeout task executed", "RemoteUIWebviewController");
        d dVar = this.f18309a;
        dVar.f18317g = true;
        IAlog.a("%s : UI load timed out", "RemoteUIWebviewController");
        r.f18828b.post(dVar.f18322l);
    }
}
