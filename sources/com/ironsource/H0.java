package com.ironsource;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class H0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f35032a;

    public H0(long j10) {
        this.f35032a = j10;
    }

    public final long a() {
        return this.f35032a;
    }

    public final long b() {
        return this.f35032a;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof H0) && this.f35032a == ((H0) obj).f35032a;
    }

    public int hashCode() {
        return Long.hashCode(this.f35032a);
    }

    @NotNull
    public String toString() {
        return "AdUnitInteractionData(impressionTimeout=" + this.f35032a + ")";
    }

    @NotNull
    public final H0 a(long j10) {
        return new H0(j10);
    }

    public static /* synthetic */ H0 a(H0 h02, long j10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            j10 = h02.f35032a;
        }
        return h02.a(j10);
    }
}
