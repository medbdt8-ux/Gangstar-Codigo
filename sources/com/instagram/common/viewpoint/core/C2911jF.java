package com.instagram.common.viewpoint.core;

import com.facebook.ads.AdError;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.jF, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes2.dex */
public class C2911jF implements SM {
    public final /* synthetic */ AbstractC2928jd A00;
    public final /* synthetic */ InterfaceC2040Nt A01;
    public final /* synthetic */ C2041Nu A02;
    public final /* synthetic */ C2763gi A03;
    public final /* synthetic */ boolean A04;

    public C2911jF(C2041Nu c2041Nu, C2763gi c2763gi, boolean z10, AbstractC2928jd abstractC2928jd, InterfaceC2040Nt interfaceC2040Nt) {
        this.A02 = c2041Nu;
        this.A03 = c2763gi;
        this.A04 = z10;
        this.A00 = abstractC2928jd;
        this.A01 = interfaceC2040Nt;
    }

    @Override // com.instagram.common.viewpoint.core.SM
    public final void ACx() {
        if (C2213Up.A1q(this.A03) && this.A04) {
            this.A02.A02.add(AbstractC2548dD.A01(this.A03, this.A00, 1, new C2912jG(this)));
        } else {
            this.A01.ACp();
        }
    }

    @Override // com.instagram.common.viewpoint.core.SM
    public final void ACy() {
        this.A01.ACo(AdError.CACHE_ERROR);
    }
}
