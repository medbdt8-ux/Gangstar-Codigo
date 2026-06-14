package io.bidmachine.media3.extractor.ogg;

import e8.i;
import e8.n;
import io.bidmachine.media3.common.ParserException;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.common.util.v;
import io.bidmachine.media3.extractor.k;
import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public class c implements e8.e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final i f62131d = new i() { // from class: io.bidmachine.media3.extractor.ogg.b
        @Override // e8.i
        public final e8.e[] createExtractors() {
            return c.b();
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private e8.g f62132a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private g f62133b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f62134c;

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ e8.e[] b() {
        return new e8.e[]{new c()};
    }

    private static v c(v vVar) {
        vVar.setPosition(0);
        return vVar;
    }

    private boolean d(e8.f fVar) throws IOException {
        e eVar = new e();
        if (eVar.populate(fVar, true) && (eVar.f62141b & 2) == 2) {
            int iMin = Math.min(eVar.f62148i, 8);
            v vVar = new v(iMin);
            fVar.peekFully(vVar.getData(), 0, iMin);
            if (FlacReader.verifyBitstreamType(c(vVar))) {
                this.f62133b = new FlacReader();
            } else if (VorbisReader.verifyBitstreamType(c(vVar))) {
                this.f62133b = new VorbisReader();
            } else if (OpusReader.verifyBitstreamType(c(vVar))) {
                this.f62133b = new OpusReader();
            }
            return true;
        }
        return false;
    }

    @Override // e8.e
    public /* bridge */ /* synthetic */ List getSniffFailureDetails() {
        return super.getSniffFailureDetails();
    }

    @Override // e8.e
    public /* bridge */ /* synthetic */ e8.e getUnderlyingImplementation() {
        return super.getUnderlyingImplementation();
    }

    @Override // e8.e
    public void init(e8.g gVar) {
        this.f62132a = gVar;
    }

    @Override // e8.e
    public int read(e8.f fVar, n nVar) throws IOException {
        Assertions.checkStateNotNull(this.f62132a);
        if (this.f62133b == null) {
            if (!d(fVar)) {
                throw ParserException.createForMalformedContainer("Failed to determine bitstream type", null);
            }
            fVar.resetPeekPosition();
        }
        if (!this.f62134c) {
            k kVarTrack = this.f62132a.track(0, 1);
            this.f62132a.endTracks();
            this.f62133b.d(this.f62132a, kVarTrack);
            this.f62134c = true;
        }
        return this.f62133b.g(fVar, nVar);
    }

    @Override // e8.e
    public void release() {
    }

    @Override // e8.e
    public void seek(long j10, long j11) {
        g gVar = this.f62133b;
        if (gVar != null) {
            gVar.m(j10, j11);
        }
    }

    @Override // e8.e
    public boolean sniff(e8.f fVar) throws IOException {
        try {
            return d(fVar);
        } catch (ParserException unused) {
            return false;
        }
    }
}
