package com.instagram.common.viewpoint.core;

import android.util.SparseBooleanArray;
import android.view.ViewGroup;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Fp, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes2.dex */
public final class C1830Fp extends AbstractC2111Qq<FY> {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public AbstractC2298Yb A04;
    public InterfaceC2304Yh A05;
    public String A06;
    public List<C2601e5> A07;
    public boolean A08;
    public final SparseBooleanArray A09 = new SparseBooleanArray();
    public final AbstractC2928jd A0A;
    public final C2169Sx A0B;
    public final C2763gi A0C;
    public final VA A0D;
    public final Y2 A0E;
    public final C1839Fy A0F;
    public final C2708fp A0G;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public C1830Fp(C2763gi c2763gi, List<C2601e5> list, AbstractC2928jd abstractC2928jd, VA va2, C2169Sx c2169Sx, C2708fp c2708fp, Y2 y22, InterfaceC2304Yh interfaceC2304Yh, String str, int i10, int i11, int i12, int i13, C1839Fy c1839Fy, AbstractC2298Yb abstractC2298Yb) {
        this.A0C = c2763gi;
        this.A0D = va2;
        this.A0B = c2169Sx;
        this.A0G = c2708fp;
        this.A0E = y22;
        this.A05 = interfaceC2304Yh;
        this.A0A = abstractC2928jd;
        this.A07 = list;
        this.A00 = i10;
        this.A03 = i13;
        this.A06 = str;
        this.A01 = i12;
        this.A02 = i11;
        this.A0F = c1839Fy;
        this.A04 = abstractC2298Yb;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.instagram.common.viewpoint.core.AbstractC2111Qq
    /* JADX INFO: renamed from: A00, reason: merged with bridge method [inline-methods] */
    public final FY A0F(ViewGroup viewGroup, int i10) {
        return new FY(AbstractC2533cy.A00(new C2479c6(this.A0C, this.A0D, this.A05, this.A0A, null, this.A0G, this.A0E).A0P(this.A04).A0U(), this.A03, this.A06, this.A0F), this.A09, this.A0G, this.A00, this.A01, this.A02, this.A07.size(), this.A0C, this.A0A.A2A());
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.instagram.common.viewpoint.core.AbstractC2111Qq
    /* JADX INFO: renamed from: A01, reason: merged with bridge method [inline-methods] */
    public final void A0K(FY fy, int i10) {
        fy.A0q(this.A07.get(i10), this.A0D, this.A0B, this.A0E, this.A06);
        if (!this.A08 && i10 == 0) {
            fy.AJF();
            this.A08 = true;
        }
    }

    @Override // com.instagram.common.viewpoint.core.AbstractC2111Qq
    public final int A0B() {
        return this.A07.size();
    }
}
