package com.fyber.inneractive.sdk.renderers;

import com.fyber.inneractive.sdk.util.IAlog;

/* JADX INFO: loaded from: classes5.dex */
public final class n implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p f18615a;

    public n(p pVar) {
        this.f18615a = pVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        p pVar = this.f18615a;
        if (pVar.f18625t != null) {
            IAlog.a("%sIdle state reached!", IAlog.a(pVar));
            com.fyber.inneractive.sdk.ui.controller.b bVar = this.f18615a.f18594k;
            if (bVar != null) {
                ((com.fyber.inneractive.sdk.player.controller.s) bVar).j(true);
            }
            this.f18615a.f18625t = null;
        }
    }
}
