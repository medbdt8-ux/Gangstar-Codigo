package com.google.android.exoplayer2.extractor.mp3;

import com.google.android.exoplayer2.audio.MpegAudioUtil;

/* JADX INFO: loaded from: classes5.dex */
final class a extends com.google.android.exoplayer2.extractor.b implements f {
    public a(long j10, long j11, MpegAudioUtil.a aVar, boolean z10) {
        super(j10, j11, aVar.f21535f, aVar.f21532c, z10);
    }

    @Override // com.google.android.exoplayer2.extractor.mp3.f
    public long getDataEndPosition() {
        return -1L;
    }

    @Override // com.google.android.exoplayer2.extractor.mp3.f
    public long getTimeUs(long j10) {
        return getTimeUsAtPosition(j10);
    }
}
