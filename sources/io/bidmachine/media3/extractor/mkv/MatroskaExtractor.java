package io.bidmachine.media3.extractor.mkv;

import android.util.Pair;
import android.util.SparseArray;
import androidx.annotation.CallSuper;
import androidx.media3.common.MimeTypes;
import androidx.work.WorkRequest;
import e8.g;
import e8.i;
import e8.n;
import io.bidmachine.media3.common.C;
import io.bidmachine.media3.common.ColorInfo;
import io.bidmachine.media3.common.DrmInitData;
import io.bidmachine.media3.common.ParserException;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.common.util.Log;
import io.bidmachine.media3.common.util.Util;
import io.bidmachine.media3.common.util.p;
import io.bidmachine.media3.common.util.v;
import io.bidmachine.media3.container.NalUnitUtil;
import io.bidmachine.media3.extractor.h;
import io.bidmachine.media3.extractor.k;
import io.bidmachine.media3.extractor.l;
import io.bidmachine.media3.extractor.text.SubtitleParser;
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
import java.util.Objects;
import java.util.UUID;

/* JADX INFO: loaded from: classes9.dex */
public class MatroskaExtractor implements e8.e {

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public static final i f61772f0 = new i() { // from class: io.bidmachine.media3.extractor.mkv.e
        @Override // e8.i
        public final e8.e[] createExtractors() {
            return MatroskaExtractor.y();
        }
    };

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private static final byte[] f61773g0 = {49, 10, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 32, 45, 45, 62, 32, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 10};

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private static final byte[] f61774h0 = Util.getUtf8Bytes("Format: Start, End, ReadOrder, Layer, Style, Name, MarginL, MarginR, MarginV, Effect, Text");

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private static final byte[] f61775i0 = {68, 105, 97, 108, 111, 103, 117, 101, 58, 32, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44};

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private static final byte[] f61776j0 = {87, 69, 66, 86, 84, 84, 10, 10, 48, 48, 58, 48, 48, 58, 48, 48, 46, 48, 48, 48, 32, 45, 45, 62, 32, 48, 48, 58, 48, 48, 58, 48, 48, 46, 48, 48, 48, 10};

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private static final UUID f61777k0 = new UUID(72057594037932032L, -9223371306706625679L);

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private static final Map f61778l0;
    private long A;
    private boolean B;
    private long C;
    private long D;
    private long E;
    private p F;
    private p G;
    private boolean H;
    private boolean I;
    private int J;
    private long K;
    private long L;
    private int M;
    private int N;
    private int[] O;
    private int P;
    private int Q;
    private int R;
    private int S;
    private boolean T;
    private long U;
    private int V;
    private int W;
    private int X;
    private boolean Y;
    private boolean Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final io.bidmachine.media3.extractor.mkv.c f61779a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private boolean f61780a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final VarintReader f61781b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private int f61782b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final SparseArray f61783c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private byte f61784c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f61785d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    private boolean f61786d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f61787e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    private g f61788e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final SubtitleParser.a f61789f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final v f61790g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final v f61791h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final v f61792i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final v f61793j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final v f61794k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final v f61795l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final v f61796m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final v f61797n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final v f61798o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final v f61799p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private ByteBuffer f61800q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private long f61801r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private long f61802s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private long f61803t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private long f61804u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private long f61805v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f61806w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private c f61807x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f61808y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f61809z;

    private final class b implements io.bidmachine.media3.extractor.mkv.b {
        private b() {
        }

        @Override // io.bidmachine.media3.extractor.mkv.b
        public void binaryElement(int i10, int i11, e8.f fVar) throws IOException {
            MatroskaExtractor.this.i(i10, i11, fVar);
        }

        @Override // io.bidmachine.media3.extractor.mkv.b
        public void endMasterElement(int i10) throws ParserException {
            MatroskaExtractor.this.l(i10);
        }

        @Override // io.bidmachine.media3.extractor.mkv.b
        public void floatElement(int i10, double d10) throws ParserException {
            MatroskaExtractor.this.o(i10, d10);
        }

        @Override // io.bidmachine.media3.extractor.mkv.b
        public int getElementType(int i10) {
            return MatroskaExtractor.this.r(i10);
        }

        @Override // io.bidmachine.media3.extractor.mkv.b
        public void integerElement(int i10, long j10) throws ParserException {
            MatroskaExtractor.this.u(i10, j10);
        }

        @Override // io.bidmachine.media3.extractor.mkv.b
        public boolean isLevel1Element(int i10) {
            return MatroskaExtractor.this.w(i10);
        }

        @Override // io.bidmachine.media3.extractor.mkv.b
        public void startMasterElement(int i10, long j10, long j11) throws ParserException {
            MatroskaExtractor.this.E(i10, j10, j11);
        }

        @Override // io.bidmachine.media3.extractor.mkv.b
        public void stringElement(int i10, String str) throws ParserException {
            MatroskaExtractor.this.F(i10, str);
        }
    }

    protected static final class c {
        public byte[] P;
        public l V;
        public boolean W;
        public k Z;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f61811a;

