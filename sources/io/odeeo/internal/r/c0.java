package io.odeeo.internal.r;

import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import androidx.annotation.Nullable;
import androidx.media3.extractor.ts.TsExtractor;
import io.odeeo.internal.i.h;
import io.odeeo.internal.i.v;
import io.odeeo.internal.r.c0;
import io.odeeo.internal.r.d0;
import io.odeeo.internal.s0.g0;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes10.dex */
public final class c0 implements io.odeeo.internal.i.h {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final io.odeeo.internal.i.l f74266t = new io.odeeo.internal.i.l() { // from class: wb.c
        @Override // io.odeeo.internal.i.l
        public final h[] createExtractors() {
            return c0.b();
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f74267a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f74268b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List<io.odeeo.internal.s0.e0> f74269c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final io.odeeo.internal.s0.x f74270d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final SparseIntArray f74271e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final d0.c f74272f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final SparseArray<d0> f74273g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final SparseBooleanArray f74274h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final SparseBooleanArray f74275i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final b0 f74276j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public a0 f74277k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public io.odeeo.internal.i.j f74278l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f74279m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f74280n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f74281o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f74282p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Nullable
    public d0 f74283q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f74284r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f74285s;

    public class a implements x {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final io.odeeo.internal.s0.w f74286a = new io.odeeo.internal.s0.w(new byte[4]);

        public a() {
        }

        @Override // io.odeeo.internal.r.x
        public void consume(io.odeeo.internal.s0.x xVar) {
            if (xVar.readUnsignedByte() == 0 && (xVar.readUnsignedByte() & 128) != 0) {
                xVar.skipBytes(6);
                int iBytesLeft = xVar.bytesLeft() / 4;
                for (int i10 = 0; i10 < iBytesLeft; i10++) {
                    xVar.readBytes(this.f74286a, 4);
                    int bits = this.f74286a.readBits(16);
                    this.f74286a.skipBits(3);
                    if (bits == 0) {
                        this.f74286a.skipBits(13);
                    } else {
                        int bits2 = this.f74286a.readBits(13);
                        if (c0.this.f74273g.get(bits2) == null) {
                            c0.this.f74273g.put(bits2, new y(c0.this.new b(bits2)));
                            c0.d(c0.this);
                        }
                    }
                }
                if (c0.this.f74267a != 2) {
                    c0.this.f74273g.remove(0);
                }
            }
        }

        @Override // io.odeeo.internal.r.x
        public void init(io.odeeo.internal.s0.e0 e0Var, io.odeeo.internal.i.j jVar, d0.d dVar) {
        }
    }

    public class b implements x {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final io.odeeo.internal.s0.w f74288a = new io.odeeo.internal.s0.w(new byte[5]);

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final SparseArray<d0> f74289b = new SparseArray<>();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final SparseIntArray f74290c = new SparseIntArray();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f74291d;

        public b(int i10) {
            this.f74291d = i10;
        }

        /* JADX WARN: Removed duplicated region for block: B:24:0x004d  */
        /* JADX WARN: Removed duplicated region for block: B:27:0x0054  */
        /* JADX WARN: Removed duplicated region for block: B:32:0x0063  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final io.odeeo.internal.r.d0.b a(io.odeeo.internal.s0.x r12, int r13) {
            /*
                Method dump skipped, instruction units count: 202
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: io.odeeo.internal.r.c0.b.a(io.odeeo.internal.s0.x, int):io.odeeo.internal.r.d0$b");
        }

        @Override // io.odeeo.internal.r.x
        public void consume(io.odeeo.internal.s0.x xVar) {
            io.odeeo.internal.s0.e0 e0Var;
            if (xVar.readUnsignedByte() != 2) {
                return;
            }
            if (c0.this.f74267a == 1 || c0.this.f74267a == 2 || c0.this.f74279m == 1) {
                e0Var = (io.odeeo.internal.s0.e0) c0.this.f74269c.get(0);
            } else {
                e0Var = new io.odeeo.internal.s0.e0(((io.odeeo.internal.s0.e0) c0.this.f74269c.get(0)).getFirstSampleTimestampUs());
                c0.this.f74269c.add(e0Var);
            }
            if ((xVar.readUnsignedByte() & 128) == 0) {
                return;
            }
            xVar.skipBytes(1);
            int unsignedShort = xVar.readUnsignedShort();
            int i10 = 3;
            xVar.skipBytes(3);
            xVar.readBytes(this.f74288a, 2);
            this.f74288a.skipBits(3);
            int i11 = 13;
            c0.this.f74285s = this.f74288a.readBits(13);
            xVar.readBytes(this.f74288a, 2);
            int i12 = 4;
            this.f74288a.skipBits(4);
            xVar.skipBytes(this.f74288a.readBits(12));
            if (c0.this.f74267a == 2 && c0.this.f74283q == null) {
                d0.b bVar = new d0.b(21, null, null, g0.f74886f);
                c0 c0Var = c0.this;
                c0Var.f74283q = c0Var.f74272f.createPayloadReader(21, bVar);
                if (c0.this.f74283q != null) {
                    c0.this.f74283q.init(e0Var, c0.this.f74278l, new d0.d(unsignedShort, 21, 8192));
                }
            }
            this.f74289b.clear();
            this.f74290c.clear();
            int iBytesLeft = xVar.bytesLeft();
            while (iBytesLeft > 0) {
                xVar.readBytes(this.f74288a, 5);
                int bits = this.f74288a.readBits(8);
                this.f74288a.skipBits(i10);
                int bits2 = this.f74288a.readBits(i11);
                this.f74288a.skipBits(i12);
                int bits3 = this.f74288a.readBits(12);
                d0.b bVarA = a(xVar, bits3);
                if (bits == 6 || bits == 5) {
                    bits = bVarA.f74309a;
                }
                iBytesLeft -= bits3 + 5;
                int i13 = c0.this.f74267a == 2 ? bits : bits2;
                if (!c0.this.f74274h.get(i13)) {
                    d0 d0VarCreatePayloadReader = (c0.this.f74267a == 2 && bits == 21) ? c0.this.f74283q : c0.this.f74272f.createPayloadReader(bits, bVarA);
                    if (c0.this.f74267a != 2 || bits2 < this.f74290c.get(i13, 8192)) {
                        this.f74290c.put(i13, bits2);
                        this.f74289b.put(i13, d0VarCreatePayloadReader);
                    }
                }
                i10 = 3;
                i12 = 4;
                i11 = 13;
            }
            int size = this.f74290c.size();
            for (int i14 = 0; i14 < size; i14++) {
                int iKeyAt = this.f74290c.keyAt(i14);
                int iValueAt = this.f74290c.valueAt(i14);
                c0.this.f74274h.put(iKeyAt, true);
                c0.this.f74275i.put(iValueAt, true);
                d0 d0VarValueAt = this.f74289b.valueAt(i14);
                if (d0VarValueAt != null) {
                    if (d0VarValueAt != c0.this.f74283q) {
                        d0VarValueAt.init(e0Var, c0.this.f74278l, new d0.d(unsignedShort, iKeyAt, 8192));
                    }
                    c0.this.f74273g.put(iValueAt, d0VarValueAt);
                }
            }
            if (c0.this.f74267a == 2) {
                if (c0.this.f74280n) {
                    return;
                }
                c0.this.f74278l.endTracks();
                c0.this.f74279m = 0;
                c0.this.f74280n = true;
                return;
            }
            c0.this.f74273g.remove(this.f74291d);
            c0 c0Var2 = c0.this;
            c0Var2.f74279m = c0Var2.f74267a == 1 ? 0 : c0.this.f74279m - 1;
            if (c0.this.f74279m == 0) {
                c0.this.f74278l.endTracks();
                c0.this.f74280n = true;
            }
        }

        @Override // io.odeeo.internal.r.x
        public void init(io.odeeo.internal.s0.e0 e0Var, io.odeeo.internal.i.j jVar, d0.d dVar) {
        }
    }

    public c0() {
        this(0);
    }

    public static /* synthetic */ int d(c0 c0Var) {
        int i10 = c0Var.f74279m;
        c0Var.f74279m = i10 + 1;
        return i10;
    }

    @Override // io.odeeo.internal.i.h
    public void init(io.odeeo.internal.i.j jVar) {
        this.f74278l = jVar;
    }

    @Override // io.odeeo.internal.i.h
    public int read(io.odeeo.internal.i.i iVar, io.odeeo.internal.i.u uVar) throws IOException {
        long length = iVar.getLength();
        if (this.f74280n) {
            if (length != -1 && this.f74267a != 2 && !this.f74276j.isDurationReadFinished()) {
                return this.f74276j.readDuration(iVar, uVar, this.f74285s);
            }
            a(length);
            if (this.f74282p) {
                this.f74282p = false;
                seek(0L, 0L);
                if (iVar.getPosition() != 0) {
                    uVar.f72565a = 0L;
                    return 1;
                }
            }
            a0 a0Var = this.f74277k;
            if (a0Var != null && a0Var.isSeeking()) {
                return this.f74277k.handlePendingSeek(iVar, uVar);
            }
        }
        if (!a(iVar)) {
            return -1;
        }
        int iA = a();
        int iLimit = this.f74270d.limit();
        if (iA > iLimit) {
            return 0;
        }
        int i10 = this.f74270d.readInt();
        if ((8388608 & i10) != 0) {
            this.f74270d.setPosition(iA);
            return 0;
        }
        int i11 = (4194304 & i10) != 0 ? 1 : 0;
        int i12 = (2096896 & i10) >> 8;
        boolean z10 = (i10 & 32) != 0;
        d0 d0Var = (i10 & 16) != 0 ? this.f74273g.get(i12) : null;
        if (d0Var == null) {
            this.f74270d.setPosition(iA);
            return 0;
        }
        if (this.f74267a != 2) {
            int i13 = i10 & 15;
            int i14 = this.f74271e.get(i12, i13 - 1);
            this.f74271e.put(i12, i13);
            if (i14 == i13) {
                this.f74270d.setPosition(iA);
                return 0;
            }
            if (i13 != ((i14 + 1) & 15)) {
                d0Var.seek();
            }
        }
        if (z10) {
            int unsignedByte = this.f74270d.readUnsignedByte();
            i11 |= (this.f74270d.readUnsignedByte() & 64) != 0 ? 2 : 0;
            this.f74270d.skipBytes(unsignedByte - 1);
        }
        boolean z11 = this.f74280n;
        if (a(i12)) {
            this.f74270d.setLimit(iA);
            d0Var.consume(this.f74270d, i11);
            this.f74270d.setLimit(iLimit);
        }
        if (this.f74267a != 2 && !z11 && this.f74280n && length != -1) {
            this.f74282p = true;
        }
        this.f74270d.setPosition(iA);
        return 0;
    }

    @Override // io.odeeo.internal.i.h
    public void release() {
    }

    @Override // io.odeeo.internal.i.h
    public void seek(long j10, long j11) {
        a0 a0Var;
        io.odeeo.internal.s0.a.checkState(this.f74267a != 2);
        int size = this.f74269c.size();
        for (int i10 = 0; i10 < size; i10++) {
            io.odeeo.internal.s0.e0 e0Var = this.f74269c.get(i10);
            boolean z10 = e0Var.getTimestampOffsetUs() == -9223372036854775807L;
            if (!z10) {
                long firstSampleTimestampUs = e0Var.getFirstSampleTimestampUs();
                z10 = (firstSampleTimestampUs == -9223372036854775807L || firstSampleTimestampUs == 0 || firstSampleTimestampUs == j11) ? false : true;
            }
            if (z10) {
                e0Var.reset(j11);
            }
        }
        if (j11 != 0 && (a0Var = this.f74277k) != null) {
            a0Var.setSeekTargetUs(j11);
        }
        this.f74270d.reset(0);
        this.f74271e.clear();
        for (int i11 = 0; i11 < this.f74273g.size(); i11++) {
            this.f74273g.valueAt(i11).seek();
        }
        this.f74284r = 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001e, code lost:
    
        r1 = r1 + 1;
     */
    @Override // io.odeeo.internal.i.h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean sniff(io.odeeo.internal.i.i r7) throws java.io.IOException {
        /*
            r6 = this;
            io.odeeo.internal.s0.x r0 = r6.f74270d
            byte[] r0 = r0.getData()
            r1 = 940(0x3ac, float:1.317E-42)
            r2 = 0
            r7.peekFully(r0, r2, r1)
            r1 = r2
        Ld:
            r3 = 188(0xbc, float:2.63E-43)
            if (r1 >= r3) goto L29
            r3 = r2
        L12:
            r4 = 5
            if (r3 >= r4) goto L24
            int r4 = r3 * 188
            int r4 = r4 + r1
            r4 = r0[r4]
            r5 = 71
            if (r4 == r5) goto L21
            int r1 = r1 + 1
            goto Ld
        L21:
            int r3 = r3 + 1
            goto L12
        L24:
            r7.skipFully(r1)
            r7 = 1
            return r7
        L29:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: io.odeeo.internal.r.c0.sniff(io.odeeo.internal.i.i):boolean");
    }

    public c0(int i10) {
        this(1, i10, TsExtractor.DEFAULT_TIMESTAMP_SEARCH_BYTES);
    }

    public final void c() {
        this.f74274h.clear();
        this.f74273g.clear();
        SparseArray<d0> sparseArrayCreateInitialPayloadReaders = this.f74272f.createInitialPayloadReaders();
        int size = sparseArrayCreateInitialPayloadReaders.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.f74273g.put(sparseArrayCreateInitialPayloadReaders.keyAt(i10), sparseArrayCreateInitialPayloadReaders.valueAt(i10));
        }
        this.f74273g.put(0, new y(new a()));
        this.f74283q = null;
    }

    public c0(int i10, int i11, int i12) {
        this(i10, new io.odeeo.internal.s0.e0(0L), new g(i11), i12);
    }

    public static /* synthetic */ io.odeeo.internal.i.h[] b() {
        return new io.odeeo.internal.i.h[]{new c0()};
    }

    public c0(int i10, io.odeeo.internal.s0.e0 e0Var, d0.c cVar) {
        this(i10, e0Var, cVar, TsExtractor.DEFAULT_TIMESTAMP_SEARCH_BYTES);
    }

    public c0(int i10, io.odeeo.internal.s0.e0 e0Var, d0.c cVar, int i11) {
        this.f74272f = (d0.c) io.odeeo.internal.s0.a.checkNotNull(cVar);
        this.f74268b = i11;
        this.f74267a = i10;
        if (i10 != 1 && i10 != 2) {
            ArrayList arrayList = new ArrayList();
            this.f74269c = arrayList;
            arrayList.add(e0Var);
        } else {
            this.f74269c = Collections.singletonList(e0Var);
        }
        this.f74270d = new io.odeeo.internal.s0.x(new byte[9400], 0);
        this.f74274h = new SparseBooleanArray();
        this.f74275i = new SparseBooleanArray();
        this.f74273g = new SparseArray<>();
        this.f74271e = new SparseIntArray();
        this.f74276j = new b0(i11);
        this.f74278l = io.odeeo.internal.i.j.f72536d;
        this.f74285s = -1;
        c();
    }

    public final void a(long j10) {
        if (this.f74281o) {
            return;
        }
        this.f74281o = true;
        if (this.f74276j.getDurationUs() != -9223372036854775807L) {
            a0 a0Var = new a0(this.f74276j.getPcrTimestampAdjuster(), this.f74276j.getDurationUs(), j10, this.f74285s, this.f74268b);
            this.f74277k = a0Var;
            this.f74278l.seekMap(a0Var.getSeekMap());
            return;
        }
        this.f74278l.seekMap(new v.b(this.f74276j.getDurationUs()));
    }

    public final boolean a(io.odeeo.internal.i.i iVar) throws IOException {
        byte[] data = this.f74270d.getData();
        if (9400 - this.f74270d.getPosition() < 188) {
            int iBytesLeft = this.f74270d.bytesLeft();
            if (iBytesLeft > 0) {
                System.arraycopy(data, this.f74270d.getPosition(), data, 0, iBytesLeft);
            }
            this.f74270d.reset(data, iBytesLeft);
        }
        while (this.f74270d.bytesLeft() < 188) {
            int iLimit = this.f74270d.limit();
            int i10 = iVar.read(data, iLimit, 9400 - iLimit);
            if (i10 == -1) {
                return false;
            }
            this.f74270d.setLimit(iLimit + i10);
        }
        return true;
    }

    public final int a() throws io.odeeo.internal.d.g0 {
        int position = this.f74270d.getPosition();
        int iLimit = this.f74270d.limit();
        int iFindSyncBytePosition = e0.findSyncBytePosition(this.f74270d.getData(), position, iLimit);
        this.f74270d.setPosition(iFindSyncBytePosition);
        int i10 = iFindSyncBytePosition + TsExtractor.TS_PACKET_SIZE;
        if (i10 > iLimit) {
            int i11 = this.f74284r + (iFindSyncBytePosition - position);
            this.f74284r = i11;
            if (this.f74267a == 2 && i11 > 376) {
                throw io.odeeo.internal.d.g0.createForMalformedContainer("Cannot find sync byte. Most likely not a Transport Stream.", null);
            }
        } else {
            this.f74284r = 0;
        }
        return i10;
    }

    public final boolean a(int i10) {
        return this.f74267a == 2 || this.f74280n || !this.f74275i.get(i10, false);
    }
}
