package io.bidmachine.media3.extractor.ts;

import android.util.SparseArray;
import io.bidmachine.media3.common.ColorInfo;
import io.bidmachine.media3.common.Format;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.common.util.CodecSpecificDataUtil;
import io.bidmachine.media3.common.util.Util;
import io.bidmachine.media3.container.NalUnitUtil;
import io.bidmachine.media3.extractor.ts.i0;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: loaded from: classes9.dex */
public final class o implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d0 f62690a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f62691b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f62692c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f62693d;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f62697h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private String f62699j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private io.bidmachine.media3.extractor.k f62700k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private b f62701l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f62702m;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f62704o;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final boolean[] f62698i = new boolean[3];

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final u f62694e = new u(7, 128);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final u f62695f = new u(8, 128);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final u f62696g = new u(6, 128);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private long f62703n = -9223372036854775807L;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final io.bidmachine.media3.common.util.v f62705p = new io.bidmachine.media3.common.util.v();

    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final io.bidmachine.media3.extractor.k f62706a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f62707b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final boolean f62708c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final SparseArray f62709d = new SparseArray();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final SparseArray f62710e = new SparseArray();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final n7.d f62711f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private byte[] f62712g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private int f62713h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f62714i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private long f62715j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private boolean f62716k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private long f62717l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private a f62718m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private a f62719n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private boolean f62720o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private long f62721p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private long f62722q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private boolean f62723r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private boolean f62724s;

        private static final class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private boolean f62725a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private boolean f62726b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private NalUnitUtil.m f62727c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private int f62728d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            private int f62729e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            private int f62730f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            private int f62731g;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            private boolean f62732h;

            /* JADX INFO: renamed from: i, reason: collision with root package name */
            private boolean f62733i;

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            private boolean f62734j;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            private boolean f62735k;

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            private int f62736l;

            /* JADX INFO: renamed from: m, reason: collision with root package name */
            private int f62737m;

            /* JADX INFO: renamed from: n, reason: collision with root package name */
            private int f62738n;

            /* JADX INFO: renamed from: o, reason: collision with root package name */
            private int f62739o;

            /* JADX INFO: renamed from: p, reason: collision with root package name */
            private int f62740p;

            private a() {
            }

            /* JADX INFO: Access modifiers changed from: private */
            public boolean b(a aVar) {
                int i10;
                int i11;
                int i12;
                boolean z10;
                if (!this.f62725a) {
                    return false;
                }
                if (!aVar.f62725a) {
                    return true;
                }
                NalUnitUtil.m mVar = (NalUnitUtil.m) Assertions.checkStateNotNull(this.f62727c);
                NalUnitUtil.m mVar2 = (NalUnitUtil.m) Assertions.checkStateNotNull(aVar.f62727c);
                return (this.f62730f == aVar.f62730f && this.f62731g == aVar.f62731g && this.f62732h == aVar.f62732h && (!this.f62733i || !aVar.f62733i || this.f62734j == aVar.f62734j) && (((i10 = this.f62728d) == (i11 = aVar.f62728d) || (i10 != 0 && i11 != 0)) && (((i12 = mVar.f58229n) != 0 || mVar2.f58229n != 0 || (this.f62737m == aVar.f62737m && this.f62738n == aVar.f62738n)) && ((i12 != 1 || mVar2.f58229n != 1 || (this.f62739o == aVar.f62739o && this.f62740p == aVar.f62740p)) && (z10 = this.f62735k) == aVar.f62735k && (!z10 || this.f62736l == aVar.f62736l))))) ? false : true;
            }

            public void clear() {
                this.f62726b = false;
                this.f62725a = false;
            }

            public boolean isISlice() {
                int i10;
                return this.f62726b && ((i10 = this.f62729e) == 7 || i10 == 2);
            }

            public void setAll(NalUnitUtil.m mVar, int i10, int i11, int i12, int i13, boolean z10, boolean z11, boolean z12, boolean z13, int i14, int i15, int i16, int i17, int i18) {
                this.f62727c = mVar;
                this.f62728d = i10;
                this.f62729e = i11;
                this.f62730f = i12;
                this.f62731g = i13;
                this.f62732h = z10;
                this.f62733i = z11;
                this.f62734j = z12;
                this.f62735k = z13;
                this.f62736l = i14;
                this.f62737m = i15;
                this.f62738n = i16;
                this.f62739o = i17;
                this.f62740p = i18;
                this.f62725a = true;
                this.f62726b = true;
            }

            public void setSliceType(int i10) {
                this.f62729e = i10;
                this.f62726b = true;
            }
        }

        public b(io.bidmachine.media3.extractor.k kVar, boolean z10, boolean z11) {
            this.f62706a = kVar;
            this.f62707b = z10;
            this.f62708c = z11;
            this.f62718m = new a();
            this.f62719n = new a();
            byte[] bArr = new byte[128];
            this.f62712g = bArr;
            this.f62711f = new n7.d(bArr, 0, 0);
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
            long j10 = this.f62722q;
            if (j10 != -9223372036854775807L) {
                long j11 = this.f62715j;
                long j12 = this.f62721p;
                if (j11 == j12) {
                    return;
                }
                boolean z10 = this.f62723r;
                this.f62706a.sampleMetadata(j10, z10 ? 1 : 0, (int) (j11 - j12), i10, null);
            }
        }

        private void b() {
            boolean zIsISlice = this.f62707b ? this.f62719n.isISlice() : this.f62724s;
            boolean z10 = this.f62723r;
            int i10 = this.f62714i;
            boolean z11 = true;
            if (i10 != 5 && (!zIsISlice || i10 != 1)) {
                z11 = false;
            }
            this.f62723r = z10 | z11;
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
            throw new UnsupportedOperationException("Method not decompiled: io.bidmachine.media3.extractor.ts.o.b.appendToNalUnit(byte[], int, int):void");
        }

        public boolean endNalUnit(long j10, int i10, boolean z10) {
            if (this.f62714i == 9 || (this.f62708c && this.f62719n.b(this.f62718m))) {
                if (z10 && this.f62720o) {
                    a(i10 + ((int) (j10 - this.f62715j)));
                }
                this.f62721p = this.f62715j;
                this.f62722q = this.f62717l;
                this.f62723r = false;
                this.f62720o = true;
            }
            b();
            this.f62714i = 24;
            return this.f62723r;
        }

        public boolean needsSpsPps() {
            return this.f62708c;
        }

        public void putPps(NalUnitUtil.l lVar) {
            this.f62710e.append(lVar.f58213a, lVar);
        }

        public void putSps(NalUnitUtil.m mVar) {
            this.f62709d.append(mVar.f58219d, mVar);
        }

        public void reset() {
            this.f62716k = false;
            this.f62720o = false;
            this.f62719n.clear();
        }

        public void startNalUnit(long j10, int i10, long j11, boolean z10) {
            this.f62714i = i10;
            this.f62717l = j11;
            this.f62715j = j10;
            this.f62724s = z10;
            if (!this.f62707b || i10 != 1) {
                if (!this.f62708c) {
                    return;
                }
                if (i10 != 5 && i10 != 1 && i10 != 2) {
                    return;
                }
            }
            a aVar = this.f62718m;
            this.f62718m = this.f62719n;
            this.f62719n = aVar;
            aVar.clear();
            this.f62713h = 0;
            this.f62716k = true;
        }
    }

    public o(d0 d0Var, boolean z10, boolean z11, String str) {
        this.f62690a = d0Var;
        this.f62691b = z10;
        this.f62692c = z11;
        this.f62693d = str;
    }

    private void a() {
        Assertions.checkStateNotNull(this.f62700k);
        Util.castNonNull(this.f62701l);
    }

    private void b(long j10, int i10, int i11, long j11) {
        if (!this.f62702m || this.f62701l.needsSpsPps()) {
            this.f62694e.endNalUnit(i11);
            this.f62695f.endNalUnit(i11);
            if (this.f62702m) {
                if (this.f62694e.isCompleted()) {
                    u uVar = this.f62694e;
                    NalUnitUtil.m spsNalUnit = NalUnitUtil.parseSpsNalUnit(uVar.f62838d, 3, uVar.f62839e);
                    this.f62690a.setReorderingQueueSize(spsNalUnit.f58235t);
                    this.f62701l.putSps(spsNalUnit);
                    this.f62694e.reset();
                } else if (this.f62695f.isCompleted()) {
                    u uVar2 = this.f62695f;
                    this.f62701l.putPps(NalUnitUtil.parsePpsNalUnit(uVar2.f62838d, 3, uVar2.f62839e));
                    this.f62695f.reset();
                }
            } else if (this.f62694e.isCompleted() && this.f62695f.isCompleted()) {
                ArrayList arrayList = new ArrayList();
                u uVar3 = this.f62694e;
                arrayList.add(Arrays.copyOf(uVar3.f62838d, uVar3.f62839e));
                u uVar4 = this.f62695f;
                arrayList.add(Arrays.copyOf(uVar4.f62838d, uVar4.f62839e));
                u uVar5 = this.f62694e;
                NalUnitUtil.m spsNalUnit2 = NalUnitUtil.parseSpsNalUnit(uVar5.f62838d, 3, uVar5.f62839e);
                u uVar6 = this.f62695f;
                NalUnitUtil.l ppsNalUnit = NalUnitUtil.parsePpsNalUnit(uVar6.f62838d, 3, uVar6.f62839e);
                this.f62700k.format(new Format.b().setId(this.f62699j).setContainerMimeType(this.f62693d).setSampleMimeType("video/avc").setCodecs(CodecSpecificDataUtil.buildAvcCodecString(spsNalUnit2.f58216a, spsNalUnit2.f58217b, spsNalUnit2.f58218c)).setWidth(spsNalUnit2.f58221f).setHeight(spsNalUnit2.f58222g).setColorInfo(new ColorInfo.b().setColorSpace(spsNalUnit2.f58232q).setColorRange(spsNalUnit2.f58233r).setColorTransfer(spsNalUnit2.f58234s).setLumaBitdepth(spsNalUnit2.f58224i + 8).setChromaBitdepth(spsNalUnit2.f58225j + 8).build()).setPixelWidthHeightRatio(spsNalUnit2.f58223h).setInitializationData(arrayList).setMaxNumReorderSamples(spsNalUnit2.f58235t).build());
                this.f62702m = true;
                this.f62690a.setReorderingQueueSize(spsNalUnit2.f58235t);
                this.f62701l.putSps(spsNalUnit2);
                this.f62701l.putPps(ppsNalUnit);
                this.f62694e.reset();
                this.f62695f.reset();
            }
        }
        if (this.f62696g.endNalUnit(i11)) {
            u uVar7 = this.f62696g;
            this.f62705p.reset(this.f62696g.f62838d, NalUnitUtil.unescapeStream(uVar7.f62838d, uVar7.f62839e));
            this.f62705p.setPosition(4);
            this.f62690a.consume(j11, this.f62705p);
        }
        if (this.f62701l.endNalUnit(j10, i10, this.f62702m)) {
            this.f62704o = false;
        }
    }

    private void c(byte[] bArr, int i10, int i11) {
        if (!this.f62702m || this.f62701l.needsSpsPps()) {
            this.f62694e.appendToNalUnit(bArr, i10, i11);
            this.f62695f.appendToNalUnit(bArr, i10, i11);
        }
        this.f62696g.appendToNalUnit(bArr, i10, i11);
        this.f62701l.appendToNalUnit(bArr, i10, i11);
    }

    private void d(long j10, int i10, long j11) {
        if (!this.f62702m || this.f62701l.needsSpsPps()) {
            this.f62694e.startNalUnit(i10);
            this.f62695f.startNalUnit(i10);
        }
        this.f62696g.startNalUnit(i10);
        this.f62701l.startNalUnit(j10, i10, j11, this.f62704o);
    }

    @Override // io.bidmachine.media3.extractor.ts.l
    public void consume(io.bidmachine.media3.common.util.v vVar) {
        int i10;
        a();
        int position = vVar.getPosition();
        int iLimit = vVar.limit();
        byte[] data = vVar.getData();
        this.f62697h += (long) vVar.bytesLeft();
        this.f62700k.sampleData(vVar, vVar.bytesLeft());
        while (true) {
            int iFindNalUnit = NalUnitUtil.findNalUnit(data, position, iLimit, this.f62698i);
            if (iFindNalUnit == iLimit) {
                c(data, position, iLimit);
                return;
            }
            int nalUnitType = NalUnitUtil.getNalUnitType(data, iFindNalUnit);
            if (iFindNalUnit <= 0 || data[iFindNalUnit - 1] != 0) {
                i10 = 3;
            } else {
                iFindNalUnit--;
                i10 = 4;
            }
            int i11 = iFindNalUnit;
            int i12 = i10;
            int i13 = i11 - position;
            if (i13 > 0) {
                c(data, position, i11);
            }
            int i14 = iLimit - i11;
            long j10 = this.f62697h - ((long) i14);
            b(j10, i14, i13 < 0 ? -i13 : 0, this.f62703n);
            d(j10, nalUnitType, this.f62703n);
            position = i11 + i12;
        }
    }

    @Override // io.bidmachine.media3.extractor.ts.l
    public void createTracks(e8.g gVar, i0.d dVar) {
        dVar.generateNewId();
        this.f62699j = dVar.getFormatId();
        io.bidmachine.media3.extractor.k kVarTrack = gVar.track(dVar.getTrackId(), 2);
        this.f62700k = kVarTrack;
        this.f62701l = new b(kVarTrack, this.f62691b, this.f62692c);
        this.f62690a.createTracks(gVar, dVar);
    }

    @Override // io.bidmachine.media3.extractor.ts.l
    public void packetFinished(boolean z10) {
        a();
        if (z10) {
            this.f62690a.flush();
            b(this.f62697h, 0, 0, this.f62703n);
            d(this.f62697h, 9, this.f62703n);
            b(this.f62697h, 0, 0, this.f62703n);
        }
    }

    @Override // io.bidmachine.media3.extractor.ts.l
    public void packetStarted(long j10, int i10) {
        this.f62703n = j10;
        this.f62704o |= (i10 & 2) != 0;
    }

    @Override // io.bidmachine.media3.extractor.ts.l
    public void seek() {
        this.f62697h = 0L;
        this.f62704o = false;
        this.f62703n = -9223372036854775807L;
        NalUnitUtil.clearPrefixFlags(this.f62698i);
        this.f62694e.reset();
        this.f62695f.reset();
        this.f62696g.reset();
        this.f62690a.clear();
        b bVar = this.f62701l;
        if (bVar != null) {
            bVar.reset();
        }
    }
}
