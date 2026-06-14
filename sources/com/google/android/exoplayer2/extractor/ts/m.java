package com.google.android.exoplayer2.extractor.ts;

import com.google.android.exoplayer2.extractor.ts.g0;
import com.google.android.exoplayer2.util.NalUnitUtil;
import java.util.Arrays;

/* JADX INFO: loaded from: classes5.dex */
public final class m implements l {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final double[] f22646q = {23.976023976023978d, 24.0d, 25.0d, 29.97002997002997d, 30.0d, 50.0d, 59.94005994005994d, 60.0d};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f22647a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private com.google.android.exoplayer2.extractor.h f22648b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final h0 f22649c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.android.exoplayer2.util.q f22650d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final t f22651e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean[] f22652f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final a f22653g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f22654h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f22655i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f22656j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f22657k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private long f22658l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private long f22659m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private long f22660n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f22661o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f22662p;

    private static final class a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final byte[] f22663e = {0, 0, 1};

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f22664a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f22665b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f22666c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public byte[] f22667d;

        public a(int i10) {
            this.f22667d = new byte[i10];
        }

        public void onData(byte[] bArr, int i10, int i11) {
            if (this.f22664a) {
                int i12 = i11 - i10;
                byte[] bArr2 = this.f22667d;
                int length = bArr2.length;
                int i13 = this.f22665b;
                if (length < i13 + i12) {
                    this.f22667d = Arrays.copyOf(bArr2, (i13 + i12) * 2);
                }
                System.arraycopy(bArr, i10, this.f22667d, this.f22665b, i12);
                this.f22665b += i12;
            }
        }

        public boolean onStartCode(int i10, int i11) {
            if (this.f22664a) {
                int i12 = this.f22665b - i11;
                this.f22665b = i12;
                if (this.f22666c != 0 || i10 != 181) {
                    this.f22664a = false;
                    return true;
                }
                this.f22666c = i12;
            } else if (i10 == 179) {
                this.f22664a = true;
            }
            byte[] bArr = f22663e;
            onData(bArr, 0, bArr.length);
            return false;
        }

