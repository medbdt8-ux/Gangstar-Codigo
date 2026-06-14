package com.instagram.common.viewpoint.core;

import android.net.Uri;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.2y, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes2.dex */
public final class C15232y {
    public final Uri A00;
    public final List<Integer> A01;

    @Deprecated
    public final List<Integer> A02;
    public final Map<String, String> A03;

    @Deprecated
    public final Map<String, String> A04;
    public final UUID A05;

    @Deprecated
    public final UUID A06;
    public final boolean A07;
    public final boolean A08;
    public final boolean A09;
    public final byte[] A0A;

    public C15232y(C15222x c15222x) {
        byte[] bArrCopyOf;
        AbstractC15473y.A08((c15222x.A04 && c15222x.A00 == null) ? false : true);
        this.A05 = (UUID) AbstractC15473y.A01(c15222x.A03);
        this.A06 = this.A05;
        this.A00 = c15222x.A00;
        this.A04 = c15222x.A02;
        this.A03 = c15222x.A02;
        this.A08 = c15222x.A05;
        this.A07 = c15222x.A04;
        this.A09 = c15222x.A06;
        this.A02 = c15222x.A01;
        this.A01 = c15222x.A01;
        if (c15222x.A07 != null) {
            bArrCopyOf = Arrays.copyOf(c15222x.A07, c15222x.A07.length);
        } else {
            bArrCopyOf = null;
        }
        this.A0A = bArrCopyOf;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C15232y)) {
            return false;
        }
        C15232y c15232y = (C15232y) obj;
        if (this.A05.equals(c15232y.A05) && C5C.A1E(this.A00, c15232y.A00) && C5C.A1E(this.A03, c15232y.A03) && this.A08 == c15232y.A08 && this.A07 == c15232y.A07 && this.A09 == c15232y.A09 && this.A01.equals(c15232y.A01) && Arrays.equals(this.A0A, c15232y.A0A)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return (((((((((((((this.A05.hashCode() * 31) + (this.A00 != null ? this.A00.hashCode() : 0)) * 31) + this.A03.hashCode()) * 31) + (this.A08 ? 1 : 0)) * 31) + (this.A07 ? 1 : 0)) * 31) + (this.A09 ? 1 : 0)) * 31) + this.A01.hashCode()) * 31) + Arrays.hashCode(this.A0A);
    }
}
