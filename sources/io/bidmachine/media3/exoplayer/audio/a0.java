package io.bidmachine.media3.exoplayer.audio;

import androidx.media3.exoplayer.audio.SilenceSkippingAudioProcessor;
import io.bidmachine.media3.common.audio.AudioProcessor;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.common.util.Util;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes9.dex */
public final class a0 extends io.bidmachine.media3.common.audio.f {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final float f58824i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final short f58825j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final int f58826k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final long f58827l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final long f58828m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f58829n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f58830o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f58831p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private long f58832q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f58833r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private byte[] f58834s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f58835t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f58836u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private byte[] f58837v;

    public a0() {
        this(100000L, 0.2f, 2000000L, 10, SilenceSkippingAudioProcessor.DEFAULT_SILENCE_THRESHOLD_LEVEL);
    }

    private int c(float f10) {
        return d((int) f10);
    }

    private int d(int i10) {
        int i11 = this.f58829n;
        return (i10 / i11) * i11;
    }

    private int e(int i10, int i11) {
        int i12 = this.f58826k;
        return i12 + ((((100 - i12) * (i10 * 1000)) / i11) / 1000);
    }

    private int f(int i10, int i11) {
        return (((this.f58826k - 100) * ((i10 * 1000) / i11)) / 1000) + 100;
    }

    private int g(int i10) {
        int iH = ((h(this.f58828m) - this.f58833r) * this.f58829n) - (this.f58834s.length / 2);
        Assertions.checkState(iH >= 0);
        return c(Math.min((i10 * this.f58824i) + 0.5f, iH));
    }

    private int h(long j10) {
        return (int) ((j10 * ((long) this.f57870b.f57803a)) / 1000000);
    }

    private int i(ByteBuffer byteBuffer) {
        for (int iLimit = byteBuffer.limit() - 1; iLimit >= byteBuffer.position(); iLimit -= 2) {
            if (k(byteBuffer.get(iLimit), byteBuffer.get(iLimit - 1))) {
                int i10 = this.f58829n;
                return ((iLimit / i10) * i10) + i10;
            }
        }
        return byteBuffer.position();
    }

    private int j(ByteBuffer byteBuffer) {
        for (int iPosition = byteBuffer.position() + 1; iPosition < byteBuffer.limit(); iPosition += 2) {
            if (k(byteBuffer.get(iPosition), byteBuffer.get(iPosition - 1))) {
                int i10 = this.f58829n;
                return i10 * (iPosition / i10);
            }
        }
        return byteBuffer.limit();
    }

    private boolean k(byte b10, byte b11) {
        return Math.abs(t(b10, b11)) > this.f58825j;
    }

    private void l(byte[] bArr, int i10, int i11) {
        if (i11 == 3) {
            return;
        }
        for (int i12 = 0; i12 < i10; i12 += 2) {
            r(bArr, i12, (t(bArr[i12 + 1], bArr[i12]) * (i11 == 0 ? f(i12, i10 - 1) : i11 == 2 ? e(i12, i10 - 1) : this.f58826k)) / 100);
        }
    }

    private void m(ByteBuffer byteBuffer) {
        b(byteBuffer.remaining()).put(byteBuffer).flip();
    }

    private void n(byte[] bArr, int i10, int i11) {
        Assertions.checkArgument(i10 % this.f58829n == 0, "byteOutput size is not aligned to frame size " + i10);
        l(bArr, i10, i11);
        b(i10).put(bArr, 0, i10).flip();
    }

