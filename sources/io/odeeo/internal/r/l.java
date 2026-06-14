package io.odeeo.internal.r;

import androidx.annotation.Nullable;
import io.odeeo.internal.d.t;
import io.odeeo.internal.r.d0;
import io.odeeo.internal.s0.g0;
import java.util.Arrays;
import java.util.Collections;

/* JADX INFO: loaded from: classes10.dex */
public final class l implements j {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final float[] f74396l = {1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 1.0f};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public final f0 f74397a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final io.odeeo.internal.s0.x f74398b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean[] f74399c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final a f74400d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public final r f74401e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public b f74402f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f74403g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f74404h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public io.odeeo.internal.i.x f74405i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f74406j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f74407k;

    public static final class a {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final byte[] f74408f = {0, 0, 1};

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f74409a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f74410b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f74411c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f74412d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public byte[] f74413e;

        public a(int i10) {
            this.f74413e = new byte[i10];
        }

        public void onData(byte[] bArr, int i10, int i11) {
            if (this.f74409a) {
                int i12 = i11 - i10;
                byte[] bArr2 = this.f74413e;
                int length = bArr2.length;
                int i13 = this.f74411c + i12;
                if (length < i13) {
                    this.f74413e = Arrays.copyOf(bArr2, i13 * 2);
                }
                System.arraycopy(bArr, i10, this.f74413e, this.f74411c, i12);
                this.f74411c += i12;
            }
        }

        public boolean onStartCode(int i10, int i11) {
            int i12 = this.f74410b;
            if (i12 != 0) {
                if (i12 != 1) {
                    if (i12 != 2) {
                        if (i12 != 3) {
                            if (i12 != 4) {
                                throw new IllegalStateException();
                            }
                            if (i10 == 179 || i10 == 181) {
                                this.f74411c -= i11;
                                this.f74409a = false;
                                return true;
                            }
                        } else if ((i10 & 240) != 32) {
                            io.odeeo.internal.s0.p.w("H263Reader", "Unexpected start code value");
                            reset();
                        } else {
                            this.f74412d = this.f74411c;
                            this.f74410b = 4;
                        }
                    } else if (i10 > 31) {
                        io.odeeo.internal.s0.p.w("H263Reader", "Unexpected start code value");
                        reset();
                    } else {
                        this.f74410b = 3;
                    }
                } else if (i10 != 181) {
                    io.odeeo.internal.s0.p.w("H263Reader", "Unexpected start code value");
                    reset();
                } else {
                    this.f74410b = 2;
                }
            } else if (i10 == 176) {
                this.f74410b = 1;
                this.f74409a = true;
            }
            byte[] bArr = f74408f;
            onData(bArr, 0, bArr.length);
            return false;
        }

