package io.odeeo.internal.n;

import android.util.Pair;
import android.util.SparseArray;
import androidx.annotation.CallSuper;
import androidx.annotation.Nullable;
import androidx.media3.common.MimeTypes;
import androidx.work.WorkRequest;
import io.odeeo.internal.h.e;
import io.odeeo.internal.i.h;
import io.odeeo.internal.i.i;
import io.odeeo.internal.i.j;
import io.odeeo.internal.i.l;
import io.odeeo.internal.i.u;
import io.odeeo.internal.i.v;
import io.odeeo.internal.i.x;
import io.odeeo.internal.i.y;
import io.odeeo.internal.n.d;
import io.odeeo.internal.r0.g;
import io.odeeo.internal.s0.g0;
import io.odeeo.internal.s0.p;
import io.odeeo.internal.s0.q;
import io.odeeo.internal.s0.x;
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

/* JADX INFO: loaded from: classes10.dex */
public class d implements h {

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public static final l f73419b0 = new l() { // from class: pb.a
        @Override // io.odeeo.internal.i.l
        public final h[] createExtractors() {
            return d.f();
        }
    };

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public static final byte[] f73420c0 = {49, 10, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 32, 45, 45, 62, 32, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 10};

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public static final byte[] f73421d0 = g0.getUtf8Bytes("Format: Start, End, ReadOrder, Layer, Style, Name, MarginL, MarginR, MarginV, Effect, Text");

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public static final byte[] f73422e0 = {68, 105, 97, 108, 111, 103, 117, 101, 58, 32, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44};

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public static final UUID f73423f0 = new UUID(72057594037932032L, -9223371306706625679L);

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public static final Map<String, Integer> f73424g0;
    public long A;
    public long B;

    @Nullable
    public q C;

    @Nullable
    public q D;
    public boolean E;
    public boolean F;
    public int G;
    public long H;
    public long I;
    public int J;
    public int K;
    public int[] L;
    public int M;
    public int N;
    public int O;
    public int P;
    public boolean Q;
    public int R;
    public int S;
    public int T;
    public boolean U;
    public boolean V;
    public boolean W;
    public int X;
    public byte Y;
    public boolean Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final io.odeeo.internal.n.c f73425a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public j f73426a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final f f73427b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final SparseArray<c> f73428c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f73429d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final x f73430e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final x f73431f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final x f73432g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final x f73433h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final x f73434i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final x f73435j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final x f73436k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final x f73437l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final x f73438m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final x f73439n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public ByteBuffer f73440o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public long f73441p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public long f73442q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public long f73443r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public long f73444s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public long f73445t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @Nullable
    public c f73446u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f73447v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f73448w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public long f73449x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f73450y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public long f73451z;

    public final class b implements io.odeeo.internal.n.b {
        public b() {
        }

        @Override // io.odeeo.internal.n.b
        public void binaryElement(int i10, int i11, i iVar) throws IOException {
            d.this.a(i10, i11, iVar);
        }

        @Override // io.odeeo.internal.n.b
        public void endMasterElement(int i10) throws io.odeeo.internal.d.g0 {
            d.this.c(i10);
        }

        @Override // io.odeeo.internal.n.b
        public void floatElement(int i10, double d10) throws io.odeeo.internal.d.g0 {
            d.this.a(i10, d10);
        }

        @Override // io.odeeo.internal.n.b
        public int getElementType(int i10) {
            return d.this.e(i10);
        }

        @Override // io.odeeo.internal.n.b
        public void integerElement(int i10, long j10) throws io.odeeo.internal.d.g0 {
            d.this.a(i10, j10);
        }

        @Override // io.odeeo.internal.n.b
        public boolean isLevel1Element(int i10) {
            return d.this.f(i10);
        }

        @Override // io.odeeo.internal.n.b
        public void startMasterElement(int i10, long j10, long j11) throws io.odeeo.internal.d.g0 {
            d.this.a(i10, j10, j11);
        }

        @Override // io.odeeo.internal.n.b
        public void stringElement(int i10, String str) throws io.odeeo.internal.d.g0 {
            d.this.a(i10, str);
        }
    }

    public static final class c {
        public int A;
        public int B;
        public int C;
        public float D;
        public float E;
        public float F;
        public float G;
        public float H;
        public float I;
        public float J;
        public float K;
        public float L;
        public float M;
        public byte[] N;
        public int O;
        public int P;
        public int Q;
        public long R;
        public long S;
        public y T;
        public boolean U;
        public boolean V;
        public String W;
        public io.odeeo.internal.i.x X;
        public int Y;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f73453a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f73454b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f73455c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f73456d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f73457e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f73458f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f73459g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public boolean f73460h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public byte[] f73461i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public x.a f73462j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public byte[] f73463k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public io.odeeo.internal.h.e f73464l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public int f73465m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public int f73466n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public int f73467o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public int f73468p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public int f73469q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public int f73470r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public float f73471s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public float f73472t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public float f73473u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public byte[] f73474v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public int f73475w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public boolean f73476x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public int f73477y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public int f73478z;

