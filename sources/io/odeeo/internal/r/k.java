package io.odeeo.internal.r;

import androidx.annotation.Nullable;
import io.odeeo.internal.r.d0;
import java.util.Arrays;

/* JADX INFO: loaded from: classes10.dex */
public final class k implements j {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final double[] f74374q = {23.976023976023978d, 24.0d, 25.0d, 29.97002997002997d, 30.0d, 50.0d, 59.94005994005994d, 60.0d};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f74375a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public io.odeeo.internal.i.x f74376b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public final f0 f74377c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public final io.odeeo.internal.s0.x f74378d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public final r f74379e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean[] f74380f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final a f74381g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f74382h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f74383i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f74384j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f74385k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f74386l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f74387m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public long f74388n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f74389o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f74390p;

    public static final class a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final byte[] f74391e = {0, 0, 1};

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f74392a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f74393b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f74394c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public byte[] f74395d;

        public a(int i10) {
            this.f74395d = new byte[i10];
        }

        public void onData(byte[] bArr, int i10, int i11) {
            if (this.f74392a) {
                int i12 = i11 - i10;
                byte[] bArr2 = this.f74395d;
                int length = bArr2.length;
                int i13 = this.f74393b + i12;
                if (length < i13) {
                    this.f74395d = Arrays.copyOf(bArr2, i13 * 2);
                }
                System.arraycopy(bArr, i10, this.f74395d, this.f74393b, i12);
                this.f74393b += i12;
            }
        }

        public boolean onStartCode(int i10, int i11) {
            if (this.f74392a) {
                int i12 = this.f74393b - i11;
                this.f74393b = i12;
                if (this.f74394c != 0 || i10 != 181) {
                    this.f74392a = false;
                    return true;
                }
                this.f74394c = i12;
            } else if (i10 == 179) {
                this.f74392a = true;
            }
            byte[] bArr = f74391e;
            onData(bArr, 0, bArr.length);
            return false;
        }

        public void reset() {
            this.f74392a = false;
            this.f74393b = 0;
            this.f74394c = 0;
        }
    }

    public k() {
        this(null);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0098  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.util.Pair<io.odeeo.internal.d.t, java.lang.Long> a(io.odeeo.internal.r.k.a r8, java.lang.String r9) {
        /*
            byte[] r0 = r8.f74395d
            int r1 = r8.f74393b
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
            io.odeeo.internal.d.t$b r6 = new io.odeeo.internal.d.t$b
            r6.<init>()
            io.odeeo.internal.d.t$b r9 = r6.setId(r9)
            java.lang.String r6 = "video/mpeg2"
            io.odeeo.internal.d.t$b r9 = r9.setSampleMimeType(r6)
            io.odeeo.internal.d.t$b r9 = r9.setWidth(r2)
            io.odeeo.internal.d.t$b r9 = r9.setHeight(r4)
            io.odeeo.internal.d.t$b r9 = r9.setPixelWidthHeightRatio(r1)
            java.util.List r1 = java.util.Collections.singletonList(r0)
            io.odeeo.internal.d.t$b r9 = r9.setInitializationData(r1)
            io.odeeo.internal.d.t r9 = r9.build()
            r1 = r0[r5]
            r1 = r1 & 15
            int r1 = r1 + (-1)
            if (r1 < 0) goto L98
            double[] r2 = io.odeeo.internal.r.k.f74374q
            int r4 = r2.length
            if (r1 >= r4) goto L98
            r1 = r2[r1]
            int r8 = r8.f74394c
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
        throw new UnsupportedOperationException("Method not decompiled: io.odeeo.internal.r.k.a(io.odeeo.internal.r.k$a, java.lang.String):android.util.Pair");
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
    @Override // io.odeeo.internal.r.j
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void consume(io.odeeo.internal.s0.x r21) {
        /*
            Method dump skipped, instruction units count: 328
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.odeeo.internal.r.k.consume(io.odeeo.internal.s0.x):void");
    }

    @Override // io.odeeo.internal.r.j
    public void createTracks(io.odeeo.internal.i.j jVar, d0.d dVar) {
        dVar.generateNewId();
        this.f74375a = dVar.getFormatId();
        this.f74376b = jVar.track(dVar.getTrackId(), 2);
        f0 f0Var = this.f74377c;
        if (f0Var != null) {
            f0Var.createTracks(jVar, dVar);
        }
    }

    @Override // io.odeeo.internal.r.j
    public void packetFinished() {
    }

    @Override // io.odeeo.internal.r.j
    public void packetStarted(long j10, int i10) {
        this.f74386l = j10;
    }

    @Override // io.odeeo.internal.r.j
    public void seek() {
        io.odeeo.internal.s0.u.clearPrefixFlags(this.f74380f);
        this.f74381g.reset();
        r rVar = this.f74379e;
        if (rVar != null) {
            rVar.reset();
        }
        this.f74382h = 0L;
        this.f74383i = false;
        this.f74386l = -9223372036854775807L;
        this.f74388n = -9223372036854775807L;
    }

    public k(@Nullable f0 f0Var) {
        this.f74377c = f0Var;
        this.f74380f = new boolean[4];
        this.f74381g = new a(128);
        if (f0Var != null) {
            this.f74379e = new r(178, 128);
            this.f74378d = new io.odeeo.internal.s0.x();
        } else {
            this.f74379e = null;
            this.f74378d = null;
        }
        this.f74386l = -9223372036854775807L;
        this.f74388n = -9223372036854775807L;
    }
}
