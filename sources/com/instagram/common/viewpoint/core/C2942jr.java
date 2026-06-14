package com.instagram.common.viewpoint.core;

import com.facebook.ads.AdError;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.jr, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes2.dex */
public class C2942jr implements SM {
    public final /* synthetic */ C16497w A00;
    public final /* synthetic */ boolean A01;

    public C2942jr(C16497w c16497w, boolean z10) {
        this.A00 = c16497w;
        this.A01 = z10;
    }

    @Override // com.instagram.common.viewpoint.core.SM
    public final void ACx() {
        if (!C2213Up.A1t(this.A00.A04) || !this.A01) {
            this.A00.A0C.set(true);
            this.A00.A01.AFm(this.A00);
        } else {
            this.A00.A06 = AbstractC2548dD.A01(this.A00.A04, (C16387l) this.A00.A03, 0, new C2943js(this));
        }
    }

    @Override // com.instagram.common.viewpoint.core.SM
    public final void ACy() {
        this.A00.A01.AFp(this.A00, AdError.CACHE_ERROR);
    }
}
