package com.ironsource.adqualitysdk.sdk.i;

import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MotionEvent;
import com.vungle.ads.internal.protos.Sdk;
import io.bidmachine.protobuf.ErrorReason;
import java.util.Arrays;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public final class ai implements Comparable<ai> {

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static int f298 = 1;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static long f299 = 664373121947795781L;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static int f300;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private jb f301;

    public ai(jb jbVar) {
        this.f301 = jbVar;
    }

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    private long m4997() {
        JSONObject jSONObjectM5006;
        int maxKeyCode;
        int i10 = f300 + 41;
        f298 = i10 % 128;
        if (i10 % 2 == 0) {
            jSONObjectM5006 = m5006();
            maxKeyCode = 6699 - (KeyEvent.getMaxKeyCode() / 74);
        } else {
            jSONObjectM5006 = m5006();
            maxKeyCode = (KeyEvent.getMaxKeyCode() >> 16) + 27883;
        }
        return jSONObjectM5006.optInt(m5001("Ġ淀", maxKeyCode).intern());
    }

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    private long m4998() {
        f298 = (f300 + 81) % 128;
        long jOptLong = m5006().optLong(m5001("ı맱", TextUtils.indexOf("", "") + 47303).intern());
        int i10 = f298 + 95;
        f300 = i10 % 128;
        if (i10 % 2 != 0) {
            int i11 = 36 / 0;
        }
        return jOptLong;
    }

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    private String m4999() {
        int i10 = f298 + 69;
        f300 = i10 % 128;
        if (i10 % 2 == 0) {
            return this.f301.m7184();
        }
        this.f301.m7184();
        throw null;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static List<String> m5003() {
        f300 = (f298 + 31) % 128;
        List<String> listAsList = Arrays.asList(ii.f2510);
        f298 = (f300 + Sdk.SDKError.Reason.ASSET_FAILED_STATUS_CODE_VALUE) % 128;
        return listAsList;
    }

    @Override // java.lang.Comparable
    public final /* synthetic */ int compareTo(ai aiVar) {
        int i10 = f298 + Sdk.SDKError.Reason.TPAT_ERROR_VALUE;
        f300 = i10 % 128;
        ai aiVar2 = aiVar;
        if (i10 % 2 != 0) {
            m5000(aiVar2);
            throw null;
        }
        int iM5000 = m5000(aiVar2);
        f298 = (f300 + 35) % 128;
        return iM5000;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            f298 = (f300 + 69) % 128;
            return true;
        }
        if (obj == null) {
            return false;
        }
        int i10 = f298 + 89;
        f300 = i10 % 128;
        if (i10 % 2 != 0) {
            obj.getClass();
            throw null;
        }
        if (ai.class != obj.getClass()) {
            return false;
        }
        return m4999().equals(((ai) obj).m4999());
    }

    public final int hashCode() {
        int i10 = f300 + 61;
        f298 = i10 % 128;
        if (i10 % 2 == 0) {
            m5006();
            throw null;
        }
        if (m5006() != null) {
            return m5006().hashCode();
        }
        int i11 = f300 + 9;
        f298 = i11 % 128;
        if (i11 % 2 == 0) {
            int i12 = 28 / 0;
        }
        return 0;
    }

    public final String toString() {
        int i10 = f300 + Sdk.SDKError.Reason.JSON_ENCODE_ERROR_VALUE;
        f298 = i10 % 128;
        if (i10 % 2 == 0) {
            m5006().toString();
            throw null;
        }
        String string = m5006().toString();
        f298 = (f300 + 31) % 128;
        return string;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public final jb m5004() {
        int i10 = (f300 + 29) % 128;
        f298 = i10;
        jb jbVar = this.f301;
        f300 = (i10 + 105) % 128;
        return jbVar;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final String m5005() {
        JSONObject jSONObjectM5006;
        int maxKeyCode;
        int i10 = f298 + Sdk.SDKError.Reason.INVALID_RI_ENDPOINT_VALUE;
        f300 = i10 % 128;
        if (i10 % 2 != 0) {
            jSONObjectM5006 = m5006();
            maxKeyCode = 1702 >> (KeyEvent.getMaxKeyCode() >>> 87);
        } else {
            jSONObjectM5006 = m5006();
            maxKeyCode = (KeyEvent.getMaxKeyCode() >> 16) + 2903;
        }
        return jSONObjectM5006.optString(m5001("ĵ\u0a7eឌ⌮", maxKeyCode).intern());
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final synchronized JSONObject m5006() {
        JSONObject jSONObjectM7182;
        int i10 = f298 + 27;
        f300 = i10 % 128;
        if (i10 % 2 != 0) {
            this.f301.m7182();
            throw null;
        }
        jSONObjectM7182 = this.f301.m7182();
        f298 = (f300 + 93) % 128;
        return jSONObjectM7182;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final synchronized void m5009(int i10) {
        try {
            if (this.f301.m7182() != null) {
                int i11 = f298 + 13;
                f300 = i11 % 128;
                if (i11 % 2 != 0) {
                    kb.m7432(this.f301.m7182(), i10, m5003());
                    throw null;
                }
                kb.m7432(this.f301.m7182(), i10, m5003());
            }
            f298 = (f300 + Sdk.SDKError.Reason.ASSET_FAILED_STATUS_CODE_VALUE) % 128;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0034, code lost:
    
        if ((r7 % 2) == 0) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0036, code lost:
    
        r7 = 71 / 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x003a, code lost:
    
        return -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x003d, code lost:
    
        if (r0 != r2) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x003f, code lost:
    
        r7 = m5002(r7);
        com.ironsource.adqualitysdk.sdk.i.ai.f298 = (com.ironsource.adqualitysdk.sdk.i.ai.f300 + 53) % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x004b, code lost:
    
        return r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x004c, code lost:
    
        r7 = com.ironsource.adqualitysdk.sdk.i.ai.f298 + 73;
        com.ironsource.adqualitysdk.sdk.i.ai.f300 = r7 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0056, code lost:
    
        if ((r7 % 2) != 0) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0058, code lost:
    
        return 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x005b, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x001a, code lost:
    
        if (r0 < r2) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0027, code lost:
    
        if (r0 < r2) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0029, code lost:
    
        r7 = com.ironsource.adqualitysdk.sdk.i.ai.f298 + com.vungle.ads.internal.protos.Sdk.SDKError.Reason.ASSET_FAILED_STATUS_CODE_VALUE;
        com.ironsource.adqualitysdk.sdk.i.ai.f300 = r7 % 128;
     */
    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private int m5000(com.ironsource.adqualitysdk.sdk.i.ai r7) {
        /*
            r6 = this;
            int r0 = com.ironsource.adqualitysdk.sdk.i.ai.f300
            int r0 = r0 + 39
            int r1 = r0 % 128
            com.ironsource.adqualitysdk.sdk.i.ai.f298 = r1
            int r0 = r0 % 2
            if (r0 != 0) goto L1d
            long r0 = r6.m4998()
            long r2 = r7.m4998()
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            r5 = 65
            int r5 = r5 / 0
            if (r4 >= 0) goto L3b
            goto L29
        L1d:
            long r0 = r6.m4998()
            long r2 = r7.m4998()
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 >= 0) goto L3b
        L29:
            int r7 = com.ironsource.adqualitysdk.sdk.i.ai.f298
            int r7 = r7 + 117
            int r0 = r7 % 128
            com.ironsource.adqualitysdk.sdk.i.ai.f300 = r0
            int r7 = r7 % 2
            r0 = -1
            if (r7 == 0) goto L3a
            r7 = 71
            int r7 = r7 / 0
        L3a:
            return r0
        L3b:
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto L4c
            int r7 = r6.m5002(r7)
            int r0 = com.ironsource.adqualitysdk.sdk.i.ai.f300
            int r0 = r0 + 53
            int r0 = r0 % 128
            com.ironsource.adqualitysdk.sdk.i.ai.f298 = r0
            return r7
        L4c:
            int r7 = com.ironsource.adqualitysdk.sdk.i.ai.f298
            int r7 = r7 + 73
            int r0 = r7 % 128
            com.ironsource.adqualitysdk.sdk.i.ai.f300 = r0
            int r7 = r7 % 2
            if (r7 != 0) goto L5a
            r7 = 1
            return r7
        L5a:
            r7 = 0
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.ai.m5000(com.ironsource.adqualitysdk.sdk.i.ai):int");
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final void m5007(String str) {
        f298 = (f300 + 99) % 128;
        try {
            m5006().put(m5001("İ梻툏", 27030 - TextUtils.indexOf((CharSequence) "", '0')).intern(), str);
            int i10 = f298 + 81;
            f300 = i10 % 128;
            if (i10 % 2 != 0) {
                throw null;
            }
        } catch (JSONException unused) {
        }
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final String m5008() {
        f300 = (f298 + 3) % 128;
        String strOptString = m5006().optString(m5001("İ梻툏", MotionEvent.axisFromString("") + 27032).intern(), null);
        int i10 = f300 + 103;
        f298 = i10 % 128;
        if (i10 % 2 != 0) {
            return strOptString;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private int m5002(ai aiVar) {
        long jM4997 = m4997();
        long jM49972 = aiVar.m4997();
        if (jM4997 < jM49972) {
            f298 = (f300 + 65) % 128;
            return -1;
        }
        if (jM4997 == jM49972) {
            f300 = (f298 + ErrorReason.ERROR_REASON_WAS_EXPIRED_VALUE) % 128;
            return 0;
        }
        f300 = (f298 + 55) % 128;
        return 1;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static String m5001(String str, int i10) {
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
                        cArr2[i11] = (char) (((long) (cArr[i11] ^ (f.f2028 * i11))) ^ f299);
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
}
