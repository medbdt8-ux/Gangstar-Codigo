package com.google.android.exoplayer2.extractor.ogg;

import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.q;
import java.io.IOException;
import l2.h;
import l2.j;
import l2.n;

/* JADX INFO: loaded from: classes5.dex */
public class c implements l2.f {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final j f22454d = new j() { // from class: com.google.android.exoplayer2.extractor.ogg.b
        @Override // l2.j
        public final l2.f[] createExtractors() {
            return c.b();
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private h f22455a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private g f22456b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f22457c;

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ l2.f[] b() {
        return new l2.f[]{new c()};
    }

    private static q c(q qVar) {
        qVar.setPosition(0);
        return qVar;
    }

    private boolean d(l2.g gVar) throws IOException {
        e eVar = new e();
        if (eVar.populate(gVar, true) && (eVar.f22464b & 2) == 2) {
            int iMin = Math.min(eVar.f22471i, 8);
            q qVar = new q(iMin);
            gVar.peekFully(qVar.getData(), 0, iMin);
            if (FlacReader.verifyBitstreamType(c(qVar))) {
                this.f22456b = new FlacReader();
            } else if (VorbisReader.verifyBitstreamType(c(qVar))) {
                this.f22456b = new VorbisReader();
            } else if (OpusReader.verifyBitstreamType(c(qVar))) {
                this.f22456b = new OpusReader();
            }
            return true;
        }
        return false;
    }

    @Override // l2.f
    public void init(h hVar) {
        this.f22455a = hVar;
    }

    @Override // l2.f
    public int read(l2.g gVar, n nVar) throws IOException {
        Assertions.checkStateNotNull(this.f22455a);
        if (this.f22456b == null) {
            if (!d(gVar)) {
                throw ParserException.createForMalformedContainer("Failed to determine bitstream type", null);
            }
            gVar.resetPeekPosition();
        }
        if (!this.f22457c) {
            com.google.android.exoplayer2.extractor.h hVarTrack = this.f22455a.track(0, 1);
            this.f22455a.endTracks();
            this.f22456b.d(this.f22455a, hVarTrack);
            this.f22457c = true;
        }
        return this.f22456b.g(gVar, nVar);
    }

    @Override // l2.f
    public void release() {
    }

    @Override // l2.f
    public void seek(long j10, long j11) {
        g gVar = this.f22456b;
        if (gVar != null) {
            gVar.m(j10, j11);
        }
    }

    @Override // l2.f
    public boolean sniff(l2.g gVar) throws IOException {
        try {
            return d(gVar);
        } catch (ParserException unused) {
            return false;
        }
    }
}
