package com.fyber.inneractive.sdk.config;

/* JADX INFO: loaded from: classes5.dex */
public final class p implements com.fyber.inneractive.sdk.network.f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ s f15363a;

    public p(s sVar) {
        this.f15363a = sVar;
    }

    @Override // com.fyber.inneractive.sdk.network.f0
    public final void a(Object obj, Exception exc, boolean z10) {
        o oVar = (o) obj;
        if (oVar != null) {
            s sVar = this.f15363a;
            if (oVar.equals(sVar.f15418b)) {
                return;
            }
            sVar.f15420d = true;
            sVar.f15418b = oVar;
            com.fyber.inneractive.sdk.util.r.f18827a.execute(new q(sVar));
        }
    }
}
