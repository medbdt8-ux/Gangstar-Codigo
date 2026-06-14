package com.fyber.inneractive.sdk.flow.endcard;

import android.text.TextUtils;
import com.fyber.inneractive.sdk.util.IAlog;

/* JADX INFO: loaded from: classes5.dex */
public final class p extends u {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f15639j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public String f15640k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f15641l;

    public p(o oVar) {
        super(oVar);
        com.fyber.inneractive.sdk.model.vast.o oVar2 = oVar.f15581c.f15978e.f16099f;
        this.f15639j = oVar2 != null ? oVar2.f16150a : null;
    }

    public final void b(com.fyber.inneractive.sdk.flow.endcard.loaders.listeners.a aVar) {
        if (TextUtils.isEmpty(this.f15651e) || TextUtils.isEmpty(this.f15640k)) {
            return;
        }
        if (this.f15652f || !this.f15654h.compareAndSet(false, true)) {
            IAlog.a("%sisWebLoaded: %s, mFmpEndCardPrepareInProgress: %s", this.f15577a, Boolean.valueOf(this.f15652f), Boolean.valueOf(this.f15654h.get()));
        } else {
            a(aVar);
        }
    }

    @Override // com.fyber.inneractive.sdk.flow.endcard.u
    public final q d() {
        b bVar = this.f15578b;
        return new q(bVar.f15581c.f15978e, (o) bVar);
    }

    @Override // com.fyber.inneractive.sdk.flow.endcard.u
    public final boolean f() {
        return false;
    }
}
