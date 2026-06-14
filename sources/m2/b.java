package m2;

import androidx.media3.extractor.AacUtil;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.extractor.g;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import f3.d;
import java.io.EOFException;
import java.io.IOException;
import java.util.Arrays;
import l2.f;
import l2.h;
import l2.j;
import l2.n;

/* JADX INFO: loaded from: classes5.dex */
public final class b implements f {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final int[] f79879r;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final int f79882u;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f79883a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f79884b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f79885c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f79886d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f79887e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f79888f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f79889g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f79890h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f79891i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f79892j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f79893k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private h f79894l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private com.google.android.exoplayer2.extractor.h f79895m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private g f79896n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f79897o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final j f79877p = new j() { // from class: m2.a
        @Override // l2.j
        public final f[] createExtractors() {
            return b.i();
        }
    };

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final int[] f79878q = {13, 14, 16, 18, 20, 21, 27, 32, 6, 7, 6, 6, 1, 1, 1, 1};

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final byte[] f79880s = Util.getUtf8Bytes("#!AMR\n");

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final byte[] f79881t = Util.getUtf8Bytes("#!AMR-WB\n");

    static {
        int[] iArr = {18, 24, 33, 37, 41, 47, 51, 59, 61, 6, 1, 1, 1, 1, 1, 1};
        f79879r = iArr;
        f79882u = iArr[8];
    }

    public b() {
        this(0);
    }

    private void b() {
        Assertions.checkStateNotNull(this.f79895m);
        Util.castNonNull(this.f79894l);
    }

    private static int c(int i10, long j10) {
        return (int) ((((long) i10) * 8000000) / j10);
    }

    private g d(long j10, boolean z10) {
        return new com.google.android.exoplayer2.extractor.b(j10, this.f79890h, c(this.f79891i, 20000L), this.f79891i, z10);
    }

    private int e(int i10) throws ParserException {
        if (g(i10)) {
            return this.f79885c ? f79879r[i10] : f79878q[i10];
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Illegal AMR ");
        sb2.append(this.f79885c ? "WB" : "NB");
        sb2.append(" frame type ");
        sb2.append(i10);
        throw ParserException.createForMalformedContainer(sb2.toString(), null);
    }

    private boolean f(int i10) {
        return !this.f79885c && (i10 < 12 || i10 > 14);
    }

    private boolean g(int i10) {
        return i10 >= 0 && i10 <= 15 && (h(i10) || f(i10));
    }

    private boolean h(int i10) {
        return this.f79885c && (i10 < 10 || i10 > 13);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ f[] i() {
        return new f[]{new b()};
    }

    private void j() {
        if (this.f79897o) {
            return;
        }
        this.f79897o = true;
        boolean z10 = this.f79885c;
        this.f79895m.format(new Format.b().setSampleMimeType(z10 ? "audio/amr-wb" : "audio/3gpp").setMaxInputSize(f79882u).setChannelCount(1).setSampleRate(z10 ? AacUtil.AAC_HE_V1_MAX_RATE_BYTES_PER_SECOND : 8000).build());
    }

    private void k(long j10, int i10) {
        int i11;
        if (this.f79889g) {
            return;
        }
        int i12 = this.f79884b;
        if ((i12 & 1) == 0 || j10 == -1 || !((i11 = this.f79891i) == -1 || i11 == this.f79887e)) {
            g.b bVar = new g.b(-9223372036854775807L);
            this.f79896n = bVar;
            this.f79894l.seekMap(bVar);
            this.f79889g = true;
            return;
        }
        if (this.f79892j >= 20 || i10 == -1) {
            g gVarD = d(j10, (i12 & 2) != 0);
            this.f79896n = gVarD;
            this.f79894l.seekMap(gVarD);
            this.f79889g = true;
        }
    }

    private static boolean l(l2.g gVar, byte[] bArr) throws IOException {
        gVar.resetPeekPosition();
        byte[] bArr2 = new byte[bArr.length];
        gVar.peekFully(bArr2, 0, bArr.length);
        return Arrays.equals(bArr2, bArr);
    }

    private int m(l2.g gVar) throws IOException {
        gVar.resetPeekPosition();
        gVar.peekFully(this.f79883a, 0, 1);
        byte b10 = this.f79883a[0];
        if ((b10 & 131) <= 0) {
            return e((b10 >> 3) & 15);
        }
        throw ParserException.createForMalformedContainer("Invalid padding bits for frame header " + ((int) b10), null);
    }

    private boolean n(l2.g gVar) throws IOException {
        byte[] bArr = f79880s;
        if (l(gVar, bArr)) {
            this.f79885c = false;
            gVar.skipFully(bArr.length);
            return true;
        }
        byte[] bArr2 = f79881t;
        if (!l(gVar, bArr2)) {
            return false;
        }
        this.f79885c = true;
        gVar.skipFully(bArr2.length);
        return true;
    }

    private int o(l2.g gVar) throws IOException {
        if (this.f79888f == 0) {
            try {
                int iM = m(gVar);
                this.f79887e = iM;
                this.f79888f = iM;
                if (this.f79891i == -1) {
                    this.f79890h = gVar.getPosition();
                    this.f79891i = this.f79887e;
                }
                if (this.f79891i == this.f79887e) {
                    this.f79892j++;
                }
            } catch (EOFException unused) {
                return -1;
            }
        }
        int iSampleData = this.f79895m.sampleData((d) gVar, this.f79888f, true);
        if (iSampleData == -1) {
            return -1;
        }
        int i10 = this.f79888f - iSampleData;
        this.f79888f = i10;
        if (i10 > 0) {
            return 0;
        }
        this.f79895m.sampleMetadata(this.f79893k + this.f79886d, 1, this.f79887e, 0, null);
        this.f79886d += 20000;
        return 0;
    }

    @Override // l2.f
    public void init(h hVar) {
        this.f79894l = hVar;
        this.f79895m = hVar.track(0, 1);
        hVar.endTracks();
    }

    @Override // l2.f
    public int read(l2.g gVar, n nVar) throws IOException {
        b();
        if (gVar.getPosition() == 0 && !n(gVar)) {
            throw ParserException.createForMalformedContainer("Could not find AMR header.", null);
        }
        j();
        int iO = o(gVar);
        k(gVar.getLength(), iO);
        return iO;
    }

    @Override // l2.f
    public void seek(long j10, long j11) {
        this.f79886d = 0L;
        this.f79887e = 0;
        this.f79888f = 0;
        if (j10 != 0) {
            g gVar = this.f79896n;
            if (gVar instanceof com.google.android.exoplayer2.extractor.b) {
                this.f79893k = ((com.google.android.exoplayer2.extractor.b) gVar).getTimeUsAtPosition(j10);
                return;
            }
        }
        this.f79893k = 0L;
    }

    @Override // l2.f
    public boolean sniff(l2.g gVar) throws IOException {
        return n(gVar);
    }

    public b(int i10) {
        this.f79884b = (i10 & 2) != 0 ? i10 | 1 : i10;
        this.f79883a = new byte[1];
        this.f79891i = -1;
    }

    @Override // l2.f
    public void release() {
    }
}
