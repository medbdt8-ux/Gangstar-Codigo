package io.odeeo.internal.r;

import android.util.SparseArray;
import androidx.annotation.Nullable;
import io.odeeo.internal.d.t;
import io.odeeo.internal.r.d0;
import io.odeeo.internal.s0.g0;
import io.odeeo.internal.s0.u;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: loaded from: classes10.dex */
public final class m implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final z f74422a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f74423b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f74424c;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f74428g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f74430i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public io.odeeo.internal.i.x f74431j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public b f74432k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f74433l;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f74435n;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean[] f74429h = new boolean[3];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final r f74425d = new r(7, 128);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final r f74426e = new r(8, 128);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final r f74427f = new r(6, 128);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f74434m = -9223372036854775807L;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final io.odeeo.internal.s0.x f74436o = new io.odeeo.internal.s0.x();

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final io.odeeo.internal.i.x f74437a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f74438b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f74439c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final SparseArray<u.c> f74440d = new SparseArray<>();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final SparseArray<u.b> f74441e = new SparseArray<>();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final io.odeeo.internal.s0.y f74442f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public byte[] f74443g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f74444h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f74445i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public long f74446j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public boolean f74447k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public long f74448l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public a f74449m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public a f74450n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public boolean f74451o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public long f74452p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public long f74453q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public boolean f74454r;

        public static final class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public boolean f74455a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public boolean f74456b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            @Nullable
            public u.c f74457c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public int f74458d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public int f74459e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            public int f74460f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            public int f74461g;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            public boolean f74462h;

            /* JADX INFO: renamed from: i, reason: collision with root package name */
            public boolean f74463i;

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            public boolean f74464j;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            public boolean f74465k;

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            public int f74466l;

            /* JADX INFO: renamed from: m, reason: collision with root package name */
            public int f74467m;

            /* JADX INFO: renamed from: n, reason: collision with root package name */
            public int f74468n;

            /* JADX INFO: renamed from: o, reason: collision with root package name */
            public int f74469o;

            /* JADX INFO: renamed from: p, reason: collision with root package name */
            public int f74470p;

            public a() {
            }

            public void clear() {
                this.f74456b = false;
                this.f74455a = false;
            }

            public boolean isISlice() {
                int i10;
                return this.f74456b && ((i10 = this.f74459e) == 7 || i10 == 2);
            }

            public void setAll(u.c cVar, int i10, int i11, int i12, int i13, boolean z10, boolean z11, boolean z12, boolean z13, int i14, int i15, int i16, int i17, int i18) {
                this.f74457c = cVar;
                this.f74458d = i10;
                this.f74459e = i11;
                this.f74460f = i12;
                this.f74461g = i13;
                this.f74462h = z10;
                this.f74463i = z11;
                this.f74464j = z12;
                this.f74465k = z13;
                this.f74466l = i14;
                this.f74467m = i15;
                this.f74468n = i16;
                this.f74469o = i17;
                this.f74470p = i18;
                this.f74455a = true;
                this.f74456b = true;
            }

            public void setSliceType(int i10) {
                this.f74459e = i10;
                this.f74456b = true;
            }

            public final boolean a(a aVar) {
                int i10;
                int i11;
                int i12;
                boolean z10;
                if (!this.f74455a) {
                    return false;
                }
                if (!aVar.f74455a) {
                    return true;
                }
                u.c cVar = (u.c) io.odeeo.internal.s0.a.checkStateNotNull(this.f74457c);
                u.c cVar2 = (u.c) io.odeeo.internal.s0.a.checkStateNotNull(aVar.f74457c);
                return (this.f74460f == aVar.f74460f && this.f74461g == aVar.f74461g && this.f74462h == aVar.f74462h && (!this.f74463i || !aVar.f74463i || this.f74464j == aVar.f74464j) && (((i10 = this.f74458d) == (i11 = aVar.f74458d) || (i10 != 0 && i11 != 0)) && (((i12 = cVar.f74973k) != 0 || cVar2.f74973k != 0 || (this.f74467m == aVar.f74467m && this.f74468n == aVar.f74468n)) && ((i12 != 1 || cVar2.f74973k != 1 || (this.f74469o == aVar.f74469o && this.f74470p == aVar.f74470p)) && (z10 = this.f74465k) == aVar.f74465k && (!z10 || this.f74466l == aVar.f74466l))))) ? false : true;
            }
        }

        public b(io.odeeo.internal.i.x xVar, boolean z10, boolean z11) {
            this.f74437a = xVar;
            this.f74438b = z10;
            this.f74439c = z11;
            this.f74449m = new a();
            this.f74450n = new a();
            byte[] bArr = new byte[128];
            this.f74443g = bArr;
            this.f74442f = new io.odeeo.internal.s0.y(bArr, 0, 0);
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
        public final void a(int i10) {
            long j10 = this.f74453q;
            if (j10 == -9223372036854775807L) {
                return;
            }
            boolean z10 = this.f74454r;
            this.f74437a.sampleMetadata(j10, z10 ? 1 : 0, (int) (this.f74446j - this.f74452p), i10, null);
        }

        /* JADX WARN: Removed duplicated region for block: B:53:0x00fc  */
        /* JADX WARN: Removed duplicated region for block: B:54:0x00ff  */
        /* JADX WARN: Removed duplicated region for block: B:56:0x0103  */
        /* JADX WARN: Removed duplicated region for block: B:60:0x0115  */
        /* JADX WARN: Removed duplicated region for block: B:63:0x011b  */
        /* JADX WARN: Removed duplicated region for block: B:76:0x0153  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void appendToNalUnit(byte[] r23, int r24, int r25) {
            /*
                Method dump skipped, instruction units count: 412
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: io.odeeo.internal.r.m.b.appendToNalUnit(byte[], int, int):void");
        }

        public boolean endNalUnit(long j10, int i10, boolean z10, boolean z11) {
            boolean z12 = false;
            if (this.f74445i == 9 || (this.f74439c && this.f74450n.a(this.f74449m))) {
                if (z10 && this.f74451o) {
                    a(i10 + ((int) (j10 - this.f74446j)));
                }
                this.f74452p = this.f74446j;
                this.f74453q = this.f74448l;
                this.f74454r = false;
                this.f74451o = true;
            }
            if (this.f74438b) {
                z11 = this.f74450n.isISlice();
            }
            boolean z13 = this.f74454r;
            int i11 = this.f74445i;
            if (i11 == 5 || (z11 && i11 == 1)) {
                z12 = true;
            }
            boolean z14 = z13 | z12;
            this.f74454r = z14;
            return z14;
        }

        public boolean needsSpsPps() {
            return this.f74439c;
        }

        public void putPps(u.b bVar) {
            this.f74441e.append(bVar.f74960a, bVar);
        }

        public void putSps(u.c cVar) {
            this.f74440d.append(cVar.f74966d, cVar);
        }

        public void reset() {
            this.f74447k = false;
            this.f74451o = false;
            this.f74450n.clear();
        }

        public void startNalUnit(long j10, int i10, long j11) {
            this.f74445i = i10;
            this.f74448l = j11;
            this.f74446j = j10;
            if (!this.f74438b || i10 != 1) {
                if (!this.f74439c) {
                    return;
                }
                if (i10 != 5 && i10 != 1 && i10 != 2) {
                    return;
                }
            }
            a aVar = this.f74449m;
            this.f74449m = this.f74450n;
            this.f74450n = aVar;
            aVar.clear();
            this.f74444h = 0;
            this.f74447k = true;
        }
    }

    public m(z zVar, boolean z10, boolean z11) {
        this.f74422a = zVar;
        this.f74423b = z10;
        this.f74424c = z11;
    }

    public final void a(long j10, int i10, long j11) {
        if (!this.f74433l || this.f74432k.needsSpsPps()) {
            this.f74425d.startNalUnit(i10);
            this.f74426e.startNalUnit(i10);
        }
        this.f74427f.startNalUnit(i10);
        this.f74432k.startNalUnit(j10, i10, j11);
    }

    @Override // io.odeeo.internal.r.j
    public void consume(io.odeeo.internal.s0.x xVar) {
        a();
        int position = xVar.getPosition();
        int iLimit = xVar.limit();
        byte[] data = xVar.getData();
        this.f74428g += (long) xVar.bytesLeft();
        this.f74431j.sampleData(xVar, xVar.bytesLeft());
        while (true) {
            int iFindNalUnit = io.odeeo.internal.s0.u.findNalUnit(data, position, iLimit, this.f74429h);
            if (iFindNalUnit == iLimit) {
                a(data, position, iLimit);
                return;
            }
            int nalUnitType = io.odeeo.internal.s0.u.getNalUnitType(data, iFindNalUnit);
            int i10 = iFindNalUnit - position;
            if (i10 > 0) {
                a(data, position, iFindNalUnit);
            }
            int i11 = iLimit - iFindNalUnit;
            long j10 = this.f74428g - ((long) i11);
            a(j10, i11, i10 < 0 ? -i10 : 0, this.f74434m);
            a(j10, nalUnitType, this.f74434m);
            position = iFindNalUnit + 3;
        }
    }

    @Override // io.odeeo.internal.r.j
    public void createTracks(io.odeeo.internal.i.j jVar, d0.d dVar) {
        dVar.generateNewId();
        this.f74430i = dVar.getFormatId();
        io.odeeo.internal.i.x xVarTrack = jVar.track(dVar.getTrackId(), 2);
        this.f74431j = xVarTrack;
        this.f74432k = new b(xVarTrack, this.f74423b, this.f74424c);
        this.f74422a.createTracks(jVar, dVar);
    }

    @Override // io.odeeo.internal.r.j
    public void packetFinished() {
    }

    @Override // io.odeeo.internal.r.j
    public void packetStarted(long j10, int i10) {
        if (j10 != -9223372036854775807L) {
            this.f74434m = j10;
        }
        this.f74435n |= (i10 & 2) != 0;
    }

    @Override // io.odeeo.internal.r.j
    public void seek() {
        this.f74428g = 0L;
        this.f74435n = false;
        this.f74434m = -9223372036854775807L;
        io.odeeo.internal.s0.u.clearPrefixFlags(this.f74429h);
        this.f74425d.reset();
        this.f74426e.reset();
        this.f74427f.reset();
        b bVar = this.f74432k;
        if (bVar != null) {
            bVar.reset();
        }
    }

    public final void a(byte[] bArr, int i10, int i11) {
        if (!this.f74433l || this.f74432k.needsSpsPps()) {
            this.f74425d.appendToNalUnit(bArr, i10, i11);
            this.f74426e.appendToNalUnit(bArr, i10, i11);
        }
        this.f74427f.appendToNalUnit(bArr, i10, i11);
        this.f74432k.appendToNalUnit(bArr, i10, i11);
    }

    public final void a(long j10, int i10, int i11, long j11) {
        if (!this.f74433l || this.f74432k.needsSpsPps()) {
            this.f74425d.endNalUnit(i11);
            this.f74426e.endNalUnit(i11);
            if (!this.f74433l) {
                if (this.f74425d.isCompleted() && this.f74426e.isCompleted()) {
                    ArrayList arrayList = new ArrayList();
                    r rVar = this.f74425d;
                    arrayList.add(Arrays.copyOf(rVar.f74540d, rVar.f74541e));
                    r rVar2 = this.f74426e;
                    arrayList.add(Arrays.copyOf(rVar2.f74540d, rVar2.f74541e));
                    r rVar3 = this.f74425d;
                    u.c spsNalUnit = io.odeeo.internal.s0.u.parseSpsNalUnit(rVar3.f74540d, 3, rVar3.f74541e);
                    r rVar4 = this.f74426e;
                    u.b ppsNalUnit = io.odeeo.internal.s0.u.parsePpsNalUnit(rVar4.f74540d, 3, rVar4.f74541e);
                    this.f74431j.format(new t.b().setId(this.f74430i).setSampleMimeType("video/avc").setCodecs(io.odeeo.internal.s0.e.buildAvcCodecString(spsNalUnit.f74963a, spsNalUnit.f74964b, spsNalUnit.f74965c)).setWidth(spsNalUnit.f74967e).setHeight(spsNalUnit.f74968f).setPixelWidthHeightRatio(spsNalUnit.f74969g).setInitializationData(arrayList).build());
                    this.f74433l = true;
                    this.f74432k.putSps(spsNalUnit);
                    this.f74432k.putPps(ppsNalUnit);
                    this.f74425d.reset();
                    this.f74426e.reset();
                }
            } else if (this.f74425d.isCompleted()) {
                r rVar5 = this.f74425d;
                this.f74432k.putSps(io.odeeo.internal.s0.u.parseSpsNalUnit(rVar5.f74540d, 3, rVar5.f74541e));
                this.f74425d.reset();
            } else if (this.f74426e.isCompleted()) {
                r rVar6 = this.f74426e;
                this.f74432k.putPps(io.odeeo.internal.s0.u.parsePpsNalUnit(rVar6.f74540d, 3, rVar6.f74541e));
                this.f74426e.reset();
            }
        }
        if (this.f74427f.endNalUnit(i11)) {
            r rVar7 = this.f74427f;
            this.f74436o.reset(this.f74427f.f74540d, io.odeeo.internal.s0.u.unescapeStream(rVar7.f74540d, rVar7.f74541e));
            this.f74436o.setPosition(4);
            this.f74422a.consume(j11, this.f74436o);
        }
        if (this.f74432k.endNalUnit(j10, i10, this.f74433l, this.f74435n)) {
            this.f74435n = false;
        }
    }

    public final void a() {
        io.odeeo.internal.s0.a.checkStateNotNull(this.f74431j);
        g0.castNonNull(this.f74432k);
    }
}
