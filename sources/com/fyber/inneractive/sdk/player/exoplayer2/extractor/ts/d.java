package com.fyber.inneractive.sdk.player.exoplayer2.extractor.ts;

import android.util.Log;
import android.util.Pair;
import androidx.compose.material.MenuKt;
import com.google.android.material.internal.ViewUtils;
import java.util.Arrays;
import java.util.Collections;

/* JADX INFO: loaded from: classes5.dex */
public final class d implements h {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final byte[] f17359r = {73, 68, 51};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f17360a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f17363d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f17364e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public com.fyber.inneractive.sdk.player.exoplayer2.extractor.r f17365f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public com.fyber.inneractive.sdk.player.exoplayer2.extractor.r f17366g;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f17370k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f17371l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f17372m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f17373n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public long f17374o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public com.fyber.inneractive.sdk.player.exoplayer2.extractor.r f17375p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public long f17376q;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.fyber.inneractive.sdk.player.exoplayer2.util.m f17361b = new com.fyber.inneractive.sdk.player.exoplayer2.util.m(new byte[7]);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.fyber.inneractive.sdk.player.exoplayer2.util.n f17362c = new com.fyber.inneractive.sdk.player.exoplayer2.util.n(Arrays.copyOf(f17359r, 10));

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f17367h = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f17368i = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f17369j = 256;

