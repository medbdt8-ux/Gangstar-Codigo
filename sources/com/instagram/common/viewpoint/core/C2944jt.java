package com.instagram.common.viewpoint.core;

import com.facebook.ads.AdError;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.jt, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes2.dex */
public class C2944jt implements InterfaceC2161Sp {
    public final /* synthetic */ C16497w A00;

    public C2944jt(C16497w c16497w) {
        this.A00 = c16497w;
    }

    private void A00(boolean z10) {
        if (!z10) {
            this.A00.A01.AFp(this.A00, AdError.CACHE_ERROR);
        } else {
            this.A00.A0C.set(true);
            this.A00.A01.AFm(this.A00);
        }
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
