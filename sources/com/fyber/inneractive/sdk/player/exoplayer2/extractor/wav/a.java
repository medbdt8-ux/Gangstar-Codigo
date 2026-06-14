package com.fyber.inneractive.sdk.player.exoplayer2.extractor.wav;

import android.util.Log;
import com.fyber.inneractive.sdk.player.exoplayer2.extractor.i;
import com.fyber.inneractive.sdk.player.exoplayer2.extractor.j;
import com.fyber.inneractive.sdk.player.exoplayer2.extractor.o;
import com.fyber.inneractive.sdk.player.exoplayer2.extractor.q;
import com.fyber.inneractive.sdk.player.exoplayer2.extractor.r;
import com.fyber.inneractive.sdk.player.exoplayer2.util.n;
import com.fyber.inneractive.sdk.player.exoplayer2.util.z;
import java.io.EOFException;

/* JADX INFO: loaded from: classes5.dex */
public final class a implements i, q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public j f17559a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public r f17560b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public b f17561c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f17562d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f17563e;

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.extractor.q
    public final boolean a() {
        return true;
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.extractor.q
    public final long c() {
        b bVar = this.f17561c;
        return ((bVar.f17571h / ((long) bVar.f17567d)) * 1000000) / ((long) bVar.f17565b);
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.extractor.i
    public final boolean a(com.fyber.inneractive.sdk.player.exoplayer2.extractor.b bVar) {
        return d.a(bVar) != null;
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.extractor.i
    public final void a(j jVar) {
        this.f17559a = jVar;
        this.f17560b = jVar.a(0, 1);
        this.f17561c = null;
        jVar.b();
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.extractor.i
    public final void a(long j10, long j11) {
        this.f17563e = 0;
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.extractor.i
    public final int a(com.fyber.inneractive.sdk.player.exoplayer2.extractor.b bVar, o oVar) throws InterruptedException, com.fyber.inneractive.sdk.player.exoplayer2.r, EOFException {
        if (this.f17561c == null) {
            b bVarA = d.a(bVar);
            this.f17561c = bVarA;
            if (bVarA != null) {
                int i10 = bVarA.f17565b;
                int i11 = bVarA.f17568e * i10;
                int i12 = bVarA.f17564a;
                this.f17560b.a(com.fyber.inneractive.sdk.player.exoplayer2.o.a(null, "audio/raw", i11 * i12, 32768, i12, i10, bVarA.f17569f, -1, -1, null, null, 0, null, null));
                this.f17562d = this.f17561c.f17567d;
            } else {
                throw new com.fyber.inneractive.sdk.player.exoplayer2.r("Unsupported or unrecognized wav header.");
            }
        }
        b bVar2 = this.f17561c;
        if (bVar2.f17570g == 0 || bVar2.f17571h == 0) {
            bVar.f16675e = 0;
            n nVar = new n(8);
            c cVarA = c.a(bVar, nVar);
            while (cVarA.f17572a != z.a("data")) {
                Log.w("WavHeaderReader", "Ignoring unknown WAV chunk: " + cVarA.f17572a);
                long j10 = cVarA.f17573b + 8;
                if (cVarA.f17572a == z.a("RIFF")) {
                    j10 = 12;
                }
                if (j10 <= 2147483647L) {
                    bVar.a((int) j10);
                    cVarA = c.a(bVar, nVar);
                } else {
                    throw new com.fyber.inneractive.sdk.player.exoplayer2.r("Chunk is too large (~2GB+) to skip; id: " + cVarA.f17572a);
                }
            }
            bVar.a(8);
            long j11 = bVar.f16673c;
            long j12 = cVarA.f17573b;
            bVar2.f17570g = j11;
            bVar2.f17571h = j12;
            this.f17559a.a(this);
        }
        int iA = this.f17560b.a(bVar, 32768 - this.f17563e, true);
        if (iA != -1) {
            this.f17563e += iA;
        }
        int i13 = this.f17563e;
        int i14 = this.f17562d;
        int i15 = i13 / i14;
        if (i15 > 0) {
            long j13 = ((bVar.f16673c - ((long) i13)) * 1000000) / ((long) this.f17561c.f17566c);
            int i16 = i15 * i14;
            int i17 = i13 - i16;
            this.f17563e = i17;
            this.f17560b.a(j13, 1, i16, i17, null);
        }
        return iA == -1 ? -1 : 0;
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.extractor.q
    public final long a(long j10) {
        b bVar = this.f17561c;
        long j11 = (j10 * ((long) bVar.f17566c)) / 1000000;
        long j12 = bVar.f17567d;
        return Math.min((j11 / j12) * j12, bVar.f17571h - j12) + bVar.f17570g;
    }
}
