package io.bidmachine.media3.extractor.ts;

import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import io.bidmachine.media3.common.ParserException;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.common.util.TimestampAdjuster;
import io.bidmachine.media3.common.util.Util;
import io.bidmachine.media3.extractor.h;
import io.bidmachine.media3.extractor.text.SubtitleParser;
import io.bidmachine.media3.extractor.ts.i0;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public final class TsExtractor implements e8.e {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final e8.i f62494v = new e8.i() { // from class: io.bidmachine.media3.extractor.ts.h0
        @Override // e8.i
        public final e8.e[] createExtractors() {
            return TsExtractor.u();
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f62495a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f62496b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f62497c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List f62498d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final io.bidmachine.media3.common.util.v f62499e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final SparseIntArray f62500f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final i0.c f62501g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final SubtitleParser.a f62502h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final SparseArray f62503i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final SparseBooleanArray f62504j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final SparseBooleanArray f62505k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final f0 f62506l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private e0 f62507m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private e8.g f62508n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f62509o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f62510p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f62511q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f62512r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private i0 f62513s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f62514t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f62515u;

    @Deprecated
    public TsExtractor() {
        this(1, 1, SubtitleParser.a.f62169a, new TimestampAdjuster(0L), new i(0), androidx.media3.extractor.ts.TsExtractor.DEFAULT_TIMESTAMP_SEARCH_BYTES);
    }

    static /* synthetic */ int h(TsExtractor tsExtractor) {
        int i10 = tsExtractor.f62509o;
        tsExtractor.f62509o = i10 + 1;
        return i10;
    }

    public static e8.i newFactory(final SubtitleParser.a aVar) {
        return new e8.i() { // from class: io.bidmachine.media3.extractor.ts.g0
            @Override // e8.i
            public final e8.e[] createExtractors() {
                return TsExtractor.t(aVar);
            }
        };
    }

    private boolean r(e8.f fVar) throws IOException {
        byte[] data = this.f62499e.getData();
        if (9400 - this.f62499e.getPosition() < 188) {
            int iBytesLeft = this.f62499e.bytesLeft();
            if (iBytesLeft > 0) {
                System.arraycopy(data, this.f62499e.getPosition(), data, 0, iBytesLeft);
            }
            this.f62499e.reset(data, iBytesLeft);
        }
        while (this.f62499e.bytesLeft() < 188) {
            int iLimit = this.f62499e.limit();
            int i10 = fVar.read(data, iLimit, 9400 - iLimit);
            if (i10 == -1) {
                return false;
            }
            this.f62499e.setLimit(iLimit + i10);
        }
        return true;
    }

    private int s() throws ParserException {
        int position = this.f62499e.getPosition();
        int iLimit = this.f62499e.limit();
        int iFindSyncBytePosition = TsUtil.findSyncBytePosition(this.f62499e.getData(), position, iLimit);
        this.f62499e.setPosition(iFindSyncBytePosition);
        int i10 = iFindSyncBytePosition + androidx.media3.extractor.ts.TsExtractor.TS_PACKET_SIZE;
        if (i10 > iLimit) {
            int i11 = this.f62514t + (iFindSyncBytePosition - position);
            this.f62514t = i11;
            if (this.f62495a == 2 && i11 > 376) {
                throw ParserException.createForMalformedContainer("Cannot find sync byte. Most likely not a Transport Stream.", null);
            }
        } else {
            this.f62514t = 0;
        }
        return i10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ e8.e[] t(SubtitleParser.a aVar) {
        return new e8.e[]{new TsExtractor(aVar)};
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ e8.e[] u() {
        return new e8.e[]{new TsExtractor(1, SubtitleParser.a.f62169a)};
    }

    private void v(long j10) {
        if (this.f62511q) {
            return;
        }
        this.f62511q = true;
        if (this.f62506l.getDurationUs() == -9223372036854775807L) {
            this.f62508n.seekMap(new h.b(this.f62506l.getDurationUs()));
            return;
        }
        e0 e0Var = new e0(this.f62506l.getPcrTimestampAdjuster(), this.f62506l.getDurationUs(), j10, this.f62515u, this.f62497c);
        this.f62507m = e0Var;
        this.f62508n.seekMap(e0Var.getSeekMap());
    }

    private void w() {
        this.f62504j.clear();
        this.f62503i.clear();
        SparseArray<i0> sparseArrayCreateInitialPayloadReaders = this.f62501g.createInitialPayloadReaders();
        int size = sparseArrayCreateInitialPayloadReaders.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.f62503i.put(sparseArrayCreateInitialPayloadReaders.keyAt(i10), sparseArrayCreateInitialPayloadReaders.valueAt(i10));
        }
        this.f62503i.put(0, new b0(new a()));
        this.f62513s = null;
    }

    private boolean x(int i10) {
        return this.f62495a == 2 || this.f62510p || !this.f62505k.get(i10, false);
    }

    @Override // e8.e
    public /* bridge */ /* synthetic */ List getSniffFailureDetails() {
        return super.getSniffFailureDetails();
    }

    @Override // e8.e
    public /* bridge */ /* synthetic */ e8.e getUnderlyingImplementation() {
        return super.getUnderlyingImplementation();
    }

    @Override // e8.e
    public void init(e8.g gVar) {
        if ((this.f62496b & 1) == 0) {
            gVar = new io.bidmachine.media3.extractor.text.c(gVar, this.f62502h);
        }
        this.f62508n = gVar;
    }

    @Override // e8.e
    public int read(e8.f fVar, e8.n nVar) throws IOException {
        long length = fVar.getLength();
        boolean z10 = this.f62495a == 2;
        if (this.f62510p) {
            if (length != -1 && !z10 && !this.f62506l.isDurationReadFinished()) {
                return this.f62506l.readDuration(fVar, nVar, this.f62515u);
            }
            v(length);
            if (this.f62512r) {
                this.f62512r = false;
                seek(0L, 0L);
                if (fVar.getPosition() != 0) {
                    nVar.f54617a = 0L;
                    return 1;
                }
            }
            e0 e0Var = this.f62507m;
            if (e0Var != null && e0Var.isSeeking()) {
                return this.f62507m.handlePendingSeek(fVar, nVar);
            }
        }
        if (!r(fVar)) {
            for (int i10 = 0; i10 < this.f62503i.size(); i10++) {
                i0 i0Var = (i0) this.f62503i.valueAt(i10);
                if (i0Var instanceof w) {
                    w wVar = (w) i0Var;
                    if (wVar.canConsumeSynthesizedEmptyPusi(z10)) {
                        wVar.consume(new io.bidmachine.media3.common.util.v(), 1);
                    }
                }
            }
            return -1;
        }
        int iS = s();
        int iLimit = this.f62499e.limit();
        if (iS > iLimit) {
            return 0;
        }
        int i11 = this.f62499e.readInt();
        if ((8388608 & i11) != 0) {
            this.f62499e.setPosition(iS);
            return 0;
        }
        int i12 = (4194304 & i11) != 0 ? 1 : 0;
        int i13 = (2096896 & i11) >> 8;
        boolean z11 = (i11 & 32) != 0;
        i0 i0Var2 = (i11 & 16) != 0 ? (i0) this.f62503i.get(i13) : null;
        if (i0Var2 == null) {
            this.f62499e.setPosition(iS);
            return 0;
        }
        if (this.f62495a != 2) {
            int i14 = i11 & 15;
            int i15 = this.f62500f.get(i13, i14 - 1);
            this.f62500f.put(i13, i14);
            if (i15 == i14) {
                this.f62499e.setPosition(iS);
                return 0;
            }
            if (i14 != ((i15 + 1) & 15)) {
                i0Var2.seek();
            }
        }
        if (z11) {
            int unsignedByte = this.f62499e.readUnsignedByte();
            i12 |= (this.f62499e.readUnsignedByte() & 64) != 0 ? 2 : 0;
            this.f62499e.skipBytes(unsignedByte - 1);
        }
        boolean z12 = this.f62510p;
        if (x(i13)) {
            this.f62499e.setLimit(iS);
            i0Var2.consume(this.f62499e, i12);
            this.f62499e.setLimit(iLimit);
        }
        if (this.f62495a != 2 && !z12 && this.f62510p && length != -1) {
            this.f62512r = true;
        }
        this.f62499e.setPosition(iS);
        return 0;
    }

    @Override // e8.e
    public void release() {
    }

    @Override // e8.e
    public void seek(long j10, long j11) {
        e0 e0Var;
        Assertions.checkState(this.f62495a != 2);
        int size = this.f62498d.size();
        for (int i10 = 0; i10 < size; i10++) {
            TimestampAdjuster timestampAdjuster = (TimestampAdjuster) this.f62498d.get(i10);
            boolean z10 = timestampAdjuster.getTimestampOffsetUs() == -9223372036854775807L;
            if (!z10) {
                long firstSampleTimestampUs = timestampAdjuster.getFirstSampleTimestampUs();
                z10 = (firstSampleTimestampUs == -9223372036854775807L || firstSampleTimestampUs == 0 || firstSampleTimestampUs == j11) ? false : true;
            }
            if (z10) {
                timestampAdjuster.reset(j11);
            }
        }
        if (j11 != 0 && (e0Var = this.f62507m) != null) {
            e0Var.setSeekTargetUs(j11);
        }
        this.f62499e.reset(0);
        this.f62500f.clear();
        for (int i11 = 0; i11 < this.f62503i.size(); i11++) {
            ((i0) this.f62503i.valueAt(i11)).seek();
        }
        this.f62514t = 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001e, code lost:
    
        r1 = r1 + 1;
     */
    @Override // e8.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean sniff(e8.f r7) throws java.io.IOException {
        /*
            r6 = this;
            io.bidmachine.media3.common.util.v r0 = r6.f62499e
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
        throw new UnsupportedOperationException("Method not decompiled: io.bidmachine.media3.extractor.ts.TsExtractor.sniff(e8.f):boolean");
    }

    public TsExtractor(SubtitleParser.a aVar) {
        this(1, 0, aVar, new TimestampAdjuster(0L), new i(0), androidx.media3.extractor.ts.TsExtractor.DEFAULT_TIMESTAMP_SEARCH_BYTES);
    }

    public TsExtractor(int i10, SubtitleParser.a aVar) {
        this(1, i10, aVar, new TimestampAdjuster(0L), new i(0), androidx.media3.extractor.ts.TsExtractor.DEFAULT_TIMESTAMP_SEARCH_BYTES);
    }

    @Deprecated
    public TsExtractor(int i10) {
        this(1, 1, SubtitleParser.a.f62169a, new TimestampAdjuster(0L), new i(i10), androidx.media3.extractor.ts.TsExtractor.DEFAULT_TIMESTAMP_SEARCH_BYTES);
    }

    @Deprecated
    public TsExtractor(int i10, int i11, int i12) {
        this(i10, 1, SubtitleParser.a.f62169a, new TimestampAdjuster(0L), new i(i11), i12);
    }

    @Deprecated
    public TsExtractor(int i10, TimestampAdjuster timestampAdjuster, i0.c cVar) {
        this(i10, 1, SubtitleParser.a.f62169a, timestampAdjuster, cVar, androidx.media3.extractor.ts.TsExtractor.DEFAULT_TIMESTAMP_SEARCH_BYTES);
    }

    @Deprecated
    public TsExtractor(int i10, TimestampAdjuster timestampAdjuster, i0.c cVar, int i11) {
        this(i10, 1, SubtitleParser.a.f62169a, timestampAdjuster, cVar, i11);
    }

    public TsExtractor(int i10, int i11, SubtitleParser.a aVar, TimestampAdjuster timestampAdjuster, i0.c cVar, int i12) {
        this.f62501g = (i0.c) Assertions.checkNotNull(cVar);
        this.f62497c = i12;
        this.f62495a = i10;
        this.f62496b = i11;
        this.f62502h = aVar;
        if (i10 != 1 && i10 != 2) {
            ArrayList arrayList = new ArrayList();
            this.f62498d = arrayList;
            arrayList.add(timestampAdjuster);
        } else {
            this.f62498d = Collections.singletonList(timestampAdjuster);
        }
        this.f62499e = new io.bidmachine.media3.common.util.v(new byte[9400], 0);
        this.f62504j = new SparseBooleanArray();
        this.f62505k = new SparseBooleanArray();
        this.f62503i = new SparseArray();
        this.f62500f = new SparseIntArray();
        this.f62506l = new f0(i12);
        this.f62508n = e8.g.N8;
        this.f62515u = -1;
        w();
    }

    private class a implements a0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final io.bidmachine.media3.common.util.u f62516a = new io.bidmachine.media3.common.util.u(new byte[4]);

        public a() {
        }

        @Override // io.bidmachine.media3.extractor.ts.a0
        public void consume(io.bidmachine.media3.common.util.v vVar) {
            if (vVar.readUnsignedByte() == 0 && (vVar.readUnsignedByte() & 128) != 0) {
                vVar.skipBytes(6);
                int iBytesLeft = vVar.bytesLeft() / 4;
                for (int i10 = 0; i10 < iBytesLeft; i10++) {
                    vVar.readBytes(this.f62516a, 4);
                    int bits = this.f62516a.readBits(16);
                    this.f62516a.skipBits(3);
                    if (bits == 0) {
                        this.f62516a.skipBits(13);
                    } else {
                        int bits2 = this.f62516a.readBits(13);
                        if (TsExtractor.this.f62503i.get(bits2) == null) {
                            TsExtractor.this.f62503i.put(bits2, new b0(TsExtractor.this.new b(bits2)));
                            TsExtractor.h(TsExtractor.this);
                        }
                    }
                }
                if (TsExtractor.this.f62495a != 2) {
                    TsExtractor.this.f62503i.remove(0);
                }
            }
        }

        @Override // io.bidmachine.media3.extractor.ts.a0
        public void init(TimestampAdjuster timestampAdjuster, e8.g gVar, i0.d dVar) {
        }
    }

    private class b implements a0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final io.bidmachine.media3.common.util.u f62518a = new io.bidmachine.media3.common.util.u(new byte[5]);

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final SparseArray f62519b = new SparseArray();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final SparseIntArray f62520c = new SparseIntArray();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int f62521d;

        public b(int i10) {
            this.f62521d = i10;
        }

        /* JADX WARN: Removed duplicated region for block: B:18:0x004a  */
        /* JADX WARN: Removed duplicated region for block: B:24:0x005c  */
        /* JADX WARN: Removed duplicated region for block: B:27:0x0063  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        private io.bidmachine.media3.extractor.ts.i0.b a(io.bidmachine.media3.common.util.v r17, int r18) {
            /*
                Method dump skipped, instruction units count: 236
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: io.bidmachine.media3.extractor.ts.TsExtractor.b.a(io.bidmachine.media3.common.util.v, int):io.bidmachine.media3.extractor.ts.i0$b");
        }

        @Override // io.bidmachine.media3.extractor.ts.a0
        public void consume(io.bidmachine.media3.common.util.v vVar) {
            TimestampAdjuster timestampAdjuster;
            if (vVar.readUnsignedByte() != 2) {
                return;
            }
            if (TsExtractor.this.f62495a == 1 || TsExtractor.this.f62495a == 2 || TsExtractor.this.f62509o == 1) {
                timestampAdjuster = (TimestampAdjuster) TsExtractor.this.f62498d.get(0);
            } else {
                timestampAdjuster = new TimestampAdjuster(((TimestampAdjuster) TsExtractor.this.f62498d.get(0)).getFirstSampleTimestampUs());
                TsExtractor.this.f62498d.add(timestampAdjuster);
            }
            if ((vVar.readUnsignedByte() & 128) == 0) {
                return;
            }
            vVar.skipBytes(1);
            int unsignedShort = vVar.readUnsignedShort();
            int i10 = 3;
            vVar.skipBytes(3);
            vVar.readBytes(this.f62518a, 2);
            this.f62518a.skipBits(3);
            int i11 = 13;
            TsExtractor.this.f62515u = this.f62518a.readBits(13);
            vVar.readBytes(this.f62518a, 2);
            int i12 = 4;
            this.f62518a.skipBits(4);
            vVar.skipBytes(this.f62518a.readBits(12));
            if (TsExtractor.this.f62495a == 2 && TsExtractor.this.f62513s == null) {
                i0.b bVar = new i0.b(21, null, 0, null, Util.f58031f);
                TsExtractor tsExtractor = TsExtractor.this;
                tsExtractor.f62513s = tsExtractor.f62501g.createPayloadReader(21, bVar);
                if (TsExtractor.this.f62513s != null) {
                    TsExtractor.this.f62513s.init(timestampAdjuster, TsExtractor.this.f62508n, new i0.d(unsignedShort, 21, 8192));
                }
            }
            this.f62519b.clear();
            this.f62520c.clear();
            int iBytesLeft = vVar.bytesLeft();
            while (iBytesLeft > 0) {
                vVar.readBytes(this.f62518a, 5);
                int bits = this.f62518a.readBits(8);
                this.f62518a.skipBits(i10);
                int bits2 = this.f62518a.readBits(i11);
                this.f62518a.skipBits(i12);
                int bits3 = this.f62518a.readBits(12);
                i0.b bVarA = a(vVar, bits3);
                if (bits == 6 || bits == 5) {
                    bits = bVarA.f62603a;
                }
                iBytesLeft -= bits3 + 5;
                int i13 = TsExtractor.this.f62495a == 2 ? bits : bits2;
                if (!TsExtractor.this.f62504j.get(i13)) {
                    i0 i0VarCreatePayloadReader = (TsExtractor.this.f62495a == 2 && bits == 21) ? TsExtractor.this.f62513s : TsExtractor.this.f62501g.createPayloadReader(bits, bVarA);
                    if (TsExtractor.this.f62495a != 2 || bits2 < this.f62520c.get(i13, 8192)) {
                        this.f62520c.put(i13, bits2);
                        this.f62519b.put(i13, i0VarCreatePayloadReader);
                    }
                }
                i10 = 3;
                i12 = 4;
                i11 = 13;
            }
            int size = this.f62520c.size();
            for (int i14 = 0; i14 < size; i14++) {
                int iKeyAt = this.f62520c.keyAt(i14);
                int iValueAt = this.f62520c.valueAt(i14);
                TsExtractor.this.f62504j.put(iKeyAt, true);
                TsExtractor.this.f62505k.put(iValueAt, true);
                i0 i0Var = (i0) this.f62519b.valueAt(i14);
                if (i0Var != null) {
                    if (i0Var != TsExtractor.this.f62513s) {
                        i0Var.init(timestampAdjuster, TsExtractor.this.f62508n, new i0.d(unsignedShort, iKeyAt, 8192));
                    }
                    TsExtractor.this.f62503i.put(iValueAt, i0Var);
                }
            }
            if (TsExtractor.this.f62495a == 2) {
                if (TsExtractor.this.f62510p) {
                    return;
                }
                TsExtractor.this.f62508n.endTracks();
                TsExtractor.this.f62509o = 0;
                TsExtractor.this.f62510p = true;
                return;
            }
            TsExtractor.this.f62503i.remove(this.f62521d);
            TsExtractor tsExtractor2 = TsExtractor.this;
            tsExtractor2.f62509o = tsExtractor2.f62495a == 1 ? 0 : TsExtractor.this.f62509o - 1;
            if (TsExtractor.this.f62509o == 0) {
                TsExtractor.this.f62508n.endTracks();
                TsExtractor.this.f62510p = true;
            }
        }

        @Override // io.bidmachine.media3.extractor.ts.a0
        public void init(TimestampAdjuster timestampAdjuster, e8.g gVar, i0.d dVar) {
        }
    }
}
