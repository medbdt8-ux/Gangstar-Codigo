package com.fyber.inneractive.sdk.flow.nativead;

import com.fyber.inneractive.sdk.util.IAlog;

/* JADX INFO: loaded from: classes5.dex */
public final class o implements com.fyber.inneractive.sdk.click.o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i f15761a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.fyber.inneractive.sdk.util.g f15762b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p f15763c;

    public o(p pVar, i iVar, com.fyber.inneractive.sdk.util.g gVar) {
        this.f15763c = pVar;
        this.f15761a = iVar;
        this.f15762b = gVar;
    }

    @Override // com.fyber.inneractive.sdk.click.o
    public final void a(com.fyber.inneractive.sdk.click.b bVar) {
        if (bVar.f15184a == com.fyber.inneractive.sdk.click.q.FAILED) {
            p pVar = this.f15763c;
            i iVar = this.f15761a;
            String str = bVar.f15187d;
            com.fyber.inneractive.sdk.util.g gVar = this.f15762b;
            pVar.getClass();
            IAlog.f("%s : Trying to resolve fallback Link: %s", p.f15764b, str);
            j jVar = (j) pVar.f15765a;
            i iVar2 = jVar.f15735a;
            if (iVar2 == null || iVar2.equals(iVar)) {
                IAlog.a("%s : No valid link object, origin: %s", j.f15734d, gVar);
                return;
            }
            p pVar2 = jVar.f15737c;
            i iVar3 = jVar.f15735a;
            pVar2.getClass();
            com.fyber.inneractive.sdk.util.r.f18827a.execute(new m(pVar2, iVar3, true, gVar));
        }
    }
}
