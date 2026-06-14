package io.bidmachine.media3.extractor;

import androidx.annotation.Nullable;
import androidx.media3.common.C;
import androidx.media3.common.MimeTypes;
import androidx.media3.exoplayer.RendererCapabilities;
import com.google.android.material.internal.ViewUtils;
import io.bidmachine.media3.common.DrmInitData;
import io.bidmachine.media3.common.Format;
import io.bidmachine.media3.common.ParserException;
import io.bidmachine.media3.common.util.Util;
import io.bidmachine.media3.common.util.u;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes9.dex */
public final class DtsUtil {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int[] f61530a = {1, 2, 2, 2, 2, 3, 3, 4, 4, 5, 6, 6, 6, 7, 8, 8};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int[] f61531b = {-1, 8000, androidx.media3.extractor.AacUtil.AAC_HE_V1_MAX_RATE_BYTES_PER_SECOND, 32000, -1, -1, 11025, 22050, 44100, -1, -1, 12000, 24000, androidx.media3.extractor.OpusUtil.SAMPLE_RATE, -1, -1};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int[] f61532c = {64, 112, 128, 192, 224, 256, RendererCapabilities.MODE_SUPPORT_MASK, 448, 512, 640, ViewUtils.EDGE_TO_EDGE_FLAGS, 896, 1024, 1152, 1280, 1536, 1920, 2048, 2304, 2560, 2688, 2816, 2823, 2944, 3072, 3840, 4096, 6144, 7680};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int[] f61533d = {8000, androidx.media3.extractor.AacUtil.AAC_HE_V1_MAX_RATE_BYTES_PER_SECOND, 32000, 64000, 128000, 22050, 44100, 88200, 176400, 352800, 12000, 24000, androidx.media3.extractor.OpusUtil.SAMPLE_RATE, 96000, androidx.media3.extractor.DtsUtil.DTS_MAX_RATE_BYTES_PER_SECOND, 384000};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int[] f61534e = {5, 8, 10, 12};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int[] f61535f = {6, 9, 12, 15};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int[] f61536g = {2, 4, 6, 8};

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int[] f61537h = {9, 11, 13, 16};

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final int[] f61538i = {5, 8, 10, 12};

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f61539a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f61540b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f61541c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f61542d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final long f61543e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f61544f;

