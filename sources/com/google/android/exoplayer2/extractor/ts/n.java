package com.google.android.exoplayer2.extractor.ts;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.extractor.ts.g0;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.NalUnitUtil;
import com.google.android.exoplayer2.util.Util;
import java.util.Arrays;
import java.util.Collections;

/* JADX INFO: loaded from: classes5.dex */
public final class n implements l {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final float[] f22668l = {1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 1.0f};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final h0 f22669a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.exoplayer2.util.q f22670b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean[] f22671c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final a f22672d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final t f22673e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private b f22674f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f22675g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private String f22676h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private com.google.android.exoplayer2.extractor.h f22677i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f22678j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f22679k;

    private static final class a {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final byte[] f22680f = {0, 0, 1};

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f22681a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f22682b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f22683c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f22684d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public byte[] f22685e;

        public a(int i10) {
            this.f22685e = new byte[i10];
        }

        public void onData(byte[] bArr, int i10, int i11) {
            if (this.f22681a) {
                int i12 = i11 - i10;
                byte[] bArr2 = this.f22685e;
                int length = bArr2.length;
                int i13 = this.f22683c;
                if (length < i13 + i12) {
                    this.f22685e = Arrays.copyOf(bArr2, (i13 + i12) * 2);
                }
                System.arraycopy(bArr, i10, this.f22685e, this.f22683c, i12);
                this.f22683c += i12;
            }
        }

        public boolean onStartCode(int i10, int i11) {
            int i12 = this.f22682b;
            if (i12 != 0) {
                if (i12 != 1) {
                    if (i12 != 2) {
                        if (i12 != 3) {
                            if (i12 != 4) {
                                throw new IllegalStateException();
                            }
                            if (i10 == 179 || i10 == 181) {
                                this.f22683c -= i11;
                                this.f22681a = false;
                                return true;
                            }
                        } else if ((i10 & 240) != 32) {
                            Log.w("H263Reader", "Unexpected start code value");
                            reset();
                        } else {
                            this.f22684d = this.f22683c;
                            this.f22682b = 4;
                        }
                    } else if (i10 > 31) {
                        Log.w("H263Reader", "Unexpected start code value");
                        reset();
                    } else {
                        this.f22682b = 3;
                    }
                } else if (i10 != 181) {
                    Log.w("H263Reader", "Unexpected start code value");
                    reset();
                } else {
                    this.f22682b = 2;
                }
            } else if (i10 == 176) {
                this.f22682b = 1;
                this.f22681a = true;
            }
            byte[] bArr = f22680f;
            onData(bArr, 0, bArr.length);
            return false;
        }

        public void reset() {
            this.f22681a = false;
            this.f22683c = 0;
            this.f22682b = 0;
        }
    }

    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final com.google.android.exoplayer2.extractor.h f22686a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f22687b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f22688c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f22689d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f22690e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f22691f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private long f22692g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private long f22693h;

        public b(com.google.android.exoplayer2.extractor.h hVar) {
            this.f22686a = hVar;
        }

