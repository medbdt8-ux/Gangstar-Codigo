package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.PointF;
import android.media.AudioTrack;
import android.os.Process;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.ironsource.adqualitysdk.sdk.i.kb;
import com.vungle.ads.internal.protos.Sdk;
import io.bidmachine.protobuf.ErrorReason;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public final class di {

    /* JADX INFO: renamed from: 爫, reason: contains not printable characters */
    private static int f1712 = 0;

    /* JADX INFO: renamed from: ﬤ, reason: contains not printable characters */
    private static int f1713 = 1;

    /* JADX INFO: renamed from: ﭴ, reason: contains not printable characters */
    private Map<String, dn> f1719;

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    private dp f1720;

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    private ds f1721;

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    private String f1722;

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    private String f1723;

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    private String f1724;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private String f1725;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private JSONObject f1726;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private String f1727;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private String f1728;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private ds f1729;

    /* JADX INFO: renamed from: ﮉ, reason: contains not printable characters */
    private static int[] f1717 = {507081279, 367591490, 1252404290, 805611236, 69090529, 785738205, 938672034, -12234863, -1374518652, 1782845329, 266652744, 652027176, 671209945, 694812926, 519010316, 622075554, 2041710948, -1600931425};

    /* JADX INFO: renamed from: ﭸ, reason: contains not printable characters */
    private static char f1716 = 23307;

    /* JADX INFO: renamed from: ﮌ, reason: contains not printable characters */
    private static char f1718 = 20021;

    /* JADX INFO: renamed from: ףּ, reason: contains not printable characters */
    private static char f1714 = 25114;

    /* JADX INFO: renamed from: ﭖ, reason: contains not printable characters */
    private static char f1715 = 54844;

    public di(String str, ds dsVar) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            this.f1726 = jSONObject;
            this.f1729 = dsVar;
            this.f1725 = jSONObject.optString(m6537(new int[]{-2044187449, 1429342142}, (ViewConfiguration.getLongPressTimeout() >> 16) + 4).intern());
            this.f1728 = this.f1726.optString(m6537(new int[]{-468280711, -1897274030, 549466297, -21522909, -1317260534, 1349544503}, 11 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1))).intern());
            this.f1727 = this.f1726.optString(m6538("禩鍼訾ಋ䑣㦎夠筆", TextUtils.indexOf((CharSequence) "", '0') + 8).intern());
            this.f1724 = this.f1726.optString(m6538("❘ﰋ䖒⩰\ue8e7춉", 6 - TextUtils.getOffsetAfter("", 0)).intern());
            this.f1723 = this.f1726.optString(m6538("\ue0ac욄땓財\ue8e7춉", 7 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1))).intern());
            if (this.f1726.has(m6537(new int[]{-2141912779, 515073690, -1125915670, 1226121709, 1590041705, 2127442312}, 12 - (Process.myTid() >> 22)).intern())) {
                m6540(this.f1726.optJSONObject(m6537(new int[]{-2141912779, 515073690, -1125915670, 1226121709, 1590041705, 2127442312}, ExpandableListView.getPackedPositionGroup(0L) + 12).intern()));
            }
        } catch (Throwable th) {
            co.m6212(this.f1725, m6538("\ue155줡괱饃긲兘\ue5db袬굋䳇븘엏甪섬䱴峭匾䕦冺迡╉䃠Ⴗ昅䱴峭匾䕦蹲尼䈬뎌", TextUtils.lastIndexOf("", '0', 0) + 32).intern(), th);
        }
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    static /* synthetic */ String m6539(di diVar) {
        int i10 = f1713 + Sdk.SDKError.Reason.INVALID_INDEX_URL_VALUE;
        f1712 = i10 % 128;
        int i11 = i10 % 2;
        String str = diVar.f1725;
        if (i11 == 0) {
            return str;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private void m6540(JSONObject jSONObject) {
        f1713 = (f1712 + 105) % 128;
        Iterator<String> itKeys = jSONObject.keys();
        int i10 = f1713 + 47;
        while (true) {
            f1712 = i10 % 128;
            if (!itKeys.hasNext()) {
                f1713 = (f1712 + 19) % 128;
                return;
            } else {
                String next = itKeys.next();
                this.f1729.m6689(next, jSONObject.opt(next));
                i10 = f1713 + 109;
            }
        }
    }

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    public final dp m6541() {
        f1712 = (f1713 + 61) % 128;
        if (this.f1720 == null) {
            this.f1720 = new dp(this.f1726.optJSONObject(m6537(new int[]{1318924774, 2112620527, 1360971351, 1979093588, 1024951735, -653406415}, ExpandableListView.getPackedPositionChild(0L) + 10).intern()));
        }
        dp dpVar = this.f1720;
        f1713 = (f1712 + 53) % 128;
        return dpVar;
    }

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    public final Map<String, dn> m6542() {
        int i10 = f1712 + 101;
        f1713 = i10 % 128;
        if (i10 % 2 == 0) {
            throw null;
        }
        if (this.f1719 == null) {
            this.f1719 = kb.m7441(this.f1726.optJSONObject(m6537(new int[]{1097608323, -175277583, -2087062301, 312176084, 1024951735, -653406415}, 9 - TextUtils.indexOf("", "", 0, 0)).intern()), new kb.e<dn>() { // from class: com.ironsource.adqualitysdk.sdk.i.di.4
                @Override // com.ironsource.adqualitysdk.sdk.i.kb.e
                /* JADX INFO: renamed from: ﾒ */
                public final /* synthetic */ dn mo5125(JSONObject jSONObject, String str) {
                    return new dn(di.m6539(di.this), str, jSONObject.optJSONObject(str));
                }
            });
            f1713 = (f1712 + 23) % 128;
        }
        return this.f1719;
    }

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    public final ds m6543() {
        int i10 = f1712 + 21;
        f1713 = i10 % 128;
        if (i10 % 2 == 0) {
            throw null;
        }
        if (this.f1721 == null) {
            ds dsVar = new ds(kb.m7441(this.f1726.optJSONObject(m6537(new int[]{491831496, -1946454236, 2107125607, -1166524558}, 6 - (ViewConfiguration.getDoubleTapTimeout() >> 16)).intern()), new kb.e<Object>() { // from class: com.ironsource.adqualitysdk.sdk.i.di.1

                /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
                private static int f1730 = 1;

                /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
                private static int f1731 = 0;

                /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
                private static boolean f1732 = true;

                /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
                private static boolean f1733 = true;

                /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
                private static char[] f1734 = {202, 237, 282, 279, 200, 280, 265, 283, 273, 278, 271, 267, 284, 226};

                /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
                private static int f1735 = 168;

                /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
                private static String m6550(String str, int i11, int[] iArr, String str2) throws UnsupportedEncodingException {
                    Object bytes = str2;
                    if (str2 != null) {
                        bytes = str2.getBytes("ISO-8859-1");
                    }
                    byte[] bArr = (byte[]) bytes;
                    Object charArray = str;
                    if (str != null) {
                        charArray = str.toCharArray();
                    }
                    char[] cArr = (char[]) charArray;
                    synchronized (m.f2969) {
                        try {
                            char[] cArr2 = f1734;
                            int i12 = f1735;
                            if (f1732) {
                                int length = bArr.length;
                                m.f2968 = length;
                                char[] cArr3 = new char[length];
                                m.f2970 = 0;
                                while (m.f2970 < m.f2968) {
                                    int i13 = m.f2970;
                                    int i14 = m.f2968 - 1;
                                    int i15 = m.f2970;
                                    cArr3[i13] = (char) (cArr2[bArr[i14 - i15] + i11] - i12);
                                    m.f2970 = i15 + 1;
                                }
                                return new String(cArr3);
                            }
                            if (f1733) {
                                int length2 = cArr.length;
                                m.f2968 = length2;
                                char[] cArr4 = new char[length2];
                                m.f2970 = 0;
                                while (m.f2970 < m.f2968) {
                                    int i16 = m.f2970;
                                    int i17 = m.f2968 - 1;
                                    int i18 = m.f2970;
                                    cArr4[i16] = (char) (cArr2[cArr[i17 - i18] - i11] - i12);
                                    m.f2970 = i18 + 1;
                                }
                                return new String(cArr4);
                            }
                            int length3 = iArr.length;
                            m.f2968 = length3;
                            char[] cArr5 = new char[length3];
                            m.f2970 = 0;
                            while (m.f2970 < m.f2968) {
                                int i19 = m.f2970;
                                int i20 = m.f2968 - 1;
                                int i21 = m.f2970;
                                cArr5[i19] = (char) (cArr2[iArr[i20 - i21] - i11] - i12);
                                m.f2970 = i21 + 1;
                            }
                            return new String(cArr5);
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }

                @Override // com.ironsource.adqualitysdk.sdk.i.kb.e
                /* JADX INFO: renamed from: ﾒ */
                public final Object mo5125(JSONObject jSONObject, String str) {
                    try {
                        String strOptString = jSONObject.optString(str);
                        if (jSONObject.opt(str) instanceof String) {
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append(m6550(null, (ViewConfiguration.getTouchSlop() >> 8) + 127, null, "\u0081").intern());
                            sb2.append(strOptString);
                            sb2.append(m6550(null, (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 127, null, "\u0081").intern());
                            strOptString = sb2.toString();
                            f1730 = (f1731 + 29) % 128;
                        }
                        String strM6539 = di.m6539(di.this);
                        eb ebVarM6677 = new dr(strM6539, strOptString).m6677(dt.m6695(strM6539, strOptString, strOptString));
                        f1731 = (f1730 + 69) % 128;
                        return ebVarM6677;
                    } catch (Throwable th) {
                        String strM65392 = di.m6539(di.this);
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append(m6550(null, TextUtils.getTrimmedLength("") + 127, null, "\u0085\u008b\u008a\u0089\u0088\u0083\u0087\u0086\u0085\u0083\u0084\u0083\u0083\u0082").intern());
                        sb3.append(str);
                        sb3.append(m6550(null, 127 - View.MeasureSpec.getSize(0), null, "\u0085\u008e\u008d\u0088\u008a\u0084\u008c\u0085").intern());
                        sb3.append(jSONObject.optString(str));
                        co.m6212(strM65392, sb3.toString(), th);
                        return null;
                    }
                }
            }), this.f1729, true);
            this.f1721 = dsVar;
            dsVar.m6687(kb.m7435(this.f1726.optJSONArray(m6538("\u0ba2쇅㾉悸丷ۇ\uee15\ue000", 7 - TextUtils.getCapsMode("", 0, 0)).intern()), new kb.a<String>() { // from class: com.ironsource.adqualitysdk.sdk.i.di.3
                @Override // com.ironsource.adqualitysdk.sdk.i.kb.a
                /* JADX INFO: renamed from: ﻛ */
                public final /* synthetic */ String mo5126(JSONArray jSONArray, int i11) {
                    return dy.m6705(jSONArray.optString(i11));
                }
            }));
            f1712 = (f1713 + Sdk.SDKError.Reason.ASSET_RESPONSE_DATA_ERROR_VALUE) % 128;
        }
        return this.f1721;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public final String m6544() {
        int i10 = (f1712 + 39) % 128;
        f1713 = i10;
        String str = this.f1724;
        int i11 = i10 + 75;
        f1712 = i11 % 128;
        if (i11 % 2 != 0) {
            int i12 = 25 / 0;
        }
        return str;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final String m6545() {
        int i10 = f1713;
        String str = this.f1723;
        f1712 = (i10 + 13) % 128;
        return str;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final String m6546() {
        String str;
        int i10 = f1712 + 63;
        int i11 = i10 % 128;
        f1713 = i11;
        if (i10 % 2 == 0) {
            str = this.f1725;
            int i12 = 13 / 0;
        } else {
            str = this.f1725;
        }
        int i13 = i11 + Sdk.SDKError.Reason.TPAT_ERROR_VALUE;
        f1712 = i13 % 128;
        if (i13 % 2 == 0) {
            return str;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static String m6537(int[] iArr, int i10) {
        String str;
        synchronized (e.f1914) {
            try {
                char[] cArr = new char[4];
                char[] cArr2 = new char[iArr.length << 1];
                int[] iArr2 = (int[]) f1717.clone();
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

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static String m6538(String str, int i10) {
        String str2;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (n.f2972) {
            try {
                char[] cArr2 = new char[cArr.length];
                n.f2971 = 0;
                char[] cArr3 = new char[2];
                while (true) {
                    int i11 = n.f2971;
                    if (i11 < cArr.length) {
                        cArr3[0] = cArr[i11];
                        cArr3[1] = cArr[i11 + 1];
                        int i12 = 58224;
                        for (int i13 = 0; i13 < 16; i13++) {
                            char c10 = cArr3[1];
                            char c11 = cArr3[0];
                            char c12 = (char) (c10 - (((c11 + i12) ^ ((c11 << 4) + f1716)) ^ ((c11 >>> 5) + f1714)));
                            cArr3[1] = c12;
                            cArr3[0] = (char) (c11 - (((c12 >>> 5) + f1718) ^ ((c12 + i12) ^ ((c12 << 4) + f1715))));
                            i12 -= 40503;
                        }
                        int i14 = n.f2971;
                        cArr2[i14] = cArr3[0];
                        cArr2[i14 + 1] = cArr3[1];
                        n.f2971 = i14 + 2;
                    } else {
                        str2 = new String(cArr2, 0, i10);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return str2;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final String m6547() {
        int i10 = f1713;
        int i11 = i10 + 97;
        f1712 = i11 % 128;
        if (i11 % 2 != 0) {
            throw null;
        }
        String str = this.f1728;
        int i12 = i10 + 85;
        f1712 = i12 % 128;
        if (i12 % 2 != 0) {
            int i13 = 47 / 0;
        }
        return str;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final String m6548(String str) {
        Map<String, String> mapM7429;
        f1713 = (f1712 + 9) % 128;
        if (this.f1722 == null && (mapM7429 = kb.m7429(this.f1726.optJSONObject(m6537(new int[]{-2037005118, 1999095872, 1115655661, 2001188238, -1892456800, -1539991922, 716053580, -289297519, -1653983590, -909203143}, 18 - (ViewConfiguration.getTouchSlop() >> 8)).intern()))) != null) {
            ArrayList<String> arrayList = new ArrayList(mapM7429.keySet());
            Collections.sort(arrayList, new Comparator<String>() { // from class: com.ironsource.adqualitysdk.sdk.i.di.5
                @Override // java.util.Comparator
                public final /* synthetic */ int compare(String str2, String str3) {
                    return ka.m7418(str2, str3);
                }
            });
            f1713 = (f1712 + 89) % 128;
            String str2 = null;
            for (String str3 : arrayList) {
                if (ka.m7418(str, str3) >= 0) {
                    int i10 = f1712 + ErrorReason.ERROR_REASON_WAS_EXPIRED_VALUE;
                    f1713 = i10 % 128;
                    if (i10 % 2 == 0) {
                        str2 = mapM7429.get(str3);
                        int i11 = 27 / 0;
                    } else {
                        str2 = mapM7429.get(str3);
                    }
                }
                f1712 = (f1713 + 81) % 128;
            }
            this.f1722 = str2;
            f1712 = (f1713 + 5) % 128;
        }
        String str4 = this.f1722;
        int i12 = f1713 + 69;
        f1712 = i12 % 128;
        if (i12 % 2 != 0) {
            int i13 = 1 / 0;
        }
        return str4;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final String m6549() {
        int i10 = f1712 + 103;
        f1713 = i10 % 128;
        if (i10 % 2 != 0) {
            return this.f1727;
        }
        throw null;
    }
}
