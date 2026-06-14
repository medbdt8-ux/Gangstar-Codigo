package io.bidmachine.media3.exoplayer.audio;

import io.bidmachine.media3.common.audio.AudioProcessor;
import io.bidmachine.media3.common.util.Util;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes9.dex */
final class b0 extends io.bidmachine.media3.common.audio.f {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final int f58845i = Float.floatToIntBits(Float.NaN);

    b0() {
    }

    private static void c(int i10, ByteBuffer byteBuffer) {
        int iFloatToIntBits = Float.floatToIntBits((float) (((double) i10) * 4.656612875245797E-10d));
        if (iFloatToIntBits == f58845i) {
            iFloatToIntBits = Float.floatToIntBits(0.0f);
        }
        byteBuffer.putInt(iFloatToIntBits);
    }

    @Override // io.bidmachine.media3.common.audio.f, io.bidmachine.media3.common.audio.AudioProcessor
    public /* bridge */ /* synthetic */ long getDurationAfterProcessorApplied(long j10) {
        return super.getDurationAfterProcessorApplied(j10);
    }

    @Override // io.bidmachine.media3.common.audio.f
    public AudioProcessor.a onConfigure(AudioProcessor.a aVar) throws AudioProcessor.UnhandledAudioFormatException {
        int i10 = aVar.f57805c;
        if (Util.isEncodingHighResolutionPcm(i10)) {
            return i10 != 4 ? new AudioProcessor.a(aVar.f57803a, aVar.f57804b, 4) : AudioProcessor.a.f57802e;
        }
        throw new AudioProcessor.UnhandledAudioFormatException(aVar);
    }

    @Override // io.bidmachine.media3.common.audio.f, io.bidmachine.media3.common.audio.AudioProcessor
    public void queueInput(ByteBuffer byteBuffer) {
        ByteBuffer byteBufferB;
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit();
        int i10 = iLimit - iPosition;
        int i11 = this.f57870b.f57805c;
        if (i11 == 21) {
            byteBufferB = b((i10 / 3) * 4);
            while (iPosition < iLimit) {
                c(((byteBuffer.get(iPosition) & 255) << 8) | ((byteBuffer.get(iPosition + 1) & 255) << 16) | ((byteBuffer.get(iPosition + 2) & 255) << 24), byteBufferB);
                iPosition += 3;
            }
        } else if (i11 == 22) {
            byteBufferB = b(i10);
            while (iPosition < iLimit) {
                c((byteBuffer.get(iPosition) & 255) | ((byteBuffer.get(iPosition + 1) & 255) << 8) | ((byteBuffer.get(iPosition + 2) & 255) << 16) | ((byteBuffer.get(iPosition + 3) & 255) << 24), byteBufferB);
                iPosition += 4;
            }
        } else if (i11 == 1342177280) {
            byteBufferB = b((i10 / 3) * 4);
            while (iPosition < iLimit) {
                c(((byteBuffer.get(iPosition + 2) & 255) << 8) | ((byteBuffer.get(iPosition + 1) & 255) << 16) | ((byteBuffer.get(iPosition) & 255) << 24), byteBufferB);
                iPosition += 3;
            }
        } else {
            if (i11 != 1610612736) {
                throw new IllegalStateException();
            }
            byteBufferB = b(i10);
            while (iPosition < iLimit) {
                c((byteBuffer.get(iPosition + 3) & 255) | ((byteBuffer.get(iPosition + 2) & 255) << 8) | ((byteBuffer.get(iPosition + 1) & 255) << 16) | ((byteBuffer.get(iPosition) & 255) << 24), byteBufferB);
                iPosition += 4;
            }
        }
        byteBuffer.position(byteBuffer.limit());
        byteBufferB.flip();
    }
}
