package com.ironsource.adqualitysdk.sdk.i;

import android.content.Context;
import com.vungle.ads.internal.protos.Sdk;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public final class cn {

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    private static long f1358 = 6310790967678280160L;

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    private static int f1359 = 0;

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    private static int f1360 = 1;

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    private dp f1361;

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    private List<cq> f1362 = new ArrayList();

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private Context f1363;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private bc f1364;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private dc f1365;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private bg f1366;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private di f1367;

    public cn(Context context, di diVar, bc bcVar, dc dcVar, bg bgVar) {
        this.f1367 = diVar;
        this.f1364 = bcVar;
        this.f1365 = dcVar;
        this.f1366 = bgVar;
        this.f1363 = context.getApplicationContext();
    }

    /* JADX INFO: renamed from: ﭴ, reason: contains not printable characters */
    private synchronized List<cq> m6188() {
        int i10 = f1360 + 9;
        f1359 = i10 % 128;
        if (i10 % 2 != 0) {
            throw null;
        }
        if (this.f1362 != null) {
            return new ArrayList(this.f1362);
        }
        ArrayList arrayList = new ArrayList();
        int i11 = f1359 + 41;
        f1360 = i11 % 128;
        if (i11 % 2 != 0) {
            return arrayList;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    static /* synthetic */ List m6192(cn cnVar) {
        int i10 = f1359 + 87;
        f1360 = i10 % 128;
        int i11 = i10 % 2;
        List<cq> list = cnVar.f1362;
        if (i11 != 0) {
            return list;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﭖ, reason: contains not printable characters */
    protected final synchronized dp m6196() {
        dp dpVar;
        int i10 = f1360;
        int i11 = i10 + 55;
        f1359 = i11 % 128;
        if (i11 % 2 != 0) {
            throw null;
        }
        dpVar = this.f1361;
        f1359 = (i10 + Sdk.SDKError.Reason.INVALID_RI_ENDPOINT_VALUE) % 128;
        return dpVar;
    }

    /* JADX INFO: renamed from: ﭸ, reason: contains not printable characters */
    public final bc m6197() {
        int i10 = f1360;
        int i11 = i10 + 31;
        f1359 = i11 % 128;
        if (i11 % 2 != 0) {
            throw null;
        }
        bc bcVar = this.f1364;
        int i12 = i10 + 21;
        f1359 = i12 % 128;
        if (i12 % 2 != 0) {
            int i13 = 79 / 0;
        }
        return bcVar;
    }

    /* JADX INFO: renamed from: ﮉ, reason: contains not printable characters */
    public final synchronized boolean m6198() {
        boolean zMo5393;
        try {
            int i10 = f1360 + 11;
            f1359 = i10 % 128;
            if (i10 % 2 != 0) {
                this.f1366.mo5393();
                throw null;
            }
            zMo5393 = this.f1366.mo5393();
            int i11 = f1360 + Sdk.SDKError.Reason.ASSET_RESPONSE_DATA_ERROR_VALUE;
            f1359 = i11 % 128;
            if (i11 % 2 != 0) {
                throw null;
            }
        } catch (Throwable th) {
            throw th;
        }
        throw th;
        return zMo5393;
    }

    /* JADX INFO: renamed from: ﮌ, reason: contains not printable characters */
    public final Context m6199() {
        int i10 = f1359 + 35;
        f1360 = i10 % 128;
        if (i10 % 2 != 0) {
            return this.f1363;
        }
        int i11 = 74 / 0;
        return this.f1363;
    }

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    public final String m6200() {
        f1360 = (f1359 + 33) % 128;
        String strM6545 = this.f1367.m6545();
        int i10 = f1359 + 57;
        f1360 = i10 % 128;
        if (i10 % 2 == 0) {
            int i11 = 51 / 0;
        }
        return strM6545;
    }

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    public final String m6201() {
        f1360 = (f1359 + 81) % 128;
        String strMo5406 = this.f1366.mo5406();
        int i10 = f1360 + Sdk.SDKError.Reason.TPAT_ERROR_VALUE;
        f1359 = i10 % 128;
        if (i10 % 2 != 0) {
            int i11 = 2 / 0;
        }
        return strMo5406;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0025 A[PHI: r0
      0x0025: PHI (r0v4 java.lang.String) = (r0v3 java.lang.String), (r0v12 java.lang.String) binds: [B:8:0x0023, B:5:0x0018] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String m6202() {
        /*
            r5 = this;
            int r0 = com.ironsource.adqualitysdk.sdk.i.cn.f1360
            int r0 = r0 + 55
            int r1 = r0 % 128
            com.ironsource.adqualitysdk.sdk.i.cn.f1359 = r1
            int r0 = r0 % 2
            r1 = 0
            if (r0 == 0) goto L1b
            java.lang.String r0 = r5.m6204()
            boolean r2 = android.text.TextUtils.isEmpty(r0)
            r3 = 31
            int r3 = r3 / r1
            if (r2 != 0) goto L86
            goto L25
        L1b:
            java.lang.String r0 = r5.m6204()
            boolean r2 = android.text.TextUtils.isEmpty(r0)
            if (r2 != 0) goto L86
        L25:
            int r2 = com.ironsource.adqualitysdk.sdk.i.cn.f1360
            int r2 = r2 + 45
            int r2 = r2 % 128
            com.ironsource.adqualitysdk.sdk.i.cn.f1359 = r2
            java.lang.String r2 = "㌬\ude1dଛ\uece9㍩ﾳ䢚褋든眸쀟"
            java.lang.String r3 = ""
            int r1 = android.text.TextUtils.indexOf(r3, r3, r1)
            java.lang.String r1 = m6193(r2, r1)
            java.lang.String r1 = r1.intern()
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L86
            int r1 = com.ironsource.adqualitysdk.sdk.i.cn.f1359
            int r1 = r1 + 117
            int r2 = r1 % 128
            com.ironsource.adqualitysdk.sdk.i.cn.f1360 = r2
            int r1 = r1 % 2
            java.lang.String r2 = "\uecc6⼼缻掮\uec82ຕ㲨ُ欄蘐됾車"
            if (r1 != 0) goto L66
            r3 = 1
            int r1 = android.widget.ExpandableListView.getPackedPositionGroup(r3)
            java.lang.String r1 = m6193(r2, r1)
            java.lang.String r1 = r1.intern()
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L7b
            goto L86
        L66:
            r3 = 0
            int r1 = android.widget.ExpandableListView.getPackedPositionGroup(r3)
            java.lang.String r1 = m6193(r2, r1)
            java.lang.String r1 = r1.intern()
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L7b
            goto L86
        L7b:
            com.ironsource.adqualitysdk.sdk.i.di r0 = r5.f1367
            java.lang.String r1 = r5.m6204()
            java.lang.String r0 = r0.m6548(r1)
            return r0
        L86:
            int r0 = com.ironsource.adqualitysdk.sdk.i.cn.f1360
            int r0 = r0 + 71
            int r1 = r0 % 128
            com.ironsource.adqualitysdk.sdk.i.cn.f1359 = r1
            int r0 = r0 % 2
            r1 = 0
            if (r0 != 0) goto L94
            return r1
        L94:
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.cn.m6202():java.lang.String");
    }

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    public final String m6203() {
        f1360 = (f1359 + Sdk.SDKError.Reason.INVALID_RI_ENDPOINT_VALUE) % 128;
        String strM6544 = this.f1367.m6544();
        int i10 = f1360 + 41;
        f1359 = i10 % 128;
        if (i10 % 2 != 0) {
            int i11 = 7 / 0;
        }
        return strM6544;
    }

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    public final String m6204() {
        int i10 = f1359 + 15;
        f1360 = i10 % 128;
        if (i10 % 2 != 0) {
            return this.f1366.m5410();
        }
        this.f1366.m5410();
        throw null;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public final String m6205() {
        f1359 = (f1360 + 83) % 128;
        String strM6547 = this.f1367.m6547();
        f1360 = (f1359 + 49) % 128;
        return strM6547;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final String m6207() {
        f1360 = (f1359 + 49) % 128;
        String strM6549 = this.f1367.m6549();
        int i10 = f1360 + 49;
        f1359 = i10 % 128;
        if (i10 % 2 != 0) {
            int i11 = 16 / 0;
        }
        return strM6549;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final String m6208() {
        f1360 = (f1359 + 11) % 128;
        String strM6546 = this.f1367.m6546();
        f1359 = (f1360 + 81) % 128;
        return strM6546;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final void m6209() {
        f1360 = (f1359 + 27) % 128;
        Iterator<cq> it = this.f1362.iterator();
        while (it.hasNext()) {
            f1359 = (f1360 + 101) % 128;
            it.next().m6269();
        }
        t.m7582(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.cn.4
            @Override // com.ironsource.adqualitysdk.sdk.i.it
            /* JADX INFO: renamed from: ｋ */
            public final void mo4866() {
                cn.m6192(cn.this).clear();
            }
        });
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private void m6189(cq cqVar) {
        int i10 = f1359 + 39;
        f1360 = i10 % 128;
        if (i10 % 2 == 0) {
            this.f1362.add(cqVar);
            throw null;
        }
        this.f1362.add(cqVar);
        f1359 = (f1360 + 11) % 128;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static String m6193(String str, int i10) {
        String str2;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (h.f2260) {
            try {
                char[] cArrM6828 = h.m6828(f1358, cArr, i10);
                h.f2262 = 4;
                while (true) {
                    int i11 = h.f2262;
                    if (i11 < cArrM6828.length) {
                        h.f2261 = i11 - 4;
                        cArrM6828[h.f2262] = (char) (((long) (cArrM6828[r1] ^ cArrM6828[r1 % 4])) ^ (((long) h.f2261) * f1358));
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
    private synchronized void m6194(di diVar, bg bgVar) {
        try {
            if (bgVar.mo5393()) {
                Iterator<cq> it = m6188().iterator();
                f1360 = (f1359 + 101) % 128;
                while (it.hasNext()) {
                    int i10 = f1360 + 37;
                    f1359 = i10 % 128;
                    if (i10 % 2 != 0) {
                        cq next = it.next();
                        diVar.m6543().m6688().m6689(next.m6279().m6902(), next);
                        int i11 = 28 / 0;
                    } else {
                        cq next2 = it.next();
                        diVar.m6543().m6688().m6689(next2.m6279().m6902(), next2);
                    }
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0021 A[PHI: r0
      0x0021: PHI (r0v5 com.ironsource.adqualitysdk.sdk.i.dp) = (r0v4 com.ironsource.adqualitysdk.sdk.i.dp), (r0v14 com.ironsource.adqualitysdk.sdk.i.dp) binds: [B:8:0x001f, B:5:0x0016] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m6206() {
        /*
            r9 = this;
            int r0 = com.ironsource.adqualitysdk.sdk.i.cn.f1359
            int r0 = r0 + 37
            int r1 = r0 % 128
            com.ironsource.adqualitysdk.sdk.i.cn.f1360 = r1
            int r0 = r0 % 2
            r1 = 0
            if (r0 != 0) goto L19
            com.ironsource.adqualitysdk.sdk.i.di r0 = r9.f1367
            com.ironsource.adqualitysdk.sdk.i.dp r0 = r0.m6541()
            r2 = 67
            int r2 = r2 / r1
            if (r0 == 0) goto L37
            goto L21
        L19:
            com.ironsource.adqualitysdk.sdk.i.di r0 = r9.f1367
            com.ironsource.adqualitysdk.sdk.i.dp r0 = r0.m6541()
            if (r0 == 0) goto L37
        L21:
            r9.m6190(r0)
            com.ironsource.adqualitysdk.sdk.i.bg r2 = r9.f1366
            boolean r2 = r2.mo5392()
            if (r2 == 0) goto L37
            int r2 = com.ironsource.adqualitysdk.sdk.i.cn.f1360
            int r2 = r2 + 105
            int r2 = r2 % 128
            com.ironsource.adqualitysdk.sdk.i.cn.f1359 = r2
            com.ironsource.adqualitysdk.sdk.i.jr.m7307(r0)
        L37:
            com.ironsource.adqualitysdk.sdk.i.di r0 = r9.f1367
            com.ironsource.adqualitysdk.sdk.i.ds r0 = r0.m6543()
            java.lang.String r2 = "劅\uec1aဂ掁勫춛厶و핳䔟\udb00軓巬\udc9e䊥ᝄ"
            int r1 = android.view.View.combineMeasuredStates(r1, r1)
            java.lang.String r1 = m6193(r2, r1)
            java.lang.String r1 = r1.intern()
            com.ironsource.adqualitysdk.sdk.i.bg r2 = r9.f1366
            r0.m6689(r1, r2)
            com.ironsource.adqualitysdk.sdk.i.di r0 = r9.f1367
            java.util.Map r0 = r0.m6542()
            java.util.Set r0 = r0.keySet()
            java.util.Iterator r0 = r0.iterator()
        L5e:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L9d
            int r1 = com.ironsource.adqualitysdk.sdk.i.cn.f1359
            int r1 = r1 + 121
            int r1 = r1 % 128
            com.ironsource.adqualitysdk.sdk.i.cn.f1360 = r1
            java.lang.Object r1 = r0.next()
            java.lang.String r1 = (java.lang.String) r1
            com.ironsource.adqualitysdk.sdk.i.di r2 = r9.f1367
            java.util.Map r2 = r2.m6542()
            java.lang.Object r1 = r2.get(r1)
            com.ironsource.adqualitysdk.sdk.i.dn r1 = (com.ironsource.adqualitysdk.sdk.i.dn) r1
            boolean r2 = r1.m6606()
            if (r2 != 0) goto L5e
            com.ironsource.adqualitysdk.sdk.i.hr r7 = r9.m6191(r1)
            com.ironsource.adqualitysdk.sdk.i.cq r1 = new com.ironsource.adqualitysdk.sdk.i.cq
            com.ironsource.adqualitysdk.sdk.i.dc r5 = r9.f1365
            com.ironsource.adqualitysdk.sdk.i.bg r6 = r9.f1366
            com.ironsource.adqualitysdk.sdk.i.di r2 = r9.f1367
            com.ironsource.adqualitysdk.sdk.i.ds r8 = r2.m6543()
            r3 = r1
            r4 = r9
            r3.<init>(r4, r5, r6, r7, r8)
            r9.m6189(r1)
            goto L5e
        L9d:
            com.ironsource.adqualitysdk.sdk.i.di r0 = r9.f1367
            com.ironsource.adqualitysdk.sdk.i.bg r1 = r9.f1366
            r9.m6194(r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.cn.m6206():void");
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private void m6190(dp dpVar) {
        f1360 = (f1359 + 75) % 128;
        m6195(dpVar);
        int i10 = f1359 + 87;
        f1360 = i10 % 128;
        if (i10 % 2 == 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private synchronized void m6195(dp dpVar) {
        if (dpVar != null) {
            try {
                int i10 = f1360 + 69;
                int i11 = i10 % 128;
                f1359 = i11;
                if (i10 % 2 != 0) {
                    this.f1361 = dpVar;
                    throw null;
                }
                this.f1361 = dpVar;
                f1360 = (i11 + 41) % 128;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final void m6210(String str, List<Object> list) {
        f1359 = (f1360 + 59) % 128;
        Iterator<cq> it = m6188().iterator();
        while (!(!it.hasNext())) {
            it.next().m6282(str, list);
            f1359 = (f1360 + 51) % 128;
        }
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private hr m6191(dn dnVar) {
        int i10 = f1359 + Sdk.SDKError.Reason.TPAT_ERROR_VALUE;
        f1360 = i10 % 128;
        if (i10 % 2 == 0) {
            throw null;
        }
        if (dnVar == null) {
            return null;
        }
        hr hrVar = new hr(dnVar, m6191(this.f1367.m6542().get(dnVar.m6610())));
        f1359 = (f1360 + 17) % 128;
        return hrVar;
    }
}
