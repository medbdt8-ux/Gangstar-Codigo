package com.ironsource;

import com.ironsource.C3646p0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class H {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private C3646p0.a f35031a;

    public H(@NotNull C3646p0.a performance) {
        Intrinsics.checkNotNullParameter(performance, "performance");
        this.f35031a = performance;
    }

    @NotNull
    public final C3646p0.a a() {
        return this.f35031a;
    }

    @NotNull
    public final C3646p0.a b() {
        return this.f35031a;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof H) && this.f35031a == ((H) obj).f35031a;
    }

    public int hashCode() {
        return this.f35031a.hashCode();
    }

    @NotNull
    public String toString() {
        return "AdInstancePerformance(performance=" + this.f35031a + ")";
    }

    @NotNull
    public final H a(@NotNull C3646p0.a performance) {
        Intrinsics.checkNotNullParameter(performance, "performance");
        return new H(performance);
    }

    public final void b(@NotNull C3646p0.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "<set-?>");
        this.f35031a = aVar;
    }

    public static /* synthetic */ H a(H h10, C3646p0.a aVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            aVar = h10.f35031a;
        }
        return h10.a(aVar);
    }
}
