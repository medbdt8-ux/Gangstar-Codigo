package com.google.android.exoplayer2.extractor.flv;

import androidx.recyclerview.widget.ItemTouchHelper;
import com.google.android.exoplayer2.extractor.flv.b;
import com.google.android.exoplayer2.extractor.g;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.q;
import java.io.IOException;
import l2.f;
import l2.h;
import l2.j;
import l2.n;

/* JADX INFO: loaded from: classes5.dex */
public final class b implements f {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final j f22070q = new j() { // from class: o2.a
        @Override // l2.j
        public final f[] createExtractors() {
            return b.d();
        }
    };

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private h f22076f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f22078h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f22079i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f22080j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f22081k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f22082l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private long f22083m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f22084n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private a f22085o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private d f22086p;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final q f22071a = new q(4);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final q f22072b = new q(9);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final q f22073c = new q(11);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final q f22074d = new q();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final c f22075e = new c();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f22077g = 1;

    private void b() {
        if (this.f22084n) {
            return;
        }
        this.f22076f.seekMap(new g.b(-9223372036854775807L));
        this.f22084n = true;
    }

    private long c() {
        if (this.f22078h) {
            return this.f22079i + this.f22083m;
        }
        if (this.f22075e.getDurationUs() == -9223372036854775807L) {
            return 0L;
        }
        return this.f22083m;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ f[] d() {
        return new f[]{new b()};
    }

    private q e(l2.g gVar) throws IOException {
        if (this.f22082l > this.f22074d.capacity()) {
            q qVar = this.f22074d;
            qVar.reset(new byte[Math.max(qVar.capacity() * 2, this.f22082l)], 0);
        } else {
            this.f22074d.setPosition(0);
        }
        this.f22074d.setLimit(this.f22082l);
        gVar.readFully(this.f22074d.getData(), 0, this.f22082l);
        return this.f22074d;
    }

    private boolean f(l2.g gVar) {
        if (!gVar.readFully(this.f22072b.getData(), 0, 9, true)) {
            return false;
        }
        this.f22072b.setPosition(0);
        this.f22072b.skipBytes(4);
        int unsignedByte = this.f22072b.readUnsignedByte();
        boolean z10 = (unsignedByte & 4) != 0;
        boolean z11 = (unsignedByte & 1) != 0;
        if (z10 && this.f22085o == null) {
            this.f22085o = new a(this.f22076f.track(8, 1));
        }
        if (z11 && this.f22086p == null) {
            this.f22086p = new d(this.f22076f.track(9, 2));
        }
        this.f22076f.endTracks();
        this.f22080j = this.f22072b.readInt() - 5;
        this.f22077g = 2;
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x008b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private boolean g(l2.g r10) throws java.io.IOException {
        /*
            r9 = this;
            long r0 = r9.c()
            int r2 = r9.f22081k
            r3 = 8
            r4 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r6 = 1
            if (r2 != r3) goto L23
            com.google.android.exoplayer2.extractor.flv.a r3 = r9.f22085o
            if (r3 == 0) goto L23
            r9.b()
            com.google.android.exoplayer2.extractor.flv.a r2 = r9.f22085o
            com.google.android.exoplayer2.util.q r10 = r9.e(r10)
            boolean r10 = r2.consume(r10, r0)
        L21:
            r0 = r6
            goto L75
        L23:
            r3 = 9
            if (r2 != r3) goto L39
            com.google.android.exoplayer2.extractor.flv.d r3 = r9.f22086p
            if (r3 == 0) goto L39
            r9.b()
            com.google.android.exoplayer2.extractor.flv.d r2 = r9.f22086p
            com.google.android.exoplayer2.util.q r10 = r9.e(r10)
            boolean r10 = r2.consume(r10, r0)
            goto L21
        L39:
            r3 = 18
            if (r2 != r3) goto L6e
            boolean r2 = r9.f22084n
            if (r2 != 0) goto L6e
            com.google.android.exoplayer2.extractor.flv.c r2 = r9.f22075e
            com.google.android.exoplayer2.util.q r10 = r9.e(r10)
            boolean r10 = r2.consume(r10, r0)
            com.google.android.exoplayer2.extractor.flv.c r0 = r9.f22075e
            long r0 = r0.getDurationUs()
            int r2 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r2 == 0) goto L21
            l2.h r2 = r9.f22076f
            com.google.android.exoplayer2.extractor.f r3 = new com.google.android.exoplayer2.extractor.f
            com.google.android.exoplayer2.extractor.flv.c r7 = r9.f22075e
            long[] r7 = r7.getKeyFrameTagPositions()
            com.google.android.exoplayer2.extractor.flv.c r8 = r9.f22075e
            long[] r8 = r8.getKeyFrameTimesUs()
            r3.<init>(r7, r8, r0)
            r2.seekMap(r3)
            r9.f22084n = r6
            goto L21
        L6e:
            int r0 = r9.f22082l
            r10.skipFully(r0)
            r10 = 0
            r0 = r10
        L75:
            boolean r1 = r9.f22078h
            if (r1 != 0) goto L8f
            if (r10 == 0) goto L8f
            r9.f22078h = r6
            com.google.android.exoplayer2.extractor.flv.c r10 = r9.f22075e
            long r1 = r10.getDurationUs()
            int r10 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
            if (r10 != 0) goto L8b
            long r1 = r9.f22083m
            long r1 = -r1
            goto L8d
        L8b:
            r1 = 0
        L8d:
            r9.f22079i = r1
        L8f:
            r10 = 4
            r9.f22080j = r10
            r10 = 2
            r9.f22077g = r10
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.extractor.flv.b.g(l2.g):boolean");
    }

    private boolean h(l2.g gVar) {
        if (!gVar.readFully(this.f22073c.getData(), 0, 11, true)) {
            return false;
        }
        this.f22073c.setPosition(0);
        this.f22081k = this.f22073c.readUnsignedByte();
        this.f22082l = this.f22073c.readUnsignedInt24();
        this.f22083m = this.f22073c.readUnsignedInt24();
        this.f22083m = (((long) (this.f22073c.readUnsignedByte() << 24)) | this.f22083m) * 1000;
        this.f22073c.skipBytes(3);
        this.f22077g = 4;
        return true;
    }

    private void i(l2.g gVar) throws IOException {
        gVar.skipFully(this.f22080j);
        this.f22080j = 0;
        this.f22077g = 3;
    }

    @Override // l2.f
    public void init(h hVar) {
        this.f22076f = hVar;
    }

    @Override // l2.f
    public int read(l2.g gVar, n nVar) throws IOException {
        Assertions.checkStateNotNull(this.f22076f);
        while (true) {
            int i10 = this.f22077g;
            if (i10 != 1) {
                if (i10 == 2) {
                    i(gVar);
                } else if (i10 != 3) {
                    if (i10 != 4) {
                        throw new IllegalStateException();
                    }
                    if (g(gVar)) {
                        return 0;
                    }
                } else if (!h(gVar)) {
                    return -1;
                }
            } else if (!f(gVar)) {
                return -1;
            }
        }
    }

    @Override // l2.f
    public void release() {
    }

    @Override // l2.f
    public void seek(long j10, long j11) {
        if (j10 == 0) {
            this.f22077g = 1;
            this.f22078h = false;
        } else {
            this.f22077g = 3;
        }
        this.f22080j = 0;
    }

    @Override // l2.f
    public boolean sniff(l2.g gVar) throws IOException {
        gVar.peekFully(this.f22071a.getData(), 0, 3);
        this.f22071a.setPosition(0);
        if (this.f22071a.readUnsignedInt24() != 4607062) {
            return false;
        }
        gVar.peekFully(this.f22071a.getData(), 0, 2);
        this.f22071a.setPosition(0);
        if ((this.f22071a.readUnsignedShort() & ItemTouchHelper.Callback.DEFAULT_SWIPE_ANIMATION_DURATION) != 0) {
            return false;
        }
        gVar.peekFully(this.f22071a.getData(), 0, 4);
        this.f22071a.setPosition(0);
        int i10 = this.f22071a.readInt();
        gVar.resetPeekPosition();
        gVar.advancePeekPosition(i10);
        gVar.peekFully(this.f22071a.getData(), 0, 4);
        this.f22071a.setPosition(0);
        return this.f22071a.readInt() == 0;
    }
}
