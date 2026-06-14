package com.google.android.exoplayer2.audio;

import androidx.media3.exoplayer.audio.SilenceSkippingAudioProcessor;
import com.google.android.exoplayer2.audio.AudioProcessor;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes5.dex */
public final class w extends q {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final long f21627i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final long f21628j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final short f21629k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f21630l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f21631m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private byte[] f21632n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private byte[] f21633o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f21634p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f21635q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f21636r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f21637s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private long f21638t;

    public w() {
        this(SilenceSkippingAudioProcessor.DEFAULT_MINIMUM_SILENCE_DURATION_US, 20000L, SilenceSkippingAudioProcessor.DEFAULT_SILENCE_THRESHOLD_LEVEL);
    }

    private int f(long j10) {
        return (int) ((j10 * ((long) this.f21603b.f21447a)) / 1000000);
    }

    private int g(ByteBuffer byteBuffer) {
        int iLimit = byteBuffer.limit();
        do {
            iLimit -= 2;
            if (iLimit < byteBuffer.position()) {
                return byteBuffer.position();
            }
        } while (Math.abs((int) byteBuffer.getShort(iLimit)) <= this.f21629k);
        int i10 = this.f21630l;
        return ((iLimit / i10) * i10) + i10;
    }

    private int h(ByteBuffer byteBuffer) {
        for (int iPosition = byteBuffer.position(); iPosition < byteBuffer.limit(); iPosition += 2) {
            if (Math.abs((int) byteBuffer.getShort(iPosition)) > this.f21629k) {
                int i10 = this.f21630l;
                return i10 * (iPosition / i10);
            }
        }
        return byteBuffer.limit();
    }

    private void i(ByteBuffer byteBuffer) {
        int iRemaining = byteBuffer.remaining();
        e(iRemaining).put(byteBuffer).flip();
        if (iRemaining > 0) {
            this.f21637s = true;
        }
    }

    private void j(byte[] bArr, int i10) {
        e(i10).put(bArr, 0, i10).flip();
        if (i10 > 0) {
            this.f21637s = true;
        }
    }

    private void k(ByteBuffer byteBuffer) {
        int iLimit = byteBuffer.limit();
        int iH = h(byteBuffer);
        int iPosition = iH - byteBuffer.position();
        byte[] bArr = this.f21632n;
        int length = bArr.length;
        int i10 = this.f21635q;
        int i11 = length - i10;
        if (iH < iLimit && iPosition < i11) {
            j(bArr, i10);
            this.f21635q = 0;
            this.f21634p = 0;
            return;
        }
        int iMin = Math.min(iPosition, i11);
        byteBuffer.limit(byteBuffer.position() + iMin);
        byteBuffer.get(this.f21632n, this.f21635q, iMin);
        int i12 = this.f21635q + iMin;
        this.f21635q = i12;
        byte[] bArr2 = this.f21632n;
        if (i12 == bArr2.length) {
            if (this.f21637s) {
                j(bArr2, this.f21636r);
                this.f21638t += (long) ((this.f21635q - (this.f21636r * 2)) / this.f21630l);
            } else {
                this.f21638t += (long) ((i12 - this.f21636r) / this.f21630l);
            }
            n(byteBuffer, this.f21632n, this.f21635q);
            this.f21635q = 0;
            this.f21634p = 2;
        }
        byteBuffer.limit(iLimit);
    }

    private void l(ByteBuffer byteBuffer) {
        int iLimit = byteBuffer.limit();
        byteBuffer.limit(Math.min(iLimit, byteBuffer.position() + this.f21632n.length));
        int iG = g(byteBuffer);
        if (iG == byteBuffer.position()) {
            this.f21634p = 1;
        } else {
            byteBuffer.limit(iG);
            i(byteBuffer);
        }
        byteBuffer.limit(iLimit);
    }

    private void m(ByteBuffer byteBuffer) {
        int iLimit = byteBuffer.limit();
        int iH = h(byteBuffer);
        byteBuffer.limit(iH);
        this.f21638t += (long) (byteBuffer.remaining() / this.f21630l);
        n(byteBuffer, this.f21633o, this.f21636r);
        if (iH < iLimit) {
            j(this.f21633o, this.f21636r);
            this.f21634p = 0;
            byteBuffer.limit(iLimit);
        }
    }

    private void n(ByteBuffer byteBuffer, byte[] bArr, int i10) {
        int iMin = Math.min(byteBuffer.remaining(), this.f21636r);
        int i11 = this.f21636r - iMin;
        System.arraycopy(bArr, i10 - i11, this.f21633o, 0, i11);
        byteBuffer.position(byteBuffer.limit() - iMin);
        byteBuffer.get(this.f21633o, i11, iMin);
    }

    @Override // com.google.android.exoplayer2.audio.q
    protected void b() {
        if (this.f21631m) {
            this.f21630l = this.f21603b.f21450d;
            int iF = f(this.f21627i) * this.f21630l;
            if (this.f21632n.length != iF) {
                this.f21632n = new byte[iF];
            }
            int iF2 = f(this.f21628j) * this.f21630l;
            this.f21636r = iF2;
            if (this.f21633o.length != iF2) {
                this.f21633o = new byte[iF2];
            }
        }
        this.f21634p = 0;
        this.f21638t = 0L;
        this.f21635q = 0;
        this.f21637s = false;
    }

    @Override // com.google.android.exoplayer2.audio.q
    protected void c() {
        int i10 = this.f21635q;
        if (i10 > 0) {
            j(this.f21632n, i10);
        }
        if (this.f21637s) {
            return;
        }
        this.f21638t += (long) (this.f21636r / this.f21630l);
    }

    @Override // com.google.android.exoplayer2.audio.q
    protected void d() {
        this.f21631m = false;
        this.f21636r = 0;
        byte[] bArr = Util.f25292f;
        this.f21632n = bArr;
        this.f21633o = bArr;
    }

    public long getSkippedFrames() {
        return this.f21638t;
    }

    @Override // com.google.android.exoplayer2.audio.q, com.google.android.exoplayer2.audio.AudioProcessor
    public boolean isActive() {
        return this.f21631m;
    }

    @Override // com.google.android.exoplayer2.audio.q
    public AudioProcessor.a onConfigure(AudioProcessor.a aVar) throws AudioProcessor.UnhandledAudioFormatException {
        if (aVar.f21449c == 2) {
            return this.f21631m ? aVar : AudioProcessor.a.f21446e;
        }
        throw new AudioProcessor.UnhandledAudioFormatException(aVar);
    }

    @Override // com.google.android.exoplayer2.audio.q, com.google.android.exoplayer2.audio.AudioProcessor
    public void queueInput(ByteBuffer byteBuffer) {
        while (byteBuffer.hasRemaining() && !a()) {
            int i10 = this.f21634p;
            if (i10 == 0) {
                l(byteBuffer);
            } else if (i10 == 1) {
                k(byteBuffer);
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException();
                }
                m(byteBuffer);
            }
        }
    }

    public void setEnabled(boolean z10) {
        this.f21631m = z10;
    }

    public w(long j10, long j11, short s10) {
        Assertions.checkArgument(j11 <= j10);
        this.f21627i = j10;
        this.f21628j = j11;
        this.f21629k = s10;
        byte[] bArr = Util.f25292f;
        this.f21632n = bArr;
        this.f21633o = bArr;
    }
}
