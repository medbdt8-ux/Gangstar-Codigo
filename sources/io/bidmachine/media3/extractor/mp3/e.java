package io.bidmachine.media3.extractor.mp3;

import com.google.common.math.LongMath;
import com.google.common.primitives.Ints;
import e8.g;
import e8.i;
import e8.k;
import e8.l;
import e8.n;
import io.bidmachine.media3.common.Format;
import io.bidmachine.media3.common.r;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.common.util.Log;
import io.bidmachine.media3.common.util.Util;
import io.bidmachine.media3.common.util.v;
import io.bidmachine.media3.extractor.MpegAudioUtil;
import io.bidmachine.media3.extractor.mp3.f;
import java.io.EOFException;
import java.io.IOException;
import java.math.RoundingMode;
import java.util.List;
import q8.h;
import q8.m;

/* JADX INFO: loaded from: classes9.dex */
public final class e implements e8.e {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final i f61883v = new i() { // from class: io.bidmachine.media3.extractor.mp3.c
        @Override // e8.i
        public final e8.e[] createExtractors() {
            return e.k();
        }
    };

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final h.a f61884w = new h.a() { // from class: io.bidmachine.media3.extractor.mp3.d
        @Override // q8.h.a
        public final boolean evaluate(int i10, int i11, int i12, int i13, int i14) {
            return e.l(i10, i11, i12, i13, i14);
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f61885a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f61886b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final v f61887c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final MpegAudioUtil.a f61888d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final k f61889e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final l f61890f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final io.bidmachine.media3.extractor.k f61891g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private g f61892h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private io.bidmachine.media3.extractor.k f61893i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private io.bidmachine.media3.extractor.k f61894j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f61895k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private r f61896l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private long f61897m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private long f61898n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private long f61899o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private long f61900p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f61901q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private f f61902r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f61903s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f61904t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private long f61905u;

    public e() {
        this(0);
    }

    private void c() {
        Assertions.checkStateNotNull(this.f61893i);
        Util.castNonNull(this.f61892h);
    }

    private f d(e8.f fVar) throws IOException {
        long jH;
        long dataEndPosition;
        f fVarN = n(fVar);
        MlltSeeker mlltSeekerM = m(this.f61896l, fVar.getPosition());
        if (this.f61903s) {
            return new f.a();
        }
        if ((this.f61885a & 4) != 0) {
            if (mlltSeekerM != null) {
                jH = mlltSeekerM.getDurationUs();
                dataEndPosition = mlltSeekerM.getDataEndPosition();
            } else if (fVarN != null) {
                jH = fVarN.getDurationUs();
                dataEndPosition = fVarN.getDataEndPosition();
            } else {
                jH = h(this.f61896l);
                dataEndPosition = -1;
            }
            fVarN = new b(jH, fVar.getPosition(), dataEndPosition);
        } else if (mlltSeekerM != null) {
            fVarN = mlltSeekerM;
        } else if (fVarN == null) {
            fVarN = null;
        }
        if (fVarN == null || (!fVarN.isSeekable() && (this.f61885a & 1) != 0)) {
            fVarN = g(fVar, (this.f61885a & 2) != 0);
        }
        if (fVarN != null) {
            this.f61893i.durationUs(fVarN.getDurationUs());
        }
        return fVarN;
    }

    private long e(long j10) {
        return this.f61897m + ((j10 * 1000000) / ((long) this.f61888d.f61572d));
    }

    private f f(long j10, XingFrame xingFrame, long j11) {
        long j12;
        long j13;
        long jComputeDurationUs = xingFrame.computeDurationUs();
        if (jComputeDurationUs == -9223372036854775807L) {
            return null;
        }
        long j14 = xingFrame.f61864c;
        if (j14 != -1) {
            long j15 = j10 + j14;
            j12 = j14 - ((long) xingFrame.f61862a.f61571c);
            j13 = j15;
        } else {
            if (j11 == -1) {
                return null;
            }
            j12 = (j11 - j10) - ((long) xingFrame.f61862a.f61571c);
            j13 = j11;
        }
        long j16 = j12;
        RoundingMode roundingMode = RoundingMode.HALF_UP;
        return new a(j13, j10 + ((long) xingFrame.f61862a.f61571c), Ints.checkedCast(Util.scaleLargeValue(j16, 8000000L, jComputeDurationUs, roundingMode)), Ints.checkedCast(LongMath.divide(j16, xingFrame.f61863b, roundingMode)), false);
    }

    private f g(e8.f fVar, boolean z10) throws IOException {
        fVar.peekFully(this.f61887c.getData(), 0, 4);
        this.f61887c.setPosition(0);
        this.f61888d.setForHeaderData(this.f61887c.readInt());
        return new a(fVar.getLength(), fVar.getPosition(), this.f61888d, z10);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static long h(r rVar) {
        if (rVar == null) {
            return -9223372036854775807L;
        }
        int length = rVar.length();
        for (int i10 = 0; i10 < length; i10++) {
            r.a aVar = rVar.get(i10);
            if (aVar instanceof m) {
                m mVar = (m) aVar;
                if (mVar.f81984a.equals("TLEN")) {
                    return Util.msToUs(Long.parseLong((String) mVar.f81997d.get(0)));
                }
            }
        }
        return -9223372036854775807L;
    }

    private static int i(v vVar, int i10) {
        if (vVar.limit() >= i10 + 4) {
            vVar.setPosition(i10);
            int i11 = vVar.readInt();
            if (i11 == 1483304551 || i11 == 1231971951) {
                return i11;
            }
        }
        if (vVar.limit() < 40) {
            return 0;
        }
        vVar.setPosition(36);
        return vVar.readInt() == 1447187017 ? 1447187017 : 0;
    }

    private static boolean j(int i10, long j10) {
        return ((long) (i10 & (-128000))) == (j10 & (-128000));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ e8.e[] k() {
        return new e8.e[]{new e()};
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean l(int i10, int i11, int i12, int i13, int i14) {
        return (i11 == 67 && i12 == 79 && i13 == 77 && (i14 == 77 || i10 == 2)) || (i11 == 77 && i12 == 76 && i13 == 76 && (i14 == 84 || i10 == 2));
    }

    private static MlltSeeker m(r rVar, long j10) {
        if (rVar == null) {
            return null;
        }
        int length = rVar.length();
        for (int i10 = 0; i10 < length; i10++) {
            r.a aVar = rVar.get(i10);
            if (aVar instanceof q8.k) {
                return MlltSeeker.create(j10, (q8.k) aVar, h(rVar));
            }
        }
        return null;
    }

    private f n(e8.f fVar) throws IOException {
        int i10;
        int i11;
        v vVar = new v(this.f61888d.f61571c);
        fVar.peekFully(vVar.getData(), 0, this.f61888d.f61571c);
        MpegAudioUtil.a aVar = this.f61888d;
        int i12 = 21;
        if ((aVar.f61569a & 1) != 0) {
            if (aVar.f61573e != 1) {
                i12 = 36;
            }
        } else if (aVar.f61573e == 1) {
            i12 = 13;
        }
        int i13 = i(vVar, i12);
        if (i13 != 1231971951) {
            if (i13 == 1447187017) {
                VbriSeeker vbriSeekerCreate = VbriSeeker.create(fVar.getLength(), fVar.getPosition(), this.f61888d, vVar);
                fVar.skipFully(this.f61888d.f61571c);
                return vbriSeekerCreate;
            }
            if (i13 != 1483304551) {
                fVar.resetPeekPosition();
                return null;
            }
        }
        XingFrame xingFrame = XingFrame.parse(this.f61888d, vVar);
        if (!this.f61889e.hasGaplessInfo() && (i10 = xingFrame.f61865d) != -1 && (i11 = xingFrame.f61866e) != -1) {
            k kVar = this.f61889e;
            kVar.f54614a = i10;
            kVar.f54615b = i11;
        }
        long position = fVar.getPosition();
        if (fVar.getLength() != -1 && xingFrame.f61864c != -1 && fVar.getLength() != xingFrame.f61864c + position) {
            Log.i("Mp3Extractor", "Data size mismatch between stream (" + fVar.getLength() + ") and Xing frame (" + (xingFrame.f61864c + position) + "), using Xing value.");
        }
        fVar.skipFully(this.f61888d.f61571c);
        return i13 == 1483304551 ? XingSeeker.create(xingFrame, position) : f(position, xingFrame, fVar.getLength());
    }

    private void o() {
        f fVar = this.f61902r;
        if ((fVar instanceof a) && fVar.isSeekable()) {
            long j10 = this.f61900p;
            if (j10 == -1 || j10 == this.f61902r.getDataEndPosition()) {
                return;
            }
            this.f61902r = ((a) this.f61902r).copyWithNewDataEndPosition(this.f61900p);
            ((g) Assertions.checkNotNull(this.f61892h)).seekMap(this.f61902r);
            ((io.bidmachine.media3.extractor.k) Assertions.checkNotNull(this.f61893i)).durationUs(this.f61902r.getDurationUs());
        }
    }

    private boolean p(e8.f fVar) {
        f fVar2 = this.f61902r;
        if (fVar2 != null) {
            long dataEndPosition = fVar2.getDataEndPosition();
            if (dataEndPosition != -1 && fVar.getPeekPosition() > dataEndPosition - 4) {
                return true;
            }
        }
        try {
            return !fVar.peekFully(this.f61887c.getData(), 0, 4, true);
        } catch (EOFException unused) {
            return true;
        }
    }

    private int q(e8.f fVar) throws IOException {
        if (this.f61895k == 0) {
            try {
                s(fVar, false);
            } catch (EOFException unused) {
                return -1;
            }
        }
        if (this.f61902r == null) {
            f fVarD = d(fVar);
            this.f61902r = fVarD;
            this.f61892h.seekMap(fVarD);
            Format.b metadata = new Format.b().setContainerMimeType("audio/mpeg").setSampleMimeType(this.f61888d.f61570b).setMaxInputSize(4096).setChannelCount(this.f61888d.f61573e).setSampleRate(this.f61888d.f61572d).setEncoderDelay(this.f61889e.f54614a).setEncoderPadding(this.f61889e.f54615b).setMetadata((this.f61885a & 8) != 0 ? null : this.f61896l);
            if (this.f61902r.getAverageBitrate() != -2147483647) {
                metadata.setAverageBitrate(this.f61902r.getAverageBitrate());
            }
            this.f61894j.format(metadata.build());
            this.f61899o = fVar.getPosition();
        } else if (this.f61899o != 0) {
            long position = fVar.getPosition();
            long j10 = this.f61899o;
            if (position < j10) {
                fVar.skipFully((int) (j10 - position));
            }
        }
        return r(fVar);
    }

    private int r(e8.f fVar) throws IOException {
        if (this.f61901q == 0) {
            fVar.resetPeekPosition();
            if (p(fVar)) {
                return -1;
            }
            this.f61887c.setPosition(0);
            int i10 = this.f61887c.readInt();
            if (!j(i10, this.f61895k) || MpegAudioUtil.getFrameSize(i10) == -1) {
                fVar.skipFully(1);
                this.f61895k = 0;
                return 0;
            }
            this.f61888d.setForHeaderData(i10);
            if (this.f61897m == -9223372036854775807L) {
                this.f61897m = this.f61902r.getTimeUs(fVar.getPosition());
                if (this.f61886b != -9223372036854775807L) {
                    this.f61897m += this.f61886b - this.f61902r.getTimeUs(0L);
                }
            }
            this.f61901q = this.f61888d.f61571c;
            long position = fVar.getPosition();
            MpegAudioUtil.a aVar = this.f61888d;
            this.f61900p = position + ((long) aVar.f61571c);
            f fVar2 = this.f61902r;
            if (fVar2 instanceof b) {
                b bVar = (b) fVar2;
                bVar.maybeAddSeekPoint(e(this.f61898n + ((long) aVar.f61575g)), this.f61900p);
                if (this.f61904t && bVar.isTimeUsInIndex(this.f61905u)) {
                    this.f61904t = false;
                    this.f61894j = this.f61893i;
                }
            }
        }
        int iSampleData = this.f61894j.sampleData((io.bidmachine.media3.common.f) fVar, this.f61901q, true);
        if (iSampleData == -1) {
            return -1;
        }
        int i11 = this.f61901q - iSampleData;
        this.f61901q = i11;
        if (i11 > 0) {
            return 0;
        }
        this.f61894j.sampleMetadata(e(this.f61898n), 1, this.f61888d.f61571c, 0, null);
        this.f61898n += (long) this.f61888d.f61575g;
        this.f61901q = 0;
        return 0;
    }

    private boolean s(e8.f fVar, boolean z10) throws IOException {
        int peekPosition;
        int i10;
        int frameSize;
        int i11 = z10 ? 32768 : 131072;
        fVar.resetPeekPosition();
        if (fVar.getPosition() == 0) {
            r rVarPeekId3Data = this.f61890f.peekId3Data(fVar, (this.f61885a & 8) == 0 ? null : f61884w);
            this.f61896l = rVarPeekId3Data;
            if (rVarPeekId3Data != null) {
                this.f61889e.setFromMetadata(rVarPeekId3Data);
            }
            peekPosition = (int) fVar.getPeekPosition();
            if (!z10) {
                fVar.skipFully(peekPosition);
            }
            i10 = 0;
        } else {
            peekPosition = 0;
            i10 = 0;
        }
        int i12 = i10;
        int i13 = i12;
        while (true) {
            if (!p(fVar)) {
                this.f61887c.setPosition(0);
                int i14 = this.f61887c.readInt();
                if ((i10 == 0 || j(i14, i10)) && (frameSize = MpegAudioUtil.getFrameSize(i14)) != -1) {
                    i12++;
                    if (i12 != 1) {
                        if (i12 == 4) {
                            break;
                        }
                    } else {
                        this.f61888d.setForHeaderData(i14);
                        i10 = i14;
                    }
                    fVar.advancePeekPosition(frameSize - 4);
                } else {
                    int i15 = i13 + 1;
                    if (i13 == i11) {
                        if (z10) {
                            return false;
                        }
                        o();
                        throw new EOFException();
                    }
                    if (z10) {
                        fVar.resetPeekPosition();
                        fVar.advancePeekPosition(peekPosition + i15);
                    } else {
                        fVar.skipFully(1);
                    }
                    i12 = 0;
                    i13 = i15;
                    i10 = 0;
                }
            } else if (i12 <= 0) {
                o();
                throw new EOFException();
            }
        }
        if (z10) {
            fVar.skipFully(peekPosition + i13);
        } else {
            fVar.resetPeekPosition();
        }
        this.f61895k = i10;
        return true;
    }

    public void disableSeeking() {
        this.f61903s = true;
    }

    @Override // e8.e
    public /* bridge */ /* synthetic */ List getSniffFailureDetails() {
        return super.getSniffFailureDetails();
    }

    @Override // e8.e
    public /* bridge */ /* synthetic */ e8.e getUnderlyingImplementation() {
        return super.getUnderlyingImplementation();
    }

    @Override // e8.e
    public void init(g gVar) {
        this.f61892h = gVar;
        io.bidmachine.media3.extractor.k kVarTrack = gVar.track(0, 1);
        this.f61893i = kVarTrack;
        this.f61894j = kVarTrack;
        this.f61892h.endTracks();
    }

    @Override // e8.e
    public int read(e8.f fVar, n nVar) throws IOException {
        c();
        int iQ = q(fVar);
        if (iQ == -1 && (this.f61902r instanceof b)) {
            long jE = e(this.f61898n);
            if (this.f61902r.getDurationUs() != jE) {
                ((b) this.f61902r).a(jE);
                this.f61892h.seekMap(this.f61902r);
                this.f61893i.durationUs(this.f61902r.getDurationUs());
            }
        }
        return iQ;
    }

    @Override // e8.e
    public void release() {
    }

    @Override // e8.e
    public void seek(long j10, long j11) {
        this.f61895k = 0;
        this.f61897m = -9223372036854775807L;
        this.f61898n = 0L;
        this.f61901q = 0;
        this.f61905u = j11;
        f fVar = this.f61902r;
        if (!(fVar instanceof b) || ((b) fVar).isTimeUsInIndex(j11)) {
            return;
        }
        this.f61904t = true;
        this.f61894j = this.f61891g;
    }

    @Override // e8.e
    public boolean sniff(e8.f fVar) throws IOException {
        return s(fVar, true);
    }

    public e(int i10) {
        this(i10, -9223372036854775807L);
    }

    public e(int i10, long j10) {
        this.f61885a = (i10 & 2) != 0 ? i10 | 1 : i10;
        this.f61886b = j10;
        this.f61887c = new v(10);
        this.f61888d = new MpegAudioUtil.a();
        this.f61889e = new k();
        this.f61897m = -9223372036854775807L;
        this.f61890f = new l();
        io.bidmachine.media3.extractor.c cVar = new io.bidmachine.media3.extractor.c();
        this.f61891g = cVar;
        this.f61894j = cVar;
        this.f61900p = -1L;
    }
}
