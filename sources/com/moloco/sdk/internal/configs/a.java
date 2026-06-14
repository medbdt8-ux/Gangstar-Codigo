package com.moloco.sdk.internal.configs;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@StabilityInferred(parameters = 1)
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f47967a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f47968b;

    public a(@NotNull String reportingUrl, int i10) {
        Intrinsics.checkNotNullParameter(reportingUrl, "reportingUrl");
        this.f47967a = reportingUrl;
        this.f47968b = i10;
    }

    @NotNull
    public final String a() {
        return this.f47967a;
    }

    public final int b() {
        return this.f47968b;
    }

    public final int c() {
        return this.f47968b;
    }

    @NotNull
    public final String d() {
        return this.f47967a;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.areEqual(this.f47967a, aVar.f47967a) && this.f47968b == aVar.f47968b;
    }

    public int hashCode() {
        return (this.f47967a.hashCode() * 31) + Integer.hashCode(this.f47968b);
    }

    @NotNull
    public String toString() {
        return "OperationalMetricsConfig(reportingUrl=" + this.f47967a + ", pollingIntervalSeconds=" + this.f47968b + ')';
    }

    @NotNull
    public final a a(@NotNull String reportingUrl, int i10) {
        Intrinsics.checkNotNullParameter(reportingUrl, "reportingUrl");
        return new a(reportingUrl, i10);
    }

    public static /* synthetic */ a a(a aVar, String str, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = aVar.f47967a;
        }
        if ((i11 & 2) != 0) {
            i10 = aVar.f47968b;
        }
        return aVar.a(str, i10);
    }
}
