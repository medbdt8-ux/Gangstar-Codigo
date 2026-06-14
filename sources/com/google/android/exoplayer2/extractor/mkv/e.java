package com.google.android.exoplayer2.extractor.mkv;

import android.util.Pair;
import android.util.SparseArray;
import androidx.annotation.CallSuper;
import androidx.media3.common.MimeTypes;
import androidx.work.WorkRequest;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.extractor.g;
import com.google.android.exoplayer2.extractor.h;
import com.google.android.exoplayer2.extractor.i;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.NalUnitUtil;
import com.google.android.exoplayer2.util.Util;
import com.google.android.exoplayer2.util.m;
import com.google.android.exoplayer2.util.q;
import com.google.android.exoplayer2.video.ColorInfo;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import l2.g;
import l2.h;
import l2.j;
import l2.n;

/* JADX INFO: loaded from: classes5.dex */
public class e implements l2.f {

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public static final j f22148c0 = new j() { // from class: com.google.android.exoplayer2.extractor.mkv.d
        @Override // l2.j
        public final l2.f[] createExtractors() {
            return e.w();
        }
    };

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    private static final byte[] f22149d0 = {49, 10, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 32, 45, 45, 62, 32, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 10};

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    private static final byte[] f22150e0 = Util.getUtf8Bytes("Format: Start, End, ReadOrder, Layer, Style, Name, MarginL, MarginR, MarginV, Effect, Text");

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private static final byte[] f22151f0 = {68, 105, 97, 108, 111, 103, 117, 101, 58, 32, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44};

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private static final byte[] f22152g0 = {87, 69, 66, 86, 84, 84, 10, 10, 48, 48, 58, 48, 48, 58, 48, 48, 46, 48, 48, 48, 32, 45, 45, 62, 32, 48, 48, 58, 48, 48, 58, 48, 48, 46, 48, 48, 48, 10};

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private static final UUID f22153h0 = new UUID(72057594037932032L, -9223371306706625679L);

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private static final Map f22154i0;
    private long A;
    private long B;
    private m C;
    private m D;
    private boolean E;
    private boolean F;
    private int G;
    private long H;
    private long I;
    private int J;
    private int K;
    private int[] L;
    private int M;
    private int N;
    private int O;
    private int P;
    private boolean Q;
    private long R;
    private int S;
    private int T;
    private int U;
    private boolean V;
    private boolean W;
    private boolean X;
    private int Y;
    private byte Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.exoplayer2.extractor.mkv.c f22155a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private boolean f22156a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final VarintReader f22157b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private h f22158b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final SparseArray f22159c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f22160d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final q f22161e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final q f22162f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final q f22163g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final q f22164h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final q f22165i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final q f22166j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final q f22167k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final q f22168l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final q f22169m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final q f22170n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private ByteBuffer f22171o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private long f22172p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private long f22173q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private long f22174r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private long f22175s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private long f22176t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private c f22177u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f22178v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f22179w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private long f22180x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f22181y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private long f22182z;

    private final class b implements com.google.android.exoplayer2.extractor.mkv.b {
        private b() {
        }

        @Override // com.google.android.exoplayer2.extractor.mkv.b
        public void binaryElement(int i10, int i11, g gVar) throws IOException {
            e.this.h(i10, i11, gVar);
        }

        @Override // com.google.android.exoplayer2.extractor.mkv.b
        public void endMasterElement(int i10) throws ParserException {
            e.this.k(i10);
        }

        @Override // com.google.android.exoplayer2.extractor.mkv.b
        public void floatElement(int i10, double d10) throws ParserException {
            e.this.n(i10, d10);
        }

        @Override // com.google.android.exoplayer2.extractor.mkv.b
        public int getElementType(int i10) {
            return e.this.q(i10);
        }

        @Override // com.google.android.exoplayer2.extractor.mkv.b
        public void integerElement(int i10, long j10) throws ParserException {
            e.this.t(i10, j10);
        }

        @Override // com.google.android.exoplayer2.extractor.mkv.b
        public boolean isLevel1Element(int i10) {
            return e.this.v(i10);
        }

        @Override // com.google.android.exoplayer2.extractor.mkv.b
        public void startMasterElement(int i10, long j10, long j11) throws ParserException {
            e.this.C(i10, j10, j11);
        }

        @Override // com.google.android.exoplayer2.extractor.mkv.b
        public void stringElement(int i10, String str) throws ParserException {
            e.this.D(i10, str);
        }
    }

    protected static final class c {
        public byte[] N;
        public i T;
        public boolean U;
        public com.google.android.exoplayer2.extractor.h X;
        public int Y;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f22184a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f22185b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f22186c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f22187d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f22188e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f22189f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f22190g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public boolean f22191h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public byte[] f22192i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public h.a f22193j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public byte[] f22194k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public DrmInitData f22195l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public int f22196m = -1;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public int f22197n = -1;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public int f22198o = -1;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public int f22199p = -1;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public int f22200q = 0;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public int f22201r = -1;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public float f22202s = 0.0f;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public float f22203t = 0.0f;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public float f22204u = 0.0f;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public byte[] f22205v = null;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public int f22206w = -1;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public boolean f22207x = false;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public int f22208y = -1;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public int f22209z = -1;
        public int A = -1;
        public int B = 1000;
        public int C = 200;
        public float D = -1.0f;
        public float E = -1.0f;
        public float F = -1.0f;
        public float G = -1.0f;
        public float H = -1.0f;
        public float I = -1.0f;
        public float J = -1.0f;
        public float K = -1.0f;
        public float L = -1.0f;
        public float M = -1.0f;
        public int O = 1;
        public int P = -1;
        public int Q = 8000;
        public long R = 0;
        public long S = 0;
        public boolean V = true;
        private String W = "eng";

