package com.ironsource.adqualitysdk.sdk.i;

import android.os.Process;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.widget.ExpandableListView;
import com.ironsource.adqualitysdk.sdk.i.ap;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public final class au extends ap.AnonymousClass3 {

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static char f561 = 2;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static int f562 = 1;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static char[] f563 = {'g', 'w', 'v', 'c'};

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static int f564;

    public au(ax axVar) {
        m5093(axVar);
    }

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    public final boolean m5234() {
        f564 = (f562 + 21) % 128;
        boolean zOptBoolean = m5092().optBoolean(m5233("\u0001\u0000dd", 4 - ExpandableListView.getPackedPositionGroup(0L), (byte) (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1))).intern(), true);
        int i10 = f562 + 35;
        f564 = i10 % 128;
        if (i10 % 2 == 0) {
            return zOptBoolean;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public final int m5235() {
        int i10 = f564 + 55;
        f562 = i10 % 128;
        if (i10 % 2 != 0) {
            return m5091().m5257();
        }
        m5091().m5257();
        throw null;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final boolean m5236() {
        f562 = (f564 + 53) % 128;
        boolean zOptBoolean = m5092().optBoolean(m5233("\u0001\u0000\u0003\u0002", KeyEvent.getDeadChar(0, 0) + 4, (byte) (TextUtils.lastIndexOf("", '0') + 109)).intern(), true);
        int i10 = f562 + 45;
        f564 = i10 % 128;
        if (i10 % 2 == 0) {
            return zOptBoolean;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final List<String> m5237() {
        f562 = (f564 + 39) % 128;
        List<String> listM5258 = m5091().m5258();
        int i10 = f564 + 49;
        f562 = i10 % 128;
        if (i10 % 2 != 0) {
            return listM5258;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final int m5238() {
        int iM5261;
        int i10 = f562 + 7;
        f564 = i10 % 128;
        if (i10 % 2 != 0) {
            iM5261 = m5091().m5261();
            int i11 = 57 / 0;
        } else {
            iM5261 = m5091().m5261();
        }
        int i12 = f562 + 85;
        f564 = i12 % 128;
        if (i12 % 2 == 0) {
            return iM5261;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final List<String> m5239() {
        f562 = (f564 + 109) % 128;
        List<String> listM5260 = m5091().m5260();
        f562 = (f564 + 51) % 128;
        return listM5260;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static String m5233(String str, int i10, byte b10) {
        String str2;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (g.f2124) {
            try {
                char[] cArr2 = f563;
                char c10 = f561;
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
}
