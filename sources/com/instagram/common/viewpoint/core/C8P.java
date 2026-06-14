package com.instagram.common.viewpoint.core;

import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.8P, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network/classes2.dex */
public abstract class C8P extends AbstractC3243oz implements InterfaceC1927Jj {
    public long A00;
    public InterfaceC1927Jj A01;

    @Override // com.instagram.common.viewpoint.core.AbstractC3243oz
    public abstract void A0B();

    @Override // com.instagram.common.viewpoint.core.AbstractC15955u
    public final void A0A() {
        super.A0A();
        this.A01 = null;
    }

    public final void A0C(long j10, InterfaceC1927Jj interfaceC1927Jj, long j11) {
        super.A01 = j10;
        this.A01 = interfaceC1927Jj;
        if (j11 == Long.MAX_VALUE) {
            j11 = super.A01;
        }
        this.A00 = j11;
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC1927Jj
    public final List<C3273pT> A7X(long j10) {
        return ((InterfaceC1927Jj) AbstractC15473y.A01(this.A01)).A7X(j10 - this.A00);
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC1927Jj
    public final long A83(int i10) {
        return ((InterfaceC1927Jj) AbstractC15473y.A01(this.A01)).A83(i10) + this.A00;
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC1927Jj
    public final int A84() {
        return ((InterfaceC1927Jj) AbstractC15473y.A01(this.A01)).A84();
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC1927Jj
    public final int A8a(long j10) {
        return ((InterfaceC1927Jj) AbstractC15473y.A01(this.A01)).A8a(j10 - this.A00);
    }
}
