package io.odeeo.internal.r;

import androidx.annotation.Nullable;
import io.odeeo.internal.d.t;
import io.odeeo.internal.r.d0;
import io.odeeo.internal.s0.g0;
import java.util.Collections;

/* JADX INFO: loaded from: classes10.dex */
public final class n implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final z f74471a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f74472b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public io.odeeo.internal.i.x f74473c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public a f74474d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f74475e;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f74482l;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean[] f74476f = new boolean[3];

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final r f74477g = new r(32, 128);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final r f74478h = new r(33, 128);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final r f74479i = new r(34, 128);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final r f74480j = new r(39, 128);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final r f74481k = new r(40, 128);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f74483m = -9223372036854775807L;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final io.odeeo.internal.s0.x f74484n = new io.odeeo.internal.s0.x();

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final io.odeeo.internal.i.x f74485a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public long f74486b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f74487c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f74488d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public long f74489e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f74490f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public boolean f74491g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public boolean f74492h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public boolean f74493i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public boolean f74494j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public long f74495k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public long f74496l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public boolean f74497m;

        public a(io.odeeo.internal.i.x xVar) {
            this.f74485a = xVar;
        }

        public static boolean a(int i10) {
            return (32 <= i10 && i10 <= 35) || i10 == 39;
        }

        public static boolean b(int i10) {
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
        public final void c(int i10) {
            long j10 = this.f74496l;
            if (j10 == -9223372036854775807L) {
                return;
            }
            boolean z10 = this.f74497m;
            this.f74485a.sampleMetadata(j10, z10 ? 1 : 0, (int) (this.f74486b - this.f74495k), i10, null);
        }

        public void endNalUnit(long j10, int i10, boolean z10) {
            if (this.f74494j && this.f74491g) {
                this.f74497m = this.f74487c;
                this.f74494j = false;
            } else if (this.f74492h || this.f74491g) {
                if (z10 && this.f74493i) {
                    c(i10 + ((int) (j10 - this.f74486b)));
                }
                this.f74495k = this.f74486b;
                this.f74496l = this.f74489e;
                this.f74497m = this.f74487c;
                this.f74493i = true;
            }
        }

        public void readNalUnitData(byte[] bArr, int i10, int i11) {
            if (this.f74490f) {
                int i12 = this.f74488d;
                int i13 = (i10 + 2) - i12;
                if (i13 >= i11) {
                    this.f74488d = i12 + (i11 - i10);
                } else {
                    this.f74491g = (bArr[i13] & 128) != 0;
                    this.f74490f = false;
                }
            }
        }

        public void reset() {
            this.f74490f = false;
            this.f74491g = false;
            this.f74492h = false;
            this.f74493i = false;
            this.f74494j = false;
        }

        public void startNalUnit(long j10, int i10, int i11, long j11, boolean z10) {
            this.f74491g = false;
            this.f74492h = false;
            this.f74489e = j11;
            this.f74488d = 0;
            this.f74486b = j10;
            if (!b(i11)) {
                if (this.f74493i && !this.f74494j) {
                    if (z10) {
                        c(i10);
                    }
                    this.f74493i = false;
                }
                if (a(i11)) {
                    this.f74492h = !this.f74494j;
                    this.f74494j = true;
                }
            }
            boolean z11 = i11 >= 16 && i11 <= 21;
            this.f74487c = z11;
            this.f74490f = z11 || i11 <= 9;
        }
    }

    public n(z zVar) {
        this.f74471a = zVar;
    }

    public final void a(byte[] bArr, int i10, int i11) {
        this.f74474d.readNalUnitData(bArr, i10, i11);
        if (!this.f74475e) {
            this.f74477g.appendToNalUnit(bArr, i10, i11);
            this.f74478h.appendToNalUnit(bArr, i10, i11);
            this.f74479i.appendToNalUnit(bArr, i10, i11);
        }
        this.f74480j.appendToNalUnit(bArr, i10, i11);
        this.f74481k.appendToNalUnit(bArr, i10, i11);
    }

    public final void b(long j10, int i10, int i11, long j11) {
        this.f74474d.startNalUnit(j10, i10, i11, j11, this.f74475e);
        if (!this.f74475e) {
            this.f74477g.startNalUnit(i11);
            this.f74478h.startNalUnit(i11);
            this.f74479i.startNalUnit(i11);
        }
        this.f74480j.startNalUnit(i11);
        this.f74481k.startNalUnit(i11);
    }

    @Override // io.odeeo.internal.r.j
    public void consume(io.odeeo.internal.s0.x xVar) {
        a();
        while (xVar.bytesLeft() > 0) {
            int position = xVar.getPosition();
            int iLimit = xVar.limit();
            byte[] data = xVar.getData();
            this.f74482l += (long) xVar.bytesLeft();
            this.f74473c.sampleData(xVar, xVar.bytesLeft());
            while (position < iLimit) {
                int iFindNalUnit = io.odeeo.internal.s0.u.findNalUnit(data, position, iLimit, this.f74476f);
                if (iFindNalUnit == iLimit) {
                    a(data, position, iLimit);
                    return;
                }
                int h265NalUnitType = io.odeeo.internal.s0.u.getH265NalUnitType(data, iFindNalUnit);
                int i10 = iFindNalUnit - position;
                if (i10 > 0) {
                    a(data, position, iFindNalUnit);
                }
                int i11 = iLimit - iFindNalUnit;
                long j10 = this.f74482l - ((long) i11);
                a(j10, i11, i10 < 0 ? -i10 : 0, this.f74483m);
                b(j10, i11, h265NalUnitType, this.f74483m);
                position = iFindNalUnit + 3;
            }
        }
    }

    @Override // io.odeeo.internal.r.j
    public void createTracks(io.odeeo.internal.i.j jVar, d0.d dVar) {
        dVar.generateNewId();
        this.f74472b = dVar.getFormatId();
        io.odeeo.internal.i.x xVarTrack = jVar.track(dVar.getTrackId(), 2);
        this.f74473c = xVarTrack;
        this.f74474d = new a(xVarTrack);
        this.f74471a.createTracks(jVar, dVar);
    }

    @Override // io.odeeo.internal.r.j
    public void packetFinished() {
    }

    @Override // io.odeeo.internal.r.j
    public void packetStarted(long j10, int i10) {
        if (j10 != -9223372036854775807L) {
            this.f74483m = j10;
        }
    }

    @Override // io.odeeo.internal.r.j
    public void seek() {
        this.f74482l = 0L;
        this.f74483m = -9223372036854775807L;
        io.odeeo.internal.s0.u.clearPrefixFlags(this.f74476f);
        this.f74477g.reset();
        this.f74478h.reset();
        this.f74479i.reset();
        this.f74480j.reset();
        this.f74481k.reset();
        a aVar = this.f74474d;
        if (aVar != null) {
            aVar.reset();
        }
    }

    public static void b(io.odeeo.internal.s0.y yVar) {
        int unsignedExpGolombCodedInt = yVar.readUnsignedExpGolombCodedInt();
        boolean bit = false;
        int i10 = 0;
        for (int i11 = 0; i11 < unsignedExpGolombCodedInt; i11++) {
            if (i11 != 0) {
                bit = yVar.readBit();
            }
            if (bit) {
                yVar.skipBit();
                yVar.readUnsignedExpGolombCodedInt();
                for (int i12 = 0; i12 <= i10; i12++) {
                    if (yVar.readBit()) {
                        yVar.skipBit();
                    }
                }
            } else {
                int unsignedExpGolombCodedInt2 = yVar.readUnsignedExpGolombCodedInt();
                int unsignedExpGolombCodedInt3 = yVar.readUnsignedExpGolombCodedInt();
                int i13 = unsignedExpGolombCodedInt2 + unsignedExpGolombCodedInt3;
                for (int i14 = 0; i14 < unsignedExpGolombCodedInt2; i14++) {
                    yVar.readUnsignedExpGolombCodedInt();
                    yVar.skipBit();
                }
                for (int i15 = 0; i15 < unsignedExpGolombCodedInt3; i15++) {
                    yVar.readUnsignedExpGolombCodedInt();
                    yVar.skipBit();
                }
                i10 = i13;
            }
        }
    }

    public final void a(long j10, int i10, int i11, long j11) {
        this.f74474d.endNalUnit(j10, i10, this.f74475e);
        if (!this.f74475e) {
            this.f74477g.endNalUnit(i11);
            this.f74478h.endNalUnit(i11);
            this.f74479i.endNalUnit(i11);
            if (this.f74477g.isCompleted() && this.f74478h.isCompleted() && this.f74479i.isCompleted()) {
                this.f74473c.format(a(this.f74472b, this.f74477g, this.f74478h, this.f74479i));
                this.f74475e = true;
            }
        }
        if (this.f74480j.endNalUnit(i11)) {
            r rVar = this.f74480j;
            this.f74484n.reset(this.f74480j.f74540d, io.odeeo.internal.s0.u.unescapeStream(rVar.f74540d, rVar.f74541e));
            this.f74484n.skipBytes(5);
            this.f74471a.consume(j11, this.f74484n);
        }
        if (this.f74481k.endNalUnit(i11)) {
            r rVar2 = this.f74481k;
            this.f74484n.reset(this.f74481k.f74540d, io.odeeo.internal.s0.u.unescapeStream(rVar2.f74540d, rVar2.f74541e));
            this.f74484n.skipBytes(5);
            this.f74471a.consume(j11, this.f74484n);
        }
    }

    public static io.odeeo.internal.d.t a(@Nullable String str, r rVar, r rVar2, r rVar3) {
        int i10 = rVar.f74541e;
        byte[] bArr = new byte[rVar2.f74541e + i10 + rVar3.f74541e];
        int i11 = 0;
        System.arraycopy(rVar.f74540d, 0, bArr, 0, i10);
        System.arraycopy(rVar2.f74540d, 0, bArr, rVar.f74541e, rVar2.f74541e);
        System.arraycopy(rVar3.f74540d, 0, bArr, rVar.f74541e + rVar2.f74541e, rVar3.f74541e);
        io.odeeo.internal.s0.y yVar = new io.odeeo.internal.s0.y(rVar2.f74540d, 0, rVar2.f74541e);
        yVar.skipBits(44);
        int bits = yVar.readBits(3);
        yVar.skipBit();
        int bits2 = yVar.readBits(2);
        boolean bit = yVar.readBit();
        int bits3 = yVar.readBits(5);
        int i12 = 0;
        int i13 = 0;
        while (true) {
            if (i13 >= 32) {
                break;
            }
            if (yVar.readBit()) {
                i12 |= 1 << i13;
            }
            i13++;
        }
        int[] iArr = new int[6];
        for (int i14 = 0; i14 < 6; i14++) {
            iArr[i14] = yVar.readBits(8);
        }
        int bits4 = yVar.readBits(8);
        for (int i15 = 0; i15 < bits; i15++) {
            if (yVar.readBit()) {
                i11 += 89;
            }
            if (yVar.readBit()) {
                i11 += 8;
            }
        }
        yVar.skipBits(i11);
        if (bits > 0) {
            yVar.skipBits((8 - bits) * 2);
        }
        yVar.readUnsignedExpGolombCodedInt();
        int unsignedExpGolombCodedInt = yVar.readUnsignedExpGolombCodedInt();
        if (unsignedExpGolombCodedInt == 3) {
            yVar.skipBit();
        }
        int unsignedExpGolombCodedInt2 = yVar.readUnsignedExpGolombCodedInt();
        int unsignedExpGolombCodedInt3 = yVar.readUnsignedExpGolombCodedInt();
        if (yVar.readBit()) {
            int unsignedExpGolombCodedInt4 = yVar.readUnsignedExpGolombCodedInt();
            int unsignedExpGolombCodedInt5 = yVar.readUnsignedExpGolombCodedInt();
            int unsignedExpGolombCodedInt6 = yVar.readUnsignedExpGolombCodedInt();
            int unsignedExpGolombCodedInt7 = yVar.readUnsignedExpGolombCodedInt();
            unsignedExpGolombCodedInt2 -= ((unsignedExpGolombCodedInt == 1 || unsignedExpGolombCodedInt == 2) ? 2 : 1) * (unsignedExpGolombCodedInt4 + unsignedExpGolombCodedInt5);
            unsignedExpGolombCodedInt3 -= (unsignedExpGolombCodedInt == 1 ? 2 : 1) * (unsignedExpGolombCodedInt6 + unsignedExpGolombCodedInt7);
        }
        yVar.readUnsignedExpGolombCodedInt();
        yVar.readUnsignedExpGolombCodedInt();
        int unsignedExpGolombCodedInt8 = yVar.readUnsignedExpGolombCodedInt();
        for (int i16 = yVar.readBit() ? 0 : bits; i16 <= bits; i16++) {
            yVar.readUnsignedExpGolombCodedInt();
            yVar.readUnsignedExpGolombCodedInt();
            yVar.readUnsignedExpGolombCodedInt();
        }
        yVar.readUnsignedExpGolombCodedInt();
        yVar.readUnsignedExpGolombCodedInt();
        yVar.readUnsignedExpGolombCodedInt();
        yVar.readUnsignedExpGolombCodedInt();
        yVar.readUnsignedExpGolombCodedInt();
        yVar.readUnsignedExpGolombCodedInt();
        if (yVar.readBit() && yVar.readBit()) {
            a(yVar);
        }
        yVar.skipBits(2);
        if (yVar.readBit()) {
            yVar.skipBits(8);
            yVar.readUnsignedExpGolombCodedInt();
            yVar.readUnsignedExpGolombCodedInt();
            yVar.skipBit();
        }
        b(yVar);
        if (yVar.readBit()) {
            for (int i17 = 0; i17 < yVar.readUnsignedExpGolombCodedInt(); i17++) {
                yVar.skipBits(unsignedExpGolombCodedInt8 + 5);
            }
        }
        yVar.skipBits(2);
        float f10 = 1.0f;
        if (yVar.readBit()) {
            if (yVar.readBit()) {
                int bits5 = yVar.readBits(8);
                if (bits5 == 255) {
                    int bits6 = yVar.readBits(16);
                    int bits7 = yVar.readBits(16);
                    if (bits6 != 0 && bits7 != 0) {
                        f10 = bits6 / bits7;
                    }
                } else {
                    float[] fArr = io.odeeo.internal.s0.u.f74947b;
                    if (bits5 < fArr.length) {
                        f10 = fArr[bits5];
                    } else {
                        io.odeeo.internal.s0.p.w("H265Reader", "Unexpected aspect_ratio_idc value: " + bits5);
                    }
                }
            }
            if (yVar.readBit()) {
                yVar.skipBit();
            }
            if (yVar.readBit()) {
                yVar.skipBits(4);
                if (yVar.readBit()) {
                    yVar.skipBits(24);
                }
            }
            if (yVar.readBit()) {
                yVar.readUnsignedExpGolombCodedInt();
                yVar.readUnsignedExpGolombCodedInt();
            }
            yVar.skipBit();
            if (yVar.readBit()) {
                unsignedExpGolombCodedInt3 *= 2;
            }
        }
        return new t.b().setId(str).setSampleMimeType("video/hevc").setCodecs(io.odeeo.internal.s0.e.buildHevcCodecString(bits2, bit, bits3, i12, iArr, bits4)).setWidth(unsignedExpGolombCodedInt2).setHeight(unsignedExpGolombCodedInt3).setPixelWidthHeightRatio(f10).setInitializationData(Collections.singletonList(bArr)).build();
    }

    public static void a(io.odeeo.internal.s0.y yVar) {
        for (int i10 = 0; i10 < 4; i10++) {
            int i11 = 0;
            while (i11 < 6) {
                int i12 = 1;
                if (!yVar.readBit()) {
                    yVar.readUnsignedExpGolombCodedInt();
                } else {
                    int iMin = Math.min(64, 1 << ((i10 << 1) + 4));
                    if (i10 > 1) {
                        yVar.readSignedExpGolombCodedInt();
                    }
                    for (int i13 = 0; i13 < iMin; i13++) {
                        yVar.readSignedExpGolombCodedInt();
                    }
                }
                if (i10 == 3) {
                    i12 = 3;
                }
                i11 += i12;
            }
        }
    }

    public final void a() {
        io.odeeo.internal.s0.a.checkStateNotNull(this.f74473c);
        g0.castNonNull(this.f74474d);
    }
}
