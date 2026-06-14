package com.fyber.inneractive.sdk.player.exoplayer2.extractor.mp4;

import android.support.v4.media.session.PlaybackStateCompat;
import com.fyber.inneractive.sdk.player.exoplayer2.util.z;
import java.io.EOFException;
import java.util.Stack;

/* JADX INFO: loaded from: classes5.dex */
public final class p implements com.fyber.inneractive.sdk.player.exoplayer2.extractor.i, com.fyber.inneractive.sdk.player.exoplayer2.extractor.q {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final int f17174p = z.a("qt  ");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f17179e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f17180f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f17181g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f17182h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public com.fyber.inneractive.sdk.player.exoplayer2.util.n f17183i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f17184j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f17185k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public com.fyber.inneractive.sdk.player.exoplayer2.extractor.j f17186l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public o[] f17187m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public long f17188n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f17189o;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.fyber.inneractive.sdk.player.exoplayer2.util.n f17177c = new com.fyber.inneractive.sdk.player.exoplayer2.util.n(16);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Stack f17178d = new Stack();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.fyber.inneractive.sdk.player.exoplayer2.util.n f17175a = new com.fyber.inneractive.sdk.player.exoplayer2.util.n(com.fyber.inneractive.sdk.player.exoplayer2.util.l.f18058a);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.fyber.inneractive.sdk.player.exoplayer2.util.n f17176b = new com.fyber.inneractive.sdk.player.exoplayer2.util.n(4);

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.extractor.q
    public final boolean a() {
        return true;
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.extractor.q
    public final long c() {
        return this.f17188n;
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.extractor.i
    public final boolean a(com.fyber.inneractive.sdk.player.exoplayer2.extractor.b bVar) {
        return r.a(bVar, false);
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0271  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x03a9  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x03bf  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x03c4  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x04fe  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x0594  */
    /* JADX WARN: Removed duplicated region for block: B:302:0x0635  */
    /* JADX WARN: Removed duplicated region for block: B:378:0x07b8  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00dd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void c(long r71) throws com.fyber.inneractive.sdk.player.exoplayer2.r {
        /*
            Method dump skipped, instruction units count: 2524
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fyber.inneractive.sdk.player.exoplayer2.extractor.mp4.p.c(long):void");
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.extractor.i
    public final void a(com.fyber.inneractive.sdk.player.exoplayer2.extractor.j jVar) {
        this.f17186l = jVar;
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.extractor.i
    public final void a(long j10, long j11) {
        int i10;
        this.f17178d.clear();
        this.f17182h = 0;
        this.f17184j = 0;
        this.f17185k = 0;
        if (j10 == 0) {
            this.f17179e = 0;
            this.f17182h = 0;
            return;
        }
        o[] oVarArr = this.f17187m;
        if (oVarArr != null) {
            for (o oVar : oVarArr) {
                v vVar = oVar.f17171b;
                int iA = z.a(vVar.f17226e, j11, false);
                while (true) {
                    i10 = -1;
                    if (iA < 0) {
                        iA = -1;
                        break;
                    } else if ((vVar.f17227f[iA] & 1) != 0) {
                        break;
                    } else {
                        iA--;
                    }
                }
                if (iA != -1) {
                    i10 = iA;
                    break;
                    break;
                }
                iA = z.a(vVar.f17226e, j11, true, false);
                while (iA < vVar.f17226e.length) {
                    if ((vVar.f17227f[iA] & 1) != 0) {
                        i10 = iA;
                        break;
                    }
                    iA++;
                }
                oVar.f17173d = i10;
            }
        }
    }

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
    public final int a(com.fyber.inneractive.sdk.player.exoplayer2.extractor.b bVar, com.fyber.inneractive.sdk.player.exoplayer2.extractor.o oVar) throws InterruptedException, com.fyber.inneractive.sdk.player.exoplayer2.r, EOFException {
        o[] oVarArr;
        int i10;
        boolean z10;
        boolean z11;
        while (true) {
            int i11 = this.f17179e;
            if (i11 == 0) {
                if (this.f17182h == 0) {
                    if (!bVar.b(this.f17177c.f18066a, 0, 8, true)) {
                        return -1;
                    }
                    this.f17182h = 8;
                    this.f17177c.e(0);
                    this.f17181g = this.f17177c.k();
                    this.f17180f = this.f17177c.b();
                }
                if (this.f17181g == 1) {
                    bVar.b(this.f17177c.f18066a, 8, 8, false);
                    this.f17182h += 8;
                    this.f17181g = this.f17177c.n();
                }
                int i12 = this.f17180f;
                if (i12 != c.C && i12 != c.E && i12 != c.F && i12 != c.G && i12 != c.H && i12 != c.Q) {
                    if (i12 != c.S && i12 != c.D && i12 != c.T && i12 != c.U && i12 != c.f17048m0 && i12 != c.f17050n0 && i12 != c.f17052o0 && i12 != c.R && i12 != c.f17054p0 && i12 != c.f17056q0 && i12 != c.f17058r0 && i12 != c.f17060s0 && i12 != c.f17062t0 && i12 != c.P && i12 != c.f17025b && i12 != c.A0) {
                        this.f17183i = null;
                        this.f17179e = 1;
                    } else if (this.f17182h == 8) {
                        long j10 = this.f17181g;
                        if (j10 <= 2147483647L) {
                            com.fyber.inneractive.sdk.player.exoplayer2.util.n nVar = new com.fyber.inneractive.sdk.player.exoplayer2.util.n((int) j10);
                            this.f17183i = nVar;
                            System.arraycopy(this.f17177c.f18066a, 0, nVar.f18066a, 0, 8);
                            this.f17179e = 1;
                        } else {
                            throw new IllegalStateException();
                        }
                    } else {
                        throw new IllegalStateException();
                    }
                } else {
                    long j11 = (bVar.f16673c + this.f17181g) - ((long) this.f17182h);
                    this.f17178d.add(new a(this.f17180f, j11));
                    if (this.f17181g == this.f17182h) {
                        c(j11);
                    } else {
                        this.f17179e = 0;
                        this.f17182h = 0;
                    }
                }
            } else {
                if (i11 != 1) {
                    if (i11 != 2) {
                        throw new IllegalStateException();
                    }
                    long j12 = Long.MAX_VALUE;
                    int i13 = -1;
                    int i14 = 0;
                    while (true) {
                        oVarArr = this.f17187m;
                        if (i14 >= oVarArr.length) {
                            break;
                        }
                        o oVar2 = oVarArr[i14];
                        int i15 = oVar2.f17173d;
                        v vVar = oVar2.f17171b;
                        if (i15 != vVar.f17222a) {
                            long j13 = vVar.f17223b[i15];
                            if (j13 < j12) {
                                i13 = i14;
                                j12 = j13;
                            }
                        }
                        i14++;
                    }
                    if (i13 == -1) {
                        return -1;
                    }
                    o oVar3 = oVarArr[i13];
                    com.fyber.inneractive.sdk.player.exoplayer2.extractor.r rVar = oVar3.f17172c;
                    int i16 = oVar3.f17173d;
                    v vVar2 = oVar3.f17171b;
                    long j14 = vVar2.f17223b[i16];
                    int i17 = vVar2.f17224c[i16];
                    if (oVar3.f17170a.f17197g == 1) {
                        j14 += 8;
                        i17 -= 8;
                    }
                    int i18 = i17;
                    long j15 = (j14 - bVar.f16673c) + ((long) this.f17184j);
                    if (j15 >= 0 && j15 < PlaybackStateCompat.ACTION_SET_REPEAT_MODE) {
                        bVar.a((int) j15);
                        int i19 = oVar3.f17170a.f17201k;
                        if (i19 == 0) {
                            while (true) {
                                int i20 = this.f17184j;
                                i10 = i18;
                                if (i20 >= i10) {
                                    break;
                                }
                                int iA = rVar.a(bVar, i10 - i20, false);
                                this.f17184j += iA;
                                this.f17185k -= iA;
                                i18 = i10;
                            }
                        } else {
                            byte[] bArr = this.f17176b.f18066a;
                            boolean z12 = false;
                            bArr[0] = 0;
                            bArr[1] = 0;
                            bArr[2] = 0;
                            int i21 = 4 - i19;
                            i10 = i18;
                            while (this.f17184j < i10) {
                                int i22 = this.f17185k;
                                if (i22 == 0) {
                                    bVar.b(this.f17176b.f18066a, i21, i19, z12);
                                    this.f17176b.e(z12 ? 1 : 0);
                                    this.f17185k = this.f17176b.m();
                                    this.f17175a.e(z12 ? 1 : 0);
                                    rVar.a(4, this.f17175a);
                                    this.f17184j += 4;
                                    i10 += i21;
                                } else {
                                    int iA2 = rVar.a(bVar, i22, z12);
                                    this.f17184j += iA2;
                                    this.f17185k -= iA2;
                                    z12 = false;
                                }
                            }
                        }
                        int i23 = i10;
                        v vVar3 = oVar3.f17171b;
                        rVar.a(vVar3.f17226e[i16], vVar3.f17227f[i16], i23, 0, null);
                        oVar3.f17173d++;
                        this.f17184j = 0;
                        this.f17185k = 0;
                        return 0;
                    }
                    oVar.f17242a = j14;
                    return 1;
                }
                long j16 = this.f17181g;
                int i24 = this.f17182h;
                long j17 = j16 - ((long) i24);
                long j18 = bVar.f16673c + j17;
                com.fyber.inneractive.sdk.player.exoplayer2.util.n nVar2 = this.f17183i;
                if (nVar2 != null) {
                    bVar.b(nVar2.f18066a, i24, (int) j17, false);
                    if (this.f17180f == c.f17025b) {
                        com.fyber.inneractive.sdk.player.exoplayer2.util.n nVar3 = this.f17183i;
                        nVar3.e(8);
                        if (nVar3.b() != f17174p) {
                            nVar3.e(nVar3.f18067b + 4);
                            while (nVar3.f18068c - nVar3.f18067b > 0) {
                                if (nVar3.b() == f17174p) {
                                    z11 = true;
                                    break;
                                }
                            }
                            z11 = false;
                            this.f17189o = z11;
                        } else {
                            z11 = true;
                            this.f17189o = z11;
                        }
                    } else if (!this.f17178d.isEmpty()) {
                        ((a) this.f17178d.peek()).Q0.add(new b(this.f17180f, this.f17183i));
                    }
                } else if (j17 < PlaybackStateCompat.ACTION_SET_REPEAT_MODE) {
                    bVar.a((int) j17);
                } else {
                    oVar.f17242a = j18;
                    z10 = true;
                    c(j18);
                    if (z10 && this.f17179e != 2) {
                        return 1;
                    }
                }
                z10 = false;
                c(j18);
                if (z10) {
                    continue;
                }
            }
        }
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.extractor.q
    public final long a(long j10) {
        int i10;
        long j11 = Long.MAX_VALUE;
        for (o oVar : this.f17187m) {
            v vVar = oVar.f17171b;
            int iA = z.a(vVar.f17226e, j10, false);
            while (true) {
                i10 = -1;
                if (iA < 0) {
                    iA = -1;
                    break;
                }
                if ((vVar.f17227f[iA] & 1) != 0) {
                    break;
                }
                iA--;
            }
            if (iA != -1) {
                i10 = iA;
                break;
            }
            iA = z.a(vVar.f17226e, j10, true, false);
            while (iA < vVar.f17226e.length) {
                if ((vVar.f17227f[iA] & 1) != 0) {
                    i10 = iA;
                    break;
                }
                iA++;
            }
            long j12 = vVar.f17223b[i10];
            if (j12 < j11) {
                j11 = j12;
            }
        }
        return j11;
    }
}
