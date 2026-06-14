package com.fyber.inneractive.sdk.player.exoplayer2.extractor.flv;

import android.util.Pair;
import com.fyber.inneractive.sdk.player.exoplayer2.extractor.r;
import com.fyber.inneractive.sdk.player.exoplayer2.o;
import com.fyber.inneractive.sdk.player.exoplayer2.util.n;
import java.util.Collections;

/* JADX INFO: loaded from: classes5.dex */
public final class a extends e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int[] f16700e = {5512, 11025, 22050, 44100};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f16701b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f16702c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f16703d;

    public a(r rVar) {
        super(rVar);
    }

    public final boolean a(n nVar) throws d {
        if (this.f16701b) {
            nVar.e(nVar.f18067b + 1);
        } else {
            int iJ = nVar.j();
            int i10 = (iJ >> 4) & 15;
            this.f16703d = i10;
            if (i10 == 2) {
                this.f16719a.a(o.a(null, "audio/mpeg", -1, -1, 1, f16700e[(iJ >> 2) & 3], null, null, null));
                this.f16702c = true;
            } else if (i10 == 7 || i10 == 8) {
                this.f16719a.a(o.a(null, i10 == 7 ? "audio/g711-alaw" : "audio/g711-mlaw", -1, -1, 1, 8000, (iJ & 1) == 1 ? 2 : 3, -1, -1, null, null, 0, null, null));
                this.f16702c = true;
            } else if (i10 != 10) {
                throw new d("Audio format not supported: " + this.f16703d);
            }
            this.f16701b = true;
        }
        return true;
    }

    public final void a(n nVar, long j10) {
        if (this.f16703d == 2) {
            int i10 = nVar.f18068c - nVar.f18067b;
            this.f16719a.a(i10, nVar);
            this.f16719a.a(j10, 1, i10, 0, null);
            return;
        }
        int iJ = nVar.j();
        if (iJ == 0 && !this.f16702c) {
            int i11 = nVar.f18068c - nVar.f18067b;
            byte[] bArr = new byte[i11];
            nVar.a(bArr, 0, i11);
            Pair pairA = com.fyber.inneractive.sdk.player.exoplayer2.util.d.a(bArr);
            this.f16719a.a(o.a(null, "audio/mp4a-latm", -1, -1, ((Integer) pairA.second).intValue(), ((Integer) pairA.first).intValue(), Collections.singletonList(bArr), null, null));
            this.f16702c = true;
            return;
        }
        if (this.f16703d != 10 || iJ == 1) {
            int i12 = nVar.f18068c - nVar.f18067b;
            this.f16719a.a(i12, nVar);
            this.f16719a.a(j10, 1, i12, 0, null);
        }
    }
}
