package com.fyber.inneractive.sdk.player.exoplayer2.extractor.mp3;

import com.fyber.inneractive.sdk.player.exoplayer2.util.z;

/* JADX INFO: loaded from: classes5.dex */
public final class a implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f16997a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f16998b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f16999c;

    public a(int i10, long j10, long j11) {
        this.f16997a = j10;
        this.f16998b = i10;
        this.f16999c = j11 == -1 ? -9223372036854775807L : b(j11);
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.extractor.q
    public final boolean a() {
        return this.f16999c != -9223372036854775807L;
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.extractor.mp3.b
    public final long b(long j10) {
        return (Math.max(0L, j10 - this.f16997a) * 8000000) / ((long) this.f16998b);
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.extractor.q
    public final long c() {
        return this.f16999c;
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.extractor.q
    public final long a(long j10) {
        long j11 = this.f16999c;
        if (j11 == -9223372036854775807L) {
            return 0L;
        }
        int i10 = z.f18094a;
        long jMax = Math.max(0L, Math.min(j10, j11));
        return ((jMax * ((long) this.f16998b)) / 8000000) + this.f16997a;
    }
}
