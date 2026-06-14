package com.google.android.exoplayer2.extractor.ts;

import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import androidx.media3.extractor.ts.TsExtractor;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.extractor.g;
import com.google.android.exoplayer2.extractor.ts.g0;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.TimestampAdjuster;
import com.google.android.exoplayer2.util.Util;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final class f0 implements l2.f {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final l2.j f22573t = new l2.j() { // from class: com.google.android.exoplayer2.extractor.ts.e0
        @Override // l2.j
        public final l2.f[] createExtractors() {
            return f0.s();
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f22574a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f22575b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List f22576c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.android.exoplayer2.util.q f22577d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final SparseIntArray f22578e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final g0.c f22579f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final SparseArray f22580g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final SparseBooleanArray f22581h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final SparseBooleanArray f22582i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final d0 f22583j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private c0 f22584k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private l2.h f22585l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f22586m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f22587n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f22588o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f22589p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private g0 f22590q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f22591r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f22592s;

    public f0() {
        this(0);
    }

    static /* synthetic */ int g(f0 f0Var) {
        int i10 = f0Var.f22586m;
        f0Var.f22586m = i10 + 1;
        return i10;
    }

    private boolean q(l2.g gVar) throws IOException {
        byte[] data = this.f22577d.getData();
        if (9400 - this.f22577d.getPosition() < 188) {
            int iBytesLeft = this.f22577d.bytesLeft();
            if (iBytesLeft > 0) {
                System.arraycopy(data, this.f22577d.getPosition(), data, 0, iBytesLeft);
            }
            this.f22577d.reset(data, iBytesLeft);
        }
        while (this.f22577d.bytesLeft() < 188) {
            int iLimit = this.f22577d.limit();
            int i10 = gVar.read(data, iLimit, 9400 - iLimit);
            if (i10 == -1) {
                return false;
            }
            this.f22577d.setLimit(iLimit + i10);
        }
        return true;
    }

    private int r() throws ParserException {
        int position = this.f22577d.getPosition();
        int iLimit = this.f22577d.limit();
        int iFindSyncBytePosition = TsUtil.findSyncBytePosition(this.f22577d.getData(), position, iLimit);
        this.f22577d.setPosition(iFindSyncBytePosition);
        int i10 = iFindSyncBytePosition + TsExtractor.TS_PACKET_SIZE;
        if (i10 > iLimit) {
            int i11 = this.f22591r + (iFindSyncBytePosition - position);
            this.f22591r = i11;
            if (this.f22574a == 2 && i11 > 376) {
                throw ParserException.createForMalformedContainer("Cannot find sync byte. Most likely not a Transport Stream.", null);
            }
        } else {
            this.f22591r = 0;
        }
        return i10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ l2.f[] s() {
        return new l2.f[]{new f0()};
    }

    private void t(long j10) {
        if (this.f22588o) {
            return;
        }
        this.f22588o = true;
        if (this.f22583j.getDurationUs() == -9223372036854775807L) {
            this.f22585l.seekMap(new g.b(this.f22583j.getDurationUs()));
            return;
        }
        c0 c0Var = new c0(this.f22583j.getPcrTimestampAdjuster(), this.f22583j.getDurationUs(), j10, this.f22592s, this.f22575b);
        this.f22584k = c0Var;
        this.f22585l.seekMap(c0Var.getSeekMap());
    }

    private void u() {
        this.f22581h.clear();
        this.f22580g.clear();
        SparseArray<g0> sparseArrayCreateInitialPayloadReaders = this.f22579f.createInitialPayloadReaders();
        int size = sparseArrayCreateInitialPayloadReaders.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.f22580g.put(sparseArrayCreateInitialPayloadReaders.keyAt(i10), sparseArrayCreateInitialPayloadReaders.valueAt(i10));
        }
        this.f22580g.put(0, new a0(new a()));
        this.f22590q = null;
    }

    private boolean v(int i10) {
        return this.f22574a == 2 || this.f22587n || !this.f22582i.get(i10, false);
    }

    @Override // l2.f
    public void init(l2.h hVar) {
        this.f22585l = hVar;
    }

    @Override // l2.f
    public int read(l2.g gVar, l2.n nVar) throws IOException {
        long length = gVar.getLength();
        if (this.f22587n) {
            if (length != -1 && this.f22574a != 2 && !this.f22583j.isDurationReadFinished()) {
                return this.f22583j.readDuration(gVar, nVar, this.f22592s);
            }
            t(length);
            if (this.f22589p) {
                this.f22589p = false;
                seek(0L, 0L);
                if (gVar.getPosition() != 0) {
                    nVar.f79715a = 0L;
                    return 1;
                }
            }
            c0 c0Var = this.f22584k;
            if (c0Var != null && c0Var.isSeeking()) {
                return this.f22584k.handlePendingSeek(gVar, nVar);
            }
        }
        if (!q(gVar)) {
            return -1;
        }
        int iR = r();
        int iLimit = this.f22577d.limit();
        if (iR > iLimit) {
            return 0;
        }
        int i10 = this.f22577d.readInt();
        if ((8388608 & i10) != 0) {
            this.f22577d.setPosition(iR);
            return 0;
        }
        int i11 = (4194304 & i10) != 0 ? 1 : 0;
        int i12 = (2096896 & i10) >> 8;
        boolean z10 = (i10 & 32) != 0;
        g0 g0Var = (i10 & 16) != 0 ? (g0) this.f22580g.get(i12) : null;
        if (g0Var == null) {
            this.f22577d.setPosition(iR);
            return 0;
        }
        if (this.f22574a != 2) {
            int i13 = i10 & 15;
            int i14 = this.f22578e.get(i12, i13 - 1);
            this.f22578e.put(i12, i13);
            if (i14 == i13) {
                this.f22577d.setPosition(iR);
                return 0;
            }
            if (i13 != ((i14 + 1) & 15)) {
                g0Var.seek();
            }
        }
        if (z10) {
            int unsignedByte = this.f22577d.readUnsignedByte();
            i11 |= (this.f22577d.readUnsignedByte() & 64) != 0 ? 2 : 0;
            this.f22577d.skipBytes(unsignedByte - 1);
        }
        boolean z11 = this.f22587n;
        if (v(i12)) {
            this.f22577d.setLimit(iR);
            g0Var.consume(this.f22577d, i11);
            this.f22577d.setLimit(iLimit);
        }
        if (this.f22574a != 2 && !z11 && this.f22587n && length != -1) {
            this.f22589p = true;
        }
        this.f22577d.setPosition(iR);
        return 0;
    }

    @Override // l2.f
    public void release() {
    }

    @Override // l2.f
    public void seek(long j10, long j11) {
        c0 c0Var;
        Assertions.checkState(this.f22574a != 2);
        int size = this.f22576c.size();
        for (int i10 = 0; i10 < size; i10++) {
            TimestampAdjuster timestampAdjuster = (TimestampAdjuster) this.f22576c.get(i10);
            boolean z10 = timestampAdjuster.getTimestampOffsetUs() == -9223372036854775807L;
            if (!z10) {
                long firstSampleTimestampUs = timestampAdjuster.getFirstSampleTimestampUs();
                z10 = (firstSampleTimestampUs == -9223372036854775807L || firstSampleTimestampUs == 0 || firstSampleTimestampUs == j11) ? false : true;
            }
            if (z10) {
                timestampAdjuster.reset(j11);
            }
        }
        if (j11 != 0 && (c0Var = this.f22584k) != null) {
            c0Var.setSeekTargetUs(j11);
        }
        this.f22577d.reset(0);
        this.f22578e.clear();
        for (int i11 = 0; i11 < this.f22580g.size(); i11++) {
            ((g0) this.f22580g.valueAt(i11)).seek();
        }
        this.f22591r = 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001e, code lost:
    
        r1 = r1 + 1;
     */
    @Override // l2.f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean sniff(l2.g r7) throws java.io.IOException {
        /*
            r6 = this;
            com.google.android.exoplayer2.util.q r0 = r6.f22577d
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.extractor.ts.f0.sniff(l2.g):boolean");
    }

    public f0(int i10) {
        this(1, i10, TsExtractor.DEFAULT_TIMESTAMP_SEARCH_BYTES);
    }

    public f0(int i10, int i11, int i12) {
        this(i10, new TimestampAdjuster(0L), new i(i11), i12);
    }

    public f0(int i10, TimestampAdjuster timestampAdjuster, g0.c cVar) {
        this(i10, timestampAdjuster, cVar, TsExtractor.DEFAULT_TIMESTAMP_SEARCH_BYTES);
    }

    public f0(int i10, TimestampAdjuster timestampAdjuster, g0.c cVar, int i11) {
        this.f22579f = (g0.c) Assertions.checkNotNull(cVar);
        this.f22575b = i11;
        this.f22574a = i10;
        if (i10 != 1 && i10 != 2) {
            ArrayList arrayList = new ArrayList();
            this.f22576c = arrayList;
            arrayList.add(timestampAdjuster);
        } else {
            this.f22576c = Collections.singletonList(timestampAdjuster);
        }
        this.f22577d = new com.google.android.exoplayer2.util.q(new byte[9400], 0);
        this.f22581h = new SparseBooleanArray();
        this.f22582i = new SparseBooleanArray();
        this.f22580g = new SparseArray();
        this.f22578e = new SparseIntArray();
        this.f22583j = new d0(i11);
        this.f22585l = l2.h.S8;
        this.f22592s = -1;
        u();
    }

    private class a implements z {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final com.google.android.exoplayer2.util.p f22593a = new com.google.android.exoplayer2.util.p(new byte[4]);

        public a() {
        }

        @Override // com.google.android.exoplayer2.extractor.ts.z
        public void consume(com.google.android.exoplayer2.util.q qVar) {
            if (qVar.readUnsignedByte() == 0 && (qVar.readUnsignedByte() & 128) != 0) {
                qVar.skipBytes(6);
                int iBytesLeft = qVar.bytesLeft() / 4;
                for (int i10 = 0; i10 < iBytesLeft; i10++) {
                    qVar.readBytes(this.f22593a, 4);
                    int bits = this.f22593a.readBits(16);
                    this.f22593a.skipBits(3);
                    if (bits == 0) {
                        this.f22593a.skipBits(13);
                    } else {
                        int bits2 = this.f22593a.readBits(13);
                        if (f0.this.f22580g.get(bits2) == null) {
                            f0.this.f22580g.put(bits2, new a0(f0.this.new b(bits2)));
                            f0.g(f0.this);
                        }
                    }
                }
                if (f0.this.f22574a != 2) {
                    f0.this.f22580g.remove(0);
                }
            }
        }

        @Override // com.google.android.exoplayer2.extractor.ts.z
        public void init(TimestampAdjuster timestampAdjuster, l2.h hVar, g0.d dVar) {
        }
    }

    private class b implements z {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final com.google.android.exoplayer2.util.p f22595a = new com.google.android.exoplayer2.util.p(new byte[5]);

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final SparseArray f22596b = new SparseArray();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final SparseIntArray f22597c = new SparseIntArray();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int f22598d;

        public b(int i10) {
            this.f22598d = i10;
        }

        /* JADX WARN: Removed duplicated region for block: B:18:0x0043  */
        /* JADX WARN: Removed duplicated region for block: B:24:0x0055  */
        /* JADX WARN: Removed duplicated region for block: B:27:0x005b  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        private com.google.android.exoplayer2.extractor.ts.g0.b a(com.google.android.exoplayer2.util.q r13, int r14) {
            /*
                Method dump skipped, instruction units count: 206
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.extractor.ts.f0.b.a(com.google.android.exoplayer2.util.q, int):com.google.android.exoplayer2.extractor.ts.g0$b");
        }

        @Override // com.google.android.exoplayer2.extractor.ts.z
        public void consume(com.google.android.exoplayer2.util.q qVar) {
            TimestampAdjuster timestampAdjuster;
            if (qVar.readUnsignedByte() != 2) {
                return;
            }
            if (f0.this.f22574a == 1 || f0.this.f22574a == 2 || f0.this.f22586m == 1) {
                timestampAdjuster = (TimestampAdjuster) f0.this.f22576c.get(0);
            } else {
                timestampAdjuster = new TimestampAdjuster(((TimestampAdjuster) f0.this.f22576c.get(0)).getFirstSampleTimestampUs());
                f0.this.f22576c.add(timestampAdjuster);
            }
            if ((qVar.readUnsignedByte() & 128) == 0) {
                return;
            }
            qVar.skipBytes(1);
            int unsignedShort = qVar.readUnsignedShort();
            int i10 = 3;
            qVar.skipBytes(3);
            qVar.readBytes(this.f22595a, 2);
            this.f22595a.skipBits(3);
            int i11 = 13;
            f0.this.f22592s = this.f22595a.readBits(13);
            qVar.readBytes(this.f22595a, 2);
            int i12 = 4;
            this.f22595a.skipBits(4);
            qVar.skipBytes(this.f22595a.readBits(12));
            if (f0.this.f22574a == 2 && f0.this.f22590q == null) {
                g0.b bVar = new g0.b(21, null, null, Util.f25292f);
                f0 f0Var = f0.this;
                f0Var.f22590q = f0Var.f22579f.createPayloadReader(21, bVar);
                if (f0.this.f22590q != null) {
                    f0.this.f22590q.init(timestampAdjuster, f0.this.f22585l, new g0.d(unsignedShort, 21, 8192));
                }
            }
            this.f22596b.clear();
            this.f22597c.clear();
            int iBytesLeft = qVar.bytesLeft();
            while (iBytesLeft > 0) {
                qVar.readBytes(this.f22595a, 5);
                int bits = this.f22595a.readBits(8);
                this.f22595a.skipBits(i10);
                int bits2 = this.f22595a.readBits(i11);
                this.f22595a.skipBits(i12);
                int bits3 = this.f22595a.readBits(12);
                g0.b bVarA = a(qVar, bits3);
                if (bits == 6 || bits == 5) {
                    bits = bVarA.f22603a;
                }
                iBytesLeft -= bits3 + 5;
                int i13 = f0.this.f22574a == 2 ? bits : bits2;
                if (!f0.this.f22581h.get(i13)) {
                    g0 g0VarCreatePayloadReader = (f0.this.f22574a == 2 && bits == 21) ? f0.this.f22590q : f0.this.f22579f.createPayloadReader(bits, bVarA);
                    if (f0.this.f22574a != 2 || bits2 < this.f22597c.get(i13, 8192)) {
                        this.f22597c.put(i13, bits2);
                        this.f22596b.put(i13, g0VarCreatePayloadReader);
                    }
                }
                i10 = 3;
                i12 = 4;
                i11 = 13;
            }
            int size = this.f22597c.size();
            for (int i14 = 0; i14 < size; i14++) {
                int iKeyAt = this.f22597c.keyAt(i14);
                int iValueAt = this.f22597c.valueAt(i14);
                f0.this.f22581h.put(iKeyAt, true);
                f0.this.f22582i.put(iValueAt, true);
                g0 g0Var = (g0) this.f22596b.valueAt(i14);
                if (g0Var != null) {
                    if (g0Var != f0.this.f22590q) {
                        g0Var.init(timestampAdjuster, f0.this.f22585l, new g0.d(unsignedShort, iKeyAt, 8192));
                    }
                    f0.this.f22580g.put(iValueAt, g0Var);
                }
            }
            if (f0.this.f22574a == 2) {
                if (f0.this.f22587n) {
                    return;
                }
                f0.this.f22585l.endTracks();
                f0.this.f22586m = 0;
                f0.this.f22587n = true;
                return;
            }
            f0.this.f22580g.remove(this.f22598d);
            f0 f0Var2 = f0.this;
            f0Var2.f22586m = f0Var2.f22574a == 1 ? 0 : f0.this.f22586m - 1;
            if (f0.this.f22586m == 0) {
                f0.this.f22585l.endTracks();
                f0.this.f22587n = true;
            }
        }

        @Override // com.google.android.exoplayer2.extractor.ts.z
        public void init(TimestampAdjuster timestampAdjuster, l2.h hVar, g0.d dVar) {
        }
    }
}
