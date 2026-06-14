package com.ironsource;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class V7 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f35916a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f35917b;

    public V7(int i10, int i11) {
        this.f35916a = i10;
        this.f35917b = i11;
    }

    public final int a() {
        return this.f35916a;
    }

    public final int b() {
        return this.f35917b;
    }

    public final int c() {
        return this.f35917b;
    }

    public final int d() {
        return this.f35916a;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof V7)) {
            return false;
        }
        V7 v72 = (V7) obj;
        return this.f35916a == v72.f35916a && this.f35917b == v72.f35917b;
    }

    public int hashCode() {
        return (Integer.hashCode(this.f35916a) * 31) + Integer.hashCode(this.f35917b);
    }

    @NotNull
    public String toString() {
        return "ISContainerParams(width=" + this.f35916a + ", height=" + this.f35917b + ")";
    }

    @NotNull
    public final V7 a(int i10, int i11) {
        return new V7(i10, i11);
    }

    public static /* synthetic */ V7 a(V7 v72, int i10, int i11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i10 = v72.f35916a;
        }
        if ((i12 & 2) != 0) {
            i11 = v72.f35917b;
        }
        return v72.a(i10, i11);
    }
}