        public void reset() {
            this.f74409a = false;
            this.f74411c = 0;
            this.f74410b = 0;
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final io.odeeo.internal.i.x f74414a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f74415b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f74416c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f74417d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f74418e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f74419f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public long f74420g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public long f74421h;

        public b(io.odeeo.internal.i.x xVar) {
            this.f74414a = xVar;
        }

        public void onData(byte[] bArr, int i10, int i11) {
            if (this.f74416c) {
                int i12 = this.f74419f;
                int i13 = (i10 + 1) - i12;
                if (i13 >= i11) {
                    this.f74419f = i12 + (i11 - i10);
                } else {
                    this.f74417d = ((bArr[i13] & 192) >> 6) == 0;
                    this.f74416c = false;
                }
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
        public void onDataEnd(long j10, int i10, boolean z10) {
            if (this.f74418e == 182 && z10 && this.f74415b) {
                long j11 = this.f74421h;
                if (j11 != -9223372036854775807L) {
                    this.f74414a.sampleMetadata(j11, this.f74417d ? 1 : 0, (int) (j10 - this.f74420g), i10, null);
                }
            }
            if (this.f74418e != 179) {
                this.f74420g = j10;
            }
        }

        public void onStartCode(int i10, long j10) {
            this.f74418e = i10;
            this.f74417d = false;
            this.f74415b = i10 == 182 || i10 == 179;
            this.f74416c = i10 == 182;
            this.f74419f = 0;
            this.f74421h = j10;
        }

        public void reset() {
            this.f74415b = false;
            this.f74416c = false;
            this.f74417d = false;
            this.f74418e = -1;
        }
    }

    public l() {
        this(null);
    }

    public static io.odeeo.internal.d.t a(a aVar, int i10, String str) {
        byte[] bArrCopyOf = Arrays.copyOf(aVar.f74413e, aVar.f74411c);
        io.odeeo.internal.s0.w wVar = new io.odeeo.internal.s0.w(bArrCopyOf);
        wVar.skipBytes(i10);
        wVar.skipBytes(4);
        wVar.skipBit();
        wVar.skipBits(8);
        if (wVar.readBit()) {
            wVar.skipBits(4);
            wVar.skipBits(3);
        }
        int bits = wVar.readBits(4);
        float f10 = 1.0f;
        if (bits == 15) {
            int bits2 = wVar.readBits(8);
            int bits3 = wVar.readBits(8);
            if (bits3 == 0) {
                io.odeeo.internal.s0.p.w("H263Reader", "Invalid aspect ratio");
            } else {
                f10 = bits2 / bits3;
            }
        } else {
            float[] fArr = f74396l;
            if (bits < fArr.length) {
                f10 = fArr[bits];
            } else {
                io.odeeo.internal.s0.p.w("H263Reader", "Invalid aspect ratio");
            }
        }
        if (wVar.readBit()) {
            wVar.skipBits(2);
            wVar.skipBits(1);
            if (wVar.readBit()) {
                wVar.skipBits(15);
                wVar.skipBit();
                wVar.skipBits(15);
                wVar.skipBit();
                wVar.skipBits(15);
                wVar.skipBit();
                wVar.skipBits(3);
                wVar.skipBits(11);
                wVar.skipBit();
                wVar.skipBits(15);
                wVar.skipBit();
            }
        }
        if (wVar.readBits(2) != 0) {
            io.odeeo.internal.s0.p.w("H263Reader", "Unhandled video object layer shape");
        }
        wVar.skipBit();
        int bits4 = wVar.readBits(16);
        wVar.skipBit();
        if (wVar.readBit()) {
            if (bits4 == 0) {
                io.odeeo.internal.s0.p.w("H263Reader", "Invalid vop_increment_time_resolution");
            } else {
                int i11 = 0;
                for (int i12 = bits4 - 1; i12 > 0; i12 >>= 1) {
                    i11++;
                }
                wVar.skipBits(i11);
            }
        }
        wVar.skipBit();
        int bits5 = wVar.readBits(13);
        wVar.skipBit();
        int bits6 = wVar.readBits(13);
        wVar.skipBit();
        wVar.skipBit();
        return new t.b().setId(str).setSampleMimeType("video/mp4v-es").setWidth(bits5).setHeight(bits6).setPixelWidthHeightRatio(f10).setInitializationData(Collections.singletonList(bArrCopyOf)).build();
    }

    @Override // io.odeeo.internal.r.j
    public void consume(io.odeeo.internal.s0.x xVar) {
        io.odeeo.internal.s0.a.checkStateNotNull(this.f74402f);
        io.odeeo.internal.s0.a.checkStateNotNull(this.f74405i);
        int position = xVar.getPosition();
        int iLimit = xVar.limit();
        byte[] data = xVar.getData();
        this.f74403g += (long) xVar.bytesLeft();
        this.f74405i.sampleData(xVar, xVar.bytesLeft());
        while (true) {
            int iFindNalUnit = io.odeeo.internal.s0.u.findNalUnit(data, position, iLimit, this.f74399c);
            if (iFindNalUnit == iLimit) {
                break;
            }
            int i10 = iFindNalUnit + 3;
            int i11 = xVar.getData()[i10] & 255;
            int i12 = iFindNalUnit - position;
            int i13 = 0;
            if (!this.f74406j) {
                if (i12 > 0) {
                    this.f74400d.onData(data, position, iFindNalUnit);
                }
                if (this.f74400d.onStartCode(i11, i12 < 0 ? -i12 : 0)) {
                    io.odeeo.internal.i.x xVar2 = this.f74405i;
                    a aVar = this.f74400d;
                    xVar2.format(a(aVar, aVar.f74412d, (String) io.odeeo.internal.s0.a.checkNotNull(this.f74404h)));
                    this.f74406j = true;
                }
            }
            this.f74402f.onData(data, position, iFindNalUnit);
            r rVar = this.f74401e;
            if (rVar != null) {
                if (i12 > 0) {
                    rVar.appendToNalUnit(data, position, iFindNalUnit);
                } else {
                    i13 = -i12;
                }
                if (this.f74401e.endNalUnit(i13)) {
                    r rVar2 = this.f74401e;
                    ((io.odeeo.internal.s0.x) g0.castNonNull(this.f74398b)).reset(this.f74401e.f74540d, io.odeeo.internal.s0.u.unescapeStream(rVar2.f74540d, rVar2.f74541e));
                    ((f0) g0.castNonNull(this.f74397a)).consume(this.f74407k, this.f74398b);
                }
                if (i11 == 178 && xVar.getData()[iFindNalUnit + 2] == 1) {
                    this.f74401e.startNalUnit(i11);
                }
            }
            int i14 = iLimit - iFindNalUnit;
            this.f74402f.onDataEnd(this.f74403g - ((long) i14), i14, this.f74406j);
            this.f74402f.onStartCode(i11, this.f74407k);
            position = i10;
        }
        if (!this.f74406j) {
            this.f74400d.onData(data, position, iLimit);
        }
        this.f74402f.onData(data, position, iLimit);
        r rVar3 = this.f74401e;
        if (rVar3 != null) {
            rVar3.appendToNalUnit(data, position, iLimit);
        }
    }

    @Override // io.odeeo.internal.r.j
    public void createTracks(io.odeeo.internal.i.j jVar, d0.d dVar) {
        dVar.generateNewId();
        this.f74404h = dVar.getFormatId();
        io.odeeo.internal.i.x xVarTrack = jVar.track(dVar.getTrackId(), 2);
        this.f74405i = xVarTrack;
        this.f74402f = new b(xVarTrack);
        f0 f0Var = this.f74397a;
        if (f0Var != null) {
            f0Var.createTracks(jVar, dVar);
        }
    }

    @Override // io.odeeo.internal.r.j
    public void packetFinished() {
    }

    @Override // io.odeeo.internal.r.j
    public void packetStarted(long j10, int i10) {
        if (j10 != -9223372036854775807L) {
            this.f74407k = j10;
        }
    }

    @Override // io.odeeo.internal.r.j
    public void seek() {
        io.odeeo.internal.s0.u.clearPrefixFlags(this.f74399c);
        this.f74400d.reset();
        b bVar = this.f74402f;
        if (bVar != null) {
            bVar.reset();
        }
        r rVar = this.f74401e;
        if (rVar != null) {
            rVar.reset();
        }
        this.f74403g = 0L;
        this.f74407k = -9223372036854775807L;
    }

    public l(@Nullable f0 f0Var) {
        this.f74397a = f0Var;
        this.f74399c = new boolean[4];
        this.f74400d = new a(128);
        this.f74407k = -9223372036854775807L;
        if (f0Var != null) {
            this.f74401e = new r(178, 128);
            this.f74398b = new io.odeeo.internal.s0.x();
        } else {
            this.f74401e = null;
            this.f74398b = null;
        }
    }
}
