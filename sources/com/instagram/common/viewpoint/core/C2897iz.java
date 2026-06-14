package com.instagram.common.viewpoint.core;

import com.facebook.ads.internal.protocol.AdErrorType;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.iz, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes2.dex */
public class C2897iz extends AbstractRunnableC2250Wc {
    public final /* synthetic */ C2950jz A00;
    public final /* synthetic */ O8 A01;
    public final /* synthetic */ C16367j A02;

    public C2897iz(C16367j c16367j, O8 o82, C2950jz c2950jz) {
        this.A02 = c16367j;
        this.A01 = o82;
        this.A00 = c2950jz;
    }

    @Override // com.instagram.common.viewpoint.core.AbstractRunnableC2250Wc
    public final void A07() {
        this.A02.A0T(this.A01);
        this.A02.A0Q(this.A00);
        this.A02.A00 = null;
        C2235Vm c2235VmA00 = C2235Vm.A00(AdErrorType.INTERSTITIAL_AD_TIMEOUT);
        this.A02.A0B.A0F().A5g(c2235VmA00.A03().getErrorCode(), c2235VmA00.A04());
        this.A02.A07.A0G(c2235VmA00);
    }
}
