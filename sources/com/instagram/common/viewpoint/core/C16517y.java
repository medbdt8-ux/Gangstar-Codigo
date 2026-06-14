package com.instagram.common.viewpoint.core;

import com.facebook.ads.AdError;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.7y, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes2.dex */
public class C16517y extends AbstractC2902j4 {
    public final /* synthetic */ C16497w A00;
    public final /* synthetic */ AbstractC2932jh A01;
    public final /* synthetic */ C16387l A02;
    public final /* synthetic */ boolean A03;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C16517y(C16497w c16497w, boolean z10, boolean z11, C16387l c16387l, AbstractC2932jh abstractC2932jh) {
        super(z10);
        this.A00 = c16497w;
        this.A03 = z11;
        this.A02 = c16387l;
        this.A01 = abstractC2932jh;
    }

    @Override // com.instagram.common.viewpoint.core.AbstractC2902j4
    public final void A00() {
        this.A00.A01.AFp(this.A01, AdError.CACHE_ERROR);
    }

    @Override // com.instagram.common.viewpoint.core.AbstractC2902j4
    public final void A01(boolean z10) {
        if (!C2213Up.A1t(this.A00.A04) || !this.A03) {
            if (this.A00.A05 == WK.A0J) {
                this.A00.A04.A0F().AER();
            }
            this.A00.A0C.set(true);
            this.A00.A01.AFm(this.A01);
            return;
        }
        this.A00.A06 = AbstractC2548dD.A01(this.A00.A04, this.A02, 0, new C2941jq(this));
    }
}
