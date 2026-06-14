package io.bidmachine.media3.extractor.ts;

import io.bidmachine.media3.common.Format;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.common.util.Log;
import io.bidmachine.media3.extractor.ts.i0;

/* JADX INFO: loaded from: classes9.dex */
public final class q implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f62769a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private io.bidmachine.media3.extractor.k f62771c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f62772d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f62774f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f62775g;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final io.bidmachine.media3.common.util.v f62770b = new io.bidmachine.media3.common.util.v(10);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f62773e = -9223372036854775807L;

    public q(String str) {
        this.f62769a = str;
    }

    @Override // io.bidmachine.media3.extractor.ts.l
    public void consume(io.bidmachine.media3.common.util.v vVar) {
        Assertions.checkStateNotNull(this.f62771c);
        if (this.f62772d) {
            int iBytesLeft = vVar.bytesLeft();
            int i10 = this.f62775g;
            if (i10 < 10) {
                int iMin = Math.min(iBytesLeft, 10 - i10);
                System.arraycopy(vVar.getData(), vVar.getPosition(), this.f62770b.getData(), this.f62775g, iMin);
                if (this.f62775g + iMin == 10) {
                    this.f62770b.setPosition(0);
                    if (73 != this.f62770b.readUnsignedByte() || 68 != this.f62770b.readUnsignedByte() || 51 != this.f62770b.readUnsignedByte()) {
                        Log.w("Id3Reader", "Discarding invalid ID3 tag");
                        this.f62772d = false;
                        return;
                    } else {
                        this.f62770b.skipBytes(3);
                        this.f62774f = this.f62770b.readSynchSafeInt() + 10;
                    }
                }
            }
            int iMin2 = Math.min(iBytesLeft, this.f62774f - this.f62775g);
            this.f62771c.sampleData(vVar, iMin2);
            this.f62775g += iMin2;
        }
    }

    @Override // io.bidmachine.media3.extractor.ts.l
    public void createTracks(e8.g gVar, i0.d dVar) {
        dVar.generateNewId();
        io.bidmachine.media3.extractor.k kVarTrack = gVar.track(dVar.getTrackId(), 5);
        this.f62771c = kVarTrack;
        kVarTrack.format(new Format.b().setId(dVar.getFormatId()).setContainerMimeType(this.f62769a).setSampleMimeType("application/id3").build());
    }

    @Override // io.bidmachine.media3.extractor.ts.l
    public void packetFinished(boolean z10) {
        int i10;
        Assertions.checkStateNotNull(this.f62771c);
        if (this.f62772d && (i10 = this.f62774f) != 0 && this.f62775g == i10) {
            Assertions.checkState(this.f62773e != -9223372036854775807L);
            this.f62771c.sampleMetadata(this.f62773e, 1, this.f62774f, 0, null);
            this.f62772d = false;
        }
    }

    @Override // io.bidmachine.media3.extractor.ts.l
    public void packetStarted(long j10, int i10) {
        if ((i10 & 4) == 0) {
            return;
        }
        this.f62772d = true;
        this.f62773e = j10;
        this.f62774f = 0;
        this.f62775g = 0;
    }

    @Override // io.bidmachine.media3.extractor.ts.l
    public void seek() {
        this.f62772d = false;
        this.f62773e = -9223372036854775807L;
    }
}
