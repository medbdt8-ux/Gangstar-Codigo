package com.google.common.collect;

import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes6.dex */
class CompactLinkedHashMap<K, V> extends CompactHashMap<K, V> {
    private final boolean accessOrder;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    transient long[] f26494l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private transient int f26495m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private transient int f26496n;

    CompactLinkedHashMap() {
        this(3);
    }

    private int X(int i10) {
        return ((int) (Y(i10) >>> 32)) - 1;
    }

    private long Y(int i10) {
        return Z()[i10];
    }

    private long[] Z() {
        long[] jArr = this.f26494l;
        Objects.requireNonNull(jArr);
        return jArr;
    }

    private void a0(int i10, long j10) {
        Z()[i10] = j10;
    }

    private void b0(int i10, int i11) {
        a0(i10, (Y(i10) & 4294967295L) | (((long) (i11 + 1)) << 32));
    }

    private void c0(int i10, int i11) {
        if (i10 == -2) {
            this.f26495m = i11;
        } else {
            d0(i10, i11);
        }
        if (i11 == -2) {
            this.f26496n = i10;
        } else {
            b0(i11, i10);
        }
    }

    public static <K, V> CompactLinkedHashMap<K, V> create() {
        return new CompactLinkedHashMap<>();
    }

    public static <K, V> CompactLinkedHashMap<K, V> createWithExpectedSize(int i10) {
        return new CompactLinkedHashMap<>(i10);
    }

    private void d0(int i10, int i11) {
        a0(i10, (Y(i10) & (-4294967296L)) | (((long) (i11 + 1)) & 4294967295L));
    }

    @Override // com.google.common.collect.CompactHashMap
    void D(int i10) {
        super.D(i10);
        this.f26495m = -2;
        this.f26496n = -2;
    }

    @Override // com.google.common.collect.CompactHashMap
    void E(int i10, Object obj, Object obj2, int i11, int i12) {
        super.E(i10, obj, obj2, i11, i12);
        c0(this.f26496n, i10);
        c0(i10, -2);
    }

    @Override // com.google.common.collect.CompactHashMap
    void H(int i10, int i11) {
        int size = size() - 1;
        super.H(i10, i11);
        c0(X(i10), z(i10));
        if (i10 < size) {
            c0(X(size), i10);
            c0(i10, z(size));
        }
        a0(size, 0L);
    }

    @Override // com.google.common.collect.CompactHashMap
    void O(int i10) {
        super.O(i10);
        this.f26494l = Arrays.copyOf(Z(), i10);
    }

    @Override // com.google.common.collect.CompactHashMap, java.util.AbstractMap, java.util.Map
    public void clear() {
        if (I()) {
            return;
        }
        this.f26495m = -2;
        this.f26496n = -2;
        long[] jArr = this.f26494l;
        if (jArr != null) {
            Arrays.fill(jArr, 0, size(), 0L);
        }
        super.clear();
    }

    @Override // com.google.common.collect.CompactHashMap
    void n(int i10) {
        if (this.accessOrder) {
            c0(X(i10), z(i10));
            c0(this.f26496n, i10);
            c0(i10, -2);
            B();
        }
    }

    @Override // com.google.common.collect.CompactHashMap
    int o(int i10, int i11) {
        return i10 >= size() ? i11 : i10;
    }

    @Override // com.google.common.collect.CompactHashMap
    int p() {
        int iP = super.p();
        this.f26494l = new long[iP];
        return iP;
    }

    @Override // com.google.common.collect.CompactHashMap
    Map q() {
        Map mapQ = super.q();
        this.f26494l = null;
        return mapQ;
    }

    @Override // com.google.common.collect.CompactHashMap
    Map s(int i10) {
        return new LinkedHashMap(i10, 1.0f, this.accessOrder);
    }

    @Override // com.google.common.collect.CompactHashMap
    int y() {
        return this.f26495m;
    }

    @Override // com.google.common.collect.CompactHashMap
    int z(int i10) {
        return ((int) Y(i10)) - 1;
    }

    CompactLinkedHashMap(int i10) {
        this(i10, false);
    }

    CompactLinkedHashMap(int i10, boolean z10) {
        super(i10);
        this.accessOrder = z10;
    }
}
