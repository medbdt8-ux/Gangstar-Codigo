package com.instagram.common.viewpoint.core;

/* JADX INFO: loaded from: assets/audience_network/classes2.dex */
public class K6 extends AbstractRunnableC2250Wc {
    public final /* synthetic */ C1926Ji A00;
    public final /* synthetic */ boolean A01;

    public K6(C1926Ji c1926Ji, boolean z10) {
        this.A00 = c1926Ji;
        this.A01 = z10;
    }

    @Override // com.instagram.common.viewpoint.core.AbstractRunnableC2250Wc
    public final void A07() {
        AbstractC2298Yb abstractC2298YbA0B = this.A00.A0b.A0B();
        if (abstractC2298YbA0B == null) {
            return;
        }
        abstractC2298YbA0B.setPageDetailsVisible((this.A01 || abstractC2298YbA0B.A0E()) ? false : true);
        abstractC2298YbA0B.setToolbarActionMode(this.A00.getCloseButtonStyle());
    }
}
