package com.fyber.inneractive.sdk.player;

import com.fyber.inneractive.sdk.util.IAlog;

/* JADX INFO: loaded from: classes5.dex */
public final class g implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h f18199a;

    public g(h hVar) {
        this.f18199a = hVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        h hVar = this.f18199a;
        hVar.getClass();
        IAlog.a("player progress monitor: run started", new Object[0]);
        int iB = hVar.f18200a.b();
        if (!hVar.f18203d) {
            IAlog.a("run: 2 seconds passed? played for %d since last play started", Integer.valueOf(iB));
            if (iB >= 2000) {
                IAlog.a("run: setting played 2 seconds flag", new Object[0]);
                hVar.f18203d = true;
            }
        }
        hVar.f18200a.a(iB);
    }
}
