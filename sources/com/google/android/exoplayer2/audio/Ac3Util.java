package com.google.android.exoplayer2.audio;

import androidx.annotation.Nullable;
import androidx.media3.exoplayer.RendererCapabilities;
import com.applovin.shadow.okio.Utf8;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.util.Util;
import com.vungle.ads.internal.protos.Sdk;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes5.dex */
public final class Ac3Util {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int[] f21407a = {1, 2, 3, 6};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int[] f21408b = {androidx.media3.extractor.OpusUtil.SAMPLE_RATE, 44100, 32000};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int[] f21409c = {24000, 22050, androidx.media3.extractor.AacUtil.AAC_HE_V1_MAX_RATE_BYTES_PER_SECOND};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int[] f21410d = {2, 1, 2, 3, 3, 4, 4, 5};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int[] f21411e = {32, 40, 48, 56, 64, 80, 96, 112, 128, 160, 192, 224, 256, 320, RendererCapabilities.MODE_SUPPORT_MASK, 448, 512, 576, 640};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int[] f21412f = {69, 87, 104, Sdk.SDKError.Reason.TPAT_ERROR_VALUE, 139, 174, 208, 243, 278, 348, TTAdConstant.DOWNLOAD_URL_AND_PACKAGE_NAME, 487, 557, 696, 835, 975, 1114, 1253, 1393};

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f21413a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f21414b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f21415c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f21416d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f21417e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f21418f;

