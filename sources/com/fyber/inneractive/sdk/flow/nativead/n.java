package com.fyber.inneractive.sdk.flow.nativead;

import com.fyber.inneractive.sdk.util.IAlog;
import com.fyber.inneractive.sdk.util.v;

/* JADX INFO: loaded from: classes5.dex */
public final class n implements com.fyber.inneractive.sdk.click.o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i f15757a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f15758b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.fyber.inneractive.sdk.util.g f15759c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p f15760d;

    public n(p pVar, i iVar, String str, com.fyber.inneractive.sdk.util.g gVar) {
        this.f15760d = pVar;
        this.f15757a = iVar;
        this.f15758b = str;
        this.f15759c = gVar;
    }

    @Override // com.fyber.inneractive.sdk.click.o
    public final void a(com.fyber.inneractive.sdk.click.b bVar) {
        if (bVar.f15184a == com.fyber.inneractive.sdk.click.q.FAILED) {
            p pVar = this.f15760d;
            i iVar = this.f15757a;
            String str = this.f15758b;
            com.fyber.inneractive.sdk.util.g gVar = this.f15759c;
            pVar.getClass();
            IAlog.f("%s : Trying to resolve fallback Link: %s", p.f15764b, str);
            if (v.a(str)) {
                o oVar = new o(pVar, iVar, gVar);
                k kVar = ((j) pVar.f15765a).f15736b;
                if (kVar != null) {
                    kVar.a(str, true, gVar, oVar);
                    return;
                }
                return;
            }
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