        public void onData(byte[] bArr, int i10, int i11) {
            if (this.f22688c) {
                int i12 = this.f22691f;
                int i13 = (i10 + 1) - i12;
                if (i13 >= i11) {
                    this.f22691f = i12 + (i11 - i10);
                } else {
                    this.f22689d = ((bArr[i13] & 192) >> 6) == 0;
                    this.f22688c = false;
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
            if (this.f22690e == 182 && z10 && this.f22687b) {
                long j11 = this.f22693h;
                if (j11 != -9223372036854775807L) {
                    this.f22686a.sampleMetadata(j11, this.f22689d ? 1 : 0, (int) (j10 - this.f22692g), i10, null);
                }
            }
            if (this.f22690e != 179) {
                this.f22692g = j10;
            }
        }

        public void onStartCode(int i10, long j10) {
            this.f22690e = i10;
            this.f22689d = false;
            this.f22687b = i10 == 182 || i10 == 179;
            this.f22688c = i10 == 182;
            this.f22691f = 0;
            this.f22693h = j10;
        }

        public void reset() {
            this.f22687b = false;
            this.f22688c = false;
            this.f22689d = false;
            this.f22690e = -1;
        }
    }

    public n() {
        this(null);
    }

    private static Format a(a aVar, int i10, String str) {
        byte[] bArrCopyOf = Arrays.copyOf(aVar.f22685e, aVar.f22683c);
        com.google.android.exoplayer2.util.p pVar = new com.google.android.exoplayer2.util.p(bArrCopyOf);
        pVar.skipBytes(i10);
        pVar.skipBytes(4);
        pVar.skipBit();
        pVar.skipBits(8);
        if (pVar.readBit()) {
            pVar.skipBits(4);
            pVar.skipBits(3);
        }
        int bits = pVar.readBits(4);
        float f10 = 1.0f;
        if (bits == 15) {
            int bits2 = pVar.readBits(8);
            int bits3 = pVar.readBits(8);
            if (bits3 == 0) {
                Log.w("H263Reader", "Invalid aspect ratio");
            } else {
                f10 = bits2 / bits3;
            }
        } else {
            float[] fArr = f22668l;
            if (bits < fArr.length) {
                f10 = fArr[bits];
            } else {
                Log.w("H263Reader", "Invalid aspect ratio");
            }
        }
        if (pVar.readBit()) {
            pVar.skipBits(2);
            pVar.skipBits(1);
            if (pVar.readBit()) {
                pVar.skipBits(15);
                pVar.skipBit();
                pVar.skipBits(15);
                pVar.skipBit();
                pVar.skipBits(15);
                pVar.skipBit();
                pVar.skipBits(3);
                pVar.skipBits(11);
                pVar.skipBit();
                pVar.skipBits(15);
                pVar.skipBit();
            }
        }
        if (pVar.readBits(2) != 0) {
            Log.w("H263Reader", "Unhandled video object layer shape");
        }
        pVar.skipBit();
        int bits4 = pVar.readBits(16);
        pVar.skipBit();
        if (pVar.readBit()) {
            if (bits4 == 0) {
                Log.w("H263Reader", "Invalid vop_increment_time_resolution");
            } else {
                int i11 = 0;
                for (int i12 = bits4 - 1; i12 > 0; i12 >>= 1) {
                    i11++;
                }
                pVar.skipBits(i11);
            }
        }
        pVar.skipBit();
        int bits5 = pVar.readBits(13);
        pVar.skipBit();
        int bits6 = pVar.readBits(13);
        pVar.skipBit();
        pVar.skipBit();
        return new Format.b().setId(str).setSampleMimeType("video/mp4v-es").setWidth(bits5).setHeight(bits6).setPixelWidthHeightRatio(f10).setInitializationData(Collections.singletonList(bArrCopyOf)).build();
    }

    @Override // com.google.android.exoplayer2.extractor.ts.l
    public void consume(com.google.android.exoplayer2.util.q qVar) {
        Assertions.checkStateNotNull(this.f22674f);
        Assertions.checkStateNotNull(this.f22677i);
        int position = qVar.getPosition();
        int iLimit = qVar.limit();
        byte[] data = qVar.getData();
        this.f22675g += (long) qVar.bytesLeft();
        this.f22677i.sampleData(qVar, qVar.bytesLeft());
        while (true) {
            int iFindNalUnit = NalUnitUtil.findNalUnit(data, position, iLimit, this.f22671c);
            if (iFindNalUnit == iLimit) {
                break;
            }
            int i10 = iFindNalUnit + 3;
            int i11 = qVar.getData()[i10] & 255;
            int i12 = iFindNalUnit - position;
            int i13 = 0;
            if (!this.f22678j) {
                if (i12 > 0) {
                    this.f22672d.onData(data, position, iFindNalUnit);
                }
                if (this.f22672d.onStartCode(i11, i12 < 0 ? -i12 : 0)) {
                    com.google.android.exoplayer2.extractor.h hVar = this.f22677i;
                    a aVar = this.f22672d;
                    hVar.format(a(aVar, aVar.f22684d, (String) Assertions.checkNotNull(this.f22676h)));
                    this.f22678j = true;
                }
            }
            this.f22674f.onData(data, position, iFindNalUnit);
            t tVar = this.f22673e;
            if (tVar != null) {
                if (i12 > 0) {
                    tVar.appendToNalUnit(data, position, iFindNalUnit);
                } else {
                    i13 = -i12;
                }
                if (this.f22673e.endNalUnit(i13)) {
                    t tVar2 = this.f22673e;
                    ((com.google.android.exoplayer2.util.q) Util.castNonNull(this.f22670b)).reset(this.f22673e.f22812d, NalUnitUtil.unescapeStream(tVar2.f22812d, tVar2.f22813e));
                    ((h0) Util.castNonNull(this.f22669a)).consume(this.f22679k, this.f22670b);
                }
                if (i11 == 178 && qVar.getData()[iFindNalUnit + 2] == 1) {
                    this.f22673e.startNalUnit(i11);
                }
            }
            int i14 = iLimit - iFindNalUnit;
            this.f22674f.onDataEnd(this.f22675g - ((long) i14), i14, this.f22678j);
            this.f22674f.onStartCode(i11, this.f22679k);
            position = i10;
        }
        if (!this.f22678j) {
            this.f22672d.onData(data, position, iLimit);
        }
        this.f22674f.onData(data, position, iLimit);
        t tVar3 = this.f22673e;
        if (tVar3 != null) {
            tVar3.appendToNalUnit(data, position, iLimit);
        }
    }

    @Override // com.google.android.exoplayer2.extractor.ts.l
    public void createTracks(l2.h hVar, g0.d dVar) {
        dVar.generateNewId();
        this.f22676h = dVar.getFormatId();
        com.google.android.exoplayer2.extractor.h hVarTrack = hVar.track(dVar.getTrackId(), 2);
        this.f22677i = hVarTrack;
        this.f22674f = new b(hVarTrack);
        h0 h0Var = this.f22669a;
        if (h0Var != null) {
            h0Var.createTracks(hVar, dVar);
        }
    }

    @Override // com.google.android.exoplayer2.extractor.ts.l
    public void packetFinished() {
    }

    @Override // com.google.android.exoplayer2.extractor.ts.l
    public void packetStarted(long j10, int i10) {
        if (j10 != -9223372036854775807L) {
            this.f22679k = j10;
        }
    }

    @Override // com.google.android.exoplayer2.extractor.ts.l
    public void seek() {
        NalUnitUtil.clearPrefixFlags(this.f22671c);
        this.f22672d.reset();
        b bVar = this.f22674f;
        if (bVar != null) {
            bVar.reset();
        }
        t tVar = this.f22673e;
        if (tVar != null) {
            tVar.reset();
        }
        this.f22675g = 0L;
        this.f22679k = -9223372036854775807L;
    }

    n(h0 h0Var) {
        this.f22669a = h0Var;
        this.f22671c = new boolean[4];
        this.f22672d = new a(128);
        this.f22679k = -9223372036854775807L;
        if (h0Var != null) {
            this.f22673e = new t(178, 128);
            this.f22670b = new com.google.android.exoplayer2.util.q();
        } else {
            this.f22673e = null;
            this.f22670b = null;
        }
    }
}
