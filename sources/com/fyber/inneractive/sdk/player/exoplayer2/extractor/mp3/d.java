package com.fyber.inneractive.sdk.player.exoplayer2.extractor.mp3;

import com.fyber.inneractive.sdk.player.exoplayer2.util.z;

/* JADX INFO: loaded from: classes5.dex */
public final class d implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long[] f17015a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long[] f17016b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f17017c;

    public d(long[] jArr, long[] jArr2, long j10) {
        this.f17015a = jArr;
        this.f17016b = jArr2;
        this.f17017c = j10;
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.extractor.q
    public final boolean a() {
        return true;
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.extractor.mp3.b
    public final long b(long j10) {
        return this.f17015a[z.a(this.f17016b, j10, true)];
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.extractor.q
    public final long c() {
        return this.f17017c;
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.extractor.q
    public final long a(long j10) {
        return this.f17016b[z.a(this.f17015a, j10, true)];
    }
}
