package f8;

import androidx.media3.common.MimeTypes;
import androidx.media3.extractor.AacUtil;
import e8.e;
import e8.f;
import e8.g;
import e8.i;
import e8.n;
import io.bidmachine.media3.common.Format;
import io.bidmachine.media3.common.ParserException;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.common.util.Util;
import io.bidmachine.media3.extractor.c;
import io.bidmachine.media3.extractor.h;
import io.bidmachine.media3.extractor.k;
import java.io.EOFException;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public final class b implements e {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final i f54757s = new i() { // from class: f8.a
        @Override // e8.i
        public final e[] createExtractors() {
            return b.j();
        }
    };

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final int[] f54758t = {13, 14, 16, 18, 20, 21, 27, 32, 6, 7, 6, 6, 1, 1, 1, 1};

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final int[] f54759u = {18, 24, 33, 37, 41, 47, 51, 59, 61, 6, 1, 1, 1, 1, 1, 1};

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final byte[] f54760v = Util.getUtf8Bytes("#!AMR\n");

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final byte[] f54761w = Util.getUtf8Bytes("#!AMR-WB\n");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f54762a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f54763b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final k f54764c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f54765d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f54766e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f54767f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f54768g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f54769h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f54770i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f54771j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f54772k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private g f54773l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private k f54774m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private k f54775n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private h f54776o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f54777p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private long f54778q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f54779r;

    public b() {
        this(0);
    }

    private void b() {
        Assertions.checkStateNotNull(this.f54774m);
        Util.castNonNull(this.f54773l);
    }

    private static int c(int i10, long j10) {
        return (int) ((((long) i10) * 8000000) / j10);
    }

    private h d(long j10, boolean z10) {
        return new io.bidmachine.media3.extractor.b(j10, this.f54769h, c(this.f54770i, 20000L), this.f54770i, z10);
    }

    private int e(int i10) throws ParserException {
        if (h(i10)) {
            return this.f54765d ? f54759u[i10] : f54758t[i10];
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Illegal AMR ");
        sb2.append(this.f54765d ? "WB" : "NB");
        sb2.append(" frame type ");
        sb2.append(i10);
        throw ParserException.createForMalformedContainer(sb2.toString(), null);
    }

    private boolean f(int i10) {
        return !this.f54765d && (i10 < 12 || i10 > 14);
    }

    private boolean g(long j10, long j11) {
        return Math.abs(j11 - j10) < 20000;
    }

    private boolean h(int i10) {
        return i10 >= 0 && i10 <= 15 && (i(i10) || f(i10));
    }

    private boolean i(int i10) {
        return this.f54765d && (i10 < 10 || i10 > 13);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ e[] j() {
        return new e[]{new b()};
    }

    private void k() {
        if (this.f54779r) {
            return;
        }
        this.f54779r = true;
        boolean z10 = this.f54765d;
        String str = z10 ? "audio/amr-wb" : MimeTypes.AUDIO_AMR;
        this.f54774m.format(new Format.b().setContainerMimeType(str).setSampleMimeType(z10 ? "audio/amr-wb" : "audio/3gpp").setMaxInputSize(z10 ? f54759u[8] : f54758t[7]).setChannelCount(1).setSampleRate(z10 ? AacUtil.AAC_HE_V1_MAX_RATE_BYTES_PER_SECOND : 8000).build());
    }

    private void l(long j10, int i10) {
        int i11;
        if (this.f54776o != null) {
            return;
        }
        int i12 = this.f54763b;
        if ((i12 & 4) != 0) {
            this.f54776o = new io.bidmachine.media3.extractor.g(new long[]{this.f54769h}, new long[]{0}, -9223372036854775807L);
        } else if ((i12 & 1) == 0 || !((i11 = this.f54770i) == -1 || i11 == this.f54767f)) {
            this.f54776o = new h.b(-9223372036854775807L);
        } else if (this.f54771j >= 20 || i10 == -1) {
            h hVarD = d(j10, (i12 & 2) != 0);
            this.f54776o = hVarD;
            this.f54774m.durationUs(hVarD.getDurationUs());
        }
        h hVar = this.f54776o;
        if (hVar != null) {
            this.f54773l.seekMap(hVar);
        }
    }

    private static boolean m(f fVar, byte[] bArr) throws IOException {
        fVar.resetPeekPosition();
        byte[] bArr2 = new byte[bArr.length];
        fVar.peekFully(bArr2, 0, bArr.length);
        return Arrays.equals(bArr2, bArr);
    }

    private int n(f fVar) throws IOException {
        fVar.resetPeekPosition();
        fVar.peekFully(this.f54762a, 0, 1);
        byte b10 = this.f54762a[0];
        if ((b10 & 131) <= 0) {
            return e((b10 >> 3) & 15);
        }
        throw ParserException.createForMalformedContainer("Invalid padding bits for frame header " + ((int) b10), null);
    }

    private boolean o(f fVar) throws IOException {
        byte[] bArr = f54760v;
        if (m(fVar, bArr)) {
            this.f54765d = false;
            fVar.skipFully(bArr.length);
            return true;
        }
        byte[] bArr2 = f54761w;
        if (!m(fVar, bArr2)) {
            return false;
        }
        this.f54765d = true;
        fVar.skipFully(bArr2.length);
        return true;
    }

    private int p(f fVar) throws IOException {
        if (this.f54768g == 0) {
            try {
                int iN = n(fVar);
                this.f54767f = iN;
                this.f54768g = iN;
                if (this.f54770i == -1) {
                    this.f54769h = fVar.getPosition();
                    this.f54770i = this.f54767f;
                }
                if (this.f54770i == this.f54767f) {
                    this.f54771j++;
                }
                h hVar = this.f54776o;
                if (hVar instanceof io.bidmachine.media3.extractor.g) {
                    io.bidmachine.media3.extractor.g gVar = (io.bidmachine.media3.extractor.g) hVar;
                    long j10 = this.f54772k + this.f54766e + 20000;
                    long position = fVar.getPosition() + ((long) this.f54767f);
                    if (!gVar.isTimeUsInIndex(j10, 100000L)) {
                        gVar.addSeekPoint(j10, position);
                    }
                    if (this.f54777p && g(j10, this.f54778q)) {
                        this.f54777p = false;
                        this.f54775n = this.f54774m;
                    }
                }
            } catch (EOFException unused) {
                return -1;
            }
        }
        int iSampleData = this.f54775n.sampleData((io.bidmachine.media3.common.f) fVar, this.f54768g, true);
        if (iSampleData == -1) {
            return -1;
        }
        int i10 = this.f54768g - iSampleData;
        this.f54768g = i10;
        if (i10 > 0) {
            return 0;
        }
        this.f54775n.sampleMetadata(this.f54772k + this.f54766e, 1, this.f54767f, 0, null);
        this.f54766e += 20000;
        return 0;
    }

    @Override // e8.e
    public /* bridge */ /* synthetic */ List getSniffFailureDetails() {
        return super.getSniffFailureDetails();
    }

    @Override // e8.e
    public /* bridge */ /* synthetic */ e getUnderlyingImplementation() {
        return super.getUnderlyingImplementation();
    }

    @Override // e8.e
    public void init(g gVar) {
        this.f54773l = gVar;
        k kVarTrack = gVar.track(0, 1);
        this.f54774m = kVarTrack;
        this.f54775n = kVarTrack;
        gVar.endTracks();
    }

    @Override // e8.e
    public int read(f fVar, n nVar) throws IOException {
        b();
        if (fVar.getPosition() == 0 && !o(fVar)) {
            throw ParserException.createForMalformedContainer("Could not find AMR header.", null);
        }
        k();
        int iP = p(fVar);
        l(fVar.getLength(), iP);
        if (iP == -1) {
            h hVar = this.f54776o;
            if (hVar instanceof io.bidmachine.media3.extractor.g) {
                long j10 = this.f54772k + this.f54766e;
                ((io.bidmachine.media3.extractor.g) hVar).setDurationUs(j10);
                this.f54773l.seekMap(this.f54776o);
                this.f54774m.durationUs(j10);
            }
        }
        return iP;
    }

    @Override // e8.e
    public void seek(long j10, long j11) {
        this.f54766e = 0L;
        this.f54767f = 0;
        this.f54768g = 0;
        this.f54778q = j11;
        h hVar = this.f54776o;
        if (!(hVar instanceof io.bidmachine.media3.extractor.g)) {
            if (j10 == 0 || !(hVar instanceof io.bidmachine.media3.extractor.b)) {
                this.f54772k = 0L;
                return;
            } else {
                this.f54772k = ((io.bidmachine.media3.extractor.b) hVar).getTimeUsAtPosition(j10);
                return;
            }
        }
        long timeUs = ((io.bidmachine.media3.extractor.g) hVar).getTimeUs(j10);
        this.f54772k = timeUs;
        if (g(timeUs, this.f54778q)) {
            return;
        }
        this.f54777p = true;
        this.f54775n = this.f54764c;
    }

    @Override // e8.e
    public boolean sniff(f fVar) throws IOException {
        return o(fVar);
    }

    public b(int i10) {
        this.f54763b = (i10 & 2) != 0 ? i10 | 1 : i10;
        this.f54762a = new byte[1];
        this.f54770i = -1;
        c cVar = new c();
        this.f54764c = cVar;
        this.f54775n = cVar;
    }

    @Override // e8.e
    public void release() {
    }
}
