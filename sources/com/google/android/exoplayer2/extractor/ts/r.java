package com.google.android.exoplayer2.extractor.ts;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.audio.AacUtil;
import com.google.android.exoplayer2.extractor.ts.g0;
import com.google.android.exoplayer2.util.Assertions;
import java.util.Collections;

/* JADX INFO: loaded from: classes5.dex */
public final class r implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f22776a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.exoplayer2.util.q f22777b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.android.exoplayer2.util.p f22778c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.google.android.exoplayer2.extractor.h f22779d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f22780e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Format f22781f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f22782g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f22783h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f22784i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f22785j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f22786k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f22787l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f22788m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f22789n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f22790o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f22791p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private long f22792q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f22793r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private long f22794s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f22795t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private String f22796u;

    public r(@Nullable String str) {
        this.f22776a = str;
        com.google.android.exoplayer2.util.q qVar = new com.google.android.exoplayer2.util.q(1024);
        this.f22777b = qVar;
        this.f22778c = new com.google.android.exoplayer2.util.p(qVar.getData());
        this.f22786k = -9223372036854775807L;
    }

    private static long a(com.google.android.exoplayer2.util.p pVar) {
        return pVar.readBits((pVar.readBits(2) + 1) * 8);
    }

    private void b(com.google.android.exoplayer2.util.p pVar) throws ParserException {
        if (!pVar.readBit()) {
            this.f22787l = true;
            g(pVar);
        } else if (!this.f22787l) {
            return;
        }
        if (this.f22788m != 0) {
            throw ParserException.createForMalformedContainer(null, null);
        }
        if (this.f22789n != 0) {
            throw ParserException.createForMalformedContainer(null, null);
        }
        f(pVar, e(pVar));
        if (this.f22791p) {
            pVar.skipBits((int) this.f22792q);
        }
    }

    private int c(com.google.android.exoplayer2.util.p pVar) throws ParserException {
        int iBitsLeft = pVar.bitsLeft();
        AacUtil.b audioSpecificConfig = AacUtil.parseAudioSpecificConfig(pVar, true);
        this.f22796u = audioSpecificConfig.f21406c;
        this.f22793r = audioSpecificConfig.f21404a;
        this.f22795t = audioSpecificConfig.f21405b;
        return iBitsLeft - pVar.bitsLeft();
    }

    private void d(com.google.android.exoplayer2.util.p pVar) {
        int bits = pVar.readBits(3);
        this.f22790o = bits;
        if (bits == 0) {
            pVar.skipBits(8);
            return;
        }
        if (bits == 1) {
            pVar.skipBits(9);
            return;
        }
        if (bits == 3 || bits == 4 || bits == 5) {
            pVar.skipBits(6);
        } else {
            if (bits != 6 && bits != 7) {
                throw new IllegalStateException();
            }
            pVar.skipBits(1);
        }
    }

    private int e(com.google.android.exoplayer2.util.p pVar) throws ParserException {
        int bits;
        if (this.f22790o != 0) {
            throw ParserException.createForMalformedContainer(null, null);
        }
        int i10 = 0;
        do {
            bits = pVar.readBits(8);
            i10 += bits;
        } while (bits == 255);
        return i10;
    }

    private void f(com.google.android.exoplayer2.util.p pVar, int i10) {
        int position = pVar.getPosition();
        if ((position & 7) == 0) {
            this.f22777b.setPosition(position >> 3);
        } else {
            pVar.readBits(this.f22777b.getData(), 0, i10 * 8);
            this.f22777b.setPosition(0);
        }
        this.f22779d.sampleData(this.f22777b, i10);
        long j10 = this.f22786k;
        if (j10 != -9223372036854775807L) {
            this.f22779d.sampleMetadata(j10, 1, i10, 0, null);
            this.f22786k += this.f22794s;
        }
    }

    private void g(com.google.android.exoplayer2.util.p pVar) throws ParserException {
        boolean bit;
        int bits = pVar.readBits(1);
        int bits2 = bits == 1 ? pVar.readBits(1) : 0;
        this.f22788m = bits2;
        if (bits2 != 0) {
            throw ParserException.createForMalformedContainer(null, null);
        }
        if (bits == 1) {
            a(pVar);
        }
        if (!pVar.readBit()) {
            throw ParserException.createForMalformedContainer(null, null);
        }
        this.f22789n = pVar.readBits(6);
        int bits3 = pVar.readBits(4);
        int bits4 = pVar.readBits(3);
        if (bits3 != 0 || bits4 != 0) {
            throw ParserException.createForMalformedContainer(null, null);
        }
        if (bits == 0) {
            int position = pVar.getPosition();
            int iC = c(pVar);
            pVar.setPosition(position);
            byte[] bArr = new byte[(iC + 7) / 8];
            pVar.readBits(bArr, 0, iC);
            Format formatBuild = new Format.b().setId(this.f22780e).setSampleMimeType("audio/mp4a-latm").setCodecs(this.f22796u).setChannelCount(this.f22795t).setSampleRate(this.f22793r).setInitializationData(Collections.singletonList(bArr)).setLanguage(this.f22776a).build();
            if (!formatBuild.equals(this.f22781f)) {
                this.f22781f = formatBuild;
                this.f22794s = 1024000000 / ((long) formatBuild.A);
                this.f22779d.format(formatBuild);
            }
        } else {
            pVar.skipBits(((int) a(pVar)) - c(pVar));
        }
        d(pVar);
        boolean bit2 = pVar.readBit();
        this.f22791p = bit2;
        this.f22792q = 0L;
        if (bit2) {
            if (bits == 1) {
                this.f22792q = a(pVar);
            } else {
                do {
                    bit = pVar.readBit();
                    this.f22792q = (this.f22792q << 8) + ((long) pVar.readBits(8));
                } while (bit);
            }
        }
        if (pVar.readBit()) {
            pVar.skipBits(8);
        }
    }

    private void h(int i10) {
        this.f22777b.reset(i10);
        this.f22778c.reset(this.f22777b.getData());
    }

    @Override // com.google.android.exoplayer2.extractor.ts.l
    public void consume(com.google.android.exoplayer2.util.q qVar) throws ParserException {
        Assertions.checkStateNotNull(this.f22779d);
        while (qVar.bytesLeft() > 0) {
            int i10 = this.f22782g;
            if (i10 != 0) {
                if (i10 == 1) {
                    int unsignedByte = qVar.readUnsignedByte();
                    if ((unsignedByte & 224) == 224) {
                        this.f22785j = unsignedByte;
                        this.f22782g = 2;
                    } else if (unsignedByte != 86) {
                        this.f22782g = 0;
                    }
                } else if (i10 == 2) {
                    int unsignedByte2 = ((this.f22785j & (-225)) << 8) | qVar.readUnsignedByte();
                    this.f22784i = unsignedByte2;
                    if (unsignedByte2 > this.f22777b.getData().length) {
                        h(this.f22784i);
                    }
                    this.f22783h = 0;
                    this.f22782g = 3;
                } else {
                    if (i10 != 3) {
                        throw new IllegalStateException();
                    }
                    int iMin = Math.min(qVar.bytesLeft(), this.f22784i - this.f22783h);
                    qVar.readBytes(this.f22778c.f25346a, this.f22783h, iMin);
                    int i11 = this.f22783h + iMin;
                    this.f22783h = i11;
                    if (i11 == this.f22784i) {
                        this.f22778c.setPosition(0);
                        b(this.f22778c);
                        this.f22782g = 0;
                    }
                }
            } else if (qVar.readUnsignedByte() == 86) {
                this.f22782g = 1;
            }
        }
    }

    @Override // com.google.android.exoplayer2.extractor.ts.l
    public void createTracks(l2.h hVar, g0.d dVar) {
        dVar.generateNewId();
        this.f22779d = hVar.track(dVar.getTrackId(), 1);
        this.f22780e = dVar.getFormatId();
    }

    @Override // com.google.android.exoplayer2.extractor.ts.l
    public void packetFinished() {
    }

    @Override // com.google.android.exoplayer2.extractor.ts.l
    public void packetStarted(long j10, int i10) {
        if (j10 != -9223372036854775807L) {
            this.f22786k = j10;
        }
    }

    @Override // com.google.android.exoplayer2.extractor.ts.l
    public void seek() {
        this.f22782g = 0;
        this.f22786k = -9223372036854775807L;
        this.f22787l = false;
    }
}
