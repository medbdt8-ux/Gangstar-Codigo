package io.bidmachine.media3.extractor.ts;

import io.bidmachine.media3.common.Format;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.common.util.Log;
import io.bidmachine.media3.common.util.Util;
import io.bidmachine.media3.container.NalUnitUtil;
import io.bidmachine.media3.extractor.ts.i0;
import java.util.Arrays;
import java.util.Collections;

/* JADX INFO: loaded from: classes9.dex */
public final class n implements l {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final float[] f62663m = {1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 1.0f};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final j0 f62664a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f62665b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final io.bidmachine.media3.common.util.v f62666c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean[] f62667d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final a f62668e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final u f62669f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private b f62670g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f62671h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f62672i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private io.bidmachine.media3.extractor.k f62673j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f62674k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private long f62675l;

    private static final class a {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final byte[] f62676f = {0, 0, 1};

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f62677a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f62678b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f62679c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f62680d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public byte[] f62681e;

        public a(int i10) {
            this.f62681e = new byte[i10];
        }

        public void onData(byte[] bArr, int i10, int i11) {
            if (this.f62677a) {
                int i12 = i11 - i10;
                byte[] bArr2 = this.f62681e;
                int length = bArr2.length;
                int i13 = this.f62679c;
                if (length < i13 + i12) {
                    this.f62681e = Arrays.copyOf(bArr2, (i13 + i12) * 2);
                }
                System.arraycopy(bArr, i10, this.f62681e, this.f62679c, i12);
                this.f62679c += i12;
            }
        }

        public boolean onStartCode(int i10, int i11) {
            int i12 = this.f62678b;
            if (i12 != 0) {
                if (i12 != 1) {
                    if (i12 != 2) {
                        if (i12 != 3) {
                            if (i12 != 4) {
                                throw new IllegalStateException();
                            }
                            if (i10 == 179 || i10 == 181) {
                                this.f62679c -= i11;
                                this.f62677a = false;
                                return true;
                            }
                        } else if ((i10 & 240) != 32) {
                            Log.w("H263Reader", "Unexpected start code value");
                            reset();
                        } else {
                            this.f62680d = this.f62679c;
                            this.f62678b = 4;
                        }
                    } else if (i10 > 31) {
                        Log.w("H263Reader", "Unexpected start code value");
                        reset();
                    } else {
                        this.f62678b = 3;
                    }
                } else if (i10 != 181) {
                    Log.w("H263Reader", "Unexpected start code value");
                    reset();
                } else {
                    this.f62678b = 2;
                }
            } else if (i10 == 176) {
                this.f62678b = 1;
                this.f62677a = true;
            }
            byte[] bArr = f62676f;
            onData(bArr, 0, bArr.length);
            return false;
        }

        public void reset() {
            this.f62677a = false;
            this.f62679c = 0;
            this.f62678b = 0;
        }
    }

    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final io.bidmachine.media3.extractor.k f62682a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f62683b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f62684c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f62685d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f62686e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f62687f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private long f62688g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private long f62689h;

        public b(io.bidmachine.media3.extractor.k kVar) {
            this.f62682a = kVar;
        }

