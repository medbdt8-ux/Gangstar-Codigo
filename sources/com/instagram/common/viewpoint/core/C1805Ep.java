package com.instagram.common.viewpoint.core;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ep, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes2.dex */
public class C1805Ep extends AbstractRunnableC2250Wc {
    public final /* synthetic */ int A00;
    public final /* synthetic */ int A01;
    public final /* synthetic */ C1800Ek A02;

    public C1805Ep(C1800Ek c1800Ek, int i10, int i11) {
        this.A02 = c1800Ek;
        this.A00 = i10;
        this.A01 = i11;
    }

    @Override // com.instagram.common.viewpoint.core.AbstractRunnableC2250Wc
    public final void A07() {
        this.A02.A0C.A02(new C1788Dy(this.A00, this.A01));
    }
}
