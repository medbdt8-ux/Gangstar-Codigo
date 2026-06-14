package com.instagram.common.viewpoint.core;

/* JADX INFO: loaded from: assets/audience_network/classes2.dex */
public class QI implements InterfaceC2288Xr {
    public int A00;
    public final InterfaceC2288Xr A01;

    public QI(InterfaceC2288Xr interfaceC2288Xr, int i10) {
        this.A01 = interfaceC2288Xr;
        this.A00 = i10;
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC2288Xr
    public final void AH8(String str) {
        if (this.A00 > 0) {
            this.A01.AH8(str);
            this.A00--;
        }
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC2288Xr
    public final void flush() {
        this.A01.flush();
    }
}
