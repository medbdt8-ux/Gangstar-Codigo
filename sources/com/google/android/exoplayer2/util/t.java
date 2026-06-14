package com.google.android.exoplayer2.util;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class t {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final t f25364c = new t(-1, -1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f25365a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f25366b;

    public t(int i10, int i11) {
        Assertions.checkArgument((i10 == -1 || i10 >= 0) && (i11 == -1 || i11 >= 0));
        this.f25365a = i10;
        this.f25366b = i11;
    }

    public boolean equals(@Nullable Object obj) {
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t)) {
            return false;
        }
        t tVar = (t) obj;
        return this.f25365a == tVar.f25365a && this.f25366b == tVar.f25366b;
    }

    public int getHeight() {
        return this.f25366b;
    }

    public int getWidth() {
        return this.f25365a;
    }

    public int hashCode() {
        int i10 = this.f25366b;
        int i11 = this.f25365a;
        return i10 ^ ((i11 >>> 16) | (i11 << 16));
    }

    public String toString() {
        return this.f25365a + "x" + this.f25366b;
    }
}
