package io.odeeo.internal.r;

import io.odeeo.internal.i.h;
import io.odeeo.internal.i.v;
import io.odeeo.internal.r.d0;
import java.io.IOException;

/* JADX INFO: loaded from: classes10.dex */
public final class c implements io.odeeo.internal.i.h {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final io.odeeo.internal.i.l f74262d = new io.odeeo.internal.i.l() { // from class: wb.b
        @Override // io.odeeo.internal.i.l
        public final h[] createExtractors() {
            return io.odeeo.internal.r.c.a();
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f74263a = new d();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final io.odeeo.internal.s0.x f74264b = new io.odeeo.internal.s0.x(16384);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f74265c;

    public static /* synthetic */ io.odeeo.internal.i.h[] a() {
        return new io.odeeo.internal.i.h[]{new c()};
    }

    @Override // io.odeeo.internal.i.h
    public void init(io.odeeo.internal.i.j jVar) {
        this.f74263a.createTracks(jVar, new d0.d(0, 1));
        jVar.endTracks();
        jVar.seekMap(new v.b(-9223372036854775807L));
    }

    @Override // io.odeeo.internal.i.h
    public int read(io.odeeo.internal.i.i iVar, io.odeeo.internal.i.u uVar) throws IOException {
        int i10 = iVar.read(this.f74264b.getData(), 0, 16384);
        if (i10 == -1) {
            return -1;
        }
        this.f74264b.setPosition(0);
        this.f74264b.setLimit(i10);
        if (!this.f74265c) {
            this.f74263a.packetStarted(0L, 4);
            this.f74265c = true;
        }
        this.f74263a.consume(this.f74264b);
        return 0;
    }

    @Override // io.odeeo.internal.i.h
    public void release() {
    }

    @Override // io.odeeo.internal.i.h
    public void seek(long j10, long j11) {
        this.f74265c = false;
        this.f74263a.seek();
    }

    @Override // io.odeeo.internal.i.h
    public boolean sniff(io.odeeo.internal.i.i iVar) throws IOException {
        io.odeeo.internal.s0.x xVar = new io.odeeo.internal.s0.x(10);
        int i10 = 0;
        while (true) {
            iVar.peekFully(xVar.getData(), 0, 10);
            xVar.setPosition(0);
            if (xVar.readUnsignedInt24() != 4801587) {
                break;
            }
            xVar.skipBytes(3);
            int synchSafeInt = xVar.readSynchSafeInt();
            i10 += synchSafeInt + 10;
            iVar.advancePeekPosition(synchSafeInt);
        }
        iVar.resetPeekPosition();
        iVar.advancePeekPosition(i10);
        int i11 = 0;
        int i12 = i10;
        while (true) {
            iVar.peekFully(xVar.getData(), 0, 7);
            xVar.setPosition(0);
            int unsignedShort = xVar.readUnsignedShort();
            if (unsignedShort == 44096 || unsignedShort == 44097) {
                i11++;
                if (i11 >= 4) {
                    return true;
                }
                int ac4SyncframeSize = io.odeeo.internal.f.c.parseAc4SyncframeSize(xVar.getData(), unsignedShort);
                if (ac4SyncframeSize == -1) {
                    return false;
                }
                iVar.advancePeekPosition(ac4SyncframeSize - 7);
            } else {
                iVar.resetPeekPosition();
                i12++;
                if (i12 - i10 >= 8192) {
                    return false;
                }
                iVar.advancePeekPosition(i12);
                i11 = 0;
            }
        }
    }
}
