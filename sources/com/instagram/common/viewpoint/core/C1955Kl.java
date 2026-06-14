package com.instagram.common.viewpoint.core;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Kl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes2.dex */
public class C1955Kl extends AbstractRunnableC2250Wc {
    public final /* synthetic */ AbstractC2448bb A00;

    public C1955Kl(AbstractC2448bb abstractC2448bb) {
        this.A00 = abstractC2448bb;
    }

    @Override // com.instagram.common.viewpoint.core.AbstractRunnableC2250Wc
    public final void A07() {
        this.A00.setPressed(false);
        this.A00.postOnAnimationDelayed(this.A00.A09, this.A00.A08);
    }
}
