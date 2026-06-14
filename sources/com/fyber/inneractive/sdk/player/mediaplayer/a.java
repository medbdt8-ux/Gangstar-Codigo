package com.fyber.inneractive.sdk.player.mediaplayer;

import com.fyber.inneractive.sdk.player.controller.q;
import com.fyber.inneractive.sdk.util.IAlog;
import java.util.Locale;

/* JADX INFO: loaded from: classes5.dex */
public final class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18206a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f18207b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p f18208c;

    public a(p pVar, int i10, int i11) {
        this.f18208c = pVar;
        this.f18206a = i10;
        this.f18207b = i11;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f18208c.f18233i != null) {
            Locale locale = Locale.ENGLISH;
            String str = "Player Error: " + this.f18206a + ", " + this.f18207b;
            n nVar = this.f18208c.f18233i;
            o oVar = new o(str);
            q qVar = (q) nVar;
            qVar.a(com.fyber.inneractive.sdk.player.enums.b.Error);
            IAlog.a("%sonPlayerError called with: %s for onPlayerError", IAlog.a(qVar), oVar);
            qVar.f16462i.post(new com.fyber.inneractive.sdk.player.controller.j(qVar, oVar));
            qVar.k();
        }
    }
}
