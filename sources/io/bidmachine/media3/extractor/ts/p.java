package io.bidmachine.media3.extractor.ts;

import com.google.common.base.Preconditions;
import io.bidmachine.media3.common.ColorInfo;
import io.bidmachine.media3.common.Format;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.common.util.CodecSpecificDataUtil;
import io.bidmachine.media3.common.util.Util;
import io.bidmachine.media3.container.NalUnitUtil;
import io.bidmachine.media3.extractor.ts.i0;
import java.util.Collections;

/* JADX INFO: loaded from: classes9.dex */
public final class p implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d0 f62741a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f62742b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f62743c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private io.bidmachine.media3.extractor.k f62744d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private a f62745e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f62746f;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private long f62753m;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean[] f62747g = new boolean[3];

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final u f62748h = new u(32, 128);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final u f62749i = new u(33, 128);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final u f62750j = new u(34, 128);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final u f62751k = new u(39, 128);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final u f62752l = new u(40, 128);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private long f62754n = -9223372036854775807L;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final io.bidmachine.media3.common.util.v f62755o = new io.bidmachine.media3.common.util.v();

    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final io.bidmachine.media3.extractor.k f62756a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private long f62757b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f62758c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f62759d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private long f62760e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f62761f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private boolean f62762g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private boolean f62763h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private boolean f62764i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private boolean f62765j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private long f62766k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private long f62767l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private boolean f62768m;

        public a(io.bidmachine.media3.extractor.k kVar) {
            this.f62756a = kVar;
        }

        private static boolean a(int i10) {
            return (32 <= i10 && i10 <= 35) || i10 == 39;
        }

        private static boolean b(int i10) {
            return i10 < 32 || i10 == 40;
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
        private void c(int i10) {
            long j10 = this.f62767l;
            if (j10 != -9223372036854775807L) {
                long j11 = this.f62757b;
                long j12 = this.f62766k;
                if (j11 == j12) {
                    return;
                }
                boolean z10 = this.f62768m;
                this.f62756a.sampleMetadata(j10, z10 ? 1 : 0, (int) (j11 - j12), i10, null);
            }
        }

        public void endNalUnit(long j10, int i10, boolean z10) {
            if (this.f62765j && this.f62762g) {
                this.f62768m = this.f62758c;
                this.f62765j = false;
            } else if (this.f62763h || this.f62762g) {
                if (z10 && this.f62764i) {
                    c(i10 + ((int) (j10 - this.f62757b)));
                }
                this.f62766k = this.f62757b;
                this.f62767l = this.f62760e;
                this.f62768m = this.f62758c;
                this.f62764i = true;
            }
        }

        public void readNalUnitData(byte[] bArr, int i10, int i11) {
            if (this.f62761f) {
                int i12 = this.f62759d;
                int i13 = (i10 + 2) - i12;
                if (i13 >= i11) {
                    this.f62759d = i12 + (i11 - i10);
                } else {
                    this.f62762g = (bArr[i13] & 128) != 0;
                    this.f62761f = false;
                }
            }
        }

        public void reset() {
            this.f62761f = false;
            this.f62762g = false;
            this.f62763h = false;
            this.f62764i = false;
            this.f62765j = false;
        }

        public void startNalUnit(long j10, int i10, int i11, long j11, boolean z10) {
            this.f62762g = false;
            this.f62763h = false;
            this.f62760e = j11;
            this.f62759d = 0;
            this.f62757b = j10;
            if (!b(i11)) {
                if (this.f62764i && !this.f62765j) {
                    if (z10) {
                        c(i10);
                    }
                    this.f62764i = false;
                }
                if (a(i11)) {
                    this.f62763h = !this.f62765j;
                    this.f62765j = true;
                }
            }
            boolean z11 = i11 >= 16 && i11 <= 21;
            this.f62758c = z11;
            this.f62761f = z11 || i11 <= 9;
        }
    }

    public p(d0 d0Var, String str) {
        this.f62741a = d0Var;
        this.f62742b = str;
    }

    private void a() {
        Assertions.checkStateNotNull(this.f62744d);
        Util.castNonNull(this.f62745e);
    }

    private void b(long j10, int i10, int i11, long j11) {
        this.f62745e.endNalUnit(j10, i10, this.f62746f);
        if (!this.f62746f) {
            this.f62748h.endNalUnit(i11);
            this.f62749i.endNalUnit(i11);
            this.f62750j.endNalUnit(i11);
            if (this.f62748h.isCompleted() && this.f62749i.isCompleted() && this.f62750j.isCompleted()) {
                Format formatD = d(this.f62743c, this.f62748h, this.f62749i, this.f62750j, this.f62742b);
                this.f62744d.format(formatD);
                Preconditions.checkState(formatD.f57311q != -1);
                this.f62741a.setReorderingQueueSize(formatD.f57311q);
                this.f62746f = true;
            }
        }
        if (this.f62751k.endNalUnit(i11)) {
            u uVar = this.f62751k;
            this.f62755o.reset(this.f62751k.f62838d, NalUnitUtil.unescapeStream(uVar.f62838d, uVar.f62839e));
            this.f62755o.skipBytes(5);
            this.f62741a.consume(j11, this.f62755o);
        }
        if (this.f62752l.endNalUnit(i11)) {
            u uVar2 = this.f62752l;
            this.f62755o.reset(this.f62752l.f62838d, NalUnitUtil.unescapeStream(uVar2.f62838d, uVar2.f62839e));
            this.f62755o.skipBytes(5);
            this.f62741a.consume(j11, this.f62755o);
        }
    }

    private void c(byte[] bArr, int i10, int i11) {
        this.f62745e.readNalUnitData(bArr, i10, i11);
        if (!this.f62746f) {
            this.f62748h.appendToNalUnit(bArr, i10, i11);
            this.f62749i.appendToNalUnit(bArr, i10, i11);
            this.f62750j.appendToNalUnit(bArr, i10, i11);
        }
        this.f62751k.appendToNalUnit(bArr, i10, i11);
        this.f62752l.appendToNalUnit(bArr, i10, i11);
    }

    private static Format d(String str, u uVar, u uVar2, u uVar3, String str2) {
        int i10 = uVar.f62839e;
        byte[] bArr = new byte[uVar2.f62839e + i10 + uVar3.f62839e];
        System.arraycopy(uVar.f62838d, 0, bArr, 0, i10);
        System.arraycopy(uVar2.f62838d, 0, bArr, uVar.f62839e, uVar2.f62839e);
        System.arraycopy(uVar3.f62838d, 0, bArr, uVar.f62839e + uVar2.f62839e, uVar3.f62839e);
        NalUnitUtil.h h265SpsNalUnit = NalUnitUtil.parseH265SpsNalUnit(uVar2.f62838d, 3, uVar2.f62839e, null);
        NalUnitUtil.c cVar = h265SpsNalUnit.f58191c;
        return new Format.b().setId(str).setContainerMimeType(str2).setSampleMimeType("video/hevc").setCodecs(cVar != null ? CodecSpecificDataUtil.buildHevcCodecString(cVar.f58165a, cVar.f58166b, cVar.f58167c, cVar.f58168d, cVar.f58169e, cVar.f58170f) : null).setWidth(h265SpsNalUnit.f58196h).setHeight(h265SpsNalUnit.f58197i).setColorInfo(new ColorInfo.b().setColorSpace(h265SpsNalUnit.f58200l).setColorRange(h265SpsNalUnit.f58201m).setColorTransfer(h265SpsNalUnit.f58202n).setLumaBitdepth(h265SpsNalUnit.f58193e + 8).setChromaBitdepth(h265SpsNalUnit.f58194f + 8).build()).setPixelWidthHeightRatio(h265SpsNalUnit.f58198j).setMaxNumReorderSamples(h265SpsNalUnit.f58199k).setMaxSubLayers(h265SpsNalUnit.f58190b + 1).setInitializationData(Collections.singletonList(bArr)).build();
    }

    private void e(long j10, int i10, int i11, long j11) {
        this.f62745e.startNalUnit(j10, i10, i11, j11, this.f62746f);
        if (!this.f62746f) {
            this.f62748h.startNalUnit(i11);
            this.f62749i.startNalUnit(i11);
            this.f62750j.startNalUnit(i11);
        }
        this.f62751k.startNalUnit(i11);
        this.f62752l.startNalUnit(i11);
    }

    @Override // io.bidmachine.media3.extractor.ts.l
    public void consume(io.bidmachine.media3.common.util.v vVar) {
        int i10;
        a();
        while (vVar.bytesLeft() > 0) {
            int position = vVar.getPosition();
            int iLimit = vVar.limit();
            byte[] data = vVar.getData();
            this.f62753m += (long) vVar.bytesLeft();
            this.f62744d.sampleData(vVar, vVar.bytesLeft());
            while (position < iLimit) {
                int iFindNalUnit = NalUnitUtil.findNalUnit(data, position, iLimit, this.f62747g);
                if (iFindNalUnit == iLimit) {
                    c(data, position, iLimit);
                    return;
                }
                int h265NalUnitType = NalUnitUtil.getH265NalUnitType(data, iFindNalUnit);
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
                long j10 = this.f62753m - ((long) i14);
                b(j10, i14, i13 < 0 ? -i13 : 0, this.f62754n);
                e(j10, i14, h265NalUnitType, this.f62754n);
                position = i11 + i12;
            }
        }
    }

    @Override // io.bidmachine.media3.extractor.ts.l
    public void createTracks(e8.g gVar, i0.d dVar) {
        dVar.generateNewId();
        this.f62743c = dVar.getFormatId();
        io.bidmachine.media3.extractor.k kVarTrack = gVar.track(dVar.getTrackId(), 2);
        this.f62744d = kVarTrack;
        this.f62745e = new a(kVarTrack);
        this.f62741a.createTracks(gVar, dVar);
    }

    @Override // io.bidmachine.media3.extractor.ts.l
    public void packetFinished(boolean z10) {
        a();
        if (z10) {
            this.f62741a.flush();
            b(this.f62753m, 0, 0, this.f62754n);
            e(this.f62753m, 0, 48, this.f62754n);
        }
    }

    @Override // io.bidmachine.media3.extractor.ts.l
    public void packetStarted(long j10, int i10) {
        this.f62754n = j10;
    }

    @Override // io.bidmachine.media3.extractor.ts.l
    public void seek() {
        this.f62753m = 0L;
        this.f62754n = -9223372036854775807L;
        NalUnitUtil.clearPrefixFlags(this.f62747g);
        this.f62748h.reset();
        this.f62749i.reset();
        this.f62750j.reset();
        this.f62751k.reset();
        this.f62752l.reset();
        this.f62741a.clear();
        a aVar = this.f62745e;
        if (aVar != null) {
            aVar.reset();
        }
    }
}
