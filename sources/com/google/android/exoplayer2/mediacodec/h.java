package com.google.android.exoplayer2.mediacodec;

import androidx.annotation.IntRange;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.google.android.exoplayer2.util.Assertions;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes5.dex */
final class h extends DecoderInputBuffer {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private long f23106j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f23107k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f23108l;

    public h() {
        super(2);
        this.f23108l = 32;
    }

    private boolean c(DecoderInputBuffer decoderInputBuffer) {
        ByteBuffer byteBuffer;
        if (!hasSamples()) {
            return true;
        }
        if (this.f23107k >= this.f23108l || decoderInputBuffer.isDecodeOnly() != isDecodeOnly()) {
            return false;
        }
        ByteBuffer byteBuffer2 = decoderInputBuffer.f21778c;
        return byteBuffer2 == null || (byteBuffer = this.f21778c) == null || byteBuffer.position() + byteBuffer2.remaining() <= 3072000;
    }

    public boolean append(DecoderInputBuffer decoderInputBuffer) {
        Assertions.checkArgument(!decoderInputBuffer.isEncrypted());
        Assertions.checkArgument(!decoderInputBuffer.hasSupplementalData());
        Assertions.checkArgument(!decoderInputBuffer.isEndOfStream());
        if (!c(decoderInputBuffer)) {
            return false;
        }
        int i10 = this.f23107k;
        this.f23107k = i10 + 1;
        if (i10 == 0) {
            this.f21780f = decoderInputBuffer.f21780f;
            if (decoderInputBuffer.isKeyFrame()) {
                setFlags(1);
            }
        }
        if (decoderInputBuffer.isDecodeOnly()) {
            setFlags(Integer.MIN_VALUE);
        }
        ByteBuffer byteBuffer = decoderInputBuffer.f21778c;
        if (byteBuffer != null) {
            ensureSpaceForWrite(byteBuffer.remaining());
            this.f21778c.put(byteBuffer);
        }
        this.f23106j = decoderInputBuffer.f21780f;
        return true;
    }

    @Override // com.google.android.exoplayer2.decoder.DecoderInputBuffer, k2.a
    public void clear() {
        super.clear();
        this.f23107k = 0;
    }

    public long getFirstSampleTimeUs() {
        return this.f21780f;
    }

    public long getLastSampleTimeUs() {
        return this.f23106j;
    }

    public int getSampleCount() {
        return this.f23107k;
    }

    public boolean hasSamples() {
        return this.f23107k > 0;
    }

    public void setMaxSampleCount(@IntRange(from = 1) int i10) {
        Assertions.checkArgument(i10 > 0);
        this.f23108l = i10;
    }
}
