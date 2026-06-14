package com.fyber.inneractive.sdk.player.exoplayer2.extractor.flv;

import com.fyber.inneractive.sdk.player.exoplayer2.extractor.r;
import com.fyber.inneractive.sdk.player.exoplayer2.m;
import com.fyber.inneractive.sdk.player.exoplayer2.o;
import com.fyber.inneractive.sdk.player.exoplayer2.util.l;
import com.fyber.inneractive.sdk.player.exoplayer2.util.n;

/* JADX INFO: loaded from: classes5.dex */
public final class f extends e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final n f16720b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final n f16721c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f16722d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f16723e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f16724f;

    public f(r rVar) {
        super(rVar);
        this.f16720b = new n(l.f18058a);
        this.f16721c = new n(4);
    }

    public final boolean a(n nVar) throws d {
        int iJ = nVar.j();
        int i10 = (iJ >> 4) & 15;
        int i11 = iJ & 15;
        if (i11 != 7) {
            throw new d(m.a("Video format not supported: ", i11));
        }
        this.f16724f = i10;
        return i10 != 5;
    }

    public final void a(n nVar, long j10) throws com.fyber.inneractive.sdk.player.exoplayer2.r {
        int iJ = nVar.j();
        long jL = (((long) nVar.l()) * 1000) + j10;
        if (iJ == 0 && !this.f16723e) {
            byte[] bArr = new byte[nVar.f18068c - nVar.f18067b];
            n nVar2 = new n(bArr);
            nVar.a(bArr, 0, nVar.f18068c - nVar.f18067b);
            com.fyber.inneractive.sdk.player.exoplayer2.video.a aVarA = com.fyber.inneractive.sdk.player.exoplayer2.video.a.a(nVar2);
            this.f16722d = aVarA.f18125b;
            this.f16719a.a(o.a(null, "video/avc", -1, aVarA.f18126c, aVarA.f18127d, aVarA.f18124a, -1, aVarA.f18128e, null, -1, null, null));
            this.f16723e = true;
            return;
        }
        if (iJ == 1 && this.f16723e) {
            byte[] bArr2 = this.f16721c.f18066a;
            bArr2[0] = 0;
            bArr2[1] = 0;
            bArr2[2] = 0;
            int i10 = 4 - this.f16722d;
            int i11 = 0;
            while (nVar.f18068c - nVar.f18067b > 0) {
                nVar.a(this.f16721c.f18066a, i10, this.f16722d);
                this.f16721c.e(0);
                int iM = this.f16721c.m();
                this.f16720b.e(0);
                this.f16719a.a(4, this.f16720b);
                this.f16719a.a(iM, nVar);
                i11 = i11 + 4 + iM;
            }
            this.f16719a.a(jL, this.f16724f == 1 ? 1 : 0, i11, 0, null);
        }
    }
}
