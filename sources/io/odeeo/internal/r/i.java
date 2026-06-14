package io.odeeo.internal.r;

import io.odeeo.internal.d.t;
import io.odeeo.internal.r.d0;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes10.dex */
public final class i implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List<d0.a> f74368a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final io.odeeo.internal.i.x[] f74369b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f74370c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f74371d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f74372e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f74373f = -9223372036854775807L;

    public i(List<d0.a> list) {
        this.f74368a = list;
        this.f74369b = new io.odeeo.internal.i.x[list.size()];
    }

    public final boolean a(io.odeeo.internal.s0.x xVar, int i10) {
        if (xVar.bytesLeft() == 0) {
            return false;
        }
        if (xVar.readUnsignedByte() != i10) {
            this.f74370c = false;
        }
        this.f74371d--;
        return this.f74370c;
    }

    @Override // io.odeeo.internal.r.j
    public void consume(io.odeeo.internal.s0.x xVar) {
        if (this.f74370c) {
            if (this.f74371d != 2 || a(xVar, 32)) {
                if (this.f74371d != 1 || a(xVar, 0)) {
                    int position = xVar.getPosition();
                    int iBytesLeft = xVar.bytesLeft();
                    for (io.odeeo.internal.i.x xVar2 : this.f74369b) {
                        xVar.setPosition(position);
                        xVar2.sampleData(xVar, iBytesLeft);
                    }
                    this.f74372e += iBytesLeft;
                }
            }
        }
    }

    @Override // io.odeeo.internal.r.j
    public void createTracks(io.odeeo.internal.i.j jVar, d0.d dVar) {
        for (int i10 = 0; i10 < this.f74369b.length; i10++) {
            d0.a aVar = this.f74368a.get(i10);
            dVar.generateNewId();
            io.odeeo.internal.i.x xVarTrack = jVar.track(dVar.getTrackId(), 3);
            xVarTrack.format(new t.b().setId(dVar.getFormatId()).setSampleMimeType("application/dvbsubs").setInitializationData(Collections.singletonList(aVar.f74308c)).setLanguage(aVar.f74306a).build());
            this.f74369b[i10] = xVarTrack;
        }
    }

    @Override // io.odeeo.internal.r.j
    public void packetFinished() {
        if (this.f74370c) {
            if (this.f74373f != -9223372036854775807L) {
                for (io.odeeo.internal.i.x xVar : this.f74369b) {
                    xVar.sampleMetadata(this.f74373f, 1, this.f74372e, 0, null);
                }
            }
            this.f74370c = false;
        }
    }

    @Override // io.odeeo.internal.r.j
    public void packetStarted(long j10, int i10) {
        if ((i10 & 4) == 0) {
            return;
        }
        this.f74370c = true;
        if (j10 != -9223372036854775807L) {
            this.f74373f = j10;
        }
        this.f74372e = 0;
        this.f74371d = 2;
    }

    @Override // io.odeeo.internal.r.j
    public void seek() {
        this.f74370c = false;
        this.f74373f = -9223372036854775807L;
    }
}
