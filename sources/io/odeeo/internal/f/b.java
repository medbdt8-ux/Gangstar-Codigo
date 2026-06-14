package io.odeeo.internal.f;

import androidx.annotation.Nullable;
import androidx.media3.exoplayer.RendererCapabilities;
import androidx.media3.extractor.AacUtil;
import androidx.media3.extractor.OpusUtil;
import com.applovin.shadow.okio.Utf8;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.vungle.ads.internal.protos.Sdk;
import io.odeeo.internal.d.t;
import io.odeeo.internal.s0.g0;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes10.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int[] f71647a = {1, 2, 3, 6};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int[] f71648b = {OpusUtil.SAMPLE_RATE, 44100, 32000};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int[] f71649c = {24000, 22050, AacUtil.AAC_HE_V1_MAX_RATE_BYTES_PER_SECOND};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int[] f71650d = {2, 1, 2, 3, 3, 4, 4, 5};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int[] f71651e = {32, 40, 48, 56, 64, 80, 96, 112, 128, 160, 192, 224, 256, 320, RendererCapabilities.MODE_SUPPORT_MASK, 448, 512, 576, 640};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int[] f71652f = {69, 87, 104, Sdk.SDKError.Reason.TPAT_ERROR_VALUE, 139, 174, 208, 243, 278, 348, TTAdConstant.DOWNLOAD_URL_AND_PACKAGE_NAME, 487, 557, 696, 835, 975, 1114, 1253, 1393};

    /* JADX INFO: renamed from: io.odeeo.internal.f.b$b, reason: collision with other inner class name */
    public static final class C0957b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @Nullable
        public final String f71653a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f71654b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f71655c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f71656d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f71657e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f71658f;

        public C0957b(@Nullable String str, int i10, int i11, int i12, int i13, int i14) {
            this.f71653a = str;
            this.f71654b = i10;
            this.f71656d = i11;
            this.f71655c = i12;
            this.f71657e = i13;
            this.f71658f = i14;
        }
    }

    public static int a(int i10, int i11) {
        int i12 = i11 / 2;
        if (i10 < 0) {
            return -1;
        }
        int[] iArr = f71648b;
        if (i10 >= iArr.length || i11 < 0) {
            return -1;
        }
        int[] iArr2 = f71652f;
        if (i12 >= iArr2.length) {
            return -1;
        }
        int i13 = iArr[i10];
        if (i13 == 44100) {
            return (iArr2[i12] + (i11 % 2)) * 2;
        }
        int i14 = f71651e[i12];
        return i13 == 32000 ? i14 * 6 : i14 * 4;
    }

    public static int findTrueHdSyncframeOffset(ByteBuffer byteBuffer) {
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit() - 10;
        for (int i10 = iPosition; i10 <= iLimit; i10++) {
            if ((g0.getBigEndianInt(byteBuffer, i10 + 4) & (-2)) == -126718022) {
                return i10 - iPosition;
            }
        }
        return -1;
    }

    public static io.odeeo.internal.d.t parseAc3AnnexFFormat(io.odeeo.internal.s0.x xVar, String str, String str2, @Nullable io.odeeo.internal.h.e eVar) {
        int i10 = f71648b[(xVar.readUnsignedByte() & 192) >> 6];
        int unsignedByte = xVar.readUnsignedByte();
        int i11 = f71650d[(unsignedByte & 56) >> 3];
        if ((unsignedByte & 4) != 0) {
            i11++;
        }
        return new t.b().setId(str).setSampleMimeType("audio/ac3").setChannelCount(i11).setSampleRate(i10).setDrmInitData(eVar).setLanguage(str2).build();
    }

    public static int parseAc3SyncframeAudioSampleCount(ByteBuffer byteBuffer) {
        if (((byteBuffer.get(byteBuffer.position() + 5) & 248) >> 3) > 10) {
            return f71647a[((byteBuffer.get(byteBuffer.position() + 4) & 192) >> 6) != 3 ? (byteBuffer.get(byteBuffer.position() + 4) & 48) >> 4 : 3] * 256;
        }
        return 1536;
    }

    public static C0957b parseAc3SyncframeInfo(io.odeeo.internal.s0.w wVar) {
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
        int position = wVar.getPosition();
        wVar.skipBits(40);
        boolean z10 = wVar.readBits(5) > 10;
        wVar.setPosition(position);
        int i18 = -1;
        if (z10) {
            wVar.skipBits(16);
            int bits2 = wVar.readBits(2);
            if (bits2 == 0) {
                i18 = 0;
            } else if (bits2 == 1) {
                i18 = 1;
            } else if (bits2 == 2) {
                i18 = 2;
            }
            wVar.skipBits(3);
            iA = (wVar.readBits(11) + 1) * 2;
            int bits3 = wVar.readBits(2);
            if (bits3 == 3) {
                i10 = f71649c[wVar.readBits(2)];
                i14 = 6;
                bits = 3;
            } else {
                bits = wVar.readBits(2);
                i14 = f71647a[bits];
                i10 = f71648b[bits3];
            }
            i12 = i14 * 256;
            int bits4 = wVar.readBits(3);
            boolean bit = wVar.readBit();
            i11 = f71650d[bits4] + (bit ? 1 : 0);
            wVar.skipBits(10);
            if (wVar.readBit()) {
                wVar.skipBits(8);
            }
            if (bits4 == 0) {
                wVar.skipBits(5);
                if (wVar.readBit()) {
                    wVar.skipBits(8);
                }
            }
            if (i18 == 1 && wVar.readBit()) {
                wVar.skipBits(16);
            }
            if (wVar.readBit()) {
                if (bits4 > 2) {
                    wVar.skipBits(2);
                }
                if ((bits4 & 1) == 0 || bits4 <= 2) {
                    i16 = 6;
                } else {
                    i16 = 6;
                    wVar.skipBits(6);
                }
                if ((bits4 & 4) != 0) {
                    wVar.skipBits(i16);
                }
                if (bit && wVar.readBit()) {
                    wVar.skipBits(5);
                }
                if (i18 == 0) {
                    if (wVar.readBit()) {
                        i17 = 6;
                        wVar.skipBits(6);
                    } else {
                        i17 = 6;
                    }
                    if (bits4 == 0 && wVar.readBit()) {
                        wVar.skipBits(i17);
                    }
                    if (wVar.readBit()) {
                        wVar.skipBits(i17);
                    }
                    int bits5 = wVar.readBits(2);
                    if (bits5 == 1) {
                        wVar.skipBits(5);
                    } else if (bits5 == 2) {
                        wVar.skipBits(12);
                    } else if (bits5 == 3) {
                        int bits6 = wVar.readBits(5);
                        if (wVar.readBit()) {
                            wVar.skipBits(5);
                            if (wVar.readBit()) {
                                wVar.skipBits(4);
                            }
                            if (wVar.readBit()) {
                                wVar.skipBits(4);
                            }
                            if (wVar.readBit()) {
                                wVar.skipBits(4);
                            }
                            if (wVar.readBit()) {
                                wVar.skipBits(4);
                            }
                            if (wVar.readBit()) {
                                wVar.skipBits(4);
                            }
                            if (wVar.readBit()) {
                                wVar.skipBits(4);
                            }
                            if (wVar.readBit()) {
                                wVar.skipBits(4);
                            }
                            if (wVar.readBit()) {
                                if (wVar.readBit()) {
                                    wVar.skipBits(4);
                                }
                                if (wVar.readBit()) {
                                    wVar.skipBits(4);
                                }
                            }
                        }
                        if (wVar.readBit()) {
                            wVar.skipBits(5);
                            if (wVar.readBit()) {
                                wVar.skipBits(7);
                                if (wVar.readBit()) {
                                    wVar.skipBits(8);
                                }
                            }
                        }
                        wVar.skipBits((bits6 + 2) * 8);
                        wVar.byteAlign();
                    }
                    if (bits4 < 2) {
                        if (wVar.readBit()) {
                            wVar.skipBits(14);
                        }
                        if (bits4 == 0 && wVar.readBit()) {
                            wVar.skipBits(14);
                        }
                    }
                    if (wVar.readBit()) {
                        if (bits == 0) {
                            wVar.skipBits(5);
                        } else {
                            for (int i19 = 0; i19 < i14; i19++) {
                                if (wVar.readBit()) {
                                    wVar.skipBits(5);
                                }
                            }
                        }
                    }
                }
            }
            if (wVar.readBit()) {
                wVar.skipBits(5);
                if (bits4 == 2) {
                    wVar.skipBits(4);
                }
                if (bits4 >= 6) {
                    wVar.skipBits(2);
                }
                if (wVar.readBit()) {
                    wVar.skipBits(8);
                }
                if (bits4 == 0 && wVar.readBit()) {
                    wVar.skipBits(8);
                }
                if (bits3 < 3) {
                    wVar.skipBit();
                }
            }
            if (i18 == 0 && bits != 3) {
                wVar.skipBit();
            }
            if (i18 == 2 && (bits == 3 || wVar.readBit())) {
                i15 = 6;
                wVar.skipBits(6);
            } else {
                i15 = 6;
            }
            str = (wVar.readBit() && wVar.readBits(i15) == 1 && wVar.readBits(8) == 1) ? "audio/eac3-joc" : "audio/eac3";
            i13 = i18;
        } else {
            wVar.skipBits(32);
            int bits7 = wVar.readBits(2);
            String str2 = bits7 == 3 ? null : "audio/ac3";
            iA = a(bits7, wVar.readBits(6));
            wVar.skipBits(8);
            int bits8 = wVar.readBits(3);
            if ((bits8 & 1) != 0 && bits8 != 1) {
                wVar.skipBits(2);
            }
            if ((bits8 & 4) != 0) {
                wVar.skipBits(2);
            }
            if (bits8 == 2) {
                wVar.skipBits(2);
            }
            int[] iArr = f71648b;
            i10 = bits7 < iArr.length ? iArr[bits7] : -1;
            i11 = f71650d[bits8] + (wVar.readBit() ? 1 : 0);
            i12 = 1536;
            i13 = -1;
            str = str2;
        }
        return new C0957b(str, i13, i11, i10, iA, i12);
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

    public static io.odeeo.internal.d.t parseEAc3AnnexFFormat(io.odeeo.internal.s0.x xVar, String str, String str2, @Nullable io.odeeo.internal.h.e eVar) {
        xVar.skipBytes(2);
        int i10 = f71648b[(xVar.readUnsignedByte() & 192) >> 6];
        int unsignedByte = xVar.readUnsignedByte();
        int i11 = f71650d[(unsignedByte & 14) >> 1];
        if ((unsignedByte & 1) != 0) {
            i11++;
        }
        if (((xVar.readUnsignedByte() & 30) >> 1) > 0 && (2 & xVar.readUnsignedByte()) != 0) {
            i11 += 2;
        }
        return new t.b().setId(str).setSampleMimeType((xVar.bytesLeft() <= 0 || (xVar.readUnsignedByte() & 1) == 0) ? "audio/eac3" : "audio/eac3-joc").setChannelCount(i11).setSampleRate(i10).setDrmInitData(eVar).setLanguage(str2).build();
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
