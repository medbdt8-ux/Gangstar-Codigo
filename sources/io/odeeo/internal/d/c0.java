package io.odeeo.internal.d;

import androidx.annotation.Nullable;
import com.ironsource.mediationsdk.logger.IronSourceError;
import io.odeeo.internal.c0.t;

/* JADX INFO: loaded from: classes10.dex */
public final class c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final t.a f70924a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f70925b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f70926c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f70927d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f70928e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f70929f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f70930g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f70931h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f70932i;

    public c0(t.a aVar, long j10, long j11, long j12, long j13, boolean z10, boolean z11, boolean z12, boolean z13) {
        boolean z14 = true;
        io.odeeo.internal.s0.a.checkArgument(!z13 || z11);
        io.odeeo.internal.s0.a.checkArgument(!z12 || z11);
        if (z10 && (z11 || z12 || z13)) {
            z14 = false;
        }
        io.odeeo.internal.s0.a.checkArgument(z14);
        this.f70924a = aVar;
        this.f70925b = j10;
        this.f70926c = j11;
        this.f70927d = j12;
        this.f70928e = j13;
        this.f70929f = z10;
        this.f70930g = z11;
        this.f70931h = z12;
        this.f70932i = z13;
    }

    public c0 copyWithRequestedContentPositionUs(long j10) {
        return j10 == this.f70926c ? this : new c0(this.f70924a, this.f70925b, j10, this.f70927d, this.f70928e, this.f70929f, this.f70930g, this.f70931h, this.f70932i);
    }

    public c0 copyWithStartPositionUs(long j10) {
        return j10 == this.f70925b ? this : new c0(this.f70924a, j10, this.f70926c, this.f70927d, this.f70928e, this.f70929f, this.f70930g, this.f70931h, this.f70932i);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || c0.class != obj.getClass()) {
            return false;
        }
        c0 c0Var = (c0) obj;
        return this.f70925b == c0Var.f70925b && this.f70926c == c0Var.f70926c && this.f70927d == c0Var.f70927d && this.f70928e == c0Var.f70928e && this.f70929f == c0Var.f70929f && this.f70930g == c0Var.f70930g && this.f70931h == c0Var.f70931h && this.f70932i == c0Var.f70932i && io.odeeo.internal.s0.g0.areEqual(this.f70924a, c0Var.f70924a);
    }

    public int hashCode() {
        return ((((((((((((((((this.f70924a.hashCode() + IronSourceError.ERROR_NON_EXISTENT_INSTANCE) * 31) + ((int) this.f70925b)) * 31) + ((int) this.f70926c)) * 31) + ((int) this.f70927d)) * 31) + ((int) this.f70928e)) * 31) + (this.f70929f ? 1 : 0)) * 31) + (this.f70930g ? 1 : 0)) * 31) + (this.f70931h ? 1 : 0)) * 31) + (this.f70932i ? 1 : 0);
    }
}
