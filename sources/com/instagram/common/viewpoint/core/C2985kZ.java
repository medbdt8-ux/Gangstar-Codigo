package com.instagram.common.viewpoint.core;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.kZ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes2.dex */
public final class C2985kZ implements InterfaceC1993Lx {
    public final InterfaceC1990Lu A00;

    public C2985kZ(InterfaceC1990Lu interfaceC1990Lu) {
        this.A00 = interfaceC1990Lu;
    }

    public final InterfaceC1990Lu A00() {
        return this.A00;
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC1993Lx
    public final C8J ACL() {
        return new C8J(this);
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC1993Lx
    public final C2989kd ACM() {
        return new C2989kd(this);
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC1993Lx
    public final C2989kd ACN(String str) {
        return new C2989kd(this, str);
    }
}
