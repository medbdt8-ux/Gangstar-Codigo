package com.fyber.inneractive.sdk.click;

/* JADX INFO: loaded from: classes5.dex */
public final class n implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b f15215a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ r f15216b;

    public n(r rVar, b bVar) {
        this.f15216b = rVar;
        this.f15215a = bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        o oVar = this.f15216b.f15220d;
        if (oVar != null) {
            oVar.a(this.f15215a);
        }
    }
}
