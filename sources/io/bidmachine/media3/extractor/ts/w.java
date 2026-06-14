package io.bidmachine.media3.extractor.ts;

import io.bidmachine.media3.common.ParserException;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.common.util.Log;
import io.bidmachine.media3.common.util.TimestampAdjuster;
import io.bidmachine.media3.extractor.ts.i0;

/* JADX INFO: loaded from: classes9.dex */
public final class w implements i0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final l f62843a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final io.bidmachine.media3.common.util.u f62844b = new io.bidmachine.media3.common.util.u(new byte[10]);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f62845c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f62846d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private TimestampAdjuster f62847e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f62848f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f62849g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f62850h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f62851i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f62852j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f62853k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private long f62854l;

    public w(l lVar) {
        this.f62843a = lVar;
    }

    private boolean a(io.bidmachine.media3.common.util.v vVar, byte[] bArr, int i10) {
        int iMin = Math.min(vVar.bytesLeft(), i10 - this.f62846d);
        if (iMin <= 0) {
            return true;
        }
        if (bArr == null) {
            vVar.skipBytes(iMin);
        } else {
            vVar.readBytes(bArr, this.f62846d, iMin);
        }
        int i11 = this.f62846d + iMin;
        this.f62846d = i11;
        return i11 == i10;
    }

    private boolean b() {
        this.f62844b.setPosition(0);
        int bits = this.f62844b.readBits(24);
        if (bits != 1) {
            Log.w("PesReader", "Unexpected start code prefix: " + bits);
            this.f62852j = -1;
            return false;
        }
        this.f62844b.skipBits(8);
        int bits2 = this.f62844b.readBits(16);
        this.f62844b.skipBits(5);
        this.f62853k = this.f62844b.readBit();
        this.f62844b.skipBits(2);
        this.f62848f = this.f62844b.readBit();
        this.f62849g = this.f62844b.readBit();
        this.f62844b.skipBits(6);
        int bits3 = this.f62844b.readBits(8);
        this.f62851i = bits3;
        if (bits2 == 0) {
            this.f62852j = -1;
        } else {
            int i10 = (bits2 - 3) - bits3;
            this.f62852j = i10;
            if (i10 < 0) {
                Log.w("PesReader", "Found negative packet payload size: " + this.f62852j);
                this.f62852j = -1;
            }
        }
        return true;
    }

    private void c() {
        this.f62844b.setPosition(0);
        this.f62854l = -9223372036854775807L;
        if (this.f62848f) {
            this.f62844b.skipBits(4);
            long bits = ((long) this.f62844b.readBits(3)) << 30;
            this.f62844b.skipBits(1);
            long bits2 = bits | ((long) (this.f62844b.readBits(15) << 15));
            this.f62844b.skipBits(1);
            long bits3 = bits2 | ((long) this.f62844b.readBits(15));
            this.f62844b.skipBits(1);
            if (!this.f62850h && this.f62849g) {
                this.f62844b.skipBits(4);
                long bits4 = ((long) this.f62844b.readBits(3)) << 30;
                this.f62844b.skipBits(1);
                long bits5 = bits4 | ((long) (this.f62844b.readBits(15) << 15));
                this.f62844b.skipBits(1);
                long bits6 = bits5 | ((long) this.f62844b.readBits(15));
                this.f62844b.skipBits(1);
                this.f62847e.adjustTsTimestamp(bits6);
                this.f62850h = true;
            }
            this.f62854l = this.f62847e.adjustTsTimestamp(bits3);
        }
    }

    private void d(int i10) {
        this.f62845c = i10;
        this.f62846d = 0;
    }

    public boolean canConsumeSynthesizedEmptyPusi(boolean z10) {
        return this.f62845c == 3 && this.f62852j == -1 && !(z10 && (this.f62843a instanceof m)) && (!z10 || b());
    }

    @Override // io.bidmachine.media3.extractor.ts.i0
    public void consume(io.bidmachine.media3.common.util.v vVar, int i10) throws ParserException {
        Assertions.checkStateNotNull(this.f62847e);
        if ((i10 & 1) != 0) {
            int i11 = this.f62845c;
            if (i11 != 0 && i11 != 1) {
                if (i11 == 2) {
                    Log.w("PesReader", "Unexpected start indicator reading extended header");
                } else {
                    if (i11 != 3) {
                        throw new IllegalStateException();
                    }
                    if (this.f62852j != -1) {
                        Log.w("PesReader", "Unexpected start indicator: expected " + this.f62852j + " more bytes");
                    }
                    this.f62843a.packetFinished(vVar.limit() == 0);
                }
            }
            d(1);
        }
        while (vVar.bytesLeft() > 0) {
            int i12 = this.f62845c;
            if (i12 == 0) {
                vVar.skipBytes(vVar.bytesLeft());
            } else if (i12 != 1) {
                if (i12 == 2) {
                    if (a(vVar, this.f62844b.f58120a, Math.min(10, this.f62851i)) && a(vVar, null, this.f62851i)) {
                        c();
                        i10 |= this.f62853k ? 4 : 0;
                        this.f62843a.packetStarted(this.f62854l, i10);
                        d(3);
                    }
                } else {
                    if (i12 != 3) {
                        throw new IllegalStateException();
                    }
                    int iBytesLeft = vVar.bytesLeft();
                    int i13 = this.f62852j;
                    int i14 = i13 == -1 ? 0 : iBytesLeft - i13;
                    if (i14 > 0) {
                        iBytesLeft -= i14;
                        vVar.setLimit(vVar.getPosition() + iBytesLeft);
                    }
                    this.f62843a.consume(vVar);
                    int i15 = this.f62852j;
                    if (i15 != -1) {
                        int i16 = i15 - iBytesLeft;
                        this.f62852j = i16;
                        if (i16 == 0) {
                            this.f62843a.packetFinished(false);
                            d(1);
                        }
                    }
                }
            } else if (a(vVar, this.f62844b.f58120a, 9)) {
                d(b() ? 2 : 0);
            }
        }
    }

    @Override // io.bidmachine.media3.extractor.ts.i0
    public void init(TimestampAdjuster timestampAdjuster, e8.g gVar, i0.d dVar) {
        this.f62847e = timestampAdjuster;
        this.f62843a.createTracks(gVar, dVar);
    }

    @Override // io.bidmachine.media3.extractor.ts.i0
    public void seek() {
        this.f62845c = 0;
        this.f62846d = 0;
        this.f62850h = false;
        this.f62843a.seek();
    }
}
