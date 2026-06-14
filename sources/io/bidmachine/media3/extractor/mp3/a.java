package io.bidmachine.media3.extractor.mp3;

import io.bidmachine.media3.extractor.MpegAudioUtil;

/* JADX INFO: loaded from: classes9.dex */
final class a extends io.bidmachine.media3.extractor.b implements f {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final long f61875h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f61876i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final int f61877j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final boolean f61878k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final long f61879l;

    public a(long j10, long j11, MpegAudioUtil.a aVar, boolean z10) {
        this(j10, j11, aVar.f61574f, aVar.f61571c, z10);
    }

    public a copyWithNewDataEndPosition(long j10) {
        return new a(j10, this.f61875h, this.f61876i, this.f61877j, this.f61878k);
    }

    @Override // io.bidmachine.media3.extractor.mp3.f
    public int getAverageBitrate() {
        return this.f61876i;
    }

    @Override // io.bidmachine.media3.extractor.mp3.f
    public long getDataEndPosition() {
        return this.f61879l;
    }

    @Override // io.bidmachine.media3.extractor.mp3.f
    public long getTimeUs(long j10) {
        return getTimeUsAtPosition(j10);
    }

    public a(long j10, long j11, int i10, int i11, boolean z10) {
        super(j10, j11, i10, i11, z10);
        this.f61875h = j11;
        this.f61876i = i10;
        this.f61877j = i11;
        this.f61878k = z10;
        this.f61879l = j10 == -1 ? -1L : j10;
    }
}
