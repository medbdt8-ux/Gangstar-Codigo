package io.bidmachine.media3.exoplayer.audio;

import io.bidmachine.media3.common.audio.AudioProcessor;
import io.bidmachine.media3.common.util.Util;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes9.dex */
final class c0 extends io.bidmachine.media3.common.audio.f {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f58848i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f58849j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f58850k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f58851l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private byte[] f58852m = Util.f58031f;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f58853n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private long f58854o;

    @Override // io.bidmachine.media3.common.audio.f, io.bidmachine.media3.common.audio.AudioProcessor
    public long getDurationAfterProcessorApplied(long j10) {
        return j10 - Util.sampleCountToDurationUs(this.f58849j + this.f58848i, this.f57870b.f57803a);
    }

    @Override // io.bidmachine.media3.common.audio.f, io.bidmachine.media3.common.audio.AudioProcessor
    public ByteBuffer getOutput() {
        int i10;
        if (super.isEnded() && (i10 = this.f58853n) > 0) {
            b(i10).put(this.f58852m, 0, this.f58853n).flip();
            this.f58853n = 0;
        }
        return super.getOutput();
    }

    public long getTrimmedFrameCount() {
        return this.f58854o;
    }

    @Override // io.bidmachine.media3.common.audio.f, io.bidmachine.media3.common.audio.AudioProcessor
    public boolean isEnded() {
        return super.isEnded() && this.f58853n == 0;
    }

    @Override // io.bidmachine.media3.common.audio.f
    public AudioProcessor.a onConfigure(AudioProcessor.a aVar) throws AudioProcessor.UnhandledAudioFormatException {
        int i10 = aVar.f57805c;
        if (i10 != 2 && i10 != 4) {
            throw new AudioProcessor.UnhandledAudioFormatException(aVar);
        }
        this.f58850k = true;
        return (this.f58848i == 0 && this.f58849j == 0) ? AudioProcessor.a.f57802e : aVar;
    }

    @Override // io.bidmachine.media3.common.audio.f
    protected void onFlush() {
        if (this.f58850k) {
            this.f58850k = false;
            int i10 = this.f58849j;
            int i11 = this.f57870b.f57806d;
            this.f58852m = new byte[i10 * i11];
            this.f58851l = this.f58848i * i11;
        }
        this.f58853n = 0;
    }

    @Override // io.bidmachine.media3.common.audio.f
    protected void onQueueEndOfStream() {
        if (this.f58850k) {
            int i10 = this.f58853n;
            if (i10 > 0) {
                this.f58854o += (long) (i10 / this.f57870b.f57806d);
            }
            this.f58853n = 0;
        }
    }

    @Override // io.bidmachine.media3.common.audio.f
    protected void onReset() {
        this.f58852m = Util.f58031f;
    }

    @Override // io.bidmachine.media3.common.audio.f, io.bidmachine.media3.common.audio.AudioProcessor
    public void queueInput(ByteBuffer byteBuffer) {
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit();
        int i10 = iLimit - iPosition;
        if (i10 == 0) {
            return;
        }
        int iMin = Math.min(i10, this.f58851l);
        this.f58854o += (long) (iMin / this.f57870b.f57806d);
        this.f58851l -= iMin;
        byteBuffer.position(iPosition + iMin);
        if (this.f58851l > 0) {
            return;
        }
        int i11 = i10 - iMin;
        int length = (this.f58853n + i11) - this.f58852m.length;
        ByteBuffer byteBufferB = b(length);
        int iConstrainValue = Util.constrainValue(length, 0, this.f58853n);
        byteBufferB.put(this.f58852m, 0, iConstrainValue);
        int iConstrainValue2 = Util.constrainValue(length - iConstrainValue, 0, i11);
        byteBuffer.limit(byteBuffer.position() + iConstrainValue2);
        byteBufferB.put(byteBuffer);
        byteBuffer.limit(iLimit);
        int i12 = i11 - iConstrainValue2;
        int i13 = this.f58853n - iConstrainValue;
        this.f58853n = i13;
        byte[] bArr = this.f58852m;
        System.arraycopy(bArr, iConstrainValue, bArr, 0, i13);
        byteBuffer.get(this.f58852m, this.f58853n, i12);
        this.f58853n += i12;
        byteBufferB.flip();
    }

    public void resetTrimmedFrameCount() {
        this.f58854o = 0L;
    }

    public void setTrimFrameCount(int i10, int i11) {
        this.f58848i = i10;
        this.f58849j = i11;
    }
}