        /* JADX INFO: renamed from: a0, reason: collision with root package name */
        public int f61812a0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f61813b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public String f61814c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f61815d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f61816e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f61817f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f61818g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private int f61819h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public boolean f61820i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public byte[] f61821j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public k.a f61822k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public byte[] f61823l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public DrmInitData f61824m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public int f61825n = -1;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public int f61826o = -1;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public int f61827p = -1;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public int f61828q = -1;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public int f61829r = -1;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public int f61830s = 0;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public int f61831t = -1;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public float f61832u = 0.0f;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public float f61833v = 0.0f;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public float f61834w = 0.0f;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public byte[] f61835x = null;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public int f61836y = -1;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public boolean f61837z = false;
        public int A = -1;
        public int B = -1;
        public int C = -1;
        public int D = 1000;
        public int E = 200;
        public float F = -1.0f;
        public float G = -1.0f;
        public float H = -1.0f;
        public float I = -1.0f;
        public float J = -1.0f;
        public float K = -1.0f;
        public float L = -1.0f;
        public float M = -1.0f;
        public float N = -1.0f;
        public float O = -1.0f;
        public int Q = 1;
        public int R = -1;
        public int S = 8000;
        public long T = 0;
        public long U = 0;
        public boolean X = true;
        private String Y = "eng";

        protected c() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void f() {
            Assertions.checkNotNull(this.Z);
        }

        private byte[] g(String str) throws ParserException {
            byte[] bArr = this.f61823l;
            if (bArr != null) {
                return bArr;
            }
            throw ParserException.createForMalformedContainer("Missing CodecPrivate for codec " + str, null);
        }

        private byte[] h() {
            if (this.F == -1.0f || this.G == -1.0f || this.H == -1.0f || this.I == -1.0f || this.J == -1.0f || this.K == -1.0f || this.L == -1.0f || this.M == -1.0f || this.N == -1.0f || this.O == -1.0f) {
                return null;
            }
            byte[] bArr = new byte[25];
            ByteBuffer byteBufferOrder = ByteBuffer.wrap(bArr).order(ByteOrder.LITTLE_ENDIAN);
            byteBufferOrder.put((byte) 0);
            byteBufferOrder.putShort((short) ((this.F * 50000.0f) + 0.5f));
            byteBufferOrder.putShort((short) ((this.G * 50000.0f) + 0.5f));
            byteBufferOrder.putShort((short) ((this.H * 50000.0f) + 0.5f));
            byteBufferOrder.putShort((short) ((this.I * 50000.0f) + 0.5f));
            byteBufferOrder.putShort((short) ((this.J * 50000.0f) + 0.5f));
            byteBufferOrder.putShort((short) ((this.K * 50000.0f) + 0.5f));
            byteBufferOrder.putShort((short) ((this.L * 50000.0f) + 0.5f));
            byteBufferOrder.putShort((short) ((this.M * 50000.0f) + 0.5f));
            byteBufferOrder.putShort((short) (this.N + 0.5f));
            byteBufferOrder.putShort((short) (this.O + 0.5f));
            byteBufferOrder.putShort((short) this.D);
            byteBufferOrder.putShort((short) this.E);
            return bArr;
        }

        private static Pair i(v vVar) throws ParserException {
            try {
                vVar.skipBytes(16);
                long littleEndianUnsignedInt = vVar.readLittleEndianUnsignedInt();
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
                byte[] data = vVar.getData();
                for (int position = vVar.getPosition() + 20; position < data.length - 4; position++) {
                    if (data[position] == 0 && data[position + 1] == 0 && data[position + 2] == 1 && data[position + 3] == 15) {
                        return new Pair("video/wvc1", Collections.singletonList(Arrays.copyOfRange(data, position, data.length)));
                    }
                }
                throw ParserException.createForMalformedContainer("Failed to find FourCC VC1 initialization data", null);
            } catch (ArrayIndexOutOfBoundsException unused) {
                throw ParserException.createForMalformedContainer("Error parsing FourCC private data", null);
            }
        }