        public c() {
            this.f73465m = -1;
            this.f73466n = -1;
            this.f73467o = -1;
            this.f73468p = -1;
            this.f73469q = 0;
            this.f73470r = -1;
            this.f73471s = 0.0f;
            this.f73472t = 0.0f;
            this.f73473u = 0.0f;
            this.f73474v = null;
            this.f73475w = -1;
            this.f73476x = false;
            this.f73477y = -1;
            this.f73478z = -1;
            this.A = -1;
            this.B = 1000;
            this.C = 200;
            this.D = -1.0f;
            this.E = -1.0f;
            this.F = -1.0f;
            this.G = -1.0f;
            this.H = -1.0f;
            this.I = -1.0f;
            this.J = -1.0f;
            this.K = -1.0f;
            this.L = -1.0f;
            this.M = -1.0f;
            this.O = 1;
            this.P = -1;
            this.Q = 8000;
            this.R = 0L;
            this.S = 0L;
            this.V = true;
            this.W = "eng";
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Removed duplicated region for block: B:200:0x0412  */
        /* JADX WARN: Removed duplicated region for block: B:205:0x0427  */
        /* JADX WARN: Removed duplicated region for block: B:206:0x0429  */
        /* JADX WARN: Removed duplicated region for block: B:209:0x0436  */
        /* JADX WARN: Removed duplicated region for block: B:210:0x0448  */
        /* JADX WARN: Removed duplicated region for block: B:257:0x04fd  */
        /* JADX WARN: Removed duplicated region for block: B:274:0x054d  */
        /* JADX WARN: Removed duplicated region for block: B:4:0x0027  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void initializeOutput(io.odeeo.internal.i.j r20, int r21) throws io.odeeo.internal.d.g0 {
            /*
                Method dump skipped, instruction units count: 1628
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: io.odeeo.internal.n.d.c.initializeOutput(io.odeeo.internal.i.j, int):void");
        }

        public void outputPendingSampleMetadata() {
            y yVar = this.T;
            if (yVar != null) {
                yVar.outputPendingSampleMetadata(this.X, this.f73462j);
            }
        }

        public void reset() {
            y yVar = this.T;
            if (yVar != null) {
                yVar.reset();
            }
        }

        @Nullable
        public final byte[] b() {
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

        public static Pair<String, List<byte[]>> a(io.odeeo.internal.s0.x xVar) throws io.odeeo.internal.d.g0 {
            try {
                xVar.skipBytes(16);
                long littleEndianUnsignedInt = xVar.readLittleEndianUnsignedInt();
                if (littleEndianUnsignedInt == 1482049860) {
                    return new Pair<>(MimeTypes.VIDEO_DIVX, null);
                }
                if (littleEndianUnsignedInt == 859189832) {
                    return new Pair<>("video/3gpp", null);
                }
                if (littleEndianUnsignedInt == 826496599) {
                    byte[] data = xVar.getData();
                    for (int position = xVar.getPosition() + 20; position < data.length - 4; position++) {
                        if (data[position] == 0 && data[position + 1] == 0 && data[position + 2] == 1 && data[position + 3] == 15) {
                            return new Pair<>("video/wvc1", Collections.singletonList(Arrays.copyOfRange(data, position, data.length)));
                        }
                    }
                    throw io.odeeo.internal.d.g0.createForMalformedContainer("Failed to find FourCC VC1 initialization data", null);
                }
                p.w("MatroskaExtractor", "Unknown FourCC. Setting mimeType to video/x-unknown");
                return new Pair<>("video/x-unknown", null);
            } catch (ArrayIndexOutOfBoundsException unused) {
                throw io.odeeo.internal.d.g0.createForMalformedContainer("Error parsing FourCC private data", null);
            }
        }

        public static List<byte[]> a(byte[] bArr) throws io.odeeo.internal.d.g0 {
            int i10;
            int i11;
            try {
                if (bArr[0] == 2) {
                    int i12 = 0;
                    int i13 = 1;
                    while (true) {
                        i10 = bArr[i13] & 255;
                        if (i10 != 255) {
                            break;
                        }
                        i12 += 255;
                        i13++;
                    }
                    int i14 = i13 + 1;
                    int i15 = i12 + i10;
                    int i16 = 0;
                    while (true) {
                        i11 = bArr[i14] & 255;
                        if (i11 != 255) {
                            break;
                        }
                        i16 += 255;
                        i14++;
                    }
                    int i17 = i14 + 1;
                    int i18 = i16 + i11;
                    if (bArr[i17] == 1) {
                        byte[] bArr2 = new byte[i15];
                        System.arraycopy(bArr, i17, bArr2, 0, i15);
                        int i19 = i17 + i15;
                        if (bArr[i19] == 3) {
                            int i20 = i19 + i18;
                            if (bArr[i20] == 5) {
                                byte[] bArr3 = new byte[bArr.length - i20];
                                System.arraycopy(bArr, i20, bArr3, 0, bArr.length - i20);
                                ArrayList arrayList = new ArrayList(2);
                                arrayList.add(bArr2);
                                arrayList.add(bArr3);
                                return arrayList;
                            }
                            throw io.odeeo.internal.d.g0.createForMalformedContainer("Error parsing vorbis codec private", null);
                        }
                        throw io.odeeo.internal.d.g0.createForMalformedContainer("Error parsing vorbis codec private", null);
                    }
                    throw io.odeeo.internal.d.g0.createForMalformedContainer("Error parsing vorbis codec private", null);
                }
                throw io.odeeo.internal.d.g0.createForMalformedContainer("Error parsing vorbis codec private", null);
            } catch (ArrayIndexOutOfBoundsException unused) {
                throw io.odeeo.internal.d.g0.createForMalformedContainer("Error parsing vorbis codec private", null);
            }
        }

        public static boolean b(io.odeeo.internal.s0.x xVar) throws io.odeeo.internal.d.g0 {
            try {
                int littleEndianUnsignedShort = xVar.readLittleEndianUnsignedShort();
                if (littleEndianUnsignedShort == 1) {
                    return true;
                }
                if (littleEndianUnsignedShort != 65534) {
                    return false;
                }
                xVar.setPosition(24);
                if (xVar.readLong() == d.f73423f0.getMostSignificantBits()) {
                    if (xVar.readLong() == d.f73423f0.getLeastSignificantBits()) {
                        return true;
                    }
                }
                return false;
            } catch (ArrayIndexOutOfBoundsException unused) {
                throw io.odeeo.internal.d.g0.createForMalformedContainer("Error parsing MS/ACM codec private", null);
            }
        }

        public final void a() {
            io.odeeo.internal.s0.a.checkNotNull(this.X);
        }

        public final byte[] a(String str) throws io.odeeo.internal.d.g0 {
            byte[] bArr = this.f73463k;
            if (bArr != null) {
                return bArr;
            }
            throw io.odeeo.internal.d.g0.createForMalformedContainer("Missing CodecPrivate for codec " + str, null);
        }
    }

    static {
        HashMap map = new HashMap();
        map.put("htc_video_rotA-000", 0);
        map.put("htc_video_rotA-090", 90);
        map.put("htc_video_rotA-180", 180);
        map.put("htc_video_rotA-270", 270);
        f73424g0 = Collections.unmodifiableMap(map);
    }

    public d() {
        this(0);
    }

    public final c d(int i10) throws io.odeeo.internal.d.g0 {
        b(i10);
        return this.f73446u;
    }

    @CallSuper
    public int e(int i10) {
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

    @CallSuper
    public boolean f(int i10) {
        return i10 == 357149030 || i10 == 524531317 || i10 == 475249515 || i10 == 374648427;
    }

    public final void g() {
        this.R = 0;
        this.S = 0;
        this.T = 0;
        this.U = false;
        this.V = false;
        this.W = false;
        this.X = 0;
        this.Y = (byte) 0;
        this.Z = false;
        this.f73435j.reset(0);
    }

    @Override // io.odeeo.internal.i.h
    public final void init(j jVar) {
        this.f73426a0 = jVar;
    }

    @Override // io.odeeo.internal.i.h
    public final int read(i iVar, u uVar) throws IOException {
        this.F = false;
        boolean z10 = true;
        while (z10 && !this.F) {
            z10 = this.f73425a.read(iVar);
            if (z10 && a(uVar, iVar.getPosition())) {
                return 1;
            }
        }
        if (z10) {
            return 0;
        }
        for (int i10 = 0; i10 < this.f73428c.size(); i10++) {
            c cVarValueAt = this.f73428c.valueAt(i10);
            cVarValueAt.a();
            cVarValueAt.outputPendingSampleMetadata();
        }
        return -1;
    }

    @Override // io.odeeo.internal.i.h
    public final void release() {
    }

    @Override // io.odeeo.internal.i.h
    @CallSuper
    public void seek(long j10, long j11) {
        this.B = -9223372036854775807L;
        this.G = 0;
        this.f73425a.reset();
        this.f73427b.reset();
        g();
        for (int i10 = 0; i10 < this.f73428c.size(); i10++) {
            this.f73428c.valueAt(i10).reset();
        }
    }

    @Override // io.odeeo.internal.i.h
    public final boolean sniff(i iVar) throws IOException {
        return new e().sniff(iVar);
    }

    public d(int i10) {
        this(new io.odeeo.internal.n.a(), i10);
    }

    public static /* synthetic */ h[] f() {
        return new h[]{new d()};
    }

    @CallSuper
    public void a(int i10, long j10, long j11) throws io.odeeo.internal.d.g0 {
        d();
        if (i10 == 160) {
            this.Q = false;
            return;
        }
        if (i10 == 174) {
            this.f73446u = new c();
            return;
        }
        if (i10 == 187) {
            this.E = false;
            return;
        }
        if (i10 == 19899) {
            this.f73448w = -1;
            this.f73449x = -1L;
            return;
        }
        if (i10 == 20533) {
            d(i10).f73460h = true;
            return;
        }
        if (i10 == 21968) {
            d(i10).f73476x = true;
            return;
        }
        if (i10 == 408125543) {
            long j12 = this.f73442q;
            if (j12 != -1 && j12 != j10) {
                throw io.odeeo.internal.d.g0.createForMalformedContainer("Multiple Segment elements not supported", null);
            }
            this.f73442q = j10;
            this.f73441p = j11;
            return;
        }
        if (i10 == 475249515) {
            this.C = new q();
            this.D = new q();
        } else if (i10 == 524531317 && !this.f73447v) {
            if (this.f73429d && this.f73451z != -1) {
                this.f73450y = true;
            } else {
                this.f73426a0.seekMap(new v.b(this.f73445t));
                this.f73447v = true;
            }
        }
    }

    public final void b(int i10) throws io.odeeo.internal.d.g0 {
        if (this.f73446u != null) {
            return;
        }
        throw io.odeeo.internal.d.g0.createForMalformedContainer("Element " + i10 + " must be in a TrackEntry", null);
    }

    @CallSuper
    public void c(int i10) throws io.odeeo.internal.d.g0 {
        d();
        if (i10 == 160) {
            if (this.G != 2) {
                return;
            }
            int i11 = 0;
            for (int i12 = 0; i12 < this.K; i12++) {
                i11 += this.L[i12];
            }
            c cVar = this.f73428c.get(this.M);
            cVar.a();
            for (int i13 = 0; i13 < this.K; i13++) {
                long j10 = ((long) ((cVar.f73457e * i13) / 1000)) + this.H;
                int i14 = this.O;
                if (i13 == 0 && !this.Q) {
                    i14 |= 1;
                }
                int i15 = this.L[i13];
                i11 -= i15;
                a(cVar, j10, i14, i15, i11);
            }
            this.G = 0;
            return;
        }
        if (i10 == 174) {
            c cVar2 = (c) io.odeeo.internal.s0.a.checkStateNotNull(this.f73446u);
            String str = cVar2.f73454b;
            if (str == null) {
                throw io.odeeo.internal.d.g0.createForMalformedContainer("CodecId is missing in TrackEntry element", null);
            }
            if (a(str)) {
                cVar2.initializeOutput(this.f73426a0, cVar2.f73455c);
                this.f73428c.put(cVar2.f73455c, cVar2);
            }
            this.f73446u = null;
            return;
        }
        if (i10 == 19899) {
            int i16 = this.f73448w;
            if (i16 != -1) {
                long j11 = this.f73449x;
                if (j11 != -1) {
                    if (i16 == 475249515) {
                        this.f73451z = j11;
                        return;
                    }
                    return;
                }
            }
            throw io.odeeo.internal.d.g0.createForMalformedContainer("Mandatory element SeekID or SeekPosition not found", null);
        }
        if (i10 == 25152) {
            b(i10);
            c cVar3 = this.f73446u;
            if (cVar3.f73460h) {
                if (cVar3.f73462j == null) {
                    throw io.odeeo.internal.d.g0.createForMalformedContainer("Encrypted Track found but ContentEncKeyID was not found", null);
                }
                cVar3.f73464l = new io.odeeo.internal.h.e(new e.b(io.odeeo.internal.d.h.f70986a, "video/webm", this.f73446u.f73462j.f72574b));
                return;
            }
            return;
        }
        if (i10 == 28032) {
            b(i10);
            c cVar4 = this.f73446u;
            if (cVar4.f73460h && cVar4.f73461i != null) {
                throw io.odeeo.internal.d.g0.createForMalformedContainer("Combining encryption and compression is not supported", null);
            }
            return;
        }
        if (i10 == 357149030) {
            if (this.f73443r == -9223372036854775807L) {
                this.f73443r = 1000000L;
            }
            long j12 = this.f73444s;
            if (j12 != -9223372036854775807L) {
                this.f73445t = a(j12);
                return;
            }
            return;
        }
        if (i10 == 374648427) {
            if (this.f73428c.size() == 0) {
                throw io.odeeo.internal.d.g0.createForMalformedContainer("No valid tracks were found", null);
            }
            this.f73426a0.endTracks();
        } else {
            if (i10 != 475249515) {
                return;
            }
            if (!this.f73447v) {
                this.f73426a0.seekMap(a(this.C, this.D));
                this.f73447v = true;
            }
            this.C = null;
            this.D = null;
        }
    }

    public final int e() {
        int i10 = this.S;
        g();
        return i10;
    }

    public d(io.odeeo.internal.n.c cVar, int i10) {
        this.f73442q = -1L;
        this.f73443r = -9223372036854775807L;
        this.f73444s = -9223372036854775807L;
        this.f73445t = -9223372036854775807L;
        this.f73451z = -1L;
        this.A = -1L;
        this.B = -9223372036854775807L;
        this.f73425a = cVar;
        cVar.init(new b());
        this.f73429d = (i10 & 1) == 0;
        this.f73427b = new f();
        this.f73428c = new SparseArray<>();
        this.f73432g = new io.odeeo.internal.s0.x(4);
        this.f73433h = new io.odeeo.internal.s0.x(ByteBuffer.allocate(4).putInt(-1).array());
        this.f73434i = new io.odeeo.internal.s0.x(4);
        this.f73430e = new io.odeeo.internal.s0.x(io.odeeo.internal.s0.u.f74946a);
        this.f73431f = new io.odeeo.internal.s0.x(4);
        this.f73435j = new io.odeeo.internal.s0.x();
        this.f73436k = new io.odeeo.internal.s0.x();
        this.f73437l = new io.odeeo.internal.s0.x(8);
        this.f73438m = new io.odeeo.internal.s0.x();
        this.f73439n = new io.odeeo.internal.s0.x();
        this.L = new int[1];
    }

    public final void d() {
        io.odeeo.internal.s0.a.checkStateNotNull(this.f73426a0);
    }

    @CallSuper
    public void a(int i10, long j10) throws io.odeeo.internal.d.g0 {
        if (i10 == 20529) {
            if (j10 == 0) {
                return;
            }
            throw io.odeeo.internal.d.g0.createForMalformedContainer("ContentEncodingOrder " + j10 + " not supported", null);
        }
        if (i10 == 20530) {
            if (j10 == 1) {
                return;
            }
            throw io.odeeo.internal.d.g0.createForMalformedContainer("ContentEncodingScope " + j10 + " not supported", null);
        }
        switch (i10) {
            case MRAID_JS_WRITE_FAILED_VALUE:
                d(i10).f73456d = (int) j10;
                return;
            case PRIVACY_URL_ERROR_VALUE:
                d(i10).V = j10 == 1;
                return;
            case 155:
                this.I = a(j10);
                return;
            case 159:
                d(i10).O = (int) j10;
                return;
            case 176:
                d(i10).f73465m = (int) j10;
                return;
            case 179:
                a(i10);
                this.C.add(a(j10));
                return;
            case 186:
                d(i10).f73466n = (int) j10;
                return;
            case 215:
                d(i10).f73455c = (int) j10;
                return;
            case 231:
                this.B = a(j10);
                return;
            case 238:
                this.P = (int) j10;
                return;
            case 241:
                if (this.E) {
                    return;
                }
                a(i10);
                this.D.add(j10);
                this.E = true;
                return;
            case 251:
                this.Q = true;
                return;
            case 16871:
                d(i10).f73459g = (int) j10;
                return;
            case 16980:
                if (j10 == 3) {
                    return;
                }
                throw io.odeeo.internal.d.g0.createForMalformedContainer("ContentCompAlgo " + j10 + " not supported", null);
            case 17029:
                if (j10 < 1 || j10 > 2) {
                    throw io.odeeo.internal.d.g0.createForMalformedContainer("DocTypeReadVersion " + j10 + " not supported", null);
                }
                return;
            case 17143:
                if (j10 == 1) {
                    return;
                }
                throw io.odeeo.internal.d.g0.createForMalformedContainer("EBMLReadVersion " + j10 + " not supported", null);
            case 18401:
                if (j10 == 5) {
                    return;
                }
                throw io.odeeo.internal.d.g0.createForMalformedContainer("ContentEncAlgo " + j10 + " not supported", null);
            case 18408:
                if (j10 == 1) {
                    return;
                }
                throw io.odeeo.internal.d.g0.createForMalformedContainer("AESSettingsCipherMode " + j10 + " not supported", null);
            case 21420:
                this.f73449x = j10 + this.f73442q;
                return;
            case 21432:
                int i11 = (int) j10;
                b(i10);
                if (i11 == 0) {
                    this.f73446u.f73475w = 0;
                    return;
                }
                if (i11 == 1) {
                    this.f73446u.f73475w = 2;
                    return;
                } else if (i11 == 3) {
                    this.f73446u.f73475w = 1;
                    return;
                } else {
                    if (i11 != 15) {
                        return;
                    }
                    this.f73446u.f73475w = 3;
                    return;
                }
            case 21680:
                d(i10).f73467o = (int) j10;
                return;
            case 21682:
                d(i10).f73469q = (int) j10;
                return;
            case 21690:
                d(i10).f73468p = (int) j10;
                return;
            case 21930:
                d(i10).U = j10 == 1;
                return;
            case 21998:
                d(i10).f73458f = (int) j10;
                return;
            case 22186:
                d(i10).R = j10;
                return;
            case 22203:
                d(i10).S = j10;
                return;
            case 25188:
                d(i10).P = (int) j10;
                return;
            case 30321:
                b(i10);
                int i12 = (int) j10;
                if (i12 == 0) {
                    this.f73446u.f73470r = 0;
                    return;
                }
                if (i12 == 1) {
                    this.f73446u.f73470r = 1;
                    return;
                } else if (i12 == 2) {
                    this.f73446u.f73470r = 2;
                    return;
                } else {
                    if (i12 != 3) {
                        return;
                    }
                    this.f73446u.f73470r = 3;
                    return;
                }
            case 2352003:
                d(i10).f73457e = (int) j10;
                return;
            case 2807729:
                this.f73443r = j10;
                return;
            default:
                switch (i10) {
                    case 21945:
                        b(i10);
                        int i13 = (int) j10;
                        if (i13 == 1) {
                            this.f73446u.A = 2;
                            return;
                        } else {
                            if (i13 != 2) {
                                return;
                            }
                            this.f73446u.A = 1;
                            return;
                        }
                    case 21946:
                        b(i10);
                        int iIsoTransferCharacteristicsToColorTransfer = io.odeeo.internal.t0.b.isoTransferCharacteristicsToColorTransfer((int) j10);
                        if (iIsoTransferCharacteristicsToColorTransfer != -1) {
                            this.f73446u.f73478z = iIsoTransferCharacteristicsToColorTransfer;
                            return;
                        }
                        return;
                    case 21947:
                        b(i10);
                        this.f73446u.f73476x = true;
                        int iIsoColorPrimariesToColorSpace = io.odeeo.internal.t0.b.isoColorPrimariesToColorSpace((int) j10);
                        if (iIsoColorPrimariesToColorSpace != -1) {
                            this.f73446u.f73477y = iIsoColorPrimariesToColorSpace;
                            return;
                        }
                        return;
                    case 21948:
                        d(i10).B = (int) j10;
                        return;
                    case 21949:
                        d(i10).C = (int) j10;
                        return;
                    default:
                        return;
                }
        }
    }

    @CallSuper
    public void a(int i10, double d10) throws io.odeeo.internal.d.g0 {
        if (i10 == 181) {
            d(i10).Q = (int) d10;
            return;
        }
        if (i10 != 17545) {
            switch (i10) {
                case 21969:
                    d(i10).D = (float) d10;
                    break;
                case 21970:
                    d(i10).E = (float) d10;
                    break;
                case 21971:
                    d(i10).F = (float) d10;
                    break;
                case 21972:
                    d(i10).G = (float) d10;
                    break;
                case 21973:
                    d(i10).H = (float) d10;
                    break;
                case 21974:
                    d(i10).I = (float) d10;
                    break;
                case 21975:
                    d(i10).J = (float) d10;
                    break;
                case 21976:
                    d(i10).K = (float) d10;
                    break;
                case 21977:
                    d(i10).L = (float) d10;
                    break;
                case 21978:
                    d(i10).M = (float) d10;
                    break;
                default:
                    switch (i10) {
                        case 30323:
                            d(i10).f73471s = (float) d10;
                            break;
                        case 30324:
                            d(i10).f73472t = (float) d10;
                            break;
                        case 30325:
                            d(i10).f73473u = (float) d10;
                            break;
                    }
                    break;
            }
            return;
        }
        this.f73444s = (long) d10;
    }

    @CallSuper
    public void a(int i10, String str) throws io.odeeo.internal.d.g0 {
        if (i10 == 134) {
            d(i10).f73454b = str;
            return;
        }
        if (i10 != 17026) {
            if (i10 == 21358) {
                d(i10).f73453a = str;
                return;
            } else {
                if (i10 != 2274716) {
                    return;
                }
                d(i10).W = str;
                return;
            }
        }
        if ("webm".equals(str) || "matroska".equals(str)) {
            return;
        }
        throw io.odeeo.internal.d.g0.createForMalformedContainer("DocType " + str + " not supported", null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:85:0x022e, code lost:
    
        throw io.odeeo.internal.d.g0.createForMalformedContainer("EBML lacing sample size out of range.", null);
     */
    @androidx.annotation.CallSuper
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void a(int r22, int r23, io.odeeo.internal.i.i r24) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 743
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.odeeo.internal.n.d.a(int, int, io.odeeo.internal.i.i):void");
    }

    public void a(c cVar, i iVar, int i10) throws IOException {
        if (cVar.f73459g != 1685485123 && cVar.f73459g != 1685480259) {
            iVar.skipFully(i10);
            return;
        }
        byte[] bArr = new byte[i10];
        cVar.N = bArr;
        iVar.readFully(bArr, 0, i10);
    }

    public void a(c cVar, int i10, i iVar, int i11) throws IOException {
        if (i10 == 4 && "V_VP9".equals(cVar.f73454b)) {
            this.f73439n.reset(i11);
            iVar.readFully(this.f73439n.getData(), 0, i11);
        } else {
            iVar.skipFully(i11);
        }
    }

    public final void a(int i10) throws io.odeeo.internal.d.g0 {
        if (this.C == null || this.D == null) {
            throw io.odeeo.internal.d.g0.createForMalformedContainer("Element " + i10 + " must be in a Cues", null);
        }
    }

    public final void a(c cVar, long j10, int i10, int i11, int i12) {
        y yVar = cVar.T;
        if (yVar != null) {
            yVar.sampleMetadata(cVar.X, j10, i10, i11, i12, cVar.f73462j);
        } else {
            if ("S_TEXT/UTF8".equals(cVar.f73454b) || "S_TEXT/ASS".equals(cVar.f73454b)) {
                if (this.K > 1) {
                    p.w("MatroskaExtractor", "Skipping subtitle sample in laced block.");
                } else {
                    long j11 = this.I;
                    if (j11 == -9223372036854775807L) {
                        p.w("MatroskaExtractor", "Skipping subtitle sample with no duration.");
                    } else {
                        a(cVar.f73454b, j11, this.f73436k.getData());
                        int position = this.f73436k.getPosition();
                        while (true) {
                            if (position >= this.f73436k.limit()) {
                                break;
                            }
                            if (this.f73436k.getData()[position] == 0) {
                                this.f73436k.setLimit(position);
                                break;
                            }
                            position++;
                        }
                        io.odeeo.internal.i.x xVar = cVar.X;
                        io.odeeo.internal.s0.x xVar2 = this.f73436k;
                        xVar.sampleData(xVar2, xVar2.limit());
                        i11 += this.f73436k.limit();
                    }
                }
            }
            if ((268435456 & i10) != 0) {
                if (this.K > 1) {
                    i10 &= -268435457;
                } else {
                    int iLimit = this.f73439n.limit();
                    cVar.X.sampleData(this.f73439n, iLimit, 2);
                    i11 += iLimit;
                }
            }
            cVar.X.sampleMetadata(j10, i10, i11, i12, cVar.f73462j);
        }
        this.F = true;
    }

    public final void a(i iVar, int i10) throws IOException {
        if (this.f73432g.limit() >= i10) {
            return;
        }
        if (this.f73432g.capacity() < i10) {
            io.odeeo.internal.s0.x xVar = this.f73432g;
            xVar.ensureCapacity(Math.max(xVar.capacity() * 2, i10));
        }
        iVar.readFully(this.f73432g.getData(), this.f73432g.limit(), i10 - this.f73432g.limit());
        this.f73432g.setLimit(i10);
    }

    public final int a(i iVar, c cVar, int i10) throws IOException {
        int i11;
        if ("S_TEXT/UTF8".equals(cVar.f73454b)) {
            a(iVar, f73420c0, i10);
            return e();
        }
        if ("S_TEXT/ASS".equals(cVar.f73454b)) {
            a(iVar, f73422e0, i10);
            return e();
        }
        io.odeeo.internal.i.x xVar = cVar.X;
        if (!this.U) {
            if (cVar.f73460h) {
                this.O &= -1073741825;
                if (!this.V) {
                    iVar.readFully(this.f73432g.getData(), 0, 1);
                    this.R++;
                    if ((this.f73432g.getData()[0] & 128) != 128) {
                        this.Y = this.f73432g.getData()[0];
                        this.V = true;
                    } else {
                        throw io.odeeo.internal.d.g0.createForMalformedContainer("Extension bit is set in signal byte", null);
                    }
                }
                byte b10 = this.Y;
                if ((b10 & 1) == 1) {
                    boolean z10 = (b10 & 2) == 2;
                    this.O |= 1073741824;
                    if (!this.Z) {
                        iVar.readFully(this.f73437l.getData(), 0, 8);
                        this.R += 8;
                        this.Z = true;
                        this.f73432g.getData()[0] = (byte) ((z10 ? 128 : 0) | 8);
                        this.f73432g.setPosition(0);
                        xVar.sampleData(this.f73432g, 1, 1);
                        this.S++;
                        this.f73437l.setPosition(0);
                        xVar.sampleData(this.f73437l, 8, 1);
                        this.S += 8;
                    }
                    if (z10) {
                        if (!this.W) {
                            iVar.readFully(this.f73432g.getData(), 0, 1);
                            this.R++;
                            this.f73432g.setPosition(0);
                            this.X = this.f73432g.readUnsignedByte();
                            this.W = true;
                        }
                        int i12 = this.X * 4;
                        this.f73432g.reset(i12);
                        iVar.readFully(this.f73432g.getData(), 0, i12);
                        this.R += i12;
                        short s10 = (short) ((this.X / 2) + 1);
                        int i13 = (s10 * 6) + 2;
                        ByteBuffer byteBuffer = this.f73440o;
                        if (byteBuffer == null || byteBuffer.capacity() < i13) {
                            this.f73440o = ByteBuffer.allocate(i13);
                        }
                        this.f73440o.position(0);
                        this.f73440o.putShort(s10);
                        int i14 = 0;
                        int i15 = 0;
                        while (true) {
                            i11 = this.X;
                            if (i14 >= i11) {
                                break;
                            }
                            int unsignedIntToInt = this.f73432g.readUnsignedIntToInt();
                            if (i14 % 2 == 0) {
                                this.f73440o.putShort((short) (unsignedIntToInt - i15));
                            } else {
                                this.f73440o.putInt(unsignedIntToInt - i15);
                            }
                            i14++;
                            i15 = unsignedIntToInt;
                        }
                        int i16 = (i10 - this.R) - i15;
                        if (i11 % 2 == 1) {
                            this.f73440o.putInt(i16);
                        } else {
                            this.f73440o.putShort((short) i16);
                            this.f73440o.putInt(0);
                        }
                        this.f73438m.reset(this.f73440o.array(), i13);
                        xVar.sampleData(this.f73438m, i13, 1);
                        this.S += i13;
                    }
                }
            } else {
                byte[] bArr = cVar.f73461i;
                if (bArr != null) {
                    this.f73435j.reset(bArr, bArr.length);
                }
            }
            if (cVar.f73458f > 0) {
                this.O |= 268435456;
                this.f73439n.reset(0);
                this.f73432g.reset(4);
                this.f73432g.getData()[0] = (byte) ((i10 >> 24) & 255);
                this.f73432g.getData()[1] = (byte) ((i10 >> 16) & 255);
                this.f73432g.getData()[2] = (byte) ((i10 >> 8) & 255);
                this.f73432g.getData()[3] = (byte) (i10 & 255);
                xVar.sampleData(this.f73432g, 4, 2);
                this.S += 4;
            }
            this.U = true;
        }
        int iLimit = i10 + this.f73435j.limit();
        if (!"V_MPEG4/ISO/AVC".equals(cVar.f73454b) && !"V_MPEGH/ISO/HEVC".equals(cVar.f73454b)) {
            if (cVar.T != null) {
                io.odeeo.internal.s0.a.checkState(this.f73435j.limit() == 0);
                cVar.T.startSample(iVar);
            }
            while (true) {
                int i17 = this.R;
                if (i17 >= iLimit) {
                    break;
                }
                int iA = a(iVar, xVar, iLimit - i17);
                this.R += iA;
                this.S += iA;
            }
        } else {
            byte[] data = this.f73431f.getData();
            data[0] = 0;
            data[1] = 0;
            data[2] = 0;
            int i18 = cVar.Y;
            int i19 = 4 - i18;
            while (this.R < iLimit) {
                int i20 = this.T;
                if (i20 == 0) {
                    a(iVar, data, i19, i18);
                    this.R += i18;
                    this.f73431f.setPosition(0);
                    this.T = this.f73431f.readUnsignedIntToInt();
                    this.f73430e.setPosition(0);
                    xVar.sampleData(this.f73430e, 4);
                    this.S += 4;
                } else {
                    int iA2 = a(iVar, xVar, i20);
                    this.R += iA2;
                    this.S += iA2;
                    this.T -= iA2;
                }
            }
        }
        if ("A_VORBIS".equals(cVar.f73454b)) {
            this.f73433h.setPosition(0);
            xVar.sampleData(this.f73433h, 4);
            this.S += 4;
        }
        return e();
    }

    public final void a(i iVar, byte[] bArr, int i10) throws IOException {
        int length = bArr.length + i10;
        if (this.f73436k.capacity() < length) {
            this.f73436k.reset(Arrays.copyOf(bArr, length + i10));
        } else {
            System.arraycopy(bArr, 0, this.f73436k.getData(), 0, bArr.length);
        }
        iVar.readFully(this.f73436k.getData(), bArr.length, i10);
        this.f73436k.setPosition(0);
        this.f73436k.setLimit(length);
    }

    public static void a(String str, long j10, byte[] bArr) {
        byte[] bArrA;
        int i10;
        str.hashCode();
        if (str.equals("S_TEXT/ASS")) {
            bArrA = a(j10, "%01d:%02d:%02d:%02d", WorkRequest.MIN_BACKOFF_MILLIS);
            i10 = 21;
        } else if (str.equals("S_TEXT/UTF8")) {
            bArrA = a(j10, "%02d:%02d:%02d,%03d", 1000L);
            i10 = 19;
        } else {
            throw new IllegalArgumentException();
        }
        System.arraycopy(bArrA, 0, bArr, i10, bArrA.length);
    }

    public static byte[] a(long j10, String str, long j11) {
        io.odeeo.internal.s0.a.checkArgument(j10 != -9223372036854775807L);
        int i10 = (int) (j10 / 3600000000L);
        long j12 = j10 - (((long) (i10 * 3600)) * 1000000);
        int i11 = (int) (j12 / 60000000);
        long j13 = j12 - (((long) (i11 * 60)) * 1000000);
        int i12 = (int) (j13 / 1000000);
        return g0.getUtf8Bytes(String.format(Locale.US, str, Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf((int) ((j13 - (((long) i12) * 1000000)) / j11))));
    }

    public final void a(i iVar, byte[] bArr, int i10, int i11) throws IOException {
        int iMin = Math.min(i11, this.f73435j.bytesLeft());
        iVar.readFully(bArr, i10 + iMin, i11 - iMin);
        if (iMin > 0) {
            this.f73435j.readBytes(bArr, i10, iMin);
        }
    }

    public final int a(i iVar, io.odeeo.internal.i.x xVar, int i10) throws IOException {
        int iBytesLeft = this.f73435j.bytesLeft();
        if (iBytesLeft > 0) {
            int iMin = Math.min(i10, iBytesLeft);
            xVar.sampleData(this.f73435j, iMin);
            return iMin;
        }
        return xVar.sampleData((g) iVar, i10, false);
    }

    public final v a(@Nullable q qVar, @Nullable q qVar2) {
        int i10;
        if (this.f73442q != -1 && this.f73445t != -9223372036854775807L && qVar != null && qVar.size() != 0 && qVar2 != null && qVar2.size() == qVar.size()) {
            int size = qVar.size();
            int[] iArrCopyOf = new int[size];
            long[] jArrCopyOf = new long[size];
            long[] jArrCopyOf2 = new long[size];
            long[] jArrCopyOf3 = new long[size];
            int i11 = 0;
            for (int i12 = 0; i12 < size; i12++) {
                jArrCopyOf3[i12] = qVar.get(i12);
                jArrCopyOf[i12] = this.f73442q + qVar2.get(i12);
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
            iArrCopyOf[i10] = (int) ((this.f73442q + this.f73441p) - jArrCopyOf[i10]);
            long j10 = this.f73445t - jArrCopyOf3[i10];
            jArrCopyOf2[i10] = j10;
            if (j10 <= 0) {
                p.w("MatroskaExtractor", "Discarding last cue point with unexpected duration: " + j10);
                iArrCopyOf = Arrays.copyOf(iArrCopyOf, i10);
                jArrCopyOf = Arrays.copyOf(jArrCopyOf, i10);
                jArrCopyOf2 = Arrays.copyOf(jArrCopyOf2, i10);
                jArrCopyOf3 = Arrays.copyOf(jArrCopyOf3, i10);
            }
            return new io.odeeo.internal.i.c(iArrCopyOf, jArrCopyOf, jArrCopyOf2, jArrCopyOf3);
        }
        return new v.b(this.f73445t);
    }

    public final boolean a(u uVar, long j10) {
        if (this.f73450y) {
            this.A = j10;
            uVar.f72565a = this.f73451z;
            this.f73450y = false;
            return true;
        }
        if (this.f73447v) {
            long j11 = this.A;
            if (j11 != -1) {
                uVar.f72565a = j11;
                this.A = -1L;
                return true;
            }
        }
        return false;
    }

    public final long a(long j10) throws io.odeeo.internal.d.g0 {
        long j11 = this.f73443r;
        if (j11 != -9223372036854775807L) {
            return g0.scaleLargeTimestamp(j10, j11, 1000L);
        }
        throw io.odeeo.internal.d.g0.createForMalformedContainer("Can't scale timecode prior to timecodeScale being set.", null);
    }

    public static boolean a(String str) {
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

    public static int[] a(@Nullable int[] iArr, int i10) {
        if (iArr == null) {
            return new int[i10];
        }
        return iArr.length >= i10 ? iArr : new int[Math.max(iArr.length * 2, i10)];
    }
}
