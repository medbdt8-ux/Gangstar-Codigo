package com.fyber.inneractive.sdk.player.exoplayer2.extractor.mkv;

import android.util.SparseArray;
import androidx.media3.common.PlaybackException;
import com.fyber.inneractive.sdk.player.exoplayer2.extractor.i;
import com.fyber.inneractive.sdk.player.exoplayer2.extractor.j;
import com.fyber.inneractive.sdk.player.exoplayer2.extractor.r;
import com.fyber.inneractive.sdk.player.exoplayer2.util.l;
import com.fyber.inneractive.sdk.player.exoplayer2.util.n;
import com.fyber.inneractive.sdk.player.exoplayer2.util.z;
import java.io.EOFException;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.Locale;
import java.util.UUID;

/* JADX INFO: loaded from: classes5.dex */
public final class e implements i {
    public static final byte[] Z = {49, 10, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 32, 45, 45, 62, 32, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 10};

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public static final byte[] f16963a0 = {32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32};

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public static final UUID f16964b0 = new UUID(72057594037932032L, -9223371306706625679L);
    public long A;
    public com.fyber.inneractive.sdk.player.exoplayer2.util.g B;
    public com.fyber.inneractive.sdk.player.exoplayer2.util.g C;
    public boolean D;
    public int E;
    public long F;
    public long G;
    public int H;
    public int I;
    public int[] J;
    public int K;
    public int L;
    public int M;
    public int N;
    public boolean O;
    public boolean P;
    public boolean Q;
    public boolean R;
    public byte S;
    public int T;
    public int U;
    public int V;
    public boolean W;
    public boolean X;
    public j Y;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f16965a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final g f16966b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final SparseArray f16967c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f16968d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final n f16969e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final n f16970f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final n f16971g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final n f16972h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final n f16973i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final n f16974j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final n f16975k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final n f16976l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final n f16977m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public ByteBuffer f16978n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public long f16979o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public long f16980p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public long f16981q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public long f16982r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public long f16983s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public d f16984t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f16985u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f16986v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public long f16987w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f16988x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public long f16989y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public long f16990z;

