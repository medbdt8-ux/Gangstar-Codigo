package com.instagram.common.viewpoint.core;

import com.facebook.ads.internal.protocol.AdErrorType;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.k4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes2.dex */
public class C2955k4 implements SM {
    public final /* synthetic */ int A00;
    public final /* synthetic */ AnonymousClass81 A01;
    public final /* synthetic */ AnonymousClass81 A02;
    public final /* synthetic */ C2195Tx A03;

    public C2955k4(AnonymousClass81 anonymousClass81, int i10, C2195Tx c2195Tx, AnonymousClass81 anonymousClass812) {
        this.A01 = anonymousClass81;
        this.A00 = i10;
        this.A03 = c2195Tx;
        this.A02 = anonymousClass812;
    }

    @Override // com.instagram.common.viewpoint.core.SM
    public final void ACx() {
        this.A01.A0C(this.A00, this.A03);
    }

    @Override // com.instagram.common.viewpoint.core.SM
    public final void ACy() {
        this.A01.A00.AEN(this.A02, C2235Vm.A00(AdErrorType.NO_FILL));
    }
}