        private b(String str, int i10, int i11, int i12, int i13, int i14) {
            this.f21413a = str;
            this.f21414b = i10;
            this.f21416d = i11;
            this.f21415c = i12;
            this.f21417e = i13;
            this.f21418f = i14;
        }
    }

    private static int a(int i10, int i11) {
        int i12 = i11 / 2;
        if (i10 < 0) {
            return -1;
        }
        int[] iArr = f21408b;
        if (i10 >= iArr.length || i11 < 0) {
            return -1;
        }
        int[] iArr2 = f21412f;
        if (i12 >= iArr2.length) {
            return -1;
        }
        int i13 = iArr[i10];
        if (i13 == 44100) {
            return (iArr2[i12] + (i11 % 2)) * 2;
        }
        int i14 = f21411e[i12];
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

    public static Format parseAc3AnnexFFormat(com.google.android.exoplayer2.util.q qVar, String str, String str2, @Nullable DrmInitData drmInitData) {
        int i10 = f21408b[(qVar.readUnsignedByte() & 192) >> 6];
        int unsignedByte = qVar.readUnsignedByte();
        int i11 = f21410d[(unsignedByte & 56) >> 3];
        if ((unsignedByte & 4) != 0) {
            i11++;
        }
        return new Format.b().setId(str).setSampleMimeType("audio/ac3").setChannelCount(i11).setSampleRate(i10).setDrmInitData(drmInitData).setLanguage(str2).build();
    }

    public static int parseAc3SyncframeAudioSampleCount(ByteBuffer byteBuffer) {
        if (((byteBuffer.get(byteBuffer.position() + 5) & 248) >> 3) > 10) {
            return f21407a[((byteBuffer.get(byteBuffer.position() + 4) & 192) >> 6) != 3 ? (byteBuffer.get(byteBuffer.position() + 4) & 48) >> 4 : 3] * 256;
        }
        return 1536;
    }

    public static b parseAc3SyncframeInfo(com.google.android.exoplayer2.util.p pVar) {
        int iA;
        int i10;
        int i11;
        int i12;
        int i13;
        String str;
        int bits;
        int i14;
        int i15;
        int i16;
        int i17;
        int position = pVar.getPosition();
        pVar.skipBits(40);
        boolean z10 = pVar.readBits(5) > 10;
        pVar.setPosition(position);
        int i18 = -1;
        if (z10) {
            pVar.skipBits(16);
            int bits2 = pVar.readBits(2);
            if (bits2 == 0) {
                i18 = 0;
            } else if (bits2 == 1) {
                i18 = 1;
            } else if (bits2 == 2) {
                i18 = 2;
            }
            pVar.skipBits(3);
            iA = (pVar.readBits(11) + 1) * 2;
            int bits3 = pVar.readBits(2);
            if (bits3 == 3) {
                i10 = f21409c[pVar.readBits(2)];
                i14 = 6;
                bits = 3;
            } else {
                bits = pVar.readBits(2);
                i14 = f21407a[bits];
                i10 = f21408b[bits3];
            }
            i12 = i14 * 256;
            int bits4 = pVar.readBits(3);
            boolean bit = pVar.readBit();
            i11 = f21410d[bits4] + (bit ? 1 : 0);
            pVar.skipBits(10);
            if (pVar.readBit()) {
                pVar.skipBits(8);
            }
            if (bits4 == 0) {
                pVar.skipBits(5);
                if (pVar.readBit()) {
                    pVar.skipBits(8);
                }
            }
            if (i18 == 1 && pVar.readBit()) {
                pVar.skipBits(16);
            }
            if (pVar.readBit()) {
                if (bits4 > 2) {
                    pVar.skipBits(2);
                }
                if ((bits4 & 1) == 0 || bits4 <= 2) {
                    i16 = 6;
                } else {
                    i16 = 6;
                    pVar.skipBits(6);
                }
                if ((bits4 & 4) != 0) {
                    pVar.skipBits(i16);
                }
                if (bit && pVar.readBit()) {
                    pVar.skipBits(5);
                }
                if (i18 == 0) {
                    if (pVar.readBit()) {
                        i17 = 6;
                        pVar.skipBits(6);
                    } else {
                        i17 = 6;
                    }
                    if (bits4 == 0 && pVar.readBit()) {
                        pVar.skipBits(i17);
                    }
                    if (pVar.readBit()) {
                        pVar.skipBits(i17);
                    }
                    int bits5 = pVar.readBits(2);
                    if (bits5 == 1) {
                        pVar.skipBits(5);
                    } else if (bits5 == 2) {
                        pVar.skipBits(12);
                    } else if (bits5 == 3) {
                        int bits6 = pVar.readBits(5);
                        if (pVar.readBit()) {
                            pVar.skipBits(5);
                            if (pVar.readBit()) {
                                pVar.skipBits(4);
                            }
                            if (pVar.readBit()) {
                                pVar.skipBits(4);
                            }
                            if (pVar.readBit()) {
                                pVar.skipBits(4);
                            }
                            if (pVar.readBit()) {
                                pVar.skipBits(4);
                            }
                            if (pVar.readBit()) {
                                pVar.skipBits(4);
                            }
                            if (pVar.readBit()) {
                                pVar.skipBits(4);
                            }
                            if (pVar.readBit()) {
                                pVar.skipBits(4);
                            }
                            if (pVar.readBit()) {
                                if (pVar.readBit()) {
                                    pVar.skipBits(4);
                                }
                                if (pVar.readBit()) {
                                    pVar.skipBits(4);
                                }
                            }
                        }
                        if (pVar.readBit()) {
                            pVar.skipBits(5);
                            if (pVar.readBit()) {
                                pVar.skipBits(7);
                                if (pVar.readBit()) {
                                    pVar.skipBits(8);
                                }
                            }
                        }
                        pVar.skipBits((bits6 + 2) * 8);
                        pVar.byteAlign();
                    }
                    if (bits4 < 2) {
                        if (pVar.readBit()) {
                            pVar.skipBits(14);
                        }
                        if (bits4 == 0 && pVar.readBit()) {
                            pVar.skipBits(14);
                        }
                    }
                    if (pVar.readBit()) {
                        if (bits == 0) {
                            pVar.skipBits(5);
                        } else {
                            for (int i19 = 0; i19 < i14; i19++) {
                                if (pVar.readBit()) {
                                    pVar.skipBits(5);
                                }
                            }
                        }
                    }
                }
            }
            if (pVar.readBit()) {
                pVar.skipBits(5);
                if (bits4 == 2) {
                    pVar.skipBits(4);
                }
                if (bits4 >= 6) {
                    pVar.skipBits(2);
                }
                if (pVar.readBit()) {
                    pVar.skipBits(8);
                }
                if (bits4 == 0 && pVar.readBit()) {
                    pVar.skipBits(8);
                }
                if (bits3 < 3) {
                    pVar.skipBit();
                }
            }
            if (i18 == 0 && bits != 3) {
                pVar.skipBit();
            }
            if (i18 == 2 && (bits == 3 || pVar.readBit())) {
                i15 = 6;
                pVar.skipBits(6);
            } else {
                i15 = 6;
            }
            str = (pVar.readBit() && pVar.readBits(i15) == 1 && pVar.readBits(8) == 1) ? "audio/eac3-joc" : "audio/eac3";
            i13 = i18;
        } else {
            pVar.skipBits(32);
            int bits7 = pVar.readBits(2);
            String str2 = bits7 == 3 ? null : "audio/ac3";
            iA = a(bits7, pVar.readBits(6));
            pVar.skipBits(8);
            int bits8 = pVar.readBits(3);
            if ((bits8 & 1) != 0 && bits8 != 1) {
                pVar.skipBits(2);
            }
            if ((bits8 & 4) != 0) {
                pVar.skipBits(2);
            }
            if (bits8 == 2) {
                pVar.skipBits(2);
            }
            int[] iArr = f21408b;
            i10 = bits7 < iArr.length ? iArr[bits7] : -1;
            i11 = f21410d[bits8] + (pVar.readBit() ? 1 : 0);
            i12 = 1536;
            i13 = -1;
            str = str2;
        }
        return new b(str, i13, i11, i10, iA, i12);
    }

    public static int parseAc3SyncframeSize(byte[] bArr) {
        if (bArr.length < 6) {
            return -1;
        }
        if (((bArr[5] & 248) >> 3) > 10) {
            return (((bArr[3] & 255) | ((bArr[2] & 7) << 8)) + 1) * 2;
        }
        byte b10 = bArr[4];
        return a((b10 & 192) >> 6, b10 & Utf8.REPLACEMENT_BYTE);
    }

    public static Format parseEAc3AnnexFFormat(com.google.android.exoplayer2.util.q qVar, String str, String str2, @Nullable DrmInitData drmInitData) {
        qVar.skipBytes(2);
        int i10 = f21408b[(qVar.readUnsignedByte() & 192) >> 6];
        int unsignedByte = qVar.readUnsignedByte();
        int i11 = f21410d[(unsignedByte & 14) >> 1];
        if ((unsignedByte & 1) != 0) {
            i11++;
        }
        if (((qVar.readUnsignedByte() & 30) >> 1) > 0 && (2 & qVar.readUnsignedByte()) != 0) {
            i11 += 2;
        }
        return new Format.b().setId(str).setSampleMimeType((qVar.bytesLeft() <= 0 || (qVar.readUnsignedByte() & 1) == 0) ? "audio/eac3" : "audio/eac3-joc").setChannelCount(i11).setSampleRate(i10).setDrmInitData(drmInitData).setLanguage(str2).build();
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
