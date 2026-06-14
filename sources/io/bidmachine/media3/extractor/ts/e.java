package io.bidmachine.media3.extractor.ts;

import androidx.media3.common.MimeTypes;
import io.bidmachine.media3.extractor.Ac4Util;
import io.bidmachine.media3.extractor.h;
import io.bidmachine.media3.extractor.ts.i0;
import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public final class e implements e8.e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final e8.i f62552d = new e8.i() { // from class: io.bidmachine.media3.extractor.ts.d
        @Override // e8.i
        public final e8.e[] createExtractors() {
            return e.b();
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f f62553a = new f(MimeTypes.AUDIO_AC4);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final io.bidmachine.media3.common.util.v f62554b = new io.bidmachine.media3.common.util.v(16384);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f62555c;

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ e8.e[] b() {
        return new e8.e[]{new e()};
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
        this.f62553a.createTracks(gVar, new i0.d(0, 1));
        gVar.endTracks();
        gVar.seekMap(new h.b(-9223372036854775807L));
    }

    @Override // e8.e
    public int read(e8.f fVar, e8.n nVar) throws IOException {
        int i10 = fVar.read(this.f62554b.getData(), 0, 16384);
        if (i10 == -1) {
            return -1;
        }
        this.f62554b.setPosition(0);
        this.f62554b.setLimit(i10);
        if (!this.f62555c) {
            this.f62553a.packetStarted(0L, 4);
            this.f62555c = true;
        }
        this.f62553a.consume(this.f62554b);
        return 0;
    }

    @Override // e8.e
    public void release() {
    }

    @Override // e8.e
    public void seek(long j10, long j11) {
        this.f62555c = false;
        this.f62553a.seek();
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
            fVar.peekFully(vVar.getData(), 0, 7);
            vVar.setPosition(0);
            int unsignedShort = vVar.readUnsignedShort();
            if (unsignedShort == 44096 || unsignedShort == 44097) {
                i11++;
                if (i11 >= 4) {
                    return true;
                }
                int ac4SyncframeSize = Ac4Util.parseAc4SyncframeSize(vVar.getData(), unsignedShort);
                if (ac4SyncframeSize == -1) {
                    return false;
                }
                fVar.advancePeekPosition(ac4SyncframeSize - 7);
            } else {
                fVar.resetPeekPosition();
                i12++;
                if (i12 - i10 >= 8192) {
                    return false;
                }
                fVar.advancePeekPosition(i12);
                i11 = 0;
            }
        }
    }
}
