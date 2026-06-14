package com.ironsource.adqualitysdk.sdk.i;

import android.os.Process;
import android.text.TextUtils;
import android.util.Base64;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import com.vungle.ads.internal.protos.Sdk;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.GZIPInputStream;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes7.dex */
public final class ka {

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static int f2926 = 0;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static int f2927 = 1;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static long f2928 = 6258826255159204701L;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public static List<String> m7415(String str, JSONArray jSONArray) {
        ArrayList arrayList = new ArrayList();
        f2927 = (f2926 + 53) % 128;
        for (int i10 = 0; i10 < jSONArray.length(); i10++) {
            f2927 = (f2926 + 67) % 128;
            arrayList.addAll(m7423(str, jSONArray.optString(i10), false));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public static boolean m7416(String str) {
        if (TextUtils.isEmpty(str)) {
            f2926 = (f2927 + 95) % 128;
            return false;
        }
        boolean zMatches = str.matches(m7420("ᬃ\udfd5銚唉\u086b쌃螂竂㷵\uf01bꭚ渑⊓\ue5ce", 50387 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1))).intern());
        f2926 = (f2927 + 59) % 128;
        return zMatches;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public static int m7418(String str, String str2) {
        String[] strArrSplit = str.replaceAll(m7420("ᬆ終ퟯ⦳艠\ue436纆", (ViewConfiguration.getTapTimeout() >> 16) + 26177).intern(), "").split(m7420("ᬁ꣨", MotionEvent.axisFromString("") + 45980).intern());
        int i10 = 0;
        String[] strArrSplit2 = str2.replaceAll(m7420("ᬆ終ퟯ⦳艠\ue436纆", 26178 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1))).intern(), "").split(m7420("ᬁ꣨", 45978 - TextUtils.indexOf((CharSequence) "", '0', 0, 0)).intern());
        while (i10 < strArrSplit.length) {
            f2926 = (f2927 + Sdk.SDKError.Reason.INVALID_INDEX_URL_VALUE) % 128;
            if (i10 >= strArrSplit2.length || !strArrSplit[i10].equals(strArrSplit2[i10])) {
                break;
            }
            i10++;
        }
        if (i10 >= strArrSplit.length || i10 >= strArrSplit2.length) {
            return Integer.signum(strArrSplit.length - strArrSplit2.length);
        }
        int i11 = f2927 + 9;
        f2926 = i11 % 128;
        if (i11 % 2 != 0) {
            Integer.signum(Integer.valueOf(strArrSplit[i10]).compareTo(Integer.valueOf(strArrSplit2[i10])));
            throw null;
        }
        int iSignum = Integer.signum(Integer.valueOf(strArrSplit[i10]).compareTo(Integer.valueOf(strArrSplit2[i10])));
        int i12 = f2927 + 95;
        f2926 = i12 % 128;
        if (i12 % 2 == 0) {
            return iSignum;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static List<String> m7423(String str, String str2, boolean z10) {
        ArrayList arrayList = new ArrayList();
        Matcher matcher = Pattern.compile(str2).matcher(str);
        while (matcher.find()) {
            if (matcher.groupCount() == 0) {
                arrayList.add(matcher.group());
                if (z10) {
                    f2926 = (f2927 + 71) % 128;
                    return arrayList;
                }
            } else {
                for (int i10 = 1; i10 <= matcher.groupCount(); i10++) {
                    int i11 = f2927 + 81;
                    f2926 = i11 % 128;
                    if (i11 % 2 != 0) {
                        arrayList.add(matcher.group(i10));
                        throw null;
                    }
                    arrayList.add(matcher.group(i10));
                    if (z10) {
                        f2927 = (f2926 + 11) % 128;
                        return arrayList;
                    }
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static List<String> m7424(String str, String str2) {
        f2927 = (f2926 + 57) % 128;
        List<String> listM7423 = m7423(str, str2, false);
        int i10 = f2927 + Sdk.SDKError.Reason.INVALID_RI_ENDPOINT_VALUE;
        f2926 = i10 % 128;
        if (i10 % 2 == 0) {
            return listM7423;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static boolean m7425(String str) {
        int i10 = f2926 + 17;
        f2927 = i10 % 128;
        if (i10 % 2 == 0) {
            t.m7579();
            throw null;
        }
        if (t.m7579()) {
            return false;
        }
        try {
            new GZIPInputStream(new ByteArrayInputStream(Base64.decode(str, 0)));
            f2926 = (f2927 + 29) % 128;
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public static boolean m7417(String str, int i10) {
        if (!TextUtils.isEmpty(str) && str.length() > 0) {
            int i11 = f2926 + Sdk.SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE;
            f2927 = i11 % 128;
            if (i11 % 2 == 0) {
                throw null;
            }
            if (str.length() <= i10) {
                return true;
            }
        }
        f2927 = (f2926 + 61) % 128;
        return false;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public static String m7414(String str, String str2, boolean z10) {
        int i10 = f2926;
        int i11 = i10 + 51;
        f2927 = i11 % 128;
        if (i11 % 2 == 0) {
            throw null;
        }
        if (z10) {
            int i12 = i10 + 43;
            f2927 = i12 % 128;
            if (i12 % 2 == 0) {
                str2 = m7419(str2);
                int i13 = 30 / 0;
            } else {
                str2 = m7419(str2);
            }
        }
        List<String> listM7423 = m7423(str, str2, true);
        if (listM7423.size() <= 0) {
            return null;
        }
        f2926 = (f2927 + 29) % 128;
        String str3 = listM7423.get(0);
        f2927 = (f2926 + 93) % 128;
        return str3;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public static String m7422(String str) {
        int i10 = f2926 + 49;
        f2927 = i10 % 128;
        if (i10 % 2 == 0) {
            throw null;
        }
        if (str != null && !t.m7579()) {
            f2927 = (f2926 + 83) % 128;
            if (m7425(str)) {
                try {
                    ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(Base64.decode(str, 0));
                    GZIPInputStream gZIPInputStream = new GZIPInputStream(byteArrayInputStream);
                    new ByteArrayOutputStream();
                    byte[] bArr = new byte[8192];
                    int i11 = 0;
                    while (true) {
                        int i12 = gZIPInputStream.read(bArr, i11, 8192 - i11);
                        if (i12 == -1) {
                            gZIPInputStream.close();
                            byteArrayInputStream.close();
                            return new String(bArr, m7420("ᬈ枪\ue25d溙\ue9e9", View.combineMeasuredStates(0, 0) + 31907).intern());
                        }
                        i11 += i12;
                    }
                } catch (Throwable unused) {
                    return null;
                }
            }
        }
        f2927 = (f2926 + 95) % 128;
        return null;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public static String m7413(String str, String str2) {
        int length;
        int i10;
        int i11 = f2927 + 35;
        f2926 = i11 % 128;
        if (i11 % 2 != 0) {
            length = str.length() * str2.length();
            i10 = 1;
        } else {
            length = str.length() - str2.length();
            i10 = 0;
        }
        return str.substring(i10, length);
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public static String m7421(String str, JSONArray jSONArray, boolean z10) {
        for (int i10 = 0; i10 < jSONArray.length(); i10++) {
            String strM7414 = m7414(str, jSONArray.optString(i10), z10);
            if (strM7414 != null) {
                int i11 = f2926;
                int i12 = i11 + 43;
                f2927 = i12 % 128;
                if (i12 % 2 == 0) {
                    throw null;
                }
                int i13 = i11 + 43;
                f2927 = i13 % 128;
                if (i13 % 2 == 0) {
                    int i14 = 46 / 0;
                }
                return strM7414;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static String m7419(String str) {
        int i10 = f2926 + 1;
        f2927 = i10 % 128;
        if (i10 % 2 != 0) {
            if (TextUtils.isEmpty(str)) {
                return str;
            }
            int i11 = f2926 + 7;
            f2927 = i11 % 128;
            if (i11 % 2 != 0 ? !str.startsWith(m7420("ᬃ", (ViewConfiguration.getTouchSlop() >> 8) + 12157).intern()) : !str.startsWith(m7420("ᬃ", 17852 / (ViewConfiguration.getTouchSlop() - 43)).intern())) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(m7420("ᬃ䒵ꑧз旍앱┲蚒", 24498 - Process.getGidForName("")).intern());
                sb2.append(str);
                str = sb2.toString();
            }
            if (str.endsWith(m7420("᭹", 46133 - (ViewConfiguration.getJumpTapTimeout() >> 16)).intern())) {
                return str;
            }
            StringBuilder sb3 = new StringBuilder();
            sb3.append(str);
            sb3.append(m7420("ᬆ턶轀䖤㏒\ue813\ua63d", 51767 - (ViewConfiguration.getTapTimeout() >> 16)).intern());
            return sb3.toString();
        }
        TextUtils.isEmpty(str);
        throw null;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static String m7420(String str, int i10) {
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
                        cArr2[i11] = (char) (((long) (cArr[i11] ^ (f.f2028 * i11))) ^ f2928);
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
}
