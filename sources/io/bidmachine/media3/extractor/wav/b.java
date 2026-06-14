package io.bidmachine.media3.extractor.wav;

import android.util.Pair;
import androidx.media3.common.MimeTypes;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.facebook.internal.FacebookRequestErrorClassification;
import com.vungle.ads.internal.protos.Sdk;
import e8.e;
import e8.f;
import e8.g;
import e8.i;
import e8.n;
import io.bidmachine.media3.common.Format;
import io.bidmachine.media3.common.ParserException;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.common.util.Log;
import io.bidmachine.media3.common.util.Util;
import io.bidmachine.media3.common.util.v;
import io.bidmachine.media3.extractor.WavUtil;
import io.bidmachine.media3.extractor.k;
import io.bidmachine.protobuf.ErrorReason;
import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public final class b implements e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final i f62879h = new i() { // from class: io.bidmachine.media3.extractor.wav.a
        @Override // e8.i
        public final e[] createExtractors() {
            return b.c();
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private g f62880a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private k f62881b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private InterfaceC0860b f62884e;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f62882c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f62883d = -1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f62885f = -1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f62886g = -1;

    private static final class a implements InterfaceC0860b {

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private static final int[] f62887m = {-1, -1, -1, -1, 2, 4, 6, 8, -1, -1, -1, -1, 2, 4, 6, 8};

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private static final int[] f62888n = {7, 8, 9, 10, 11, 12, 13, 14, 16, 17, 19, 21, 23, 25, 28, 31, 34, 37, 41, 45, 50, 55, 60, 66, 73, 80, 88, 97, ErrorReason.ERROR_REASON_WAS_EXPIRED_VALUE, Sdk.SDKError.Reason.PROTOBUF_SERIALIZATION_ERROR_VALUE, 130, 143, 157, TTAdConstant.IMAGE_MODE_VERTICAL_IMG_173, FacebookRequestErrorClassification.EC_INVALID_TOKEN, 209, 230, 253, 279, 307, 337, 371, 408, 449, 494, 544, 598, 658, 724, 796, 876, 963, 1060, 1166, 1282, 1411, 1552, 1707, 1878, 2066, 2272, 2499, 2749, 3024, 3327, 3660, 4026, 4428, 4871, 5358, 5894, 6484, 7132, 7845, 8630, 9493, 10442, 11487, 12635, 13899, 15289, 16818, 18500, 20350, 22385, 24623, 27086, 29794, 32767};

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final g f62889a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final k f62890b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final io.bidmachine.media3.extractor.wav.c f62891c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int f62892d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final byte[] f62893e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final v f62894f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final int f62895g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final Format f62896h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f62897i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private long f62898j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private int f62899k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private long f62900l;

        public a(g gVar, k kVar, io.bidmachine.media3.extractor.wav.c cVar) throws ParserException {
            this.f62889a = gVar;
            this.f62890b = kVar;
            this.f62891c = cVar;
            int iMax = Math.max(1, cVar.f62911c / 10);
            this.f62895g = iMax;
            v vVar = new v(cVar.f62915g);
            vVar.readLittleEndianUnsignedShort();
            int littleEndianUnsignedShort = vVar.readLittleEndianUnsignedShort();
            this.f62892d = littleEndianUnsignedShort;
            int i10 = cVar.f62910b;
            int i11 = (((cVar.f62913e - (i10 * 4)) * 8) / (cVar.f62914f * i10)) + 1;
            if (littleEndianUnsignedShort == i11) {
                int iCeilDivide = Util.ceilDivide(iMax, littleEndianUnsignedShort);
                this.f62893e = new byte[cVar.f62913e * iCeilDivide];
                this.f62894f = new v(iCeilDivide * e(littleEndianUnsignedShort, i10));
                int i12 = ((cVar.f62911c * cVar.f62913e) * 8) / littleEndianUnsignedShort;
                this.f62896h = new Format.b().setSampleMimeType("audio/raw").setAverageBitrate(i12).setPeakBitrate(i12).setMaxInputSize(e(iMax, i10)).setChannelCount(cVar.f62910b).setSampleRate(cVar.f62911c).setPcmEncoding(2).build();
                return;
            }
            throw ParserException.createForMalformedContainer("Expected frames per block: " + i11 + "; got: " + littleEndianUnsignedShort, null);
        }

        private void a(byte[] bArr, int i10, v vVar) {
            for (int i11 = 0; i11 < i10; i11++) {
                for (int i12 = 0; i12 < this.f62891c.f62910b; i12++) {
                    b(bArr, i11, i12, vVar.getData());
                }
            }
            int iD = d(this.f62892d * i10);
            vVar.setPosition(0);
            vVar.setLimit(iD);
        }

        private void b(byte[] bArr, int i10, int i11, byte[] bArr2) {
            io.bidmachine.media3.extractor.wav.c cVar = this.f62891c;
            int i12 = cVar.f62913e;
            int i13 = cVar.f62910b;
            int i14 = (i10 * i12) + (i11 * 4);
            int i15 = (i13 * 4) + i14;
            int i16 = (i12 / i13) - 4;
            int iConstrainValue = (short) (((bArr[i14 + 1] & 255) << 8) | (bArr[i14] & 255));
            int iMin = Math.min(bArr[i14 + 2] & 255, 88);
            int i17 = f62888n[iMin];
            int i18 = ((i10 * this.f62892d * i13) + i11) * 2;
            bArr2[i18] = (byte) (iConstrainValue & 255);
            bArr2[i18 + 1] = (byte) (iConstrainValue >> 8);
            for (int i19 = 0; i19 < i16 * 2; i19++) {
                byte b10 = bArr[((i19 / 8) * i13 * 4) + i15 + ((i19 / 2) % 4)];
                int i20 = i19 % 2 == 0 ? b10 & 15 : (b10 & 255) >> 4;
                int i21 = ((((i20 & 7) * 2) + 1) * i17) >> 3;
                if ((i20 & 8) != 0) {
                    i21 = -i21;
                }
                iConstrainValue = Util.constrainValue(iConstrainValue + i21, -32768, 32767);
                i18 += i13 * 2;
                bArr2[i18] = (byte) (iConstrainValue & 255);
                bArr2[i18 + 1] = (byte) (iConstrainValue >> 8);
                int i22 = iMin + f62887m[i20];
                int[] iArr = f62888n;
                iMin = Util.constrainValue(i22, 0, iArr.length - 1);
                i17 = iArr[iMin];
            }
        }

        private int c(int i10) {
            return i10 / (this.f62891c.f62910b * 2);
        }

        private int d(int i10) {
            return e(i10, this.f62891c.f62910b);
        }

        private static int e(int i10, int i11) {
            return i10 * 2 * i11;
        }

        private void f(int i10) {
            long jScaleLargeTimestamp = this.f62898j + Util.scaleLargeTimestamp(this.f62900l, 1000000L, this.f62891c.f62911c);
            int iD = d(i10);
            this.f62890b.sampleMetadata(jScaleLargeTimestamp, 1, iD, this.f62899k - iD, null);
            this.f62900l += (long) i10;
            this.f62899k -= iD;
        }

        @Override // io.bidmachine.media3.extractor.wav.b.InterfaceC0860b
        public void init(int i10, long j10) {
            d dVar = new d(this.f62891c, this.f62892d, i10, j10);
            this.f62889a.seekMap(dVar);
            this.f62890b.format(this.f62896h);
            this.f62890b.durationUs(dVar.getDurationUs());
        }

        @Override // io.bidmachine.media3.extractor.wav.b.InterfaceC0860b
        public void reset(long j10) {
            this.f62897i = 0;
            this.f62898j = j10;
            this.f62899k = 0;
            this.f62900l = 0L;
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0020  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0035 -> B:4:0x001b). Please report as a decompilation issue!!! */
        @Override // io.bidmachine.media3.extractor.wav.b.InterfaceC0860b
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public boolean sampleData(e8.f r7, long r8) throws java.io.IOException {
            /*
                r6 = this;
                int r0 = r6.f62895g
                int r1 = r6.f62899k
                int r1 = r6.c(r1)
                int r0 = r0 - r1
                int r1 = r6.f62892d
                int r0 = io.bidmachine.media3.common.util.Util.ceilDivide(r0, r1)
                io.bidmachine.media3.extractor.wav.c r1 = r6.f62891c
                int r1 = r1.f62913e
                int r0 = r0 * r1
                r1 = 0
                int r1 = (r8 > r1 ? 1 : (r8 == r1 ? 0 : -1))
                r2 = 1
                if (r1 != 0) goto L1d
            L1b:
                r1 = r2
                goto L1e
            L1d:
                r1 = 0
            L1e:
                if (r1 != 0) goto L3e
                int r3 = r6.f62897i
                if (r3 >= r0) goto L3e
                int r3 = r0 - r3
                long r3 = (long) r3
                long r3 = java.lang.Math.min(r3, r8)
                int r3 = (int) r3
                byte[] r4 = r6.f62893e
                int r5 = r6.f62897i
                int r3 = r7.read(r4, r5, r3)
                r4 = -1
                if (r3 != r4) goto L38
                goto L1b
            L38:
                int r4 = r6.f62897i
                int r4 = r4 + r3
                r6.f62897i = r4
                goto L1e
            L3e:
                int r7 = r6.f62897i
                io.bidmachine.media3.extractor.wav.c r8 = r6.f62891c
                int r8 = r8.f62913e
                int r7 = r7 / r8
                if (r7 <= 0) goto L75
                byte[] r8 = r6.f62893e
                io.bidmachine.media3.common.util.v r9 = r6.f62894f
                r6.a(r8, r7, r9)
                int r8 = r6.f62897i
                io.bidmachine.media3.extractor.wav.c r9 = r6.f62891c
                int r9 = r9.f62913e
                int r7 = r7 * r9
                int r8 = r8 - r7
                r6.f62897i = r8
                io.bidmachine.media3.common.util.v r7 = r6.f62894f
                int r7 = r7.limit()
                io.bidmachine.media3.extractor.k r8 = r6.f62890b
                io.bidmachine.media3.common.util.v r9 = r6.f62894f
                r8.sampleData(r9, r7)
                int r8 = r6.f62899k
                int r8 = r8 + r7
                r6.f62899k = r8
                int r7 = r6.c(r8)
                int r8 = r6.f62895g
                if (r7 < r8) goto L75
                r6.f(r8)
            L75:
                if (r1 == 0) goto L82
                int r7 = r6.f62899k
                int r7 = r6.c(r7)
                if (r7 <= 0) goto L82
                r6.f(r7)
            L82:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: io.bidmachine.media3.extractor.wav.b.a.sampleData(e8.f, long):boolean");
        }
    }

    /* JADX INFO: renamed from: io.bidmachine.media3.extractor.wav.b$b, reason: collision with other inner class name */
    private interface InterfaceC0860b {
        void init(int i10, long j10) throws ParserException;

        void reset(long j10);

        boolean sampleData(f fVar, long j10) throws IOException;
    }

    private static final class c implements InterfaceC0860b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final g f62901a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final k f62902b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final io.bidmachine.media3.extractor.wav.c f62903c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final Format f62904d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final int f62905e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private long f62906f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f62907g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private long f62908h;

        public c(g gVar, k kVar, io.bidmachine.media3.extractor.wav.c cVar, String str, int i10) throws ParserException {
            this.f62901a = gVar;
            this.f62902b = kVar;
            this.f62903c = cVar;
            int i11 = (cVar.f62910b * cVar.f62914f) / 8;
            if (cVar.f62913e == i11) {
                int i12 = cVar.f62911c;
                int i13 = i12 * i11 * 8;
                int iMax = Math.max(i11, (i12 * i11) / 10);
                this.f62905e = iMax;
                this.f62904d = new Format.b().setContainerMimeType(MimeTypes.AUDIO_WAV).setSampleMimeType(str).setAverageBitrate(i13).setPeakBitrate(i13).setMaxInputSize(iMax).setChannelCount(cVar.f62910b).setSampleRate(cVar.f62911c).setPcmEncoding(i10).build();
                return;
            }
            throw ParserException.createForMalformedContainer("Expected block size: " + i11 + "; got: " + cVar.f62913e, null);
        }

        @Override // io.bidmachine.media3.extractor.wav.b.InterfaceC0860b
        public void init(int i10, long j10) {
            d dVar = new d(this.f62903c, 1, i10, j10);
            this.f62901a.seekMap(dVar);
            this.f62902b.format(this.f62904d);
            this.f62902b.durationUs(dVar.getDurationUs());
        }

        @Override // io.bidmachine.media3.extractor.wav.b.InterfaceC0860b
        public void reset(long j10) {
            this.f62906f = j10;
            this.f62907g = 0;
            this.f62908h = 0L;
        }

        @Override // io.bidmachine.media3.extractor.wav.b.InterfaceC0860b
        public boolean sampleData(f fVar, long j10) throws IOException {
            int i10;
            int i11;
            long j11 = j10;
            while (j11 > 0 && (i10 = this.f62907g) < (i11 = this.f62905e)) {
                int iSampleData = this.f62902b.sampleData((io.bidmachine.media3.common.f) fVar, (int) Math.min(i11 - i10, j11), true);
                if (iSampleData == -1) {
                    j11 = 0;
                } else {
                    this.f62907g += iSampleData;
                    j11 -= (long) iSampleData;
                }
            }
            int i12 = this.f62903c.f62913e;
            int i13 = this.f62907g / i12;
            if (i13 > 0) {
                long jScaleLargeTimestamp = this.f62906f + Util.scaleLargeTimestamp(this.f62908h, 1000000L, r1.f62911c);
                int i14 = i13 * i12;
                int i15 = this.f62907g - i14;
                this.f62902b.sampleMetadata(jScaleLargeTimestamp, 1, i14, i15, null);
                this.f62908h += (long) i13;
                this.f62907g = i15;
            }
            return j11 <= 0;
        }
    }

    private void b() {
        Assertions.checkStateNotNull(this.f62881b);
        Util.castNonNull(this.f62880a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ e[] c() {
        return new e[]{new b()};
    }

    private void d(f fVar) throws IOException {
        Assertions.checkState(fVar.getPosition() == 0);
        int i10 = this.f62885f;
        if (i10 != -1) {
            fVar.skipFully(i10);
            this.f62882c = 4;
        } else {
            if (!WavHeaderReader.checkFileType(fVar)) {
                throw ParserException.createForMalformedContainer("Unsupported or unrecognized wav file type.", null);
            }
            fVar.skipFully((int) (fVar.getPeekPosition() - fVar.getPosition()));
            this.f62882c = 1;
        }
    }

    private void e(f fVar) throws IOException {
        io.bidmachine.media3.extractor.wav.c format = WavHeaderReader.readFormat(fVar);
        int i10 = format.f62909a;
        if (i10 == 17) {
            this.f62884e = new a(this.f62880a, this.f62881b, format);
        } else if (i10 == 6) {
            this.f62884e = new c(this.f62880a, this.f62881b, format, "audio/g711-alaw", -1);
        } else if (i10 == 7) {
            this.f62884e = new c(this.f62880a, this.f62881b, format, "audio/g711-mlaw", -1);
        } else {
            int pcmEncodingForType = WavUtil.getPcmEncodingForType(i10, format.f62914f);
            if (pcmEncodingForType == 0) {
                throw ParserException.createForUnsupportedContainerFeature("Unsupported WAV format type: " + format.f62909a);
            }
            this.f62884e = new c(this.f62880a, this.f62881b, format, "audio/raw", pcmEncodingForType);
        }
        this.f62882c = 3;
    }

    private void f(f fVar) {
        this.f62883d = WavHeaderReader.readRf64SampleDataSize(fVar);
        this.f62882c = 2;
    }

    private int g(f fVar) {
        Assertions.checkState(this.f62886g != -1);
        return ((InterfaceC0860b) Assertions.checkNotNull(this.f62884e)).sampleData(fVar, this.f62886g - fVar.getPosition()) ? -1 : 0;
    }

    private void h(f fVar) throws IOException {
        Pair<Long, Long> pairSkipToSampleData = WavHeaderReader.skipToSampleData(fVar);
        this.f62885f = ((Long) pairSkipToSampleData.first).intValue();
        long jLongValue = ((Long) pairSkipToSampleData.second).longValue();
        long j10 = this.f62883d;
        if (j10 != -1 && jLongValue == 4294967295L) {
            jLongValue = j10;
        }
        this.f62886g = ((long) this.f62885f) + jLongValue;
        long length = fVar.getLength();
        if (length != -1 && this.f62886g > length) {
            Log.w("WavExtractor", "Data exceeds input length: " + this.f62886g + ", " + length);
            this.f62886g = length;
        }
        ((InterfaceC0860b) Assertions.checkNotNull(this.f62884e)).init(this.f62885f, this.f62886g);
        this.f62882c = 4;
    }

    @Override // e8.e
    public /* bridge */ /* synthetic */ List getSniffFailureDetails() {
        return super.getSniffFailureDetails();
    }

    @Override // e8.e
    public /* bridge */ /* synthetic */ e getUnderlyingImplementation() {
        return super.getUnderlyingImplementation();
    }

    @Override // e8.e
    public void init(g gVar) {
        this.f62880a = gVar;
        this.f62881b = gVar.track(0, 1);
        gVar.endTracks();
    }

    @Override // e8.e
    public int read(f fVar, n nVar) throws IOException {
        b();
        int i10 = this.f62882c;
        if (i10 == 0) {
            d(fVar);
            return 0;
        }
        if (i10 == 1) {
            f(fVar);
            return 0;
        }
        if (i10 == 2) {
            e(fVar);
            return 0;
        }
        if (i10 == 3) {
            h(fVar);
            return 0;
        }
        if (i10 == 4) {
            return g(fVar);
        }
        throw new IllegalStateException();
    }

    @Override // e8.e
    public void release() {
    }

    @Override // e8.e
    public void seek(long j10, long j11) {
        this.f62882c = j10 == 0 ? 0 : 4;
        InterfaceC0860b interfaceC0860b = this.f62884e;
        if (interfaceC0860b != null) {
            interfaceC0860b.reset(j11);
        }
    }

    @Override // e8.e
    public boolean sniff(f fVar) throws IOException {
        return WavHeaderReader.checkFileType(fVar);
    }
}
