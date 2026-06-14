package io.odeeo.internal.b2;

import kotlin.jvm.internal.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f70416a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f70417b;

    /* JADX WARN: Illegal instructions before constructor call */
    public b() {
        boolean z10 = false;
        this(z10, z10, 3, null);
    }

    public static /* synthetic */ b copy$default(b bVar, boolean z10, boolean z11, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = bVar.f70416a;
        }
        if ((i10 & 2) != 0) {
            z11 = bVar.f70417b;
        }
        return bVar.copy(z10, z11);
    }

    public final boolean component1() {
        return this.f70416a;
    }

    public final boolean component2() {
        return this.f70417b;
    }

    @NotNull
    public final b copy(boolean z10, boolean z11) {
        return new b(z10, z11);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f70416a == bVar.f70416a && this.f70417b == bVar.f70417b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v2 */
    public int hashCode() {
        boolean z10 = this.f70416a;
        ?? r02 = z10;
        if (z10) {
            r02 = 1;
        }
        int i10 = r02 * 31;
        boolean z11 = this.f70417b;
        return i10 + (z11 ? 1 : z11);
    }

    public final boolean isMuteShowed() {
        return this.f70416a;
    }

    public final boolean isSkipShowed() {
        return this.f70417b;
    }

    @NotNull
    public String toString() {
        return "ButtonVisibilityState(isMuteShowed=" + this.f70416a + ", isSkipShowed=" + this.f70417b + ')';
    }

    public b(boolean z10, boolean z11) {
        this.f70416a = z10;
        this.f70417b = z11;
    }

    public /* synthetic */ b(boolean z10, boolean z11, int i10, l lVar) {
        this((i10 & 1) != 0 ? false : z10, (i10 & 2) != 0 ? false : z11);
    }
}
