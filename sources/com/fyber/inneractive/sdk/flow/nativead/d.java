package com.fyber.inneractive.sdk.flow.nativead;

import com.fyber.inneractive.sdk.external.InneractiveAdRequest;
import com.fyber.inneractive.sdk.external.InneractiveErrorCode;
import com.fyber.inneractive.sdk.external.InneractiveInfrastructureError;
import com.fyber.inneractive.sdk.flow.w0;
import com.fyber.inneractive.sdk.flow.x;
import com.fyber.inneractive.sdk.util.IAlog;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes5.dex */
public final class d extends com.fyber.inneractive.sdk.flow.k {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final String f15705m = "Native";

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public f f15706n;

    @Override // com.fyber.inneractive.sdk.flow.k, com.fyber.inneractive.sdk.interfaces.c
    public final void cancel() {
        x xVar = this.f15687c;
        if (xVar != null) {
            ((w0) xVar).destroy();
        }
        f fVar = this.f15706n;
        if (fVar != null) {
            fVar.f15713d.clear();
            fVar.f15715f = null;
            Iterator it = fVar.f15710a.iterator();
            while (it.hasNext()) {
                ((c) it.next()).destroy();
            }
            fVar.f15710a.clear();
            this.f15706n = null;
        }
        this.f15695k.a();
        IAlog.a("%s: IAAdContentLoaderImpl : cancel load ad content retry task", IAlog.a(this));
        com.fyber.inneractive.sdk.util.r.f18828b.removeCallbacks(this.f15696l);
        this.f15685a = null;
        this.f15686b = null;
        this.f15687c = null;
        this.f15688d = null;
        this.f15689e = null;
        this.f15690f = null;
    }

    @Override // com.fyber.inneractive.sdk.flow.k
    public final String e() {
        return "send_failed_native_creatives";
    }

    @Override // com.fyber.inneractive.sdk.flow.k
    public final void h() {
        com.fyber.inneractive.sdk.response.e eVar = this.f15686b;
        if (eVar == null || ((com.fyber.inneractive.sdk.response.nativead.j) eVar).T.N == null) {
            return;
        }
        com.fyber.inneractive.sdk.config.global.r rVar = this.f15691g;
        InneractiveAdRequest inneractiveAdRequest = this.f15685a;
        com.fyber.inneractive.sdk.response.nativead.j jVar = (com.fyber.inneractive.sdk.response.nativead.j) this.f15686b;
        f fVar = new f(rVar, inneractiveAdRequest, jVar, jVar.T.N, this, this.f15705m);
        this.f15706n = fVar;
        com.fyber.inneractive.sdk.flow.nativead.mainasset.d dVarA = com.fyber.inneractive.sdk.flow.nativead.mainasset.e.a(fVar.f15718i, fVar.f15720k, fVar.f15717h, fVar.f15712c, fVar.f15719j, fVar);
        if (dVarA == null) {
            if (fVar.f15716g.compareAndSet(false, true)) {
                InneractiveInfrastructureError inneractiveInfrastructureError = new InneractiveInfrastructureError(InneractiveErrorCode.NATIVE_AD_FAILED_TO_LOAD, com.fyber.inneractive.sdk.flow.i.NATIVE_AD_EMPTY_CONTENT);
                inneractiveInfrastructureError.setCause(new com.fyber.inneractive.sdk.flow.nativead.mainasset.a("Could not start loading main media"));
                d dVar = fVar.f15715f;
                dVar.getClass();
                com.fyber.inneractive.sdk.util.r.f18827a.execute(new com.fyber.inneractive.sdk.flow.e(new com.fyber.inneractive.sdk.flow.f(dVar.f15686b, dVar.f15685a, "send_failed_native_creatives", dVar.f15691g.b()), inneractiveInfrastructureError));
                dVar.b(inneractiveInfrastructureError);
                return;
            }
            return;
        }
        fVar.f15710a.add(dVarA);
        CopyOnWriteArrayList copyOnWriteArrayList = fVar.f15710a;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = fVar.f15712c.f18700a;
        if (arrayList2 != null && !arrayList2.isEmpty()) {
            for (com.fyber.inneractive.sdk.response.nativead.f fVar2 : fVar.f15712c.f18700a) {
                if (fVar2 != null && fVar2.f18687a != 2 && fVar2.f18690d != null) {
                    arrayList.add(fVar2);
                }
            }
        }
        copyOnWriteArrayList.add(new h(arrayList, fVar.f15721l));
        Iterator it = fVar.f15710a.iterator();
        while (it.hasNext()) {
            ((c) it.next()).b();
        }
    }
}
