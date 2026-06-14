package com.moloco.sdk.internal.services.bidtoken;

import androidx.compose.runtime.internal.StabilityInferred;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@StabilityInferred(parameters = 1)
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f49118a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f49119b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f49120c;

    public j(long j10, int i10, long j11) {
        this.f49118a = j10;
        this.f49119b = i10;
        this.f49120c = j11;
    }

    public final long a() {
        return this.f49118a;
    }

    public final int b() {
        return this.f49119b;
    }

    public final long c() {
        return this.f49120c;
    }

    public final long d() {
        return this.f49120c;
    }

    public final int e() {
        return this.f49119b;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return this.f49118a == jVar.f49118a && this.f49119b == jVar.f49119b && this.f49120c == jVar.f49120c;
    }

    public final long f() {
        return this.f49118a;
    }

    public int hashCode() {
        return (((Long.hashCode(this.f49118a) * 31) + Integer.hashCode(this.f49119b)) * 31) + Long.hashCode(this.f49120c);
    }

    @NotNull
    public String toString() {
        return "BidTokenHttpRequestInfo(requestTimeoutMillis=" + this.f49118a + ", fetchRetryMax=" + this.f49119b + ", fetchRetryDelayMillis=" + this.f49120c + ')';
    }

    @NotNull
    public final j a(long j10, int i10, long j11) {
        return new j(j10, i10, j11);
    }

    public static /* synthetic */ j a(j jVar, long j10, int i10, long j11, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            j10 = jVar.f49118a;
        }
        long j12 = j10;
        if ((i11 & 2) != 0) {
            i10 = jVar.f49119b;
        }
        int i12 = i10;
        if ((i11 & 4) != 0) {
            j11 = jVar.f49120c;
        }
        return jVar.a(j12, i12, j11);
    }
}
