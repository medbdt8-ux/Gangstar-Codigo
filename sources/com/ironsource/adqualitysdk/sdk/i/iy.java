package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.Color;
import android.os.Process;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.vungle.ads.internal.protos.Sdk;
import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.UnsupportedEncodingException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.zip.GZIPOutputStream;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public final class iy {

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static long f2635 = -1289241910170297131L;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static int f2636 = 1;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static int[] f2637 = {-391937229, -313551744, -1913548674, 2122635097, 1064574642, -2040603597, 601035580, -719794651, -1538795245, -721562817, 1335668568, -1461572873, 1156346443, -1029494845, 2087911177, -525359837, 1268201135, -1762266315};

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static int f2638;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public static is m7136(JSONObject jSONObject, String str) {
        try {
            HttpURLConnection httpURLConnectionM7138 = m7138(str);
            byte[] bArrM7141 = m7141(httpURLConnectionM7138, jSONObject);
            long jM7371 = jy.m7371();
            m7149(httpURLConnectionM7138, bArrM7141);
            String strM7147 = m7147(httpURLConnectionM7138);
            int responseCode = httpURLConnectionM7138.getResponseCode();
            String responseMessage = httpURLConnectionM7138.getResponseMessage();
            if (responseCode >= 400) {
                httpURLConnectionM7138.disconnect();
                f2636 = (f2638 + Sdk.SDKError.Reason.ASSET_RESPONSE_DATA_ERROR_VALUE) % 128;
            }
            is isVar = new is(strM7147, responseCode, responseMessage, jy.m7371() - jM7371);
            f2636 = (f2638 + 3) % 128;
            return isVar;
        } catch (Throwable th) {
            String strIntern = m7146("\udc9b琧趏╅绽陏⼳䂇", View.combineMeasuredStates(0, 0) + 43159).intern();
            StringBuilder sb2 = new StringBuilder();
            sb2.append(m7140(new int[]{-1944313935, 235057640, -1607548789, -1088330688, -1208176973, -896224767, -460026294, 256637906, 1502940990, -190580157, -1162782456, 933111402, -1563200303, 62666435}, View.resolveSize(0, 0) + 28).intern());
            sb2.append(th.getLocalizedMessage());
            k.m7410(strIntern, sb2.toString(), th);
            return null;
        }
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public static is m7139(String str) {
        f2638 = (f2636 + 57) % 128;
        try {
            HttpURLConnection httpURLConnectionM7148 = m7148(str);
            long jM7371 = jy.m7371();
            String strM7147 = m7147(httpURLConnectionM7148);
            int responseCode = httpURLConnectionM7148.getResponseCode();
            String responseMessage = httpURLConnectionM7148.getResponseMessage();
            if (responseCode >= 400) {
                int i10 = f2638 + 69;
                f2636 = i10 % 128;
                if (i10 % 2 == 0) {
                    httpURLConnectionM7148.disconnect();
                    throw null;
                }
                httpURLConnectionM7148.disconnect();
            }
            return new is(strM7147, responseCode, responseMessage, jy.m7371() - jM7371);
        } catch (Throwable th) {
            String strIntern = m7146("\udc9b琧趏╅绽陏⼳䂇", (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) + 43158).intern();
            StringBuilder sb2 = new StringBuilder();
            sb2.append(m7140(new int[]{-1944313935, 235057640, -1607548789, -1088330688, -1208176973, -896224767, 1838776713, 1595567745, -1373509540, -755157742, -1517105521, 1842881167, -1406941630, -942734789}, 26 - TextUtils.lastIndexOf("", '0', 0, 0)).intern());
            sb2.append(th.getLocalizedMessage());
            k.m7410(strIntern, sb2.toString(), th);
            return null;
        }
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static byte[] m7141(HttpURLConnection httpURLConnection, JSONObject jSONObject) throws JSONException, UnsupportedEncodingException {
        f2636 = (f2638 + 75) % 128;
        String strM7137 = m7137(jSONObject);
        byte[] bytes = strM7137.getBytes(m7146("\udc80䡠\uf551扛轩", (ViewConfiguration.getEdgeSlop() >> 16) + 38113).intern());
        if (!m7143(strM7137)) {
            return bytes;
        }
        f2638 = (f2636 + 111) % 128;
        httpURLConnection.setRequestProperty(m7146("\udc96픿쾱쀮瘝\uf322\ue5bf鹛邸褖莄됍꺍Ᵹ姽剹", (ViewConfiguration.getKeyRepeatDelay() >> 16) + 2437).intern(), m7146("\udcb2\uf08c蓺壌", Color.rgb(0, 0, 0) + 16788515).intern());
        return m7144(bytes);
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static void m7142(Closeable closeable) {
        int i10 = f2638 + 87;
        f2636 = i10 % 128;
        try {
            if (i10 % 2 == 0) {
                throw null;
            }
            if (closeable != null) {
                closeable.close();
                f2638 = (f2636 + 69) % 128;
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static void m7149(HttpURLConnection httpURLConnection, byte[] bArr) throws IOException {
        httpURLConnection.connect();
        DataOutputStream dataOutputStream = new DataOutputStream(httpURLConnection.getOutputStream());
        dataOutputStream.write(bArr);
        dataOutputStream.flush();
        m7142(dataOutputStream);
        f2638 = (f2636 + 99) % 128;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static boolean m7143(String str) {
        f2636 = (f2638 + 55) % 128;
        if (str.length() <= 256) {
            return false;
        }
        int i10 = f2636 + 95;
        f2638 = i10 % 128;
        return i10 % 2 == 0;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static byte[] m7144(byte[] bArr) throws Throwable {
        ByteArrayOutputStream byteArrayOutputStream;
        GZIPOutputStream gZIPOutputStream;
        GZIPOutputStream gZIPOutputStream2 = null;
        try {
            try {
                byteArrayOutputStream = new ByteArrayOutputStream();
                gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
            } catch (Throwable th) {
                th = th;
            }
        } catch (Exception e10) {
            e = e10;
        }
        try {
            gZIPOutputStream.write(bArr);
            gZIPOutputStream.flush();
            gZIPOutputStream.close();
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            int i10 = f2638 + 35;
            f2636 = i10 % 128;
            if (i10 % 2 != 0) {
                return byteArray;
            }
            throw null;
        } catch (Exception e11) {
            e = e11;
            throw new RuntimeException(e);
        } catch (Throwable th2) {
            th = th2;
            gZIPOutputStream2 = gZIPOutputStream;
            if (gZIPOutputStream2 != null) {
                try {
                    gZIPOutputStream2.close();
                } catch (Exception unused) {
                }
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static HttpURLConnection m7148(String str) throws IOException {
        HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
        httpURLConnection.setRequestMethod(m7140(new int[]{954589238, 146980943}, 2 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1))).intern());
        f2638 = (f2636 + 51) % 128;
        return httpURLConnection;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static String m7140(int[] iArr, int i10) {
        String str;
        synchronized (e.f1914) {
            try {
                char[] cArr = new char[4];
                char[] cArr2 = new char[iArr.length << 1];
                int[] iArr2 = (int[]) f2637.clone();
                e.f1913 = 0;
                while (true) {
                    int i11 = e.f1913;
                    if (i11 < iArr.length) {
                        int i12 = iArr[i11];
                        char c10 = (char) (i12 >> 16);
                        cArr[0] = c10;
                        char c11 = (char) i12;
                        cArr[1] = c11;
                        char c12 = (char) (iArr[i11 + 1] >> 16);
                        cArr[2] = c12;
                        char c13 = (char) iArr[i11 + 1];
                        cArr[3] = c13;
                        e.f1915 = (c10 << 16) + c11;
                        e.f1912 = (c12 << 16) + c13;
                        e.m6722(iArr2);
                        for (int i13 = 0; i13 < 16; i13++) {
                            int i14 = e.f1915 ^ iArr2[i13];
                            e.f1915 = i14;
                            e.f1912 = e.m6723(i14) ^ e.f1912;
                            int i15 = e.f1915;
                            e.f1915 = e.f1912;
                            e.f1912 = i15;
                        }
                        int i16 = e.f1915;
                        e.f1915 = e.f1912;
                        e.f1912 = i16;
                        e.f1912 = i16 ^ iArr2[16];
                        e.f1915 ^= iArr2[17];
                        int i17 = e.f1913;
                        int i18 = e.f1915;
                        cArr[0] = (char) (i18 >>> 16);
                        cArr[1] = (char) i18;
                        int i19 = e.f1912;
                        cArr[2] = (char) (i19 >>> 16);
                        cArr[3] = (char) i19;
                        e.m6722(iArr2);
                        int i20 = e.f1913;
                        cArr2[i20 << 1] = cArr[0];
                        cArr2[(i20 << 1) + 1] = cArr[1];
                        cArr2[(i20 << 1) + 2] = cArr[2];
                        cArr2[(i20 << 1) + 3] = cArr[3];
                        e.f1913 = i20 + 2;
                    } else {
                        str = new String(cArr2, 0, i10);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return str;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static String m7147(HttpURLConnection httpURLConnection) {
        InputStream inputStream;
        BufferedReader bufferedReader;
        try {
            inputStream = httpURLConnection.getInputStream();
            try {
                bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
                try {
                    StringBuffer stringBuffer = new StringBuffer();
                    f2638 = (f2636 + 71) % 128;
                    while (true) {
                        String line = bufferedReader.readLine();
                        if (line != null) {
                            if (stringBuffer.length() > 0) {
                                f2636 = (f2638 + 7) % 128;
                                stringBuffer.append('\r');
                            }
                            stringBuffer.append(line);
                        } else {
                            return stringBuffer.toString();
                        }
                    }
                } catch (Throwable th) {
                    th = th;
                    try {
                        k.m7410(m7146("\udc9b琧趏╅绽陏⼳䂇", Process.getGidForName("") + 43160).intern(), m7140(new int[]{-1944313935, 235057640, 1431335253, -81385378, -209302143, -1010528170, 2144663978, -1529789771, -1744465741, -1855690324, -96452055, -1672123843}, (ViewConfiguration.getKeyRepeatTimeout() >> 16) + 22).intern(), th);
                        return null;
                    } finally {
                        m7142(inputStream);
                        m7142(bufferedReader);
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                bufferedReader = null;
            }
        } catch (Throwable th3) {
            th = th3;
            inputStream = null;
            bufferedReader = null;
        }
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static HttpURLConnection m7138(String str) throws IOException {
        HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
        httpURLConnection.setRequestMethod(m7140(new int[]{-1750615528, -626704375}, 4 - (ViewConfiguration.getFadingEdgeLength() >> 16)).intern());
        httpURLConnection.setRequestProperty(m7146("\udc96茯掑숞ꋤŒ\ue1df䇫\u2029肑杷쟗", 24469 - TextUtils.getTrimmedLength("")).intern(), m7146("\udcb4㓐\u0c4f旦絨囿긊螒鼔\uf0a7젩⇽㧃ᅗ櫜䉠宾댰蒌鰒\uf590촾⚨㸳ᙙ澅䝂壶끿覹\ue15b", 59509 - View.MeasureSpec.makeMeasureSpec(0, 0)).intern());
        httpURLConnection.setUseCaches(false);
        httpURLConnection.setDoInput(true);
        httpURLConnection.setDoOutput(true);
        httpURLConnection.setConnectTimeout(60000);
        httpURLConnection.setReadTimeout(60000);
        int i10 = f2638 + 29;
        f2636 = i10 % 128;
        if (i10 % 2 == 0) {
            int i11 = 49 / 0;
        }
        return httpURLConnection;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static String m7137(JSONObject jSONObject) {
        String string = jSONObject.toString();
        String strM7345 = jw.m7345(string);
        String strSubstring = string.substring(0, string.lastIndexOf(Sdk.SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE));
        StringBuilder sb2 = new StringBuilder();
        sb2.append(strSubstring);
        sb2.append(m7140(new int[]{-1468902410, 658545877, -453160674, 803134360}, (ViewConfiguration.getKeyRepeatDelay() >> 16) + 7).intern());
        sb2.append(strM7345);
        sb2.append(m7146("\udcf7氙", 45281 - AndroidCharacter.getMirror('0')).intern());
        String string2 = sb2.toString();
        int i10 = f2636 + Sdk.SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE;
        f2638 = i10 % 128;
        if (i10 % 2 == 0) {
            return string2;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static String m7145(is isVar) {
        int i10 = (f2638 + Sdk.SDKError.Reason.INVALID_INDEX_URL_VALUE) % 128;
        f2636 = i10;
        if (isVar == null) {
            int i11 = i10 + 103;
            f2638 = i11 % 128;
            if (i11 % 2 == 0) {
                return null;
            }
            throw null;
        }
        String strM7103 = isVar.m7103();
        int i12 = f2636 + 73;
        f2638 = i12 % 128;
        if (i12 % 2 == 0) {
            return strM7103;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static String m7146(String str, int i10) {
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
                        cArr2[i11] = (char) (((long) (cArr[i11] ^ (f.f2028 * i11))) ^ f2635);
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
