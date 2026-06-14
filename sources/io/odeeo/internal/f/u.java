package io.odeeo.internal.f;

import androidx.media3.exoplayer.audio.SilenceSkippingAudioProcessor;
import io.odeeo.internal.f.f;
import io.odeeo.internal.s0.g0;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes10.dex */
public final class u extends l {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final long f71819i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final long f71820j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final short f71821k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f71822l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f71823m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public byte[] f71824n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public byte[] f71825o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f71826p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f71827q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f71828r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f71829s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public long f71830t;

    public u() {
        this(SilenceSkippingAudioProcessor.DEFAULT_MINIMUM_SILENCE_DURATION_US, 20000L, SilenceSkippingAudioProcessor.DEFAULT_SILENCE_THRESHOLD_LEVEL);
    }

    public final void a(byte[] bArr, int i10) {
        a(i10).put(bArr, 0, i10).flip();
        if (i10 > 0) {
            this.f71829s = true;
        }
    }

    @Override // io.odeeo.internal.f.l
    public void b() {
        if (this.f71823m) {
            this.f71822l = this.f71737b.f71686d;
            int iA = a(this.f71819i) * this.f71822l;
            if (this.f71824n.length != iA) {
                this.f71824n = new byte[iA];
            }
            int iA2 = a(this.f71820j) * this.f71822l;
            this.f71828r = iA2;
            if (this.f71825o.length != iA2) {
                this.f71825o = new byte[iA2];
            }
        }
        this.f71826p = 0;
        this.f71830t = 0L;
        this.f71827q = 0;
        this.f71829s = false;
    }

    @Override // io.odeeo.internal.f.l
    public void c() {
        int i10 = this.f71827q;
        if (i10 > 0) {
            a(this.f71824n, i10);
        }
        if (this.f71829s) {
            return;
        }
        this.f71830t += (long) (this.f71828r / this.f71822l);
    }

    @Override // io.odeeo.internal.f.l
    public void d() {
        this.f71823m = false;
        this.f71828r = 0;
        byte[] bArr = g0.f74886f;
        this.f71824n = bArr;
        this.f71825o = bArr;
    }

    public final void e(ByteBuffer byteBuffer) {
        int iLimit = byteBuffer.limit();
        byteBuffer.limit(Math.min(iLimit, byteBuffer.position() + this.f71824n.length));
        int iA = a(byteBuffer);
        if (iA == byteBuffer.position()) {
            this.f71826p = 1;
        } else {
            byteBuffer.limit(iA);
            c(byteBuffer);
        }
        byteBuffer.limit(iLimit);
    }

    public final void f(ByteBuffer byteBuffer) {
        int iLimit = byteBuffer.limit();
        int iB = b(byteBuffer);
        byteBuffer.limit(iB);
        this.f71830t += (long) (byteBuffer.remaining() / this.f71822l);
        a(byteBuffer, this.f71825o, this.f71828r);
        if (iB < iLimit) {
            a(this.f71825o, this.f71828r);
            this.f71826p = 0;
            byteBuffer.limit(iLimit);
        }
    }

    public long getSkippedFrames() {
        return this.f71830t;
    }

    @Override // io.odeeo.internal.f.l, io.odeeo.internal.f.f
    public boolean isActive() {
        return this.f71823m;
    }

    @Override // io.odeeo.internal.f.l
    public f.a onConfigure(f.a aVar) throws f.b {
        if (aVar.f71685c == 2) {
            return this.f71823m ? aVar : f.a.f71682e;
        }
        throw new f.b(aVar);
    }

    @Override // io.odeeo.internal.f.l, io.odeeo.internal.f.f
    public void queueInput(ByteBuffer byteBuffer) {
        while (byteBuffer.hasRemaining() && !a()) {
            int i10 = this.f71826p;
            if (i10 == 0) {
                e(byteBuffer);
            } else if (i10 == 1) {
                d(byteBuffer);
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException();
                }
                f(byteBuffer);
            }
        }
    }

    public void setEnabled(boolean z10) {
        this.f71823m = z10;
    }

    public u(long j10, long j11, short s10) {
        io.odeeo.internal.s0.a.checkArgument(j11 <= j10);
        this.f71819i = j10;
        this.f71820j = j11;
        this.f71821k = s10;
        byte[] bArr = g0.f74886f;
        this.f71824n = bArr;
        this.f71825o = bArr;
    }

    public final void a(ByteBuffer byteBuffer, byte[] bArr, int i10) {
        int iMin = Math.min(byteBuffer.remaining(), this.f71828r);
        int i11 = this.f71828r - iMin;
        System.arraycopy(bArr, i10 - i11, this.f71825o, 0, i11);
        byteBuffer.position(byteBuffer.limit() - iMin);
        byteBuffer.get(this.f71825o, i11, iMin);
    }

    public final void c(ByteBuffer byteBuffer) {
        int iRemaining = byteBuffer.remaining();
        a(iRemaining).put(byteBuffer).flip();
        if (iRemaining > 0) {
            this.f71829s = true;
        }
    }

    public final void d(ByteBuffer byteBuffer) {
        int iLimit = byteBuffer.limit();
        int iB = b(byteBuffer);
        int iPosition = iB - byteBuffer.position();
        byte[] bArr = this.f71824n;
        int length = bArr.length;
        int i10 = this.f71827q;
        int i11 = length - i10;
        if (iB < iLimit && iPosition < i11) {
            a(bArr, i10);
            this.f71827q = 0;
            this.f71826p = 0;
            return;
        }
        int iMin = Math.min(iPosition, i11);
        byteBuffer.limit(byteBuffer.position() + iMin);
        byteBuffer.get(this.f71824n, this.f71827q, iMin);
        int i12 = this.f71827q + iMin;
        this.f71827q = i12;
        byte[] bArr2 = this.f71824n;
        if (i12 == bArr2.length) {
            if (this.f71829s) {
                a(bArr2, this.f71828r);
                this.f71830t += (long) ((this.f71827q - (this.f71828r * 2)) / this.f71822l);
            } else {
                this.f71830t += (long) ((i12 - this.f71828r) / this.f71822l);
            }
            a(byteBuffer, this.f71824n, this.f71827q);
            this.f71827q = 0;
            this.f71826p = 2;
        }
        byteBuffer.limit(iLimit);
    }

    public final int a(long j10) {
        return (int) ((j10 * ((long) this.f71737b.f71683a)) / 1000000);
    }

    public final int a(ByteBuffer byteBuffer) {
        int iLimit = byteBuffer.limit();
        do {
            iLimit -= 2;
            if (iLimit < byteBuffer.position()) {
                return byteBuffer.position();
            }
        } while (Math.abs((int) byteBuffer.getShort(iLimit)) <= this.f71821k);
        int i10 = this.f71822l;
        return ((iLimit / i10) * i10) + i10;
    }

    public final int b(ByteBuffer byteBuffer) {
        for (int iPosition = byteBuffer.position(); iPosition < byteBuffer.limit(); iPosition += 2) {
            if (Math.abs((int) byteBuffer.getShort(iPosition)) > this.f71821k) {
                int i10 = this.f71822l;
                return i10 * (iPosition / i10);
            }
        }
        return byteBuffer.limit();
    }
}
