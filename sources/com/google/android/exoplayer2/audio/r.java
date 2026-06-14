package com.google.android.exoplayer2.audio;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.audio.AudioProcessor;
import com.google.android.exoplayer2.util.Assertions;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes5.dex */
final class r extends q {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int[] f21610i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int[] f21611j;

    r() {
    }

    @Override // com.google.android.exoplayer2.audio.q
    protected void b() {
        this.f21611j = this.f21610i;
    }

    @Override // com.google.android.exoplayer2.audio.q
    protected void d() {
        this.f21611j = null;
        this.f21610i = null;
    }

    @Override // com.google.android.exoplayer2.audio.q
    public AudioProcessor.a onConfigure(AudioProcessor.a aVar) throws AudioProcessor.UnhandledAudioFormatException {
        int[] iArr = this.f21610i;
        if (iArr == null) {
            return AudioProcessor.a.f21446e;
        }
        if (aVar.f21449c != 2) {
            throw new AudioProcessor.UnhandledAudioFormatException(aVar);
        }
        boolean z10 = aVar.f21448b != iArr.length;
        int i10 = 0;
        while (i10 < iArr.length) {
            int i11 = iArr[i10];
            if (i11 >= aVar.f21448b) {
                throw new AudioProcessor.UnhandledAudioFormatException(aVar);
            }
            z10 |= i11 != i10;
            i10++;
        }
        return z10 ? new AudioProcessor.a(aVar.f21447a, iArr.length, 2) : AudioProcessor.a.f21446e;
    }

    @Override // com.google.android.exoplayer2.audio.q, com.google.android.exoplayer2.audio.AudioProcessor
    public void queueInput(ByteBuffer byteBuffer) {
        int[] iArr = (int[]) Assertions.checkNotNull(this.f21611j);
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit();
        ByteBuffer byteBufferE = e(((iLimit - iPosition) / this.f21603b.f21450d) * this.f21604c.f21450d);
        while (iPosition < iLimit) {
            for (int i10 : iArr) {
                byteBufferE.putShort(byteBuffer.getShort((i10 * 2) + iPosition));
            }
            iPosition += this.f21603b.f21450d;
        }
        byteBuffer.position(iLimit);
        byteBufferE.flip();
    }

    public void setChannelMap(@Nullable int[] iArr) {
        this.f21610i = iArr;
    }
}