    public e() {
        b bVar = new b();
        this.f16980p = -1L;
        this.f16981q = -9223372036854775807L;
        this.f16982r = -9223372036854775807L;
        this.f16983s = -9223372036854775807L;
        this.f16989y = -1L;
        this.f16990z = -1L;
        this.A = -9223372036854775807L;
        this.f16965a = bVar;
        bVar.f16932d = new c(this);
        this.f16968d = true;
        this.f16966b = new g();
        this.f16967c = new SparseArray();
        this.f16971g = new n(4);
        this.f16972h = new n(ByteBuffer.allocate(4).putInt(-1).array());
        this.f16973i = new n(4);
        this.f16969e = new n(l.f18058a);
        this.f16970f = new n(4);
        this.f16974j = new n();
        this.f16975k = new n();
        this.f16976l = new n(8);
        this.f16977m = new n();
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.extractor.i
    public final boolean a(com.fyber.inneractive.sdk.player.exoplayer2.extractor.b bVar) throws InterruptedException, EOFException {
        f fVar = new f();
        long j10 = bVar.f16672b;
        long j11 = 1024;
        if (j10 != -1 && j10 <= 1024) {
            j11 = j10;
        }
        int i10 = (int) j11;
        bVar.a(fVar.f16991a.f18066a, 0, 4, false);
        fVar.f16992b = 4;
        for (long jK = fVar.f16991a.k(); jK != 440786851; jK = ((jK << 8) & (-256)) | ((long) (fVar.f16991a.f18066a[0] & 255))) {
            int i11 = fVar.f16992b + 1;
            fVar.f16992b = i11;
            if (i11 == i10) {
                return false;
            }
            bVar.a(fVar.f16991a.f18066a, 0, 1, false);
        }
        long jA = fVar.a(bVar);
        long j12 = fVar.f16992b;
        if (jA == Long.MIN_VALUE) {
            return false;
        }
        if (j10 != -1 && j12 + jA >= j10) {
            return false;
        }
        while (true) {
            long j13 = fVar.f16992b;
            long j14 = j12 + jA;
            if (j13 >= j14) {
                return j13 == j14;
            }
            if (fVar.a(bVar) == Long.MIN_VALUE) {
                return false;
            }
            long jA2 = fVar.a(bVar);
            if (jA2 < 0 || jA2 > 2147483647L) {
                return false;
            }
            if (jA2 != 0) {
                bVar.a((int) jA2, false);
                fVar.f16992b = (int) (((long) fVar.f16992b) + jA2);
            }
        }
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.extractor.i
    public final void a(j jVar) {
        this.Y = jVar;
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.extractor.i
    public final void a(long j10, long j11) {
        this.A = -9223372036854775807L;
        this.E = 0;
        b bVar = this.f16965a;
        bVar.f16933e = 0;
        bVar.f16930b.clear();
        g gVar = bVar.f16931c;
        gVar.f16995b = 0;
        gVar.f16996c = 0;
        g gVar2 = this.f16966b;
        gVar2.f16995b = 0;
        gVar2.f16996c = 0;
        this.N = 0;
        this.V = 0;
        this.U = 0;
        this.O = false;
        this.P = false;
        this.R = false;
        this.T = 0;
        this.S = (byte) 0;
        this.Q = false;
        n nVar = this.f16974j;
        nVar.f18067b = 0;
        nVar.f18068c = 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:166:0x02ed, code lost:
    
        r3 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:167:0x02ee, code lost:
    
        r5 = true;
        r3 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:579:0x0ab1, code lost:
    
        if (r5 == false) goto L632;
     */
    /* JADX WARN: Code restructure failed: missing block: B:580:0x0ab3, code lost:
    
        r6 = r28.f16673c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:581:0x0ab7, code lost:
    
        if (r27.f16988x == false) goto L584;
     */
    /* JADX WARN: Code restructure failed: missing block: B:582:0x0ab9, code lost:
    
        r27.f16990z = r6;
        r29.f17242a = r27.f16989y;
        r27.f16988x = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:583:0x0ac1, code lost:
    
        return 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:585:0x0ac5, code lost:
    
        if (r27.f16985u == false) goto L633;
     */
    /* JADX WARN: Code restructure failed: missing block: B:586:0x0ac7, code lost:
    
        r3 = r27.f16990z;
     */
    /* JADX WARN: Code restructure failed: missing block: B:587:0x0acd, code lost:
    
        if (r3 == (-1)) goto L634;
     */
    /* JADX WARN: Code restructure failed: missing block: B:588:0x0acf, code lost:
    
        r29.f17242a = r3;
        r27.f16990z = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:590:0x0ad5, code lost:
    
        r3 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:633:0x0ad5, code lost:
    
        continue;
     */
    /* JADX WARN: Code restructure failed: missing block: B:658:?, code lost:
    
        return 1;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:306:0x0582  */
    /* JADX WARN: Removed duplicated region for block: B:307:0x0590  */
    /* JADX WARN: Removed duplicated region for block: B:445:0x081a  */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v82, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v86 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.fyber.inneractive.sdk.player.exoplayer2.extractor.i
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int a(com.fyber.inneractive.sdk.player.exoplayer2.extractor.b r28, com.fyber.inneractive.sdk.player.exoplayer2.extractor.o r29) throws java.lang.InterruptedException, com.fyber.inneractive.sdk.player.exoplayer2.r, java.io.EOFException {
        /*
            Method dump skipped, instruction units count: 3266
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fyber.inneractive.sdk.player.exoplayer2.extractor.mkv.e.a(com.fyber.inneractive.sdk.player.exoplayer2.extractor.b, com.fyber.inneractive.sdk.player.exoplayer2.extractor.o):int");
    }

    public final void a(d dVar, long j10) {
        byte[] bArrB;
        if ("S_TEXT/UTF8".equals(dVar.f16937a)) {
            byte[] bArr = this.f16975k.f18066a;
            long j11 = this.G;
            if (j11 == -9223372036854775807L) {
                bArrB = f16963a0;
            } else {
                int i10 = (int) (j11 / 3600000000L);
                long j12 = j11 - (((long) i10) * 3600000000L);
                int i11 = (int) (j12 / 60000000);
                long j13 = j12 - ((long) (60000000 * i11));
                int i12 = (int) (j13 / 1000000);
                bArrB = z.b(String.format(Locale.US, "%02d:%02d:%02d,%03d", Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf((int) ((j13 - ((long) (PlaybackException.CUSTOM_ERROR_CODE_BASE * i12))) / 1000))));
            }
            System.arraycopy(bArrB, 0, bArr, 19, 12);
            r rVar = dVar.O;
            n nVar = this.f16975k;
            rVar.a(nVar.f18068c, nVar);
            this.V += this.f16975k.f18068c;
        }
        dVar.O.a(j10, this.M, this.V, 0, dVar.f16943g);
        this.W = true;
        this.N = 0;
        this.V = 0;
        this.U = 0;
        this.O = false;
        this.P = false;
        this.R = false;
        this.T = 0;
        this.S = (byte) 0;
        this.Q = false;
        n nVar2 = this.f16974j;
        nVar2.f18067b = 0;
        nVar2.f18068c = 0;
    }

    public final void a(com.fyber.inneractive.sdk.player.exoplayer2.extractor.b bVar, int i10) throws InterruptedException, EOFException {
        n nVar = this.f16971g;
        if (nVar.f18068c >= i10) {
            return;
        }
        if (nVar.a() < i10) {
            n nVar2 = this.f16971g;
            byte[] bArr = nVar2.f18066a;
            byte[] bArrCopyOf = Arrays.copyOf(bArr, Math.max(bArr.length * 2, i10));
            int i11 = this.f16971g.f18068c;
            nVar2.f18066a = bArrCopyOf;
            nVar2.f18068c = i11;
            nVar2.f18067b = 0;
        }
        n nVar3 = this.f16971g;
        byte[] bArr2 = nVar3.f18066a;
        int i12 = nVar3.f18068c;
        bVar.b(bArr2, i12, i10 - i12, false);
        this.f16971g.d(i10);
    }

    public final void a(com.fyber.inneractive.sdk.player.exoplayer2.extractor.b bVar, d dVar, int i10) throws InterruptedException, com.fyber.inneractive.sdk.player.exoplayer2.r, EOFException {
        int iA;
        int iA2;
        int i11;
        if ("S_TEXT/UTF8".equals(dVar.f16937a)) {
            byte[] bArr = Z;
            int i12 = i10 + 32;
            if (this.f16975k.a() < i12) {
                this.f16975k.f18066a = Arrays.copyOf(bArr, i12 + i10);
            }
            bVar.b(this.f16975k.f18066a, 32, i10, false);
            this.f16975k.e(0);
            this.f16975k.d(i12);
            return;
        }
        r rVar = dVar.O;
        if (!this.O) {
            if (dVar.f16941e) {
                this.M &= -1073741825;
                if (!this.P) {
                    bVar.b(this.f16971g.f18066a, 0, 1, false);
                    this.N++;
                    byte b10 = this.f16971g.f18066a[0];
                    if ((b10 & 128) != 128) {
                        this.S = b10;
                        this.P = true;
                    } else {
                        throw new com.fyber.inneractive.sdk.player.exoplayer2.r("Extension bit is set in signal byte");
                    }
                }
                byte b11 = this.S;
                if ((b11 & 1) == 1) {
                    boolean z10 = (b11 & 2) == 2;
                    this.M |= 1073741824;
                    if (!this.Q) {
                        bVar.b(this.f16976l.f18066a, 0, 8, false);
                        this.N += 8;
                        this.Q = true;
                        n nVar = this.f16971g;
                        nVar.f18066a[0] = (byte) ((z10 ? 128 : 0) | 8);
                        nVar.e(0);
                        rVar.a(1, this.f16971g);
                        this.V++;
                        this.f16976l.e(0);
                        rVar.a(8, this.f16976l);
                        this.V += 8;
                    }
                    if (z10) {
                        if (!this.R) {
                            bVar.b(this.f16971g.f18066a, 0, 1, false);
                            this.N++;
                            this.f16971g.e(0);
                            this.T = this.f16971g.j();
                            this.R = true;
                        }
                        int i13 = this.T * 4;
                        this.f16971g.c(i13);
                        bVar.b(this.f16971g.f18066a, 0, i13, false);
                        this.N += i13;
                        short s10 = (short) ((this.T / 2) + 1);
                        int i14 = (s10 * 6) + 2;
                        ByteBuffer byteBuffer = this.f16978n;
                        if (byteBuffer == null || byteBuffer.capacity() < i14) {
                            this.f16978n = ByteBuffer.allocate(i14);
                        }
                        this.f16978n.position(0);
                        this.f16978n.putShort(s10);
                        int i15 = 0;
                        int i16 = 0;
                        while (true) {
                            i11 = this.T;
                            if (i15 >= i11) {
                                break;
                            }
                            int iM = this.f16971g.m();
                            if (i15 % 2 == 0) {
                                this.f16978n.putShort((short) (iM - i16));
                            } else {
                                this.f16978n.putInt(iM - i16);
                            }
                            i15++;
                            i16 = iM;
                        }
                        int i17 = (i10 - this.N) - i16;
                        if (i11 % 2 == 1) {
                            this.f16978n.putInt(i17);
                        } else {
                            this.f16978n.putShort((short) i17);
                            this.f16978n.putInt(0);
                        }
                        n nVar2 = this.f16977m;
                        nVar2.f18066a = this.f16978n.array();
                        nVar2.f18068c = i14;
                        nVar2.f18067b = 0;
                        rVar.a(i14, this.f16977m);
                        this.V += i14;
                    }
                }
            } else {
                byte[] bArr2 = dVar.f16942f;
                if (bArr2 != null) {
                    n nVar3 = this.f16974j;
                    int length = bArr2.length;
                    nVar3.f18066a = bArr2;
                    nVar3.f18068c = length;
                    nVar3.f18067b = 0;
                }
            }
            this.O = true;
        }
        int i18 = i10 + this.f16974j.f18068c;
        if (!"V_MPEG4/ISO/AVC".equals(dVar.f16937a) && !"V_MPEGH/ISO/HEVC".equals(dVar.f16937a)) {
            while (true) {
                int i19 = this.N;
                if (i19 >= i18) {
                    break;
                }
                int i20 = i18 - i19;
                n nVar4 = this.f16974j;
                int i21 = nVar4.f18068c - nVar4.f18067b;
                if (i21 > 0) {
                    iA2 = Math.min(i20, i21);
                    rVar.a(iA2, this.f16974j);
                } else {
                    iA2 = rVar.a(bVar, i20, false);
                }
                this.N += iA2;
                this.V += iA2;
            }
        } else {
            byte[] bArr3 = this.f16970f.f18066a;
            bArr3[0] = 0;
            bArr3[1] = 0;
            bArr3[2] = 0;
            int i22 = dVar.P;
            int i23 = 4 - i22;
            while (this.N < i18) {
                int i24 = this.U;
                if (i24 == 0) {
                    n nVar5 = this.f16974j;
                    int iMin = Math.min(i22, nVar5.f18068c - nVar5.f18067b);
                    bVar.b(bArr3, i23 + iMin, i22 - iMin, false);
                    if (iMin > 0) {
                        this.f16974j.a(bArr3, i23, iMin);
                    }
                    this.N += i22;
                    this.f16970f.e(0);
                    this.U = this.f16970f.m();
                    this.f16969e.e(0);
                    rVar.a(4, this.f16969e);
                    this.V += 4;
                } else {
                    n nVar6 = this.f16974j;
                    int i25 = nVar6.f18068c - nVar6.f18067b;
                    if (i25 > 0) {
                        iA = Math.min(i24, i25);
                        rVar.a(iA, this.f16974j);
                    } else {
                        iA = rVar.a(bVar, i24, false);
                    }
                    this.N += iA;
                    this.V += iA;
                    this.U = i24 - iA;
                }
            }
        }
        if ("A_VORBIS".equals(dVar.f16937a)) {
            this.f16972h.e(0);
            rVar.a(4, this.f16972h);
            this.V += 4;
        }
    }

    public final long a(long j10) throws com.fyber.inneractive.sdk.player.exoplayer2.r {
        long j11 = this.f16981q;
        if (j11 != -9223372036854775807L) {
            return z.a(j10, j11, 1000L);
        }
        throw new com.fyber.inneractive.sdk.player.exoplayer2.r("Can't scale timecode prior to timecodeScale being set.");
    }
}
