package io.bidmachine.media3.extractor.ts;

import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.container.NalUnitUtil;
import io.bidmachine.media3.extractor.ts.i0;
import java.util.Arrays;

/* JADX INFO: loaded from: classes9.dex */
public final class m implements l {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final double[] f62640r = {23.976023976023978d, 24.0d, 25.0d, 29.97002997002997d, 30.0d, 50.0d, 59.94005994005994d, 60.0d};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f62641a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private io.bidmachine.media3.extractor.k f62642b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final j0 f62643c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f62644d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final io.bidmachine.media3.common.util.v f62645e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final u f62646f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean[] f62647g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final a f62648h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f62649i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f62650j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f62651k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private long f62652l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private long f62653m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private long f62654n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private long f62655o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f62656p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f62657q;

    private static final class a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final byte[] f62658e = {0, 0, 1};

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f62659a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f62660b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f62661c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public byte[] f62662d;

        public a(int i10) {
            this.f62662d = new byte[i10];
        }

        public void onData(byte[] bArr, int i10, int i11) {
            if (this.f62659a) {
                int i12 = i11 - i10;
                byte[] bArr2 = this.f62662d;
                int length = bArr2.length;
                int i13 = this.f62660b;
                if (length < i13 + i12) {
                    this.f62662d = Arrays.copyOf(bArr2, (i13 + i12) * 2);
                }
                System.arraycopy(bArr, i10, this.f62662d, this.f62660b, i12);
                this.f62660b += i12;
            }
        }

        public boolean onStartCode(int i10, int i11) {
            if (this.f62659a) {
                int i12 = this.f62660b - i11;
                this.f62660b = i12;
                if (this.f62661c != 0 || i10 != 181) {
                    this.f62659a = false;
                    return true;
                }
                this.f62661c = i12;
            } else if (i10 == 179) {
                this.f62659a = true;
            }
            byte[] bArr = f62658e;
            onData(bArr, 0, bArr.length);
            return false;
        }

        public void reset() {
            this.f62659a = false;
            this.f62660b = 0;
            this.f62661c = 0;
        }
    }

    public m(String str) {
        this(null, str);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x009c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static android.util.Pair a(io.bidmachine.media3.extractor.ts.m.a r8, java.lang.String r9, java.lang.String r10) {
        /*
            byte[] r0 = r8.f62662d
            int r1 = r8.f62660b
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
            io.bidmachine.media3.common.Format$b r6 = new io.bidmachine.media3.common.Format$b
            r6.<init>()
            io.bidmachine.media3.common.Format$b r9 = r6.setId(r9)
            io.bidmachine.media3.common.Format$b r9 = r9.setContainerMimeType(r10)
            java.lang.String r10 = "video/mpeg2"
            io.bidmachine.media3.common.Format$b r9 = r9.setSampleMimeType(r10)
            io.bidmachine.media3.common.Format$b r9 = r9.setWidth(r2)
            io.bidmachine.media3.common.Format$b r9 = r9.setHeight(r4)
            io.bidmachine.media3.common.Format$b r9 = r9.setPixelWidthHeightRatio(r1)
            java.util.List r10 = java.util.Collections.singletonList(r0)
            io.bidmachine.media3.common.Format$b r9 = r9.setInitializationData(r10)
            io.bidmachine.media3.common.Format r9 = r9.build()
            r10 = r0[r5]
            r10 = r10 & 15
            int r10 = r10 + (-1)
            if (r10 < 0) goto L9c
            double[] r1 = io.bidmachine.media3.extractor.ts.m.f62640r
            int r2 = r1.length
            if (r10 >= r2) goto L9c
            r4 = r1[r10]
            int r8 = r8.f62661c
            int r8 = r8 + 9
            r8 = r0[r8]
            r10 = r8 & 96
            int r10 = r10 >> r3
            r8 = r8 & 31
            if (r10 == r8) goto L94
            double r0 = (double) r10
            r2 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            double r0 = r0 + r2
            int r8 = r8 + 1
            double r2 = (double) r8
            double r0 = r0 / r2
            double r4 = r4 * r0
        L94:
            r0 = 4696837146684686336(0x412e848000000000, double:1000000.0)
            double r0 = r0 / r4
            long r0 = (long) r0
            goto L9e
        L9c:
            r0 = 0
        L9e:
            java.lang.Long r8 = java.lang.Long.valueOf(r0)
            android.util.Pair r8 = android.util.Pair.create(r9, r8)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: io.bidmachine.media3.extractor.ts.m.a(io.bidmachine.media3.extractor.ts.m$a, java.lang.String, java.lang.String):android.util.Pair");
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0144  */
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
    @Override // io.bidmachine.media3.extractor.ts.l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void consume(io.bidmachine.media3.common.util.v r21) {
        /*
            Method dump skipped, instruction units count: 330
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.bidmachine.media3.extractor.ts.m.consume(io.bidmachine.media3.common.util.v):void");
    }

    @Override // io.bidmachine.media3.extractor.ts.l
    public void createTracks(e8.g gVar, i0.d dVar) {
        dVar.generateNewId();
        this.f62641a = dVar.getFormatId();
        this.f62642b = gVar.track(dVar.getTrackId(), 2);
        j0 j0Var = this.f62643c;
        if (j0Var != null) {
            j0Var.createTracks(gVar, dVar);
        }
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
    @Override // io.bidmachine.media3.extractor.ts.l
    public void packetFinished(boolean z10) {
        Assertions.checkStateNotNull(this.f62642b);
        if (z10) {
            boolean z11 = this.f62656p;
            this.f62642b.sampleMetadata(this.f62655o, z11 ? 1 : 0, (int) (this.f62649i - this.f62654n), 0, null);
        }
    }

    @Override // io.bidmachine.media3.extractor.ts.l
    public void packetStarted(long j10, int i10) {
        this.f62653m = j10;
    }

    @Override // io.bidmachine.media3.extractor.ts.l
    public void seek() {
        NalUnitUtil.clearPrefixFlags(this.f62647g);
        this.f62648h.reset();
        u uVar = this.f62646f;
        if (uVar != null) {
            uVar.reset();
        }
        this.f62649i = 0L;
        this.f62650j = false;
        this.f62653m = -9223372036854775807L;
        this.f62655o = -9223372036854775807L;
    }

    m(j0 j0Var, String str) {
        this.f62643c = j0Var;
        this.f62644d = str;
        this.f62647g = new boolean[4];
        this.f62648h = new a(128);
        if (j0Var != null) {
            this.f62646f = new u(178, 128);
            this.f62645e = new io.bidmachine.media3.common.util.v();
        } else {
            this.f62646f = null;
            this.f62645e = null;
        }
        this.f62653m = -9223372036854775807L;
        this.f62655o = -9223372036854775807L;
    }
}
