package com.google.android.exoplayer2.audio;

import com.google.android.exoplayer2.audio.AudioProcessor;
import com.google.android.exoplayer2.util.Util;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes5.dex */
final class z extends q {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f21676i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f21677j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f21678k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f21679l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private byte[] f21680m = Util.f25292f;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f21681n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private long f21682o;

    @Override // com.google.android.exoplayer2.audio.q
    protected void b() {
        if (this.f21678k) {
            this.f21678k = false;
            int i10 = this.f21677j;
            int i11 = this.f21603b.f21450d;
            this.f21680m = new byte[i10 * i11];
            this.f21679l = this.f21676i * i11;
        }
        this.f21681n = 0;
    }

    @Override // com.google.android.exoplayer2.audio.q
    protected void c() {
        if (this.f21678k) {
            int i10 = this.f21681n;
            if (i10 > 0) {
                this.f21682o += (long) (i10 / this.f21603b.f21450d);
            }
            this.f21681n = 0;
        }
    }

    @Override // com.google.android.exoplayer2.audio.q
    protected void d() {
        this.f21680m = Util.f25292f;
    }

    @Override // com.google.android.exoplayer2.audio.q, com.google.android.exoplayer2.audio.AudioProcessor
    public ByteBuffer getOutput() {
        int i10;
        if (super.isEnded() && (i10 = this.f21681n) > 0) {
            e(i10).put(this.f21680m, 0, this.f21681n).flip();
            this.f21681n = 0;
        }
        return super.getOutput();
    }

    public long getTrimmedFrameCount() {
        return this.f21682o;
    }

    @Override // com.google.android.exoplayer2.audio.q, com.google.android.exoplayer2.audio.AudioProcessor
    public boolean isEnded() {
        return super.isEnded() && this.f21681n == 0;
    }

    @Override // com.google.android.exoplayer2.audio.q
    public AudioProcessor.a onConfigure(AudioProcessor.a aVar) throws AudioProcessor.UnhandledAudioFormatException {
        if (aVar.f21449c != 2) {
            throw new AudioProcessor.UnhandledAudioFormatException(aVar);
        }
        this.f21678k = true;
        return (this.f21676i == 0 && this.f21677j == 0) ? AudioProcessor.a.f21446e : aVar;
    }

    @Override // com.google.android.exoplayer2.audio.q, com.google.android.exoplayer2.audio.AudioProcessor
    public void queueInput(ByteBuffer byteBuffer) {
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit();
        int i10 = iLimit - iPosition;
        if (i10 == 0) {
            return;
        }
        int iMin = Math.min(i10, this.f21679l);
        this.f21682o += (long) (iMin / this.f21603b.f21450d);
        this.f21679l -= iMin;
        byteBuffer.position(iPosition + iMin);
        if (this.f21679l > 0) {
            return;
        }
        int i11 = i10 - iMin;
        int length = (this.f21681n + i11) - this.f21680m.length;
        ByteBuffer byteBufferE = e(length);
        int iConstrainValue = Util.constrainValue(length, 0, this.f21681n);
        byteBufferE.put(this.f21680m, 0, iConstrainValue);
        int iConstrainValue2 = Util.constrainValue(length - iConstrainValue, 0, i11);
        byteBuffer.limit(byteBuffer.position() + iConstrainValue2);
        byteBufferE.put(byteBuffer);
        byteBuffer.limit(iLimit);
        int i12 = i11 - iConstrainValue2;
        int i13 = this.f21681n - iConstrainValue;
        this.f21681n = i13;
        byte[] bArr = this.f21680m;
        System.arraycopy(bArr, iConstrainValue, bArr, 0, i13);
        byteBuffer.get(this.f21680m, this.f21681n, i12);
        this.f21681n += i12;
        byteBufferE.flip();
    }

    public void resetTrimmedFrameCount() {
        this.f21682o = 0L;
    }

    public void setTrimFrameCount(int i10, int i11) {
        this.f21676i = i10;
        this.f21677j = i11;
    }
}
