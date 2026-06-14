package com.instagram.common.viewpoint.core;

/* JADX INFO: loaded from: assets/audience_network/classes2.dex */
public class EG extends AbstractC2050Od {
    public final /* synthetic */ EF A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EG(EF ef, double d10, double d11, double d12, boolean z10) {
        super(d10, d11, d12, z10);
        this.A00 = ef;
    }

    @Override // com.instagram.common.viewpoint.core.AbstractC2050Od
    public final void A00(boolean z10, boolean z11, C2052Of c2052Of) {
        if ((!C2213Up.A0z(this.A00.A0D) || !this.A00.A0A) && z11) {
            this.A00.A0A = true;
            this.A00.A0R(this.A00.A0J, this.A00.A0J(EnumC2641ek.A0B));
        }
    }
}
