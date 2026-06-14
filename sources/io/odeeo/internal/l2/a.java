package io.odeeo.internal.l2;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f73148a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f73149b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f73150c;

    public a(int i10, int i11, int i12) {
        this.f73148a = i10;
        this.f73149b = i11;
        this.f73150c = i12;
    }

    public static /* synthetic */ a copy$default(a aVar, int i10, int i11, int i12, int i13, Object obj) {
        if ((i13 & 1) != 0) {
            i10 = aVar.f73148a;
        }
        if ((i13 & 2) != 0) {
            i11 = aVar.f73149b;
        }
        if ((i13 & 4) != 0) {
            i12 = aVar.f73150c;
        }
        return aVar.copy(i10, i11, i12);
    }

    public final int component1() {
        return this.f73148a;
    }

    public final int component2() {
        return this.f73149b;
    }

    public final int component3() {
        return this.f73150c;
    }

    @NotNull
    public final a copy(int i10, int i11, int i12) {
        return new a(i10, i11, i12);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f73148a == aVar.f73148a && this.f73149b == aVar.f73149b && this.f73150c == aVar.f73150c;
    }

    public final int getLength() {
        return this.f73148a;
    }

    public final int getSpace() {
        return this.f73149b;
    }

    public final int getWidth() {
        return this.f73150c;
    }

    public int hashCode() {
        return (((Integer.hashCode(this.f73148a) * 31) + Integer.hashCode(this.f73149b)) * 31) + Integer.hashCode(this.f73150c);
    }

    @NotNull
    public String toString() {
        return "AudioOnlyVisualizerSize(length=" + this.f73148a + ", space=" + this.f73149b + ", width=" + this.f73150c + ')';
    }
}
