package com.instagram.common.viewpoint.core;

import android.os.Bundle;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.pZ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes2.dex */
public final class C3279pZ implements AnonymousClass24 {
    public final int A00;
    public final C3286pg A01;
    public final boolean A02;
    public final int[] A03;
    public final boolean[] A04;
    public static final String A07 = C5C.A0h(0);
    public static final String A09 = C5C.A0h(1);
    public static final String A08 = C5C.A0h(3);
    public static final String A06 = C5C.A0h(4);
    public static final AnonymousClass23<C3279pZ> A05 = new AnonymousClass23() { // from class: com.facebook.ads.redexgen.X.pa
        @Override // com.instagram.common.viewpoint.core.AnonymousClass23
        public final AnonymousClass24 A6f(Bundle bundle) {
            return C3279pZ.A00(bundle);
        }
    };

    public C3279pZ(C3286pg c3286pg, boolean z10, int[] iArr, boolean[] zArr) {
        this.A00 = c3286pg.A01;
        boolean z11 = false;
        AbstractC15473y.A07(this.A00 == iArr.length && this.A00 == zArr.length);
        this.A01 = c3286pg;
        if (z10 && this.A00 > 1) {
            z11 = true;
        }
        this.A02 = z11;
        this.A03 = (int[]) iArr.clone();
        this.A04 = (boolean[]) zArr.clone();
    }

    public static /* synthetic */ C3279pZ A00(Bundle bundle) {
        C3286pg c3286pg = (C3286pg) C3286pg.A06.A6f((Bundle) AbstractC15473y.A01(bundle.getBundle(A07)));
        int[] iArr = (int[]) AbstractC2986ka.A00(bundle.getIntArray(A09), new int[c3286pg.A01]);
        boolean[] selected = (boolean[]) AbstractC2986ka.A00(bundle.getBooleanArray(A08), new boolean[c3286pg.A01]);
        return new C3279pZ(c3286pg, bundle.getBoolean(A06, false), iArr, selected);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        C3279pZ c3279pZ = (C3279pZ) obj;
        if (this.A02 == c3279pZ.A02 && this.A01.equals(c3279pZ.A01) && Arrays.equals(this.A03, c3279pZ.A03) && Arrays.equals(this.A04, c3279pZ.A04)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return (((((this.A01.hashCode() * 31) + (this.A02 ? 1 : 0)) * 31) + Arrays.hashCode(this.A03)) * 31) + Arrays.hashCode(this.A04);
    }
}
