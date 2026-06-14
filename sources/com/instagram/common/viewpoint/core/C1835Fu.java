package com.instagram.common.viewpoint.core;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Fu, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes2.dex */
public class C1835Fu implements InterfaceC2131Rk {
    public final /* synthetic */ C2125Re A00;
    public final /* synthetic */ C4U A01;

    public C1835Fu(C4U c4u, C2125Re c2125Re) {
        this.A01 = c4u;
        this.A00 = c2125Re;
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC2131Rk
    public final boolean AAI() {
        if (!this.A01.A0i()) {
            if (this.A01.A0j()) {
                return true;
            }
            return this.A01.A0k();
        }
        this.A01.A0h(this.A00);
        return true;
    }
}
