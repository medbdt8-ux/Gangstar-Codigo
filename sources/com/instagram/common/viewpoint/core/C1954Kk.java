package com.instagram.common.viewpoint.core;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Kk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes2.dex */
public final class C1954Kk implements Comparable<C1954Kk> {
    public final int A00;
    public final C1945Kb A01;

    public C1954Kk(int i10, C1945Kb c1945Kb) {
        this.A00 = i10;
        this.A01 = c1945Kb;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: A00, reason: merged with bridge method [inline-methods] */
    public final int compareTo(C1954Kk c1954Kk) {
        return Integer.compare(this.A00, c1954Kk.A00);
    }
}