        private static boolean j(v vVar) throws ParserException {
            try {
                int littleEndianUnsignedShort = vVar.readLittleEndianUnsignedShort();
                if (littleEndianUnsignedShort == 1) {
                    return true;
                }
                if (littleEndianUnsignedShort != 65534) {
                    return false;
                }
                vVar.setPosition(24);
                if (vVar.readLong() == MatroskaExtractor.f61777k0.getMostSignificantBits()) {
                    if (vVar.readLong() == MatroskaExtractor.f61777k0.getLeastSignificantBits()) {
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
            return "A_OPUS".equals(this.f61814c) ? z10 : this.f61818g > 0;
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Removed duplicated region for block: B:219:0x0453  */
        /* JADX WARN: Removed duplicated region for block: B:224:0x046c  */
        /* JADX WARN: Removed duplicated region for block: B:225:0x046e  */
        /* JADX WARN: Removed duplicated region for block: B:228:0x047b  */
        /* JADX WARN: Removed duplicated region for block: B:229:0x048d  */
        /* JADX WARN: Removed duplicated region for block: B:276:0x0561  */
        /* JADX WARN: Removed duplicated region for block: B:296:0x05b8  */
        /* JADX WARN: Removed duplicated region for block: B:301:0x05d3  */
        /* JADX WARN: Removed duplicated region for block: B:302:0x05d6  */
        /* JADX WARN: Removed duplicated region for block: B:4:0x0028  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void initializeOutput(e8.g r20, int r21) throws io.bidmachine.media3.common.ParserException {
            /*
                Method dump skipped, instruction units count: 1754
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: io.bidmachine.media3.extractor.mkv.MatroskaExtractor.c.initializeOutput(e8.g, int):void");
        }

        public void outputPendingSampleMetadata() {
            l lVar = this.V;
            if (lVar != null) {
                lVar.outputPendingSampleMetadata(this.Z, this.f61822k);
            }
        }

        public void reset() {
            l lVar = this.V;
            if (lVar != null) {
                lVar.reset();
            }
        }
    }

    static {
        HashMap map = new HashMap();
        map.put("htc_video_rotA-000", 0);
        map.put("htc_video_rotA-090", 90);
        map.put("htc_video_rotA-180", 180);
        map.put("htc_video_rotA-270", 270);
        f61778l0 = Collections.unmodifiableMap(map);
    }

    @Deprecated
    public MatroskaExtractor() {
        this(new io.bidmachine.media3.extractor.mkv.a(), 2, SubtitleParser.a.f62169a);
    }

    private void A(e8.f fVar, int i10) throws IOException {
        if (this.f61792i.limit() >= i10) {
            return;
        }
        if (this.f61792i.capacity() < i10) {
            v vVar = this.f61792i;
            vVar.ensureCapacity(Math.max(vVar.capacity() * 2, i10));
        }
        fVar.readFully(this.f61792i.getData(), this.f61792i.limit(), i10 - this.f61792i.limit());
        this.f61792i.setLimit(i10);
    }

    private void B() {
        this.V = 0;
        this.W = 0;
        this.X = 0;
        this.Y = false;
        this.Z = false;
        this.f61780a0 = false;
        this.f61782b0 = 0;
        this.f61784c0 = (byte) 0;
        this.f61786d0 = false;
        this.f61795l.reset(0);
    }

    private long C(long j10) throws ParserException {
        long j11 = this.f61803t;
        if (j11 != -9223372036854775807L) {
            return Util.scaleLargeTimestamp(j10, j11, 1000L);
        }
        throw ParserException.createForMalformedContainer("Can't scale timecode prior to timecodeScale being set.", null);
    }

    private static void D(String str, long j10, byte[] bArr) {
        byte[] bArrP;
        int i10;
        str.hashCode();
        switch (str) {
            case "S_TEXT/ASS":
                bArrP = p(j10, "%01d:%02d:%02d:%02d", WorkRequest.MIN_BACKOFF_MILLIS);
                i10 = 21;
                break;
            case "S_TEXT/WEBVTT":
                bArrP = p(j10, "%02d:%02d:%02d.%03d", 1000L);
                i10 = 25;
                break;
            case "S_TEXT/UTF8":
                bArrP = p(j10, "%02d:%02d:%02d,%03d", 1000L);
                i10 = 19;
                break;
            default:
                throw new IllegalArgumentException();
        }
        System.arraycopy(bArrP, 0, bArr, i10, bArrP.length);
    }

    private int G(e8.f fVar, c cVar, int i10, boolean z10) throws IOException {
        int i11;
        if ("S_TEXT/UTF8".equals(cVar.f61814c)) {
            H(fVar, f61773g0, i10);
            return n();
        }
        if ("S_TEXT/ASS".equals(cVar.f61814c)) {
            H(fVar, f61775i0, i10);
            return n();
        }
        if ("S_TEXT/WEBVTT".equals(cVar.f61814c)) {
            H(fVar, f61776j0, i10);
            return n();
        }
        k kVar = cVar.Z;
        if (!this.Y) {
            if (cVar.f61820i) {
                this.R &= -1073741825;
                if (!this.Z) {
                    fVar.readFully(this.f61792i.getData(), 0, 1);
                    this.V++;
                    if ((this.f61792i.getData()[0] & 128) == 128) {
                        throw ParserException.createForMalformedContainer("Extension bit is set in signal byte", null);
                    }
                    this.f61784c0 = this.f61792i.getData()[0];
                    this.Z = true;
                }
                byte b10 = this.f61784c0;
                if ((b10 & 1) == 1) {
                    boolean z11 = (b10 & 2) == 2;
                    this.R |= 1073741824;
                    if (!this.f61786d0) {
                        fVar.readFully(this.f61797n.getData(), 0, 8);
                        this.V += 8;
                        this.f61786d0 = true;
                        this.f61792i.getData()[0] = (byte) ((z11 ? 128 : 0) | 8);
                        this.f61792i.setPosition(0);
                        kVar.sampleData(this.f61792i, 1, 1);
                        this.W++;
                        this.f61797n.setPosition(0);
                        kVar.sampleData(this.f61797n, 8, 1);
                        this.W += 8;
                    }
                    if (z11) {
                        if (!this.f61780a0) {
                            fVar.readFully(this.f61792i.getData(), 0, 1);
                            this.V++;
                            this.f61792i.setPosition(0);
                            this.f61782b0 = this.f61792i.readUnsignedByte();
                            this.f61780a0 = true;
                        }
                        int i12 = this.f61782b0 * 4;
                        this.f61792i.reset(i12);
                        fVar.readFully(this.f61792i.getData(), 0, i12);
                        this.V += i12;
                        short s10 = (short) ((this.f61782b0 / 2) + 1);
                        int i13 = (s10 * 6) + 2;
                        ByteBuffer byteBuffer = this.f61800q;
                        if (byteBuffer == null || byteBuffer.capacity() < i13) {
                            this.f61800q = ByteBuffer.allocate(i13);
                        }
                        this.f61800q.position(0);
                        this.f61800q.putShort(s10);
                        int i14 = 0;
                        int i15 = 0;
                        while (true) {
                            i11 = this.f61782b0;
                            if (i14 >= i11) {
                                break;
                            }
                            int unsignedIntToInt = this.f61792i.readUnsignedIntToInt();
                            if (i14 % 2 == 0) {
                                this.f61800q.putShort((short) (unsignedIntToInt - i15));
                            } else {
                                this.f61800q.putInt(unsignedIntToInt - i15);
                            }
                            i14++;
                            i15 = unsignedIntToInt;
                        }
                        int i16 = (i10 - this.V) - i15;
                        if (i11 % 2 == 1) {
                            this.f61800q.putInt(i16);
                        } else {
                            this.f61800q.putShort((short) i16);
                            this.f61800q.putInt(0);
                        }
                        this.f61798o.reset(this.f61800q.array(), i13);
                        kVar.sampleData(this.f61798o, i13, 1);
                        this.W += i13;
                    }
                }
            } else {
                byte[] bArr = cVar.f61821j;
                if (bArr != null) {
                    this.f61795l.reset(bArr, bArr.length);
                }
            }
            if (cVar.l(z10)) {
                this.R |= 268435456;
                this.f61799p.reset(0);
                int iLimit = (this.f61795l.limit() + i10) - this.V;
                this.f61792i.reset(4);
                this.f61792i.getData()[0] = (byte) ((iLimit >> 24) & 255);
                this.f61792i.getData()[1] = (byte) ((iLimit >> 16) & 255);
                this.f61792i.getData()[2] = (byte) ((iLimit >> 8) & 255);
                this.f61792i.getData()[3] = (byte) (iLimit & 255);
                kVar.sampleData(this.f61792i, 4, 2);
                this.W += 4;
            }
            this.Y = true;
        }
        int iLimit2 = i10 + this.f61795l.limit();
        if (!"V_MPEG4/ISO/AVC".equals(cVar.f61814c) && !"V_MPEGH/ISO/HEVC".equals(cVar.f61814c)) {
            if (cVar.V != null) {
                Assertions.checkState(this.f61795l.limit() == 0);
                cVar.V.startSample(fVar);
            }
            while (true) {
                int i17 = this.V;
                if (i17 >= iLimit2) {
                    break;
                }
                int I = I(fVar, kVar, iLimit2 - i17);
                this.V += I;
                this.W += I;
            }
        } else {
            byte[] data = this.f61791h.getData();
            data[0] = 0;
            data[1] = 0;
            data[2] = 0;
            int i18 = cVar.f61812a0;
            int i19 = 4 - i18;
            while (this.V < iLimit2) {
                int i20 = this.X;
                if (i20 == 0) {
                    J(fVar, data, i19, i18);
                    this.V += i18;
                    this.f61791h.setPosition(0);
                    this.X = this.f61791h.readUnsignedIntToInt();
                    this.f61790g.setPosition(0);
                    kVar.sampleData(this.f61790g, 4);
                    this.W += 4;
                } else {
                    int I2 = I(fVar, kVar, i20);
                    this.V += I2;
                    this.W += I2;
                    this.X -= I2;
                }
            }
        }
        if ("A_VORBIS".equals(cVar.f61814c)) {
            this.f61793j.setPosition(0);
            kVar.sampleData(this.f61793j, 4);
            this.W += 4;
        }
        return n();
    }

    private void H(e8.f fVar, byte[] bArr, int i10) throws IOException {
        int length = bArr.length + i10;
        if (this.f61796m.capacity() < length) {
            this.f61796m.reset(Arrays.copyOf(bArr, length + i10));
        } else {
            System.arraycopy(bArr, 0, this.f61796m.getData(), 0, bArr.length);
        }
        fVar.readFully(this.f61796m.getData(), bArr.length, i10);
        this.f61796m.setPosition(0);
        this.f61796m.setLimit(length);
    }

    private int I(e8.f fVar, k kVar, int i10) {
        int iBytesLeft = this.f61795l.bytesLeft();
        if (iBytesLeft <= 0) {
            return kVar.sampleData((io.bidmachine.media3.common.f) fVar, i10, false);
        }
        int iMin = Math.min(i10, iBytesLeft);
        kVar.sampleData(this.f61795l, iMin);
        return iMin;
    }

    private void J(e8.f fVar, byte[] bArr, int i10, int i11) throws IOException {
        int iMin = Math.min(i11, this.f61795l.bytesLeft());
        fVar.readFully(bArr, i10 + iMin, i11 - iMin);
        if (iMin > 0) {
            this.f61795l.readBytes(bArr, i10, iMin);
        }
    }

    private void f(int i10) throws ParserException {
        if (this.F == null || this.G == null) {
            throw ParserException.createForMalformedContainer("Element " + i10 + " must be in a Cues", null);
        }
    }

    private void g(int i10) throws ParserException {
        if (this.f61807x != null) {
            return;
        }
        throw ParserException.createForMalformedContainer("Element " + i10 + " must be in a TrackEntry", null);
    }

    private void h() {
        Assertions.checkStateNotNull(this.f61788e0);
    }

    private h j(p pVar, p pVar2) {
        int i10;
        if (this.f61802s == -1 || this.f61805v == -9223372036854775807L || pVar == null || pVar.size() == 0 || pVar2 == null || pVar2.size() != pVar.size()) {
            return new h.b(this.f61805v);
        }
        int size = pVar.size();
        int[] iArrCopyOf = new int[size];
        long[] jArrCopyOf = new long[size];
        long[] jArrCopyOf2 = new long[size];
        long[] jArrCopyOf3 = new long[size];
        int i11 = 0;
        for (int i12 = 0; i12 < size; i12++) {
            jArrCopyOf3[i12] = pVar.get(i12);
            jArrCopyOf[i12] = this.f61802s + pVar2.get(i12);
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
        int i14 = i10;
        while (i14 > 0 && jArrCopyOf3[i14] > this.f61805v) {
            i14--;
        }
        iArrCopyOf[i14] = (int) ((this.f61802s + this.f61801r) - jArrCopyOf[i14]);
        jArrCopyOf2[i14] = this.f61805v - jArrCopyOf3[i14];
        if (i14 < i10) {
            Log.w("MatroskaExtractor", "Discarding trailing cue points with timestamps greater than total duration");
            int i15 = i14 + 1;
            iArrCopyOf = Arrays.copyOf(iArrCopyOf, i15);
            jArrCopyOf = Arrays.copyOf(jArrCopyOf, i15);
            jArrCopyOf2 = Arrays.copyOf(jArrCopyOf2, i15);
            jArrCopyOf3 = Arrays.copyOf(jArrCopyOf3, i15);
        }
        return new io.bidmachine.media3.extractor.a(iArrCopyOf, jArrCopyOf, jArrCopyOf2, jArrCopyOf3);
    }

    private void k(c cVar, long j10, int i10, int i11, int i12) {
        l lVar = cVar.V;
        if (lVar != null) {
            lVar.sampleMetadata(cVar.Z, j10, i10, i11, i12, cVar.f61822k);
        } else {
            if ("S_TEXT/UTF8".equals(cVar.f61814c) || "S_TEXT/ASS".equals(cVar.f61814c) || "S_TEXT/WEBVTT".equals(cVar.f61814c)) {
                if (this.N > 1) {
                    Log.w("MatroskaExtractor", "Skipping subtitle sample in laced block.");
                } else {
                    long j11 = this.L;
                    if (j11 == -9223372036854775807L) {
                        Log.w("MatroskaExtractor", "Skipping subtitle sample with no duration.");
                    } else {
                        D(cVar.f61814c, j11, this.f61796m.getData());
                        int position = this.f61796m.getPosition();
                        while (true) {
                            if (position >= this.f61796m.limit()) {
                                break;
                            }
                            if (this.f61796m.getData()[position] == 0) {
                                this.f61796m.setLimit(position);
                                break;
                            }
                            position++;
                        }
                        k kVar = cVar.Z;
                        v vVar = this.f61796m;
                        kVar.sampleData(vVar, vVar.limit());
                        i11 += this.f61796m.limit();
                    }
                }
            }
            if ((268435456 & i10) != 0) {
                if (this.N > 1) {
                    this.f61799p.reset(0);
                } else {
                    int iLimit = this.f61799p.limit();
                    cVar.Z.sampleData(this.f61799p, iLimit, 2);
                    i11 += iLimit;
                }
            }
            cVar.Z.sampleMetadata(j10, i10, i11, i12, cVar.f61822k);
        }
        this.I = true;
    }

    private static int[] m(int[] iArr, int i10) {
        return iArr == null ? new int[i10] : iArr.length >= i10 ? iArr : new int[Math.max(iArr.length * 2, i10)];
    }

    private int n() {
        int i10 = this.W;
        B();
        return i10;
    }

    public static i newFactory(final SubtitleParser.a aVar) {
        return new i() { // from class: io.bidmachine.media3.extractor.mkv.d
            @Override // e8.i
            public final e8.e[] createExtractors() {
                return MatroskaExtractor.x(aVar);
            }
        };
    }

    private static byte[] p(long j10, String str, long j11) {
        Assertions.checkArgument(j10 != -9223372036854775807L);
        int i10 = (int) (j10 / 3600000000L);
        long j12 = j10 - (((long) i10) * 3600000000L);
        int i11 = (int) (j12 / 60000000);
        long j13 = j12 - (((long) i11) * 60000000);
        int i12 = (int) (j13 / 1000000);
        return Util.getUtf8Bytes(String.format(Locale.US, str, Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf((int) ((j13 - (((long) i12) * 1000000)) / j11))));
    }

    private static boolean v(String str) {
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
    public static /* synthetic */ e8.e[] x(SubtitleParser.a aVar) {
        return new e8.e[]{new MatroskaExtractor(aVar)};
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ e8.e[] y() {
        return new e8.e[]{new MatroskaExtractor(SubtitleParser.a.f62169a, 2)};
    }

    private boolean z(n nVar, long j10) {
        if (this.B) {
            this.D = j10;
            nVar.f54617a = this.C;
            this.B = false;
            return true;
        }
        if (this.f61808y) {
            long j11 = this.D;
            if (j11 != -1) {
                nVar.f54617a = j11;
                this.D = -1L;
                return true;
            }
        }
        return false;
    }

    protected void E(int i10, long j10, long j11) throws ParserException {
        h();
        if (i10 == 160) {
            this.T = false;
            this.U = 0L;
            return;
        }
        if (i10 == 174) {
            c cVar = new c();
            this.f61807x = cVar;
            cVar.f61811a = this.f61806w;
            return;
        }
        if (i10 == 187) {
            this.H = false;
            return;
        }
        if (i10 == 19899) {
            this.f61809z = -1;
            this.A = -1L;
            return;
        }
        if (i10 == 20533) {
            q(i10).f61820i = true;
            return;
        }
        if (i10 == 21968) {
            q(i10).f61837z = true;
            return;
        }
        if (i10 == 408125543) {
            long j12 = this.f61802s;
            if (j12 != -1 && j12 != j10) {
                throw ParserException.createForMalformedContainer("Multiple Segment elements not supported", null);
            }
            this.f61802s = j10;
            this.f61801r = j11;
            return;
        }
        if (i10 == 475249515) {
            this.F = new p();
            this.G = new p();
        } else if (i10 == 524531317 && !this.f61808y) {
            if (this.f61785d && this.C != -1) {
                this.B = true;
            } else {
                this.f61788e0.seekMap(new h.b(this.f61805v));
                this.f61808y = true;
            }
        }
    }

    protected void F(int i10, String str) throws ParserException {
        if (i10 == 134) {
            q(i10).f61814c = str;
            return;
        }
        if (i10 != 17026) {
            if (i10 == 21358) {
                q(i10).f61813b = str;
                return;
            } else {
                if (i10 != 2274716) {
                    return;
                }
                q(i10).Y = str;
                return;
            }
        }
        if ("webm".equals(str) || "matroska".equals(str)) {
            this.f61806w = Objects.equals(str, "webm");
            return;
        }
        throw ParserException.createForMalformedContainer("DocType " + str + " not supported", null);
    }

    @Override // e8.e
    public /* bridge */ /* synthetic */ List getSniffFailureDetails() {
        return super.getSniffFailureDetails();
    }

    @Override // e8.e
    public /* bridge */ /* synthetic */ e8.e getUnderlyingImplementation() {
        return super.getUnderlyingImplementation();
    }

    /* JADX WARN: Code restructure failed: missing block: B:85:0x0231, code lost:
    
        throw io.bidmachine.media3.common.ParserException.createForMalformedContainer("EBML lacing sample size out of range.", null);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    protected void i(int r22, int r23, e8.f r24) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 749
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.bidmachine.media3.extractor.mkv.MatroskaExtractor.i(int, int, e8.f):void");
    }

    @Override // e8.e
    public final void init(g gVar) {
        if (this.f61787e) {
            gVar = new io.bidmachine.media3.extractor.text.c(gVar, this.f61789f);
        }
        this.f61788e0 = gVar;
    }

    protected void l(int i10) throws ParserException {
        h();
        if (i10 == 160) {
            if (this.J != 2) {
                return;
            }
            c cVar = (c) this.f61783c.get(this.P);
            cVar.f();
            if (this.U > 0 && "A_OPUS".equals(cVar.f61814c)) {
                this.f61799p.reset(ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putLong(this.U).array());
            }
            int i11 = 0;
            for (int i12 = 0; i12 < this.N; i12++) {
                i11 += this.O[i12];
            }
            int i13 = 0;
            while (i13 < this.N) {
                long j10 = this.K + ((long) ((cVar.f61817f * i13) / 1000));
                int i14 = this.R;
                if (i13 == 0 && !this.T) {
                    i14 |= 1;
                }
                int i15 = this.O[i13];
                int i16 = i11 - i15;
                k(cVar, j10, i14, i15, i16);
                i13++;
                i11 = i16;
            }
            this.J = 0;
            return;
        }
        if (i10 == 174) {
            c cVar2 = (c) Assertions.checkStateNotNull(this.f61807x);
            String str = cVar2.f61814c;
            if (str == null) {
                throw ParserException.createForMalformedContainer("CodecId is missing in TrackEntry element", null);
            }
            if (v(str)) {
                cVar2.initializeOutput(this.f61788e0, cVar2.f61815d);
                this.f61783c.put(cVar2.f61815d, cVar2);
            }
            this.f61807x = null;
            return;
        }
        if (i10 == 19899) {
            int i17 = this.f61809z;
            if (i17 != -1) {
                long j11 = this.A;
                if (j11 != -1) {
                    if (i17 == 475249515) {
                        this.C = j11;
                        return;
                    }
                    return;
                }
            }
            throw ParserException.createForMalformedContainer("Mandatory element SeekID or SeekPosition not found", null);
        }
        if (i10 == 25152) {
            g(i10);
            c cVar3 = this.f61807x;
            if (cVar3.f61820i) {
                if (cVar3.f61822k == null) {
                    throw ParserException.createForMalformedContainer("Encrypted Track found but ContentEncKeyID was not found", null);
                }
                cVar3.f61824m = new DrmInitData(new DrmInitData.SchemeData(C.f57222a, "video/webm", this.f61807x.f61822k.f61747b));
                return;
            }
            return;
        }
        if (i10 == 28032) {
            g(i10);
            c cVar4 = this.f61807x;
            if (cVar4.f61820i && cVar4.f61821j != null) {
                throw ParserException.createForMalformedContainer("Combining encryption and compression is not supported", null);
            }
            return;
        }
        if (i10 == 357149030) {
            if (this.f61803t == -9223372036854775807L) {
                this.f61803t = 1000000L;
            }
            long j12 = this.f61804u;
            if (j12 != -9223372036854775807L) {
                this.f61805v = C(j12);
                return;
            }
            return;
        }
        if (i10 == 374648427) {
            if (this.f61783c.size() == 0) {
                throw ParserException.createForMalformedContainer("No valid tracks were found", null);
            }
            this.f61788e0.endTracks();
        } else {
            if (i10 != 475249515) {
                return;
            }
            if (!this.f61808y) {
                this.f61788e0.seekMap(j(this.F, this.G));
                this.f61808y = true;
            }
            this.F = null;
            this.G = null;
        }
    }

    protected void o(int i10, double d10) {
        if (i10 == 181) {
            q(i10).S = (int) d10;
        }
        if (i10 == 17545) {
            this.f61804u = (long) d10;
            return;
        }
        switch (i10) {
            case 21969:
                q(i10).F = (float) d10;
                break;
            case 21970:
                q(i10).G = (float) d10;
                break;
            case 21971:
                q(i10).H = (float) d10;
                break;
            case 21972:
                q(i10).I = (float) d10;
                break;
            case 21973:
                q(i10).J = (float) d10;
                break;
            case 21974:
                q(i10).K = (float) d10;
                break;
            case 21975:
                q(i10).L = (float) d10;
                break;
            case 21976:
                q(i10).M = (float) d10;
                break;
            case 21977:
                q(i10).N = (float) d10;
                break;
            case 21978:
                q(i10).O = (float) d10;
                break;
            default:
                switch (i10) {
                    case 30323:
                        q(i10).f61832u = (float) d10;
                        break;
                    case 30324:
                        q(i10).f61833v = (float) d10;
                        break;
                    case 30325:
                        q(i10).f61834w = (float) d10;
                        break;
                }
                break;
        }
    }

    protected c q(int i10) throws ParserException {
        g(i10);
        return this.f61807x;
    }

    protected int r(int i10) {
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
            case 21938:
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

    @Override // e8.e
    public final int read(e8.f fVar, n nVar) throws IOException {
        this.I = false;
        boolean z10 = true;
        while (z10 && !this.I) {
            z10 = this.f61779a.read(fVar);
            if (z10 && z(nVar, fVar.getPosition())) {
                return 1;
            }
        }
        if (z10) {
            return 0;
        }
        for (int i10 = 0; i10 < this.f61783c.size(); i10++) {
            c cVar = (c) this.f61783c.valueAt(i10);
            cVar.f();
            cVar.outputPendingSampleMetadata();
        }
        return -1;
    }

    @Override // e8.e
    public final void release() {
    }

    protected void s(c cVar, e8.f fVar, int i10) throws IOException {
        if (cVar.f61819h != 1685485123 && cVar.f61819h != 1685480259) {
            fVar.skipFully(i10);
            return;
        }
        byte[] bArr = new byte[i10];
        cVar.P = bArr;
        fVar.readFully(bArr, 0, i10);
    }

    @Override // e8.e
    @CallSuper
    public void seek(long j10, long j11) {
        this.E = -9223372036854775807L;
        this.J = 0;
        this.f61779a.reset();
        this.f61781b.reset();
        B();
        for (int i10 = 0; i10 < this.f61783c.size(); i10++) {
            ((c) this.f61783c.valueAt(i10)).reset();
        }
    }

    @Override // e8.e
    public final boolean sniff(e8.f fVar) throws IOException {
        return new f().sniff(fVar);
    }

    protected void t(c cVar, int i10, e8.f fVar, int i11) throws IOException {
        if (i10 != 4 || !"V_VP9".equals(cVar.f61814c)) {
            fVar.skipFully(i11);
        } else {
            this.f61799p.reset(i11);
            fVar.readFully(this.f61799p.getData(), 0, i11);
        }
    }

    protected void u(int i10, long j10) throws ParserException {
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
                q(i10).f61816e = (int) j10;
                return;
            case PRIVACY_URL_ERROR_VALUE:
                q(i10).X = j10 == 1;
                return;
            case 155:
                this.L = C(j10);
                return;
            case 159:
                q(i10).Q = (int) j10;
                return;
            case 176:
                q(i10).f61825n = (int) j10;
                return;
            case 179:
                f(i10);
                this.F.add(C(j10));
                return;
            case 186:
                q(i10).f61826o = (int) j10;
                return;
            case 215:
                q(i10).f61815d = (int) j10;
                return;
            case 231:
                this.E = C(j10);
                return;
            case 238:
                this.S = (int) j10;
                return;
            case 241:
                if (this.H) {
                    return;
                }
                f(i10);
                this.G.add(j10);
                this.H = true;
                return;
            case 251:
                this.T = true;
                return;
            case 16871:
                q(i10).f61819h = (int) j10;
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
                this.A = j10 + this.f61802s;
                return;
            case 21432:
                int i11 = (int) j10;
                g(i10);
                if (i11 == 0) {
                    this.f61807x.f61836y = 0;
                    return;
                }
                if (i11 == 1) {
                    this.f61807x.f61836y = 2;
                    return;
                } else if (i11 == 3) {
                    this.f61807x.f61836y = 1;
                    return;
                } else {
                    if (i11 != 15) {
                        return;
                    }
                    this.f61807x.f61836y = 3;
                    return;
                }
            case 21680:
                q(i10).f61828q = (int) j10;
                return;
            case 21682:
                q(i10).f61830s = (int) j10;
                return;
            case 21690:
                q(i10).f61829r = (int) j10;
                return;
            case 21930:
                q(i10).W = j10 == 1;
                return;
            case 21938:
                g(i10);
                c cVar = this.f61807x;
                cVar.f61837z = true;
                cVar.f61827p = (int) j10;
                return;
            case 21998:
                q(i10).f61818g = (int) j10;
                return;
            case 22186:
                q(i10).T = j10;
                return;
            case 22203:
                q(i10).U = j10;
                return;
            case 25188:
                q(i10).R = (int) j10;
                return;
            case 30114:
                this.U = j10;
                return;
            case 30321:
                g(i10);
                int i12 = (int) j10;
                if (i12 == 0) {
                    this.f61807x.f61831t = 0;
                    return;
                }
                if (i12 == 1) {
                    this.f61807x.f61831t = 1;
                    return;
                } else if (i12 == 2) {
                    this.f61807x.f61831t = 2;
                    return;
                } else {
                    if (i12 != 3) {
                        return;
                    }
                    this.f61807x.f61831t = 3;
                    return;
                }
            case 2352003:
                q(i10).f61817f = (int) j10;
                return;
            case 2807729:
                this.f61803t = j10;
                return;
            default:
                switch (i10) {
                    case 21945:
                        g(i10);
                        int i13 = (int) j10;
                        if (i13 == 1) {
                            this.f61807x.C = 2;
                            return;
                        } else {
                            if (i13 != 2) {
                                return;
                            }
                            this.f61807x.C = 1;
                            return;
                        }
                    case 21946:
                        g(i10);
                        int iIsoTransferCharacteristicsToColorTransfer = ColorInfo.isoTransferCharacteristicsToColorTransfer((int) j10);
                        if (iIsoTransferCharacteristicsToColorTransfer != -1) {
                            this.f61807x.B = iIsoTransferCharacteristicsToColorTransfer;
                            return;
                        }
                        return;
                    case 21947:
                        g(i10);
                        this.f61807x.f61837z = true;
                        int iIsoColorPrimariesToColorSpace = ColorInfo.isoColorPrimariesToColorSpace((int) j10);
                        if (iIsoColorPrimariesToColorSpace != -1) {
                            this.f61807x.A = iIsoColorPrimariesToColorSpace;
                            return;
                        }
                        return;
                    case 21948:
                        q(i10).D = (int) j10;
                        return;
                    case 21949:
                        q(i10).E = (int) j10;
                        return;
                    default:
                        return;
                }
        }
    }

    protected boolean w(int i10) {
        return i10 == 357149030 || i10 == 524531317 || i10 == 475249515 || i10 == 374648427;
    }

    @Deprecated
    public MatroskaExtractor(int i10) {
        this(new io.bidmachine.media3.extractor.mkv.a(), i10 | 2, SubtitleParser.a.f62169a);
    }

    public MatroskaExtractor(SubtitleParser.a aVar) {
        this(new io.bidmachine.media3.extractor.mkv.a(), 0, aVar);
    }

    public MatroskaExtractor(SubtitleParser.a aVar, int i10) {
        this(new io.bidmachine.media3.extractor.mkv.a(), i10, aVar);
    }

    MatroskaExtractor(io.bidmachine.media3.extractor.mkv.c cVar, int i10, SubtitleParser.a aVar) {
        this.f61802s = -1L;
        this.f61803t = -9223372036854775807L;
        this.f61804u = -9223372036854775807L;
        this.f61805v = -9223372036854775807L;
        this.C = -1L;
        this.D = -1L;
        this.E = -9223372036854775807L;
        this.f61779a = cVar;
        cVar.init(new b());
        this.f61789f = aVar;
        this.f61785d = (i10 & 1) == 0;
        this.f61787e = (i10 & 2) == 0;
        this.f61781b = new VarintReader();
        this.f61783c = new SparseArray();
        this.f61792i = new v(4);
        this.f61793j = new v(ByteBuffer.allocate(4).putInt(-1).array());
        this.f61794k = new v(4);
        this.f61790g = new v(NalUnitUtil.f58156a);
        this.f61791h = new v(4);
        this.f61795l = new v();
        this.f61796m = new v();
        this.f61797n = new v(8);
        this.f61798o = new v();
        this.f61799p = new v();
        this.O = new int[1];
    }
}
