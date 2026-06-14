package com.instagram.common.viewpoint.core;

/* JADX INFO: loaded from: assets/audience_network/classes2.dex */
public class A4 implements InterfaceC15343l {
    public final C16909y A00;
    public final C3201oJ A01;
    public final InterfaceC15333k[] A02;

    public A4(InterfaceC15333k... interfaceC15333kArr) {
        this(interfaceC15333kArr, new C16909y(), new C3201oJ());
    }

    public A4(InterfaceC15333k[] interfaceC15333kArr, C16909y c16909y, C3201oJ c3201oJ) {
        this.A02 = new InterfaceC15333k[interfaceC15333kArr.length + 2];
        System.arraycopy(interfaceC15333kArr, 0, this.A02, 0, interfaceC15333kArr.length);
        this.A00 = c16909y;
        this.A01 = c3201oJ;
        this.A02[interfaceC15333kArr.length] = c16909y;
        this.A02[interfaceC15333kArr.length + 1] = c3201oJ;
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC15343l
    public final C3302px A4F(C3302px c3302px) {
        this.A01.A02(c3302px.A01);
        this.A01.A01(c3302px.A00);
        return c3302px;
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC15343l
    public final boolean A4G(boolean z10) {
        this.A00.A0D(z10);
        return z10;
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC15343l
    public final InterfaceC15333k[] A6z() {
        return this.A02;
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC15343l
    public final long A8U(long j10) {
        return this.A01.A00(j10);
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC15343l
    public final long A98() {
        return this.A00.A0C();
    }
}
