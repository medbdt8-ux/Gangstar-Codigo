package io.odeeo.internal.j;

import androidx.media3.extractor.AacUtil;
import io.odeeo.internal.d.t;
import io.odeeo.internal.i.d;
import io.odeeo.internal.i.h;
import io.odeeo.internal.i.i;
import io.odeeo.internal.i.j;
import io.odeeo.internal.i.l;
import io.odeeo.internal.i.u;
import io.odeeo.internal.i.v;
import io.odeeo.internal.i.x;
import io.odeeo.internal.r0.g;
import io.odeeo.internal.s0.g0;
import java.io.EOFException;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes10.dex */
public final class a implements h {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final int[] f72633r;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final int f72636u;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f72637a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f72638b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f72639c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f72640d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f72641e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f72642f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f72643g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f72644h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f72645i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f72646j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f72647k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public j f72648l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public x f72649m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public v f72650n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f72651o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final l f72631p = new l() { // from class: ib.a
        @Override // io.odeeo.internal.i.l
        public final h[] createExtractors() {
            return io.odeeo.internal.j.a.b();
        }
    };

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final int[] f72632q = {13, 14, 16, 18, 20, 21, 27, 32, 6, 7, 6, 6, 1, 1, 1, 1};

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final byte[] f72634s = g0.getUtf8Bytes("#!AMR\n");

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final byte[] f72635t = g0.getUtf8Bytes("#!AMR-WB\n");

    static {
        int[] iArr = {18, 24, 33, 37, 41, 47, 51, 59, 61, 6, 1, 1, 1, 1, 1, 1};
        f72633r = iArr;
        f72636u = iArr[8];
    }

    public a() {
        this(0);
    }

    public static boolean a(i iVar, byte[] bArr) throws IOException {
        iVar.resetPeekPosition();
        byte[] bArr2 = new byte[bArr.length];
        iVar.peekFully(bArr2, 0, bArr.length);
        return Arrays.equals(bArr2, bArr);
    }

    public static /* synthetic */ h[] b() {
        return new h[]{new a()};
    }

    public final void c() {
        if (this.f72651o) {
            return;
        }
        this.f72651o = true;
        boolean z10 = this.f72639c;
        this.f72649m.format(new t.b().setSampleMimeType(z10 ? "audio/amr-wb" : "audio/3gpp").setMaxInputSize(f72636u).setChannelCount(1).setSampleRate(z10 ? AacUtil.AAC_HE_V1_MAX_RATE_BYTES_PER_SECOND : 8000).build());
    }

    public final boolean d(int i10) {
        return this.f72639c && (i10 < 10 || i10 > 13);
    }

    @Override // io.odeeo.internal.i.h
    public void init(j jVar) {
        this.f72648l = jVar;
        this.f72649m = jVar.track(0, 1);
        jVar.endTracks();
    }

    @Override // io.odeeo.internal.i.h
    public int read(i iVar, u uVar) throws IOException {
        a();
        if (iVar.getPosition() == 0 && !b(iVar)) {
            throw io.odeeo.internal.d.g0.createForMalformedContainer("Could not find AMR header.", null);
        }
        c();
        int iC = c(iVar);
        a(iVar.getLength(), iC);
        return iC;
    }

    @Override // io.odeeo.internal.i.h
    public void release() {
    }

    @Override // io.odeeo.internal.i.h
    public void seek(long j10, long j11) {
        this.f72640d = 0L;
        this.f72641e = 0;
        this.f72642f = 0;
        if (j10 != 0) {
            v vVar = this.f72650n;
            if (vVar instanceof d) {
                this.f72647k = ((d) vVar).getTimeUsAtPosition(j10);
                return;
            }
        }
        this.f72647k = 0L;
    }

    @Override // io.odeeo.internal.i.h
    public boolean sniff(i iVar) throws IOException {
        return b(iVar);
    }

    public a(int i10) {
        this.f72638b = (i10 & 2) != 0 ? i10 | 1 : i10;
        this.f72637a = new byte[1];
        this.f72645i = -1;
    }

    public final boolean b(i iVar) throws IOException {
        byte[] bArr = f72634s;
        if (a(iVar, bArr)) {
            this.f72639c = false;
            iVar.skipFully(bArr.length);
            return true;
        }
        byte[] bArr2 = f72635t;
        if (!a(iVar, bArr2)) {
            return false;
        }
        this.f72639c = true;
        iVar.skipFully(bArr2.length);
        return true;
    }

    public final int a(i iVar) throws IOException {
        iVar.resetPeekPosition();
        iVar.peekFully(this.f72637a, 0, 1);
        byte b10 = this.f72637a[0];
        if ((b10 & 131) <= 0) {
            return a((b10 >> 3) & 15);
        }
        throw io.odeeo.internal.d.g0.createForMalformedContainer("Invalid padding bits for frame header " + ((int) b10), null);
    }

    public final boolean b(int i10) {
        return !this.f72639c && (i10 < 12 || i10 > 14);
    }

    public final int a(int i10) throws io.odeeo.internal.d.g0 {
        if (c(i10)) {
            return this.f72639c ? f72633r[i10] : f72632q[i10];
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Illegal AMR ");
        sb2.append(this.f72639c ? "WB" : "NB");
        sb2.append(" frame type ");
        sb2.append(i10);
        throw io.odeeo.internal.d.g0.createForMalformedContainer(sb2.toString(), null);
    }

    public final int c(i iVar) throws IOException {
        if (this.f72642f == 0) {
            try {
                int iA = a(iVar);
                this.f72641e = iA;
                this.f72642f = iA;
                if (this.f72645i == -1) {
                    this.f72644h = iVar.getPosition();
                    this.f72645i = this.f72641e;
                }
                if (this.f72645i == this.f72641e) {
                    this.f72646j++;
                }
            } catch (EOFException unused) {
                return -1;
            }
        }
        int iSampleData = this.f72649m.sampleData((g) iVar, this.f72642f, true);
        if (iSampleData == -1) {
            return -1;
        }
        int i10 = this.f72642f - iSampleData;
        this.f72642f = i10;
        if (i10 > 0) {
            return 0;
        }
        this.f72649m.sampleMetadata(this.f72647k + this.f72640d, 1, this.f72641e, 0, null);
        this.f72640d += 20000;
        return 0;
    }

    public final void a(long j10, int i10) {
        int i11;
        if (this.f72643g) {
            return;
        }
        int i12 = this.f72638b;
        if ((i12 & 1) != 0 && j10 != -1 && ((i11 = this.f72645i) == -1 || i11 == this.f72641e)) {
            if (this.f72646j >= 20 || i10 == -1) {
                v vVarA = a(j10, (i12 & 2) != 0);
                this.f72650n = vVarA;
                this.f72648l.seekMap(vVarA);
                this.f72643g = true;
                return;
            }
            return;
        }
        v.b bVar = new v.b(-9223372036854775807L);
        this.f72650n = bVar;
        this.f72648l.seekMap(bVar);
        this.f72643g = true;
    }

    public final v a(long j10, boolean z10) {
        return new d(j10, this.f72644h, a(this.f72645i, 20000L), this.f72645i, z10);
    }

    public final boolean c(int i10) {
        return i10 >= 0 && i10 <= 15 && (d(i10) || b(i10));
    }

    public final void a() {
        io.odeeo.internal.s0.a.checkStateNotNull(this.f72649m);
        g0.castNonNull(this.f72648l);
    }

    public static int a(int i10, long j10) {
        return (int) ((((long) (i10 * 8)) * 1000000) / j10);
    }
}
