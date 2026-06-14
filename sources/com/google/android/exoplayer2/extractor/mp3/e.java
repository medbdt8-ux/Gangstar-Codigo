package com.google.android.exoplayer2.extractor.mp3;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.audio.MpegAudioUtil;
import com.google.android.exoplayer2.extractor.h;
import com.google.android.exoplayer2.extractor.mp3.f;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.id3.MlltFrame;
import com.google.android.exoplayer2.metadata.id3.TextInformationFrame;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import com.google.android.exoplayer2.util.q;
import java.io.EOFException;
import java.io.IOException;
import l2.g;
import l2.j;
import l2.l;
import l2.m;
import l2.n;
import t2.b;

/* JADX INFO: loaded from: classes5.dex */
public final class e implements l2.f {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final j f22229u = new j() { // from class: com.google.android.exoplayer2.extractor.mp3.c
        @Override // l2.j
        public final l2.f[] createExtractors() {
            return e.j();
        }
    };

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final b.a f22230v = new b.a() { // from class: com.google.android.exoplayer2.extractor.mp3.d
        @Override // t2.b.a
        public final boolean evaluate(int i10, int i11, int i12, int i13, int i14) {
            return e.k(i10, i11, i12, i13, i14);
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f22231a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f22232b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final q f22233c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final MpegAudioUtil.a f22234d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final l f22235e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final m f22236f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final h f22237g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private l2.h f22238h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private h f22239i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private h f22240j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f22241k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private Metadata f22242l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private long f22243m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private long f22244n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private long f22245o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f22246p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private f f22247q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f22248r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f22249s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private long f22250t;

    public e() {
        this(0);
    }

    private void c() {
        Assertions.checkStateNotNull(this.f22239i);
        Util.castNonNull(this.f22238h);
    }

    private f d(g gVar) throws IOException {
        long jG;
        long dataEndPosition;
        f fVarM = m(gVar);
        MlltSeeker mlltSeekerL = l(this.f22242l, gVar.getPosition());
        if (this.f22248r) {
            return new f.a();
        }
        if ((this.f22231a & 4) != 0) {
            if (mlltSeekerL != null) {
                jG = mlltSeekerL.getDurationUs();
                dataEndPosition = mlltSeekerL.getDataEndPosition();
            } else if (fVarM != null) {
                jG = fVarM.getDurationUs();
                dataEndPosition = fVarM.getDataEndPosition();
            } else {
                jG = g(this.f22242l);
                dataEndPosition = -1;
            }
            fVarM = new b(jG, gVar.getPosition(), dataEndPosition);
        } else if (mlltSeekerL != null) {
            fVarM = mlltSeekerL;
        } else if (fVarM == null) {
            fVarM = null;
        }
        if (fVarM == null || !(fVarM.isSeekable() || (this.f22231a & 1) == 0)) {
            return f(gVar, (this.f22231a & 2) != 0);
        }
        return fVarM;
    }

    private long e(long j10) {
        return this.f22243m + ((j10 * 1000000) / ((long) this.f22234d.f21533d));
    }

    private f f(g gVar, boolean z10) throws IOException {
        gVar.peekFully(this.f22233c.getData(), 0, 4);
        this.f22233c.setPosition(0);
        this.f22234d.setForHeaderData(this.f22233c.readInt());
        return new a(gVar.getLength(), gVar.getPosition(), this.f22234d, z10);
    }

    private static long g(Metadata metadata) {
        if (metadata == null) {
            return -9223372036854775807L;
        }
        int length = metadata.length();
        for (int i10 = 0; i10 < length; i10++) {
            Metadata.Entry entry = metadata.get(i10);
            if (entry instanceof TextInformationFrame) {
                TextInformationFrame textInformationFrame = (TextInformationFrame) entry;
                if (textInformationFrame.f23192a.equals("TLEN")) {
                    return Util.msToUs(Long.parseLong(textInformationFrame.f23204c));
                }
            }
        }
        return -9223372036854775807L;
    }

    private static int h(q qVar, int i10) {
        if (qVar.limit() >= i10 + 4) {
            qVar.setPosition(i10);
            int i11 = qVar.readInt();
            if (i11 == 1483304551 || i11 == 1231971951) {
                return i11;
            }
        }
        if (qVar.limit() < 40) {
            return 0;
        }
        qVar.setPosition(36);
        return qVar.readInt() == 1447187017 ? 1447187017 : 0;
    }

    private static boolean i(int i10, long j10) {
        return ((long) (i10 & (-128000))) == (j10 & (-128000));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ l2.f[] j() {
        return new l2.f[]{new e()};
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean k(int i10, int i11, int i12, int i13, int i14) {
        return (i11 == 67 && i12 == 79 && i13 == 77 && (i14 == 77 || i10 == 2)) || (i11 == 77 && i12 == 76 && i13 == 76 && (i14 == 84 || i10 == 2));
    }

    private static MlltSeeker l(Metadata metadata, long j10) {
        if (metadata == null) {
            return null;
        }
        int length = metadata.length();
        for (int i10 = 0; i10 < length; i10++) {
            Metadata.Entry entry = metadata.get(i10);
            if (entry instanceof MlltFrame) {
                return MlltSeeker.create(j10, (MlltFrame) entry, g(metadata));
            }
        }
        return null;
    }

    private f m(g gVar) throws IOException {
        q qVar = new q(this.f22234d.f21532c);
        gVar.peekFully(qVar.getData(), 0, this.f22234d.f21532c);
        MpegAudioUtil.a aVar = this.f22234d;
        int i10 = 21;
        if ((aVar.f21530a & 1) != 0) {
            if (aVar.f21534e != 1) {
                i10 = 36;
            }
        } else if (aVar.f21534e == 1) {
            i10 = 13;
        }
        int i11 = i10;
        int iH = h(qVar, i11);
        if (iH != 1483304551 && iH != 1231971951) {
            if (iH != 1447187017) {
                gVar.resetPeekPosition();
                return null;
            }
            VbriSeeker vbriSeekerCreate = VbriSeeker.create(gVar.getLength(), gVar.getPosition(), this.f22234d, qVar);
            gVar.skipFully(this.f22234d.f21532c);
            return vbriSeekerCreate;
        }
        XingSeeker xingSeekerCreate = XingSeeker.create(gVar.getLength(), gVar.getPosition(), this.f22234d, qVar);
        if (xingSeekerCreate != null && !this.f22235e.hasGaplessInfo()) {
            gVar.resetPeekPosition();
            gVar.advancePeekPosition(i11 + 141);
            gVar.peekFully(this.f22233c.getData(), 0, 3);
            this.f22233c.setPosition(0);
            this.f22235e.setFromXingHeaderValue(this.f22233c.readUnsignedInt24());
        }
        gVar.skipFully(this.f22234d.f21532c);
        return (xingSeekerCreate == null || xingSeekerCreate.isSeekable() || iH != 1231971951) ? xingSeekerCreate : f(gVar, false);
    }

    private boolean n(g gVar) {
        f fVar = this.f22247q;
        if (fVar != null) {
            long dataEndPosition = fVar.getDataEndPosition();
            if (dataEndPosition != -1 && gVar.getPeekPosition() > dataEndPosition - 4) {
                return true;
            }
        }
        try {
            return !gVar.peekFully(this.f22233c.getData(), 0, 4, true);
        } catch (EOFException unused) {
            return true;
        }
    }

    private int o(g gVar) throws IOException {
        if (this.f22241k == 0) {
            try {
                q(gVar, false);
            } catch (EOFException unused) {
                return -1;
            }
        }
        if (this.f22247q == null) {
            f fVarD = d(gVar);
            this.f22247q = fVarD;
            this.f22238h.seekMap(fVarD);
            this.f22240j.format(new Format.b().setSampleMimeType(this.f22234d.f21531b).setMaxInputSize(4096).setChannelCount(this.f22234d.f21534e).setSampleRate(this.f22234d.f21533d).setEncoderDelay(this.f22235e.f79712a).setEncoderPadding(this.f22235e.f79713b).setMetadata((this.f22231a & 8) != 0 ? null : this.f22242l).build());
            this.f22245o = gVar.getPosition();
        } else if (this.f22245o != 0) {
            long position = gVar.getPosition();
            long j10 = this.f22245o;
            if (position < j10) {
                gVar.skipFully((int) (j10 - position));
            }
        }
        return p(gVar);
    }

    private int p(g gVar) throws IOException {
        if (this.f22246p == 0) {
            gVar.resetPeekPosition();
            if (n(gVar)) {
                return -1;
            }
            this.f22233c.setPosition(0);
            int i10 = this.f22233c.readInt();
            if (!i(i10, this.f22241k) || MpegAudioUtil.getFrameSize(i10) == -1) {
                gVar.skipFully(1);
                this.f22241k = 0;
                return 0;
            }
            this.f22234d.setForHeaderData(i10);
            if (this.f22243m == -9223372036854775807L) {
                this.f22243m = this.f22247q.getTimeUs(gVar.getPosition());
                if (this.f22232b != -9223372036854775807L) {
                    this.f22243m += this.f22232b - this.f22247q.getTimeUs(0L);
                }
            }
            MpegAudioUtil.a aVar = this.f22234d;
            this.f22246p = aVar.f21532c;
            f fVar = this.f22247q;
            if (fVar instanceof b) {
                b bVar = (b) fVar;
                bVar.maybeAddSeekPoint(e(this.f22244n + ((long) aVar.f21536g)), gVar.getPosition() + ((long) this.f22234d.f21532c));
                if (this.f22249s && bVar.isTimeUsInIndex(this.f22250t)) {
                    this.f22249s = false;
                    this.f22240j = this.f22239i;
                }
            }
        }
        int iSampleData = this.f22240j.sampleData((f3.d) gVar, this.f22246p, true);
        if (iSampleData == -1) {
            return -1;
        }
        int i11 = this.f22246p - iSampleData;
        this.f22246p = i11;
        if (i11 > 0) {
            return 0;
        }
        this.f22240j.sampleMetadata(e(this.f22244n), 1, this.f22234d.f21532c, 0, null);
        this.f22244n += (long) this.f22234d.f21536g;
        this.f22246p = 0;
        return 0;
    }

    private boolean q(g gVar, boolean z10) throws IOException {
        int peekPosition;
        int i10;
        int frameSize;
        int i11 = z10 ? 32768 : 131072;
        gVar.resetPeekPosition();
        if (gVar.getPosition() == 0) {
            Metadata metadataPeekId3Data = this.f22236f.peekId3Data(gVar, (this.f22231a & 8) == 0 ? null : f22230v);
            this.f22242l = metadataPeekId3Data;
            if (metadataPeekId3Data != null) {
                this.f22235e.setFromMetadata(metadataPeekId3Data);
            }
            peekPosition = (int) gVar.getPeekPosition();
            if (!z10) {
                gVar.skipFully(peekPosition);
            }
            i10 = 0;
        } else {
            peekPosition = 0;
            i10 = 0;
        }
        int i12 = i10;
        int i13 = i12;
        while (true) {
            if (!n(gVar)) {
                this.f22233c.setPosition(0);
                int i14 = this.f22233c.readInt();
                if ((i10 == 0 || i(i14, i10)) && (frameSize = MpegAudioUtil.getFrameSize(i14)) != -1) {
                    i12++;
                    if (i12 != 1) {
                        if (i12 == 4) {
                            break;
                        }
                    } else {
                        this.f22234d.setForHeaderData(i14);
                        i10 = i14;
                    }
                    gVar.advancePeekPosition(frameSize - 4);
                } else {
                    int i15 = i13 + 1;
                    if (i13 == i11) {
                        if (z10) {
                            return false;
                        }
                        throw ParserException.createForMalformedContainer("Searched too many bytes.", null);
                    }
                    if (z10) {
                        gVar.resetPeekPosition();
                        gVar.advancePeekPosition(peekPosition + i15);
                    } else {
                        gVar.skipFully(1);
                    }
                    i12 = 0;
                    i13 = i15;
                    i10 = 0;
                }
            } else if (i12 <= 0) {
                throw new EOFException();
            }
        }
        if (z10) {
            gVar.skipFully(peekPosition + i13);
        } else {
            gVar.resetPeekPosition();
        }
        this.f22241k = i10;
        return true;
    }

    public void disableSeeking() {
        this.f22248r = true;
    }

    @Override // l2.f
    public void init(l2.h hVar) {
        this.f22238h = hVar;
        h hVarTrack = hVar.track(0, 1);
        this.f22239i = hVarTrack;
        this.f22240j = hVarTrack;
        this.f22238h.endTracks();
    }

    @Override // l2.f
    public int read(g gVar, n nVar) throws IOException {
        c();
        int iO = o(gVar);
        if (iO == -1 && (this.f22247q instanceof b)) {
            long jE = e(this.f22244n);
            if (this.f22247q.getDurationUs() != jE) {
                ((b) this.f22247q).a(jE);
                this.f22238h.seekMap(this.f22247q);
            }
        }
        return iO;
    }

    @Override // l2.f
    public void release() {
    }

    @Override // l2.f
    public void seek(long j10, long j11) {
        this.f22241k = 0;
        this.f22243m = -9223372036854775807L;
        this.f22244n = 0L;
        this.f22246p = 0;
        this.f22250t = j11;
        f fVar = this.f22247q;
        if (!(fVar instanceof b) || ((b) fVar).isTimeUsInIndex(j11)) {
            return;
        }
        this.f22249s = true;
        this.f22240j = this.f22237g;
    }

    @Override // l2.f
    public boolean sniff(g gVar) throws IOException {
        return q(gVar, true);
    }

    public e(int i10) {
        this(i10, -9223372036854775807L);
    }

    public e(int i10, long j10) {
        this.f22231a = (i10 & 2) != 0 ? i10 | 1 : i10;
        this.f22232b = j10;
        this.f22233c = new q(10);
        this.f22234d = new MpegAudioUtil.a();
        this.f22235e = new l();
        this.f22243m = -9223372036854775807L;
        this.f22236f = new m();
        com.google.android.exoplayer2.extractor.c cVar = new com.google.android.exoplayer2.extractor.c();
        this.f22237g = cVar;
        this.f22240j = cVar;
    }
}
