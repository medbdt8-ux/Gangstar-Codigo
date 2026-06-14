package com.ironsource.adqualitysdk.sdk.i;

import android.os.Process;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.ironsource.adqualitysdk.sdk.i.ap;
import com.vungle.ads.internal.protos.Sdk;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public final class ao extends ap.AnonymousClass3 {

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static int f354 = 0;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static int f355 = 1;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static char[] f356 = {'7', 'n', 'p', 'q', 'q', 'p', 'q', '8', 'j', 'i', 'F', 144, 148, 149, '9', 's'};

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static long f357 = 4275119330156009457L;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private final int f358 = (int) TimeUnit.SECONDS.toMillis(120);

    public ao(ax axVar) {
        m5045(new int[]{0, 7, 0, 3}, "\u0001\u0001\u0001\u0001\u0000\u0001\u0001", false).intern();
        m5046("힔豔怆쓉뢡ᵮ\uf128嗠\u09ca", 23545 - AndroidCharacter.getMirror('0')).intern();
        m5093(axVar);
    }

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    public final long m5047() {
        f355 = (f354 + 77) % 128;
        long jOptLong = m5092().optLong(m5045(new int[]{14, 2, 0, 1}, "\u0001\u0001", false).intern(), 0L);
        f354 = (f355 + 81) % 128;
        return jOptLong;
    }

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    public final long m5048() {
        f354 = (f355 + 23) % 128;
        long jOptLong = m5092().optLong(m5046("힄혪", 431 - ExpandableListView.getPackedPositionType(0L)).intern(), 0L);
        f354 = (f355 + 53) % 128;
        return jOptLong;
    }

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    public final String m5049() {
        JSONObject jSONObjectOptJSONObject;
        int i10 = f355 + 77;
        f354 = i10 % 128;
        if (i10 % 2 == 0 ? (jSONObjectOptJSONObject = m5092().optJSONObject(m5045(new int[]{10, 3, 33, 0}, "\u0001\u0000\u0001", true).intern())) != null : (jSONObjectOptJSONObject = m5092().optJSONObject(m5045(new int[]{10, 3, 33, 0}, "\u0001\u0000\u0001", false).intern())) != null) {
            return jSONObjectOptJSONObject.optString(m5045(new int[]{13, 1, 198, 0}, "\u0001", true).intern(), m5046("힔豔怆쓉뢡ᵮ\uf128嗠\u09ca", View.getDefaultSize(0, 0) + 23497).intern());
        }
        String strIntern = m5046("힔豔怆쓉뢡ᵮ\uf128嗠\u09ca", 23497 - (ViewConfiguration.getWindowTouchSlop() >> 8)).intern();
        f354 = (f355 + 5) % 128;
        return strIntern;
    }

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    public final long m5050() {
        f354 = (f355 + 93) % 128;
        long jOptLong = m5092().optLong(m5046("힂퇼\udb70", (ViewConfiguration.getTapTimeout() >> 16) + 1657).intern(), 0L);
        f355 = (f354 + 39) % 128;
        return jOptLong;
    }

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    public final String m5051() throws UnsupportedEncodingException {
        JSONObject jSONObjectOptJSONObject;
        String strIntern;
        String strM5045;
        int i10 = f354 + 57;
        f355 = i10 % 128;
        if (i10 % 2 != 0 ? (jSONObjectOptJSONObject = m5092().optJSONObject(m5045(new int[]{10, 3, 33, 0}, "\u0001\u0000\u0001", true).intern())) == null : (jSONObjectOptJSONObject = m5092().optJSONObject(m5045(new int[]{10, 3, 33, 0}, "\u0001\u0000\u0001", false).intern())) == null) {
            return m5045(new int[]{0, 7, 0, 3}, "\u0001\u0001\u0001\u0001\u0000\u0001\u0001", false).intern();
        }
        int i11 = f355 + Sdk.SDKError.Reason.TPAT_ERROR_VALUE;
        f354 = i11 % 128;
        if (i11 % 2 != 0) {
            strIntern = m5046("힁", 56488 >> TextUtils.indexOf((CharSequence) "", (char) 18, 1)).intern();
            strM5045 = m5045(new int[]{0, 7, 0, 3}, "\u0001\u0001\u0001\u0001\u0000\u0001\u0001", false);
        } else {
            strIntern = m5046("힁", 56488 - TextUtils.indexOf((CharSequence) "", '0', 0)).intern();
            strM5045 = m5045(new int[]{0, 7, 0, 3}, "\u0001\u0001\u0001\u0001\u0000\u0001\u0001", false);
        }
        return jSONObjectOptJSONObject.optString(strIntern, strM5045.intern());
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public final List<String> m5052() {
        List<String> listM5259 = m5091().m5259();
        listM5259.addAll(kb.m7440(m5092(), m5046("힗开욃", View.resolveSize(0, 0) + 34949).intern(), new ArrayList()));
        f354 = (f355 + 65) % 128;
        return listM5259;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final int m5053() {
        JSONObject jSONObjectM5092;
        String strIntern;
        int i10;
        int i11 = f354 + Sdk.SDKError.Reason.TPAT_ERROR_VALUE;
        f355 = i11 % 128;
        if (i11 % 2 == 0) {
            jSONObjectM5092 = m5092();
            strIntern = m5045(new int[]{7, 3, 0, 0}, "\u0000\u0001\u0000", true).intern();
            i10 = 102;
        } else {
            jSONObjectM5092 = m5092();
            strIntern = m5045(new int[]{7, 3, 0, 0}, "\u0000\u0001\u0000", true).intern();
            i10 = 40;
        }
        return jSONObjectM5092.optInt(strIntern, i10);
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final int m5054() {
        JSONObject jSONObjectM5092;
        String strIntern;
        int i10;
        int i11 = f354 + 41;
        f355 = i11 % 128;
        if (i11 % 2 == 0) {
            jSONObjectM5092 = m5092();
            strIntern = m5046("힜鷬䍔", (Process.getThreadPriority(0) >>> 16) * 31881).intern();
            i10 = 16183;
        } else {
            jSONObjectM5092 = m5092();
            strIntern = m5046("힜鷬䍔", ((Process.getThreadPriority(0) + 20) >> 6) + 19051).intern();
            i10 = 9850;
        }
        int iOptInt = jSONObjectM5092.optInt(strIntern, i10);
        f354 = (f355 + 61) % 128;
        return iOptInt;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final int m5055() {
        f355 = (f354 + 57) % 128;
        int iOptInt = m5092().optInt(m5046("힔媫췗", (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) + 36136).intern(), this.f358);
        f355 = (f354 + 15) % 128;
        return iOptInt;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final List<String> m5056() {
        List<String> listM5254 = m5091().m5254();
        listM5254.addAll(kb.m7440(m5092(), m5046("힔쮸\ueff3", 7229 - TextUtils.indexOf("", "", 0)).intern(), new ArrayList()));
        int i10 = f355 + 89;
        f354 = i10 % 128;
        if (i10 % 2 != 0) {
            int i11 = 38 / 0;
        }
        return listM5254;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static String m5046(String str, int i10) {
        String str2;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (f.f2026) {
            try {
                f.f2028 = i10;
                char[] cArr2 = new char[cArr.length];
                f.f2027 = 0;
                while (true) {
                    int i11 = f.f2027;
                    if (i11 < cArr.length) {
                        cArr2[i11] = (char) (((long) (cArr[i11] ^ (f.f2028 * i11))) ^ f357);
                        f.f2027++;
                    } else {
                        str2 = new String(cArr2);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return str2;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static String m5045(int[] iArr, String str, boolean z10) throws UnsupportedEncodingException {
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
                System.arraycopy(f356, i10, cArr, 0, i11);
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
}
