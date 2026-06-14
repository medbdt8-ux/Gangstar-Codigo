package com.google.android.exoplayer2.extractor.ts;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.extractor.ts.g0;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.CodecSpecificDataUtil;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.NalUnitUtil;
import com.google.android.exoplayer2.util.Util;
import java.util.Collections;

/* JADX INFO: loaded from: classes5.dex */
public final class p implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b0 f22743a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f22744b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private com.google.android.exoplayer2.extractor.h f22745c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private a f22746d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f22747e;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private long f22754l;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean[] f22748f = new boolean[3];

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final t f22749g = new t(32, 128);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final t f22750h = new t(33, 128);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final t f22751i = new t(34, 128);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final t f22752j = new t(39, 128);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final t f22753k = new t(40, 128);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private long f22755m = -9223372036854775807L;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final com.google.android.exoplayer2.util.q f22756n = new com.google.android.exoplayer2.util.q();

    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final com.google.android.exoplayer2.extractor.h f22757a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private long f22758b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f22759c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f22760d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private long f22761e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f22762f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private boolean f22763g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private boolean f22764h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private boolean f22765i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private boolean f22766j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private long f22767k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private long f22768l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private boolean f22769m;

        public a(com.google.android.exoplayer2.extractor.h hVar) {
            this.f22757a = hVar;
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
            long j10 = this.f22768l;
            if (j10 == -9223372036854775807L) {
                return;
            }
            boolean z10 = this.f22769m;
            this.f22757a.sampleMetadata(j10, z10 ? 1 : 0, (int) (this.f22758b - this.f22767k), i10, null);
        }

        public void endNalUnit(long j10, int i10, boolean z10) {
            if (this.f22766j && this.f22763g) {
                this.f22769m = this.f22759c;
                this.f22766j = false;
            } else if (this.f22764h || this.f22763g) {
                if (z10 && this.f22765i) {
                    c(i10 + ((int) (j10 - this.f22758b)));
                }
                this.f22767k = this.f22758b;
                this.f22768l = this.f22761e;
                this.f22769m = this.f22759c;
                this.f22765i = true;
            }
        }

        public void readNalUnitData(byte[] bArr, int i10, int i11) {
            if (this.f22762f) {
                int i12 = this.f22760d;
                int i13 = (i10 + 2) - i12;
                if (i13 >= i11) {
                    this.f22760d = i12 + (i11 - i10);
                } else {
                    this.f22763g = (bArr[i13] & 128) != 0;
                    this.f22762f = false;
                }
            }
        }

        public void reset() {
            this.f22762f = false;
            this.f22763g = false;
            this.f22764h = false;
            this.f22765i = false;
            this.f22766j = false;
        }

        public void startNalUnit(long j10, int i10, int i11, long j11, boolean z10) {
            this.f22763g = false;
            this.f22764h = false;
            this.f22761e = j11;
            this.f22760d = 0;
            this.f22758b = j10;
            if (!b(i11)) {
                if (this.f22765i && !this.f22766j) {
                    if (z10) {
                        c(i10);
                    }
                    this.f22765i = false;
                }
                if (a(i11)) {
                    this.f22764h = !this.f22766j;
                    this.f22766j = true;
                }
            }
            boolean z11 = i11 >= 16 && i11 <= 21;
            this.f22759c = z11;
            this.f22762f = z11 || i11 <= 9;
        }
    }

    public p(b0 b0Var) {
        this.f22743a = b0Var;
    }

    private void a() {
        Assertions.checkStateNotNull(this.f22745c);
        Util.castNonNull(this.f22746d);
    }

    private void b(long j10, int i10, int i11, long j11) {
        this.f22746d.endNalUnit(j10, i10, this.f22747e);
        if (!this.f22747e) {
            this.f22749g.endNalUnit(i11);
            this.f22750h.endNalUnit(i11);
            this.f22751i.endNalUnit(i11);
            if (this.f22749g.isCompleted() && this.f22750h.isCompleted() && this.f22751i.isCompleted()) {
                this.f22745c.format(d(this.f22744b, this.f22749g, this.f22750h, this.f22751i));
                this.f22747e = true;
            }
        }
        if (this.f22752j.endNalUnit(i11)) {
            t tVar = this.f22752j;
            this.f22756n.reset(this.f22752j.f22812d, NalUnitUtil.unescapeStream(tVar.f22812d, tVar.f22813e));
            this.f22756n.skipBytes(5);
            this.f22743a.consume(j11, this.f22756n);
        }
        if (this.f22753k.endNalUnit(i11)) {
            t tVar2 = this.f22753k;
            this.f22756n.reset(this.f22753k.f22812d, NalUnitUtil.unescapeStream(tVar2.f22812d, tVar2.f22813e));
            this.f22756n.skipBytes(5);
            this.f22743a.consume(j11, this.f22756n);
        }
    }

    private void c(byte[] bArr, int i10, int i11) {
        this.f22746d.readNalUnitData(bArr, i10, i11);
        if (!this.f22747e) {
            this.f22749g.appendToNalUnit(bArr, i10, i11);
            this.f22750h.appendToNalUnit(bArr, i10, i11);
            this.f22751i.appendToNalUnit(bArr, i10, i11);
        }
        this.f22752j.appendToNalUnit(bArr, i10, i11);
        this.f22753k.appendToNalUnit(bArr, i10, i11);
    }

    private static Format d(String str, t tVar, t tVar2, t tVar3) {
        int i10 = tVar.f22813e;
        byte[] bArr = new byte[tVar2.f22813e + i10 + tVar3.f22813e];
        int i11 = 0;
        System.arraycopy(tVar.f22812d, 0, bArr, 0, i10);
        System.arraycopy(tVar2.f22812d, 0, bArr, tVar.f22813e, tVar2.f22813e);
        System.arraycopy(tVar3.f22812d, 0, bArr, tVar.f22813e + tVar2.f22813e, tVar3.f22813e);
        com.google.android.exoplayer2.util.r rVar = new com.google.android.exoplayer2.util.r(tVar2.f22812d, 0, tVar2.f22813e);
        rVar.skipBits(44);
        int bits = rVar.readBits(3);
        rVar.skipBit();
        int bits2 = rVar.readBits(2);
        boolean bit = rVar.readBit();
        int bits3 = rVar.readBits(5);
        int i12 = 0;
        int i13 = 0;
        while (true) {
            if (i13 >= 32) {
                break;
            }
            if (rVar.readBit()) {
                i12 |= 1 << i13;
            }
            i13++;
        }
        int[] iArr = new int[6];
        for (int i14 = 0; i14 < 6; i14++) {
            iArr[i14] = rVar.readBits(8);
        }
        int bits4 = rVar.readBits(8);
        for (int i15 = 0; i15 < bits; i15++) {
            if (rVar.readBit()) {
                i11 += 89;
            }
            if (rVar.readBit()) {
                i11 += 8;
            }
        }
        rVar.skipBits(i11);
        if (bits > 0) {
            rVar.skipBits((8 - bits) * 2);
        }
        rVar.readUnsignedExpGolombCodedInt();
        int unsignedExpGolombCodedInt = rVar.readUnsignedExpGolombCodedInt();
        if (unsignedExpGolombCodedInt == 3) {
            rVar.skipBit();
        }
        int unsignedExpGolombCodedInt2 = rVar.readUnsignedExpGolombCodedInt();
        int unsignedExpGolombCodedInt3 = rVar.readUnsignedExpGolombCodedInt();
        if (rVar.readBit()) {
            int unsignedExpGolombCodedInt4 = rVar.readUnsignedExpGolombCodedInt();
            int unsignedExpGolombCodedInt5 = rVar.readUnsignedExpGolombCodedInt();
            int unsignedExpGolombCodedInt6 = rVar.readUnsignedExpGolombCodedInt();
            int unsignedExpGolombCodedInt7 = rVar.readUnsignedExpGolombCodedInt();
            unsignedExpGolombCodedInt2 -= ((unsignedExpGolombCodedInt == 1 || unsignedExpGolombCodedInt == 2) ? 2 : 1) * (unsignedExpGolombCodedInt4 + unsignedExpGolombCodedInt5);
            unsignedExpGolombCodedInt3 -= (unsignedExpGolombCodedInt == 1 ? 2 : 1) * (unsignedExpGolombCodedInt6 + unsignedExpGolombCodedInt7);
        }
        rVar.readUnsignedExpGolombCodedInt();
        rVar.readUnsignedExpGolombCodedInt();
        int unsignedExpGolombCodedInt8 = rVar.readUnsignedExpGolombCodedInt();
        for (int i16 = rVar.readBit() ? 0 : bits; i16 <= bits; i16++) {
            rVar.readUnsignedExpGolombCodedInt();
            rVar.readUnsignedExpGolombCodedInt();
            rVar.readUnsignedExpGolombCodedInt();
        }
        rVar.readUnsignedExpGolombCodedInt();
        rVar.readUnsignedExpGolombCodedInt();
        rVar.readUnsignedExpGolombCodedInt();
        rVar.readUnsignedExpGolombCodedInt();
        rVar.readUnsignedExpGolombCodedInt();
        rVar.readUnsignedExpGolombCodedInt();
        if (rVar.readBit() && rVar.readBit()) {
            e(rVar);
        }
        rVar.skipBits(2);
        if (rVar.readBit()) {
            rVar.skipBits(8);
            rVar.readUnsignedExpGolombCodedInt();
            rVar.readUnsignedExpGolombCodedInt();
            rVar.skipBit();
        }
        f(rVar);
        if (rVar.readBit()) {
            for (int i17 = 0; i17 < rVar.readUnsignedExpGolombCodedInt(); i17++) {
                rVar.skipBits(unsignedExpGolombCodedInt8 + 5);
            }
        }
        rVar.skipBits(2);
        float f10 = 1.0f;
        if (rVar.readBit()) {
            if (rVar.readBit()) {
                int bits5 = rVar.readBits(8);
                if (bits5 == 255) {
                    int bits6 = rVar.readBits(16);
                    int bits7 = rVar.readBits(16);
                    if (bits6 != 0 && bits7 != 0) {
                        f10 = bits6 / bits7;
                    }
                } else {
                    float[] fArr = NalUnitUtil.f25238b;
                    if (bits5 < fArr.length) {
                        f10 = fArr[bits5];
                    } else {
                        Log.w("H265Reader", "Unexpected aspect_ratio_idc value: " + bits5);
                    }
                }
            }
            if (rVar.readBit()) {
                rVar.skipBit();
            }
            if (rVar.readBit()) {
                rVar.skipBits(4);
                if (rVar.readBit()) {
                    rVar.skipBits(24);
                }
            }
            if (rVar.readBit()) {
                rVar.readUnsignedExpGolombCodedInt();
                rVar.readUnsignedExpGolombCodedInt();
            }
            rVar.skipBit();
            if (rVar.readBit()) {
                unsignedExpGolombCodedInt3 *= 2;
            }
        }
        return new Format.b().setId(str).setSampleMimeType("video/hevc").setCodecs(CodecSpecificDataUtil.buildHevcCodecString(bits2, bit, bits3, i12, iArr, bits4)).setWidth(unsignedExpGolombCodedInt2).setHeight(unsignedExpGolombCodedInt3).setPixelWidthHeightRatio(f10).setInitializationData(Collections.singletonList(bArr)).build();
    }

    private static void e(com.google.android.exoplayer2.util.r rVar) {
        for (int i10 = 0; i10 < 4; i10++) {
            int i11 = 0;
            while (i11 < 6) {
                int i12 = 1;
                if (rVar.readBit()) {
                    int iMin = Math.min(64, 1 << ((i10 << 1) + 4));
                    if (i10 > 1) {
                        rVar.readSignedExpGolombCodedInt();
                    }
                    for (int i13 = 0; i13 < iMin; i13++) {
                        rVar.readSignedExpGolombCodedInt();
                    }
                } else {
                    rVar.readUnsignedExpGolombCodedInt();
                }
                if (i10 == 3) {
                    i12 = 3;
                }
                i11 += i12;
            }
        }
    }

    private static void f(com.google.android.exoplayer2.util.r rVar) {
        int unsignedExpGolombCodedInt = rVar.readUnsignedExpGolombCodedInt();
        boolean bit = false;
        int i10 = 0;
        for (int i11 = 0; i11 < unsignedExpGolombCodedInt; i11++) {
            if (i11 != 0) {
                bit = rVar.readBit();
            }
            if (bit) {
                rVar.skipBit();
                rVar.readUnsignedExpGolombCodedInt();
                for (int i12 = 0; i12 <= i10; i12++) {
                    if (rVar.readBit()) {
                        rVar.skipBit();
                    }
                }
            } else {
                int unsignedExpGolombCodedInt2 = rVar.readUnsignedExpGolombCodedInt();
                int unsignedExpGolombCodedInt3 = rVar.readUnsignedExpGolombCodedInt();
                int i13 = unsignedExpGolombCodedInt2 + unsignedExpGolombCodedInt3;
                for (int i14 = 0; i14 < unsignedExpGolombCodedInt2; i14++) {
                    rVar.readUnsignedExpGolombCodedInt();
                    rVar.skipBit();
                }
                for (int i15 = 0; i15 < unsignedExpGolombCodedInt3; i15++) {
                    rVar.readUnsignedExpGolombCodedInt();
                    rVar.skipBit();
                }
                i10 = i13;
            }
        }
    }

    private void g(long j10, int i10, int i11, long j11) {
        this.f22746d.startNalUnit(j10, i10, i11, j11, this.f22747e);
        if (!this.f22747e) {
            this.f22749g.startNalUnit(i11);
            this.f22750h.startNalUnit(i11);
            this.f22751i.startNalUnit(i11);
        }
        this.f22752j.startNalUnit(i11);
        this.f22753k.startNalUnit(i11);
    }

    @Override // com.google.android.exoplayer2.extractor.ts.l
    public void consume(com.google.android.exoplayer2.util.q qVar) {
        a();
        while (qVar.bytesLeft() > 0) {
            int position = qVar.getPosition();
            int iLimit = qVar.limit();
            byte[] data = qVar.getData();
            this.f22754l += (long) qVar.bytesLeft();
            this.f22745c.sampleData(qVar, qVar.bytesLeft());
            while (position < iLimit) {
                int iFindNalUnit = NalUnitUtil.findNalUnit(data, position, iLimit, this.f22748f);
                if (iFindNalUnit == iLimit) {
                    c(data, position, iLimit);
                    return;
                }
                int h265NalUnitType = NalUnitUtil.getH265NalUnitType(data, iFindNalUnit);
                int i10 = iFindNalUnit - position;
                if (i10 > 0) {
                    c(data, position, iFindNalUnit);
                }
                int i11 = iLimit - iFindNalUnit;
                long j10 = this.f22754l - ((long) i11);
                b(j10, i11, i10 < 0 ? -i10 : 0, this.f22755m);
                g(j10, i11, h265NalUnitType, this.f22755m);
                position = iFindNalUnit + 3;
            }
        }
    }

    @Override // com.google.android.exoplayer2.extractor.ts.l
    public void createTracks(l2.h hVar, g0.d dVar) {
        dVar.generateNewId();
        this.f22744b = dVar.getFormatId();
        com.google.android.exoplayer2.extractor.h hVarTrack = hVar.track(dVar.getTrackId(), 2);
        this.f22745c = hVarTrack;
        this.f22746d = new a(hVarTrack);
        this.f22743a.createTracks(hVar, dVar);
    }

    @Override // com.google.android.exoplayer2.extractor.ts.l
    public void packetFinished() {
    }

    @Override // com.google.android.exoplayer2.extractor.ts.l
    public void packetStarted(long j10, int i10) {
        if (j10 != -9223372036854775807L) {
            this.f22755m = j10;
        }
    }

    @Override // com.google.android.exoplayer2.extractor.ts.l
    public void seek() {
        this.f22754l = 0L;
        this.f22755m = -9223372036854775807L;
        NalUnitUtil.clearPrefixFlags(this.f22748f);
        this.f22749g.reset();
        this.f22750h.reset();
        this.f22751i.reset();
        this.f22752j.reset();
        this.f22753k.reset();
        a aVar = this.f22746d;
        if (aVar != null) {
            aVar.reset();
        }
    }
}