        public void onData(byte[] bArr, int i10, int i11) {
            if (this.f62684c) {
                int i12 = this.f62687f;
                int i13 = (i10 + 1) - i12;
                if (i13 >= i11) {
                    this.f62687f = i12 + (i11 - i10);
                } else {
                    this.f62685d = ((bArr[i13] & 192) >> 6) == 0;
                    this.f62684c = false;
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
            Assertions.checkState(this.f62689h != -9223372036854775807L);
            if (this.f62686e == 182 && z10 && this.f62683b) {
                this.f62682a.sampleMetadata(this.f62689h, this.f62685d ? 1 : 0, (int) (j10 - this.f62688g), i10, null);
            }
            if (this.f62686e != 179) {
                this.f62688g = j10;
            }
        }

        public void onStartCode(int i10, long j10) {
            this.f62686e = i10;
            this.f62685d = false;
            this.f62683b = i10 == 182 || i10 == 179;
            this.f62684c = i10 == 182;
            this.f62687f = 0;
            this.f62689h = j10;
        }

        public void reset() {
            this.f62683b = false;
            this.f62684c = false;
            this.f62685d = false;
            this.f62686e = -1;
        }
    }

    public n(String str) {
        this(null, str);
    }

    private static Format a(a aVar, int i10, String str, String str2) {
        byte[] bArrCopyOf = Arrays.copyOf(aVar.f62681e, aVar.f62679c);
        io.bidmachine.media3.common.util.u uVar = new io.bidmachine.media3.common.util.u(bArrCopyOf);
        uVar.skipBytes(i10);
        uVar.skipBytes(4);
        uVar.skipBit();
        uVar.skipBits(8);
        if (uVar.readBit()) {
            uVar.skipBits(4);
            uVar.skipBits(3);
        }
        int bits = uVar.readBits(4);
        float f10 = 1.0f;
        if (bits == 15) {
            int bits2 = uVar.readBits(8);
            int bits3 = uVar.readBits(8);
            if (bits3 == 0) {
                Log.w("H263Reader", "Invalid aspect ratio");
            } else {
                f10 = bits2 / bits3;
            }
        } else {
            float[] fArr = f62663m;
            if (bits < fArr.length) {
                f10 = fArr[bits];
            } else {
                Log.w("H263Reader", "Invalid aspect ratio");
            }
        }
        if (uVar.readBit()) {
            uVar.skipBits(2);
            uVar.skipBits(1);
            if (uVar.readBit()) {
                uVar.skipBits(15);
                uVar.skipBit();
                uVar.skipBits(15);
                uVar.skipBit();
                uVar.skipBits(15);
                uVar.skipBit();
                uVar.skipBits(3);
                uVar.skipBits(11);
                uVar.skipBit();
                uVar.skipBits(15);
                uVar.skipBit();
            }
        }
        if (uVar.readBits(2) != 0) {
            Log.w("H263Reader", "Unhandled video object layer shape");
        }
        uVar.skipBit();
        int bits4 = uVar.readBits(16);
        uVar.skipBit();
        if (uVar.readBit()) {
            if (bits4 == 0) {
                Log.w("H263Reader", "Invalid vop_increment_time_resolution");
            } else {
                int i11 = 0;
                for (int i12 = bits4 - 1; i12 > 0; i12 >>= 1) {
                    i11++;
                }
                uVar.skipBits(i11);
            }
        }
        uVar.skipBit();
        int bits5 = uVar.readBits(13);
        uVar.skipBit();
        int bits6 = uVar.readBits(13);
        uVar.skipBit();
        uVar.skipBit();
        return new Format.b().setId(str).setContainerMimeType(str2).setSampleMimeType("video/mp4v-es").setWidth(bits5).setHeight(bits6).setPixelWidthHeightRatio(f10).setInitializationData(Collections.singletonList(bArrCopyOf)).build();
    }

    @Override // io.bidmachine.media3.extractor.ts.l
    public void consume(io.bidmachine.media3.common.util.v vVar) {
        Assertions.checkStateNotNull(this.f62670g);
        Assertions.checkStateNotNull(this.f62673j);
        int position = vVar.getPosition();
        int iLimit = vVar.limit();
        byte[] data = vVar.getData();
        this.f62671h += (long) vVar.bytesLeft();
        this.f62673j.sampleData(vVar, vVar.bytesLeft());
        while (true) {
            int iFindNalUnit = NalUnitUtil.findNalUnit(data, position, iLimit, this.f62667d);
            if (iFindNalUnit == iLimit) {
                break;
            }
            int i10 = iFindNalUnit + 3;
            int i11 = vVar.getData()[i10] & 255;
            int i12 = iFindNalUnit - position;
            int i13 = 0;
            if (!this.f62674k) {
                if (i12 > 0) {
                    this.f62668e.onData(data, position, iFindNalUnit);
                }
                if (this.f62668e.onStartCode(i11, i12 < 0 ? -i12 : 0)) {
                    io.bidmachine.media3.extractor.k kVar = this.f62673j;
                    a aVar = this.f62668e;
                    kVar.format(a(aVar, aVar.f62680d, (String) Assertions.checkNotNull(this.f62672i), this.f62665b));
                    this.f62674k = true;
                }
            }
            this.f62670g.onData(data, position, iFindNalUnit);
            u uVar = this.f62669f;
            if (uVar != null) {
                if (i12 > 0) {
                    uVar.appendToNalUnit(data, position, iFindNalUnit);
                } else {
                    i13 = -i12;
                }
                if (this.f62669f.endNalUnit(i13)) {
                    u uVar2 = this.f62669f;
                    ((io.bidmachine.media3.common.util.v) Util.castNonNull(this.f62666c)).reset(this.f62669f.f62838d, NalUnitUtil.unescapeStream(uVar2.f62838d, uVar2.f62839e));
                    ((j0) Util.castNonNull(this.f62664a)).consume(this.f62675l, this.f62666c);
                }
                if (i11 == 178 && vVar.getData()[iFindNalUnit + 2] == 1) {
                    this.f62669f.startNalUnit(i11);
                }
            }
            int i14 = iLimit - iFindNalUnit;
            this.f62670g.onDataEnd(this.f62671h - ((long) i14), i14, this.f62674k);
            this.f62670g.onStartCode(i11, this.f62675l);
            position = i10;
        }
        if (!this.f62674k) {
            this.f62668e.onData(data, position, iLimit);
        }
        this.f62670g.onData(data, position, iLimit);
        u uVar3 = this.f62669f;
        if (uVar3 != null) {
            uVar3.appendToNalUnit(data, position, iLimit);
        }
    }

    @Override // io.bidmachine.media3.extractor.ts.l
    public void createTracks(e8.g gVar, i0.d dVar) {
        dVar.generateNewId();
        this.f62672i = dVar.getFormatId();
        io.bidmachine.media3.extractor.k kVarTrack = gVar.track(dVar.getTrackId(), 2);
        this.f62673j = kVarTrack;
        this.f62670g = new b(kVarTrack);
        j0 j0Var = this.f62664a;
        if (j0Var != null) {
            j0Var.createTracks(gVar, dVar);
        }
    }

    @Override // io.bidmachine.media3.extractor.ts.l
    public void packetFinished(boolean z10) {
        Assertions.checkStateNotNull(this.f62670g);
        if (z10) {
            this.f62670g.onDataEnd(this.f62671h, 0, this.f62674k);
            this.f62670g.reset();
        }
    }

    @Override // io.bidmachine.media3.extractor.ts.l
    public void packetStarted(long j10, int i10) {
        this.f62675l = j10;
    }

    @Override // io.bidmachine.media3.extractor.ts.l
    public void seek() {
        NalUnitUtil.clearPrefixFlags(this.f62667d);
        this.f62668e.reset();
        b bVar = this.f62670g;
        if (bVar != null) {
            bVar.reset();
        }
        u uVar = this.f62669f;
        if (uVar != null) {
            uVar.reset();
        }
        this.f62671h = 0L;
        this.f62675l = -9223372036854775807L;
    }

    n(j0 j0Var, String str) {
        this.f62664a = j0Var;
        this.f62665b = str;
        this.f62667d = new boolean[4];
        this.f62668e = new a(128);
        this.f62675l = -9223372036854775807L;
        if (j0Var != null) {
            this.f62669f = new u(178, 128);
            this.f62666c = new io.bidmachine.media3.common.util.v();
        } else {
            this.f62669f = null;
            this.f62666c = null;
        }
    }
}
