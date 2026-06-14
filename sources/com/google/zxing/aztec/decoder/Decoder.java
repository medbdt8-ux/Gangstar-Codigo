package com.google.zxing.aztec.decoder;

import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdHeadersFactory;
import androidx.webkit.ProxyConfig;
import com.facebook.internal.security.CertificateUtil;
import com.fyber.inneractive.sdk.external.InneractiveMediationDefs;
import com.google.android.gms.ads.RequestConfiguration;
import com.google.zxing.FormatException;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.common.reedsolomon.ReedSolomonException;
import com.ironsource.C3411b4;
import com.ironsource.Dc;
import com.kpadplayer.general.utils.ConstantDef;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.singular.sdk.internal.Constants;
import io.didomi.sdk.user.model.UserAuth;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import r3.b;
import s3.c;

/* JADX INFO: loaded from: classes7.dex */
public final class Decoder {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String[] f30447b = {"CTRL_PS", " ", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "B", "C", "D", ExifInterface.LONGITUDE_EAST, "F", RequestConfiguration.MAX_AD_CONTENT_RATING_G, "H", "I", "J", "K", "L", "M", "N", "O", "P", "Q", "R", ExifInterface.LATITUDE_SOUTH, "T", "U", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, ExifInterface.LONGITUDE_WEST, "X", "Y", "Z", "CTRL_LL", "CTRL_ML", "CTRL_DL", "CTRL_BS"};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String[] f30448c = {"CTRL_PS", " ", "a", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "c", "d", Constants.RequestBody.EXTRA_ATTRIBUTES_KEY, InneractiveMediationDefs.GENDER_FEMALE, "g", "h", "i", "j", "k", CmcdHeadersFactory.STREAM_TYPE_LIVE, "m", "n", "o", "p", CampaignEx.JSON_KEY_AD_Q, "r", "s", "t", Constants.RequestParamsKeys.IDENTIFIER_UNIQUE_ID_KEY, "v", "w", "x", "y", "z", "CTRL_US", "CTRL_ML", "CTRL_DL", "CTRL_BS"};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String[] f30449d = {"CTRL_PS", " ", "\u0001", "\u0002", "\u0003", "\u0004", "\u0005", "\u0006", "\u0007", "\b", "\t", "\n", "\u000b", "\f", "\r", "\u001b", "\u001c", "\u001d", "\u001e", "\u001f", "@", "\\", "^", "_", "`", "|", "~", "\u007f", "CTRL_LL", "CTRL_UL", "CTRL_PL", "CTRL_BS"};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String[] f30450e = {"FLG(n)", "\r", "\r\n", ". ", ", ", ": ", "!", "\"", UserAuth.SUFFIX_SEPARATOR, "$", "%", C3411b4.j.f36698c, "'", "(", ")", ProxyConfig.MATCH_ALL_SCHEMES, "+", ",", "-", ".", "/", CertificateUtil.DELIMITER, ";", "<", C3411b4.j.f36696b, ">", "?", C3411b4.j.f36700d, C3411b4.j.f36702e, "{", "}", "CTRL_UL"};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String[] f30451f = {"CTRL_PS", " ", "0", "1", "2", ExifInterface.GPS_MEASUREMENT_3D, ConstantDef.SDK_CONTENT_VERSION, CampaignEx.CLICKMODE_ON, "6", Dc.f34619e, "8", "9", ",", ".", "CTRL_UL", "CTRL_US"};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Charset f30452g = StandardCharsets.ISO_8859_1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private o3.a f30453a;

    private enum Table {
        UPPER,
        LOWER,
        MIXED,
        DIGIT,
        PUNCT,
        BINARY
    }

    static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final boolean[] f30461a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f30462b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f30463c;