    private void o(boolean z10) {
        int length;
        int iG;
        int i10 = this.f58836u;
        byte[] bArr = this.f58834s;
        if (i10 == bArr.length || z10) {
            if (this.f58833r == 0) {
                if (z10) {
                    p(i10, 3);
                    length = i10;
                } else {
                    Assertions.checkState(i10 >= bArr.length / 2);
                    length = this.f58834s.length / 2;
                    p(length, 0);
                }
                iG = length;
            } else if (z10) {
                int length2 = i10 - (bArr.length / 2);
                int length3 = (bArr.length / 2) + length2;
                int iG2 = g(length2) + (this.f58834s.length / 2);
                p(iG2, 2);
                iG = iG2;
                length = length3;
            } else {
                length = i10 - (bArr.length / 2);
                iG = g(length);
                p(iG, 1);
            }
            Assertions.checkState(length % this.f58829n == 0, "bytesConsumed is not aligned to frame size: %s" + length);
            Assertions.checkState(i10 >= iG);
            this.f58836u -= length;
            int i11 = this.f58835t + length;
            this.f58835t = i11;
            this.f58835t = i11 % this.f58834s.length;
            int i12 = this.f58833r;
            int i13 = this.f58829n;
            this.f58833r = i12 + (iG / i13);
            this.f58832q += (long) ((length - iG) / i13);
        }
    }

    private void p(int i10, int i11) {
        if (i10 == 0) {
            return;
        }
        Assertions.checkArgument(this.f58836u >= i10);
        if (i11 == 2) {
            int i12 = this.f58835t;
            int i13 = this.f58836u;
            int i14 = i12 + i13;
            byte[] bArr = this.f58834s;
            if (i14 <= bArr.length) {
                System.arraycopy(bArr, (i12 + i13) - i10, this.f58837v, 0, i10);
            } else {
                int length = i13 - (bArr.length - i12);
                if (length >= i10) {
                    System.arraycopy(bArr, length - i10, this.f58837v, 0, i10);
                } else {
                    int i15 = i10 - length;
                    System.arraycopy(bArr, bArr.length - i15, this.f58837v, 0, i15);
                    System.arraycopy(this.f58834s, 0, this.f58837v, i15, length);
                }
            }
        } else {
            int i16 = this.f58835t;
            int i17 = i16 + i10;
            byte[] bArr2 = this.f58834s;
            if (i17 <= bArr2.length) {
                System.arraycopy(bArr2, i16, this.f58837v, 0, i10);
            } else {
                int length2 = bArr2.length - i16;
                System.arraycopy(bArr2, i16, this.f58837v, 0, length2);
                System.arraycopy(this.f58834s, 0, this.f58837v, length2, i10 - length2);
            }
        }
        Assertions.checkArgument(i10 % this.f58829n == 0, "sizeToOutput is not aligned to frame size: " + i10);
        Assertions.checkState(this.f58835t < this.f58834s.length);
        n(this.f58837v, i10, i11);
    }

    private void q(ByteBuffer byteBuffer) {
        int iLimit = byteBuffer.limit();
        byteBuffer.limit(Math.min(iLimit, byteBuffer.position() + this.f58834s.length));
        int i10 = i(byteBuffer);
        if (i10 == byteBuffer.position()) {
            this.f58831p = 1;
        } else {
            byteBuffer.limit(Math.min(i10, byteBuffer.capacity()));
            m(byteBuffer);
        }
        byteBuffer.limit(iLimit);
    }

    private static void r(byte[] bArr, int i10, int i11) {
        if (i11 >= 32767) {
            bArr[i10] = -1;
            bArr[i10 + 1] = 127;
        } else if (i11 <= -32768) {
            bArr[i10] = 0;
            bArr[i10 + 1] = -128;
        } else {
            bArr[i10] = (byte) (i11 & 255);
            bArr[i10 + 1] = (byte) (i11 >> 8);
        }
    }

