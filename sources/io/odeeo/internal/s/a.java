package io.odeeo.internal.s;

import android.util.Pair;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.facebook.internal.FacebookRequestErrorClassification;
import com.vungle.ads.internal.protos.Sdk;
import io.bidmachine.protobuf.ErrorReason;
import io.odeeo.internal.d.g0;
import io.odeeo.internal.d.t;
import io.odeeo.internal.f.y;
import io.odeeo.internal.i.h;
import io.odeeo.internal.i.i;
import io.odeeo.internal.i.j;
import io.odeeo.internal.i.l;
import io.odeeo.internal.i.u;
import io.odeeo.internal.i.x;
import io.odeeo.internal.r0.g;
import io.odeeo.internal.s0.p;
import java.io.IOException;

/* JADX INFO: loaded from: classes10.dex */
public final class a implements h {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final l f74809h = new l() { // from class: yb.a
        @Override // io.odeeo.internal.i.l
        public final h[] createExtractors() {
            return io.odeeo.internal.s.a.b();
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public j f74810a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public x f74811b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public b f74814e;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f74812c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f74813d = -1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f74815f = -1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f74816g = -1;

    /* JADX INFO: renamed from: io.odeeo.internal.s.a$a, reason: collision with other inner class name */
    public static final class C1010a implements b {

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public static final int[] f74817m = {-1, -1, -1, -1, 2, 4, 6, 8, -1, -1, -1, -1, 2, 4, 6, 8};

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public static final int[] f74818n = {7, 8, 9, 10, 11, 12, 13, 14, 16, 17, 19, 21, 23, 25, 28, 31, 34, 37, 41, 45, 50, 55, 60, 66, 73, 80, 88, 97, ErrorReason.ERROR_REASON_WAS_EXPIRED_VALUE, Sdk.SDKError.Reason.PROTOBUF_SERIALIZATION_ERROR_VALUE, 130, 143, 157, TTAdConstant.IMAGE_MODE_VERTICAL_IMG_173, FacebookRequestErrorClassification.EC_INVALID_TOKEN, 209, 230, 253, 279, 307, 337, 371, 408, 449, 494, 544, 598, 658, 724, 796, 876, 963, 1060, 1166, 1282, 1411, 1552, 1707, 1878, 2066, 2272, 2499, 2749, 3024, 3327, 3660, 4026, 4428, 4871, 5358, 5894, 6484, 7132, 7845, 8630, 9493, 10442, 11487, 12635, 13899, 15289, 16818, 18500, 20350, 22385, 24623, 27086, 29794, 32767};

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final j f74819a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final x f74820b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final io.odeeo.internal.s.b f74821c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f74822d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final byte[] f74823e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final io.odeeo.internal.s0.x f74824f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final int f74825g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final t f74826h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f74827i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public long f74828j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public int f74829k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public long f74830l;

        public C1010a(j jVar, x xVar, io.odeeo.internal.s.b bVar) throws g0 {
            this.f74819a = jVar;
            this.f74820b = xVar;
            this.f74821c = bVar;
            int iMax = Math.max(1, bVar.f74841c / 10);
            this.f74825g = iMax;
            io.odeeo.internal.s0.x xVar2 = new io.odeeo.internal.s0.x(bVar.f74845g);
            xVar2.readLittleEndianUnsignedShort();
            int littleEndianUnsignedShort = xVar2.readLittleEndianUnsignedShort();
            this.f74822d = littleEndianUnsignedShort;
            int i10 = bVar.f74840b;
            int i11 = (((bVar.f74843e - (i10 * 4)) * 8) / (bVar.f74844f * i10)) + 1;
            if (littleEndianUnsignedShort == i11) {
                int iCeilDivide = io.odeeo.internal.s0.g0.ceilDivide(iMax, littleEndianUnsignedShort);
                this.f74823e = new byte[bVar.f74843e * iCeilDivide];
                this.f74824f = new io.odeeo.internal.s0.x(iCeilDivide * a(littleEndianUnsignedShort, i10));
                int i12 = ((bVar.f74841c * bVar.f74843e) * 8) / littleEndianUnsignedShort;
                this.f74826h = new t.b().setSampleMimeType("audio/raw").setAverageBitrate(i12).setPeakBitrate(i12).setMaxInputSize(a(iMax, i10)).setChannelCount(bVar.f74840b).setSampleRate(bVar.f74841c).setPcmEncoding(2).build();
                return;
            }
            throw g0.createForMalformedContainer("Expected frames per block: " + i11 + "; got: " + littleEndianUnsignedShort, null);
        }

        public static int a(int i10, int i11) {
            return i10 * 2 * i11;
        }

        public final int b(int i10) {
            return a(i10, this.f74821c.f74840b);
        }

        public final void c(int i10) {
            long jScaleLargeTimestamp = this.f74828j + io.odeeo.internal.s0.g0.scaleLargeTimestamp(this.f74830l, 1000000L, this.f74821c.f74841c);
            int iB = b(i10);
            this.f74820b.sampleMetadata(jScaleLargeTimestamp, 1, iB, this.f74829k - iB, null);
            this.f74830l += (long) i10;
            this.f74829k -= iB;
        }

        @Override // io.odeeo.internal.s.a.b
        public void init(int i10, long j10) {
            this.f74819a.seekMap(new d(this.f74821c, this.f74822d, i10, j10));
            this.f74820b.format(this.f74826h);
        }

        @Override // io.odeeo.internal.s.a.b
        public void reset(long j10) {
            this.f74827i = 0;
            this.f74828j = j10;
            this.f74829k = 0;
            this.f74830l = 0L;
        }

        /* JADX WARN: Code restructure failed: missing block: B:23:0x001c, code lost:
        
            r1 = true;
         */
        @Override // io.odeeo.internal.s.a.b
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public boolean sampleData(io.odeeo.internal.i.i r6, long r7) throws java.io.IOException {
            /*
                r5 = this;
                int r0 = r5.f74825g
                int r1 = r5.f74829k
                int r1 = r5.a(r1)
                int r0 = r0 - r1
                int r1 = r5.f74822d
                int r0 = io.odeeo.internal.s0.g0.ceilDivide(r0, r1)
                io.odeeo.internal.s.b r1 = r5.f74821c
                int r1 = r1.f74843e
                int r0 = r0 * r1
                r1 = 0
                int r1 = (r7 > r1 ? 1 : (r7 == r1 ? 0 : -1))
                if (r1 != 0) goto L1b
                goto L35
            L1b:
                r1 = 0
            L1c:
                if (r1 != 0) goto L3d
                int r2 = r5.f74827i
                if (r2 >= r0) goto L3d
                int r2 = r0 - r2
                long r2 = (long) r2
                long r2 = java.lang.Math.min(r2, r7)
                int r2 = (int) r2
                byte[] r3 = r5.f74823e
                int r4 = r5.f74827i
                int r2 = r6.read(r3, r4, r2)
                r3 = -1
                if (r2 != r3) goto L37
            L35:
                r1 = 1
                goto L1c
            L37:
                int r3 = r5.f74827i
                int r3 = r3 + r2
                r5.f74827i = r3
                goto L1c
            L3d:
                int r6 = r5.f74827i
                io.odeeo.internal.s.b r7 = r5.f74821c
                int r7 = r7.f74843e
                int r6 = r6 / r7
                if (r6 <= 0) goto L74
                byte[] r7 = r5.f74823e
                io.odeeo.internal.s0.x r8 = r5.f74824f
                r5.a(r7, r6, r8)
                int r7 = r5.f74827i
                io.odeeo.internal.s.b r8 = r5.f74821c
                int r8 = r8.f74843e
                int r6 = r6 * r8
                int r7 = r7 - r6
                r5.f74827i = r7
                io.odeeo.internal.s0.x r6 = r5.f74824f
                int r6 = r6.limit()
                io.odeeo.internal.i.x r7 = r5.f74820b
                io.odeeo.internal.s0.x r8 = r5.f74824f
                r7.sampleData(r8, r6)
                int r7 = r5.f74829k
                int r7 = r7 + r6
                r5.f74829k = r7
                int r6 = r5.a(r7)
                int r7 = r5.f74825g
                if (r6 < r7) goto L74
                r5.c(r7)
            L74:
                if (r1 == 0) goto L81
                int r6 = r5.f74829k
                int r6 = r5.a(r6)
                if (r6 <= 0) goto L81
                r5.c(r6)
            L81:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: io.odeeo.internal.s.a.C1010a.sampleData(io.odeeo.internal.i.i, long):boolean");
        }

        public final void a(byte[] bArr, int i10, io.odeeo.internal.s0.x xVar) {
            for (int i11 = 0; i11 < i10; i11++) {
                for (int i12 = 0; i12 < this.f74821c.f74840b; i12++) {
                    a(bArr, i11, i12, xVar.getData());
                }
            }
            int iB = b(this.f74822d * i10);
            xVar.setPosition(0);
            xVar.setLimit(iB);
        }

        public final void a(byte[] bArr, int i10, int i11, byte[] bArr2) {
            io.odeeo.internal.s.b bVar = this.f74821c;
            int i12 = bVar.f74843e;
            int i13 = bVar.f74840b;
            int i14 = (i10 * i12) + (i11 * 4);
            int i15 = (i13 * 4) + i14;
            int i16 = (i12 / i13) - 4;
            int iConstrainValue = (short) (((bArr[i14 + 1] & 255) << 8) | (bArr[i14] & 255));
            int iMin = Math.min(bArr[i14 + 2] & 255, 88);
            int i17 = f74818n[iMin];
            int i18 = ((i10 * this.f74822d * i13) + i11) * 2;
            bArr2[i18] = (byte) (iConstrainValue & 255);
            bArr2[i18 + 1] = (byte) (iConstrainValue >> 8);
            for (int i19 = 0; i19 < i16 * 2; i19++) {
                byte b10 = bArr[((i19 / 8) * i13 * 4) + i15 + ((i19 / 2) % 4)];
                int i20 = i19 % 2 == 0 ? b10 & 15 : (b10 & 255) >> 4;
                int i21 = ((((i20 & 7) * 2) + 1) * i17) >> 3;
                if ((i20 & 8) != 0) {
                    i21 = -i21;
                }
                iConstrainValue = io.odeeo.internal.s0.g0.constrainValue(iConstrainValue + i21, -32768, 32767);
                i18 += i13 * 2;
                bArr2[i18] = (byte) (iConstrainValue & 255);
                bArr2[i18 + 1] = (byte) (iConstrainValue >> 8);
                int i22 = iMin + f74817m[i20];
                int[] iArr = f74818n;
                iMin = io.odeeo.internal.s0.g0.constrainValue(i22, 0, iArr.length - 1);
                i17 = iArr[iMin];
            }
        }

        public final int a(int i10) {
            return i10 / (this.f74821c.f74840b * 2);
        }
    }

    public interface b {
        void init(int i10, long j10) throws g0;

        void reset(long j10);

        boolean sampleData(i iVar, long j10) throws IOException;
    }

    public static final class c implements b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final j f74831a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final x f74832b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final io.odeeo.internal.s.b f74833c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final t f74834d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f74835e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public long f74836f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f74837g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public long f74838h;

        public c(j jVar, x xVar, io.odeeo.internal.s.b bVar, String str, int i10) throws g0 {
            this.f74831a = jVar;
            this.f74832b = xVar;
            this.f74833c = bVar;
            int i11 = (bVar.f74840b * bVar.f74844f) / 8;
            if (bVar.f74843e == i11) {
                int i12 = bVar.f74841c * i11;
                int i13 = i12 * 8;
                int iMax = Math.max(i11, i12 / 10);
                this.f74835e = iMax;
                this.f74834d = new t.b().setSampleMimeType(str).setAverageBitrate(i13).setPeakBitrate(i13).setMaxInputSize(iMax).setChannelCount(bVar.f74840b).setSampleRate(bVar.f74841c).setPcmEncoding(i10).build();
                return;
            }
            throw g0.createForMalformedContainer("Expected block size: " + i11 + "; got: " + bVar.f74843e, null);
        }

        @Override // io.odeeo.internal.s.a.b
        public void init(int i10, long j10) {
            this.f74831a.seekMap(new d(this.f74833c, 1, i10, j10));
            this.f74832b.format(this.f74834d);
        }

        @Override // io.odeeo.internal.s.a.b
        public void reset(long j10) {
            this.f74836f = j10;
            this.f74837g = 0;
            this.f74838h = 0L;
        }

        @Override // io.odeeo.internal.s.a.b
        public boolean sampleData(i iVar, long j10) throws IOException {
            int i10;
            int i11;
            long j11 = j10;
            while (j11 > 0 && (i10 = this.f74837g) < (i11 = this.f74835e)) {
                int iSampleData = this.f74832b.sampleData((g) iVar, (int) Math.min(i11 - i10, j11), true);
                if (iSampleData == -1) {
                    j11 = 0;
                } else {
                    this.f74837g += iSampleData;
                    j11 -= (long) iSampleData;
                }
            }
            int i12 = this.f74833c.f74843e;
            int i13 = this.f74837g / i12;
            if (i13 > 0) {
                long jScaleLargeTimestamp = this.f74836f + io.odeeo.internal.s0.g0.scaleLargeTimestamp(this.f74838h, 1000000L, r1.f74841c);
                int i14 = i13 * i12;
                int i15 = this.f74837g - i14;
                this.f74832b.sampleMetadata(jScaleLargeTimestamp, 1, i14, i15, null);
                this.f74838h += (long) i13;
                this.f74837g = i15;
            }
            return j11 <= 0;
        }
    }

    public static /* synthetic */ h[] b() {
        return new h[]{new a()};
    }

    public final void a() {
        io.odeeo.internal.s0.a.checkStateNotNull(this.f74811b);
        io.odeeo.internal.s0.g0.castNonNull(this.f74810a);
    }

    public final void c(i iVar) throws IOException {
        this.f74813d = io.odeeo.internal.s.c.readRf64SampleDataSize(iVar);
        this.f74812c = 2;
    }

    public final int d(i iVar) throws IOException {
        io.odeeo.internal.s0.a.checkState(this.f74816g != -1);
        return ((b) io.odeeo.internal.s0.a.checkNotNull(this.f74814e)).sampleData(iVar, this.f74816g - iVar.getPosition()) ? -1 : 0;
    }

    public final void e(i iVar) throws IOException {
        Pair<Long, Long> pairSkipToSampleData = io.odeeo.internal.s.c.skipToSampleData(iVar);
        this.f74815f = ((Long) pairSkipToSampleData.first).intValue();
        long jLongValue = ((Long) pairSkipToSampleData.second).longValue();
        long j10 = this.f74813d;
        if (j10 != -1 && jLongValue == 4294967295L) {
            jLongValue = j10;
        }
        this.f74816g = ((long) this.f74815f) + jLongValue;
        long length = iVar.getLength();
        if (length != -1 && this.f74816g > length) {
            p.w("WavExtractor", "Data exceeds input length: " + this.f74816g + ", " + length);
            this.f74816g = length;
        }
        ((b) io.odeeo.internal.s0.a.checkNotNull(this.f74814e)).init(this.f74815f, this.f74816g);
        this.f74812c = 4;
    }

    @Override // io.odeeo.internal.i.h
    public void init(j jVar) {
        this.f74810a = jVar;
        this.f74811b = jVar.track(0, 1);
        jVar.endTracks();
    }

    @Override // io.odeeo.internal.i.h
    public int read(i iVar, u uVar) throws IOException {
        a();
        int i10 = this.f74812c;
        if (i10 == 0) {
            a(iVar);
            return 0;
        }
        if (i10 == 1) {
            c(iVar);
            return 0;
        }
        if (i10 == 2) {
            b(iVar);
            return 0;
        }
        if (i10 == 3) {
            e(iVar);
            return 0;
        }
        if (i10 == 4) {
            return d(iVar);
        }
        throw new IllegalStateException();
    }

    @Override // io.odeeo.internal.i.h
    public void release() {
    }

    @Override // io.odeeo.internal.i.h
    public void seek(long j10, long j11) {
        this.f74812c = j10 == 0 ? 0 : 4;
        b bVar = this.f74814e;
        if (bVar != null) {
            bVar.reset(j11);
        }
    }

    @Override // io.odeeo.internal.i.h
    public boolean sniff(i iVar) throws IOException {
        return io.odeeo.internal.s.c.checkFileType(iVar);
    }

    public final void b(i iVar) throws IOException {
        io.odeeo.internal.s.b format = io.odeeo.internal.s.c.readFormat(iVar);
        int i10 = format.f74839a;
        if (i10 == 17) {
            this.f74814e = new C1010a(this.f74810a, this.f74811b, format);
        } else if (i10 == 6) {
            this.f74814e = new c(this.f74810a, this.f74811b, format, "audio/g711-alaw", -1);
        } else if (i10 == 7) {
            this.f74814e = new c(this.f74810a, this.f74811b, format, "audio/g711-mlaw", -1);
        } else {
            int pcmEncodingForType = y.getPcmEncodingForType(i10, format.f74844f);
            if (pcmEncodingForType == 0) {
                throw g0.createForUnsupportedContainerFeature("Unsupported WAV format type: " + format.f74839a);
            }
            this.f74814e = new c(this.f74810a, this.f74811b, format, "audio/raw", pcmEncodingForType);
        }
        this.f74812c = 3;
    }

    public final void a(i iVar) throws IOException {
        io.odeeo.internal.s0.a.checkState(iVar.getPosition() == 0);
        int i10 = this.f74815f;
        if (i10 != -1) {
            iVar.skipFully(i10);
            this.f74812c = 4;
        } else {
            if (io.odeeo.internal.s.c.checkFileType(iVar)) {
                iVar.skipFully((int) (iVar.getPeekPosition() - iVar.getPosition()));
                this.f74812c = 1;
                return;
            }
            throw g0.createForMalformedContainer("Unsupported or unrecognized wav file type.", null);
        }
    }
}
