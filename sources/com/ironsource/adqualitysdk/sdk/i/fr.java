package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.PointF;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.widget.ExpandableListView;

/* JADX INFO: loaded from: classes7.dex */
public final class fr extends fo {

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    private static int f2084 = 1;

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    private static int f2085 = 0;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static long f2086 = -3021346666489536611L;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private eb f2087;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private fo f2088;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private eb f2089;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private eb f2090;

    public fr(eb ebVar, eb ebVar2, eb ebVar3, fo foVar) {
        this.f2090 = ebVar;
        this.f2089 = ebVar2;
        this.f2087 = ebVar3;
        this.f2088 = foVar;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static String m6782(String str, int i10) {
        String str2;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (h.f2260) {
            try {
                char[] cArrM6828 = h.m6828(f2086, cArr, i10);
                h.f2262 = 4;
                while (true) {
                    int i11 = h.f2262;
                    if (i11 < cArrM6828.length) {
                        h.f2261 = i11 - 4;
                        cArrM6828[h.f2262] = (char) (((long) (cArrM6828[r1] ^ cArrM6828[r1 % 4])) ^ (((long) h.f2261) * f2086));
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

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && fr.class == obj.getClass()) {
            fr frVar = (fr) obj;
            eb ebVar = this.f2090;
            if (ebVar == null ? frVar.f2090 != null : !ebVar.equals(frVar.f2090)) {
                return false;
            }
            eb ebVar2 = this.f2089;
            if (ebVar2 == null ? frVar.f2089 != null : !ebVar2.equals(frVar.f2089)) {
                return false;
            }
            eb ebVar3 = this.f2087;
            if (ebVar3 == null ? frVar.f2087 != null : !ebVar3.equals(frVar.f2087)) {
                f2085 = (f2084 + 67) % 128;
                return false;
            }
            fo foVar = this.f2088;
            if (foVar != null) {
                int i10 = f2085 + 45;
                f2084 = i10 % 128;
                int i11 = i10 % 2;
                fo foVar2 = frVar.f2088;
                if (i11 != 0) {
                    return foVar.equals(foVar2);
                }
                foVar.equals(foVar2);
                throw null;
            }
            if (frVar.f2088 == null) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode;
        int iHashCode2;
        eb ebVar = this.f2090;
        if (ebVar != null) {
            iHashCode = ebVar.hashCode();
        } else {
            f2085 = (f2084 + 97) % 128;
            iHashCode = 0;
        }
        int i10 = iHashCode * 31;
        eb ebVar2 = this.f2089;
        int iHashCode3 = (i10 + (ebVar2 != null ? ebVar2.hashCode() : 0)) * 31;
        eb ebVar3 = this.f2087;
        if (ebVar3 != null) {
            f2084 = (f2085 + 11) % 128;
            iHashCode2 = ebVar3.hashCode();
        } else {
            iHashCode2 = 0;
        }
        int i11 = (iHashCode3 + iHashCode2) * 31;
        fo foVar = this.f2088;
        return i11 + (foVar != null ? foVar.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(m6782("㸥㹃肾∍ნὌᵅ츫䁹", -ExpandableListView.getPackedPositionChild(0L)).intern());
        eb ebVar = this.f2090;
        if (ebVar != null) {
            f2085 = (f2084 + 87) % 128;
            sb2.append(ebVar);
        }
        sb2.append(m6782("\uf3e2\uf3d9夷헅\u09bb욊", 1 - (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1))).intern());
        sb2.append(this.f2089);
        sb2.append(m6782("\uf3e2\uf3d9夷헅\u09bb욊", (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 1).intern());
        eb ebVar2 = this.f2087;
        if (ebVar2 != null) {
            int i10 = f2084 + 3;
            f2085 = i10 % 128;
            if (i10 % 2 != 0) {
                sb2.append(ebVar2);
                int i11 = 42 / 0;
            } else {
                sb2.append(ebVar2);
            }
        }
        sb2.append(m6782("핗핾劎霪吆촳", KeyEvent.keyCodeFromString("") + 1).intern());
        sb2.append(this.f2088);
        return sb2.toString();
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0053, code lost:
    
        r4 = new com.ironsource.adqualitysdk.sdk.i.dq(null);
        com.ironsource.adqualitysdk.sdk.i.fr.f2085 = (com.ironsource.adqualitysdk.sdk.i.fr.f2084 + 27) % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0060, code lost:
    
        return r4;
     */
    @Override // com.ironsource.adqualitysdk.sdk.i.fo
    /* JADX INFO: renamed from: ﻐ */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.ironsource.adqualitysdk.sdk.i.dq mo6772(com.ironsource.adqualitysdk.sdk.i.ds r4, com.ironsource.adqualitysdk.sdk.i.cq r5) {
        /*
            r3 = this;
            int r0 = com.ironsource.adqualitysdk.sdk.i.fr.f2084
            int r0 = r0 + 25
            int r1 = r0 % 128
            com.ironsource.adqualitysdk.sdk.i.fr.f2085 = r1
            int r0 = r0 % 2
            r1 = 0
            if (r0 != 0) goto L61
            com.ironsource.adqualitysdk.sdk.i.eb r0 = r3.f2090
            m6781(r0, r4, r5)
            int r0 = com.ironsource.adqualitysdk.sdk.i.fr.f2085
            int r0 = r0 + 9
        L16:
            int r0 = r0 % 128
            com.ironsource.adqualitysdk.sdk.i.fr.f2084 = r0
            com.ironsource.adqualitysdk.sdk.i.eb r0 = r3.f2089
            com.ironsource.adqualitysdk.sdk.i.dq r0 = r0.m6731(r4, r5)
            boolean r0 = r0.m6631()
            if (r0 == 0) goto L53
            int r0 = com.ironsource.adqualitysdk.sdk.i.fr.f2085
            int r0 = r0 + 11
            int r0 = r0 % 128
            com.ironsource.adqualitysdk.sdk.i.fr.f2084 = r0
            com.ironsource.adqualitysdk.sdk.i.fo r0 = r3.f2088
            com.ironsource.adqualitysdk.sdk.i.dq r0 = r0.mo6772(r4, r5)
            boolean r2 = r0.m6630()
            if (r2 != 0) goto L53
            int r2 = com.ironsource.adqualitysdk.sdk.i.fr.f2085
            int r2 = r2 + 101
            int r2 = r2 % 128
            com.ironsource.adqualitysdk.sdk.i.fr.f2084 = r2
            boolean r2 = r0.m6633()
            if (r2 == 0) goto L49
            return r0
        L49:
            com.ironsource.adqualitysdk.sdk.i.eb r0 = r3.f2087
            m6781(r0, r4, r5)
            int r0 = com.ironsource.adqualitysdk.sdk.i.fr.f2085
            int r0 = r0 + 63
            goto L16
        L53:
            com.ironsource.adqualitysdk.sdk.i.dq r4 = new com.ironsource.adqualitysdk.sdk.i.dq
            r4.<init>(r1)
            int r5 = com.ironsource.adqualitysdk.sdk.i.fr.f2084
            int r5 = r5 + 27
            int r5 = r5 % 128
            com.ironsource.adqualitysdk.sdk.i.fr.f2085 = r5
            return r4
        L61:
            com.ironsource.adqualitysdk.sdk.i.eb r0 = r3.f2090
            m6781(r0, r4, r5)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.fr.mo6772(com.ironsource.adqualitysdk.sdk.i.ds, com.ironsource.adqualitysdk.sdk.i.cq):com.ironsource.adqualitysdk.sdk.i.dq");
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static dq m6781(eb ebVar, ds dsVar, cq cqVar) {
        f2084 = (f2085 + 41) % 128;
        if (ebVar == null) {
            return new dq(null);
        }
        dq dqVarM6731 = ebVar.m6731(dsVar, cqVar);
        int i10 = f2084 + 13;
        f2085 = i10 % 128;
        if (i10 % 2 == 0) {
            return dqVarM6731;
        }
        throw null;
    }
}
