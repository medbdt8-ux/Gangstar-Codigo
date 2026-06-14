package com.moloco.sdk.internal.services.bidtoken;

import androidx.compose.runtime.internal.StabilityInferred;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@StabilityInferred(parameters = 1)
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f49101a;

    public f(boolean z10) {
        this.f49101a = z10;
    }

    public final boolean a() {
        return this.f49101a;
    }

    public final boolean b() {
        return this.f49101a;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof f) && this.f49101a == ((f) obj).f49101a;
    }

    public int hashCode() {
        return Boolean.hashCode(this.f49101a);
    }

    @NotNull
    public String toString() {
        return "BidTokenConfig(dbtEnabled=" + this.f49101a + ')';
    }

    @NotNull
    public final f a(boolean z10) {
        return new f(z10);
    }

    public static /* synthetic */ f a(f fVar, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = fVar.f49101a;
        }
        return fVar.a(z10);
    }
}
