package com.google.android.exoplayer2;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.source.w;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import com.ironsource.mediationsdk.logger.IronSourceError;

/* JADX INFO: loaded from: classes5.dex */
final class p2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w.b f23506a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f23507b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f23508c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f23509d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f23510e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f23511f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f23512g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f23513h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f23514i;

    p2(w.b bVar, long j10, long j11, long j12, long j13, boolean z10, boolean z11, boolean z12, boolean z13) {
        boolean z14 = true;
        Assertions.checkArgument(!z13 || z11);
        Assertions.checkArgument(!z12 || z11);
        if (z10 && (z11 || z12 || z13)) {
            z14 = false;
        }
        Assertions.checkArgument(z14);
        this.f23506a = bVar;
        this.f23507b = j10;
        this.f23508c = j11;
        this.f23509d = j12;
        this.f23510e = j13;
        this.f23511f = z10;
        this.f23512g = z11;
        this.f23513h = z12;
        this.f23514i = z13;
    }

    public p2 copyWithRequestedContentPositionUs(long j10) {
        return j10 == this.f23508c ? this : new p2(this.f23506a, this.f23507b, j10, this.f23509d, this.f23510e, this.f23511f, this.f23512g, this.f23513h, this.f23514i);
    }

    public p2 copyWithStartPositionUs(long j10) {
        return j10 == this.f23507b ? this : new p2(this.f23506a, j10, this.f23508c, this.f23509d, this.f23510e, this.f23511f, this.f23512g, this.f23513h, this.f23514i);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || p2.class != obj.getClass()) {
            return false;
        }
        p2 p2Var = (p2) obj;
        return this.f23507b == p2Var.f23507b && this.f23508c == p2Var.f23508c && this.f23509d == p2Var.f23509d && this.f23510e == p2Var.f23510e && this.f23511f == p2Var.f23511f && this.f23512g == p2Var.f23512g && this.f23513h == p2Var.f23513h && this.f23514i == p2Var.f23514i && Util.areEqual(this.f23506a, p2Var.f23506a);
    }

    public int hashCode() {
        return ((((((((((((((((IronSourceError.ERROR_NON_EXISTENT_INSTANCE + this.f23506a.hashCode()) * 31) + ((int) this.f23507b)) * 31) + ((int) this.f23508c)) * 31) + ((int) this.f23509d)) * 31) + ((int) this.f23510e)) * 31) + (this.f23511f ? 1 : 0)) * 31) + (this.f23512g ? 1 : 0)) * 31) + (this.f23513h ? 1 : 0)) * 31) + (this.f23514i ? 1 : 0);
    }
}
