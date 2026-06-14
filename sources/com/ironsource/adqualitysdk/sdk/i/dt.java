package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.ImageFormat;
import android.media.AudioTrack;
import android.os.Process;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.vungle.ads.internal.protos.Sdk;
import io.bidmachine.protobuf.ErrorReason;
import java.io.UnsupportedEncodingException;
import java.util.Arrays;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes7.dex */
public final class dt {

    /* JADX INFO: renamed from: ﭖ, reason: contains not printable characters */
    private static char[] f1848 = null;

    /* JADX INFO: renamed from: ﭴ, reason: contains not printable characters */
    private static int f1849 = 1;

    /* JADX INFO: renamed from: ﭸ, reason: contains not printable characters */
    private static int f1850;

    /* JADX INFO: renamed from: ﮌ, reason: contains not printable characters */
    private static long f1851;

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    private static final Pattern f1852;

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    private static final List<String> f1853;

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    private static final Pattern f1854;

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    private static final Pattern f1855;

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    private static char[] f1856;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static final Pattern f1857;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static final Pattern f1858;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static final Pattern f1859;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static final Pattern f1860;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static final Pattern f1861;

    static {
        m6691();
        f1857 = Pattern.compile(m6693((TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 35, (char) (64734 - View.MeasureSpec.getMode(0)), 24 - ImageFormat.getBitsPerPixel(0)).intern());
        f1859 = Pattern.compile(m6692(new int[]{53, 16, 29, 4}, "\u0000\u0001\u0000\u0000\u0000\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0000\u0000\u0000\u0000", true).intern());
        f1860 = Pattern.compile(m6693(59 - Process.getGidForName(""), (char) View.getDefaultSize(0, 0), 15 - ExpandableListView.getPackedPositionChild(0L)).intern());
        f1858 = Pattern.compile(m6692(new int[]{69, 15, 0, 0}, "\u0001\u0000\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0000\u0000\u0001\u0001\u0001", true).intern());
        f1861 = Pattern.compile(m6692(new int[]{84, 7, 63, 0}, "\u0001\u0001\u0001\u0001\u0000\u0000\u0000", false).intern());
        f1852 = Pattern.compile(m6692(new int[]{91, 33, ErrorReason.ERROR_REASON_WAS_EXPIRED_VALUE, 0}, "\u0000\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0000\u0000\u0000\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0000\u0000\u0001", true).intern());
        f1854 = Pattern.compile(m6692(new int[]{124, 3, 5, 0}, "\u0001\u0000\u0000", false).intern());
        f1855 = Pattern.compile(m6692(new int[]{127, 5, 49, 0}, "\u0001\u0000\u0000\u0000\u0000", true).intern());
        f1853 = Arrays.asList(m6693('|' - AndroidCharacter.getMirror('0'), (char) ((AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) - 1), 2 - TextUtils.indexOf("", "", 0, 0)).intern(), m6692(new int[]{Sdk.SDKError.Reason.OMSDK_DOWNLOAD_JS_ERROR_VALUE, 4, 0, 1}, "\u0001\u0000\u0001\u0001", false).intern(), m6693(TextUtils.getOffsetAfter("", 0) + 78, (char) (ViewConfiguration.getFadingEdgeLength() >> 16), ExpandableListView.getPackedPositionType(0L) + 4).intern(), m6692(new int[]{Sdk.SDKError.Reason.PRIVACY_URL_ERROR_VALUE, 6, 144, 2}, null, true).intern(), m6692(new int[]{142, 5, 0, 5}, "\u0001\u0000\u0001\u0001\u0001", false).intern(), m6692(new int[]{147, 3, 56, 3}, "\u0000\u0000\u0001", false).intern(), m6692(new int[]{150, 5, 0, 0}, "\u0001\u0000\u0001\u0001\u0001", false).intern());
        f1849 = (f1850 + 99) % 128;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    static void m6691() {
        f1856 = new char[]{30, 'F', 147, 'x', 'e', 128, 150, '7', 'n', 'l', 'n', 'n', 'n', 'q', 'o', 'H', 'J', 'j', '@', 'C', 'j', 'k', 'm', 's', 's', 'I', 'C', 'j', 'k', 'n', 'r', 'i', 'h', 'H', 'I', 'p', 'p', 'r', '[', '2', '(', 'q', 155, '{', 'y', 160, 162, 159, 159, 159, 157, 159, 'x', '.', 'P', 'B', ']', ']', 'C', 'F', '`', '\\', ']', 'y', 136, 'l', '\\', 'y', 'h', 21, 'D', 'K', '3', '.', 'E', 'D', 'E', 'C', 'D', 'K', '3', '.', 'E', '\\', 'N', 155, 132, 'm', 'r', 138, 131, 'o', 222, 213, 209, 210, 179, 176, 174, 174, 176, 177, 172, 153, 158, 153, 176, 174, 162, 200, 190, 178, 201, 199, 201, 172, 170, 174, 162, 200, 190, 178, 201, 199, '1', 'G', '+', 'V', 157, 157, 157, 142, '2', 'e', 'h', 'o', 245, 258, 254, 258, 261, 260, '9', 't', 'r', 'j', 'k', 'V', 171, 173, '1', 'b', 'j', 'k', 'e'};
        f1848 = new char[]{19929, 42773, '-', 60129, 44022, 16755, 32288, 27538, 3166, 59028, 55751, 52267, 59773, 950, 15599, 10508, 16974, 46005, 22850, 26122, 29665, 6323, 9843, 13135, 55322, 58857, 62134, 39037, 42304, 45648, 24543, 25760, 29301, 8018, 9292, 64640, 5705, 10535, 15511, 22420, 26979, 31803, 38672, 43674, 48557, 55163, 59969, 64815, 4271, 11148, 15723, 20531, 27400, 32438, 37335, 43799, 48710, 53513, 58583, 65492, '^', 60139, 54704, 49243, 43786, 38304, 32916, 27571, 22044, 16759, 11174, 5859, 461, 60533, 55042, 49619, 'i', 60074, 'n', 60089, 54772, 49160};
        f1851 = 676977379823184588L;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static String m6692(int[] iArr, String str, boolean z10) throws UnsupportedEncodingException {
        String str2;
        Object bytes = str;
        if (str != null) {
            bytes = str.getBytes("ISO-8859-1");
        }
        byte[] bArr = (byte[]) bytes;
        synchronized (i.f2431) {
            try {
                int i10 = iArr[0];
                int i11 = iArr[1];
                int i12 = iArr[2];
                int i13 = iArr[3];
                char[] cArr = new char[i11];
                System.arraycopy(f1856, i10, cArr, 0, i11);
                if (bArr != null) {
                    char[] cArr2 = new char[i11];
                    i.f2430 = 0;
                    char c10 = 0;
                    while (true) {
                        int i14 = i.f2430;
                        if (i14 >= i11) {
                            break;
                        }
                        if (bArr[i14] == 1) {
                            cArr2[i14] = (char) (((cArr[i14] << 1) + 1) - c10);
                        } else {
                            cArr2[i14] = (char) ((cArr[i14] << 1) - c10);
                        }
                        c10 = cArr2[i14];
                        i.f2430 = i14 + 1;
                    }
                    cArr = cArr2;
                }
                if (i13 > 0) {
                    char[] cArr3 = new char[i11];
                    System.arraycopy(cArr, 0, cArr3, 0, i11);
                    int i15 = i11 - i13;
                    System.arraycopy(cArr3, 0, cArr, i15, i13);
                    System.arraycopy(cArr3, i13, cArr, 0, i15);
                }
                if (z10) {
                    char[] cArr4 = new char[i11];
                    i.f2430 = 0;
                    while (true) {
                        int i16 = i.f2430;
                        if (i16 >= i11) {
                            break;
                        }
                        cArr4[i16] = cArr[(i11 - i16) - 1];
                        i.f2430 = i16 + 1;
                    }
                    cArr = cArr4;
                }
                if (i12 > 0) {
                    i.f2430 = 0;
                    while (true) {
                        int i17 = i.f2430;
                        if (i17 >= i11) {
                            break;
                        }
                        cArr[i17] = (char) (cArr[i17] - iArr[2]);
                        i.f2430 = i17 + 1;
                    }
                }
                str2 = new String(cArr);
            } catch (Throwable th) {
                throw th;
            }
        }
        return str2;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static String m6694(Pattern pattern, String str) {
        Matcher matcher = pattern.matcher(str);
        if (!matcher.find()) {
            int i10 = f1849 + 43;
            f1850 = i10 % 128;
            if (i10 % 2 == 0) {
                return null;
            }
            throw null;
        }
        int i11 = f1850 + 63;
        f1849 = i11 % 128;
        if (i11 % 2 != 0) {
            return str.substring(matcher.start(), matcher.end());
        }
        str.substring(matcher.start(), matcher.end());
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0386  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x03b8  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x03e4  */
    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.List<com.ironsource.adqualitysdk.sdk.i.dz> m6695(java.lang.String r17, java.lang.String r18, java.lang.String r19) {
        /*
            Method dump skipped, instruction units count: 1070
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.dt.m6695(java.lang.String, java.lang.String, java.lang.String):java.util.List");
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static String m6690(String str) {
        f1850 = (f1849 + 67) % 128;
        String strSubstring = str.substring(1, str.length() - 1);
        int i10 = f1849 + 111;
        f1850 = i10 % 128;
        if (i10 % 2 != 0) {
            int i11 = 43 / 0;
        }
        return strSubstring;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static String m6693(int i10, char c10, int i11) {
        String str;
        synchronized (d.f1646) {
            try {
                char[] cArr = new char[i11];
                d.f1647 = 0;
                while (true) {
                    int i12 = d.f1647;
                    if (i12 < i11) {
                        cArr[i12] = (char) ((((long) f1848[i10 + i12]) ^ (((long) i12) * f1851)) ^ ((long) c10));
                        d.f1647 = i12 + 1;
                    } else {
                        str = new String(cArr);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return str;
    }
}
