package io.bidmachine.media3.exoplayer.mediacodec;

import androidx.annotation.IntRange;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.decoder.DecoderInputBuffer;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes9.dex */
final class h extends DecoderInputBuffer {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f60099k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f60100l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f60101m;

    public h() {
        super(2);
        this.f60101m = 32;
    }

    private boolean c(DecoderInputBuffer decoderInputBuffer) {
        ByteBuffer byteBuffer;
        if (!hasSamples()) {
            return true;
        }
        if (this.f60100l >= this.f60101m) {
            return false;
        }
        ByteBuffer byteBuffer2 = decoderInputBuffer.f58454e;
        return byteBuffer2 == null || (byteBuffer = this.f58454e) == null || byteBuffer.position() + byteBuffer2.remaining() <= 3072000;
    }

    public boolean append(DecoderInputBuffer decoderInputBuffer) {
        Assertions.checkArgument(!decoderInputBuffer.isEncrypted());
        Assertions.checkArgument(!decoderInputBuffer.hasSupplementalData());
        Assertions.checkArgument(!decoderInputBuffer.isEndOfStream());
        if (!c(decoderInputBuffer)) {
            return false;
        }
        int i10 = this.f60100l;
        this.f60100l = i10 + 1;
        if (i10 == 0) {
            this.f58456g = decoderInputBuffer.f58456g;
            if (decoderInputBuffer.isKeyFrame()) {
                setFlags(1);
            }
        }
        ByteBuffer byteBuffer = decoderInputBuffer.f58454e;
        if (byteBuffer != null) {
            ensureSpaceForWrite(byteBuffer.remaining());
            this.f58454e.put(byteBuffer);
        }
        this.f60099k = decoderInputBuffer.f58456g;
        return true;
    }

    @Override // io.bidmachine.media3.decoder.DecoderInputBuffer, q7.a
    public void clear() {
        super.clear();
        this.f60100l = 0;
    }

    public long getFirstSampleTimeUs() {
        return this.f58456g;
    }

    public long getLastSampleTimeUs() {
        return this.f60099k;
    }

    public int getSampleCount() {
        return this.f60100l;
    }

    public boolean hasSamples() {
        return this.f60100l > 0;
    }

    public void setMaxSampleCount(@IntRange(from = 1) int i10) {
        Assertions.checkArgument(i10 > 0);
        this.f60101m = i10;
    }
}
