package io.bidmachine.media3.extractor.ts;

import androidx.annotation.Nullable;
import io.bidmachine.media3.common.Format;
import io.bidmachine.media3.common.ParserException;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.extractor.AacUtil;
import io.bidmachine.media3.extractor.ts.i0;
import java.util.Collections;

/* JADX INFO: loaded from: classes9.dex */
public final class r implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f62776a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f62777b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f62778c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final io.bidmachine.media3.common.util.v f62779d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final io.bidmachine.media3.common.util.u f62780e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private io.bidmachine.media3.extractor.k f62781f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f62782g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Format f62783h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f62784i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f62785j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f62786k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f62787l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private long f62788m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f62789n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f62790o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f62791p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f62792q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f62793r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private long f62794s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f62795t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private long f62796u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f62797v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private String f62798w;

    public r(@Nullable String str, int i10, String str2) {
        this.f62776a = str;
        this.f62777b = i10;
        this.f62778c = str2;
        io.bidmachine.media3.common.util.v vVar = new io.bidmachine.media3.common.util.v(1024);
        this.f62779d = vVar;
        this.f62780e = new io.bidmachine.media3.common.util.u(vVar.getData());
        this.f62788m = -9223372036854775807L;
    }

    private static long a(io.bidmachine.media3.common.util.u uVar) {
        return uVar.readBits((uVar.readBits(2) + 1) * 8);
    }

    private void b(io.bidmachine.media3.common.util.u uVar) throws ParserException {
        if (!uVar.readBit()) {
            this.f62789n = true;
            g(uVar);
        } else if (!this.f62789n) {
            return;
        }
        if (this.f62790o != 0) {
            throw ParserException.createForMalformedContainer(null, null);
        }
        if (this.f62791p != 0) {
            throw ParserException.createForMalformedContainer(null, null);
        }
        f(uVar, e(uVar));
        if (this.f62793r) {
            uVar.skipBits((int) this.f62794s);
        }
    }

    private int c(io.bidmachine.media3.common.util.u uVar) throws ParserException {
        int iBitsLeft = uVar.bitsLeft();
        AacUtil.b audioSpecificConfig = AacUtil.parseAudioSpecificConfig(uVar, true);
        this.f62798w = audioSpecificConfig.f61466c;
        this.f62795t = audioSpecificConfig.f61464a;
        this.f62797v = audioSpecificConfig.f61465b;
        return iBitsLeft - uVar.bitsLeft();
    }

    private void d(io.bidmachine.media3.common.util.u uVar) {
        int bits = uVar.readBits(3);
        this.f62792q = bits;
        if (bits == 0) {
            uVar.skipBits(8);
            return;
        }
        if (bits == 1) {
            uVar.skipBits(9);
            return;
        }
        if (bits == 3 || bits == 4 || bits == 5) {
            uVar.skipBits(6);
        } else {
            if (bits != 6 && bits != 7) {
                throw new IllegalStateException();
            }
            uVar.skipBits(1);
        }
    }

    private int e(io.bidmachine.media3.common.util.u uVar) throws ParserException {
        int bits;
        if (this.f62792q != 0) {
            throw ParserException.createForMalformedContainer(null, null);
        }
        int i10 = 0;
        do {
            bits = uVar.readBits(8);
            i10 += bits;
        } while (bits == 255);
        return i10;
    }

    private void f(io.bidmachine.media3.common.util.u uVar, int i10) {
        int position = uVar.getPosition();
        if ((position & 7) == 0) {
            this.f62779d.setPosition(position >> 3);
        } else {
            uVar.readBits(this.f62779d.getData(), 0, i10 * 8);
            this.f62779d.setPosition(0);
        }
        this.f62781f.sampleData(this.f62779d, i10);
        Assertions.checkState(this.f62788m != -9223372036854775807L);
        this.f62781f.sampleMetadata(this.f62788m, 1, i10, 0, null);
        this.f62788m += this.f62796u;
    }

    private void g(io.bidmachine.media3.common.util.u uVar) throws ParserException {
        boolean bit;
        int bits = uVar.readBits(1);
        int bits2 = bits == 1 ? uVar.readBits(1) : 0;
        this.f62790o = bits2;
        if (bits2 != 0) {
            throw ParserException.createForMalformedContainer(null, null);
        }
        if (bits == 1) {
            a(uVar);
        }
        if (!uVar.readBit()) {
            throw ParserException.createForMalformedContainer(null, null);
        }
        this.f62791p = uVar.readBits(6);
        int bits3 = uVar.readBits(4);
        int bits4 = uVar.readBits(3);
        if (bits3 != 0 || bits4 != 0) {
            throw ParserException.createForMalformedContainer(null, null);
        }
        if (bits == 0) {
            int position = uVar.getPosition();
            int iC = c(uVar);
            uVar.setPosition(position);
            byte[] bArr = new byte[(iC + 7) / 8];
            uVar.readBits(bArr, 0, iC);
            Format formatBuild = new Format.b().setId(this.f62782g).setContainerMimeType(this.f62778c).setSampleMimeType("audio/mp4a-latm").setCodecs(this.f62798w).setChannelCount(this.f62797v).setSampleRate(this.f62795t).setInitializationData(Collections.singletonList(bArr)).setLanguage(this.f62776a).setRoleFlags(this.f62777b).build();
            if (!formatBuild.equals(this.f62783h)) {
                this.f62783h = formatBuild;
                this.f62796u = 1024000000 / ((long) formatBuild.F);
                this.f62781f.format(formatBuild);
            }
        } else {
            uVar.skipBits(((int) a(uVar)) - c(uVar));
        }
        d(uVar);
        boolean bit2 = uVar.readBit();
        this.f62793r = bit2;
        this.f62794s = 0L;
        if (bit2) {
            if (bits == 1) {
                this.f62794s = a(uVar);
            } else {
                do {
                    bit = uVar.readBit();
                    this.f62794s = (this.f62794s << 8) + ((long) uVar.readBits(8));
                } while (bit);
            }
        }
        if (uVar.readBit()) {
            uVar.skipBits(8);
        }
    }

    private void h(int i10) {
        this.f62779d.reset(i10);
        this.f62780e.reset(this.f62779d.getData());
    }

    @Override // io.bidmachine.media3.extractor.ts.l
    public void consume(io.bidmachine.media3.common.util.v vVar) throws ParserException {
        Assertions.checkStateNotNull(this.f62781f);
        while (vVar.bytesLeft() > 0) {
            int i10 = this.f62784i;
            if (i10 != 0) {
                if (i10 == 1) {
                    int unsignedByte = vVar.readUnsignedByte();
                    if ((unsignedByte & 224) == 224) {
                        this.f62787l = unsignedByte;
                        this.f62784i = 2;
                    } else if (unsignedByte != 86) {
                        this.f62784i = 0;
                    }
                } else if (i10 == 2) {
                    int unsignedByte2 = ((this.f62787l & (-225)) << 8) | vVar.readUnsignedByte();
                    this.f62786k = unsignedByte2;
                    if (unsignedByte2 > this.f62779d.getData().length) {
                        h(this.f62786k);
                    }
                    this.f62785j = 0;
                    this.f62784i = 3;
                } else {
                    if (i10 != 3) {
                        throw new IllegalStateException();
                    }
                    int iMin = Math.min(vVar.bytesLeft(), this.f62786k - this.f62785j);
                    vVar.readBytes(this.f62780e.f58120a, this.f62785j, iMin);
                    int i11 = this.f62785j + iMin;
                    this.f62785j = i11;
                    if (i11 == this.f62786k) {
                        this.f62780e.setPosition(0);
                        b(this.f62780e);
                        this.f62784i = 0;
                    }
                }
            } else if (vVar.readUnsignedByte() == 86) {
                this.f62784i = 1;
            }
        }
    }

    @Override // io.bidmachine.media3.extractor.ts.l
    public void createTracks(e8.g gVar, i0.d dVar) {
        dVar.generateNewId();
        this.f62781f = gVar.track(dVar.getTrackId(), 1);
        this.f62782g = dVar.getFormatId();
    }

    @Override // io.bidmachine.media3.extractor.ts.l
    public void packetFinished(boolean z10) {
    }

    @Override // io.bidmachine.media3.extractor.ts.l
    public void packetStarted(long j10, int i10) {
        this.f62788m = j10;
    }

    @Override // io.bidmachine.media3.extractor.ts.l
    public void seek() {
        this.f62784i = 0;
        this.f62788m = -9223372036854775807L;
        this.f62789n = false;
    }
}
