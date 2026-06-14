package com.ironsource.adqualitysdk.sdk.i;

import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.ViewConfiguration;
import java.io.UnsupportedEncodingException;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public final class da extends cy {

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    private static int f1648 = 1;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static int f1649 = 0;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static char[] f1650 = {363, 408, 405, 326, 393, 395, 391, 410, 399, 404, 397, 413, 398, 409, 394, 402};

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static boolean f1651 = true;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static int f1652 = 294;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static boolean f1653 = true;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public static boolean m6441(List<Object> list) {
        int i10 = f1648 + 35;
        f1649 = i10 % 128;
        if (i10 % 2 == 0 ? kd.m7464(cy.m6435(list, 0, Object.class), (String) cy.m6435(list, 1, String.class), (List<Object>) cy.m6435(list, 2, List.class)) == null : kd.m7464(cy.m6435(list, 1, Object.class), (String) cy.m6435(list, 0, String.class), (List<Object>) cy.m6435(list, 4, List.class)) == null) {
            return false;
        }
        int i11 = f1648 + 39;
        f1649 = i11 % 128;
        if (i11 % 2 == 0) {
            return true;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public static Object m6442(cq cqVar, List<Object> list) {
        List list2;
        Class cls = (Class) cy.m6435(list, 0, Class.class);
        List arrayList = new ArrayList();
        if (list.size() > 1) {
            arrayList = (List) cy.m6435(list, 1, List.class);
        }
        if (list.size() > 2) {
            int i10 = f1649 + 17;
            f1648 = i10 % 128;
            list2 = (List) (i10 % 2 == 0 ? cy.m6435(list, 4, List.class) : cy.m6435(list, 2, List.class));
        } else {
            list2 = null;
        }
        try {
            if (list2 == null) {
                return kd.m7455(cls, (List<Object>) arrayList);
            }
            Class[] clsArr = new Class[list2.size()];
            list2.toArray(clsArr);
            return kd.m7462(cls, (List<Object>) arrayList, clsArr);
        } catch (Exception e10) {
            String strM6208 = cqVar.m6277().m6208();
            StringBuilder sb2 = new StringBuilder();
            String string = "";
            sb2.append(m6440(null, 126 - TextUtils.indexOf((CharSequence) "", '0'), null, "\u0084\u008c\u0086\u008a\u0084\u008b\u008a\u0089\u0088\u0087\u0086\u0082\u0085\u0084\u0082\u0083\u0082\u0082\u0081").intern());
            sb2.append(cls.getName());
            sb2.append(m6440(null, ((byte) KeyEvent.getModifierMetaStateMask()) + 128, null, "\u0084\u008e\u008b\u0082\u0087\u0084\u008d\u0088\u0089\u008c\u0084").intern());
            sb2.append(arrayList);
            if (list2 != null) {
                StringBuilder sb3 = new StringBuilder();
                sb3.append(m6440(null, 127 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24), null, "\u0084\u008e\u0086\u008e\u008e\u0087\u0090\u0085\u0084\u008f\u008a\u0087\u0084").intern());
                sb3.append(list2);
                string = sb3.toString();
            }
            sb2.append(string);
            co.m6212(strM6208, sb2.toString(), e10);
            f1649 = (f1648 + 99) % 128;
            return null;
        }
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public static Class m6443(List<Object> list) {
        f1648 = (f1649 + 69) % 128;
        Class<?> cls = Array.newInstance((Class<?>) cy.m6435(list, 0, Class.class), 0).getClass();
        int i10 = f1648 + 75;
        f1649 = i10 % 128;
        if (i10 % 2 != 0) {
            int i11 = 4 / 0;
        }
        return cls;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public static char m6444(List<Object> list) {
        int i10 = f1648 + 103;
        f1649 = i10 % 128;
        int i11 = i10 % 2;
        char cIntValue = (char) ((Number) cy.m6435(list, 0, Number.class)).intValue();
        f1648 = (f1649 + 99) % 128;
        return cIntValue;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static String m6440(String str, int i10, int[] iArr, String str2) throws UnsupportedEncodingException {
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
                char[] cArr2 = f1650;
                int i11 = f1652;
                if (f1653) {
                    int length = bArr.length;
                    m.f2968 = length;
                    char[] cArr3 = new char[length];
                    m.f2970 = 0;
                    while (m.f2970 < m.f2968) {
                        int i12 = m.f2970;
                        int i13 = m.f2968 - 1;
                        int i14 = m.f2970;
                        cArr3[i12] = (char) (cArr2[bArr[i13 - i14] + i10] - i11);
                        m.f2970 = i14 + 1;
                    }
                    return new String(cArr3);
                }
                if (f1651) {
                    int length2 = cArr.length;
                    m.f2968 = length2;
                    char[] cArr4 = new char[length2];
                    m.f2970 = 0;
                    while (m.f2970 < m.f2968) {
                        int i15 = m.f2970;
                        int i16 = m.f2968 - 1;
                        int i17 = m.f2970;
                        cArr4[i15] = (char) (cArr2[cArr[i16 - i17] - i10] - i11);
                        m.f2970 = i17 + 1;
                    }
                    return new String(cArr4);
                }
                int length3 = iArr.length;
                m.f2968 = length3;
                char[] cArr5 = new char[length3];
                m.f2970 = 0;
                while (m.f2970 < m.f2968) {
                    int i18 = m.f2970;
                    int i19 = m.f2968 - 1;
                    int i20 = m.f2970;
                    cArr5[i18] = (char) (cArr2[iArr[i19 - i20] - i10] - i11);
                    m.f2970 = i20 + 1;
                }
                return new String(cArr5);
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
