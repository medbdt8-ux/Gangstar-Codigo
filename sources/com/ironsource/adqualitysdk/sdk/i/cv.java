package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.Color;
import android.media.AudioTrack;
import android.view.Gravity;
import android.view.View;
import io.bidmachine.protobuf.ErrorReason;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public final class cv extends cy {

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static long f1526 = 0;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static int f1527 = 0;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static char f1528 = 47137;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static int f1529 = 1;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static int f1530;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static String m6379(String str, char c10, String str2, int i10, String str3) {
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
                        cArr6[i15] = (char) (((((long) (c12 ^ cArr3[i15])) ^ f1526) ^ ((long) f1530)) ^ ((long) f1528));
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

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public final Object m6380(cq cqVar, List<Object> list) {
        cq cqVar2;
        List list2 = (List) cy.m6435(list, 0, List.class);
        try {
            du duVar = (du) cy.m6435(list, 1, du.class);
            List<Object> arrayList = new ArrayList<>();
            if (list.size() <= 2) {
                cqVar2 = cqVar;
            } else if (cy.m6434(list, 2, cq.class)) {
                cqVar2 = (cq) cy.m6435(list, 2, cq.class);
                if (list.size() > 3) {
                    arrayList = cy.m6433(list, 3);
                }
            } else {
                arrayList = cy.m6433(list, 2);
                cqVar2 = cqVar;
            }
            ArrayList arrayList2 = new ArrayList();
            for (int i10 = 0; i10 < list2.size(); i10++) {
                f1527 = (f1529 + 65) % 128;
                arrayList.add(0, list2.get(i10));
                if (duVar.m6699(cqVar2.m6272(), cqVar2, arrayList).m6631()) {
                    f1527 = (f1529 + 39) % 128;
                    arrayList2.add(list2.get(i10));
                }
                arrayList.remove(0);
            }
            f1527 = (f1529 + 97) % 128;
            return arrayList2;
        } catch (Exception e10) {
            co.m6212(cqVar.m6274(), m6379("ତ氉覅악詿ຓИ\udd01䥁蠨ﭪ秒\ueee5씹遮墦鉰弞砖텫輟嵛ꍟྭ킁枮嘪熩", (char) (Gravity.getAbsoluteGravity(0, 0) + 45699), "\u0000\u0000\u0000\u0000", View.MeasureSpec.getSize(0), "ﶣ䰻莫⎲").intern(), e10);
            return list2;
        }
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final Object m6381(cq cqVar, List<Object> list) {
        f1527 = (f1529 + 109) % 128;
        m6382(cqVar, list);
        int i10 = f1527 + 37;
        f1529 = i10 % 128;
        if (i10 % 2 != 0) {
            return null;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final Object m6382(cq cqVar, List<Object> list) {
        cq cqVar2;
        List list2 = (List) cy.m6435(list, 0, List.class);
        try {
            du duVar = (du) cy.m6435(list, 1, du.class);
            List<Object> arrayList = new ArrayList<>();
            if (list.size() <= 2) {
                cqVar2 = cqVar;
            } else if (cy.m6434(list, 2, cq.class)) {
                int i10 = f1527 + ErrorReason.ERROR_REASON_WAS_EXPIRED_VALUE;
                f1529 = i10 % 128;
                if (i10 % 2 == 0) {
                    cqVar2 = (cq) cy.m6435(list, 2, cq.class);
                    if (list.size() > 4) {
                        arrayList = cy.m6433(list, 3);
                    }
                } else {
                    cqVar2 = (cq) cy.m6435(list, 2, cq.class);
                    if (list.size() > 3) {
                        arrayList = cy.m6433(list, 3);
                    }
                }
            } else {
                arrayList = cy.m6433(list, 2);
                cqVar2 = cqVar;
            }
            ArrayList arrayList2 = new ArrayList();
            for (int i11 = 0; i11 < list2.size(); i11++) {
                f1527 = (f1529 + 27) % 128;
                arrayList.add(0, list2.get(i11));
                arrayList2.add(duVar.m6699(cqVar2.m6272(), cqVar2, arrayList).m6629());
                arrayList.remove(0);
            }
            return arrayList2;
        } catch (Exception e10) {
            co.m6212(cqVar.m6274(), m6379("⸋灒\uec07ⷧ\uf8c3䓊䯜ᙡ儊㾪\uf69b曜⡑ຘȌ犋ᠴﱢᲆ愛鈜䳅\u244f᮳❦퀛ﺦ빻袿⇂뢢ໍ榆", (char) (1 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1))), "\u0000\u0000\u0000\u0000", 626564357 - Color.red(0), "Վ墝\uda25픯").intern(), e10);
            return list2;
        }
    }
}
