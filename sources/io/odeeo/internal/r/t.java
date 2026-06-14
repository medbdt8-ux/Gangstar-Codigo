package io.odeeo.internal.r;

import androidx.annotation.Nullable;
import io.odeeo.internal.d.g0;
import io.odeeo.internal.r.d0;

/* JADX INFO: loaded from: classes10.dex */
public final class t implements d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j f74545a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final io.odeeo.internal.s0.w f74546b = new io.odeeo.internal.s0.w(new byte[10]);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f74547c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f74548d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public io.odeeo.internal.s0.e0 f74549e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f74550f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f74551g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f74552h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f74553i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f74554j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f74555k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f74556l;

    public t(j jVar) {
        this.f74545a = jVar;
    }

    public final void a(int i10) {
        this.f74547c = i10;
        this.f74548d = 0;
    }

    public final void b() {
        this.f74546b.setPosition(0);
        this.f74556l = -9223372036854775807L;
        if (this.f74550f) {
            this.f74546b.skipBits(4);
            long bits = ((long) this.f74546b.readBits(3)) << 30;
            this.f74546b.skipBits(1);
            long bits2 = bits | ((long) (this.f74546b.readBits(15) << 15));
            this.f74546b.skipBits(1);
            long bits3 = bits2 | ((long) this.f74546b.readBits(15));
            this.f74546b.skipBits(1);
            if (!this.f74552h && this.f74551g) {
                this.f74546b.skipBits(4);
                long bits4 = ((long) this.f74546b.readBits(3)) << 30;
                this.f74546b.skipBits(1);
                long bits5 = bits4 | ((long) (this.f74546b.readBits(15) << 15));
                this.f74546b.skipBits(1);
                long bits6 = bits5 | ((long) this.f74546b.readBits(15));
                this.f74546b.skipBits(1);
                this.f74549e.adjustTsTimestamp(bits6);
                this.f74552h = true;
            }
            this.f74556l = this.f74549e.adjustTsTimestamp(bits3);
        }
    }

    @Override // io.odeeo.internal.r.d0
    public final void consume(io.odeeo.internal.s0.x xVar, int i10) throws g0 {
        io.odeeo.internal.s0.a.checkStateNotNull(this.f74549e);
        if ((i10 & 1) != 0) {
            int i11 = this.f74547c;
            if (i11 != 0 && i11 != 1) {
                if (i11 == 2) {
                    io.odeeo.internal.s0.p.w("PesReader", "Unexpected start indicator reading extended header");
                } else {
                    if (i11 != 3) {
                        throw new IllegalStateException();
                    }
                    if (this.f74554j != -1) {
                        io.odeeo.internal.s0.p.w("PesReader", "Unexpected start indicator: expected " + this.f74554j + " more bytes");
                    }
                    this.f74545a.packetFinished();
                }
            }
            a(1);
        }
        while (xVar.bytesLeft() > 0) {
            int i12 = this.f74547c;
            if (i12 != 0) {
                if (i12 != 1) {
                    if (i12 == 2) {
                        if (a(xVar, this.f74546b.f74984a, Math.min(10, this.f74553i)) && a(xVar, null, this.f74553i)) {
                            b();
                            i10 |= this.f74555k ? 4 : 0;
                            this.f74545a.packetStarted(this.f74556l, i10);
                            a(3);
                        }
                    } else {
                        if (i12 != 3) {
                            throw new IllegalStateException();
                        }
                        int iBytesLeft = xVar.bytesLeft();
                        int i13 = this.f74554j;
                        int i14 = i13 != -1 ? iBytesLeft - i13 : 0;
                        if (i14 > 0) {
                            iBytesLeft -= i14;
                            xVar.setLimit(xVar.getPosition() + iBytesLeft);
                        }
                        this.f74545a.consume(xVar);
                        int i15 = this.f74554j;
                        if (i15 != -1) {
                            int i16 = i15 - iBytesLeft;
                            this.f74554j = i16;
                            if (i16 == 0) {
                                this.f74545a.packetFinished();
                                a(1);
                            }
                        }
                    }
                } else if (a(xVar, this.f74546b.f74984a, 9)) {
                    a(a() ? 2 : 0);
                }
            } else {
                xVar.skipBytes(xVar.bytesLeft());
            }
        }
    }

    @Override // io.odeeo.internal.r.d0
    public void init(io.odeeo.internal.s0.e0 e0Var, io.odeeo.internal.i.j jVar, d0.d dVar) {
        this.f74549e = e0Var;
        this.f74545a.createTracks(jVar, dVar);
    }

    @Override // io.odeeo.internal.r.d0
    public final void seek() {
        this.f74547c = 0;
        this.f74548d = 0;
        this.f74552h = false;
        this.f74545a.seek();
    }

    public final boolean a(io.odeeo.internal.s0.x xVar, @Nullable byte[] bArr, int i10) {
        int iMin = Math.min(xVar.bytesLeft(), i10 - this.f74548d);
        if (iMin <= 0) {
            return true;
        }
        if (bArr == null) {
            xVar.skipBytes(iMin);
        } else {
            xVar.readBytes(bArr, this.f74548d, iMin);
        }
        int i11 = this.f74548d + iMin;
        this.f74548d = i11;
        return i11 == i10;
    }

    public final boolean a() {
        this.f74546b.setPosition(0);
        int bits = this.f74546b.readBits(24);
        if (bits != 1) {
            io.odeeo.internal.s0.p.w("PesReader", "Unexpected start code prefix: " + bits);
            this.f74554j = -1;
            return false;
        }
        this.f74546b.skipBits(8);
        int bits2 = this.f74546b.readBits(16);
        this.f74546b.skipBits(5);
        this.f74555k = this.f74546b.readBit();
        this.f74546b.skipBits(2);
        this.f74550f = this.f74546b.readBit();
        this.f74551g = this.f74546b.readBit();
        this.f74546b.skipBits(6);
        int bits3 = this.f74546b.readBits(8);
        this.f74553i = bits3;
        if (bits2 == 0) {
            this.f74554j = -1;
        } else {
            int i10 = (bits2 - 3) - bits3;
            this.f74554j = i10;
            if (i10 < 0) {
                io.odeeo.internal.s0.p.w("PesReader", "Found negative packet payload size: " + this.f74554j);
                this.f74554j = -1;
            }
        }
        return true;
    }
}
