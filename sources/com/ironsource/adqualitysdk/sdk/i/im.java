package com.ironsource.adqualitysdk.sdk.i;

import android.content.Context;
import android.content.Intent;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public final class im {

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    private static int f2564 = 0;

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    private static int f2565 = 1;

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    private static char f2566;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static Map<String, Integer> f2567;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static Map<String, Object> f2568;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static int f2569;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static Map<String, Integer> f2570;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static long f2571;

    static {
        m7098();
        f2568 = new HashMap();
        f2570 = new HashMap();
        f2567 = new HashMap();
        f2565 = (f2564 + 7) % 128;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    static void m7098() {
        f2571 = 0L;
        f2569 = 0;
        f2566 = (char) 45983;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static String m7099(String str, char c10, String str2, int i10, String str3) {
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
                        cArr6[i15] = (char) (((((long) (c12 ^ cArr3[i15])) ^ f2571) ^ ((long) f2569)) ^ ((long) f2566));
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

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static void m7100(Context context, String str, JSONObject jSONObject, Object... objArr) {
        ig.m7072(context).m7075(new Intent(str).putExtra(ii.f2497, jSONObject.toString()));
        f2565 = (f2564 + 89) % 128;
    }
}
