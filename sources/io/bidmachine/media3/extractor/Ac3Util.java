package io.bidmachine.media3.extractor;

import androidx.annotation.Nullable;
import androidx.media3.exoplayer.RendererCapabilities;
import com.applovin.shadow.okio.Utf8;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.vungle.ads.internal.protos.Sdk;
import io.bidmachine.media3.common.DrmInitData;
import io.bidmachine.media3.common.Format;
import io.bidmachine.media3.common.util.Util;
import io.bidmachine.media3.common.util.u;
import io.bidmachine.media3.common.util.v;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes9.dex */
public final class Ac3Util {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int[] f61467a = {1, 2, 3, 6};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int[] f61468b = {androidx.media3.extractor.OpusUtil.SAMPLE_RATE, 44100, 32000};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int[] f61469c = {24000, 22050, androidx.media3.extractor.AacUtil.AAC_HE_V1_MAX_RATE_BYTES_PER_SECOND};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int[] f61470d = {2, 1, 2, 3, 3, 4, 4, 5};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int[] f61471e = {32, 40, 48, 56, 64, 80, 96, 112, 128, 160, 192, 224, 256, 320, RendererCapabilities.MODE_SUPPORT_MASK, 448, 512, 576, 640};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int[] f61472f = {69, 87, 104, Sdk.SDKError.Reason.TPAT_ERROR_VALUE, 139, 174, 208, 243, 278, 348, TTAdConstant.DOWNLOAD_URL_AND_PACKAGE_NAME, 487, 557, 696, 835, 975, 1114, 1253, 1393};

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f61473a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f61474b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f61475c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f61476d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f61477e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f61478f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final int f61479g;

