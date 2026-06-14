package com.instagram.common.viewpoint.core;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.ni, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes2.dex */
public final class C3165ni implements InterfaceC1815Ez {
    public long A00;
    public long A01;
    public C3165ni A02;
    public C1814Ey A03;

    public C3165ni(long j10, int i10) {
        A02(j10, i10);
    }

    public final int A00(long j10) {
        return ((int) (j10 - this.A01)) + this.A03.A00;
    }

    public final C3165ni A01() {
        this.A03 = null;
        C3165ni c3165ni = this.A02;
        this.A02 = null;
        return c3165ni;
    }

    public final void A02(long j10, int i10) {
        AbstractC15473y.A08(this.A03 == null);
        this.A01 = j10;
        this.A00 = ((long) i10) + j10;
    }

    public final void A03(C1814Ey c1814Ey, C3165ni c3165ni) {
        this.A03 = c1814Ey;
        this.A02 = c3165ni;
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC1815Ez
    public final C1814Ey A6u() {
        return (C1814Ey) AbstractC15473y.A01(this.A03);
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC1815Ez
    public final C3165ni ACc() {
        if (this.A02 == null || this.A02.A03 == null) {
            return null;
        }
        return this.A02;
    }
}
