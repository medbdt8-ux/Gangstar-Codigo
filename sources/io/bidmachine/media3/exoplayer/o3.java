package io.bidmachine.media3.exoplayer;

import androidx.annotation.Nullable;
import com.ironsource.mediationsdk.logger.IronSourceError;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.exoplayer.source.z;
import java.util.Objects;

/* JADX INFO: loaded from: classes9.dex */
final class o3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final z.b f60149a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f60150b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f60151c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f60152d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f60153e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f60154f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f60155g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f60156h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f60157i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f60158j;

    o3(z.b bVar, long j10, long j11, long j12, long j13, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14) {
        boolean z15 = true;
        Assertions.checkArgument(!z14 || z12);
        Assertions.checkArgument(!z13 || z12);
        if (z11 && (z12 || z13 || z14)) {
            z15 = false;
        }
        Assertions.checkArgument(z15);
        this.f60149a = bVar;
        this.f60150b = j10;
        this.f60151c = j11;
        this.f60152d = j12;
        this.f60153e = j13;
        this.f60154f = z10;
        this.f60155g = z11;
        this.f60156h = z12;
        this.f60157i = z13;
        this.f60158j = z14;
    }

    public o3 copyWithRequestedContentPositionUs(long j10) {
        return j10 == this.f60151c ? this : new o3(this.f60149a, this.f60150b, j10, this.f60152d, this.f60153e, this.f60154f, this.f60155g, this.f60156h, this.f60157i, this.f60158j);
    }

    public o3 copyWithStartPositionUs(long j10) {
        return j10 == this.f60150b ? this : new o3(this.f60149a, j10, this.f60151c, this.f60152d, this.f60153e, this.f60154f, this.f60155g, this.f60156h, this.f60157i, this.f60158j);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || o3.class != obj.getClass()) {
            return false;
        }
        o3 o3Var = (o3) obj;
        return this.f60150b == o3Var.f60150b && this.f60151c == o3Var.f60151c && this.f60152d == o3Var.f60152d && this.f60153e == o3Var.f60153e && this.f60154f == o3Var.f60154f && this.f60155g == o3Var.f60155g && this.f60156h == o3Var.f60156h && this.f60157i == o3Var.f60157i && this.f60158j == o3Var.f60158j && Objects.equals(this.f60149a, o3Var.f60149a);
    }

    public int hashCode() {
        return ((((((((((((((((((IronSourceError.ERROR_NON_EXISTENT_INSTANCE + this.f60149a.hashCode()) * 31) + ((int) this.f60150b)) * 31) + ((int) this.f60151c)) * 31) + ((int) this.f60152d)) * 31) + ((int) this.f60153e)) * 31) + (this.f60154f ? 1 : 0)) * 31) + (this.f60155g ? 1 : 0)) * 31) + (this.f60156h ? 1 : 0)) * 31) + (this.f60157i ? 1 : 0)) * 31) + (this.f60158j ? 1 : 0);
    }
}
