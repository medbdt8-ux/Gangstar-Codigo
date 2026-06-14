package com.instagram.common.viewpoint.core;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.j1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes2.dex */
public class C2899j1 extends AbstractRunnableC2250Wc {
    public final /* synthetic */ AbstractC2898j0 A00;
    public final /* synthetic */ C2235Vm A01;

    public C2899j1(AbstractC2898j0 abstractC2898j0, C2235Vm c2235Vm) {
        this.A00 = abstractC2898j0;
        this.A01 = c2235Vm;
    }

    @Override // com.instagram.common.viewpoint.core.AbstractRunnableC2250Wc
    public final void A07() {
        this.A00.A0B.A0F().A5g(this.A01.A03().getErrorCode(), this.A01.A04());
        if (this.A00.A07 != null) {
            this.A00.A07.A0G(this.A01);
        }
    }
}
