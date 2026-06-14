package com.fyber.inneractive.sdk.player.controller;

import com.fyber.inneractive.sdk.util.IAlog;
import java.util.Iterator;

/* JADX INFO: loaded from: classes5.dex */
public final class l implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16449a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ q f16450b;

    public l(q qVar, int i10) {
        this.f16450b = qVar;
        this.f16449a = i10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            Iterator it = this.f16450b.f16456c.iterator();
            while (it.hasNext()) {
                ((o) it.next()).a(this.f16449a);
            }
        } catch (Exception e10) {
            if (IAlog.f18772a <= 3) {
                q qVar = this.f16450b;
                qVar.getClass();
                IAlog.a("%sonPlayerProgress callback threw an exception!", e10, IAlog.a(qVar));
            }
        }
    }
}
