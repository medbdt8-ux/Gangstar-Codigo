package com.ironsource.adqualitysdk.sdk.i;

import android.content.Context;
import android.graphics.PointF;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewConfiguration;
import com.ironsource.adqualitysdk.sdk.i.jd;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public final class iv {

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    private static int f2583 = 0;

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    private static long f2584 = 0;

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    private static int f2585 = 1;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static String f2586;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private List<Runnable> f2587 = new ArrayList();

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private jc f2588;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private String f2589;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private ix f2590;

    static {
        m7115();
        f2586 = m7112("ᆽᆙ剻私㟕몄悎㡷뿹诽㋎許䶁헮蓟摓ᮎ摏嘠㞦꥟똴㡖膍眐쁛診厌Ԯታ宨\u2d7a틑볨ⷉ｜惐컡\ufff3䥪ຣᢸ䇍ᣧ\udc18\uab1fጅ\ueac2橠\uf55b\ue57c䒡㠩ݯ뜔\u169f짖农ᢻ\ue04b韙\ue3b8\ueaf8누░ෑ볜థ\uf352尃อ\udffe脾\uee64", ViewConfiguration.getWindowTouchSlop() >> 8).intern();
        int i10 = f2585 + 69;
        f2583 = i10 % 128;
        if (i10 % 2 != 0) {
            int i11 = 65 / 0;
        }
    }

    public iv(Context context, ix ixVar, String str) {
        this.f2588 = new jc(context, m7112("嶙巭㓻ἃ㰥\ue3bf歐慂\uf3d4\ued2b㥸팚Ƣ댏輪㴧埏ʝ巋溇\ue54b킴㏼\ud8ee㬥ꛌ膝\u0abb", View.getDefaultSize(0, 0)).intern(), m7112("ꔨꕛﱮ힋톑䴭蛪쿞୬▽풀綘欄篗抇鎦꼤쩁뀩쁟ᷪ", (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1))).intern());
        this.f2590 = ixVar;
        this.f2589 = str;
        ap.m5057().mo5081(new av() { // from class: com.ironsource.adqualitysdk.sdk.i.iv.1
            @Override // com.ironsource.adqualitysdk.sdk.i.av
            /* JADX INFO: renamed from: ｋ */
            public final void mo4907() {
                ArrayList arrayList;
                synchronized (this) {
                    arrayList = new ArrayList(iv.m7114(iv.this));
                    iv.m7114(iv.this).clear();
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((Runnable) it.next()).run();
                }
            }
        });
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    static /* synthetic */ ix m7108(iv ivVar) {
        int i10 = f2585 + 61;
        f2583 = i10 % 128;
        int i11 = i10 % 2;
        ix ixVar = ivVar.f2590;
        if (i11 != 0) {
            int i12 = 44 / 0;
        }
        return ixVar;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private synchronized String m7110() {
        String str;
        int i10 = f2583;
        str = this.f2589;
        int i11 = i10 + 97;
        f2585 = i11 % 128;
        if (i11 % 2 == 0) {
            throw null;
        }
        return str;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    static /* synthetic */ jc m7111(iv ivVar) {
        int i10 = (f2585 + 41) % 128;
        f2583 = i10;
        jc jcVar = ivVar.f2588;
        int i11 = i10 + 99;
        f2585 = i11 % 128;
        if (i11 % 2 != 0) {
            return jcVar;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    static /* synthetic */ String m7113() {
        int i10 = f2585;
        int i11 = i10 + 63;
        f2583 = i11 % 128;
        if (i11 % 2 != 0) {
            throw null;
        }
        String str = f2586;
        int i12 = i10 + 99;
        f2583 = i12 % 128;
        if (i12 % 2 == 0) {
            return str;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    static void m7115() {
        f2584 = 5516522471654108042L;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    static /* synthetic */ void m7109(iv ivVar, jd jdVar, ip ipVar) {
        int i10 = f2583 + 5;
        f2585 = i10 % 128;
        int i11 = i10 % 2;
        ivVar.m7116(jdVar, ipVar);
        if (i11 == 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static String m7112(String str, int i10) {
        String str2;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (h.f2260) {
            try {
                char[] cArrM6828 = h.m6828(f2584, cArr, i10);
                h.f2262 = 4;
                while (true) {
                    int i11 = h.f2262;
                    if (i11 < cArrM6828.length) {
                        h.f2261 = i11 - 4;
                        cArrM6828[h.f2262] = (char) (((long) (cArrM6828[r1] ^ cArrM6828[r1 % 4])) ^ (((long) h.f2261) * f2584));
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

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    static /* synthetic */ List m7114(iv ivVar) {
        int i10 = (f2585 + 35) % 128;
        f2583 = i10;
        List<Runnable> list = ivVar.f2587;
        int i11 = i10 + 93;
        f2585 = i11 % 128;
        if (i11 % 2 != 0) {
            return list;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final String m7119(String str, String str2, ip ipVar) {
        jd.e eVar = new jd.e(str, str2);
        if (ap.m5057().mo5070().m5150()) {
            int i10 = f2585 + 9;
            f2583 = i10 % 128;
            if (i10 % 2 != 0) {
                TextUtils.isEmpty(ap.m5057().mo5070().m5151(str));
                throw null;
            }
            String strM5151 = ap.m5057().mo5070().m5151(str);
            if (TextUtils.isEmpty(strM5151)) {
                f2585 = (f2583 + 101) % 128;
                return null;
            }
            eVar = new jd.a(str, str2, strM5151);
        }
        return m7117(eVar, ipVar);
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final String m7117(final jd jdVar, final ip ipVar) {
        boolean z10;
        if (TextUtils.isEmpty(jdVar.m7210()) || TextUtils.isEmpty(jdVar.m7212())) {
            return null;
        }
        String strM7208 = jdVar.m7208();
        synchronized (this) {
            try {
                if (ap.m5057().mo5073()) {
                    z10 = true;
                } else {
                    this.f2587.add(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.iv.5
                        @Override // com.ironsource.adqualitysdk.sdk.i.it
                        /* JADX INFO: renamed from: ｋ */
                        public final void mo4866() {
                            iv.m7109(iv.this, jdVar, ipVar);
                        }
                    });
                    z10 = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z10) {
            m7116(jdVar, ipVar);
        }
        return this.f2588.m7194(strM7208);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x005f  */
    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void m7116(final com.ironsource.adqualitysdk.sdk.i.jd r12, final com.ironsource.adqualitysdk.sdk.i.ip r13) {
        /*
            r11 = this;
            java.lang.String r0 = r12.mo7211()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = r11.m7110()
            r1.append(r2)
            java.lang.String r2 = ""
            r3 = 48
            r4 = 0
            int r2 = android.text.TextUtils.lastIndexOf(r2, r3, r4, r4)
            int r2 = (-1) - r2
            java.lang.String r3 = "賫賄\uee35鼔Ԥ"
            java.lang.String r2 = m7112(r3, r2)
            java.lang.String r2 = r2.intern()
            r1.append(r2)
            r1.append(r0)
            java.lang.String r7 = r1.toString()
            java.lang.String r9 = r12.m7208()
            com.ironsource.adqualitysdk.sdk.i.ap r0 = com.ironsource.adqualitysdk.sdk.i.ap.m5057()
            boolean r0 = r0.mo5082()
            if (r0 == 0) goto L6b
            int r0 = com.ironsource.adqualitysdk.sdk.i.iv.f2583
            int r0 = r0 + 5
            int r0 = r0 % 128
            com.ironsource.adqualitysdk.sdk.i.iv.f2585 = r0
            com.ironsource.adqualitysdk.sdk.i.ap r0 = com.ironsource.adqualitysdk.sdk.i.ap.m5057()
            boolean r0 = r0.mo5086()
            if (r0 != 0) goto L5f
            int r0 = com.ironsource.adqualitysdk.sdk.i.iv.f2585
            int r0 = r0 + 45
            int r0 = r0 % 128
            com.ironsource.adqualitysdk.sdk.i.iv.f2583 = r0
            com.ironsource.adqualitysdk.sdk.i.jc r0 = r11.f2588
            java.lang.String r0 = r0.m7194(r9)
            if (r0 != 0) goto L6b
        L5f:
            com.ironsource.adqualitysdk.sdk.i.iv$4 r0 = new com.ironsource.adqualitysdk.sdk.i.iv$4
            r5 = r0
            r6 = r11
            r8 = r12
            r10 = r13
            r5.<init>()
            com.ironsource.adqualitysdk.sdk.i.jy.m7374(r0)
        L6b:
            int r12 = com.ironsource.adqualitysdk.sdk.i.iv.f2583
            int r12 = r12 + 121
            int r13 = r12 % 128
            com.ironsource.adqualitysdk.sdk.i.iv.f2585 = r13
            int r12 = r12 % 2
            if (r12 != 0) goto L7a
            r12 = 39
            int r12 = r12 / r4
        L7a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.iv.m7116(com.ironsource.adqualitysdk.sdk.i.jd, com.ironsource.adqualitysdk.sdk.i.ip):void");
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final boolean m7118(jd jdVar) {
        int i10 = f2583 + 53;
        f2585 = i10 % 128;
        if (i10 % 2 != 0) {
            if (this.f2588.m7194(jdVar.m7208()) != null) {
                return true;
            }
            f2585 = (f2583 + 17) % 128;
            return false;
        }
        this.f2588.m7194(jdVar.m7208());
        throw null;
    }
}
