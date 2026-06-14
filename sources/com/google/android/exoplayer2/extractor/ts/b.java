package com.google.android.exoplayer2.extractor.ts;

import com.google.android.exoplayer2.audio.Ac3Util;
import com.google.android.exoplayer2.extractor.g;
import com.google.android.exoplayer2.extractor.ts.g0;
import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
public final class b implements l2.f {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final l2.j f22525d = new l2.j() { // from class: com.google.android.exoplayer2.extractor.ts.a
        @Override // l2.j
        public final l2.f[] createExtractors() {
            return b.b();
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f22526a = new c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.exoplayer2.util.q f22527b = new com.google.android.exoplayer2.util.q(2786);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f22528c;

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ l2.f[] b() {
        return new l2.f[]{new b()};
    }

    @Override // l2.f
    public void init(l2.h hVar) {
        this.f22526a.createTracks(hVar, new g0.d(0, 1));
        hVar.endTracks();
        hVar.seekMap(new g.b(-9223372036854775807L));
    }

    @Override // l2.f
    public int read(l2.g gVar, l2.n nVar) throws IOException {
        int i10 = gVar.read(this.f22527b.getData(), 0, 2786);
        if (i10 == -1) {
            return -1;
        }
        this.f22527b.setPosition(0);
        this.f22527b.setLimit(i10);
        if (!this.f22528c) {
            this.f22526a.packetStarted(0L, 4);
            this.f22528c = true;
        }
        this.f22526a.consume(this.f22527b);
        return 0;
    }

    @Override // l2.f
    public void release() {
    }

    @Override // l2.f
    public void seek(long j10, long j11) {
        this.f22528c = false;
        this.f22526a.seek();
    }

    @Override // l2.f
    public boolean sniff(l2.g gVar) throws IOException {
        com.google.android.exoplayer2.util.q qVar = new com.google.android.exoplayer2.util.q(10);
        int i10 = 0;
        while (true) {
            gVar.peekFully(qVar.getData(), 0, 10);
            qVar.setPosition(0);
            if (qVar.readUnsignedInt24() != 4801587) {
                break;
            }
            qVar.skipBytes(3);
            int synchSafeInt = qVar.readSynchSafeInt();
            i10 += synchSafeInt + 10;
            gVar.advancePeekPosition(synchSafeInt);
        }
        gVar.resetPeekPosition();
        gVar.advancePeekPosition(i10);
        int i11 = 0;
        int i12 = i10;
        while (true) {
            gVar.peekFully(qVar.getData(), 0, 6);
            qVar.setPosition(0);
            if (qVar.readUnsignedShort() != 2935) {
                gVar.resetPeekPosition();
                i12++;
                if (i12 - i10 >= 8192) {
                    return false;
                }
                gVar.advancePeekPosition(i12);
                i11 = 0;
            } else {
                i11++;
                if (i11 >= 4) {
                    return true;
                }
                int ac3SyncframeSize = Ac3Util.parseAc3SyncframeSize(qVar.getData());
                if (ac3SyncframeSize == -1) {
                    return false;
                }
                gVar.advancePeekPosition(ac3SyncframeSize - 6);
            }
        }
    }
}
