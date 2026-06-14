package com.instagram.common.viewpoint.core;

/* JADX INFO: loaded from: assets/audience_network/classes2.dex */
public class QF implements InterfaceC2288Xr {
    public final C2287Xq A00;
    public final InterfaceC2288Xr A01;

    public QF(InterfaceC2288Xr interfaceC2288Xr, int i10, int i11) {
        this.A01 = interfaceC2288Xr;
        this.A00 = new C2287Xq(i10, i11);
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC2288Xr
    public final void AH8(String str) {
        this.A00.A04(str);
        if (this.A00.A02() != null && AbstractC2290Xt.A08(this.A00)) {
            this.A01.AH8(this.A00.A02());
        }
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC2288Xr
    public final void flush() {
        this.A00.A03();
        while (this.A00.A02() != null) {
            if (AbstractC2290Xt.A08(this.A00)) {
                this.A01.AH8(this.A00.A02());
            }
            this.A00.A03();
        }
    }
}