        protected c() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void f() {
            Assertions.checkNotNull(this.X);
        }

        private byte[] g(String str) throws ParserException {
            byte[] bArr = this.f22194k;
            if (bArr != null) {
                return bArr;
            }
            throw ParserException.createForMalformedContainer("Missing CodecPrivate for codec " + str, null);
        }

        private byte[] h() {
            if (this.D == -1.0f || this.E == -1.0f || this.F == -1.0f || this.G == -1.0f || this.H == -1.0f || this.I == -1.0f || this.J == -1.0f || this.K == -1.0f || this.L == -1.0f || this.M == -1.0f) {
                return null;
            }
            byte[] bArr = new byte[25];
            ByteBuffer byteBufferOrder = ByteBuffer.wrap(bArr).order(ByteOrder.LITTLE_ENDIAN);
            byteBufferOrder.put((byte) 0);
            byteBufferOrder.putShort((short) ((this.D * 50000.0f) + 0.5f));
            byteBufferOrder.putShort((short) ((this.E * 50000.0f) + 0.5f));
            byteBufferOrder.putShort((short) ((this.F * 50000.0f) + 0.5f));
            byteBufferOrder.putShort((short) ((this.G * 50000.0f) + 0.5f));
            byteBufferOrder.putShort((short) ((this.H * 50000.0f) + 0.5f));
            byteBufferOrder.putShort((short) ((this.I * 50000.0f) + 0.5f));
            byteBufferOrder.putShort((short) ((this.J * 50000.0f) + 0.5f));
            byteBufferOrder.putShort((short) ((this.K * 50000.0f) + 0.5f));
            byteBufferOrder.putShort((short) (this.L + 0.5f));
            byteBufferOrder.putShort((short) (this.M + 0.5f));
            byteBufferOrder.putShort((short) this.B);
            byteBufferOrder.putShort((short) this.C);
            return bArr;
        }

        private static Pair i(q qVar) throws ParserException {
            try {
                qVar.skipBytes(16);
                long littleEndianUnsignedInt = qVar.readLittleEndianUnsignedInt();
                if (littleEndianUnsignedInt == 1482049860) {
                    return new Pair(MimeTypes.VIDEO_DIVX, null);
                }
                if (littleEndianUnsignedInt == 859189832) {
                    return new Pair("video/3gpp", null);
                }
                if (littleEndianUnsignedInt != 826496599) {
                    Log.w("MatroskaExtractor", "Unknown FourCC. Setting mimeType to video/x-unknown");
                    return new Pair("video/x-unknown", null);
                }
                byte[] data = qVar.getData();
                for (int position = qVar.getPosition() + 20; position < data.length - 4; position++) {
                    if (data[position] == 0 && data[position + 1] == 0 && data[position + 2] == 1 && data[position + 3] == 15) {
                        return new Pair("video/wvc1", Collections.singletonList(Arrays.copyOfRange(data, position, data.length)));
                    }
                }
                throw ParserException.createForMalformedContainer("Failed to find FourCC VC1 initialization data", null);
            } catch (ArrayIndexOutOfBoundsException unused) {
                throw ParserException.createForMalformedContainer("Error parsing FourCC private data", null);
            }
        }

        private static boolean j(q qVar) throws ParserException {
            try {
                int littleEndianUnsignedShort = qVar.readLittleEndianUnsignedShort();
                if (littleEndianUnsignedShort == 1) {
                    return true;
                }
                if (littleEndianUnsignedShort != 65534) {
                    return false;
                }
                qVar.setPosition(24);
                if (qVar.readLong() == e.f22153h0.getMostSignificantBits()) {
                    if (qVar.readLong() == e.f22153h0.getLeastSignificantBits()) {
                        return true;
                    }
                }
                return false;
            } catch (ArrayIndexOutOfBoundsException unused) {
                throw ParserException.createForMalformedContainer("Error parsing MS/ACM codec private", null);
            }
        }

