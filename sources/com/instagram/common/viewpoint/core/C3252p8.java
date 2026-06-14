package com.instagram.common.viewpoint.core;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.p8, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes2.dex */
public final class C3252p8 implements C5Y {
    public final InterfaceC15945t A00;

    public C3252p8() {
        this(null);
    }

    public C3252p8(InterfaceC15945t interfaceC15945t) {
        this.A00 = interfaceC15945t;
    }

    @Override // com.instagram.common.viewpoint.core.C5Y
    public final InterfaceC3259pF A5I() {
        C14841j c14841j = new C14841j();
        if (this.A00 != null) {
            c14841j.A43(this.A00);
        }
        return c14841j;
    }
}