        public void reset() {
            this.f22664a = false;
            this.f22665b = 0;
            this.f22666c = 0;
        }
    }

    public m() {
        this(null);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0098  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static android.util.Pair a(com.google.android.exoplayer2.extractor.ts.m.a r8, java.lang.String r9) {
        /*
            byte[] r0 = r8.f22667d
            int r1 = r8.f22665b
            byte[] r0 = java.util.Arrays.copyOf(r0, r1)
            r1 = 4
            r2 = r0[r1]
            r2 = r2 & 255(0xff, float:3.57E-43)
            r3 = 5
            r4 = r0[r3]
            r5 = r4 & 255(0xff, float:3.57E-43)
            r6 = 6
            r6 = r0[r6]
            r6 = r6 & 255(0xff, float:3.57E-43)
            int r2 = r2 << r1
            int r5 = r5 >> r1
            r2 = r2 | r5
            r4 = r4 & 15
            int r4 = r4 << 8
            r4 = r4 | r6
            r5 = 7
            r6 = r0[r5]
            r6 = r6 & 240(0xf0, float:3.36E-43)
            int r6 = r6 >> r1
            r7 = 2
            if (r6 == r7) goto L3e
            r7 = 3
            if (r6 == r7) goto L38
            if (r6 == r1) goto L30
            r1 = 1065353216(0x3f800000, float:1.0)
            goto L44
        L30:
            int r1 = r4 * 121
            float r1 = (float) r1
            int r6 = r2 * 100
        L35:
            float r6 = (float) r6
            float r1 = r1 / r6
            goto L44
        L38:
            int r1 = r4 * 16
            float r1 = (float) r1
            int r6 = r2 * 9
            goto L35
        L3e:
            int r1 = r4 * 4
            float r1 = (float) r1
            int r6 = r2 * 3
            goto L35
        L44:
            com.google.android.exoplayer2.Format$b r6 = new com.google.android.exoplayer2.Format$b
            r6.<init>()
            com.google.android.exoplayer2.Format$b r9 = r6.setId(r9)
            java.lang.String r6 = "video/mpeg2"
            com.google.android.exoplayer2.Format$b r9 = r9.setSampleMimeType(r6)
            com.google.android.exoplayer2.Format$b r9 = r9.setWidth(r2)
            com.google.android.exoplayer2.Format$b r9 = r9.setHeight(r4)
            com.google.android.exoplayer2.Format$b r9 = r9.setPixelWidthHeightRatio(r1)
            java.util.List r1 = java.util.Collections.singletonList(r0)
            com.google.android.exoplayer2.Format$b r9 = r9.setInitializationData(r1)
            com.google.android.exoplayer2.Format r9 = r9.build()
            r1 = r0[r5]
            r1 = r1 & 15
            int r1 = r1 + (-1)
            if (r1 < 0) goto L98
            double[] r2 = com.google.android.exoplayer2.extractor.ts.m.f22646q
            int r4 = r2.length
            if (r1 >= r4) goto L98
            r1 = r2[r1]
            int r8 = r8.f22666c
            int r8 = r8 + 9
            r8 = r0[r8]
            r0 = r8 & 96
            int r0 = r0 >> r3
            r8 = r8 & 31
            if (r0 == r8) goto L90
            double r3 = (double) r0
            r5 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            double r3 = r3 + r5
            int r8 = r8 + 1
            double r5 = (double) r8
            double r3 = r3 / r5
            double r1 = r1 * r3
        L90:
            r3 = 4696837146684686336(0x412e848000000000, double:1000000.0)
            double r3 = r3 / r1
            long r0 = (long) r3
            goto L9a
        L98:
            r0 = 0
        L9a:
            java.lang.Long r8 = java.lang.Long.valueOf(r0)
            android.util.Pair r8 = android.util.Pair.create(r9, r8)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.extractor.ts.m.a(com.google.android.exoplayer2.extractor.ts.m$a, java.lang.String):android.util.Pair");
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0142  */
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
    @Override // com.google.android.exoplayer2.extractor.ts.l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void consume(com.google.android.exoplayer2.util.q r21) {
        /*
            Method dump skipped, instruction units count: 328
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.extractor.ts.m.consume(com.google.android.exoplayer2.util.q):void");
    }

    @Override // com.google.android.exoplayer2.extractor.ts.l
    public void createTracks(l2.h hVar, g0.d dVar) {
        dVar.generateNewId();
        this.f22647a = dVar.getFormatId();
        this.f22648b = hVar.track(dVar.getTrackId(), 2);
        h0 h0Var = this.f22649c;
        if (h0Var != null) {
            h0Var.createTracks(hVar, dVar);
        }
    }

    @Override // com.google.android.exoplayer2.extractor.ts.l
    public void packetFinished() {
    }

    @Override // com.google.android.exoplayer2.extractor.ts.l
    public void packetStarted(long j10, int i10) {
        this.f22658l = j10;
    }

    @Override // com.google.android.exoplayer2.extractor.ts.l
    public void seek() {
        NalUnitUtil.clearPrefixFlags(this.f22652f);
        this.f22653g.reset();
        t tVar = this.f22651e;
        if (tVar != null) {
            tVar.reset();
        }
        this.f22654h = 0L;
        this.f22655i = false;
        this.f22658l = -9223372036854775807L;
        this.f22660n = -9223372036854775807L;
    }

    m(h0 h0Var) {
        this.f22649c = h0Var;
        this.f22652f = new boolean[4];
        this.f22653g = new a(128);
        if (h0Var != null) {
            this.f22651e = new t(178, 128);
            this.f22650d = new com.google.android.exoplayer2.util.q();
        } else {
            this.f22651e = null;
            this.f22650d = null;
        }
        this.f22658l = -9223372036854775807L;
        this.f22660n = -9223372036854775807L;
    }
}