        private static List k(byte[] bArr) throws ParserException {
            int i10;
            int i11;
            try {
                if (bArr[0] != 2) {
                    throw ParserException.createForMalformedContainer("Error parsing vorbis codec private", null);
                }
                int i12 = 0;
                int i13 = 1;
                while (true) {
                    i10 = bArr[i13];
                    if ((i10 & 255) != 255) {
                        break;
                    }
                    i12 += 255;
                    i13++;
                }
                int i14 = i13 + 1;
                int i15 = i12 + (i10 & 255);
                int i16 = 0;
                while (true) {
                    i11 = bArr[i14];
                    if ((i11 & 255) != 255) {
                        break;
                    }
                    i16 += 255;
                    i14++;
                }
                int i17 = i14 + 1;
                int i18 = i16 + (i11 & 255);
                if (bArr[i17] != 1) {
                    throw ParserException.createForMalformedContainer("Error parsing vorbis codec private", null);
                }
                byte[] bArr2 = new byte[i15];
                System.arraycopy(bArr, i17, bArr2, 0, i15);
                int i19 = i17 + i15;
                if (bArr[i19] != 3) {
                    throw ParserException.createForMalformedContainer("Error parsing vorbis codec private", null);
                }
                int i20 = i19 + i18;
                if (bArr[i20] != 5) {
                    throw ParserException.createForMalformedContainer("Error parsing vorbis codec private", null);
                }
                byte[] bArr3 = new byte[bArr.length - i20];
                System.arraycopy(bArr, i20, bArr3, 0, bArr.length - i20);
                ArrayList arrayList = new ArrayList(2);
                arrayList.add(bArr2);
                arrayList.add(bArr3);
                return arrayList;
            } catch (ArrayIndexOutOfBoundsException unused) {
                throw ParserException.createForMalformedContainer("Error parsing vorbis codec private", null);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean l(boolean z10) {
            return "A_OPUS".equals(this.f22185b) ? z10 : this.f22189f > 0;
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Removed duplicated region for block: B:205:0x0428  */
        /* JADX WARN: Removed duplicated region for block: B:210:0x043f  */
        /* JADX WARN: Removed duplicated region for block: B:211:0x0441  */
        /* JADX WARN: Removed duplicated region for block: B:214:0x044e  */
        /* JADX WARN: Removed duplicated region for block: B:215:0x0460  */
        /* JADX WARN: Removed duplicated region for block: B:281:0x056a  */
        /* JADX WARN: Removed duplicated region for block: B:4:0x0028  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void initializeOutput(l2.h r20, int r21) throws com.google.android.exoplayer2.ParserException {
            /*
                Method dump skipped, instruction units count: 1664
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.extractor.mkv.e.c.initializeOutput(l2.h, int):void");
        }

        public void outputPendingSampleMetadata() {
            i iVar = this.T;
            if (iVar != null) {
                iVar.outputPendingSampleMetadata(this.X, this.f22193j);
            }
        }

        public void reset() {
            i iVar = this.T;
            if (iVar != null) {
                iVar.reset();
            }
        }
    }

    static {
        HashMap map = new HashMap();
        map.put("htc_video_rotA-000", 0);
        map.put("htc_video_rotA-090", 90);
        map.put("htc_video_rotA-180", 180);
        map.put("htc_video_rotA-270", 270);
        f22154i0 = Collections.unmodifiableMap(map);
    }

    public e() {
        this(0);
    }

    private long A(long j10) throws ParserException {
        long j11 = this.f22174r;
        if (j11 != -9223372036854775807L) {
            return Util.scaleLargeTimestamp(j10, j11, 1000L);
        }
        throw ParserException.createForMalformedContainer("Can't scale timecode prior to timecodeScale being set.", null);
    }

    private static void B(String str, long j10, byte[] bArr) {
        byte[] bArrO;
        int i10;
        str.hashCode();
        switch (str) {
            case "S_TEXT/ASS":
                bArrO = o(j10, "%01d:%02d:%02d:%02d", WorkRequest.MIN_BACKOFF_MILLIS);
                i10 = 21;
                break;
            case "S_TEXT/WEBVTT":
                bArrO = o(j10, "%02d:%02d:%02d.%03d", 1000L);
                i10 = 25;
                break;
            case "S_TEXT/UTF8":
                bArrO = o(j10, "%02d:%02d:%02d,%03d", 1000L);
                i10 = 19;
                break;
            default:
                throw new IllegalArgumentException();
        }
        System.arraycopy(bArrO, 0, bArr, i10, bArrO.length);
    }

    private int E(g gVar, c cVar, int i10, boolean z10) throws IOException {
        int i11;
        if ("S_TEXT/UTF8".equals(cVar.f22185b)) {
            F(gVar, f22149d0, i10);
            return m();
        }
        if ("S_TEXT/ASS".equals(cVar.f22185b)) {
            F(gVar, f22151f0, i10);
            return m();
        }
        if ("S_TEXT/WEBVTT".equals(cVar.f22185b)) {
            F(gVar, f22152g0, i10);
            return m();
        }
        com.google.android.exoplayer2.extractor.h hVar = cVar.X;
        if (!this.V) {
            if (cVar.f22191h) {
                this.O &= -1073741825;
                if (!this.W) {
                    gVar.readFully(this.f22163g.getData(), 0, 1);
                    this.S++;
                    if ((this.f22163g.getData()[0] & 128) == 128) {
                        throw ParserException.createForMalformedContainer("Extension bit is set in signal byte", null);
                    }
                    this.Z = this.f22163g.getData()[0];
                    this.W = true;
                }
                byte b10 = this.Z;
                if ((b10 & 1) == 1) {
                    boolean z11 = (b10 & 2) == 2;
                    this.O |= 1073741824;
                    if (!this.f22156a0) {
                        gVar.readFully(this.f22168l.getData(), 0, 8);
                        this.S += 8;
                        this.f22156a0 = true;
                        this.f22163g.getData()[0] = (byte) ((z11 ? 128 : 0) | 8);
                        this.f22163g.setPosition(0);
                        hVar.sampleData(this.f22163g, 1, 1);
                        this.T++;
                        this.f22168l.setPosition(0);
                        hVar.sampleData(this.f22168l, 8, 1);
                        this.T += 8;
                    }
                    if (z11) {
                        if (!this.X) {
                            gVar.readFully(this.f22163g.getData(), 0, 1);
                            this.S++;
                            this.f22163g.setPosition(0);
                            this.Y = this.f22163g.readUnsignedByte();
                            this.X = true;
                        }
                        int i12 = this.Y * 4;
                        this.f22163g.reset(i12);
                        gVar.readFully(this.f22163g.getData(), 0, i12);
                        this.S += i12;
                        short s10 = (short) ((this.Y / 2) + 1);
                        int i13 = (s10 * 6) + 2;
                        ByteBuffer byteBuffer = this.f22171o;
                        if (byteBuffer == null || byteBuffer.capacity() < i13) {
                            this.f22171o = ByteBuffer.allocate(i13);
                        }
                        this.f22171o.position(0);
                        this.f22171o.putShort(s10);
                        int i14 = 0;
                        int i15 = 0;
                        while (true) {
                            i11 = this.Y;
                            if (i14 >= i11) {
                                break;
                            }
                            int unsignedIntToInt = this.f22163g.readUnsignedIntToInt();
                            if (i14 % 2 == 0) {
                                this.f22171o.putShort((short) (unsignedIntToInt - i15));
                            } else {
                                this.f22171o.putInt(unsignedIntToInt - i15);
                            }
                            i14++;
                            i15 = unsignedIntToInt;
                        }
                        int i16 = (i10 - this.S) - i15;
                        if (i11 % 2 == 1) {
                            this.f22171o.putInt(i16);
                        } else {
                            this.f22171o.putShort((short) i16);
                            this.f22171o.putInt(0);
                        }
                        this.f22169m.reset(this.f22171o.array(), i13);
                        hVar.sampleData(this.f22169m, i13, 1);
                        this.T += i13;
                    }
                }
            } else {
                byte[] bArr = cVar.f22192i;
                if (bArr != null) {
                    this.f22166j.reset(bArr, bArr.length);
                }
            }
            if (cVar.l(z10)) {
                this.O |= 268435456;
                this.f22170n.reset(0);
                int iLimit = (this.f22166j.limit() + i10) - this.S;
                this.f22163g.reset(4);
                this.f22163g.getData()[0] = (byte) ((iLimit >> 24) & 255);
                this.f22163g.getData()[1] = (byte) ((iLimit >> 16) & 255);
                this.f22163g.getData()[2] = (byte) ((iLimit >> 8) & 255);
                this.f22163g.getData()[3] = (byte) (iLimit & 255);
                hVar.sampleData(this.f22163g, 4, 2);
                this.T += 4;
            }
            this.V = true;
        }
        int iLimit2 = i10 + this.f22166j.limit();
        if (!"V_MPEG4/ISO/AVC".equals(cVar.f22185b) && !"V_MPEGH/ISO/HEVC".equals(cVar.f22185b)) {
            if (cVar.T != null) {
                Assertions.checkState(this.f22166j.limit() == 0);
                cVar.T.startSample(gVar);
            }
            while (true) {
                int i17 = this.S;
                if (i17 >= iLimit2) {
                    break;
                }
                int iG = G(gVar, hVar, iLimit2 - i17);
                this.S += iG;
                this.T += iG;
            }
        } else {
            byte[] data = this.f22162f.getData();
            data[0] = 0;
            data[1] = 0;
            data[2] = 0;
            int i18 = cVar.Y;
            int i19 = 4 - i18;
            while (this.S < iLimit2) {
                int i20 = this.U;
                if (i20 == 0) {
                    H(gVar, data, i19, i18);
                    this.S += i18;
                    this.f22162f.setPosition(0);
                    this.U = this.f22162f.readUnsignedIntToInt();
                    this.f22161e.setPosition(0);
                    hVar.sampleData(this.f22161e, 4);
                    this.T += 4;
                } else {
                    int iG2 = G(gVar, hVar, i20);
                    this.S += iG2;
                    this.T += iG2;
                    this.U -= iG2;
                }
            }
        }
        if ("A_VORBIS".equals(cVar.f22185b)) {
            this.f22164h.setPosition(0);
            hVar.sampleData(this.f22164h, 4);
            this.T += 4;
        }
        return m();
    }

    private void F(g gVar, byte[] bArr, int i10) throws IOException {
        int length = bArr.length + i10;
        if (this.f22167k.capacity() < length) {
            this.f22167k.reset(Arrays.copyOf(bArr, length + i10));
        } else {
            System.arraycopy(bArr, 0, this.f22167k.getData(), 0, bArr.length);
        }
        gVar.readFully(this.f22167k.getData(), bArr.length, i10);
        this.f22167k.setPosition(0);
        this.f22167k.setLimit(length);
    }

    private int G(g gVar, com.google.android.exoplayer2.extractor.h hVar, int i10) {
        int iBytesLeft = this.f22166j.bytesLeft();
        if (iBytesLeft <= 0) {
            return hVar.sampleData((f3.d) gVar, i10, false);
        }
        int iMin = Math.min(i10, iBytesLeft);
        hVar.sampleData(this.f22166j, iMin);
        return iMin;
    }

    private void H(g gVar, byte[] bArr, int i10, int i11) throws IOException {
        int iMin = Math.min(i11, this.f22166j.bytesLeft());
        gVar.readFully(bArr, i10 + iMin, i11 - iMin);
        if (iMin > 0) {
            this.f22166j.readBytes(bArr, i10, iMin);
        }
    }

    private void e(int i10) throws ParserException {
        if (this.C == null || this.D == null) {
            throw ParserException.createForMalformedContainer("Element " + i10 + " must be in a Cues", null);
        }
    }

    private void f(int i10) throws ParserException {
        if (this.f22177u != null) {
            return;
        }
        throw ParserException.createForMalformedContainer("Element " + i10 + " must be in a TrackEntry", null);
    }

    private void g() {
        Assertions.checkStateNotNull(this.f22158b0);
    }

    private com.google.android.exoplayer2.extractor.g i(m mVar, m mVar2) {
        int i10;
        if (this.f22173q == -1 || this.f22176t == -9223372036854775807L || mVar == null || mVar.size() == 0 || mVar2 == null || mVar2.size() != mVar.size()) {
            return new g.b(this.f22176t);
        }
        int size = mVar.size();
        int[] iArrCopyOf = new int[size];
        long[] jArrCopyOf = new long[size];
        long[] jArrCopyOf2 = new long[size];
        long[] jArrCopyOf3 = new long[size];
        int i11 = 0;
        for (int i12 = 0; i12 < size; i12++) {
            jArrCopyOf3[i12] = mVar.get(i12);
            jArrCopyOf[i12] = this.f22173q + mVar2.get(i12);
        }
        while (true) {
            i10 = size - 1;
            if (i11 >= i10) {
                break;
            }
            int i13 = i11 + 1;
            iArrCopyOf[i11] = (int) (jArrCopyOf[i13] - jArrCopyOf[i11]);
            jArrCopyOf2[i11] = jArrCopyOf3[i13] - jArrCopyOf3[i11];
            i11 = i13;
        }
        iArrCopyOf[i10] = (int) ((this.f22173q + this.f22172p) - jArrCopyOf[i10]);
        long j10 = this.f22176t - jArrCopyOf3[i10];
        jArrCopyOf2[i10] = j10;
        if (j10 <= 0) {
            Log.w("MatroskaExtractor", "Discarding last cue point with unexpected duration: " + j10);
            iArrCopyOf = Arrays.copyOf(iArrCopyOf, i10);
            jArrCopyOf = Arrays.copyOf(jArrCopyOf, i10);
            jArrCopyOf2 = Arrays.copyOf(jArrCopyOf2, i10);
            jArrCopyOf3 = Arrays.copyOf(jArrCopyOf3, i10);
        }
        return new com.google.android.exoplayer2.extractor.a(iArrCopyOf, jArrCopyOf, jArrCopyOf2, jArrCopyOf3);
    }

    private void j(c cVar, long j10, int i10, int i11, int i12) {
        i iVar = cVar.T;
        if (iVar != null) {
            iVar.sampleMetadata(cVar.X, j10, i10, i11, i12, cVar.f22193j);
        } else {
            if ("S_TEXT/UTF8".equals(cVar.f22185b) || "S_TEXT/ASS".equals(cVar.f22185b) || "S_TEXT/WEBVTT".equals(cVar.f22185b)) {
                if (this.K > 1) {
                    Log.w("MatroskaExtractor", "Skipping subtitle sample in laced block.");
                } else {
                    long j11 = this.I;
                    if (j11 == -9223372036854775807L) {
                        Log.w("MatroskaExtractor", "Skipping subtitle sample with no duration.");
                    } else {
                        B(cVar.f22185b, j11, this.f22167k.getData());
                        int position = this.f22167k.getPosition();
                        while (true) {
                            if (position >= this.f22167k.limit()) {
                                break;
                            }
                            if (this.f22167k.getData()[position] == 0) {
                                this.f22167k.setLimit(position);
                                break;
                            }
                            position++;
                        }
                        com.google.android.exoplayer2.extractor.h hVar = cVar.X;
                        q qVar = this.f22167k;
                        hVar.sampleData(qVar, qVar.limit());
                        i11 += this.f22167k.limit();
                    }
                }
            }
            if ((268435456 & i10) != 0) {
                if (this.K > 1) {
                    this.f22170n.reset(0);
                } else {
                    int iLimit = this.f22170n.limit();
                    cVar.X.sampleData(this.f22170n, iLimit, 2);
                    i11 += iLimit;
                }
            }
            cVar.X.sampleMetadata(j10, i10, i11, i12, cVar.f22193j);
        }
        this.F = true;
    }

    private static int[] l(int[] iArr, int i10) {
        return iArr == null ? new int[i10] : iArr.length >= i10 ? iArr : new int[Math.max(iArr.length * 2, i10)];
    }

    private int m() {
        int i10 = this.T;
        z();
        return i10;
    }

    private static byte[] o(long j10, String str, long j11) {
        Assertions.checkArgument(j10 != -9223372036854775807L);
        int i10 = (int) (j10 / 3600000000L);
        long j12 = j10 - (((long) i10) * 3600000000L);
        int i11 = (int) (j12 / 60000000);
        long j13 = j12 - (((long) i11) * 60000000);
        int i12 = (int) (j13 / 1000000);
        return Util.getUtf8Bytes(String.format(Locale.US, str, Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf((int) ((j13 - (((long) i12) * 1000000)) / j11))));
    }

    private static boolean u(String str) {
        str.hashCode();
        switch (str) {
            case "V_MPEG4/ISO/AP":
            case "V_MPEG4/ISO/SP":
            case "A_MS/ACM":
            case "A_TRUEHD":
            case "A_VORBIS":
            case "A_MPEG/L2":
            case "A_MPEG/L3":
            case "V_MS/VFW/FOURCC":
            case "S_DVBSUB":
            case "V_MPEG4/ISO/ASP":
            case "V_MPEG4/ISO/AVC":
            case "S_VOBSUB":
            case "A_DTS/LOSSLESS":
            case "A_AAC":
            case "A_AC3":
            case "A_DTS":
            case "V_AV1":
            case "V_VP8":
            case "V_VP9":
            case "S_HDMV/PGS":
            case "V_THEORA":
            case "A_DTS/EXPRESS":
            case "A_PCM/FLOAT/IEEE":
            case "A_PCM/INT/BIG":
            case "A_PCM/INT/LIT":
            case "S_TEXT/ASS":
            case "V_MPEGH/ISO/HEVC":
            case "S_TEXT/WEBVTT":
            case "S_TEXT/UTF8":
            case "V_MPEG2":
            case "A_EAC3":
            case "A_FLAC":
            case "A_OPUS":
                return true;
            default:
                return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ l2.f[] w() {
        return new l2.f[]{new e()};
    }

    private boolean x(n nVar, long j10) {
        if (this.f22181y) {
            this.A = j10;
            nVar.f79715a = this.f22182z;
            this.f22181y = false;
            return true;
        }
        if (this.f22178v) {
            long j11 = this.A;
            if (j11 != -1) {
                nVar.f79715a = j11;
                this.A = -1L;
                return true;
            }
        }
        return false;
    }

    private void y(l2.g gVar, int i10) throws IOException {
        if (this.f22163g.limit() >= i10) {
            return;
        }
        if (this.f22163g.capacity() < i10) {
            q qVar = this.f22163g;
            qVar.ensureCapacity(Math.max(qVar.capacity() * 2, i10));
        }
        gVar.readFully(this.f22163g.getData(), this.f22163g.limit(), i10 - this.f22163g.limit());
        this.f22163g.setLimit(i10);
    }

    private void z() {
        this.S = 0;
        this.T = 0;
        this.U = 0;
        this.V = false;
        this.W = false;
        this.X = false;
        this.Y = 0;
        this.Z = (byte) 0;
        this.f22156a0 = false;
        this.f22166j.reset(0);
    }

    protected void C(int i10, long j10, long j11) throws ParserException {
        g();
        if (i10 == 160) {
            this.Q = false;
            this.R = 0L;
            return;
        }
        if (i10 == 174) {
            this.f22177u = new c();
            return;
        }
        if (i10 == 187) {
            this.E = false;
            return;
        }
        if (i10 == 19899) {
            this.f22179w = -1;
            this.f22180x = -1L;
            return;
        }
        if (i10 == 20533) {
            p(i10).f22191h = true;
            return;
        }
        if (i10 == 21968) {
            p(i10).f22207x = true;
            return;
        }
        if (i10 == 408125543) {
            long j12 = this.f22173q;
            if (j12 != -1 && j12 != j10) {
                throw ParserException.createForMalformedContainer("Multiple Segment elements not supported", null);
            }
            this.f22173q = j10;
            this.f22172p = j11;
            return;
        }
        if (i10 == 475249515) {
            this.C = new m();
            this.D = new m();
        } else if (i10 == 524531317 && !this.f22178v) {
            if (this.f22160d && this.f22182z != -1) {
                this.f22181y = true;
            } else {
                this.f22158b0.seekMap(new g.b(this.f22176t));
                this.f22178v = true;
            }
        }
    }

    protected void D(int i10, String str) throws ParserException {
        if (i10 == 134) {
            p(i10).f22185b = str;
            return;
        }
        if (i10 != 17026) {
            if (i10 == 21358) {
                p(i10).f22184a = str;
                return;
            } else {
                if (i10 != 2274716) {
                    return;
                }
                p(i10).W = str;
                return;
            }
        }
        if ("webm".equals(str) || "matroska".equals(str)) {
            return;
        }
        throw ParserException.createForMalformedContainer("DocType " + str + " not supported", null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:85:0x0231, code lost:
    
        throw com.google.android.exoplayer2.ParserException.createForMalformedContainer("EBML lacing sample size out of range.", null);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    protected void h(int r22, int r23, l2.g r24) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 749
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.extractor.mkv.e.h(int, int, l2.g):void");
    }

    @Override // l2.f
    public final void init(l2.h hVar) {
        this.f22158b0 = hVar;
    }

    protected void k(int i10) throws ParserException {
        g();
        if (i10 == 160) {
            if (this.G != 2) {
                return;
            }
            c cVar = (c) this.f22159c.get(this.M);
            cVar.f();
            if (this.R > 0 && "A_OPUS".equals(cVar.f22185b)) {
                this.f22170n.reset(ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putLong(this.R).array());
            }
            int i11 = 0;
            for (int i12 = 0; i12 < this.K; i12++) {
                i11 += this.L[i12];
            }
            int i13 = 0;
            while (i13 < this.K) {
                long j10 = this.H + ((long) ((cVar.f22188e * i13) / 1000));
                int i14 = this.O;
                if (i13 == 0 && !this.Q) {
                    i14 |= 1;
                }
                int i15 = this.L[i13];
                int i16 = i11 - i15;
                j(cVar, j10, i14, i15, i16);
                i13++;
                i11 = i16;
            }
            this.G = 0;
            return;
        }
        if (i10 == 174) {
            c cVar2 = (c) Assertions.checkStateNotNull(this.f22177u);
            String str = cVar2.f22185b;
            if (str == null) {
                throw ParserException.createForMalformedContainer("CodecId is missing in TrackEntry element", null);
            }
            if (u(str)) {
                cVar2.initializeOutput(this.f22158b0, cVar2.f22186c);
                this.f22159c.put(cVar2.f22186c, cVar2);
            }
            this.f22177u = null;
            return;
        }
        if (i10 == 19899) {
            int i17 = this.f22179w;
            if (i17 != -1) {
                long j11 = this.f22180x;
                if (j11 != -1) {
                    if (i17 == 475249515) {
                        this.f22182z = j11;
                        return;
                    }
                    return;
                }
            }
            throw ParserException.createForMalformedContainer("Mandatory element SeekID or SeekPosition not found", null);
        }
        if (i10 == 25152) {
            f(i10);
            c cVar3 = this.f22177u;
            if (cVar3.f22191h) {
                if (cVar3.f22193j == null) {
                    throw ParserException.createForMalformedContainer("Encrypted Track found but ContentEncKeyID was not found", null);
                }
                cVar3.f22195l = new DrmInitData(new DrmInitData.SchemeData(C.f21022a, "video/webm", this.f22177u.f22193j.f22101b));
                return;
            }
            return;
        }
        if (i10 == 28032) {
            f(i10);
            c cVar4 = this.f22177u;
            if (cVar4.f22191h && cVar4.f22192i != null) {
                throw ParserException.createForMalformedContainer("Combining encryption and compression is not supported", null);
            }
            return;
        }
        if (i10 == 357149030) {
            if (this.f22174r == -9223372036854775807L) {
                this.f22174r = 1000000L;
            }
            long j12 = this.f22175s;
            if (j12 != -9223372036854775807L) {
                this.f22176t = A(j12);
                return;
            }
            return;
        }
        if (i10 == 374648427) {
            if (this.f22159c.size() == 0) {
                throw ParserException.createForMalformedContainer("No valid tracks were found", null);
            }
            this.f22158b0.endTracks();
        } else {
            if (i10 != 475249515) {
                return;
            }
            if (!this.f22178v) {
                this.f22158b0.seekMap(i(this.C, this.D));
                this.f22178v = true;
            }
            this.C = null;
            this.D = null;
        }
    }

    protected void n(int i10, double d10) {
        if (i10 == 181) {
            p(i10).Q = (int) d10;
        }
        if (i10 == 17545) {
            this.f22175s = (long) d10;
            return;
        }
        switch (i10) {
            case 21969:
                p(i10).D = (float) d10;
                break;
            case 21970:
                p(i10).E = (float) d10;
                break;
            case 21971:
                p(i10).F = (float) d10;
                break;
            case 21972:
                p(i10).G = (float) d10;
                break;
            case 21973:
                p(i10).H = (float) d10;
                break;
            case 21974:
                p(i10).I = (float) d10;
                break;
            case 21975:
                p(i10).J = (float) d10;
                break;
            case 21976:
                p(i10).K = (float) d10;
                break;
            case 21977:
                p(i10).L = (float) d10;
                break;
            case 21978:
                p(i10).M = (float) d10;
                break;
            default:
                switch (i10) {
                    case 30323:
                        p(i10).f22202s = (float) d10;
                        break;
                    case 30324:
                        p(i10).f22203t = (float) d10;
                        break;
                    case 30325:
                        p(i10).f22204u = (float) d10;
                        break;
                }
                break;
        }
    }

    protected c p(int i10) throws ParserException {
        f(i10);
        return this.f22177u;
    }

    protected int q(int i10) {
        switch (i10) {
            case MRAID_JS_WRITE_FAILED_VALUE:
            case PRIVACY_URL_ERROR_VALUE:
            case 155:
            case 159:
            case 176:
            case 179:
            case 186:
            case 215:
            case 231:
            case 238:
            case 241:
            case 251:
            case 16871:
            case 16980:
            case 17029:
            case 17143:
            case 18401:
            case 18408:
            case 20529:
            case 20530:
            case 21420:
            case 21432:
            case 21680:
            case 21682:
            case 21690:
            case 21930:
            case 21945:
            case 21946:
            case 21947:
            case 21948:
            case 21949:
            case 21998:
            case 22186:
            case 22203:
            case 25188:
            case 30114:
            case 30321:
            case 2352003:
            case 2807729:
                return 2;
            case 134:
            case 17026:
            case 21358:
            case 2274716:
                return 3;
            case 160:
            case 166:
            case 174:
            case 183:
            case 187:
            case 224:
            case AD_LOAD_FAIL_PLACEMENT_ID_MISMATCH_VALUE:
            case 16868:
            case 18407:
            case 19899:
            case 20532:
            case 20533:
            case 21936:
            case 21968:
            case 25152:
            case 28032:
            case 30113:
            case 30320:
            case 290298740:
            case 357149030:
            case 374648427:
            case 408125543:
            case 440786851:
            case 475249515:
            case 524531317:
                return 1;
            case 161:
            case 163:
            case 165:
            case 16877:
            case 16981:
            case 18402:
            case 21419:
            case 25506:
            case 30322:
                return 4;
            case 181:
            case 17545:
            case 21969:
            case 21970:
            case 21971:
            case 21972:
            case 21973:
            case 21974:
            case 21975:
            case 21976:
            case 21977:
            case 21978:
            case 30323:
            case 30324:
            case 30325:
                return 5;
            default:
                return 0;
        }
    }

    protected void r(c cVar, l2.g gVar, int i10) throws IOException {
        if (cVar.f22190g != 1685485123 && cVar.f22190g != 1685480259) {
            gVar.skipFully(i10);
            return;
        }
        byte[] bArr = new byte[i10];
        cVar.N = bArr;
        gVar.readFully(bArr, 0, i10);
    }

    @Override // l2.f
    public final int read(l2.g gVar, n nVar) throws IOException {
        this.F = false;
        boolean z10 = true;
        while (z10 && !this.F) {
            z10 = this.f22155a.read(gVar);
            if (z10 && x(nVar, gVar.getPosition())) {
                return 1;
            }
        }
        if (z10) {
            return 0;
        }
        for (int i10 = 0; i10 < this.f22159c.size(); i10++) {
            c cVar = (c) this.f22159c.valueAt(i10);
            cVar.f();
            cVar.outputPendingSampleMetadata();
        }
        return -1;
    }

    @Override // l2.f
    public final void release() {
    }

    protected void s(c cVar, int i10, l2.g gVar, int i11) throws IOException {
        if (i10 != 4 || !"V_VP9".equals(cVar.f22185b)) {
            gVar.skipFully(i11);
        } else {
            this.f22170n.reset(i11);
            gVar.readFully(this.f22170n.getData(), 0, i11);
        }
    }

    @Override // l2.f
    @CallSuper
    public void seek(long j10, long j11) {
        this.B = -9223372036854775807L;
        this.G = 0;
        this.f22155a.reset();
        this.f22157b.reset();
        z();
        for (int i10 = 0; i10 < this.f22159c.size(); i10++) {
            ((c) this.f22159c.valueAt(i10)).reset();
        }
    }

    @Override // l2.f
    public final boolean sniff(l2.g gVar) throws IOException {
        return new f().sniff(gVar);
    }

    protected void t(int i10, long j10) throws ParserException {
        if (i10 == 20529) {
            if (j10 == 0) {
                return;
            }
            throw ParserException.createForMalformedContainer("ContentEncodingOrder " + j10 + " not supported", null);
        }
        if (i10 == 20530) {
            if (j10 == 1) {
                return;
            }
            throw ParserException.createForMalformedContainer("ContentEncodingScope " + j10 + " not supported", null);
        }
        switch (i10) {
            case MRAID_JS_WRITE_FAILED_VALUE:
                p(i10).f22187d = (int) j10;
                return;
            case PRIVACY_URL_ERROR_VALUE:
                p(i10).V = j10 == 1;
                return;
            case 155:
                this.I = A(j10);
                return;
            case 159:
                p(i10).O = (int) j10;
                return;
            case 176:
                p(i10).f22196m = (int) j10;
                return;
            case 179:
                e(i10);
                this.C.add(A(j10));
                return;
            case 186:
                p(i10).f22197n = (int) j10;
                return;
            case 215:
                p(i10).f22186c = (int) j10;
                return;
            case 231:
                this.B = A(j10);
                return;
            case 238:
                this.P = (int) j10;
                return;
            case 241:
                if (this.E) {
                    return;
                }
                e(i10);
                this.D.add(j10);
                this.E = true;
                return;
            case 251:
                this.Q = true;
                return;
            case 16871:
                p(i10).f22190g = (int) j10;
                return;
            case 16980:
                if (j10 == 3) {
                    return;
                }
                throw ParserException.createForMalformedContainer("ContentCompAlgo " + j10 + " not supported", null);
            case 17029:
                if (j10 < 1 || j10 > 2) {
                    throw ParserException.createForMalformedContainer("DocTypeReadVersion " + j10 + " not supported", null);
                }
                return;
            case 17143:
                if (j10 == 1) {
                    return;
                }
                throw ParserException.createForMalformedContainer("EBMLReadVersion " + j10 + " not supported", null);
            case 18401:
                if (j10 == 5) {
                    return;
                }
                throw ParserException.createForMalformedContainer("ContentEncAlgo " + j10 + " not supported", null);
            case 18408:
                if (j10 == 1) {
                    return;
                }
                throw ParserException.createForMalformedContainer("AESSettingsCipherMode " + j10 + " not supported", null);
            case 21420:
                this.f22180x = j10 + this.f22173q;
                return;
            case 21432:
                int i11 = (int) j10;
                f(i10);
                if (i11 == 0) {
                    this.f22177u.f22206w = 0;
                    return;
                }
                if (i11 == 1) {
                    this.f22177u.f22206w = 2;
                    return;
                } else if (i11 == 3) {
                    this.f22177u.f22206w = 1;
                    return;
                } else {
                    if (i11 != 15) {
                        return;
                    }
                    this.f22177u.f22206w = 3;
                    return;
                }
            case 21680:
                p(i10).f22198o = (int) j10;
                return;
            case 21682:
                p(i10).f22200q = (int) j10;
                return;
            case 21690:
                p(i10).f22199p = (int) j10;
                return;
            case 21930:
                p(i10).U = j10 == 1;
                return;
            case 21998:
                p(i10).f22189f = (int) j10;
                return;
            case 22186:
                p(i10).R = j10;
                return;
            case 22203:
                p(i10).S = j10;
                return;
            case 25188:
                p(i10).P = (int) j10;
                return;
            case 30114:
                this.R = j10;
                return;
            case 30321:
                f(i10);
                int i12 = (int) j10;
                if (i12 == 0) {
                    this.f22177u.f22201r = 0;
                    return;
                }
                if (i12 == 1) {
                    this.f22177u.f22201r = 1;
                    return;
                } else if (i12 == 2) {
                    this.f22177u.f22201r = 2;
                    return;
                } else {
                    if (i12 != 3) {
                        return;
                    }
                    this.f22177u.f22201r = 3;
                    return;
                }
            case 2352003:
                p(i10).f22188e = (int) j10;
                return;
            case 2807729:
                this.f22174r = j10;
                return;
            default:
                switch (i10) {
                    case 21945:
                        f(i10);
                        int i13 = (int) j10;
                        if (i13 == 1) {
                            this.f22177u.A = 2;
                            return;
                        } else {
                            if (i13 != 2) {
                                return;
                            }
                            this.f22177u.A = 1;
                            return;
                        }
                    case 21946:
                        f(i10);
                        int iIsoTransferCharacteristicsToColorTransfer = ColorInfo.isoTransferCharacteristicsToColorTransfer((int) j10);
                        if (iIsoTransferCharacteristicsToColorTransfer != -1) {
                            this.f22177u.f22209z = iIsoTransferCharacteristicsToColorTransfer;
                            return;
                        }
                        return;
                    case 21947:
                        f(i10);
                        this.f22177u.f22207x = true;
                        int iIsoColorPrimariesToColorSpace = ColorInfo.isoColorPrimariesToColorSpace((int) j10);
                        if (iIsoColorPrimariesToColorSpace != -1) {
                            this.f22177u.f22208y = iIsoColorPrimariesToColorSpace;
                            return;
                        }
                        return;
                    case 21948:
                        p(i10).B = (int) j10;
                        return;
                    case 21949:
                        p(i10).C = (int) j10;
                        return;
                    default:
                        return;
                }
        }
    }

    protected boolean v(int i10) {
        return i10 == 357149030 || i10 == 524531317 || i10 == 475249515 || i10 == 374648427;
    }

    public e(int i10) {
        this(new com.google.android.exoplayer2.extractor.mkv.a(), i10);
    }

    e(com.google.android.exoplayer2.extractor.mkv.c cVar, int i10) {
        this.f22173q = -1L;
        this.f22174r = -9223372036854775807L;
        this.f22175s = -9223372036854775807L;
        this.f22176t = -9223372036854775807L;
        this.f22182z = -1L;
        this.A = -1L;
        this.B = -9223372036854775807L;
        this.f22155a = cVar;
        cVar.init(new b());
        this.f22160d = (i10 & 1) == 0;
        this.f22157b = new VarintReader();
        this.f22159c = new SparseArray();
        this.f22163g = new q(4);
        this.f22164h = new q(ByteBuffer.allocate(4).putInt(-1).array());
        this.f22165i = new q(4);
        this.f22161e = new q(NalUnitUtil.f25237a);
        this.f22162f = new q(4);
        this.f22166j = new q();
        this.f22167k = new q();
        this.f22168l = new q(8);
        this.f22169m = new q();
        this.f22170n = new q();
        this.L = new int[1];
    }
}
