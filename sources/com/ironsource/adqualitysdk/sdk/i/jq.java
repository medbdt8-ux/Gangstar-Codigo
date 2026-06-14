package com.ironsource.adqualitysdk.sdk.i;

import android.content.Context;
import android.graphics.ImageFormat;
import android.os.Build;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.ironsource.adqualitysdk.sdk.IronSourceAdQuality;
import io.bidmachine.protobuf.ErrorReason;
import java.util.Calendar;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public class jq {

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    private static int f2838 = 0;

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    private static int f2839 = 1;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static int[] f2840 = {-1002135441, 716479370, 1484187012, -268231618, 1423336498, -1902853173, 1332256529, 470745058, 700633296, -1849375471, -1245054354, 1484596451, 2043569492, 1914998440, 521599136, 975803658, 1279478171, -441116359};

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static long f2841 = 6139161461262252527L;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private long f2842;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private Context f2843;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private ar f2844;

    public jq(Context context, ar arVar, long j10) {
        this.f2843 = context;
        this.f2844 = arVar;
        this.f2842 = j10;
        new gr(context);
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static String m7305(String str, int i10) {
        String str2;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (h.f2260) {
            try {
                char[] cArrM6828 = h.m6828(f2841, cArr, i10);
                h.f2262 = 4;
                while (true) {
                    int i11 = h.f2262;
                    if (i11 < cArrM6828.length) {
                        h.f2261 = i11 - 4;
                        cArrM6828[h.f2262] = (char) (((long) (cArrM6828[r1] ^ cArrM6828[r1 % 4])) ^ (((long) h.f2261) * f2841));
                        h.f2262++;
                    } else {
                        str2 = new String(cArrM6828, 4, cArrM6828.length - 4);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return str2;
    }

    /* JADX INFO: renamed from: ﻐ */
    public JSONObject mo4992(JSONObject jSONObject, boolean z10, boolean z11, boolean z12) throws JSONException {
        JSONObject jSONObjectM7436 = kb.m7436(jSONObject == null ? new JSONObject() : jSONObject);
        jSONObjectM7436.put(m7305("鉼䆦䔠瘝鈝령뚎鮛疥ꁴ", (ViewConfiguration.getTapTimeout() >> 16) + 1).intern(), this.f2844.m5146());
        String strM5141 = this.f2844.m5141();
        if (!TextUtils.isEmpty(strM5141)) {
            jSONObjectM7436.put(m7305("\ue5e8欈䚬♽\ue581銔딀쯓", TextUtils.indexOf("", "", 0) + 1).intern(), strM5141);
        }
        if (z11) {
            int i10 = f2839 + 77;
            int i11 = i10 % 128;
            f2838 = i11;
            if (i10 % 2 == 0 ? this.f2842 > 0 : this.f2842 > 1) {
                f2839 = (i11 + 13) % 128;
                jSONObjectM7436.put(m7304(new int[]{792267074, -120621771}, ((byte) KeyEvent.getModifierMetaStateMask()) + 5).intern(), this.f2842);
            }
            jSONObjectM7436.put(m7304(new int[]{-354680387, -872686579, -1711739825, 1943402905}, ImageFormat.getBitsPerPixel(0) + 6).intern(), this.f2844.m5138());
            jSONObjectM7436.put(m7305("\ude94\u1738.넯\udef0\ueebe\uf384", 1 - TextUtils.indexOf("", "", 0, 0)).intern(), this.f2844.m5133());
            jSONObjectM7436.put(m7304(new int[]{268825065, -1232583278}, 3 - TextUtils.getTrimmedLength("")).intern(), this.f2844.m5145());
            jSONObjectM7436.put(m7305("蒙뼕ी눜蓬䚙", (ViewConfiguration.getKeyRepeatDelay() >> 16) + 1).intern(), this.f2844.m5140());
            jSONObjectM7436.put(m7305("\udf69䷋玚➩\udf1d둞", (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1))).intern(), ((double) Calendar.getInstance().getTimeZone().getRawOffset()) / 3600000.0d);
            jSONObjectM7436.put(m7304(new int[]{-833160951, -1590474378, -1314201544, 1346155986}, (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 4).intern(), IronSourceAdQuality.getSDKVersion());
            jSONObjectM7436.put(m7305("瘅∹쬟ꨪ癱", -((byte) KeyEvent.getModifierMetaStateMask())).intern(), jv.m7341());
            jSONObjectM7436.put(m7305("忯쳼╤挀徂㕼훞躨렿", 1 - TextUtils.indexOf("", "")).intern(), Build.MODEL);
            jSONObjectM7436.put(m7305("\ufddc実脬\uf6f0ﶱꈑ犜ᭈᨆ멕嫕⌍㋑銊䈟䯇", (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1))).intern(), Build.MANUFACTURER);
            jSONObjectM7436.put(m7305("峪孵䷥隿岚ꋶ빚笆묰몱阍䍛", -((byte) KeyEvent.getModifierMetaStateMask())).intern(), m7305("䦺谛緭얆䧛疚蹗⠹깩淙ꘓ", 1 - TextUtils.getTrimmedLength("")).intern());
            jSONObjectM7436.put(m7304(new int[]{1149779545, 1227981707}, TextUtils.indexOf("", "", 0, 0) + 3).intern(), jx.m7354());
            jv.m7342(this.f2843, jSONObjectM7436);
            jx.m7352(this.f2843, jSONObjectM7436);
            jx.m7365(this.f2843, jSONObjectM7436, z12);
            jx.m7363(jSONObjectM7436);
            jx.m7358(jSONObjectM7436);
            jSONObjectM7436.put(m7305("鿭≱캨୮龃\udbe9㴗\ue6d5", -((byte) KeyEvent.getModifierMetaStateMask())).intern(), z10);
            jx.m7357(this.f2843, jSONObjectM7436);
            jx.m7366(jSONObjectM7436);
            try {
                JSONObject jSONObject2 = new JSONObject(this.f2844.m5132());
                jSONObject2.remove(m7305("➧♴퇩왃⟆\udfff≆⯑쁲잱ਚᎾ\ue880\uef71ዓ筩郱", 1 - ExpandableListView.getPackedPositionGroup(0L)).intern());
                if (jSONObject2.length() > 0) {
                    jSONObjectM7436.putOpt(m7304(new int[]{-767472040, -789646213}, 5 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1))).intern(), jSONObject2);
                    f2838 = (f2839 + ErrorReason.ERROR_REASON_WAS_EXPIRED_VALUE) % 128;
                }
            } catch (Exception e10) {
                k.m7410(m7304(new int[]{-1149357418, 1700373390, 2090024576, 314897929, 1346208570, -1310690070, 2093259950, -1334537273, -1022374246, 316923821, -306122049, 269291076, -1314201544, 1346155986}, 24 - TextUtils.lastIndexOf("", '0')).intern(), m7305("⍚ឮ㽻➤⌟\uee33쳗쨆쒔\uf625\ue480\uf249\uec46\udea0ﱃ骆鑎ꛠ鐌苑뷋轑귑ꭸꖂ靔䗑厷䵁羖嵓箱甊䟒留搰Ọ\u2004ຫ౽", 1 - (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1))).intern(), e10);
            }
        }
        return jSONObjectM7436;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final ar m7306() {
        int i10 = f2838 + 71;
        f2839 = i10 % 128;
        if (i10 % 2 != 0) {
            return this.f2844;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static String m7304(int[] iArr, int i10) {
        String str;
        synchronized (e.f1914) {
            try {
                char[] cArr = new char[4];
                char[] cArr2 = new char[iArr.length << 1];
                int[] iArr2 = (int[]) f2840.clone();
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
}
