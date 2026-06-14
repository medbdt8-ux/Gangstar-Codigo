package com.instagram.common.viewpoint.core;

import com.facebook.ads.internal.protocol.AdErrorType;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.it, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes2.dex */
public class C2891it extends AbstractRunnableC2250Wc {
    public final /* synthetic */ C16497w A00;
    public final /* synthetic */ O8 A01;
    public final /* synthetic */ C16277a A02;

    public C2891it(C16277a c16277a, O8 o82, C16497w c16497w) {
        this.A02 = c16277a;
        this.A01 = o82;
        this.A00 = c16497w;
    }

    @Override // com.instagram.common.viewpoint.core.AbstractRunnableC2250Wc
    public final void A07() {
        this.A02.A0T(this.A01);
        this.A02.A0Q(this.A00);
        this.A02.A00 = null;
        AdErrorType adErrorType = AdErrorType.RV_AD_TIMEOUT;
        this.A02.A0B.A0F().A5g(adErrorType.getErrorCode(), adErrorType.getDefaultErrorMessage());
        this.A02.A07.A0G(new C2235Vm(adErrorType, ""));
    }
}
