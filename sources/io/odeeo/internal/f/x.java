package io.odeeo.internal.f;

import io.odeeo.internal.f.f;
import io.odeeo.internal.s0.g0;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes10.dex */
public final class x extends l {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f71868i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f71869j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f71870k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f71871l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public byte[] f71872m = g0.f74886f;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f71873n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public long f71874o;

    @Override // io.odeeo.internal.f.l
    public void b() {
        if (this.f71870k) {
            this.f71870k = false;
            int i10 = this.f71869j;
            int i11 = this.f71737b.f71686d;
            this.f71872m = new byte[i10 * i11];
            this.f71871l = this.f71868i * i11;
        }
        this.f71873n = 0;
    }

    @Override // io.odeeo.internal.f.l
    public void c() {
        if (this.f71870k) {
            int i10 = this.f71873n;
            if (i10 > 0) {
                this.f71874o += (long) (i10 / this.f71737b.f71686d);
            }
            this.f71873n = 0;
        }
    }

    @Override // io.odeeo.internal.f.l
    public void d() {
        this.f71872m = g0.f74886f;
    }

    @Override // io.odeeo.internal.f.l, io.odeeo.internal.f.f
    public ByteBuffer getOutput() {
        int i10;
        if (super.isEnded() && (i10 = this.f71873n) > 0) {
            a(i10).put(this.f71872m, 0, this.f71873n).flip();
            this.f71873n = 0;
        }
        return super.getOutput();
    }

    public long getTrimmedFrameCount() {
        return this.f71874o;
    }

    @Override // io.odeeo.internal.f.l, io.odeeo.internal.f.f
    public boolean isEnded() {
        return super.isEnded() && this.f71873n == 0;
    }

    @Override // io.odeeo.internal.f.l
    public f.a onConfigure(f.a aVar) throws f.b {
        if (aVar.f71685c != 2) {
            throw new f.b(aVar);
        }
        this.f71870k = true;
        return (this.f71868i == 0 && this.f71869j == 0) ? f.a.f71682e : aVar;
    }

    @Override // io.odeeo.internal.f.l, io.odeeo.internal.f.f
    public void queueInput(ByteBuffer byteBuffer) {
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit();
        int i10 = iLimit - iPosition;
        if (i10 == 0) {
            return;
        }
        int iMin = Math.min(i10, this.f71871l);
        this.f71874o += (long) (iMin / this.f71737b.f71686d);
        this.f71871l -= iMin;
        byteBuffer.position(iPosition + iMin);
        if (this.f71871l > 0) {
            return;
        }
        int i11 = i10 - iMin;
        int length = (this.f71873n + i11) - this.f71872m.length;
        ByteBuffer byteBufferA = a(length);
        int iConstrainValue = g0.constrainValue(length, 0, this.f71873n);
        byteBufferA.put(this.f71872m, 0, iConstrainValue);
        int iConstrainValue2 = g0.constrainValue(length - iConstrainValue, 0, i11);
        byteBuffer.limit(byteBuffer.position() + iConstrainValue2);
        byteBufferA.put(byteBuffer);
        byteBuffer.limit(iLimit);
        int i12 = i11 - iConstrainValue2;
        int i13 = this.f71873n - iConstrainValue;
        this.f71873n = i13;
        byte[] bArr = this.f71872m;
        System.arraycopy(bArr, iConstrainValue, bArr, 0, i13);
        byteBuffer.get(this.f71872m, this.f71873n, i12);
        this.f71873n += i12;
        byteBufferA.flip();
    }

    public void resetTrimmedFrameCount() {
        this.f71874o = 0L;
    }

    public void setTrimFrameCount(int i10, int i11) {
        this.f71868i = i10;
        this.f71869j = i11;
    }
}