    public d(boolean z10, String str) {
        this.f17360a = z10;
        this.f17363d = str;
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.extractor.ts.h
    public final void a(com.fyber.inneractive.sdk.player.exoplayer2.util.n nVar) {
        int i10 = 7;
        while (true) {
            int i11 = nVar.f18068c;
            int i12 = nVar.f18067b;
            int i13 = i11 - i12;
            if (i13 <= 0) {
                return;
            }
            int i14 = this.f17367h;
            if (i14 == 0) {
                byte[] bArr = nVar.f18066a;
                while (true) {
                    if (i12 >= i11) {
                        nVar.e(i12);
                        break;
                    }
                    int i15 = i12 + 1;
                    byte b10 = bArr[i12];
                    int i16 = b10 & 255;
                    int i17 = this.f17369j;
                    if (i17 != 512 || i16 < 240 || i16 == 255) {
                        int i18 = i17 | i16;
                        if (i18 == 329) {
                            this.f17369j = ViewUtils.EDGE_TO_EDGE_FLAGS;
                        } else if (i18 == 511) {
                            this.f17369j = 512;
                        } else if (i18 == 836) {
                            this.f17369j = 1024;
                        } else {
                            if (i18 == 1075) {
                                this.f17367h = 1;
                                this.f17368i = 3;
                                this.f17373n = 0;
                                this.f17362c.e(0);
                                nVar.e(i15);
                                break;
                            }
                            if (i17 != 256) {
                                this.f17369j = 256;
                            }
                        }
                        i12 = i15;
                    } else {
                        this.f17370k = (b10 & 1) == 0;
                        this.f17367h = 2;
                        this.f17368i = 0;
                        nVar.e(i15);
                    }
                }
                i10 = 7;
            } else if (i14 == 1) {
                byte[] bArr2 = this.f17362c.f18066a;
                int iMin = Math.min(i13, 10 - this.f17368i);
                nVar.a(bArr2, this.f17368i, iMin);
                int i19 = this.f17368i + iMin;
                this.f17368i = i19;
                if (i19 == 10) {
                    this.f17366g.a(10, this.f17362c);
                    this.f17362c.e(6);
                    com.fyber.inneractive.sdk.player.exoplayer2.extractor.r rVar = this.f17366g;
                    int i20 = this.f17362c.i() + 10;
                    this.f17367h = 3;
                    this.f17368i = 10;
                    this.f17375p = rVar;
                    this.f17376q = 0L;
                    this.f17373n = i20;
                }
            } else if (i14 == 2) {
                int i21 = this.f17370k ? i10 : 5;
                byte[] bArr3 = this.f17361b.f18062a;
                int iMin2 = Math.min(i13, i21 - this.f17368i);
                nVar.a(bArr3, this.f17368i, iMin2);
                int i22 = this.f17368i + iMin2;
                this.f17368i = i22;
                if (i22 == i21) {
                    this.f17361b.b(0);
                    if (this.f17371l) {
                        this.f17361b.c(10);
                    } else {
                        int iA = this.f17361b.a(2) + 1;
                        if (iA != 2) {
                            Log.w("AdtsReader", "Detected audio object type: " + iA + ", but assuming AAC LC.");
                            iA = 2;
                        }
                        int iA2 = this.f17361b.a(4);
                        this.f17361b.c(1);
                        byte[] bArr4 = {(byte) (((iA << 3) & 248) | ((iA2 >> 1) & i10)), (byte) (((iA2 << i10) & 128) | ((this.f17361b.a(3) << 3) & MenuKt.InTransitionDuration))};
                        Pair pairA = com.fyber.inneractive.sdk.player.exoplayer2.util.d.a(bArr4);
                        com.fyber.inneractive.sdk.player.exoplayer2.o oVarA = com.fyber.inneractive.sdk.player.exoplayer2.o.a(this.f17364e, "audio/mp4a-latm", -1, -1, ((Integer) pairA.second).intValue(), ((Integer) pairA.first).intValue(), Collections.singletonList(bArr4), null, this.f17363d);
                        this.f17372m = 1024000000 / ((long) oVarA.f17738s);
                        this.f17365f.a(oVarA);
                        this.f17371l = true;
                    }
                    this.f17361b.c(4);
                    int iA3 = this.f17361b.a(13);
                    int i23 = iA3 - 7;
                    if (this.f17370k) {
                        i23 = iA3 - 9;
                    }
                    com.fyber.inneractive.sdk.player.exoplayer2.extractor.r rVar2 = this.f17365f;
                    long j10 = this.f17372m;
                    this.f17367h = 3;
                    this.f17368i = 0;
                    this.f17375p = rVar2;
                    this.f17376q = j10;
                    this.f17373n = i23;
                }
            } else if (i14 == 3) {
                int iMin3 = Math.min(i13, this.f17373n - this.f17368i);
                this.f17375p.a(iMin3, nVar);
                int i24 = this.f17368i + iMin3;
                this.f17368i = i24;
                int i25 = this.f17373n;
                if (i24 == i25) {
                    this.f17375p.a(this.f17374o, 1, i25, 0, null);
                    this.f17374o += this.f17376q;
                    this.f17367h = 0;
                    this.f17368i = 0;
                    this.f17369j = 256;
                }
            }
        }
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.extractor.ts.h
    public final void b() {
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.extractor.ts.h
    public final void a(com.fyber.inneractive.sdk.player.exoplayer2.extractor.j jVar, e0 e0Var) {
        e0Var.a();
        e0Var.b();
        this.f17364e = e0Var.f17386e;
        e0Var.b();
        this.f17365f = jVar.a(e0Var.f17385d, 1);
        if (this.f17360a) {
            e0Var.a();
            e0Var.b();
            com.fyber.inneractive.sdk.player.exoplayer2.extractor.g gVarA = jVar.a(e0Var.f17385d, 4);
            this.f17366g = gVarA;
            e0Var.b();
            gVarA.a(com.fyber.inneractive.sdk.player.exoplayer2.o.a(e0Var.f17386e, "application/id3", (com.fyber.inneractive.sdk.player.exoplayer2.drm.d) null));
            return;
        }
        this.f17366g = new com.fyber.inneractive.sdk.player.exoplayer2.extractor.h();
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.extractor.ts.h
    public final void a(boolean z10, long j10) {
        this.f17374o = j10;
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.extractor.ts.h
    public final void a() {
        this.f17367h = 0;
        this.f17368i = 0;
        this.f17369j = 256;
    }
}
