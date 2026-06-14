package com.fyber.inneractive.sdk.player.exoplayer2.extractor.ogg;

import java.io.EOFException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes5.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g f17264a = new g();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.fyber.inneractive.sdk.player.exoplayer2.util.n f17265b = new com.fyber.inneractive.sdk.player.exoplayer2.util.n(0, new byte[65025]);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f17266c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f17267d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f17268e;

    public final boolean a(com.fyber.inneractive.sdk.player.exoplayer2.extractor.b bVar) throws InterruptedException, EOFException {
        int i10;
        int i11;
        int i12;
        if (this.f17268e) {
            this.f17268e = false;
            com.fyber.inneractive.sdk.player.exoplayer2.util.n nVar = this.f17265b;
            nVar.f18067b = 0;
            nVar.f18068c = 0;
        }
        while (true) {
            if (this.f17268e) {
                return true;
            }
            if (this.f17266c < 0) {
                if (!this.f17264a.a(bVar, true)) {
                    return false;
                }
                g gVar = this.f17264a;
                int i13 = gVar.f17273d;
                if ((gVar.f17270a & 1) == 1 && this.f17265b.f18068c == 0) {
                    this.f17267d = 0;
                    int i14 = 0;
                    do {
                        int i15 = this.f17267d;
                        g gVar2 = this.f17264a;
                        if (i15 >= gVar2.f17272c) {
                            break;
                        }
                        int[] iArr = gVar2.f17275f;
                        this.f17267d = i15 + 1;
                        i12 = iArr[i15];
                        i14 += i12;
                    } while (i12 == 255);
                    i13 += i14;
                    i11 = this.f17267d;
                } else {
                    i11 = 0;
                }
                bVar.a(i13);
                this.f17266c = i11;
            }
            int i16 = this.f17266c;
            this.f17267d = 0;
            int i17 = 0;
            do {
                int i18 = this.f17267d;
                int i19 = i16 + i18;
                g gVar3 = this.f17264a;
                if (i19 >= gVar3.f17272c) {
                    break;
                }
                int[] iArr2 = gVar3.f17275f;
                this.f17267d = i18 + 1;
                i10 = iArr2[i19];
                i17 += i10;
            } while (i10 == 255);
            int i20 = this.f17266c + this.f17267d;
            if (i17 > 0) {
                int iA = this.f17265b.a();
                com.fyber.inneractive.sdk.player.exoplayer2.util.n nVar2 = this.f17265b;
                int i21 = nVar2.f18068c + i17;
                if (iA < i21) {
                    nVar2.f18066a = Arrays.copyOf(nVar2.f18066a, i21);
                }
                com.fyber.inneractive.sdk.player.exoplayer2.util.n nVar3 = this.f17265b;
                bVar.b(nVar3.f18066a, nVar3.f18068c, i17, false);
                com.fyber.inneractive.sdk.player.exoplayer2.util.n nVar4 = this.f17265b;
                nVar4.d(nVar4.f18068c + i17);
                this.f17268e = this.f17264a.f17275f[i20 + (-1)] != 255;
            }
            if (i20 == this.f17264a.f17272c) {
                i20 = -1;
            }
            this.f17266c = i20;
        }
    }

    public final void a() {
        com.fyber.inneractive.sdk.player.exoplayer2.util.n nVar = this.f17265b;
        byte[] bArr = nVar.f18066a;
        if (bArr.length == 65025) {
            return;
        }
        nVar.f18066a = Arrays.copyOf(bArr, Math.max(65025, nVar.f18068c));
    }
}
