package io.odeeo.internal.f0;

import androidx.media3.common.MimeTypes;
import io.odeeo.internal.d.t;
import io.odeeo.internal.i.u;
import io.odeeo.internal.i.x;
import io.odeeo.internal.s0.g0;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes10.dex */
public class j implements io.odeeo.internal.i.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g f71922a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final t f71925d;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public io.odeeo.internal.i.j f71928g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public x f71929h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f71930i;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c f71923b = new c();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final io.odeeo.internal.s0.x f71924c = new io.odeeo.internal.s0.x();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final List<Long> f71926e = new ArrayList();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final List<io.odeeo.internal.s0.x> f71927f = new ArrayList();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f71931j = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f71932k = -9223372036854775807L;

    public j(g gVar, t tVar) {
        this.f71922a = gVar;
        this.f71925d = tVar.buildUpon().setSampleMimeType(MimeTypes.TEXT_EXOPLAYER_CUES).setCodecs(tVar.f71248l).build();
    }

    public final boolean a(io.odeeo.internal.i.i iVar) throws IOException {
        int iCapacity = this.f71924c.capacity();
        int i10 = this.f71930i;
        if (iCapacity == i10) {
            this.f71924c.ensureCapacity(i10 + 1024);
        }
        int i11 = iVar.read(this.f71924c.getData(), this.f71930i, this.f71924c.capacity() - this.f71930i);
        if (i11 != -1) {
            this.f71930i += i11;
        }
        long length = iVar.getLength();
        return (length != -1 && ((long) this.f71930i) == length) || i11 == -1;
    }

    public final boolean b(io.odeeo.internal.i.i iVar) throws IOException {
        return iVar.skip((iVar.getLength() > (-1L) ? 1 : (iVar.getLength() == (-1L) ? 0 : -1)) != 0 ? io.odeeo.internal.y0.d.checkedCast(iVar.getLength()) : 1024) == -1;
    }

    @Override // io.odeeo.internal.i.h
    public void init(io.odeeo.internal.i.j jVar) {
        io.odeeo.internal.s0.a.checkState(this.f71931j == 0);
        this.f71928g = jVar;
        this.f71929h = jVar.track(0, 3);
        this.f71928g.endTracks();
        this.f71928g.seekMap(new io.odeeo.internal.i.t(new long[]{0}, new long[]{0}, -9223372036854775807L));
        this.f71929h.format(this.f71925d);
        this.f71931j = 1;
    }

    @Override // io.odeeo.internal.i.h
    public int read(io.odeeo.internal.i.i iVar, u uVar) throws io.odeeo.internal.g.f, IOException {
        int i10 = this.f71931j;
        io.odeeo.internal.s0.a.checkState((i10 == 0 || i10 == 5) ? false : true);
        if (this.f71931j == 1) {
            this.f71924c.reset(iVar.getLength() != -1 ? io.odeeo.internal.y0.d.checkedCast(iVar.getLength()) : 1024);
            this.f71930i = 0;
            this.f71931j = 2;
        }
        if (this.f71931j == 2 && a(iVar)) {
            a();
            b();
            this.f71931j = 4;
        }
        if (this.f71931j == 3 && b(iVar)) {
            b();
            this.f71931j = 4;
        }
        return this.f71931j == 4 ? -1 : 0;
    }

    @Override // io.odeeo.internal.i.h
    public void release() {
        if (this.f71931j == 5) {
            return;
        }
        this.f71922a.release();
        this.f71931j = 5;
    }

    @Override // io.odeeo.internal.i.h
    public void seek(long j10, long j11) {
        int i10 = this.f71931j;
        io.odeeo.internal.s0.a.checkState((i10 == 0 || i10 == 5) ? false : true);
        this.f71932k = j11;
        if (this.f71931j == 2) {
            this.f71931j = 1;
        }
        if (this.f71931j == 4) {
            this.f71931j = 3;
        }
    }

    @Override // io.odeeo.internal.i.h
    public boolean sniff(io.odeeo.internal.i.i iVar) throws IOException {
        return true;
    }

    public final void b() {
        io.odeeo.internal.s0.a.checkStateNotNull(this.f71929h);
        io.odeeo.internal.s0.a.checkState(this.f71926e.size() == this.f71927f.size());
        long j10 = this.f71932k;
        for (int iBinarySearchFloor = j10 == -9223372036854775807L ? 0 : g0.binarySearchFloor((List<? extends Comparable<? super Long>>) this.f71926e, Long.valueOf(j10), true, true); iBinarySearchFloor < this.f71927f.size(); iBinarySearchFloor++) {
            io.odeeo.internal.s0.x xVar = this.f71927f.get(iBinarySearchFloor);
            xVar.setPosition(0);
            int length = xVar.getData().length;
            this.f71929h.sampleData(xVar, length);
            this.f71929h.sampleMetadata(this.f71926e.get(iBinarySearchFloor).longValue(), 1, length, 0, null);
        }
    }

    public final void a() throws io.odeeo.internal.g.f, IOException {
        try {
            k kVar = (k) this.f71922a.dequeueInputBuffer();
            while (kVar == null) {
                Thread.sleep(5L);
                kVar = (k) this.f71922a.dequeueInputBuffer();
            }
            kVar.ensureSpaceForWrite(this.f71930i);
            kVar.f72046c.put(this.f71924c.getData(), 0, this.f71930i);
            kVar.f72046c.limit(this.f71930i);
            this.f71922a.queueInputBuffer(kVar);
            l lVar = (l) this.f71922a.dequeueOutputBuffer();
            while (lVar == null) {
                Thread.sleep(5L);
                lVar = (l) this.f71922a.dequeueOutputBuffer();
            }
            for (int i10 = 0; i10 < lVar.getEventTimeCount(); i10++) {
                byte[] bArrEncode = this.f71923b.encode(lVar.getCues(lVar.getEventTime(i10)));
                this.f71926e.add(Long.valueOf(lVar.getEventTime(i10)));
                this.f71927f.add(new io.odeeo.internal.s0.x(bArrEncode));
            }
            lVar.release();
        } catch (h e10) {
            throw io.odeeo.internal.d.g0.createForMalformedContainer("SubtitleDecoder failed.", e10);
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
            throw new InterruptedIOException();
        }
    }
}
