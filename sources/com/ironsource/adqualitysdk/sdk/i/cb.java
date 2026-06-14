package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.Color;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import com.ironsource.adqualitysdk.sdk.i.bg;
import io.presage.Presage;
import io.presage.common.PresageSdk;
import io.presage.interstitial.PresageInterstitial;
import io.presage.interstitial.PresageInterstitialCallback;
import io.presage.interstitial.optinvideo.PresageOptinVideo;
import io.presage.interstitial.optinvideo.PresageOptinVideoCallback;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public final class cb extends bg {

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static int f1226 = 1;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static int f1228;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static int[] f1225 = {951527245, 2018298865, -2081529183, 427322654, 1657412876, -1013159980, 1222473584, 2143704253, -255331983, 684524303, 912771537, 1942386243, 1375985289, 633541509, -547384024, -1626480049, 1277301615, -51892446};

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static long f1227 = 6292434231876908563L;

    public cb(String str) {
        super(str);
    }

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    static /* synthetic */ Presage m6031() {
        f1226 = (f1228 + 63) % 128;
        Presage presageM6032 = m6032();
        int i10 = f1226 + 69;
        f1228 = i10 % 128;
        if (i10 % 2 == 0) {
            return presageM6032;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    private static Presage m6032() {
        int i10 = f1226 + 59;
        f1228 = i10 % 128;
        if (i10 % 2 != 0) {
            Presage.getInstance();
            throw null;
        }
        Presage presage = Presage.getInstance();
        int i11 = f1226 + 29;
        f1228 = i11 % 128;
        if (i11 % 2 != 0) {
            int i12 = 57 / 0;
        }
        return presage;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static String m6033(String str, int i10) {
        String str2;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (h.f2260) {
            try {
                char[] cArrM6828 = h.m6828(f1227, cArr, i10);
                h.f2262 = 4;
                while (true) {
                    int i11 = h.f2262;
                    if (i11 < cArrM6828.length) {
                        h.f2261 = i11 - 4;
                        cArrM6828[h.f2262] = (char) (((long) (cArrM6828[r1] ^ cArrM6828[r1 % 4])) ^ (((long) h.f2261) * f1227));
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

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    static /* synthetic */ void m6036(PresageInterstitial presageInterstitial, PresageInterstitialCallback presageInterstitialCallback) {
        int i10 = f1228 + 35;
        f1226 = i10 % 128;
        int i11 = i10 % 2;
        m6037(presageInterstitial, presageInterstitialCallback);
        if (i11 == 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    static /* synthetic */ void m6038(PresageOptinVideo presageOptinVideo, PresageOptinVideoCallback presageOptinVideoCallback) {
        f1226 = (f1228 + 5) % 128;
        m6035(presageOptinVideo, presageOptinVideoCallback);
        f1226 = (f1228 + 49) % 128;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.bg
    /* JADX INFO: renamed from: ﻛ */
    public final String mo5406() {
        f1226 = (f1228 + 97) % 128;
        try {
            try {
                String str = (String) Class.forName(m6034(new int[]{1463536278, 1754050146, -363958385, 672874965, -1385746581, -1649958967, 908047553, -1741139150, -342364206, -1808774396, 1336637721, 598206075, -2057136216, 133618145, 844777239, 4285628, -910669428, -736922927, -569061318, 1557761510, -1264521642, 1365256711, -1388126266, 1275819611}, MotionEvent.axisFromString("") + 48).intern()).getMethod(m6033("涟擾淾퐼梨", (ViewConfiguration.getWindowTouchSlop() >> 8) + 1).intern(), null).invoke(null, null);
                int i10 = f1226 + 83;
                f1228 = i10 % 128;
                if (i10 % 2 == 0) {
                    return str;
                }
                throw null;
            } catch (Throwable unused) {
                return null;
            }
        } catch (Exception unused2) {
            return PresageSdk.getAdsSdkVersion();
        }
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.bg
    /* JADX INFO: renamed from: ﾇ */
    final Map<String, bg.e> mo5353() {
        HashMap map = new HashMap();
        map.put(m6033("椫쐔楌㉢ﾽᏯᔊ넕ਮ\uf763㮼䶇\ud9d4拚捊旜\ue1bc몗論鰐ࡸ録", 1 - Color.red(0)).intern(), new bg.e() { // from class: com.ironsource.adqualitysdk.sdk.i.cb.1
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                return cb.m6031();
            }
        });
        map.put(m6033("\ud9f5姼\ud986꾊뮕埇\ue320Ǘ韗Ő羂뮧椞Ｃ❂鏵典❪컳樎뢤໓\uf6af䉛\ue0e8瘐鹜", 1 - View.resolveSizeAndState(0, 0, 0)).intern(), new bg.e() { // from class: com.ironsource.adqualitysdk.sdk.i.cb.3
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                cb.m6036((PresageInterstitial) list.get(0), (PresageInterstitialCallback) list.get(1));
                return null;
            }
        });
        map.put(m6034(new int[]{1402527798, -789336593, -1833479103, -700545391, 1561353688, -1822169861, 729797177, -6542244, 2115880053, 1886342559, -185615707, 1413799639}, (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 20).intern(), new bg.e() { // from class: com.ironsource.adqualitysdk.sdk.i.cb.2
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                cb.m6038((PresageOptinVideo) list.get(0), (PresageOptinVideoCallback) list.get(1));
                return null;
            }
        });
        int i10 = f1228 + 33;
        f1226 = i10 % 128;
        if (i10 % 2 != 0) {
            return map;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static void m6037(PresageInterstitial presageInterstitial, PresageInterstitialCallback presageInterstitialCallback) {
        f1226 = (f1228 + 93) % 128;
        presageInterstitial.setInterstitialCallback(presageInterstitialCallback);
        f1226 = (f1228 + 1) % 128;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x01ac  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x01cd  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x01e5  */
    @Override // com.ironsource.adqualitysdk.sdk.i.bg
    /* JADX INFO: renamed from: ｋ */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    final java.lang.Class mo5351(java.lang.String r19) {
        /*
            Method dump skipped, instruction units count: 942
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.cb.mo5351(java.lang.String):java.lang.Class");
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static void m6035(PresageOptinVideo presageOptinVideo, PresageOptinVideoCallback presageOptinVideoCallback) {
        f1228 = (f1226 + 7) % 128;
        presageOptinVideo.setOptinVideoCallback(presageOptinVideoCallback);
        f1226 = (f1228 + 35) % 128;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static String m6034(int[] iArr, int i10) {
        String str;
        synchronized (e.f1914) {
            try {
                char[] cArr = new char[4];
                char[] cArr2 = new char[iArr.length << 1];
                int[] iArr2 = (int[]) f1225.clone();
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

    @Override // com.ironsource.adqualitysdk.sdk.i.bg
    /* JADX INFO: renamed from: ｋ */
    public final String mo5352() {
        String strMo5406 = mo5406();
        if (strMo5406 == null) {
            return null;
        }
        f1228 = (f1226 + 65) % 128;
        String str = strMo5406.split(m6033("\ue160䃋\ue14d㶩쨑", 1 - (ViewConfiguration.getJumpTapTimeout() >> 16)).intern())[0];
        int i10 = f1228 + 17;
        f1226 = i10 % 128;
        if (i10 % 2 != 0) {
            return str;
        }
        throw null;
    }
}
