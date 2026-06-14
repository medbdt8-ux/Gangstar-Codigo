package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.Color;
import android.os.Process;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public final class eg extends ej {

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    private static int f1954 = 1;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static int f1955 = 0;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static int f1956 = 0;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static char f1957 = 4330;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static long f1958;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private eb f1959;

    public eg(eb ebVar, eb ebVar2, eb ebVar3, dm dmVar) {
        super(ebVar, ebVar2, dmVar);
        this.f1959 = ebVar3;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private eb m6743() {
        eb ebVar;
        int i10 = f1954;
        int i11 = i10 + 13;
        f1955 = i11 % 128;
        if (i11 % 2 != 0) {
            ebVar = this.f1959;
            int i12 = 73 / 0;
        } else {
            ebVar = this.f1959;
        }
        f1955 = (i10 + 1) % 128;
        return ebVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x001f, code lost:
    
        if (com.ironsource.adqualitysdk.sdk.i.eg.class == r5.getClass()) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0026, code lost:
    
        if (super.equals(r5) != false) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0028, code lost:
    
        com.ironsource.adqualitysdk.sdk.i.eg.f1955 = (com.ironsource.adqualitysdk.sdk.i.eg.f1954 + 35) % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0030, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0031, code lost:
    
        r0 = r4.f1959;
        r5 = ((com.ironsource.adqualitysdk.sdk.i.eg) r5).f1959;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0037, code lost:
    
        if (r0 == null) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x003d, code lost:
    
        return r0.equals(r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x003e, code lost:
    
        if (r5 != null) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0040, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0041, code lost:
    
        com.ironsource.adqualitysdk.sdk.i.eg.f1955 = (com.ironsource.adqualitysdk.sdk.i.eg.f1954 + 83) % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0049, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x004a, code lost:
    
        r5 = com.ironsource.adqualitysdk.sdk.i.eg.f1955 + com.vungle.ads.internal.protos.Sdk.SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE;
        com.ironsource.adqualitysdk.sdk.i.eg.f1954 = r5 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0054, code lost:
    
        if ((r5 % 2) == 0) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0056, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0058, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0011, code lost:
    
        if (r4 == r5) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0014, code lost:
    
        if (r4 == r5) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0016, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0017, code lost:
    
        if (r5 == null) goto L25;
     */
    @Override // com.ironsource.adqualitysdk.sdk.i.ej
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean equals(java.lang.Object r5) {
        /*
            r4 = this;
            int r0 = com.ironsource.adqualitysdk.sdk.i.eg.f1954
            int r0 = r0 + 17
            int r1 = r0 % 128
            com.ironsource.adqualitysdk.sdk.i.eg.f1955 = r1
            int r0 = r0 % 2
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L14
            r0 = 83
            int r0 = r0 / r2
            if (r4 != r5) goto L17
            goto L16
        L14:
            if (r4 != r5) goto L17
        L16:
            return r1
        L17:
            if (r5 == 0) goto L4a
            java.lang.Class r0 = r5.getClass()
            java.lang.Class<com.ironsource.adqualitysdk.sdk.i.eg> r3 = com.ironsource.adqualitysdk.sdk.i.eg.class
            if (r3 == r0) goto L22
            goto L4a
        L22:
            boolean r0 = super.equals(r5)
            if (r0 != 0) goto L31
            int r5 = com.ironsource.adqualitysdk.sdk.i.eg.f1954
            int r5 = r5 + 35
            int r5 = r5 % 128
            com.ironsource.adqualitysdk.sdk.i.eg.f1955 = r5
            return r2
        L31:
            com.ironsource.adqualitysdk.sdk.i.eg r5 = (com.ironsource.adqualitysdk.sdk.i.eg) r5
            com.ironsource.adqualitysdk.sdk.i.eb r0 = r4.f1959
            com.ironsource.adqualitysdk.sdk.i.eb r5 = r5.f1959
            if (r0 == 0) goto L3e
            boolean r5 = r0.equals(r5)
            return r5
        L3e:
            if (r5 != 0) goto L41
            return r1
        L41:
            int r5 = com.ironsource.adqualitysdk.sdk.i.eg.f1954
            int r5 = r5 + 83
            int r5 = r5 % 128
            com.ironsource.adqualitysdk.sdk.i.eg.f1955 = r5
            return r2
        L4a:
            int r5 = com.ironsource.adqualitysdk.sdk.i.eg.f1955
            int r5 = r5 + 125
            int r0 = r5 % 128
            com.ironsource.adqualitysdk.sdk.i.eg.f1954 = r0
            int r5 = r5 % 2
            if (r5 == 0) goto L57
            return r2
        L57:
            r5 = 0
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.eg.equals(java.lang.Object):boolean");
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.ej
    public final int hashCode() {
        int iHashCode = super.hashCode() * 31;
        eb ebVar = this.f1959;
        int iHashCode2 = 0;
        if (ebVar != null) {
            int i10 = f1954 + 37;
            f1955 = i10 % 128;
            if (i10 % 2 != 0) {
                int i11 = 58 / 0;
                iHashCode2 = ebVar.hashCode();
            } else {
                iHashCode2 = ebVar.hashCode();
            }
        }
        int i12 = iHashCode + iHashCode2;
        f1955 = (f1954 + 53) % 128;
        return i12;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.ej
    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(super.toString());
        sb2.append(m6744("ㅰ麘꿞", (char) (43688 - (ViewConfiguration.getJumpTapTimeout() >> 16)), "\u0000\u0000\u0000\u0000", 774701602 - (ViewConfiguration.getScrollDefaultDelay() >> 16), "⋁ⴂ\ua82e蒪").intern());
        sb2.append(m6743().toString());
        String string = sb2.toString();
        int i10 = f1955 + 13;
        f1954 = i10 % 128;
        if (i10 % 2 != 0) {
            return string;
        }
        throw null;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.eb
    /* JADX INFO: renamed from: ﾒ */
    public final dq mo6701(ds dsVar, cq cqVar) {
        f1955 = (f1954 + 19) % 128;
        dq dqVarM6731 = m6748().m6731(dsVar, cqVar);
        dq dqVarM67312 = m6743().m6731(dsVar, cqVar);
        try {
            Object objM6629 = m6749().m6731(dsVar, cqVar).m6629();
            if (objM6629 instanceof JSONObject) {
                f1954 = (f1955 + 35) % 128;
                ((JSONObject) objM6629).put((String) dqVarM6731.m6629(), dqVarM67312.m6629());
            } else if (!(!(objM6629 instanceof JSONArray))) {
                ((JSONArray) objM6629).put(dqVarM6731.m6632().intValue(), dqVarM67312.m6629());
            } else if (objM6629 instanceof Map) {
                ((Map) objM6629).put(dqVarM6731.m6629(), dqVarM67312.m6629());
            } else if (objM6629 instanceof List) {
                ((List) objM6629).set(dqVarM6731.m6632().intValue(), dqVarM67312.m6629());
            } else if (objM6629.getClass().isArray()) {
                ((Object[]) objM6629)[dqVarM6731.m6632().intValue()] = dqVarM67312.m6629();
            } else {
                String strM6274 = cqVar.m6274();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(m6744("Ԅ嵇\ude0c穦냛ু\ueb69朗촼詞\uda02\u0e3e鍦톭췌\uf014ꐃ棒戯\ue9f0봐㶪\uefb1㮠劤邚⿶ꃃ䐵\uf675뙛퀭⇿斀⍉各\uab17茠椋앁Œ쵴", (char) ((ViewConfiguration.getDoubleTapTimeout() >> 16) + 6750), "\u0000\u0000\u0000\u0000", (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)), "\ue03d㜅帇\ue31a").intern());
                sb2.append(this);
                sb2.append(m6732());
                sb2.append(m6744("䪽亨쥻ⱦ⤛鮰獱屼ꌱ塛\uf450\uf471蓜諧祰埧與宕ᤪ옘賢炦㕢힒횩攽ꆡ퀒듿赿თ驋䝘팵楑ᒺ쿒跋芤Ồ覙", (char) (27123 - ((Process.getThreadPriority(0) + 20) >> 6)), "\u0000\u0000\u0000\u0000", 2037543605 - Color.red(0), "떺牲\uf379ｩ").intern());
                sb2.append(objM6629);
                co.m6212(strM6274, sb2.toString(), null);
            }
        } catch (Exception e10) {
            String strM62742 = cqVar.m6274();
            StringBuilder sb3 = new StringBuilder();
            sb3.append(m6744("Ԅ嵇\ude0c穦냛ু\ueb69朗촼詞\uda02\u0e3e鍦톭췌\uf014ꐃ棒戯\ue9f0봐㶪\uefb1㮠劤邚⿶ꃃ䐵\uf675뙛퀭⇿斀⍉各\uab17茠椋앁Œ쵴", (char) (MotionEvent.axisFromString("") + 6751), "\u0000\u0000\u0000\u0000", TextUtils.indexOf("", ""), "\ue03d㜅帇\ue31a").intern());
            sb3.append(this);
            sb3.append(m6732());
            co.m6212(strM62742, sb3.toString(), e10);
        }
        return dqVarM67312;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static String m6744(String str, char c10, String str2, int i10, String str3) {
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
                        cArr6[i15] = (char) (((((long) (c12 ^ cArr3[i15])) ^ f1958) ^ ((long) f1956)) ^ ((long) f1957));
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
}
