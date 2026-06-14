package io.bidmachine.media3.extractor.ts;

import io.bidmachine.media3.extractor.Ac3Util;
import io.bidmachine.media3.extractor.h;
import io.bidmachine.media3.extractor.ts.i0;
import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public final class b implements e8.e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final e8.i f62523d = new e8.i() { // from class: io.bidmachine.media3.extractor.ts.a
        @Override // e8.i
        public final e8.e[] createExtractors() {
            return b.b();
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f62524a = new c("audio/ac3");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final io.bidmachine.media3.common.util.v f62525b = new io.bidmachine.media3.common.util.v(2786);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f62526c;

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ e8.e[] b() {
        return new e8.e[]{new b()};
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
        this.f62524a.createTracks(gVar, new i0.d(0, 1));
        gVar.endTracks();
        gVar.seekMap(new h.b(-9223372036854775807L));
    }

    @Override // e8.e
    public int read(e8.f fVar, e8.n nVar) throws IOException {
        int i10 = fVar.read(this.f62525b.getData(), 0, 2786);
        if (i10 == -1) {
            return -1;
        }
        this.f62525b.setPosition(0);
        this.f62525b.setLimit(i10);
        if (!this.f62526c) {
            this.f62524a.packetStarted(0L, 4);
            this.f62526c = true;
        }
        this.f62524a.consume(this.f62525b);
        return 0;
    }

    @Override // e8.e
    public void release() {
    }

    @Override // e8.e
    public void seek(long j10, long j11) {
        this.f62526c = false;
        this.f62524a.seek();
    }

    @Override // e8.e
    public boolean sniff(e8.f fVar) throws IOException {
        io.bidmachine.media3.common.util.v vVar = new io.bidmachine.media3.common.util.v(10);
        int i10 = 0;
        while (true) {
            fVar.peekFully(vVar.getData(), 0, 10);
            vVar.setPosition(0);
            if (vVar.readUnsignedInt24() != 4801587) {
                break;
            }
            vVar.skipBytes(3);
            int synchSafeInt = vVar.readSynchSafeInt();
            i10 += synchSafeInt + 10;
            fVar.advancePeekPosition(synchSafeInt);
        }
        fVar.resetPeekPosition();
        fVar.advancePeekPosition(i10);
        int i11 = 0;
        int i12 = i10;
        while (true) {
            fVar.peekFully(vVar.getData(), 0, 6);
            vVar.setPosition(0);
            if (vVar.readUnsignedShort() != 2935) {
                fVar.resetPeekPosition();
                i12++;
                if (i12 - i10 >= 8192) {
                    return false;
                }
                fVar.advancePeekPosition(i12);
                i11 = 0;
            } else {
                i11++;
                if (i11 >= 4) {
                    return true;
                }
                int ac3SyncframeSize = Ac3Util.parseAc3SyncframeSize(vVar.getData());
                if (ac3SyncframeSize == -1) {
                    return false;
                }
                fVar.advancePeekPosition(ac3SyncframeSize - 6);
            }
        }
    }
}
