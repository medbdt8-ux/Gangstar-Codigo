package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.Color;
import android.graphics.ImageFormat;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.vungle.ads.internal.protos.Sdk;
import java.io.UnsupportedEncodingException;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
final class ae {

    /* JADX INFO: renamed from: ﭖ, reason: contains not printable characters */
    private static int f134 = 1;

    /* JADX INFO: renamed from: ﭴ, reason: contains not printable characters */
    private static int f135 = 0;

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    private static boolean f138 = true;

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    private static int f139 = 84;

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    private static boolean f140 = true;

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    private int f141;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private long f142;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private long f143;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private long f144;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private Boolean f145 = null;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private long f146;

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    private static char[] f137 = {168, 189, 193, 185, 199, 200, 181, 196, 167, 205, 194, 183, 188, 198, 195, 206, 184, 201, 192};

    /* JADX INFO: renamed from: ﮉ, reason: contains not printable characters */
    private static int[] f136 = {1201837469, -748123836, 1016742941, 870142332, 944581577, -1819341178, -1962715331, 1880740378, -1399962879, 1732369858, 715827089, -1603118086, -555887731, 230104966, -1073653983, 935149444, 1438650394, -694947303};

    ae(int i10) {
        this.f141 = i10;
        ap.m5057().mo5081(new av() { // from class: com.ironsource.adqualitysdk.sdk.i.ae.4

            /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
            private static int f147 = 0;

            /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
            private static int f148 = 1;

            /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
            private static char f149 = 62791;

            /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
            private static char f150 = 39220;

            /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
            private static char f151 = 49982;

            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            private static char f152 = 33234;

            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            private static String m4906(String str, int i11) {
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
                            int i12 = n.f2971;
                            if (i12 < cArr.length) {
                                cArr3[0] = cArr[i12];
                                cArr3[1] = cArr[i12 + 1];
                                int i13 = 58224;
                                for (int i14 = 0; i14 < 16; i14++) {
                                    char c10 = cArr3[1];
                                    char c11 = cArr3[0];
                                    char c12 = (char) (c10 - (((c11 + i13) ^ ((c11 << 4) + f151)) ^ ((c11 >>> 5) + f152)));
                                    cArr3[1] = c12;
                                    cArr3[0] = (char) (c11 - (((c12 >>> 5) + f150) ^ ((c12 + i13) ^ ((c12 << 4) + f149))));
                                    i13 -= 40503;
                                }
                                int i15 = n.f2971;
                                cArr2[i15] = cArr3[0];
                                cArr2[i15 + 1] = cArr3[1];
                                n.f2971 = i15 + 2;
                            } else {
                                str2 = new String(cArr2, 0, i11);
                            }
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return str2;
            }

            @Override // com.ironsource.adqualitysdk.sdk.i.av
            /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
            public final void mo4907() {
                f147 = (f148 + 27) % 128;
                ao aoVarMo5072 = ap.m5057().mo5072();
                long jM5050 = aoVarMo5072.m5050();
                if (jM5050 == 0) {
                    f148 = (f147 + Sdk.SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE) % 128;
                    ae.m4901(ae.this, Boolean.FALSE);
                    jM5050 = aoVarMo5072.m5047();
                    jz.m7384(m4906("ù㏠롇롫\ue86f൹庠접綦媈Ⲽჹᩪ쿺\ue928랾ҩ鳌⻃뾟岳㬵", 21 - (ViewConfiguration.getPressedStateDuration() >> 16)).intern(), m4906("뫚᳟\ue928랾ﱯ떧䓉易逳㛠\ud85dⰄ柧煠翙뽩⏯쇾\uee28㞸Ꮮ\ue639ﱯ떧柧煠롇롫\ue86f൹庠접Ƿ溰", TextUtils.indexOf((CharSequence) "", '0', 0) + 34).intern(), null, false);
                } else {
                    ae.m4901(ae.this, Boolean.TRUE);
                    f147 = (f148 + 53) % 128;
                }
                ae.m4900(ae.this, aoVarMo5072.m5048());
                ae.m4891(ae.this, aoVarMo5072.m5047());
                ae aeVar = ae.this;
                ae.m4896(aeVar, jM5050 - ae.m4894(aeVar));
                ae aeVar2 = ae.this;
                ae.m4895(aeVar2, jM5050 - ae.m4899(aeVar2));
            }
        });
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    static /* synthetic */ long m4891(ae aeVar, long j10) {
        int i10 = (f135 + 53) % 128;
        f134 = i10;
        aeVar.f142 = j10;
        int i11 = i10 + 23;
        f135 = i11 % 128;
        if (i11 % 2 == 0) {
            return j10;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    static /* synthetic */ long m4894(ae aeVar) {
        int i10 = (f135 + 87) % 128;
        f134 = i10;
        long j10 = aeVar.f146;
        int i11 = i10 + 35;
        f135 = i11 % 128;
        if (i11 % 2 != 0) {
            int i12 = 64 / 0;
        }
        return j10;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    static /* synthetic */ long m4896(ae aeVar, long j10) {
        int i10 = (f134 + 23) % 128;
        f135 = i10;
        aeVar.f143 = j10;
        f134 = (i10 + 31) % 128;
        return j10;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    static /* synthetic */ long m4899(ae aeVar) {
        int i10 = f134 + 41;
        int i11 = i10 % 128;
        f135 = i11;
        if (i10 % 2 != 0) {
            long j10 = aeVar.f142;
            throw null;
        }
        long j11 = aeVar.f142;
        f134 = (i11 + 51) % 128;
        return j11;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    static /* synthetic */ Boolean m4901(ae aeVar, Boolean bool) {
        int i10 = f135;
        f134 = (i10 + 89) % 128;
        aeVar.f145 = bool;
        f134 = (i10 + 53) % 128;
        return bool;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static boolean m4893(JSONObject jSONObject) {
        f134 = (f135 + 45) % 128;
        if (jSONObject.has(m4902(new int[]{1192607171, 1934844739}, 3 - View.combineMeasuredStates(0, 0)).intern()) || jSONObject.has(m4897(null, TextUtils.lastIndexOf("", '0', 0, 0) + 128, null, "\u008f\u0085\u0086").intern())) {
            return true;
        }
        f134 = (f135 + Sdk.SDKError.Reason.JSON_ENCODE_ERROR_VALUE) % 128;
        return false;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    static /* synthetic */ long m4895(ae aeVar, long j10) {
        int i10 = (f134 + 71) % 128;
        f135 = i10;
        aeVar.f144 = j10;
        f134 = (i10 + 83) % 128;
        return j10;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x006b A[Catch: JSONException -> 0x00e1, TRY_ENTER, TryCatch #0 {JSONException -> 0x00e1, blocks: (B:3:0x0001, B:8:0x002b, B:10:0x0031, B:14:0x00a1, B:19:0x00bd, B:20:0x00c8, B:21:0x00d0, B:22:0x00db, B:11:0x0067, B:13:0x006b), top: B:25:0x0001 }] */
    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void m4898(org.json.JSONObject r13) {
        /*
            Method dump skipped, instruction units count: 226
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.ae.m4898(org.json.JSONObject):void");
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    static /* synthetic */ long m4900(ae aeVar, long j10) {
        int i10 = f134 + Sdk.SDKError.Reason.JSON_ENCODE_ERROR_VALUE;
        int i11 = i10 % 128;
        f135 = i11;
        int i12 = i10 % 2;
        aeVar.f146 = j10;
        if (i12 != 0) {
            throw null;
        }
        f134 = (i11 + 105) % 128;
        return j10;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private void m4903(JSONObject jSONObject, boolean z10) {
        long jOptLong;
        long j10;
        int i10 = f135 + 101;
        f134 = i10 % 128;
        if (i10 % 2 != 0 ? jSONObject.has(m4902(new int[]{-1925334528, 1360043843}, 3 - (Process.myPid() >> 22)).intern()) : jSONObject.has(m4902(new int[]{-1925334528, 1360043843}, Process.myPid() + 111).intern())) {
            if (z10) {
                jOptLong = jSONObject.optLong(m4902(new int[]{80125088, -1290403626}, (ViewConfiguration.getMaximumFlingVelocity() >> 16) + 3).intern());
                j10 = this.f143;
            } else {
                jOptLong = jSONObject.optLong(m4902(new int[]{-1925334528, 1360043843}, 4 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1))).intern());
                j10 = this.f144;
            }
            try {
                jSONObject.put(m4902(new int[]{-1925334528, 1360043843}, 2 - TextUtils.indexOf((CharSequence) "", '0')).intern(), jOptLong + j10);
                return;
            } catch (JSONException unused) {
            }
        }
        f134 = (f135 + 23) % 128;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    final boolean m4905(JSONObject jSONObject) {
        if (!m4893(jSONObject)) {
            int i10 = (f134 + 31) % 128;
            f135 = i10;
            if (this.f145 != null) {
                int i11 = i10 + 77;
                f134 = i11 % 128;
                int i12 = i11 % 2;
                try {
                    m4898(jSONObject);
                    return true;
                } catch (Exception e10) {
                    jz.m7384(m4897(null, 126 - ImageFormat.getBitsPerPixel(0), null, "\u008e\u0084\u0090\u0082\u008b\u008f\u008e\u008d\u008c\u008b\u008a\u0089\u0088\u0083\u0087\u0086\u0085\u0084\u0083\u0082\u0081").intern(), m4902(new int[]{-1804833753, 1802829117, 1684262660, -2059341457, 443316496, -1937824157, 860736463, -1208852765, 336144441, 1321375880, -1061236218, -1150527291, -65836431, -1581359659}, (ViewConfiguration.getJumpTapTimeout() >> 16) + 25).intern(), e10, false);
                }
            }
        }
        int i13 = f135 + 63;
        f134 = i13 % 128;
        if (i13 % 2 == 0) {
            int i14 = 38 / 0;
        }
        return false;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private void m4892(JSONObject jSONObject, boolean z10) {
        JSONObject jSONObjectOptJSONObject;
        Long lValueOf;
        int i10 = f134 + 103;
        f135 = i10 % 128;
        try {
            if (i10 % 2 != 0) {
                jSONObjectOptJSONObject = jSONObject.optJSONObject(m4897(null, 82 / MotionEvent.axisFromString(""), null, "\u008d\u008c\u0092\u008f\u0081\u0086\u0085\u0087\u0093").intern());
                if (jSONObjectOptJSONObject == null) {
                    return;
                }
            } else {
                jSONObjectOptJSONObject = jSONObject.optJSONObject(m4897(null, 126 - MotionEvent.axisFromString(""), null, "\u008d\u008c\u0092\u008f\u0081\u0086\u0085\u0087\u0093").intern());
                if (jSONObjectOptJSONObject == null) {
                    return;
                }
            }
            f134 = (f135 + 13) % 128;
            if (!z10) {
                long jOptLong = jSONObjectOptJSONObject.optLong(m4897(null, 127 - Color.argb(0, 0, 0, 0), null, "\u0086").intern());
                if (jOptLong > 0) {
                    int i11 = f134 + 33;
                    f135 = i11 % 128;
                    lValueOf = i11 % 2 != 0 ? Long.valueOf(jOptLong * this.f144) : Long.valueOf(jOptLong + this.f144);
                } else {
                    lValueOf = null;
                }
            } else {
                long jOptLong2 = jSONObjectOptJSONObject.optLong(m4902(new int[]{-1033711815, -410330046}, -ExpandableListView.getPackedPositionChild(0L)).intern());
                if (jOptLong2 > 0) {
                    f134 = (f135 + 51) % 128;
                    lValueOf = Long.valueOf(jOptLong2 + this.f143);
                } else {
                    lValueOf = null;
                }
                f135 = (f134 + 59) % 128;
            }
            if (lValueOf != null) {
                jSONObjectOptJSONObject.put(m4897(null, 127 - TextUtils.indexOf("", "", 0, 0), null, "\u0086").intern(), lValueOf);
            }
        } catch (JSONException unused) {
        }
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private boolean m4904(JSONObject jSONObject) {
        f135 = (f134 + 101) % 128;
        if (Math.abs((this.f142 - this.f146) - (jSONObject.optLong(m4902(new int[]{-424998966, 1491360824}, 3 - (ViewConfiguration.getFadingEdgeLength() >> 16)).intern()) - jSONObject.optLong(m4897(null, 127 - (ViewConfiguration.getPressedStateDuration() >> 16), null, "\u0086\u0092").intern()))) > 10) {
            return false;
        }
        int i10 = f134 + 11;
        f135 = i10 % 128;
        if (i10 % 2 == 0) {
            return true;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static String m4902(int[] iArr, int i10) {
        String str;
        synchronized (e.f1914) {
            try {
                char[] cArr = new char[4];
                char[] cArr2 = new char[iArr.length << 1];
                int[] iArr2 = (int[]) f136.clone();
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

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static String m4897(String str, int i10, int[] iArr, String str2) throws UnsupportedEncodingException {
        Object bytes = str2;
        if (str2 != null) {
            bytes = str2.getBytes("ISO-8859-1");
        }
        byte[] bArr = (byte[]) bytes;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (m.f2969) {
            try {
                char[] cArr2 = f137;
                int i11 = f139;
                if (f138) {
                    int length = bArr.length;
                    m.f2968 = length;
                    char[] cArr3 = new char[length];
                    m.f2970 = 0;
                    while (m.f2970 < m.f2968) {
                        int i12 = m.f2970;
                        int i13 = m.f2968 - 1;
                        int i14 = m.f2970;
                        cArr3[i12] = (char) (cArr2[bArr[i13 - i14] + i10] - i11);
                        m.f2970 = i14 + 1;
                    }
                    return new String(cArr3);
                }
                if (f140) {
                    int length2 = cArr.length;
                    m.f2968 = length2;
                    char[] cArr4 = new char[length2];
                    m.f2970 = 0;
                    while (m.f2970 < m.f2968) {
                        int i15 = m.f2970;
                        int i16 = m.f2968 - 1;
                        int i17 = m.f2970;
                        cArr4[i15] = (char) (cArr2[cArr[i16 - i17] - i10] - i11);
                        m.f2970 = i17 + 1;
                    }
                    return new String(cArr4);
                }
                int length3 = iArr.length;
                m.f2968 = length3;
                char[] cArr5 = new char[length3];
                m.f2970 = 0;
                while (m.f2970 < m.f2968) {
                    int i18 = m.f2970;
                    int i19 = m.f2968 - 1;
                    int i20 = m.f2970;
                    cArr5[i18] = (char) (cArr2[iArr[i19 - i20] - i10] - i11);
                    m.f2970 = i20 + 1;
                }
                return new String(cArr5);
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
