package com.google.android.exoplayer2.extractor.mp3;

import com.google.android.exoplayer2.extractor.g;

/* JADX INFO: loaded from: classes5.dex */
interface f extends g {

    public static class a extends g.b implements f {
        public a() {
            super(-9223372036854775807L);
        }

        @Override // com.google.android.exoplayer2.extractor.mp3.f
        public long getDataEndPosition() {
            return -1L;
        }

        @Override // com.google.android.exoplayer2.extractor.mp3.f
        public long getTimeUs(long j10) {
            return 0L;
        }
    }

    long getDataEndPosition();

    @Override // com.google.android.exoplayer2.extractor.g
    /* synthetic */ long getDurationUs();

    @Override // com.google.android.exoplayer2.extractor.g
    /* synthetic */ g.a getSeekPoints(long j10);

    long getTimeUs(long j10);

    @Override // com.google.android.exoplayer2.extractor.g
    /* synthetic */ boolean isSeekable();
}
