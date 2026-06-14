package io.odeeo.internal.r;

import io.odeeo.internal.d.t;
import io.odeeo.internal.r.d0;

/* JADX INFO: loaded from: classes10.dex */
public final class o implements j {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public io.odeeo.internal.i.x f74499b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f74500c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f74502e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f74503f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final io.odeeo.internal.s0.x f74498a = new io.odeeo.internal.s0.x(10);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f74501d = -9223372036854775807L;

    @Override // io.odeeo.internal.r.j
    public void consume(io.odeeo.internal.s0.x xVar) {
        io.odeeo.internal.s0.a.checkStateNotNull(this.f74499b);
        if (this.f74500c) {
            int iBytesLeft = xVar.bytesLeft();
            int i10 = this.f74503f;
            if (i10 < 10) {
                int iMin = Math.min(iBytesLeft, 10 - i10);
                System.arraycopy(xVar.getData(), xVar.getPosition(), this.f74498a.getData(), this.f74503f, iMin);
                if (this.f74503f + iMin == 10) {
                    this.f74498a.setPosition(0);
                    if (73 != this.f74498a.readUnsignedByte() || 68 != this.f74498a.readUnsignedByte() || 51 != this.f74498a.readUnsignedByte()) {
                        io.odeeo.internal.s0.p.w("Id3Reader", "Discarding invalid ID3 tag");
                        this.f74500c = false;
                        return;
                    } else {
                        this.f74498a.skipBytes(3);
                        this.f74502e = this.f74498a.readSynchSafeInt() + 10;
                    }
                }
            }
            int iMin2 = Math.min(iBytesLeft, this.f74502e - this.f74503f);
            this.f74499b.sampleData(xVar, iMin2);
            this.f74503f += iMin2;
        }
    }

    @Override // io.odeeo.internal.r.j
    public void createTracks(io.odeeo.internal.i.j jVar, d0.d dVar) {
        dVar.generateNewId();
        io.odeeo.internal.i.x xVarTrack = jVar.track(dVar.getTrackId(), 5);
        this.f74499b = xVarTrack;
        xVarTrack.format(new t.b().setId(dVar.getFormatId()).setSampleMimeType("application/id3").build());
    }

    @Override // io.odeeo.internal.r.j
    public void packetFinished() {
        int i10;
        io.odeeo.internal.s0.a.checkStateNotNull(this.f74499b);
        if (this.f74500c && (i10 = this.f74502e) != 0 && this.f74503f == i10) {
            long j10 = this.f74501d;
            if (j10 != -9223372036854775807L) {
                this.f74499b.sampleMetadata(j10, 1, i10, 0, null);
            }
            this.f74500c = false;
        }
    }

    @Override // io.odeeo.internal.r.j
    public void packetStarted(long j10, int i10) {
        if ((i10 & 4) == 0) {
            return;
        }
        this.f74500c = true;
        if (j10 != -9223372036854775807L) {
            this.f74501d = j10;
        }
        this.f74502e = 0;
        this.f74503f = 0;
    }

    @Override // io.odeeo.internal.r.j
    public void seek() {
        this.f74500c = false;
        this.f74501d = -9223372036854775807L;
    }
}
