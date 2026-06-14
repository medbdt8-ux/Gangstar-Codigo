package com.fyber.inneractive.sdk.player.controller;

import com.fyber.inneractive.sdk.util.IAlog;

/* JADX INFO: loaded from: classes5.dex */
public final class h implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i f16443a;

    public h(i iVar) {
        this.f16443a = iVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        x xVar = this.f16443a.f16444a.f16457d;
        if (xVar != null) {
            z zVar = xVar.f16476a;
            zVar.getClass();
            IAlog.a("%s onTextureViewDestroyed", IAlog.a(zVar));
        }
    }
}
