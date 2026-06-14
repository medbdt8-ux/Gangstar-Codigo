package com.instagram.common.viewpoint.core;

import android.util.SparseBooleanArray;
import android.view.ViewGroup;
import java.util.List;

/* JADX INFO: loaded from: assets/audience_network/classes2.dex */
public final class M1 extends AbstractC2111Qq<C1831Fq> {
    public int A00;
    public int A01;
    public int A02;
    public InterfaceC2304Yh A03;
    public C2708fp A04;
    public String A05;
    public List<C2601e5> A06;
    public final SparseBooleanArray A07 = new SparseBooleanArray();
    public final AbstractC2928jd A08;
    public final C2169Sx A09;
    public final C2763gi A0A;
    public final VA A0B;
    public final UK A0C;
    public final Y2 A0D;
    public final C6X A0E;
    public final DZ A0F;

    public M1(C2763gi c2763gi, List<C2601e5> list, AbstractC2928jd abstractC2928jd, VA va2, UK uk, InterfaceC2304Yh interfaceC2304Yh, String str, C6X c6x, DZ dz) {
        this.A0A = c2763gi;
        this.A0B = va2;
        this.A0C = uk;
        this.A09 = uk.A14();
        this.A04 = uk.A1G();
        this.A0D = uk.A1E();
        this.A03 = interfaceC2304Yh;
        this.A08 = abstractC2928jd;
        this.A06 = list;
        this.A05 = str;
        this.A0E = c6x;
        this.A0F = dz;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.instagram.common.viewpoint.core.AbstractC2111Qq
    /* JADX INFO: renamed from: A00, reason: merged with bridge method [inline-methods] */
    public final C1831Fq A0F(ViewGroup viewGroup, int i10) {
        return new C1831Fq(AbstractC2443bW.A00(new C2479c6(this.A0A, this.A0B, this.A03, this.A08, null, this.A04, this.A0D).A0R(this.A0F).A0N(this.A0C).A0U(), this.A0C, this.A05, this.A0E), this.A07, this.A04, this.A06.size(), this.A0A, this.A08.A2A());
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.instagram.common.viewpoint.core.AbstractC2111Qq
    /* JADX INFO: renamed from: A01, reason: merged with bridge method [inline-methods] */
    public final void A0K(C1831Fq c1831Fq, int i10) {
        C2601e5 c2601e5 = this.A06.get(i10);
        c1831Fq.A0q(this.A04);
        c1831Fq.A0p(c2601e5, this.A0B, this.A09, this.A0D, this.A05, this.A00, this.A02, this.A01);
    }

    @Override // com.instagram.common.viewpoint.core.AbstractC2111Qq
    public final int A0B() {
        return this.A06.size();
    }

    public final void A0O(int i10, int i11, int i12) {
        boolean needsUpdate = i10 != this.A00;
        this.A00 = i10;
        this.A02 = i11;
        this.A01 = i12;
        if (needsUpdate) {
            A0G();
        }
    }

    public final void A0P(C2708fp c2708fp) {
        this.A04 = c2708fp;
    }
}