        private b(String str, int i10, int i11, int i12, int i13, int i14, int i15) {
            this.f61473a = str;
            this.f61474b = i10;
            this.f61476d = i11;
            this.f61475c = i12;
            this.f61477e = i13;
            this.f61478f = i14;
            this.f61479g = i15;
        }
    }

    private static int a(int i10, int i11, int i12) {
        return (i10 * i11) / (i12 * 32);
    }

    private static int b(int i10, int i11) {
        int i12 = i11 / 2;
        if (i10 < 0) {
            return -1;
        }
        int[] iArr = f61468b;
        if (i10 >= iArr.length || i11 < 0) {
            return -1;
        }
        int[] iArr2 = f61472f;
        if (i12 >= iArr2.length) {
            return -1;
        }
        int i13 = iArr[i10];
        if (i13 == 44100) {
            return (iArr2[i12] + (i11 % 2)) * 2;
        }
        int i14 = f61471e[i12];
        return i13 == 32000 ? i14 * 6 : i14 * 4;
    }

    public static int findTrueHdSyncframeOffset(ByteBuffer byteBuffer) {
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit() - 10;
        for (int i10 = iPosition; i10 <= iLimit; i10++) {
            if ((Util.getBigEndianInt(byteBuffer, i10 + 4) & (-2)) == -126718022) {
                return i10 - iPosition;
            }
        }
        return -1;
    }

    public static Format parseAc3AnnexFFormat(v vVar, String str, @Nullable String str2, @Nullable DrmInitData drmInitData) {
        u uVar = new u();
        uVar.reset(vVar);
        int i10 = f61468b[uVar.readBits(2)];
        uVar.skipBits(8);
        int i11 = f61470d[uVar.readBits(3)];
        if (uVar.readBits(1) != 0) {
            i11++;
        }
        int i12 = f61471e[uVar.readBits(5)] * 1000;
        uVar.byteAlign();
        vVar.setPosition(uVar.getBytePosition());
        return new Format.b().setId(str).setSampleMimeType("audio/ac3").setChannelCount(i11).setSampleRate(i10).setDrmInitData(drmInitData).setLanguage(str2).setAverageBitrate(i12).setPeakBitrate(i12).build();
    }

    public static int parseAc3SyncframeAudioSampleCount(ByteBuffer byteBuffer) {
        if (((byteBuffer.get(byteBuffer.position() + 5) & 248) >> 3) > 10) {
            return f61467a[((byteBuffer.get(byteBuffer.position() + 4) & 192) >> 6) != 3 ? (byteBuffer.get(byteBuffer.position() + 4) & 48) >> 4 : 3] * 256;
        }
        return 1536;
    }

    public static b parseAc3SyncframeInfo(u uVar) {
        int i10;
        int i11;
        String str;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int position = uVar.getPosition();
        uVar.skipBits(40);
        boolean z10 = uVar.readBits(5) > 10;
        uVar.setPosition(position);
        int i22 = -1;
        if (z10) {
            uVar.skipBits(16);
            int bits = uVar.readBits(2);
            if (bits == 0) {
                i22 = 0;
            } else if (bits == 1) {
                i22 = 1;
            } else if (bits == 2) {
                i22 = 2;
            }
            uVar.skipBits(3);
            int bits2 = (uVar.readBits(11) + 1) * 2;
            int bits3 = uVar.readBits(2);
            if (bits3 == 3) {
                i17 = f61469c[uVar.readBits(2)];
                i16 = 3;
                i18 = 6;
            } else {
                int bits4 = uVar.readBits(2);
                int i23 = f61467a[bits4];
                i16 = bits4;
                i17 = f61468b[bits3];
                i18 = i23;
            }
            int i24 = i18 * 256;
            int iA = a(bits2, i17, i18);
            int bits5 = uVar.readBits(3);
            boolean bit = uVar.readBit();
            i10 = f61470d[bits5] + (bit ? 1 : 0);
            uVar.skipBits(10);
            if (uVar.readBit()) {
                uVar.skipBits(8);
            }
            if (bits5 == 0) {
                uVar.skipBits(5);
                if (uVar.readBit()) {
                    uVar.skipBits(8);
                }
            }
            if (i22 == 1 && uVar.readBit()) {
                uVar.skipBits(16);
            }
            if (uVar.readBit()) {
                if (bits5 > 2) {
                    uVar.skipBits(2);
                }
                if ((bits5 & 1) == 0 || bits5 <= 2) {
                    i20 = 6;
                } else {
                    i20 = 6;
                    uVar.skipBits(6);
                }
                if ((bits5 & 4) != 0) {
                    uVar.skipBits(i20);
                }
                if (bit && uVar.readBit()) {
                    uVar.skipBits(5);
                }
                if (i22 == 0) {
                    if (uVar.readBit()) {
                        i21 = 6;
                        uVar.skipBits(6);
                    } else {
                        i21 = 6;
                    }
                    if (bits5 == 0 && uVar.readBit()) {
                        uVar.skipBits(i21);
                    }
                    if (uVar.readBit()) {
                        uVar.skipBits(i21);
                    }
                    int bits6 = uVar.readBits(2);
                    if (bits6 == 1) {
                        uVar.skipBits(5);
                    } else if (bits6 == 2) {
                        uVar.skipBits(12);
                    } else if (bits6 == 3) {
                        int bits7 = uVar.readBits(5);
                        if (uVar.readBit()) {
                            uVar.skipBits(5);
                            if (uVar.readBit()) {
                                uVar.skipBits(4);
                            }
                            if (uVar.readBit()) {
                                uVar.skipBits(4);
                            }
                            if (uVar.readBit()) {
                                uVar.skipBits(4);
                            }
                            if (uVar.readBit()) {
                                uVar.skipBits(4);
                            }
                            if (uVar.readBit()) {
                                uVar.skipBits(4);
                            }
                            if (uVar.readBit()) {
                                uVar.skipBits(4);
                            }
                            if (uVar.readBit()) {
                                uVar.skipBits(4);
                            }
                            if (uVar.readBit()) {
                                if (uVar.readBit()) {
                                    uVar.skipBits(4);
                                }
                                if (uVar.readBit()) {
                                    uVar.skipBits(4);
                                }
                            }
                        }
                        if (uVar.readBit()) {
                            uVar.skipBits(5);
                            if (uVar.readBit()) {
                                uVar.skipBits(7);
                                if (uVar.readBit()) {
                                    uVar.skipBits(8);
                                }
                            }
                        }
                        uVar.skipBits((bits7 + 2) * 8);
                        uVar.byteAlign();
                    }
                    if (bits5 < 2) {
                        if (uVar.readBit()) {
                            uVar.skipBits(14);
                        }
                        if (bits5 == 0 && uVar.readBit()) {
                            uVar.skipBits(14);
                        }
                    }
                    if (uVar.readBit()) {
                        if (i16 == 0) {
                            uVar.skipBits(5);
                        } else {
                            for (int i25 = 0; i25 < i18; i25++) {
                                if (uVar.readBit()) {
                                    uVar.skipBits(5);
                                }
                            }
                        }
                    }
                }
            }
            if (uVar.readBit()) {
                uVar.skipBits(5);
                if (bits5 == 2) {
                    uVar.skipBits(4);
                }
                if (bits5 >= 6) {
                    uVar.skipBits(2);
                }
                if (uVar.readBit()) {
                    uVar.skipBits(8);
                }
                if (bits5 == 0 && uVar.readBit()) {
                    uVar.skipBits(8);
                }
                if (bits3 < 3) {
                    uVar.skipBit();
                }
            }
            if (i22 == 0 && i16 != 3) {
                uVar.skipBit();
            }
            if (i22 == 2 && (i16 == 3 || uVar.readBit())) {
                i19 = 6;
                uVar.skipBits(6);
            } else {
                i19 = 6;
            }
            str = (uVar.readBit() && uVar.readBits(i19) == 1 && uVar.readBits(8) == 1) ? "audio/eac3-joc" : "audio/eac3";
            i11 = i22;
            i12 = i24;
            i14 = bits2;
            i15 = i17;
            i13 = iA;
        } else {
            uVar.skipBits(32);
            int bits8 = uVar.readBits(2);
            String str2 = bits8 == 3 ? null : "audio/ac3";
            int bits9 = uVar.readBits(6);
            int i26 = f61471e[bits9 / 2] * 1000;
            int iB = b(bits8, bits9);
            uVar.skipBits(8);
            int bits10 = uVar.readBits(3);
            if ((bits10 & 1) != 0 && bits10 != 1) {
                uVar.skipBits(2);
            }
            if ((bits10 & 4) != 0) {
                uVar.skipBits(2);
            }
            if (bits10 == 2) {
                uVar.skipBits(2);
            }
            int[] iArr = f61468b;
            int i27 = bits8 < iArr.length ? iArr[bits8] : -1;
            i10 = f61470d[bits10] + (uVar.readBit() ? 1 : 0);
            i11 = -1;
            str = str2;
            i12 = 1536;
            i13 = i26;
            i14 = iB;
            i15 = i27;
        }
        return new b(str, i11, i10, i15, i14, i12, i13);
    }

    public static int parseAc3SyncframeSize(byte[] bArr) {
        if (bArr.length < 6) {
            return -1;
        }
        if (((bArr[5] & 248) >> 3) > 10) {
            return (((bArr[3] & 255) | ((bArr[2] & 7) << 8)) + 1) * 2;
        }
        byte b10 = bArr[4];
        return b((b10 & 192) >> 6, b10 & Utf8.REPLACEMENT_BYTE);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0062  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static io.bidmachine.media3.common.Format parseEAc3AnnexFFormat(io.bidmachine.media3.common.util.v r7, java.lang.String r8, @androidx.annotation.Nullable java.lang.String r9, @androidx.annotation.Nullable io.bidmachine.media3.common.DrmInitData r10) {
        /*
            io.bidmachine.media3.common.util.u r0 = new io.bidmachine.media3.common.util.u
            r0.<init>()
            r0.reset(r7)
            r1 = 13
            int r1 = r0.readBits(r1)
            int r1 = r1 * 1000
            r2 = 3
            r0.skipBits(r2)
            r3 = 2
            int r3 = r0.readBits(r3)
            int[] r4 = io.bidmachine.media3.extractor.Ac3Util.f61468b
            r3 = r4[r3]
            r4 = 10
            r0.skipBits(r4)
            int[] r4 = io.bidmachine.media3.extractor.Ac3Util.f61470d
            int r5 = r0.readBits(r2)
            r4 = r4[r5]
            r5 = 1
            int r6 = r0.readBits(r5)
            if (r6 == 0) goto L33
            int r4 = r4 + 1
        L33:
            r0.skipBits(r2)
            r2 = 4
            int r2 = r0.readBits(r2)
            r0.skipBits(r5)
            if (r2 <= 0) goto L4f
            r2 = 6
            r0.skipBits(r2)
            int r2 = r0.readBits(r5)
            if (r2 == 0) goto L4c
            int r4 = r4 + 2
        L4c:
            r0.skipBits(r5)
        L4f:
            int r2 = r0.bitsLeft()
            r6 = 7
            if (r2 <= r6) goto L62
            r0.skipBits(r6)
            int r2 = r0.readBits(r5)
            if (r2 == 0) goto L62
            java.lang.String r2 = "audio/eac3-joc"
            goto L64
        L62:
            java.lang.String r2 = "audio/eac3"
        L64:
            r0.byteAlign()
            int r0 = r0.getBytePosition()
            r7.setPosition(r0)
            io.bidmachine.media3.common.Format$b r7 = new io.bidmachine.media3.common.Format$b
            r7.<init>()
            io.bidmachine.media3.common.Format$b r7 = r7.setId(r8)
            io.bidmachine.media3.common.Format$b r7 = r7.setSampleMimeType(r2)
            io.bidmachine.media3.common.Format$b r7 = r7.setChannelCount(r4)
            io.bidmachine.media3.common.Format$b r7 = r7.setSampleRate(r3)
            io.bidmachine.media3.common.Format$b r7 = r7.setDrmInitData(r10)
            io.bidmachine.media3.common.Format$b r7 = r7.setLanguage(r9)
            io.bidmachine.media3.common.Format$b r7 = r7.setPeakBitrate(r1)
            io.bidmachine.media3.common.Format r7 = r7.build()
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: io.bidmachine.media3.extractor.Ac3Util.parseEAc3AnnexFFormat(io.bidmachine.media3.common.util.v, java.lang.String, java.lang.String, io.bidmachine.media3.common.DrmInitData):io.bidmachine.media3.common.Format");
    }

    public static int parseTrueHdSyncframeAudioSampleCount(byte[] bArr) {
        if (bArr[4] == -8 && bArr[5] == 114 && bArr[6] == 111) {
            byte b10 = bArr[7];
            if ((b10 & 254) == 186) {
                return 40 << ((bArr[(b10 & 255) == 187 ? '\t' : '\b'] >> 4) & 7);
            }
        }
        return 0;
    }

    public static int parseTrueHdSyncframeAudioSampleCount(ByteBuffer byteBuffer, int i10) {
        return 40 << ((byteBuffer.get((byteBuffer.position() + i10) + ((byteBuffer.get((byteBuffer.position() + i10) + 7) & 255) == 187 ? 9 : 8)) >> 4) & 7);
    }
}
