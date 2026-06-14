package com.fyber.inneractive.sdk.player.cache;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes5.dex */
public final class a implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ g f16369a;

    public a(g gVar) {
        this.f16369a = gVar;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        synchronized (this.f16369a) {
            try {
                g gVar = this.f16369a;
                if (gVar.f16390i == null) {
                    return null;
                }
                gVar.d();
                g gVar2 = this.f16369a;
                int i10 = gVar2.f16392k;
                if (i10 >= 2000 && i10 >= gVar2.f16391j.size()) {
                    this.f16369a.c();
                    this.f16369a.f16392k = 0;
                }
                return null;
            } finally {
            }
        }
    }
}
