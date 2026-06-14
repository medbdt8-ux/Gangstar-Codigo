package com.instagram.common.viewpoint.core;

/* JADX INFO: loaded from: assets/audience_network/classes2.dex */
public final class AO implements C5Y {
    public InterfaceC15945t A02;
    public InterfaceC2994kj<String> A03;
    public String A04;
    public boolean A05;
    public boolean A06;
    public final C15895o A07 = new C15895o();
    public int A00 = 8000;
    public int A01 = 8000;

    public final AO A00(InterfaceC15945t interfaceC15945t) {
        this.A02 = interfaceC15945t;
        return this;
    }

    public final AO A01(String str) {
        this.A04 = str;
        return this;
    }

    @Override // com.instagram.common.viewpoint.core.C5Y
    /* JADX INFO: renamed from: A02, reason: merged with bridge method [inline-methods] */
    public final C14851k A5I() {
        C14851k c14851k = new C14851k(this.A04, this.A00, this.A01, this.A05, this.A07, this.A03, this.A06);
        if (this.A02 != null) {
            c14851k.A43(this.A02);
        }
        return c14851k;
    }
}
