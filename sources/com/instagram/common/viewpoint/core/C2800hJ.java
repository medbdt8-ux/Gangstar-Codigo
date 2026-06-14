package com.instagram.common.viewpoint.core;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.hJ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes2.dex */
public class C2800hJ extends AbstractRunnableC2250Wc {
    public final /* synthetic */ C2799hI A00;
    public final /* synthetic */ AnonymousClass62 A01;

    public C2800hJ(C2799hI c2799hI, AnonymousClass62 anonymousClass62) {
        this.A00 = c2799hI;
        this.A01 = anonymousClass62;
    }

    @Override // com.instagram.common.viewpoint.core.AbstractRunnableC2250Wc
    public final void A07() {
        this.A01.setAdViewabilityChecker(this.A00.A02.A1G());
        this.A00.A02.A1o(true, true);
    }
}