        a(boolean[] zArr, int i10, int i11) {
            this.f30461a = zArr;
            this.f30462b = i10;
            this.f30463c = i11;
        }
    }

    static byte[] a(boolean[] zArr) {
        int length = (zArr.length + 7) / 8;
        byte[] bArr = new byte[length];
        for (int i10 = 0; i10 < length; i10++) {
            bArr[i10] = g(zArr, i10 * 8);
        }
        return bArr;
    }

    private a b(boolean[] zArr) throws FormatException {
        int i10;
        s3.a aVar;
        if (this.f30453a.getNbLayers() <= 2) {
            aVar = s3.a.f82397j;
            i10 = 6;
        } else {
            i10 = 8;
            if (this.f30453a.getNbLayers() <= 8) {
                aVar = s3.a.f82401n;
            } else if (this.f30453a.getNbLayers() <= 22) {
                aVar = s3.a.f82396i;
                i10 = 10;
            } else {
                aVar = s3.a.f82395h;
                i10 = 12;
            }
        }
        int nbDatablocks = this.f30453a.getNbDatablocks();
        int length = zArr.length / i10;
        if (length < nbDatablocks) {
            throw FormatException.getFormatInstance();
        }
        int length2 = zArr.length % i10;
        int[] iArr = new int[length];
        int i11 = 0;
        while (i11 < length) {
            iArr[i11] = h(zArr, length2, i10);
            i11++;
            length2 += i10;
        }
        try {
            c cVar = new c(aVar);
            int i12 = length - nbDatablocks;
            int iDecodeWithECCount = cVar.decodeWithECCount(iArr, i12);
            int i13 = 1 << i10;
            int i14 = i13 - 1;
            int i15 = 0;
            for (int i16 = 0; i16 < nbDatablocks; i16++) {
                int i17 = iArr[i16];
                if (i17 == 0 || i17 == i14) {
                    throw FormatException.getFormatInstance();
                }
                if (i17 == 1 || i17 == i13 - 2) {
                    i15++;
                }
            }
            boolean[] zArr2 = new boolean[(nbDatablocks * i10) - i15];
            int i18 = 0;
            for (int i19 = 0; i19 < nbDatablocks; i19++) {
                int i20 = iArr[i19];
                if (i20 == 1 || i20 == i13 - 2) {
                    Arrays.fill(zArr2, i18, (i18 + i10) - 1, i20 > 1);
                    i18 += i10 - 1;
                } else {
                    int i21 = i10 - 1;
                    while (i21 >= 0) {
                        int i22 = i18 + 1;
                        zArr2[i18] = (i20 & (1 << i21)) != 0;
                        i21--;
                        i18 = i22;
                    }
                }
            }
            return new a(zArr2, iDecodeWithECCount, (i12 * 100) / length);
        } catch (ReedSolomonException e10) {
            throw FormatException.getFormatInstance(e10);
        }
    }

    private boolean[] c(BitMatrix bitMatrix) {
        boolean zIsCompact = this.f30453a.isCompact();
        int nbLayers = this.f30453a.getNbLayers();
        int i10 = (zIsCompact ? 11 : 14) + (nbLayers * 4);
        int[] iArr = new int[i10];
        boolean[] zArr = new boolean[i(nbLayers, zIsCompact)];
        int i11 = 2;
        if (zIsCompact) {
            for (int i12 = 0; i12 < i10; i12++) {
                iArr[i12] = i12;
            }
        } else {
            int i13 = i10 / 2;
            int i14 = ((i10 + 1) + (((i13 - 1) / 15) * 2)) / 2;
            for (int i15 = 0; i15 < i13; i15++) {
                iArr[(i13 - i15) - 1] = (i14 - r12) - 1;
                iArr[i13 + i15] = (i15 / 15) + i15 + i14 + 1;
            }
        }
        int i16 = 0;
        int i17 = 0;
        while (i16 < nbLayers) {
            int i18 = ((nbLayers - i16) * 4) + (zIsCompact ? 9 : 12);
            int i19 = i16 * 2;
            int i20 = (i10 - 1) - i19;
            int i21 = 0;
            while (i21 < i18) {
                int i22 = i21 * 2;
                int i23 = 0;
                while (i23 < i11) {
                    int i24 = i19 + i23;
                    int i25 = i19 + i21;
                    zArr[i17 + i22 + i23] = bitMatrix.get(iArr[i24], iArr[i25]);
                    int i26 = iArr[i25];
                    int i27 = i20 - i23;
                    zArr[(i18 * 2) + i17 + i22 + i23] = bitMatrix.get(i26, iArr[i27]);
                    int i28 = i20 - i21;
                    zArr[(i18 * 4) + i17 + i22 + i23] = bitMatrix.get(iArr[i27], iArr[i28]);
                    zArr[(i18 * 6) + i17 + i22 + i23] = bitMatrix.get(iArr[i28], iArr[i24]);
                    i23++;
                    nbLayers = nbLayers;
                    zIsCompact = zIsCompact;
                    i11 = 2;
                }
                i21++;
                i11 = 2;
            }
            i17 += i18 * 8;
            i16++;
            i11 = 2;
        }
        return zArr;
    }

    private static String d(Table table, int i10) {
        int iOrdinal = table.ordinal();
        if (iOrdinal == 0) {
            return f30447b[i10];
        }
        if (iOrdinal == 1) {
            return f30448c[i10];
        }
        if (iOrdinal == 2) {
            return f30449d[i10];
        }
        if (iOrdinal == 3) {
            return f30451f[i10];
        }
        if (iOrdinal == 4) {
            return f30450e[i10];
        }
        throw new IllegalStateException("Bad table");
    }

    /* JADX WARN: Code restructure failed: missing block: B:52:0x00b7, code lost:
    
        throw com.google.zxing.FormatException.getFormatInstance();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static java.lang.String e(boolean[] r14) throws com.google.zxing.FormatException {
        /*
            Method dump skipped, instruction units count: 285
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.aztec.decoder.Decoder.e(boolean[]):java.lang.String");
    }

    private static Table f(char c10) {
        return c10 != 'B' ? c10 != 'D' ? c10 != 'P' ? c10 != 'L' ? c10 != 'M' ? Table.UPPER : Table.MIXED : Table.LOWER : Table.PUNCT : Table.DIGIT : Table.BINARY;
    }

    private static byte g(boolean[] zArr, int i10) {
        int length = zArr.length - i10;
        return (byte) (length >= 8 ? h(zArr, i10, 8) : h(zArr, i10, length) << (8 - length));
    }

    private static int h(boolean[] zArr, int i10, int i11) {
        int i12 = 0;
        for (int i13 = i10; i13 < i10 + i11; i13++) {
            i12 <<= 1;
            if (zArr[i13]) {
                i12 |= 1;
            }
        }
        return i12;
    }

    public static String highLevelDecode(boolean[] zArr) throws FormatException {
        return e(zArr);
    }

    private static int i(int i10, boolean z10) {
        return ((z10 ? 88 : 112) + (i10 * 16)) * i10;
    }

    public b decode(o3.a aVar) throws FormatException {
        this.f30453a = aVar;
        a aVarB = b(c(aVar.getBits()));
        b bVar = new b(a(aVarB.f30461a), e(aVarB.f30461a), null, String.format("%d%%", Integer.valueOf(aVarB.f30463c)));
        bVar.setNumBits(aVarB.f30461a.length);
        bVar.setErrorsCorrected(Integer.valueOf(aVarB.f30462b));
        return bVar;
    }
}
