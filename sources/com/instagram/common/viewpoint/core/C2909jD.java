package com.instagram.common.viewpoint.core;

import com.facebook.ads.AdError;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.jD, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes2.dex */
public class C2909jD implements InterfaceC2161Sp {
    public final /* synthetic */ AbstractC2928jd A00;
    public final /* synthetic */ InterfaceC2040Nt A01;
    public final /* synthetic */ C2041Nu A02;
    public final /* synthetic */ C2763gi A03;
    public final /* synthetic */ boolean A04;

    public C2909jD(C2041Nu c2041Nu, C2763gi c2763gi, boolean z10, AbstractC2928jd abstractC2928jd, InterfaceC2040Nt interfaceC2040Nt) {
        this.A02 = c2041Nu;
        this.A03 = c2763gi;
        this.A04 = z10;
        this.A00 = abstractC2928jd;
        this.A01 = interfaceC2040Nt;
    }

    private void A00(boolean z10) {
        if (z10) {
            if (C2213Up.A1q(this.A03) && this.A04) {
                this.A02.A02.add(AbstractC2548dD.A01(this.A03, this.A00, 1, new C2910jE(this)));
                return;
            } else {
                this.A01.ACp();
                return;
            }
        }
        this.A01.ACo(AdError.CACHE_ERROR);
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC2161Sp
    public final void ADL() {
        A00(false);
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC2161Sp
    public final void ADT() {
        A00(true);
    }
}
