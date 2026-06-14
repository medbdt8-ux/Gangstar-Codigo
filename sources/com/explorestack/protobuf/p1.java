package com.explorestack.protobuf;

import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class p1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final p1 f14781c = new p1(-1, -1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f14782a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f14783b;

    private p1(int i10, int i11) {
        this.f14782a = i10;
        this.f14783b = i11;
    }

    static p1 a(int i10, int i11) {
        if (i10 == -1 && i11 == -1) {
            return f14781c;
        }
        if (i10 < 0 || i11 < 0) {
            throw new IllegalArgumentException(String.format("line and column values must be >= 0: line %d, column: %d", Integer.valueOf(i10), Integer.valueOf(i11)));
        }
        return new p1(i10, i11);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof p1)) {
            return false;
        }
        p1 p1Var = (p1) obj;
        return this.f14782a == p1Var.getLine() && this.f14783b == p1Var.getColumn();
    }

    public int getColumn() {
        return this.f14783b;
    }

    public int getLine() {
        return this.f14782a;
    }

    public int hashCode() {
        return Arrays.hashCode(new int[]{this.f14782a, this.f14783b});
    }

    public String toString() {
        return String.format("ParseLocation{line=%d, column=%d}", Integer.valueOf(this.f14782a), Integer.valueOf(this.f14783b));
    }
}
