package io.bidmachine.media3.extractor.ts;

import androidx.media3.common.C;
import androidx.media3.common.MimeTypes;
import com.google.common.collect.ImmutableList;
import io.bidmachine.media3.common.Format;
import io.bidmachine.media3.common.ParserException;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.common.util.Util;
import io.bidmachine.media3.extractor.ts.MpeghUtil;
import io.bidmachine.media3.extractor.ts.i0;

/* JADX INFO: loaded from: classes9.dex */
public final class t implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f62813a;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f62818f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private io.bidmachine.media3.extractor.k f62819g;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f62822j;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f62824l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f62825m;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f62827o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f62828p;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f62832t;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f62834v;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f62817e = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final io.bidmachine.media3.common.util.v f62814b = new io.bidmachine.media3.common.util.v(new byte[15], 2);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final io.bidmachine.media3.common.util.u f62815c = new io.bidmachine.media3.common.util.u();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final io.bidmachine.media3.common.util.v f62816d = new io.bidmachine.media3.common.util.v();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private MpeghUtil.b f62829q = new MpeghUtil.b();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f62830r = C.RATE_UNSET_INT;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f62831s = -1;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private long f62833u = -1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f62823k = true;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f62826n = true;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private double f62820h = -9.223372036854776E18d;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private double f62821i = -9.223372036854776E18d;

    public t(String str) {
        this.f62813a = str;
    }

    private void a(io.bidmachine.media3.common.util.v vVar, io.bidmachine.media3.common.util.v vVar2, boolean z10) {
        int position = vVar.getPosition();
        int iMin = Math.min(vVar.bytesLeft(), vVar2.bytesLeft());
        vVar.readBytes(vVar2.getData(), vVar2.getPosition(), iMin);
        vVar2.skipBytes(iMin);
        if (z10) {
            vVar.setPosition(position);
        }
    }

    private void b() {
        int i10;
        if (this.f62834v) {
            this.f62823k = false;
            i10 = 1;
        } else {
            i10 = 0;
        }
        double d10 = (((double) (this.f62831s - this.f62832t)) * 1000000.0d) / ((double) this.f62830r);
        long jRound = Math.round(this.f62820h);
        if (this.f62822j) {
            this.f62822j = false;
            this.f62820h = this.f62821i;
        } else {
            this.f62820h += d10;
        }
        this.f62819g.sampleMetadata(jRound, i10, this.f62828p, 0, null);
        this.f62834v = false;
        this.f62832t = 0;
        this.f62828p = 0;
    }

    private void c(io.bidmachine.media3.common.util.u uVar) throws ParserException {
        MpeghUtil.c mpegh3daConfig = MpeghUtil.parseMpegh3daConfig(uVar);
        this.f62830r = mpegh3daConfig.f62483b;
        this.f62831s = mpegh3daConfig.f62484c;
        long j10 = this.f62833u;
        long j11 = this.f62829q.f62480b;
        if (j10 != j11) {
            this.f62833u = j11;
            String str = "mhm1";
            if (mpegh3daConfig.f62482a != -1) {
                str = "mhm1" + String.format(".%02X", Integer.valueOf(mpegh3daConfig.f62482a));
            }
            byte[] bArr = mpegh3daConfig.f62485d;
            this.f62819g.format(new Format.b().setId(this.f62818f).setContainerMimeType(this.f62813a).setSampleMimeType(MimeTypes.AUDIO_MPEGH_MHM1).setSampleRate(this.f62830r).setCodecs(str).setInitializationData((bArr == null || bArr.length <= 0) ? null : ImmutableList.of(Util.f58031f, bArr)).build());
        }
        this.f62834v = true;
    }

    private boolean d() throws ParserException {
        int iLimit = this.f62814b.limit();
        this.f62815c.reset(this.f62814b.getData(), iLimit);
        boolean mhasPacketHeader = MpeghUtil.parseMhasPacketHeader(this.f62815c, this.f62829q);
        if (mhasPacketHeader) {
            this.f62827o = 0;
            this.f62828p += this.f62829q.f62481c + iLimit;
        }
        return mhasPacketHeader;
    }

    private boolean e(int i10) {
        return i10 == 1 || i10 == 17;
    }

    private boolean f(io.bidmachine.media3.common.util.v vVar) {
        int i10 = this.f62824l;
        if ((i10 & 2) == 0) {
            vVar.setPosition(vVar.limit());
            return false;
        }
        if ((i10 & 4) != 0) {
            return true;
        }
        while (vVar.bytesLeft() > 0) {
            int i11 = this.f62825m << 8;
            this.f62825m = i11;
            int unsignedByte = i11 | vVar.readUnsignedByte();
            this.f62825m = unsignedByte;
            if (MpeghUtil.isSyncWord(unsignedByte)) {
                vVar.setPosition(vVar.getPosition() - 3);
                this.f62825m = 0;
                return true;
            }
        }
        return false;
    }

    private void g(io.bidmachine.media3.common.util.v vVar) {
        int iMin = Math.min(vVar.bytesLeft(), this.f62829q.f62481c - this.f62827o);
        this.f62819g.sampleData(vVar, iMin);
        this.f62827o += iMin;
    }

    @Override // io.bidmachine.media3.extractor.ts.l
    public void consume(io.bidmachine.media3.common.util.v vVar) throws ParserException {
        Assertions.checkStateNotNull(this.f62819g);
        while (vVar.bytesLeft() > 0) {
            int i10 = this.f62817e;
            if (i10 != 0) {
                if (i10 == 1) {
                    a(vVar, this.f62814b, false);
                    if (this.f62814b.bytesLeft() != 0) {
                        this.f62826n = false;
                    } else if (d()) {
                        this.f62814b.setPosition(0);
                        io.bidmachine.media3.extractor.k kVar = this.f62819g;
                        io.bidmachine.media3.common.util.v vVar2 = this.f62814b;
                        kVar.sampleData(vVar2, vVar2.limit());
                        this.f62814b.reset(2);
                        this.f62816d.reset(this.f62829q.f62481c);
                        this.f62826n = true;
                        this.f62817e = 2;
                    } else if (this.f62814b.limit() < 15) {
                        io.bidmachine.media3.common.util.v vVar3 = this.f62814b;
                        vVar3.setLimit(vVar3.limit() + 1);
                        this.f62826n = false;
                    }
                } else {
                    if (i10 != 2) {
                        throw new IllegalStateException();
                    }
                    if (e(this.f62829q.f62479a)) {
                        a(vVar, this.f62816d, true);
                    }
                    g(vVar);
                    int i11 = this.f62827o;
                    MpeghUtil.b bVar = this.f62829q;
                    if (i11 == bVar.f62481c) {
                        int i12 = bVar.f62479a;
                        if (i12 == 1) {
                            c(new io.bidmachine.media3.common.util.u(this.f62816d.getData()));
                        } else if (i12 == 17) {
                            this.f62832t = MpeghUtil.parseAudioTruncationInfo(new io.bidmachine.media3.common.util.u(this.f62816d.getData()));
                        } else if (i12 == 2) {
                            b();
                        }
                        this.f62817e = 1;
                    }
                }
            } else if (f(vVar)) {
                this.f62817e = 1;
            }
        }
    }

    @Override // io.bidmachine.media3.extractor.ts.l
    public void createTracks(e8.g gVar, i0.d dVar) {
        dVar.generateNewId();
        this.f62818f = dVar.getFormatId();
        this.f62819g = gVar.track(dVar.getTrackId(), 1);
    }

    @Override // io.bidmachine.media3.extractor.ts.l
    public void packetFinished(boolean z10) {
    }

    @Override // io.bidmachine.media3.extractor.ts.l
    public void packetStarted(long j10, int i10) {
        this.f62824l = i10;
        if (!this.f62823k && (this.f62828p != 0 || !this.f62826n)) {
            this.f62822j = true;
        }
        if (j10 != -9223372036854775807L) {
            if (this.f62822j) {
                this.f62821i = j10;
            } else {
                this.f62820h = j10;
            }
        }
    }

    @Override // io.bidmachine.media3.extractor.ts.l
    public void seek() {
        this.f62817e = 0;
        this.f62825m = 0;
        this.f62814b.reset(2);
        this.f62827o = 0;
        this.f62828p = 0;
        this.f62830r = C.RATE_UNSET_INT;
        this.f62831s = -1;
        this.f62832t = 0;
        this.f62833u = -1L;
        this.f62834v = false;
        this.f62822j = false;
        this.f62826n = true;
        this.f62823k = true;
        this.f62820h = -9.223372036854776E18d;
        this.f62821i = -9.223372036854776E18d;
    }
}
