package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.PointF;
import android.media.AudioTrack;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.ironsource.adqualitysdk.sdk.i.gh;
import com.ironsource.adqualitysdk.sdk.i.gr;
import com.ironsource.adqualitysdk.sdk.i.gs;
import com.ironsource.adqualitysdk.sdk.i.gz;
import com.ironsource.adqualitysdk.sdk.i.hb;
import com.vungle.ads.internal.protos.Sdk;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public final class ay {

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    private static int f598 = 1;

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    private static int f599;

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    private static char f600;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static List<String> f601;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static Map<String, List<? extends gl>> f602;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static long f603;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static int[] f604;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static int f605;

    static {
        m5263();
        f601 = Arrays.asList(m5265("浗㑱畏儷鶴힌앪塕냽璾嚢쐗︑ݫ", (char) (TextUtils.getOffsetBefore("", 0) + 15672), "ꛐ燫觶輫", View.getDefaultSize(0, 0), "띶붔㢗瘽").intern(), m5266(new int[]{1011876995, 1755025523, 570410443, -1693755027, 1669405601, -1494109948}, 10 - MotionEvent.axisFromString("")).intern(), m5266(new int[]{1011876995, 1755025523, 570410443, -1693755027, -1094717071, 1951811801, -195398625, -1790300792}, (-16777201) - Color.rgb(0, 0, 0)).intern());
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(m5265("\uda0d⨳书\ue2e6쯣", (char) (25652 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1))), "ꛐ燫觶輫", (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 599359228, "ﳣ륾㌣핤").intern(), m5268(new ft()));
        linkedHashMap.put(m5266(new int[]{-724581756, 1375461522, 1922846181, -1328140297, -1354283936, 1308715604}, 8 - TextUtils.indexOf((CharSequence) "", '0', 0, 0)).intern(), m5268(new fy()));
        linkedHashMap.put(m5266(new int[]{940453686, 660105008, 2086937422, 858004578}, (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 8).intern(), m5268(new gb()));
        linkedHashMap.put(m5265("\ue027临\uf847鈾ࣁ\uece4消彾鰈", (char) (ViewConfiguration.getPressedStateDuration() >> 16), "ꛐ燫觶輫", (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) - 591299482, "昢셼凜꒺").intern(), m5268(new gh.c(), new gh.b()));
        linkedHashMap.put(m5266(new int[]{-1377246396, -1415713708, 194306425, 1350102590, 1823173703, -30036629}, (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) + 11).intern(), m5268(new gf()));
        linkedHashMap.put(m5266(new int[]{-71682422, 1945705772, -1037217228, 489113767, -61030504, 872010975}, 10 - (ViewConfiguration.getScrollDefaultDelay() >> 16)).intern(), m5268(new gd()));
        linkedHashMap.put(m5266(new int[]{-735441602, 1982998298, 1832658899, 1802300210}, (ViewConfiguration.getTouchSlop() >> 8) + 8).intern(), m5268(new gg()));
        linkedHashMap.put(m5265("⚦餮짷鮉탚᳭浒", (char) (ViewConfiguration.getTapTimeout() >> 16), "ꛐ燫觶輫", View.MeasureSpec.getMode(0) + 1527586103, "㜗ഝ蝛醳").intern(), m5268(new ge()));
        linkedHashMap.put(m5266(new int[]{-912108714, -1875645272, 1537623061, -2115125616}, 5 - TextUtils.indexOf((CharSequence) "", '0')).intern(), m5268(new gm()));
        linkedHashMap.put(m5265("\u0d50ᚐ\udf06玍\u0c91皚", (char) (29306 - TextUtils.getTrimmedLength("")), "ꛐ燫觶輫", Color.blue(0), "⸒ᤅ窘൲").intern(), m5268(new gk()));
        linkedHashMap.put(m5266(new int[]{394583598, 954496482, 1945763535, -894788729}, TextUtils.getOffsetBefore("", 0) + 6).intern(), m5268(new gj()));
        linkedHashMap.put(m5265("鈉\ue584ᣵ齩讬栩埉\u0e66賮쎞挵", (char) ExpandableListView.getPackedPositionGroup(0L), "ꛐ燫觶輫", (-959984845) - ImageFormat.getBitsPerPixel(0), "㑠쟋姆쪑").intern(), m5268(new gi()));
        linkedHashMap.put(m5266(new int[]{734841282, 901025051, 94339580, 645975308, 435345034, -1462329213}, (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) + 9).intern(), m5268(new gp()));
        linkedHashMap.put(m5266(new int[]{-1678735940, -57146794}, 4 - View.MeasureSpec.getSize(0)).intern(), m5268(new gq()));
        linkedHashMap.put(m5266(new int[]{-648002793, -89750434, 315219111, -1425948728, -932060719, 904800383}, Color.alpha(0) + 9).intern(), m5268(new gr.a(), new gr.b()));
        linkedHashMap.put(m5265("\ue23f䮔푭䮄ᛞ졼", (char) ((ViewConfiguration.getScrollDefaultDelay() >> 16) + 16664), "ꛐ燫觶輫", ExpandableListView.getPackedPositionType(0L), "쑟敟ᣢแ").intern(), m5268(new go()));
        linkedHashMap.put(m5265("᩹䜸죗♶빐⾜겿신", (char) KeyEvent.normalizeMetaState(0), "ꛐ燫觶輫", ((byte) KeyEvent.getModifierMetaStateMask()) + 1, "㊰ซ浹ㅾ").intern(), m5268(new gn()));
        linkedHashMap.put(m5266(new int[]{193146395, -1710476674, 1792236594, -1019435908}, View.MeasureSpec.getMode(0) + 5).intern(), m5268(new gs(), new gs.d()));
        linkedHashMap.put(m5265("돮ꯋ\uef63\ue9b8젷\ue21eṲ捽篋", (char) ((-1) - TextUtils.indexOf((CharSequence) "", '0', 0, 0)), "ꛐ燫觶輫", TextUtils.lastIndexOf("", '0') - 1561839299, "㱦\ue839ຢ\ue999").intern(), m5268(new gw()));
        linkedHashMap.put(m5266(new int[]{1312670071, -1183640972, -774272739, 1436506794}, 6 - (ViewConfiguration.getLongPressTimeout() >> 16)).intern(), m5268(new gu()));
        linkedHashMap.put(m5266(new int[]{-1469345811, -2065365834, 906213810, 739565214, -1201464537, -183582929}, 12 - Color.red(0)).intern(), m5268(new gv()));
        linkedHashMap.put(m5265("騸\ue3e2\uf56a㸶㚇䰛", (char) ((ViewConfiguration.getDoubleTapTimeout() >> 16) + 22512), "ꛐ燫觶輫", (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)), "⽲긧\uf001\ue457").intern(), m5268(new gt()));
        linkedHashMap.put(m5265("脷깧쟾剿ɩ\ue361ࡡ", (char) TextUtils.indexOf("", "", 0), "ꛐ燫觶輫", (ViewConfiguration.getPressedStateDuration() >> 16) + 943980049, "ᅶ䏾댸崜").intern(), m5268(new ha()));
        linkedHashMap.put(m5266(new int[]{-2021179313, -1562750898, 1177383927, -1789474280}, TextUtils.indexOf((CharSequence) "", '0', 0, 0) + 9).intern(), m5268(new hb(), new hb.e()));
        linkedHashMap.put(m5266(new int[]{-658590288, -514339831, -724757988, 2022134125}, 5 - ((byte) KeyEvent.getModifierMetaStateMask())).intern(), m5268(new gz.e(), new gz.b()));
        linkedHashMap.put(m5265("麀\ue6bbnꍊ᭳簈", (char) (Color.rgb(0, 0, 0) + 16789311), "ꛐ燫觶輫", (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) - 1, "죴럓㾝霯").intern(), m5268(new gy()));
        f602 = Collections.unmodifiableMap(linkedHashMap);
        int i10 = f599 + 35;
        f598 = i10 % 128;
        if (i10 % 2 == 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    static void m5263() {
        f604 = new int[]{87595254, -293863676, -664944252, -1020046155, -950741321, 303640707, -1258792999, 1314157361, -1086301681, 205934557, -349607635, -2077553012, 1755016250, 1921630593, 10088948, 1655895828, 1746487977, -618299283};
        f603 = -8130253010721069360L;
        f605 = 0;
        f600 = (char) 0;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    static gl m5264() {
        ga gaVar = new ga();
        int i10 = f599 + 23;
        f598 = i10 % 128;
        if (i10 % 2 != 0) {
            return gaVar;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static List<? extends gl> m5268(gl... glVarArr) {
        f599 = (f598 + 17) % 128;
        List<? extends gl> listAsList = Arrays.asList(glVarArr);
        f598 = (f599 + Sdk.SDKError.Reason.ASSET_FAILED_STATUS_CODE_VALUE) % 128;
        return listAsList;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    static String m5270() {
        f599 = (f598 + 105) % 128;
        String strIntern = m5266(new int[]{256851567, 515325192, -914066730, 437764589, -91286093, 1407466589, 1361435451, 958076220}, Color.green(0) + 15).intern();
        int i10 = f598 + 27;
        f599 = i10 % 128;
        if (i10 % 2 == 0) {
            return strIntern;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    static List<gl> m5271() {
        List<gl> listAsList = Arrays.asList(new fz(), new gc(), new fw());
        f599 = (f598 + 73) % 128;
        return listAsList;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    static Map<String, List<gl>> m5272() {
        ArrayList arrayList = new ArrayList(f602.keySet());
        HashMap map = new HashMap();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            int i10 = f598 + 59;
            f599 = i10 % 128;
            if (i10 % 2 != 0) {
                f602.get((String) it.next());
                throw null;
            }
            String str = (String) it.next();
            List<? extends gl> list = f602.get(str);
            if (list != null) {
                ArrayList arrayList2 = new ArrayList();
                for (gl glVar : list) {
                    if (m5269(glVar)) {
                        int i11 = f599 + 55;
                        f598 = i11 % 128;
                        if (i11 % 2 == 0) {
                            arrayList2.add(glVar);
                            int i12 = 53 / 0;
                        } else {
                            arrayList2.add(glVar);
                        }
                    }
                }
                map.put(str, arrayList2);
            }
            f598 = (f599 + 75) % 128;
        }
        return map;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    static List<String> m5267() {
        int i10 = f598;
        List<String> list = f601;
        int i11 = i10 + Sdk.SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE;
        f599 = i11 % 128;
        if (i11 % 2 == 0) {
            return list;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public static boolean m5269(gl glVar) {
        int i10 = f599 + 39;
        f598 = i10 % 128;
        try {
            if (i10 % 2 != 0) {
                if (Prode.m4831()) {
                    glVar.mo6790();
                    f598 = (f599 + 33) % 128;
                    return true;
                }
                Class.forName(glVar.mo6788());
                return true;
            }
            Prode.m4831();
            throw null;
        } catch (Throwable unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static String m5266(int[] iArr, int i10) {
        String str;
        synchronized (e.f1914) {
            try {
                char[] cArr = new char[4];
                char[] cArr2 = new char[iArr.length << 1];
                int[] iArr2 = (int[]) f604.clone();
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

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static String m5265(String str, char c10, String str2, int i10, String str3) {
        String str4;
        Object charArray = str3;
        if (str3 != null) {
            charArray = str3.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        Object charArray2 = str2;
        if (str2 != null) {
            charArray2 = str2.toCharArray();
        }
        char[] cArr2 = (char[]) charArray2;
        Object charArray3 = str;
        if (str != null) {
            charArray3 = str.toCharArray();
        }
        char[] cArr3 = (char[]) charArray3;
        synchronized (j.f2655) {
            try {
                char[] cArr4 = (char[]) cArr.clone();
                char[] cArr5 = (char[]) cArr2.clone();
                cArr4[0] = (char) (c10 ^ cArr4[0]);
                cArr5[2] = (char) (cArr5[2] + ((char) i10));
                int length = cArr3.length;
                char[] cArr6 = new char[length];
                j.f2657 = 0;
                while (true) {
                    int i11 = j.f2657;
                    if (i11 < length) {
                        int i12 = (i11 + 2) % 4;
                        int i13 = (i11 + 3) % 4;
                        int i14 = cArr4[i11 % 4] * 32718;
                        char c11 = cArr5[i12];
                        char c12 = (char) ((i14 + c11) % 65535);
                        j.f2656 = c12;
                        cArr5[i13] = (char) (((cArr4[i13] * 32718) + c11) / 65535);
                        cArr4[i13] = c12;
                        int i15 = j.f2657;
                        cArr6[i15] = (char) (((((long) (c12 ^ cArr3[i15])) ^ f603) ^ ((long) f605)) ^ ((long) f600));
                        j.f2657 = i15 + 1;
                    } else {
                        str4 = new String(cArr6);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return str4;
    }
}