        private b(String str, int i10, int i11, int i12, long j10, int i13) {
            this.f61539a = str;
            this.f61541c = i10;
            this.f61540b = i11;
            this.f61542d = i12;
            this.f61543e = j10;
            this.f61544f = i13;
        }
    }

    private static void a(byte[] bArr, int i10) throws ParserException {
        int i11 = i10 - 2;
        if (((bArr[i10 - 1] & 255) | ((bArr[i11] << 8) & 65535)) != Util.crc16(bArr, 0, i11, 65535)) {
            throw ParserException.createForMalformedContainer("CRC check failed", null);
        }
    }

    private static u b(byte[] bArr) {
        byte b10 = bArr[0];
        if (b10 == 127 || b10 == 100 || b10 == 64 || b10 == 113) {
            return new u(bArr);
        }
        byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
        if (c(bArrCopyOf)) {
            for (int i10 = 0; i10 < bArrCopyOf.length - 1; i10 += 2) {
                byte b11 = bArrCopyOf[i10];
                int i11 = i10 + 1;
                bArrCopyOf[i10] = bArrCopyOf[i11];
                bArrCopyOf[i11] = b11;
            }
        }
        u uVar = new u(bArrCopyOf);
        if (bArrCopyOf[0] == 31) {
            u uVar2 = new u(bArrCopyOf);
            while (uVar2.bitsLeft() >= 16) {
                uVar2.skipBits(2);
                uVar.putInt(uVar2.readBits(14), 14);
            }
        }
        uVar.reset(bArrCopyOf);
        return uVar;
    }

    private static boolean c(byte[] bArr) {
        byte b10 = bArr[0];
        return b10 == -2 || b10 == -1 || b10 == 37 || b10 == -14 || b10 == -24;
    }

    private static int d(u uVar, int[] iArr, boolean z10) {
        int i10 = 0;
        int i11 = 0;
        for (int i12 = 0; i12 < 3 && uVar.readBit(); i12++) {
            i11++;
        }
        if (z10) {
            int i13 = 0;
            while (i10 < i11) {
                i13 += 1 << iArr[i10];
                i10++;
            }
            i10 = i13;
        }
        return i10 + uVar.readBits(iArr[i11]);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:17:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int getDtsFrameSize(byte[] r7) {
        /*
            r0 = 0
            r1 = r7[r0]
            r2 = -2
            r3 = 7
            r4 = 6
            r5 = 1
            r6 = 4
            if (r1 == r2) goto L4f
            r2 = -1
            if (r1 == r2) goto L3e
            r2 = 31
            if (r1 == r2) goto L26
            r1 = 5
            r1 = r7[r1]
            r1 = r1 & 3
            int r1 = r1 << 12
            r2 = r7[r4]
            r2 = r2 & 255(0xff, float:3.57E-43)
            int r2 = r2 << r6
            r1 = r1 | r2
            r7 = r7[r3]
        L20:
            r7 = r7 & 240(0xf0, float:3.36E-43)
            int r7 = r7 >> r6
            r7 = r7 | r1
            int r7 = r7 + r5
            goto L5e
        L26:
            r0 = r7[r4]
            r0 = r0 & 3
            int r0 = r0 << 12
            r1 = r7[r3]
            r1 = r1 & 255(0xff, float:3.57E-43)
            int r1 = r1 << r6
            r0 = r0 | r1
            r1 = 8
            r7 = r7[r1]
        L36:
            r7 = r7 & 60
            int r7 = r7 >> 2
            r7 = r7 | r0
            int r7 = r7 + r5
            r0 = r5
            goto L5e
        L3e:
            r0 = r7[r3]
            r0 = r0 & 3
            int r0 = r0 << 12
            r1 = r7[r4]
            r1 = r1 & 255(0xff, float:3.57E-43)
            int r1 = r1 << r6
            r0 = r0 | r1
            r1 = 9
            r7 = r7[r1]
            goto L36
        L4f:
            r1 = r7[r6]
            r1 = r1 & 3
            int r1 = r1 << 12
            r2 = r7[r3]
            r2 = r2 & 255(0xff, float:3.57E-43)
            int r2 = r2 << r6
            r1 = r1 | r2
            r7 = r7[r4]
            goto L20
        L5e:
            if (r0 == 0) goto L64
            int r7 = r7 * 16
            int r7 = r7 / 14
        L64:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: io.bidmachine.media3.extractor.DtsUtil.getDtsFrameSize(byte[]):int");
    }

    public static int getFrameType(int i10) {
        if (i10 == 2147385345 || i10 == -25230976 || i10 == 536864768 || i10 == -14745368) {
            return 1;
        }
        if (i10 == 1683496997 || i10 == 622876772) {
            return 2;
        }
        if (i10 == 1078008818 || i10 == -233094848) {
            return 3;
        }
        return (i10 == 1908687592 || i10 == -398277519) ? 4 : 0;
    }

    public static int parseDtsAudioSampleCount(byte[] bArr) {
        int i10;
        byte b10;
        int i11;
        byte b11;
        byte b12 = bArr[0];
        if (b12 != -2) {
            if (b12 == -1) {
                i10 = (bArr[4] & 7) << 4;
                b11 = bArr[7];
            } else if (b12 != 31) {
                i10 = (bArr[4] & 1) << 6;
                b10 = bArr[5];
            } else {
                i10 = (bArr[5] & 7) << 4;
                b11 = bArr[6];
            }
            i11 = b11 & 60;
            return (((i11 >> 2) | i10) + 1) * 32;
        }
        i10 = (bArr[5] & 1) << 6;
        b10 = bArr[4];
        i11 = b10 & 252;
        return (((i11 >> 2) | i10) + 1) * 32;
    }

    public static Format parseDtsFormat(byte[] bArr, @Nullable String str, @Nullable String str2, int i10, String str3, @Nullable DrmInitData drmInitData) {
        u uVarB = b(bArr);
        uVarB.skipBits(60);
        int i11 = f61530a[uVarB.readBits(6)];
        int i12 = f61531b[uVarB.readBits(4)];
        int bits = uVarB.readBits(5);
        int[] iArr = f61532c;
        int i13 = bits >= iArr.length ? -1 : (iArr[bits] * 1000) / 2;
        uVarB.skipBits(10);
        return new Format.b().setId(str).setContainerMimeType(str3).setSampleMimeType("audio/vnd.dts").setAverageBitrate(i13).setChannelCount(i11 + (uVarB.readBits(2) > 0 ? 1 : 0)).setSampleRate(i12).setDrmInitData(drmInitData).setLanguage(str2).setRoleFlags(i10).build();
    }

    public static b parseDtsHdHeader(byte[] bArr) throws ParserException {
        int i10;
        int i11;
        int bits;
        int i12;
        int bits2;
        long jScaleLargeTimestamp;
        int i13;
        u uVarB = b(bArr);
        uVarB.skipBits(40);
        int bits3 = uVarB.readBits(2);
        if (uVarB.readBit()) {
            i10 = 20;
            i11 = 12;
        } else {
            i10 = 16;
            i11 = 8;
        }
        uVarB.skipBits(i11);
        int bits4 = uVarB.readBits(i10) + 1;
        boolean bit = uVarB.readBit();
        int i14 = 0;
        if (bit) {
            bits = uVarB.readBits(2);
            int bits5 = (uVarB.readBits(3) + 1) * 512;
            if (uVarB.readBit()) {
                uVarB.skipBits(36);
            }
            int bits6 = uVarB.readBits(3) + 1;
            int bits7 = uVarB.readBits(3) + 1;
            if (bits6 != 1 || bits7 != 1) {
                throw ParserException.createForUnsupportedContainerFeature("Multiple audio presentations or assets not supported");
            }
            int i15 = bits3 + 1;
            int bits8 = uVarB.readBits(i15);
            for (int i16 = 0; i16 < i15; i16++) {
                if (((bits8 >> i16) & 1) == 1) {
                    uVarB.skipBits(8);
                }
            }
            if (uVarB.readBit()) {
                uVarB.skipBits(2);
                int bits9 = (uVarB.readBits(2) + 1) << 2;
                int bits10 = uVarB.readBits(2) + 1;
                while (i14 < bits10) {
                    uVarB.skipBits(bits9);
                    i14++;
                }
            }
            i14 = bits5;
        } else {
            bits = -1;
        }
        uVarB.skipBits(i10);
        uVarB.skipBits(12);
        if (bit) {
            if (uVarB.readBit()) {
                uVarB.skipBits(4);
            }
            if (uVarB.readBit()) {
                uVarB.skipBits(24);
            }
            if (uVarB.readBit()) {
                uVarB.skipBytes(uVarB.readBits(10) + 1);
            }
            uVarB.skipBits(5);
            int i17 = f61533d[uVarB.readBits(4)];
            bits2 = uVarB.readBits(8) + 1;
            i12 = i17;
        } else {
            i12 = -2147483647;
            bits2 = -1;
        }
        if (bit) {
            if (bits == 0) {
                i13 = 32000;
            } else if (bits == 1) {
                i13 = 44100;
            } else {
                if (bits != 2) {
                    throw ParserException.createForMalformedContainer("Unsupported reference clock code in DTS HD header: " + bits, null);
                }
                i13 = androidx.media3.extractor.OpusUtil.SAMPLE_RATE;
            }
            jScaleLargeTimestamp = Util.scaleLargeTimestamp(i14, 1000000L, i13);
        } else {
            jScaleLargeTimestamp = -9223372036854775807L;
        }
        return new b("audio/vnd.dts.hd;profile=lbr", bits2, i12, bits4, jScaleLargeTimestamp, 0);
    }

    public static int parseDtsHdHeaderSize(byte[] bArr) {
        u uVarB = b(bArr);
        uVarB.skipBits(42);
        return uVarB.readBits(uVarB.readBit() ? 12 : 8) + 1;
    }

    public static b parseDtsUhdHeader(byte[] bArr, AtomicInteger atomicInteger) throws ParserException {
        int bits;
        long jScaleLargeTimestamp;
        int i10;
        int i11;
        u uVarB = b(bArr);
        int i12 = uVarB.readBits(32) == 1078008818 ? 1 : 0;
        int iD = d(uVarB, f61534e, true) + 1;
        if (i12 == 0) {
            bits = C.RATE_UNSET_INT;
            jScaleLargeTimestamp = -9223372036854775807L;
        } else {
            if (!uVarB.readBit()) {
                throw ParserException.createForUnsupportedContainerFeature("Only supports full channel mask-based audio presentation");
            }
            a(bArr, iD);
            int bits2 = uVarB.readBits(2);
            if (bits2 == 0) {
                i10 = 512;
            } else if (bits2 == 1) {
                i10 = 480;
            } else {
                if (bits2 != 2) {
                    throw ParserException.createForMalformedContainer("Unsupported base duration index in DTS UHD header: " + bits2, null);
                }
                i10 = RendererCapabilities.MODE_SUPPORT_MASK;
            }
            int bits3 = i10 * (uVarB.readBits(3) + 1);
            int bits4 = uVarB.readBits(2);
            if (bits4 == 0) {
                i11 = 32000;
            } else if (bits4 == 1) {
                i11 = 44100;
            } else {
                if (bits4 != 2) {
                    throw ParserException.createForMalformedContainer("Unsupported clock rate index in DTS UHD header: " + bits4, null);
                }
                i11 = androidx.media3.extractor.OpusUtil.SAMPLE_RATE;
            }
            if (uVarB.readBit()) {
                uVarB.skipBits(36);
            }
            bits = (1 << uVarB.readBits(2)) * i11;
            jScaleLargeTimestamp = Util.scaleLargeTimestamp(bits3, 1000000L, i11);
        }
        int i13 = bits;
        long j10 = jScaleLargeTimestamp;
        int iD2 = 0;
        for (int i14 = 0; i14 < i12; i14++) {
            iD2 += d(uVarB, f61535f, true);
        }
        if (i12 != 0) {
            atomicInteger.set(d(uVarB, f61536g, true));
        }
        return new b(MimeTypes.AUDIO_DTS_X, 2, i13, iD + iD2 + (atomicInteger.get() != 0 ? d(uVarB, f61537h, true) : 0), j10, 0);
    }

    public static int parseDtsUhdHeaderSize(byte[] bArr) {
        u uVarB = b(bArr);
        uVarB.skipBits(32);
        return d(uVarB, f61538i, true) + 1;
    }

    public static int parseDtsAudioSampleCount(ByteBuffer byteBuffer) {
        int i10;
        byte b10;
        int i11;
        byte b11;
        if (byteBuffer.getInt(0) == -233094848 || byteBuffer.getInt(0) == -398277519) {
            return 1024;
        }
        if (byteBuffer.getInt(0) == 622876772) {
            return 4096;
        }
        int iPosition = byteBuffer.position();
        byte b12 = byteBuffer.get(iPosition);
        if (b12 != -2) {
            if (b12 == -1) {
                i10 = (byteBuffer.get(iPosition + 4) & 7) << 4;
                b11 = byteBuffer.get(iPosition + 7);
            } else if (b12 != 31) {
                i10 = (byteBuffer.get(iPosition + 4) & 1) << 6;
                b10 = byteBuffer.get(iPosition + 5);
            } else {
                i10 = (byteBuffer.get(iPosition + 5) & 7) << 4;
                b11 = byteBuffer.get(iPosition + 6);
            }
            i11 = b11 & 60;
            return (((i11 >> 2) | i10) + 1) * 32;
        }
        i10 = (byteBuffer.get(iPosition + 5) & 1) << 6;
        b10 = byteBuffer.get(iPosition + 4);
        i11 = b10 & 252;
        return (((i11 >> 2) | i10) + 1) * 32;
    }
}
