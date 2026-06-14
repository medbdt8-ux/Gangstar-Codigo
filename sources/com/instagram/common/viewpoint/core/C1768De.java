package com.instagram.common.viewpoint.core;

import android.util.SparseArray;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.De, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes2.dex */
public final class C1768De<V> {
    public static String[] A03 = {"wnvxif6ytcBGtz0Mqv5PMSHqncXz0DK7", "L7XB5FnCPhx5DqxmHlZAG0IW", "W7hvMAjIuj2lsI", "WrlikZWMylRqaSPi0Ibe0HqhEkIhSSyj", "po5n5kVohPdvLQNJ9M8nO8P4vS7WmOX1", "qra4pPEOgaq041jIiRoYAjwA6HXH5OR", "0kvmHOBdOwqUCsJ2namrKa5OUETi", "Uzr0GTjpGam7FLw5cJa3iEu5W45H5eya"};
    public int A00;
    public final SparseArray<V> A01;
    public final AnonymousClass49<V> A02;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 7 out of bounds for length 7
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:135)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:645)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public final void A05(int i10, V v10) {
        if (this.A00 == -1) {
            AbstractC15473y.A08(this.A01.size() == 0);
            this.A00 = 0;
        }
        if (this.A01.size() > 0) {
            int iKeyAt = this.A01.keyAt(this.A01.size() - 1);
            AbstractC15473y.A07(i10 >= iKeyAt);
            if (iKeyAt == i10) {
                this.A02.A39(this.A01.valueAt(this.A01.size() - 1));
            }
        }
        this.A01.append(i10, v10);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.De != com.facebook.ads.androidx.media3.exoplayer.source.SpannedData<V> */
    public C1768De() {
        this(new AnonymousClass49() { // from class: com.facebook.ads.redexgen.X.nZ
            @Override // com.instagram.common.viewpoint.core.AnonymousClass49
            public final void A39(Object obj) {
            }
        });
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.49 != com.facebook.ads.androidx.media3.common.util.Consumer<V> */
    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.De != com.facebook.ads.androidx.media3.exoplayer.source.SpannedData<V> */
    public C1768De(AnonymousClass49<V> anonymousClass49) {
        this.A01 = new SparseArray<>();
        this.A02 = anonymousClass49;
        this.A00 = -1;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.De != com.facebook.ads.androidx.media3.exoplayer.source.SpannedData<V> */
    public final V A00() {
        return this.A01.valueAt(this.A01.size() - 1);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.De != com.facebook.ads.androidx.media3.exoplayer.source.SpannedData<V> */
    public final V A01(int i10) {
        if (this.A00 == -1) {
            this.A00 = 0;
        }
        while (this.A00 > 0 && i10 < this.A01.keyAt(this.A00)) {
            this.A00--;
        }
        while (this.A00 < this.A01.size() - 1 && i10 >= this.A01.keyAt(this.A00 + 1)) {
            int i11 = this.A00;
            String[] strArr = A03;
            if (strArr[2].length() == strArr[7].length()) {
                break;
            }
            String[] strArr2 = A03;
            strArr2[2] = "5gSetCnK4GRsLk";
            strArr2[7] = "9X4w0tOvMLq1romZr5jnatJ22c9uDFke";
            this.A00 = i11 + 1;
        }
        V vValueAt = this.A01.valueAt(this.A00);
        String[] strArr3 = A03;
        if (strArr3[2].length() != strArr3[7].length()) {
            A03[4] = "mGDCyGfOZW37eucZgDEYXrj36iZYXBw1";
            return vValueAt;
        }
        throw new RuntimeException();
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.De != com.facebook.ads.androidx.media3.exoplayer.source.SpannedData<V> */
    public final void A02() {
        for (int i10 = 0; i10 < this.A01.size(); i10++) {
            this.A02.A39(this.A01.valueAt(i10));
        }
        this.A00 = -1;
        this.A01.clear();
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.De != com.facebook.ads.androidx.media3.exoplayer.source.SpannedData<V> */
    public final void A03(int i10) {
        for (int size = this.A01.size() - 1; size >= 0 && i10 < this.A01.keyAt(size); size--) {
            this.A02.A39(this.A01.valueAt(size));
            this.A01.removeAt(size);
        }
        this.A00 = this.A01.size() > 0 ? Math.min(this.A00, this.A01.size() - 1) : -1;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.De != com.facebook.ads.androidx.media3.exoplayer.source.SpannedData<V> */
    public final void A04(int i10) {
        for (int i11 = 0; i11 < this.A01.size() - 1 && i10 >= this.A01.keyAt(i11 + 1); i11++) {
            this.A02.A39(this.A01.valueAt(i11));
            this.A01.removeAt(i11);
            if (this.A00 > 0) {
                this.A00--;
            }
        }
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.De != com.facebook.ads.androidx.media3.exoplayer.source.SpannedData<V> */
    public final boolean A06() {
        return this.A01.size() == 0;
    }
}
