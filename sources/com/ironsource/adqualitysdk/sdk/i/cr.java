package com.ironsource.adqualitysdk.sdk.i;

import android.text.TextUtils;
import io.bidmachine.protobuf.ErrorReason;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public final class cr extends cy {

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    private static int f1510 = 1;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static char f1511 = 13031;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static char f1512 = 64896;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static char f1513 = 40531;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static int f1514 = 0;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static char f1515 = 38159;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public static Object m6333(cq cqVar, List<Object> list) {
        boolean z10;
        JSONObject jSONObject;
        boolean zBooleanValue = false;
        String str = (String) cy.m6435(list, 0, String.class);
        StringBuilder sb2 = new StringBuilder();
        sb2.append(cqVar.m6274());
        sb2.append(m6334("듬善", TextUtils.getOffsetBefore("", 0) + 1).intern());
        sb2.append(Integer.toHexString(str.hashCode()));
        String string = sb2.toString();
        Throwable th = (Throwable) cy.m6435(list, 1, Throwable.class);
        if (list.size() > 2) {
            if (cy.m6434(list, 2, JSONObject.class)) {
                f1510 = (f1514 + ErrorReason.ERROR_REASON_WAS_EXPIRED_VALUE) % 128;
                JSONObject jSONObject2 = (JSONObject) cy.m6435(list, 2, JSONObject.class);
                if (list.size() > 3) {
                    f1514 = (f1510 + 41) % 128;
                    if (cy.m6434(list, 3, Boolean.class)) {
                        int i10 = f1514 + 75;
                        f1510 = i10 % 128;
                        zBooleanValue = ((Boolean) (i10 % 2 == 0 ? cy.m6435(list, 2, Boolean.class) : cy.m6435(list, 3, Boolean.class))).booleanValue();
                    }
                }
                z10 = zBooleanValue;
                jSONObject = jSONObject2;
            } else {
                if (cy.m6434(list, 2, Boolean.class)) {
                    f1514 = (f1510 + 95) % 128;
                    zBooleanValue = ((Boolean) cy.m6435(list, 2, Boolean.class)).booleanValue();
                }
                z10 = zBooleanValue;
                jSONObject = null;
            }
            jz.m7382(cqVar.m6274(), str, string, th, jSONObject, z10);
        } else {
            jz.m7382(cqVar.m6274(), str, string, th, null, false);
        }
        return null;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static String m6334(String str, int i10) {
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
                            char c12 = (char) (c10 - (((c11 + i12) ^ ((c11 << 4) + f1511)) ^ ((c11 >>> 5) + f1513)));
                            cArr3[1] = c12;
                            cArr3[0] = (char) (c11 - (((c12 >>> 5) + f1515) ^ ((c12 + i12) ^ ((c12 << 4) + f1512))));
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
}