    private void s(ByteBuffer byteBuffer) {
        int length;
        int i10;
        Assertions.checkState(this.f58835t < this.f58834s.length);
        int iLimit = byteBuffer.limit();
        int iJ = j(byteBuffer);
        int iPosition = iJ - byteBuffer.position();
        int i11 = this.f58835t;
        int i12 = this.f58836u;
        int i13 = i11 + i12;
        byte[] bArr = this.f58834s;
        if (i13 < bArr.length) {
            length = bArr.length - (i12 + i11);
            i10 = i11 + i12;
        } else {
            int length2 = i12 - (bArr.length - i11);
            length = i11 - length2;
            i10 = length2;
        }
        boolean z10 = iJ < iLimit;
        int iMin = Math.min(iPosition, length);
        byteBuffer.limit(byteBuffer.position() + iMin);
        byteBuffer.get(this.f58834s, i10, iMin);
        int i14 = this.f58836u + iMin;
        this.f58836u = i14;
        Assertions.checkState(i14 <= this.f58834s.length);
        boolean z11 = z10 && iPosition < length;
        o(z11);
        if (z11) {
            this.f58831p = 0;
            this.f58833r = 0;
        }
        byteBuffer.limit(iLimit);
    }

    private static int t(byte b10, byte b11) {
        return (b10 << 8) | (b11 & 255);
    }

    @Override // io.bidmachine.media3.common.audio.f, io.bidmachine.media3.common.audio.AudioProcessor
    public /* bridge */ /* synthetic */ long getDurationAfterProcessorApplied(long j10) {
        return super.getDurationAfterProcessorApplied(j10);
    }

    public long getSkippedFrames() {
        return this.f58832q;
    }

    @Override // io.bidmachine.media3.common.audio.f, io.bidmachine.media3.common.audio.AudioProcessor
    public boolean isActive() {
        return super.isActive() && this.f58830o;
    }

    @Override // io.bidmachine.media3.common.audio.f
    protected AudioProcessor.a onConfigure(AudioProcessor.a aVar) throws AudioProcessor.UnhandledAudioFormatException {
        if (aVar.f57805c == 2) {
            return aVar.f57803a == -1 ? AudioProcessor.a.f57802e : aVar;
        }
        throw new AudioProcessor.UnhandledAudioFormatException(aVar);
    }

    @Override // io.bidmachine.media3.common.audio.f
    public void onFlush() {
        if (isActive()) {
            this.f58829n = this.f57870b.f57804b * 2;
            int iD = d(h(this.f58827l) / 2) * 2;
            if (this.f58834s.length != iD) {
                this.f58834s = new byte[iD];
                this.f58837v = new byte[iD];
            }
        }
        this.f58831p = 0;
        this.f58832q = 0L;
        this.f58833r = 0;
        this.f58835t = 0;
        this.f58836u = 0;
    }

    @Override // io.bidmachine.media3.common.audio.f
    public void onQueueEndOfStream() {
        if (this.f58836u > 0) {
            o(true);
            this.f58833r = 0;
        }
    }

    @Override // io.bidmachine.media3.common.audio.f
    public void onReset() {
        this.f58830o = false;
        byte[] bArr = Util.f58031f;
        this.f58834s = bArr;
        this.f58837v = bArr;
    }

    @Override // io.bidmachine.media3.common.audio.f, io.bidmachine.media3.common.audio.AudioProcessor
    public void queueInput(ByteBuffer byteBuffer) {
        while (byteBuffer.hasRemaining() && !a()) {
            int i10 = this.f58831p;
            if (i10 == 0) {
                q(byteBuffer);
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException();
                }
                s(byteBuffer);
            }
        }
    }

    public void setEnabled(boolean z10) {
        this.f58830o = z10;
    }

    @Deprecated
    public a0(long j10, long j11, short s10) {
        this(j10, j11 / j10, j10, 0, s10);
    }

    public a0(long j10, float f10, long j11, int i10, short s10) {
        boolean z10 = false;
        this.f58833r = 0;
        this.f58835t = 0;
        this.f58836u = 0;
        if (f10 >= 0.0f && f10 <= 1.0f) {
            z10 = true;
        }
        Assertions.checkArgument(z10);
        this.f58827l = j10;
        this.f58824i = f10;
        this.f58828m = j11;
        this.f58826k = i10;
        this.f58825j = s10;
        byte[] bArr = Util.f58031f;
        this.f58834s = bArr;
        this.f58837v = bArr;
    }
}
