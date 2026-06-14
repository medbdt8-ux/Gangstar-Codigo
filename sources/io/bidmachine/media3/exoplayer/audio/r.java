package io.bidmachine.media3.exoplayer.audio;

import androidx.annotation.Nullable;
import io.bidmachine.media3.common.audio.AudioProcessor;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.common.util.Util;
import java.nio.ByteBuffer;
import java.util.Arrays;

/* JADX INFO: loaded from: classes9.dex */
final class r extends io.bidmachine.media3.common.audio.f {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int[] f58923i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int[] f58924j;

    r() {
    }

    @Override // io.bidmachine.media3.common.audio.f, io.bidmachine.media3.common.audio.AudioProcessor
    public /* bridge */ /* synthetic */ long getDurationAfterProcessorApplied(long j10) {
        return super.getDurationAfterProcessorApplied(j10);
    }

    @Override // io.bidmachine.media3.common.audio.f
    public AudioProcessor.a onConfigure(AudioProcessor.a aVar) throws AudioProcessor.UnhandledAudioFormatException {
        int[] iArr = this.f58923i;
        if (iArr == null) {
            return AudioProcessor.a.f57802e;
        }
        int i10 = aVar.f57805c;
        if (i10 != 2 && i10 != 4) {
            throw new AudioProcessor.UnhandledAudioFormatException(aVar);
        }
        boolean z10 = aVar.f57804b != iArr.length;
        int i11 = 0;
        while (i11 < iArr.length) {
            int i12 = iArr[i11];
            if (i12 >= aVar.f57804b) {
                throw new AudioProcessor.UnhandledAudioFormatException("Channel map (" + Arrays.toString(iArr) + ") trying to access non-existent input channel.", aVar);
            }
            z10 |= i12 != i11;
            i11++;
        }
        return z10 ? new AudioProcessor.a(aVar.f57803a, iArr.length, aVar.f57805c) : AudioProcessor.a.f57802e;
    }

    @Override // io.bidmachine.media3.common.audio.f
    protected void onFlush() {
        this.f58924j = this.f58923i;
    }

    @Override // io.bidmachine.media3.common.audio.f
    protected void onReset() {
        this.f58924j = null;
        this.f58923i = null;
    }

    @Override // io.bidmachine.media3.common.audio.f, io.bidmachine.media3.common.audio.AudioProcessor
    public void queueInput(ByteBuffer byteBuffer) {
        int[] iArr = (int[]) Assertions.checkNotNull(this.f58924j);
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit();
        ByteBuffer byteBufferB = b(((iLimit - iPosition) / this.f57870b.f57806d) * this.f57871c.f57806d);
        while (iPosition < iLimit) {
            for (int i10 : iArr) {
                int byteDepth = (Util.getByteDepth(this.f57870b.f57805c) * i10) + iPosition;
                int i11 = this.f57870b.f57805c;
                if (i11 == 2) {
                    byteBufferB.putShort(byteBuffer.getShort(byteDepth));
                } else {
                    if (i11 != 4) {
                        throw new IllegalStateException("Unexpected encoding: " + this.f57870b.f57805c);
                    }
                    byteBufferB.putFloat(byteBuffer.getFloat(byteDepth));
                }
            }
            iPosition += this.f57870b.f57806d;
        }
        byteBuffer.position(iLimit);
        byteBufferB.flip();
    }

    public void setChannelMap(@Nullable int[] iArr) {
        this.f58923i = iArr;
    }
}
