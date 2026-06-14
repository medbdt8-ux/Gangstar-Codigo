package io.bidmachine.media3.extractor.flv;

import androidx.recyclerview.widget.ItemTouchHelper;
import e8.e;
import e8.f;
import e8.g;
import e8.i;
import e8.n;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.common.util.v;
import io.bidmachine.media3.extractor.flv.b;
import io.bidmachine.media3.extractor.h;
import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public final class b implements e {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final i f61679q = new i() { // from class: j8.a
        @Override // e8.i
        public final e[] createExtractors() {
            return b.d();
        }
    };

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private g f61685f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f61687h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f61688i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f61689j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f61690k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f61691l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private long f61692m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f61693n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private a f61694o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private d f61695p;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final v f61680a = new v(4);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final v f61681b = new v(9);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final v f61682c = new v(11);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final v f61683d = new v();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final c f61684e = new c();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f61686g = 1;

    private void b() {
        if (this.f61693n) {
            return;
        }
        this.f61685f.seekMap(new h.b(-9223372036854775807L));
        this.f61693n = true;
    }

    private long c() {
        if (this.f61687h) {
            return this.f61688i + this.f61692m;
        }
        if (this.f61684e.getDurationUs() == -9223372036854775807L) {
            return 0L;
        }
        return this.f61692m;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ e[] d() {
        return new e[]{new b()};
    }

    private v e(f fVar) throws IOException {
        if (this.f61691l > this.f61683d.capacity()) {
            v vVar = this.f61683d;
            vVar.reset(new byte[Math.max(vVar.capacity() * 2, this.f61691l)], 0);
        } else {
            this.f61683d.setPosition(0);
        }
        this.f61683d.setLimit(this.f61691l);
        fVar.readFully(this.f61683d.getData(), 0, this.f61691l);
        return this.f61683d;
    }

    private boolean f(f fVar) {
        if (!fVar.readFully(this.f61681b.getData(), 0, 9, true)) {
            return false;
        }
        this.f61681b.setPosition(0);
        this.f61681b.skipBytes(4);
        int unsignedByte = this.f61681b.readUnsignedByte();
        boolean z10 = (unsignedByte & 4) != 0;
        boolean z11 = (unsignedByte & 1) != 0;
        if (z10 && this.f61694o == null) {
            this.f61694o = new a(this.f61685f.track(8, 1));
        }
        if (z11 && this.f61695p == null) {
            this.f61695p = new d(this.f61685f.track(9, 2));
        }
        this.f61685f.endTracks();
        this.f61689j = this.f61681b.readInt() - 5;
        this.f61686g = 2;
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x008b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private boolean g(e8.f r10) throws java.io.IOException {
        /*
            r9 = this;
            long r0 = r9.c()
            int r2 = r9.f61690k
            r3 = 8
            r4 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r6 = 1
            if (r2 != r3) goto L23
            io.bidmachine.media3.extractor.flv.a r3 = r9.f61694o
            if (r3 == 0) goto L23
            r9.b()
            io.bidmachine.media3.extractor.flv.a r2 = r9.f61694o
            io.bidmachine.media3.common.util.v r10 = r9.e(r10)
            boolean r10 = r2.consume(r10, r0)
        L21:
            r0 = r6
            goto L75
        L23:
            r3 = 9
            if (r2 != r3) goto L39
            io.bidmachine.media3.extractor.flv.d r3 = r9.f61695p
            if (r3 == 0) goto L39
            r9.b()
            io.bidmachine.media3.extractor.flv.d r2 = r9.f61695p
            io.bidmachine.media3.common.util.v r10 = r9.e(r10)
            boolean r10 = r2.consume(r10, r0)
            goto L21
        L39:
            r3 = 18
            if (r2 != r3) goto L6e
            boolean r2 = r9.f61693n
            if (r2 != 0) goto L6e
            io.bidmachine.media3.extractor.flv.c r2 = r9.f61684e
            io.bidmachine.media3.common.util.v r10 = r9.e(r10)
            boolean r10 = r2.consume(r10, r0)
            io.bidmachine.media3.extractor.flv.c r0 = r9.f61684e
            long r0 = r0.getDurationUs()
            int r2 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r2 == 0) goto L21
            e8.g r2 = r9.f61685f
            io.bidmachine.media3.extractor.g r3 = new io.bidmachine.media3.extractor.g
            io.bidmachine.media3.extractor.flv.c r7 = r9.f61684e
            long[] r7 = r7.getKeyFrameTagPositions()
            io.bidmachine.media3.extractor.flv.c r8 = r9.f61684e
            long[] r8 = r8.getKeyFrameTimesUs()
            r3.<init>(r7, r8, r0)
            r2.seekMap(r3)
            r9.f61693n = r6
            goto L21
        L6e:
            int r0 = r9.f61691l
            r10.skipFully(r0)
            r10 = 0
            r0 = r10
        L75:
            boolean r1 = r9.f61687h
            if (r1 != 0) goto L8f
            if (r10 == 0) goto L8f
            r9.f61687h = r6
            io.bidmachine.media3.extractor.flv.c r10 = r9.f61684e
            long r1 = r10.getDurationUs()
            int r10 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
            if (r10 != 0) goto L8b
            long r1 = r9.f61692m
            long r1 = -r1
            goto L8d
        L8b:
            r1 = 0
        L8d:
            r9.f61688i = r1
        L8f:
            r10 = 4
            r9.f61689j = r10
            r10 = 2
            r9.f61686g = r10
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.bidmachine.media3.extractor.flv.b.g(e8.f):boolean");
    }

    private boolean h(f fVar) {
        if (!fVar.readFully(this.f61682c.getData(), 0, 11, true)) {
            return false;
        }
        this.f61682c.setPosition(0);
        this.f61690k = this.f61682c.readUnsignedByte();
        this.f61691l = this.f61682c.readUnsignedInt24();
        this.f61692m = this.f61682c.readUnsignedInt24();
        this.f61692m = (((long) (this.f61682c.readUnsignedByte() << 24)) | this.f61692m) * 1000;
        this.f61682c.skipBytes(3);
        this.f61686g = 4;
        return true;
    }

    private void i(f fVar) throws IOException {
        fVar.skipFully(this.f61689j);
        this.f61689j = 0;
        this.f61686g = 3;
    }

    @Override // e8.e
    public /* bridge */ /* synthetic */ List getSniffFailureDetails() {
        return super.getSniffFailureDetails();
    }

    @Override // e8.e
    public /* bridge */ /* synthetic */ e getUnderlyingImplementation() {
        return super.getUnderlyingImplementation();
    }

    @Override // e8.e
    public void init(g gVar) {
        this.f61685f = gVar;
    }

    @Override // e8.e
    public int read(f fVar, n nVar) throws IOException {
        Assertions.checkStateNotNull(this.f61685f);
        while (true) {
            int i10 = this.f61686g;
            if (i10 != 1) {
                if (i10 == 2) {
                    i(fVar);
                } else if (i10 != 3) {
                    if (i10 != 4) {
                        throw new IllegalStateException();
                    }
                    if (g(fVar)) {
                        return 0;
                    }
                } else if (!h(fVar)) {
                    return -1;
                }
            } else if (!f(fVar)) {
                return -1;
            }
        }
    }

    @Override // e8.e
    public void release() {
    }

    @Override // e8.e
    public void seek(long j10, long j11) {
        if (j10 == 0) {
            this.f61686g = 1;
            this.f61687h = false;
        } else {
            this.f61686g = 3;
        }
        this.f61689j = 0;
    }

    @Override // e8.e
    public boolean sniff(f fVar) throws IOException {
        fVar.peekFully(this.f61680a.getData(), 0, 3);
        this.f61680a.setPosition(0);
        if (this.f61680a.readUnsignedInt24() != 4607062) {
            return false;
        }
        fVar.peekFully(this.f61680a.getData(), 0, 2);
        this.f61680a.setPosition(0);
        if ((this.f61680a.readUnsignedShort() & ItemTouchHelper.Callback.DEFAULT_SWIPE_ANIMATION_DURATION) != 0) {
            return false;
        }
        fVar.peekFully(this.f61680a.getData(), 0, 4);
        this.f61680a.setPosition(0);
        int i10 = this.f61680a.readInt();
        fVar.resetPeekPosition();
        fVar.advancePeekPosition(i10);
        fVar.peekFully(this.f61680a.getData(), 0, 4);
        this.f61680a.setPosition(0);
        return this.f61680a.readInt() == 0;
    }
}
