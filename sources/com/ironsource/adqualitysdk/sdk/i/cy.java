package com.ironsource.adqualitysdk.sdk.i;

import android.os.SystemClock;
import android.widget.ExpandableListView;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class cy {

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static int[] f1643 = {506827806, -535039550, 1441100167, 1140242277, -1837624461, -275915916, 503686712, -1513404282, -1865574885, -122497183, -838327571, -1088991280, -1807012071, 595390600, -499124487, -419061039, -1906375713, -1928805388};

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static int f1644 = 0;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static int f1645 = 1;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static String m6432(int[] iArr, int i10) {
        String str;
        synchronized (e.f1914) {
            try {
                char[] cArr = new char[4];
                char[] cArr2 = new char[iArr.length << 1];
                int[] iArr2 = (int[]) f1643.clone();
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
    protected static List<Object> m6433(List<Object> list, int i10) {
        ArrayList arrayList = new ArrayList();
        if (list.size() <= i10) {
            return arrayList;
        }
        f1645 = (f1644 + 63) % 128;
        if (!m6434(list, i10, List.class)) {
            return arrayList;
        }
        f1644 = (f1645 + 53) % 128;
        return (List) m6435(list, i10, List.class);
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    protected static <T> boolean m6434(List<Object> list, int i10, Class<T> cls) {
        f1645 = (f1644 + 61) % 128;
        Object obj = list.get(i10);
        if (obj != null) {
            f1644 = (f1645 + 41) % 128;
            if (!cls.isAssignableFrom(obj.getClass())) {
                return false;
            }
        }
        f1644 = (f1645 + 27) % 128;
        return true;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public static <T> T m6435(List<Object> list, int i10, Class<T> cls) {
        f1645 = (f1644 + 17) % 128;
        T t10 = (T) list.get(i10);
        if (t10 == null || cls.isAssignableFrom(t10.getClass())) {
            f1644 = (f1645 + 21) % 128;
            return t10;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(m6432(new int[]{2020301138, -1774231156, 300567018, -951055016, -2114210597, -1582605282}, 13 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1))).intern());
        sb2.append(t10.getClass().getName());
        sb2.append(m6432(new int[]{-172051774, 327334835}, (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) + 5).intern());
        sb2.append(cls.getName());
        throw new ClassCastException(sb2.toString());
    }
}
