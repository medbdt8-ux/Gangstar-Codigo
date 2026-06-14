package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.Color;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewConfiguration;
import com.vungle.ads.internal.protos.Sdk;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public final class aw {

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    private static int f565 = 0;

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    private static long f566 = 6789357754544726671L;

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    private static char f567 = 11330;

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    private static int f568 = 1;

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    private static char f569 = 6652;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static char f570 = 62843;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static char f571 = 20793;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private String f572;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private List<String> f573;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private c f574;

    /* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.aw$4, reason: invalid class name */
    static /* synthetic */ class AnonymousClass4 {

        /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
        static final /* synthetic */ int[] f575;

        static {
            int[] iArr = new int[c.valuesCustom().length];
            f575 = iArr;
            try {
                iArr[c.f583.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f575[c.f582.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f575[c.f586.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f575[c.f584.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    enum c {
        f583,
        f584,
        f586,
        f582;


        /* JADX INFO: renamed from: ﮉ, reason: contains not printable characters */
        private static int f576 = 1;

        /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
        private static char f577;

        /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
        private static char f578;

        /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
        private static int f579;

        /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
        private static char f580;

        /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
        private static char f581;

        static {
            m5247();
            f576 = (f579 + 23) % 128;
        }

        public static c valueOf(String str) {
            f576 = (f579 + 75) % 128;
            c cVar = (c) Enum.valueOf(c.class, str);
            f579 = (f576 + 81) % 128;
            return cVar;
        }

        /* JADX INFO: renamed from: values, reason: to resolve conflict with enum method */
        public static c[] valuesCustom() throws CloneNotSupportedException {
            int i10 = f576 + 65;
            f579 = i10 % 128;
            if (i10 % 2 != 0) {
                values().clone();
                throw null;
            }
            c[] cVarArr = (c[]) values().clone();
            int i11 = f576 + 11;
            f579 = i11 % 128;
            if (i11 % 2 == 0) {
                return cVarArr;
            }
            throw null;
        }

        /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
        static void m5247() {
            f578 = (char) 34663;
            f580 = (char) 55812;
            f577 = (char) 29964;
            f581 = (char) 41714;
        }

        /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
        private static String m5248(String str, int i10) {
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
                                char c12 = (char) (c10 - (((c11 + i12) ^ ((c11 << 4) + f578)) ^ ((c11 >>> 5) + f577)));
                                cArr3[1] = c12;
                                cArr3[0] = (char) (c11 - (((c12 >>> 5) + f580) ^ ((c12 + i12) ^ ((c12 << 4) + f581))));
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

    public aw(JSONObject jSONObject) {
        this.f574 = m5240(jSONObject.optString(m5241("⡯唶\u0b11ⱽ", 4 - (ViewConfiguration.getTapTimeout() >> 16)).intern()));
        this.f573 = m5244(jSONObject.optString(m5241("\uf8f6䍳", 2 - (ViewConfiguration.getTouchSlop() >> 8)).intern()));
        this.f572 = m5242(jSONObject.optString(m5243("ꋽ뀗蜔騋\ue914ﰐ", 4861 - View.MeasureSpec.getSize(0)).intern()));
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0071  */
    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static com.ironsource.adqualitysdk.sdk.i.aw.c m5240(java.lang.String r4) {
        /*
            int r0 = r4.hashCode()
            r1 = 92611485(0x585239d, float:1.2520342E-35)
            r2 = 1
            r3 = 2
            if (r0 == r1) goto L4f
            r1 = 93621297(0x5948c31, float:1.3969351E-35)
            if (r0 == r1) goto L35
            r1 = 96946943(0x5c74aff, float:1.8741419E-35)
            if (r0 == r1) goto L16
            goto L71
        L16:
            java.lang.String r0 = ""
            r1 = 48
            int r0 = android.text.TextUtils.lastIndexOf(r0, r1)
            r1 = 46134(0xb436, float:6.4648E-41)
            int r0 = r0 + r1
            java.lang.String r1 = "ꋪᛂ쪄빳爯"
            java.lang.String r0 = m5243(r1, r0)
            java.lang.String r0 = r0.intern()
            boolean r4 = r4.equals(r0)
            if (r4 != 0) goto L33
            goto L71
        L33:
            r4 = 0
            goto L72
        L35:
            int r0 = android.view.ViewConfiguration.getDoubleTapTimeout()
            int r0 = r0 >> 16
            int r0 = 5 - r0
            java.lang.String r1 = "㼜\uf3c1ꈼদ\u0e8bꌑ"
            java.lang.String r0 = m5241(r1, r0)
            java.lang.String r0 = r0.intern()
            boolean r4 = r4.equals(r0)
            if (r4 == 0) goto L71
            r4 = r3
            goto L72
        L4f:
            int r0 = android.view.KeyEvent.getMaxKeyCode()
            int r0 = r0 >> 16
            int r0 = r0 + 5
            java.lang.String r1 = "\ued8f셏壝ᨘ睸놝"
            java.lang.String r0 = m5241(r1, r0)
            java.lang.String r0 = r0.intern()
            boolean r4 = r4.equals(r0)
            if (r4 == 0) goto L71
            int r4 = com.ironsource.adqualitysdk.sdk.i.aw.f565
            int r4 = r4 + 15
            int r4 = r4 % 128
            com.ironsource.adqualitysdk.sdk.i.aw.f568 = r4
            r4 = r2
            goto L72
        L71:
            r4 = -1
        L72:
            if (r4 == 0) goto L8e
            if (r4 == r2) goto L7e
            if (r4 == r3) goto L7b
            com.ironsource.adqualitysdk.sdk.i.aw$c r4 = com.ironsource.adqualitysdk.sdk.i.aw.c.f583
            return r4
        L7b:
            com.ironsource.adqualitysdk.sdk.i.aw$c r4 = com.ironsource.adqualitysdk.sdk.i.aw.c.f586
            return r4
        L7e:
            com.ironsource.adqualitysdk.sdk.i.aw$c r4 = com.ironsource.adqualitysdk.sdk.i.aw.c.f584
            int r0 = com.ironsource.adqualitysdk.sdk.i.aw.f568
            int r0 = r0 + 71
            int r1 = r0 % 128
            com.ironsource.adqualitysdk.sdk.i.aw.f565 = r1
            int r0 = r0 % r3
            if (r0 != 0) goto L8c
            return r4
        L8c:
            r4 = 0
            throw r4
        L8e:
            com.ironsource.adqualitysdk.sdk.i.aw$c r4 = com.ironsource.adqualitysdk.sdk.i.aw.c.f582
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.aw.m5240(java.lang.String):com.ironsource.adqualitysdk.sdk.i.aw$c");
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static String m5242(String str) {
        int i10 = f568 + 63;
        f565 = i10 % 128;
        if (i10 % 2 != 0) {
            TextUtils.isEmpty(str);
            throw null;
        }
        if (!TextUtils.isEmpty(str) && !str.equals(m5241("億挂漵\ue4c9", 4 - (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1))).intern())) {
            return str;
        }
        f568 = (f565 + 49) % 128;
        return null;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static List<String> m5244(String str) {
        ArrayList arrayList = new ArrayList();
        if (TextUtils.isEmpty(str)) {
            return arrayList;
        }
        int i10 = f565 + 101;
        f568 = i10 % 128;
        return i10 % 2 == 0 ? Arrays.asList(str.split(m5241("ɕ⏌", 1 >> Color.alpha(1)).intern())) : Arrays.asList(str.split(m5241("ɕ⏌", Color.alpha(0) + 1).intern()));
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00ae A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00af  */
    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean m5246(java.lang.String r6) {
        /*
            r5 = this;
            int r0 = com.ironsource.adqualitysdk.sdk.i.aw.f565
            int r0 = r0 + 9
            int r0 = r0 % 128
            com.ironsource.adqualitysdk.sdk.i.aw.f568 = r0
            r0 = 2
            r1 = 0
            int[] r2 = com.ironsource.adqualitysdk.sdk.i.aw.AnonymousClass4.f575     // Catch: java.lang.Exception -> L43
            com.ironsource.adqualitysdk.sdk.i.aw$c r3 = r5.f574     // Catch: java.lang.Exception -> L43
            int r3 = r3.ordinal()     // Catch: java.lang.Exception -> L43
            r2 = r2[r3]     // Catch: java.lang.Exception -> L43
            r3 = 1
            if (r2 == r3) goto L7c
            if (r2 == r0) goto L75
            r4 = 3
            if (r2 == r4) goto L21
            r4 = 4
            if (r2 == r4) goto L55
            goto La3
        L21:
            java.util.List<java.lang.String> r2 = r5.f573     // Catch: java.lang.Exception -> L43
            int r2 = r2.size()     // Catch: java.lang.Exception -> L43
            if (r2 <= 0) goto L55
            int r2 = com.ironsource.adqualitysdk.sdk.i.aw.f568
            int r2 = r2 + 125
            int r4 = r2 % 128
            com.ironsource.adqualitysdk.sdk.i.aw.f565 = r4
            int r2 = r2 % r0
            if (r2 == 0) goto L45
            java.util.List<java.lang.String> r2 = r5.f573     // Catch: java.lang.Exception -> L43
            java.lang.Object r2 = r2.get(r3)     // Catch: java.lang.Exception -> L43
            java.lang.String r2 = (java.lang.String) r2     // Catch: java.lang.Exception -> L43
            int r6 = com.ironsource.adqualitysdk.sdk.i.ka.m7418(r6, r2)     // Catch: java.lang.Exception -> L43
            if (r6 >= 0) goto L54
            goto L53
        L43:
            r6 = move-exception
            goto L7d
        L45:
            java.util.List<java.lang.String> r2 = r5.f573     // Catch: java.lang.Exception -> L43
            java.lang.Object r2 = r2.get(r1)     // Catch: java.lang.Exception -> L43
            java.lang.String r2 = (java.lang.String) r2     // Catch: java.lang.Exception -> L43
            int r6 = com.ironsource.adqualitysdk.sdk.i.ka.m7418(r6, r2)     // Catch: java.lang.Exception -> L43
            if (r6 >= 0) goto L54
        L53:
            return r3
        L54:
            return r1
        L55:
            java.util.List<java.lang.String> r2 = r5.f573     // Catch: java.lang.Exception -> L43
            int r2 = r2.size()     // Catch: java.lang.Exception -> L43
            if (r2 <= 0) goto La3
            java.util.List<java.lang.String> r2 = r5.f573     // Catch: java.lang.Exception -> L43
            java.lang.Object r2 = r2.get(r1)     // Catch: java.lang.Exception -> L43
            java.lang.String r2 = (java.lang.String) r2     // Catch: java.lang.Exception -> L43
            int r6 = com.ironsource.adqualitysdk.sdk.i.ka.m7418(r6, r2)     // Catch: java.lang.Exception -> L43
            if (r6 < 0) goto L6c
            return r3
        L6c:
            int r6 = com.ironsource.adqualitysdk.sdk.i.aw.f568
            int r6 = r6 + 95
            int r6 = r6 % 128
            com.ironsource.adqualitysdk.sdk.i.aw.f565 = r6
            return r1
        L75:
            java.util.List<java.lang.String> r2 = r5.f573     // Catch: java.lang.Exception -> L43
            boolean r6 = r2.contains(r6)     // Catch: java.lang.Exception -> L43
            return r6
        L7c:
            return r3
        L7d:
            float r2 = android.view.ViewConfiguration.getScrollFriction()
            r3 = 0
            int r2 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            int r2 = 23 - r2
            java.lang.String r3 = "ክꌳ異埧\uf5e0敽㰐ꈷ骪륰붽\ue396\ued8f셏뜉\uef96ክꌳᆕा붡ᦿ"
            java.lang.String r2 = m5241(r3, r2)
            java.lang.String r2 = r2.intern()
            int r3 = android.view.KeyEvent.normalizeMetaState(r1)
            int r3 = 22 - r3
            java.lang.String r4 = "ၺ鷆ᄺ\ue41c\ue652⩑ꩆ셲ᜥꏭ皭ꥠ\ue7a6\ue6ff씕ຌ붽\ue396\ued8f셏뜉\uef96"
            java.lang.String r3 = m5241(r4, r3)
            java.lang.String r3 = r3.intern()
            com.ironsource.adqualitysdk.sdk.i.jz.m7384(r2, r3, r6, r1)
        La3:
            int r6 = com.ironsource.adqualitysdk.sdk.i.aw.f565
            int r6 = r6 + 69
            int r2 = r6 % 128
            com.ironsource.adqualitysdk.sdk.i.aw.f568 = r2
            int r6 = r6 % r0
            if (r6 == 0) goto Laf
            return r1
        Laf:
            r6 = 0
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.aw.m5246(java.lang.String):boolean");
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static String m5243(String str, int i10) {
        String str2;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (f.f2026) {
            try {
                f.f2028 = i10;
                char[] cArr2 = new char[cArr.length];
                f.f2027 = 0;
                while (true) {
                    int i11 = f.f2027;
                    if (i11 < cArr.length) {
                        cArr2[i11] = (char) (((long) (cArr[i11] ^ (f.f2028 * i11))) ^ f566);
                        f.f2027++;
                    } else {
                        str2 = new String(cArr2);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return str2;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static String m5241(String str, int i10) {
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
                            char c12 = (char) (c10 - (((c11 + i12) ^ ((c11 << 4) + f567)) ^ ((c11 >>> 5) + f569)));
                            cArr3[1] = c12;
                            cArr3[0] = (char) (c11 - (((c12 >>> 5) + f570) ^ ((c12 + i12) ^ ((c12 << 4) + f571))));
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

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final String m5245() {
        int i10 = (f568 + Sdk.SDKError.Reason.JSON_ENCODE_ERROR_VALUE) % 128;
        f565 = i10;
        String str = this.f572;
        f568 = (i10 + 51) % 128;
        return str;
    }
}
