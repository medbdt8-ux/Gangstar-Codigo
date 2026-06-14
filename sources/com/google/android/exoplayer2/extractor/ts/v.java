package com.google.android.exoplayer2.extractor.ts;

import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.extractor.ts.g0;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.TimestampAdjuster;

/* JADX INFO: loaded from: classes5.dex */
public final class v implements g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final l f22817a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.exoplayer2.util.p f22818b = new com.google.android.exoplayer2.util.p(new byte[10]);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f22819c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f22820d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private TimestampAdjuster f22821e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f22822f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f22823g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f22824h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f22825i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f22826j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f22827k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private long f22828l;

    public v(l lVar) {
        this.f22817a = lVar;
    }

    private boolean a(com.google.android.exoplayer2.util.q qVar, byte[] bArr, int i10) {
        int iMin = Math.min(qVar.bytesLeft(), i10 - this.f22820d);
        if (iMin <= 0) {
            return true;
        }
        if (bArr == null) {
            qVar.skipBytes(iMin);
        } else {
            qVar.readBytes(bArr, this.f22820d, iMin);
        }
        int i11 = this.f22820d + iMin;
        this.f22820d = i11;
        return i11 == i10;
    }

    private boolean b() {
        this.f22818b.setPosition(0);
        int bits = this.f22818b.readBits(24);
        if (bits != 1) {
            Log.w("PesReader", "Unexpected start code prefix: " + bits);
            this.f22826j = -1;
            return false;
        }
        this.f22818b.skipBits(8);
        int bits2 = this.f22818b.readBits(16);
        this.f22818b.skipBits(5);
        this.f22827k = this.f22818b.readBit();
        this.f22818b.skipBits(2);
        this.f22822f = this.f22818b.readBit();
        this.f22823g = this.f22818b.readBit();
        this.f22818b.skipBits(6);
        int bits3 = this.f22818b.readBits(8);
        this.f22825i = bits3;
        if (bits2 == 0) {
            this.f22826j = -1;
        } else {
            int i10 = (bits2 - 3) - bits3;
            this.f22826j = i10;
            if (i10 < 0) {
                Log.w("PesReader", "Found negative packet payload size: " + this.f22826j);
                this.f22826j = -1;
            }
        }
        return true;
    }

    private void c() {
        this.f22818b.setPosition(0);
        this.f22828l = -9223372036854775807L;
        if (this.f22822f) {
            this.f22818b.skipBits(4);
            long bits = ((long) this.f22818b.readBits(3)) << 30;
            this.f22818b.skipBits(1);
            long bits2 = bits | ((long) (this.f22818b.readBits(15) << 15));
            this.f22818b.skipBits(1);
            long bits3 = bits2 | ((long) this.f22818b.readBits(15));
            this.f22818b.skipBits(1);
            if (!this.f22824h && this.f22823g) {
                this.f22818b.skipBits(4);
                long bits4 = ((long) this.f22818b.readBits(3)) << 30;
                this.f22818b.skipBits(1);
                long bits5 = bits4 | ((long) (this.f22818b.readBits(15) << 15));
                this.f22818b.skipBits(1);
                long bits6 = bits5 | ((long) this.f22818b.readBits(15));
                this.f22818b.skipBits(1);
                this.f22821e.adjustTsTimestamp(bits6);
                this.f22824h = true;
            }
            this.f22828l = this.f22821e.adjustTsTimestamp(bits3);
        }
    }

    private void d(int i10) {
        this.f22819c = i10;
        this.f22820d = 0;
    }

    @Override // com.google.android.exoplayer2.extractor.ts.g0
    public final void consume(com.google.android.exoplayer2.util.q qVar, int i10) throws ParserException {
        Assertions.checkStateNotNull(this.f22821e);
        if ((i10 & 1) != 0) {
            int i11 = this.f22819c;
            if (i11 != 0 && i11 != 1) {
                if (i11 == 2) {
                    Log.w("PesReader", "Unexpected start indicator reading extended header");
                } else {
                    if (i11 != 3) {
                        throw new IllegalStateException();
                    }
                    if (this.f22826j != -1) {
                        Log.w("PesReader", "Unexpected start indicator: expected " + this.f22826j + " more bytes");
                    }
                    this.f22817a.packetFinished();
                }
            }
            d(1);
        }
        while (qVar.bytesLeft() > 0) {
            int i12 = this.f22819c;
            if (i12 != 0) {
                if (i12 != 1) {
                    if (i12 == 2) {
                        if (a(qVar, this.f22818b.f25346a, Math.min(10, this.f22825i)) && a(qVar, null, this.f22825i)) {
                            c();
                            i10 |= this.f22827k ? 4 : 0;
                            this.f22817a.packetStarted(this.f22828l, i10);
                            d(3);
                        }
                    } else {
                        if (i12 != 3) {
                            throw new IllegalStateException();
                        }
                        int iBytesLeft = qVar.bytesLeft();
                        int i13 = this.f22826j;
                        int i14 = i13 != -1 ? iBytesLeft - i13 : 0;
                        if (i14 > 0) {
                            iBytesLeft -= i14;
                            qVar.setLimit(qVar.getPosition() + iBytesLeft);
                        }
                        this.f22817a.consume(qVar);
                        int i15 = this.f22826j;
                        if (i15 != -1) {
                            int i16 = i15 - iBytesLeft;
                            this.f22826j = i16;
                            if (i16 == 0) {
                                this.f22817a.packetFinished();
                                d(1);
                            }
                        }
                    }
                } else if (a(qVar, this.f22818b.f25346a, 9)) {
                    d(b() ? 2 : 0);
                }
            } else {
                qVar.skipBytes(qVar.bytesLeft());
            }
        }
    }

    @Override // com.google.android.exoplayer2.extractor.ts.g0
    public void init(TimestampAdjuster timestampAdjuster, l2.h hVar, g0.d dVar) {
        this.f22821e = timestampAdjuster;
        this.f22817a.createTracks(hVar, dVar);
    }

    @Override // com.google.android.exoplayer2.extractor.ts.g0
    public final void seek() {
        this.f22819c = 0;
        this.f22820d = 0;
        this.f22824h = false;
        this.f22817a.seek();
    }
}
