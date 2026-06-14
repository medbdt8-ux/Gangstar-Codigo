package com.google.android.exoplayer2.extractor.wav;

import android.util.Pair;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.facebook.internal.FacebookRequestErrorClassification;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.audio.WavUtil;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.Util;
import com.google.android.exoplayer2.util.q;
import com.vungle.ads.internal.protos.Sdk;
import io.bidmachine.protobuf.ErrorReason;
import java.io.IOException;
import l2.f;
import l2.g;
import l2.h;
import l2.j;
import l2.n;

/* JADX INFO: loaded from: classes5.dex */
public final class b implements f {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final j f22853h = new j() { // from class: com.google.android.exoplayer2.extractor.wav.a
        @Override // l2.j
        public final f[] createExtractors() {
            return b.c();
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private h f22854a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private com.google.android.exoplayer2.extractor.h f22855b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private InterfaceC0307b f22858e;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f22856c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f22857d = -1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f22859f = -1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f22860g = -1;

    private static final class a implements InterfaceC0307b {

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private static final int[] f22861m = {-1, -1, -1, -1, 2, 4, 6, 8, -1, -1, -1, -1, 2, 4, 6, 8};

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private static final int[] f22862n = {7, 8, 9, 10, 11, 12, 13, 14, 16, 17, 19, 21, 23, 25, 28, 31, 34, 37, 41, 45, 50, 55, 60, 66, 73, 80, 88, 97, ErrorReason.ERROR_REASON_WAS_EXPIRED_VALUE, Sdk.SDKError.Reason.PROTOBUF_SERIALIZATION_ERROR_VALUE, 130, 143, 157, TTAdConstant.IMAGE_MODE_VERTICAL_IMG_173, FacebookRequestErrorClassification.EC_INVALID_TOKEN, 209, 230, 253, 279, 307, 337, 371, 408, 449, 494, 544, 598, 658, 724, 796, 876, 963, 1060, 1166, 1282, 1411, 1552, 1707, 1878, 2066, 2272, 2499, 2749, 3024, 3327, 3660, 4026, 4428, 4871, 5358, 5894, 6484, 7132, 7845, 8630, 9493, 10442, 11487, 12635, 13899, 15289, 16818, 18500, 20350, 22385, 24623, 27086, 29794, 32767};

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final h f22863a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final com.google.android.exoplayer2.extractor.h f22864b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final com.google.android.exoplayer2.extractor.wav.c f22865c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int f22866d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final byte[] f22867e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final q f22868f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final int f22869g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final Format f22870h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f22871i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private long f22872j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private int f22873k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private long f22874l;

        public a(h hVar, com.google.android.exoplayer2.extractor.h hVar2, com.google.android.exoplayer2.extractor.wav.c cVar) throws ParserException {
            this.f22863a = hVar;
            this.f22864b = hVar2;
            this.f22865c = cVar;
            int iMax = Math.max(1, cVar.f22885c / 10);
            this.f22869g = iMax;
            q qVar = new q(cVar.f22889g);
            qVar.readLittleEndianUnsignedShort();
            int littleEndianUnsignedShort = qVar.readLittleEndianUnsignedShort();
            this.f22866d = littleEndianUnsignedShort;
            int i10 = cVar.f22884b;
            int i11 = (((cVar.f22887e - (i10 * 4)) * 8) / (cVar.f22888f * i10)) + 1;
            if (littleEndianUnsignedShort == i11) {
                int iCeilDivide = Util.ceilDivide(iMax, littleEndianUnsignedShort);
                this.f22867e = new byte[cVar.f22887e * iCeilDivide];
                this.f22868f = new q(iCeilDivide * e(littleEndianUnsignedShort, i10));
                int i12 = ((cVar.f22885c * cVar.f22887e) * 8) / littleEndianUnsignedShort;
                this.f22870h = new Format.b().setSampleMimeType("audio/raw").setAverageBitrate(i12).setPeakBitrate(i12).setMaxInputSize(e(iMax, i10)).setChannelCount(cVar.f22884b).setSampleRate(cVar.f22885c).setPcmEncoding(2).build();
                return;
            }
            throw ParserException.createForMalformedContainer("Expected frames per block: " + i11 + "; got: " + littleEndianUnsignedShort, null);
        }

        private void a(byte[] bArr, int i10, q qVar) {
            for (int i11 = 0; i11 < i10; i11++) {
                for (int i12 = 0; i12 < this.f22865c.f22884b; i12++) {
                    b(bArr, i11, i12, qVar.getData());
                }
            }
            int iD = d(this.f22866d * i10);
            qVar.setPosition(0);
            qVar.setLimit(iD);
        }

        private void b(byte[] bArr, int i10, int i11, byte[] bArr2) {
            com.google.android.exoplayer2.extractor.wav.c cVar = this.f22865c;
            int i12 = cVar.f22887e;
            int i13 = cVar.f22884b;
            int i14 = (i10 * i12) + (i11 * 4);
            int i15 = (i13 * 4) + i14;
            int i16 = (i12 / i13) - 4;
            int iConstrainValue = (short) (((bArr[i14 + 1] & 255) << 8) | (bArr[i14] & 255));
            int iMin = Math.min(bArr[i14 + 2] & 255, 88);
            int i17 = f22862n[iMin];
            int i18 = ((i10 * this.f22866d * i13) + i11) * 2;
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
                int i22 = iMin + f22861m[i20];
                int[] iArr = f22862n;
                iMin = Util.constrainValue(i22, 0, iArr.length - 1);
                i17 = iArr[iMin];
            }
        }

        private int c(int i10) {
            return i10 / (this.f22865c.f22884b * 2);
        }

        private int d(int i10) {
            return e(i10, this.f22865c.f22884b);
        }

        private static int e(int i10, int i11) {
            return i10 * 2 * i11;
        }

        private void f(int i10) {
            long jScaleLargeTimestamp = this.f22872j + Util.scaleLargeTimestamp(this.f22874l, 1000000L, this.f22865c.f22885c);
            int iD = d(i10);
            this.f22864b.sampleMetadata(jScaleLargeTimestamp, 1, iD, this.f22873k - iD, null);
            this.f22874l += (long) i10;
            this.f22873k -= iD;
        }

        @Override // com.google.android.exoplayer2.extractor.wav.b.InterfaceC0307b
        public void init(int i10, long j10) {
            this.f22863a.seekMap(new d(this.f22865c, this.f22866d, i10, j10));
            this.f22864b.format(this.f22870h);
        }

        @Override // com.google.android.exoplayer2.extractor.wav.b.InterfaceC0307b
        public void reset(long j10) {
            this.f22871i = 0;
            this.f22872j = j10;
            this.f22873k = 0;
            this.f22874l = 0L;
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0020  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0035 -> B:4:0x001b). Please report as a decompilation issue!!! */
        @Override // com.google.android.exoplayer2.extractor.wav.b.InterfaceC0307b
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public boolean sampleData(l2.g r7, long r8) throws java.io.IOException {
            /*
                r6 = this;
                int r0 = r6.f22869g
                int r1 = r6.f22873k
                int r1 = r6.c(r1)
                int r0 = r0 - r1
                int r1 = r6.f22866d
                int r0 = com.google.android.exoplayer2.util.Util.ceilDivide(r0, r1)
                com.google.android.exoplayer2.extractor.wav.c r1 = r6.f22865c
                int r1 = r1.f22887e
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
                int r3 = r6.f22871i
                if (r3 >= r0) goto L3e
                int r3 = r0 - r3
                long r3 = (long) r3
                long r3 = java.lang.Math.min(r3, r8)
                int r3 = (int) r3
                byte[] r4 = r6.f22867e
                int r5 = r6.f22871i
                int r3 = r7.read(r4, r5, r3)
                r4 = -1
                if (r3 != r4) goto L38
                goto L1b
            L38:
                int r4 = r6.f22871i
                int r4 = r4 + r3
                r6.f22871i = r4
                goto L1e
            L3e:
                int r7 = r6.f22871i
                com.google.android.exoplayer2.extractor.wav.c r8 = r6.f22865c
                int r8 = r8.f22887e
                int r7 = r7 / r8
                if (r7 <= 0) goto L75
                byte[] r8 = r6.f22867e
                com.google.android.exoplayer2.util.q r9 = r6.f22868f
                r6.a(r8, r7, r9)
                int r8 = r6.f22871i
                com.google.android.exoplayer2.extractor.wav.c r9 = r6.f22865c
                int r9 = r9.f22887e
                int r7 = r7 * r9
                int r8 = r8 - r7
                r6.f22871i = r8
                com.google.android.exoplayer2.util.q r7 = r6.f22868f
                int r7 = r7.limit()
                com.google.android.exoplayer2.extractor.h r8 = r6.f22864b
                com.google.android.exoplayer2.util.q r9 = r6.f22868f
                r8.sampleData(r9, r7)
                int r8 = r6.f22873k
                int r8 = r8 + r7
                r6.f22873k = r8
                int r7 = r6.c(r8)
                int r8 = r6.f22869g
                if (r7 < r8) goto L75
                r6.f(r8)
            L75:
                if (r1 == 0) goto L82
                int r7 = r6.f22873k
                int r7 = r6.c(r7)
                if (r7 <= 0) goto L82
                r6.f(r7)
            L82:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.extractor.wav.b.a.sampleData(l2.g, long):boolean");
        }
    }

    /* JADX INFO: renamed from: com.google.android.exoplayer2.extractor.wav.b$b, reason: collision with other inner class name */
    private interface InterfaceC0307b {
        void init(int i10, long j10) throws ParserException;

        void reset(long j10);

        boolean sampleData(g gVar, long j10) throws IOException;
    }

    private static final class c implements InterfaceC0307b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final h f22875a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final com.google.android.exoplayer2.extractor.h f22876b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final com.google.android.exoplayer2.extractor.wav.c f22877c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final Format f22878d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final int f22879e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private long f22880f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f22881g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private long f22882h;

        public c(h hVar, com.google.android.exoplayer2.extractor.h hVar2, com.google.android.exoplayer2.extractor.wav.c cVar, String str, int i10) throws ParserException {
            this.f22875a = hVar;
            this.f22876b = hVar2;
            this.f22877c = cVar;
            int i11 = (cVar.f22884b * cVar.f22888f) / 8;
            if (cVar.f22887e == i11) {
                int i12 = cVar.f22885c;
                int i13 = i12 * i11 * 8;
                int iMax = Math.max(i11, (i12 * i11) / 10);
                this.f22879e = iMax;
                this.f22878d = new Format.b().setSampleMimeType(str).setAverageBitrate(i13).setPeakBitrate(i13).setMaxInputSize(iMax).setChannelCount(cVar.f22884b).setSampleRate(cVar.f22885c).setPcmEncoding(i10).build();
                return;
            }
            throw ParserException.createForMalformedContainer("Expected block size: " + i11 + "; got: " + cVar.f22887e, null);
        }

        @Override // com.google.android.exoplayer2.extractor.wav.b.InterfaceC0307b
        public void init(int i10, long j10) {
            this.f22875a.seekMap(new d(this.f22877c, 1, i10, j10));
            this.f22876b.format(this.f22878d);
        }

        @Override // com.google.android.exoplayer2.extractor.wav.b.InterfaceC0307b
        public void reset(long j10) {
            this.f22880f = j10;
            this.f22881g = 0;
            this.f22882h = 0L;
        }

        @Override // com.google.android.exoplayer2.extractor.wav.b.InterfaceC0307b
        public boolean sampleData(g gVar, long j10) throws IOException {
            int i10;
            int i11;
            long j11 = j10;
            while (j11 > 0 && (i10 = this.f22881g) < (i11 = this.f22879e)) {
                int iSampleData = this.f22876b.sampleData((f3.d) gVar, (int) Math.min(i11 - i10, j11), true);
                if (iSampleData == -1) {
                    j11 = 0;
                } else {
                    this.f22881g += iSampleData;
                    j11 -= (long) iSampleData;
                }
            }
            int i12 = this.f22877c.f22887e;
            int i13 = this.f22881g / i12;
            if (i13 > 0) {
                long jScaleLargeTimestamp = this.f22880f + Util.scaleLargeTimestamp(this.f22882h, 1000000L, r1.f22885c);
                int i14 = i13 * i12;
                int i15 = this.f22881g - i14;
                this.f22876b.sampleMetadata(jScaleLargeTimestamp, 1, i14, i15, null);
                this.f22882h += (long) i13;
                this.f22881g = i15;
            }
            return j11 <= 0;
        }
    }

    private void b() {
        Assertions.checkStateNotNull(this.f22855b);
        Util.castNonNull(this.f22854a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ f[] c() {
        return new f[]{new b()};
    }

    private void d(g gVar) throws IOException {
        Assertions.checkState(gVar.getPosition() == 0);
        int i10 = this.f22859f;
        if (i10 != -1) {
            gVar.skipFully(i10);
            this.f22856c = 4;
        } else {
            if (!WavHeaderReader.checkFileType(gVar)) {
                throw ParserException.createForMalformedContainer("Unsupported or unrecognized wav file type.", null);
            }
            gVar.skipFully((int) (gVar.getPeekPosition() - gVar.getPosition()));
            this.f22856c = 1;
        }
    }

    private void e(g gVar) throws IOException {
        com.google.android.exoplayer2.extractor.wav.c format = WavHeaderReader.readFormat(gVar);
        int i10 = format.f22883a;
        if (i10 == 17) {
            this.f22858e = new a(this.f22854a, this.f22855b, format);
        } else if (i10 == 6) {
            this.f22858e = new c(this.f22854a, this.f22855b, format, "audio/g711-alaw", -1);
        } else if (i10 == 7) {
            this.f22858e = new c(this.f22854a, this.f22855b, format, "audio/g711-mlaw", -1);
        } else {
            int pcmEncodingForType = WavUtil.getPcmEncodingForType(i10, format.f22888f);
            if (pcmEncodingForType == 0) {
                throw ParserException.createForUnsupportedContainerFeature("Unsupported WAV format type: " + format.f22883a);
            }
            this.f22858e = new c(this.f22854a, this.f22855b, format, "audio/raw", pcmEncodingForType);
        }
        this.f22856c = 3;
    }

    private void f(g gVar) {
        this.f22857d = WavHeaderReader.readRf64SampleDataSize(gVar);
        this.f22856c = 2;
    }

    private int g(g gVar) {
        Assertions.checkState(this.f22860g != -1);
        return ((InterfaceC0307b) Assertions.checkNotNull(this.f22858e)).sampleData(gVar, this.f22860g - gVar.getPosition()) ? -1 : 0;
    }

    private void h(g gVar) throws IOException {
        Pair<Long, Long> pairSkipToSampleData = WavHeaderReader.skipToSampleData(gVar);
        this.f22859f = ((Long) pairSkipToSampleData.first).intValue();
        long jLongValue = ((Long) pairSkipToSampleData.second).longValue();
        long j10 = this.f22857d;
        if (j10 != -1 && jLongValue == 4294967295L) {
            jLongValue = j10;
        }
        this.f22860g = ((long) this.f22859f) + jLongValue;
        long length = gVar.getLength();
        if (length != -1 && this.f22860g > length) {
            Log.w("WavExtractor", "Data exceeds input length: " + this.f22860g + ", " + length);
            this.f22860g = length;
        }
        ((InterfaceC0307b) Assertions.checkNotNull(this.f22858e)).init(this.f22859f, this.f22860g);
        this.f22856c = 4;
    }

    @Override // l2.f
    public void init(h hVar) {
        this.f22854a = hVar;
        this.f22855b = hVar.track(0, 1);
        hVar.endTracks();
    }

    @Override // l2.f
    public int read(g gVar, n nVar) throws IOException {
        b();
        int i10 = this.f22856c;
        if (i10 == 0) {
            d(gVar);
            return 0;
        }
        if (i10 == 1) {
            f(gVar);
            return 0;
        }
        if (i10 == 2) {
            e(gVar);
            return 0;
        }
        if (i10 == 3) {
            h(gVar);
            return 0;
        }
        if (i10 == 4) {
            return g(gVar);
        }
        throw new IllegalStateException();
    }

    @Override // l2.f
    public void release() {
    }

    @Override // l2.f
    public void seek(long j10, long j11) {
        this.f22856c = j10 == 0 ? 0 : 4;
        InterfaceC0307b interfaceC0307b = this.f22858e;
        if (interfaceC0307b != null) {
            interfaceC0307b.reset(j11);
        }
    }

    @Override // l2.f
    public boolean sniff(g gVar) throws IOException {
        return WavHeaderReader.checkFileType(gVar);
    }
}
