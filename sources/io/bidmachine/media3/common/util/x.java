package io.bidmachine.media3.common.util;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class x {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final x f58137c = new x(-1, -1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final x f58138d = new x(0, 0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f58139a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f58140b;

    public x(int i10, int i11) {
        Assertions.checkArgument((i10 == -1 || i10 >= 0) && (i11 == -1 || i11 >= 0));
        this.f58139a = i10;
        this.f58140b = i11;
    }

    public boolean equals(@Nullable Object obj) {
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x)) {
            return false;
        }
        x xVar = (x) obj;
        return this.f58139a == xVar.f58139a && this.f58140b == xVar.f58140b;
    }

    public int getHeight() {
        return this.f58140b;
    }

    public int getWidth() {
        return this.f58139a;
    }

    public int hashCode() {
        int i10 = this.f58140b;
        int i11 = this.f58139a;
        return i10 ^ ((i11 >>> 16) | (i11 << 16));
    }

    public String toString() {
        return this.f58139a + "x" + this.f58140b;
    }
}
