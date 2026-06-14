package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.Color;
import android.os.Process;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.applovin.shadow.okio.Utf8;
import com.ironsource.adqualitysdk.sdk.i.bg;
import com.my.target.ads.Reward;
import com.my.target.common.MyTargetVersion;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public final class by extends bg {

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    private static int f1119 = 0;

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    private static int f1120 = 1;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static int f1121 = 1579380678;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static int f1122 = 4;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static int f1123 = -2093164114;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static short[] f1124;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static byte[] f1125 = {28, 35, 19, 30, 42, 12, 55, 62, 46, 57, 69, 71, 26, 71, 54, 45, 73, 69, 19, 100, 102, 108, 84, 110, 86, 114, -125, 46, 112, 95, 86, 114, 110, 60, -115, -78, -64, -67, -76, -28, -121, -64, -58, -82, -56, -80, -52, -35, -74, 111, -123, -91, -78, -87, -49, -39, -111, -58, -67, -73, -49, 87, 9, Utf8.REPLACEMENT_BYTE, 44, 41, Utf8.REPLACEMENT_BYTE, 41, 53, 53, 65, 37, 58, 89, 24, 38, 70, 83, -62, -84, -66, -90, -74, -65, -46, -99, -40, -118, -64, -83, -86, -64, -86, -74, -74, -62, -90, -69, -38, -65, -34, -73, -33, -32, 105, 35, 69, 71, 56, 87, 48, 88, 89, 81, 59, 82, 33, 78, 61, 52, 80, 76, 26, 107, -128, -90, -85, -124, -72, 61, Utf8.REPLACEMENT_BYTE, 109, 56, 58, 89, 50, 90, 91, 38, 87, 70, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0};

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    private static char f1118 = 6;

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    private static char[] f1117 = {'^', '\\', 'd', '[', '.', ']', '+', '$', 'M', 'y', 'T', 'a', 'r', 'g', 'e', 't', 'C', 'o', 'n', 'f', 'i', 'c', 'm', 'A', 'v', 'I', 'D', 'u', 's', 'l', 'R', 'w', 'L', 'P', 'V', '_'};

    public by(String str) {
        super(str);
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static String m5869(Reward reward) {
        int i10 = f1120 + 67;
        f1119 = i10 % 128;
        int i11 = i10 % 2;
        String str = reward.type;
        if (i11 != 0) {
            int i12 = 58 / 0;
        }
        int i13 = f1119 + 77;
        f1120 = i13 % 128;
        if (i13 % 2 == 0) {
            int i14 = 24 / 0;
        }
        return str;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    static /* synthetic */ String m5870(Reward reward) {
        f1120 = (f1119 + 69) % 128;
        String strM5869 = m5869(reward);
        int i10 = f1119 + 111;
        f1120 = i10 % 128;
        if (i10 % 2 == 0) {
            int i11 = 15 / 0;
        }
        return strM5869;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static String m5872(String str, int i10, byte b10) {
        String str2;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (g.f2124) {
            try {
                char[] cArr2 = f1117;
                char c10 = f1118;
                char[] cArr3 = new char[i10];
                if (i10 % 2 != 0) {
                    i10--;
                    cArr3[i10] = (char) (cArr[i10] - b10);
                }
                if (i10 > 1) {
                    g.f2130 = 0;
                    while (true) {
                        int i11 = g.f2130;
                        if (i11 >= i10) {
                            break;
                        }
                        g.f2127 = cArr[i11];
                        g.f2128 = cArr[g.f2130 + 1];
                        if (g.f2127 == g.f2128) {
                            cArr3[g.f2130] = (char) (g.f2127 - b10);
                            cArr3[g.f2130 + 1] = (char) (g.f2128 - b10);
                        } else {
                            g.f2129 = g.f2127 / c10;
                            g.f2125 = g.f2127 % c10;
                            g.f2131 = g.f2128 / c10;
                            g.f2126 = g.f2128 % c10;
                            if (g.f2125 == g.f2126) {
                                g.f2129 = ((g.f2129 + c10) - 1) % c10;
                                g.f2131 = ((g.f2131 + c10) - 1) % c10;
                                int i12 = (g.f2129 * c10) + g.f2125;
                                int i13 = (g.f2131 * c10) + g.f2126;
                                int i14 = g.f2130;
                                cArr3[i14] = cArr2[i12];
                                cArr3[i14 + 1] = cArr2[i13];
                            } else if (g.f2129 == g.f2131) {
                                g.f2125 = ((g.f2125 + c10) - 1) % c10;
                                g.f2126 = ((g.f2126 + c10) - 1) % c10;
                                int i15 = (g.f2129 * c10) + g.f2125;
                                int i16 = (g.f2131 * c10) + g.f2126;
                                int i17 = g.f2130;
                                cArr3[i17] = cArr2[i15];
                                cArr3[i17 + 1] = cArr2[i16];
                            } else {
                                int i18 = (g.f2129 * c10) + g.f2126;
                                int i19 = (g.f2131 * c10) + g.f2125;
                                int i20 = g.f2130;
                                cArr3[i20] = cArr2[i18];
                                cArr3[i20 + 1] = cArr2[i19];
                            }
                        }
                        g.f2130 += 2;
                    }
                }
                str2 = new String(cArr3);
            } catch (Throwable th) {
                throw th;
            }
        }
        return str2;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.bg
    /* JADX INFO: renamed from: ﾇ */
    final Map<String, bg.e> mo5353() {
        HashMap map = new HashMap();
        map.put(m5871((-1579380549) - Color.red(0), (short) ((-72) - ExpandableListView.getPackedPositionType(0L)), 2093164217 - (ViewConfiguration.getMinimumFlingVelocity() >> 16), (byte) ExpandableListView.getPackedPositionType(0L), 8 - MotionEvent.axisFromString("")).intern(), new bg.e() { // from class: com.ironsource.adqualitysdk.sdk.i.by.1
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                return by.m5870((Reward) list.get(0));
            }
        });
        f1119 = (f1120 + 95) % 128;
        return map;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.bg
    /* JADX INFO: renamed from: ｋ */
    public final String mo5352() {
        f1119 = (f1120 + 97) % 128;
        try {
            try {
                String str = (String) MyTargetVersion.class.getDeclaredField(m5871(TextUtils.indexOf((CharSequence) "", '0') - 1579380677, (short) ((-30) - TextUtils.indexOf((CharSequence) "", '0', 0, 0)), (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) + 2093164199, (byte) ((-1) - TextUtils.lastIndexOf("", '0')), (Process.myTid() >> 22) + 3).intern()).get(null);
                f1119 = (f1120 + 81) % 128;
                return str;
            } catch (Exception unused) {
                return null;
            }
        } catch (Exception unused2) {
            return hs.m6907().m6910().m6977(MyTargetVersion.class, m5872("\u0001\u0002\u0003\u0004\u0002\u0003\u0005\u0000\u0007\u0000\u0001\b", 12 - TextUtils.getOffsetAfter("", 0), (byte) (TextUtils.getTrimmedLength("") + 6)).intern());
        }
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static String m5871(int i10, short s10, int i11, byte b10, int i12) {
        String string;
        synchronized (o.f2973) {
            try {
                StringBuilder sb2 = new StringBuilder();
                int i13 = f1122;
                int i14 = i12 + i13;
                int i15 = i14 == -1 ? 1 : 0;
                if (i15 != 0) {
                    byte[] bArr = f1125;
                    if (bArr != null) {
                        i14 = (byte) (bArr[f1121 + i10] + i13);
                    } else {
                        i14 = (short) (f1124[f1121 + i10] + i13);
                    }
                }
                if (i14 > 0) {
                    o.f2975 = ((i10 + i14) - 2) + f1121 + i15;
                    o.f2977 = b10;
                    char c10 = (char) (i11 + f1123);
                    o.f2976 = c10;
                    sb2.append(c10);
                    o.f2978 = o.f2976;
                    o.f2974 = 1;
                    while (o.f2974 < i14) {
                        byte[] bArr2 = f1125;
                        if (bArr2 != null) {
                            int i16 = o.f2975;
                            o.f2975 = i16 - 1;
                            o.f2976 = (char) (o.f2978 + (((byte) (bArr2[i16] + s10)) ^ o.f2977));
                        } else {
                            short[] sArr = f1124;
                            int i17 = o.f2975;
                            o.f2975 = i17 - 1;
                            o.f2976 = (char) (o.f2978 + (((short) (sArr[i17] + s10)) ^ o.f2977));
                        }
                        sb2.append(o.f2976);
                        o.f2978 = o.f2976;
                        o.f2974++;
                    }
                }
                string = sb2.toString();
            } catch (Throwable th) {
                throw th;
            }
        }
        return string;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x01c4  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x036c A[PHI: r6
      0x036c: PHI (r6v5 char) = (r6v0 char), (r6v6 char) binds: [B:77:0x0418, B:65:0x036a] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.ironsource.adqualitysdk.sdk.i.bg
    /* JADX INFO: renamed from: ｋ */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    final java.lang.Class mo5351(java.lang.String r19) {
        /*
            Method dump skipped, instruction units count: 1254
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.by.mo5351(java.lang.String):java.lang.Class");
    }
}
