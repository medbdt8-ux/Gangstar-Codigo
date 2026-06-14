package com.google.android.exoplayer2.mediacodec;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.audio.MpegAudioUtil;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes5.dex */
final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f23109a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f23110b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f23111c;

    i() {
    }

    private long a(long j10) {
        return this.f23109a + Math.max(0L, ((this.f23110b - 529) * 1000000) / j10);
    }

    public long getLastOutputBufferPresentationTimeUs(Format format) {
        return a(format.A);
    }

    public void reset() {
        this.f23109a = 0L;
        this.f23110b = 0L;
        this.f23111c = false;
    }

    public long updateAndGetPresentationTimeUs(Format format, DecoderInputBuffer decoderInputBuffer) {
        if (this.f23110b == 0) {
            this.f23109a = decoderInputBuffer.f21780f;
        }
        if (this.f23111c) {
            return decoderInputBuffer.f21780f;
        }
        ByteBuffer byteBuffer = (ByteBuffer) Assertions.checkNotNull(decoderInputBuffer.f21778c);
        int i10 = 0;
        for (int i11 = 0; i11 < 4; i11++) {
            i10 = (i10 << 8) | (byteBuffer.get(i11) & 255);
        }
        int mpegAudioFrameSampleCount = MpegAudioUtil.parseMpegAudioFrameSampleCount(i10);
        if (mpegAudioFrameSampleCount != -1) {
            long jA = a(format.A);
            this.f23110b += (long) mpegAudioFrameSampleCount;
            return jA;
        }
        this.f23111c = true;
        this.f23110b = 0L;
        this.f23109a = decoderInputBuffer.f21780f;
        Log.w("C2Mp3TimestampTracker", "MPEG audio header is invalid.");
        return decoderInputBuffer.f21780f;
    }
}
