package io.bidmachine.media3.extractor.mp3;

import androidx.media3.common.C;
import io.bidmachine.media3.extractor.h;

/* JADX INFO: loaded from: classes9.dex */
interface f extends h {

    public static class a extends h.b implements f {
        public a() {
            super(-9223372036854775807L);
        }

        @Override // io.bidmachine.media3.extractor.mp3.f
        public int getAverageBitrate() {
            return C.RATE_UNSET_INT;
        }

        @Override // io.bidmachine.media3.extractor.mp3.f
        public long getDataEndPosition() {
            return -1L;
        }

        @Override // io.bidmachine.media3.extractor.mp3.f
        public long getTimeUs(long j10) {
            return 0L;
        }
    }

    int getAverageBitrate();

    long getDataEndPosition();

    @Override // io.bidmachine.media3.extractor.h
    /* synthetic */ long getDurationUs();

    @Override // io.bidmachine.media3.extractor.h
    /* synthetic */ h.a getSeekPoints(long j10);

    long getTimeUs(long j10);

    @Override // io.bidmachine.media3.extractor.h
    /* synthetic */ boolean isSeekable();
}
