package com.fyber.inneractive.sdk.player.controller;

import com.fyber.inneractive.sdk.util.IAlog;
import java.util.Iterator;

/* JADX INFO: loaded from: classes5.dex */
public final class j implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Exception f16445a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ q f16446b;

    public j(q qVar, com.fyber.inneractive.sdk.player.mediaplayer.o oVar) {
        this.f16446b = qVar;
        this.f16445a = oVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        q qVar = this.f16446b;
        if (qVar.f16460g) {
            return;
        }
        try {
            Iterator it = qVar.f16455b.iterator();
            while (it.hasNext()) {
                ((p) it.next()).a((com.fyber.inneractive.sdk.player.mediaplayer.o) this.f16445a);
            }
        } catch (Exception e10) {
            if (IAlog.f18772a <= 3) {
                q qVar2 = this.f16446b;
                qVar2.getClass();
                IAlog.a("%sonPlayerError callback threw an exception!", e10, IAlog.a(qVar2));
            }
        }
    }
}
