package com.google.android.exoplayer2.extractor.ts;

import android.util.SparseArray;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.extractor.ts.g0;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.CodecSpecificDataUtil;
import com.google.android.exoplayer2.util.NalUnitUtil;
import com.google.android.exoplayer2.util.Util;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: loaded from: classes5.dex */
public final class o implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b0 f22694a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f22695b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f22696c;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f22700g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f22702i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private com.google.android.exoplayer2.extractor.h f22703j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private b f22704k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f22705l;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f22707n;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final boolean[] f22701h = new boolean[3];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final t f22697d = new t(7, 128);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final t f22698e = new t(8, 128);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final t f22699f = new t(6, 128);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private long f22706m = -9223372036854775807L;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final com.google.android.exoplayer2.util.q f22708o = new com.google.android.exoplayer2.util.q();

    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final com.google.android.exoplayer2.extractor.h f22709a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f22710b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final boolean f22711c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final SparseArray f22712d = new SparseArray();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final SparseArray f22713e = new SparseArray();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final com.google.android.exoplayer2.util.r f22714f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private byte[] f22715g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private int f22716h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f22717i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private long f22718j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private boolean f22719k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private long f22720l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private a f22721m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private a f22722n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private boolean f22723o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private long f22724p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private long f22725q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private boolean f22726r;

        private static final class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private boolean f22727a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private boolean f22728b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private NalUnitUtil.c f22729c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private int f22730d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            private int f22731e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            private int f22732f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            private int f22733g;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            private boolean f22734h;

            /* JADX INFO: renamed from: i, reason: collision with root package name */
            private boolean f22735i;

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            private boolean f22736j;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            private boolean f22737k;

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            private int f22738l;

            /* JADX INFO: renamed from: m, reason: collision with root package name */
            private int f22739m;

            /* JADX INFO: renamed from: n, reason: collision with root package name */
            private int f22740n;

            /* JADX INFO: renamed from: o, reason: collision with root package name */
            private int f22741o;

            /* JADX INFO: renamed from: p, reason: collision with root package name */
            private int f22742p;

            private a() {
            }

            /* JADX INFO: Access modifiers changed from: private */
            public boolean b(a aVar) {
                int i10;
                int i11;
                int i12;
                boolean z10;
                if (!this.f22727a) {
                    return false;
                }
                if (!aVar.f22727a) {
                    return true;
                }
                NalUnitUtil.c cVar = (NalUnitUtil.c) Assertions.checkStateNotNull(this.f22729c);
                NalUnitUtil.c cVar2 = (NalUnitUtil.c) Assertions.checkStateNotNull(aVar.f22729c);
                return (this.f22732f == aVar.f22732f && this.f22733g == aVar.f22733g && this.f22734h == aVar.f22734h && (!this.f22735i || !aVar.f22735i || this.f22736j == aVar.f22736j) && (((i10 = this.f22730d) == (i11 = aVar.f22730d) || (i10 != 0 && i11 != 0)) && (((i12 = cVar.f25265l) != 0 || cVar2.f25265l != 0 || (this.f22739m == aVar.f22739m && this.f22740n == aVar.f22740n)) && ((i12 != 1 || cVar2.f25265l != 1 || (this.f22741o == aVar.f22741o && this.f22742p == aVar.f22742p)) && (z10 = this.f22737k) == aVar.f22737k && (!z10 || this.f22738l == aVar.f22738l))))) ? false : true;
            }

            public void clear() {
                this.f22728b = false;
                this.f22727a = false;
            }

            public boolean isISlice() {
                int i10;
                return this.f22728b && ((i10 = this.f22731e) == 7 || i10 == 2);
            }

            public void setAll(NalUnitUtil.c cVar, int i10, int i11, int i12, int i13, boolean z10, boolean z11, boolean z12, boolean z13, int i14, int i15, int i16, int i17, int i18) {
                this.f22729c = cVar;
                this.f22730d = i10;
                this.f22731e = i11;
                this.f22732f = i12;
                this.f22733g = i13;
                this.f22734h = z10;
                this.f22735i = z11;
                this.f22736j = z12;
                this.f22737k = z13;
                this.f22738l = i14;
                this.f22739m = i15;
                this.f22740n = i16;
                this.f22741o = i17;
                this.f22742p = i18;
                this.f22727a = true;
                this.f22728b = true;
            }

            public void setSliceType(int i10) {
                this.f22731e = i10;
                this.f22728b = true;
            }
        }

        public b(com.google.android.exoplayer2.extractor.h hVar, boolean z10, boolean z11) {
            this.f22709a = hVar;
            this.f22710b = z10;
            this.f22711c = z11;
            this.f22721m = new a();
            this.f22722n = new a();
            byte[] bArr = new byte[128];
            this.f22715g = bArr;
            this.f22714f = new com.google.android.exoplayer2.util.r(bArr, 0, 0);
            reset();
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        private void a(int i10) {
            long j10 = this.f22725q;
            if (j10 == -9223372036854775807L) {
                return;
            }
            boolean z10 = this.f22726r;
            this.f22709a.sampleMetadata(j10, z10 ? 1 : 0, (int) (this.f22718j - this.f22724p), i10, null);
        }

        /* JADX WARN: Removed duplicated region for block: B:53:0x0100  */
        /* JADX WARN: Removed duplicated region for block: B:54:0x0103  */
        /* JADX WARN: Removed duplicated region for block: B:56:0x0107  */
        /* JADX WARN: Removed duplicated region for block: B:60:0x0119  */
        /* JADX WARN: Removed duplicated region for block: B:63:0x011f  */
        /* JADX WARN: Removed duplicated region for block: B:76:0x0157  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void appendToNalUnit(byte[] r24, int r25, int r26) {
            /*
                Method dump skipped, instruction units count: 416
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.extractor.ts.o.b.appendToNalUnit(byte[], int, int):void");
        }

        public boolean endNalUnit(long j10, int i10, boolean z10, boolean z11) {
            boolean z12 = false;
            if (this.f22717i == 9 || (this.f22711c && this.f22722n.b(this.f22721m))) {
                if (z10 && this.f22723o) {
                    a(i10 + ((int) (j10 - this.f22718j)));
                }
                this.f22724p = this.f22718j;
                this.f22725q = this.f22720l;
                this.f22726r = false;
                this.f22723o = true;
            }
            if (this.f22710b) {
                z11 = this.f22722n.isISlice();
            }
            boolean z13 = this.f22726r;
            int i11 = this.f22717i;
            if (i11 == 5 || (z11 && i11 == 1)) {
                z12 = true;
            }
            boolean z14 = z13 | z12;
            this.f22726r = z14;
            return z14;
        }

        public boolean needsSpsPps() {
            return this.f22711c;
        }

        public void putPps(NalUnitUtil.b bVar) {
            this.f22713e.append(bVar.f25251a, bVar);
        }

        public void putSps(NalUnitUtil.c cVar) {
            this.f22712d.append(cVar.f25257d, cVar);
        }

        public void reset() {
            this.f22719k = false;
            this.f22723o = false;
            this.f22722n.clear();
        }

        public void startNalUnit(long j10, int i10, long j11) {
            this.f22717i = i10;
            this.f22720l = j11;
            this.f22718j = j10;
            if (!this.f22710b || i10 != 1) {
                if (!this.f22711c) {
                    return;
                }
                if (i10 != 5 && i10 != 1 && i10 != 2) {
                    return;
                }
            }
            a aVar = this.f22721m;
            this.f22721m = this.f22722n;
            this.f22722n = aVar;
            aVar.clear();
            this.f22716h = 0;
            this.f22719k = true;
        }
    }

    public o(b0 b0Var, boolean z10, boolean z11) {
        this.f22694a = b0Var;
        this.f22695b = z10;
        this.f22696c = z11;
    }

    private void a() {
        Assertions.checkStateNotNull(this.f22703j);
        Util.castNonNull(this.f22704k);
    }

    private void b(long j10, int i10, int i11, long j11) {
        if (!this.f22705l || this.f22704k.needsSpsPps()) {
            this.f22697d.endNalUnit(i11);
            this.f22698e.endNalUnit(i11);
            if (this.f22705l) {
                if (this.f22697d.isCompleted()) {
                    t tVar = this.f22697d;
                    this.f22704k.putSps(NalUnitUtil.parseSpsNalUnit(tVar.f22812d, 3, tVar.f22813e));
                    this.f22697d.reset();
                } else if (this.f22698e.isCompleted()) {
                    t tVar2 = this.f22698e;
                    this.f22704k.putPps(NalUnitUtil.parsePpsNalUnit(tVar2.f22812d, 3, tVar2.f22813e));
                    this.f22698e.reset();
                }
            } else if (this.f22697d.isCompleted() && this.f22698e.isCompleted()) {
                ArrayList arrayList = new ArrayList();
                t tVar3 = this.f22697d;
                arrayList.add(Arrays.copyOf(tVar3.f22812d, tVar3.f22813e));
                t tVar4 = this.f22698e;
                arrayList.add(Arrays.copyOf(tVar4.f22812d, tVar4.f22813e));
                t tVar5 = this.f22697d;
                NalUnitUtil.c spsNalUnit = NalUnitUtil.parseSpsNalUnit(tVar5.f22812d, 3, tVar5.f22813e);
                t tVar6 = this.f22698e;
                NalUnitUtil.b ppsNalUnit = NalUnitUtil.parsePpsNalUnit(tVar6.f22812d, 3, tVar6.f22813e);
                this.f22703j.format(new Format.b().setId(this.f22702i).setSampleMimeType("video/avc").setCodecs(CodecSpecificDataUtil.buildAvcCodecString(spsNalUnit.f25254a, spsNalUnit.f25255b, spsNalUnit.f25256c)).setWidth(spsNalUnit.f25259f).setHeight(spsNalUnit.f25260g).setPixelWidthHeightRatio(spsNalUnit.f25261h).setInitializationData(arrayList).build());
                this.f22705l = true;
                this.f22704k.putSps(spsNalUnit);
                this.f22704k.putPps(ppsNalUnit);
                this.f22697d.reset();
                this.f22698e.reset();
            }
        }
        if (this.f22699f.endNalUnit(i11)) {
            t tVar7 = this.f22699f;
            this.f22708o.reset(this.f22699f.f22812d, NalUnitUtil.unescapeStream(tVar7.f22812d, tVar7.f22813e));
            this.f22708o.setPosition(4);
            this.f22694a.consume(j11, this.f22708o);
        }
        if (this.f22704k.endNalUnit(j10, i10, this.f22705l, this.f22707n)) {
            this.f22707n = false;
        }
    }

    private void c(byte[] bArr, int i10, int i11) {
        if (!this.f22705l || this.f22704k.needsSpsPps()) {
            this.f22697d.appendToNalUnit(bArr, i10, i11);
            this.f22698e.appendToNalUnit(bArr, i10, i11);
        }
        this.f22699f.appendToNalUnit(bArr, i10, i11);
        this.f22704k.appendToNalUnit(bArr, i10, i11);
    }

    private void d(long j10, int i10, long j11) {
        if (!this.f22705l || this.f22704k.needsSpsPps()) {
            this.f22697d.startNalUnit(i10);
            this.f22698e.startNalUnit(i10);
        }
        this.f22699f.startNalUnit(i10);
        this.f22704k.startNalUnit(j10, i10, j11);
    }

    @Override // com.google.android.exoplayer2.extractor.ts.l
    public void consume(com.google.android.exoplayer2.util.q qVar) {
        a();
        int position = qVar.getPosition();
        int iLimit = qVar.limit();
        byte[] data = qVar.getData();
        this.f22700g += (long) qVar.bytesLeft();
        this.f22703j.sampleData(qVar, qVar.bytesLeft());
        while (true) {
            int iFindNalUnit = NalUnitUtil.findNalUnit(data, position, iLimit, this.f22701h);
            if (iFindNalUnit == iLimit) {
                c(data, position, iLimit);
                return;
            }
            int nalUnitType = NalUnitUtil.getNalUnitType(data, iFindNalUnit);
            int i10 = iFindNalUnit - position;
            if (i10 > 0) {
                c(data, position, iFindNalUnit);
            }
            int i11 = iLimit - iFindNalUnit;
            long j10 = this.f22700g - ((long) i11);
            b(j10, i11, i10 < 0 ? -i10 : 0, this.f22706m);
            d(j10, nalUnitType, this.f22706m);
            position = iFindNalUnit + 3;
        }
    }

    @Override // com.google.android.exoplayer2.extractor.ts.l
    public void createTracks(l2.h hVar, g0.d dVar) {
        dVar.generateNewId();
        this.f22702i = dVar.getFormatId();
        com.google.android.exoplayer2.extractor.h hVarTrack = hVar.track(dVar.getTrackId(), 2);
        this.f22703j = hVarTrack;
        this.f22704k = new b(hVarTrack, this.f22695b, this.f22696c);
        this.f22694a.createTracks(hVar, dVar);
    }

    @Override // com.google.android.exoplayer2.extractor.ts.l
    public void packetFinished() {
    }

    @Override // com.google.android.exoplayer2.extractor.ts.l
    public void packetStarted(long j10, int i10) {
        if (j10 != -9223372036854775807L) {
            this.f22706m = j10;
        }
        this.f22707n |= (i10 & 2) != 0;
    }

    @Override // com.google.android.exoplayer2.extractor.ts.l
    public void seek() {
        this.f22700g = 0L;
        this.f22707n = false;
        this.f22706m = -9223372036854775807L;
        NalUnitUtil.clearPrefixFlags(this.f22701h);
        this.f22697d.reset();
        this.f22698e.reset();
        this.f22699f.reset();
        b bVar = this.f22704k;
        if (bVar != null) {
            bVar.reset();
        }
    }
}
