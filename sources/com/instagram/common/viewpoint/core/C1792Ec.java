package com.instagram.common.viewpoint.core;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ec, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes2.dex */
public final class C1792Ec implements Comparable<C1792Ec> {
    public final boolean A00;
    public final boolean A01;

    public C1792Ec(C3323qI c3323qI, int i10) {
        this.A00 = (c3323qI.A0H & 1) != 0;
        this.A01 = C16809h.A0S(i10, false);
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: A00, reason: merged with bridge method [inline-methods] */
    public final int compareTo(C1792Ec c1792Ec) {
        return AbstractC3175ns.A01().A09(this.A01, c1792Ec.A01).A09(this.A00, c1792Ec.A00).A05();
    }
}
