package com.ironsource.adqualitysdk.sdk.i;

import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import com.ironsource.adqualitysdk.sdk.i.kb;
import java.io.UnsupportedEncodingException;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public final class jm {

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static jm f2804;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private Map<String, c> f2805;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private Map<String, c> f2806 = new HashMap();

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private Handler f2807 = new Handler(Looper.getMainLooper());

    public enum c {
        f2816,
        f2819,
        f2820;


        /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
        private static boolean f2811 = false;

        /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
        private static int f2812 = 1;

        /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
        private static int f2813;

        /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
        private static int f2814;

        /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
        private static boolean f2815;

        /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
        private static char[] f2817;

        static {
            m7285();
            int i10 = f2814 + 55;
            f2812 = i10 % 128;
            if (i10 % 2 == 0) {
                throw null;
            }
        }

        public static c valueOf(String str) {
            f2814 = (f2812 + 61) % 128;
            c cVar = (c) Enum.valueOf(c.class, str);
            f2814 = (f2812 + 95) % 128;
            return cVar;
        }

        /* JADX INFO: renamed from: values, reason: to resolve conflict with enum method */
        public static c[] valuesCustom() {
            f2814 = (f2812 + 39) % 128;
            c[] cVarArr = (c[]) values().clone();
            f2812 = (f2814 + 61) % 128;
            return cVarArr;
        }

        /* JADX WARN: Removed duplicated region for block: B:20:0x0071  */
        /* JADX WARN: Removed duplicated region for block: B:22:0x0074  */
        /* JADX WARN: Removed duplicated region for block: B:29:0x007f  */
        /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public static com.ironsource.adqualitysdk.sdk.i.jm.c m7284(java.lang.String r7) {
            /*
                boolean r0 = android.text.TextUtils.isEmpty(r7)
                r1 = 0
                if (r0 != 0) goto L90
                int r0 = com.ironsource.adqualitysdk.sdk.i.jm.c.f2814
                int r0 = r0 + 109
                int r0 = r0 % 128
                com.ironsource.adqualitysdk.sdk.i.jm.c.f2812 = r0
                int r0 = r7.hashCode()
                r2 = 3642(0xe3a, float:5.104E-42)
                r3 = 1
                java.lang.String r4 = ""
                r5 = 2
                r6 = 0
                if (r0 == r2) goto L59
                r2 = 96921(0x17a99, float:1.35815E-40)
                if (r0 == r2) goto L41
                r2 = 109261(0x1aacd, float:1.53107E-40)
                if (r0 == r2) goto L27
                goto L71
            L27:
                int r0 = android.view.ViewConfiguration.getMaximumFlingVelocity()
                int r0 = r0 >> 16
                int r0 = 127 - r0
                java.lang.String r2 = "\u0081\u0082\u0081"
                java.lang.String r0 = m7286(r1, r0, r1, r2)
                java.lang.String r0 = r0.intern()
                boolean r7 = r7.equals(r0)
                if (r7 == 0) goto L71
                r7 = r6
                goto L72
            L41:
                int r0 = android.text.TextUtils.getOffsetAfter(r4, r6)
                int r0 = 127 - r0
                java.lang.String r2 = "\u0085\u0084\u0083"
                java.lang.String r0 = m7286(r1, r0, r1, r2)
                java.lang.String r0 = r0.intern()
                boolean r7 = r7.equals(r0)
                if (r7 == 0) goto L71
                r7 = r3
                goto L72
            L59:
                int r0 = android.text.TextUtils.getTrimmedLength(r4)
                int r0 = r0 + 127
                java.lang.String r2 = "\u0085\u0086"
                java.lang.String r0 = m7286(r1, r0, r1, r2)
                java.lang.String r0 = r0.intern()
                boolean r7 = r7.equals(r0)
                if (r7 == 0) goto L71
                r7 = r5
                goto L72
            L71:
                r7 = -1
            L72:
                if (r7 == 0) goto L7f
                if (r7 == r3) goto L7c
                if (r7 == r5) goto L79
                goto L90
            L79:
                com.ironsource.adqualitysdk.sdk.i.jm$c r7 = com.ironsource.adqualitysdk.sdk.i.jm.c.f2820
                return r7
            L7c:
                com.ironsource.adqualitysdk.sdk.i.jm$c r7 = com.ironsource.adqualitysdk.sdk.i.jm.c.f2819
                return r7
            L7f:
                com.ironsource.adqualitysdk.sdk.i.jm$c r7 = com.ironsource.adqualitysdk.sdk.i.jm.c.f2816
                int r0 = com.ironsource.adqualitysdk.sdk.i.jm.c.f2814
                int r0 = r0 + 23
                int r1 = r0 % 128
                com.ironsource.adqualitysdk.sdk.i.jm.c.f2812 = r1
                int r0 = r0 % r5
                if (r0 != 0) goto L8f
                r0 = 55
                int r0 = r0 / r6
            L8f:
                return r7
            L90:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.jm.c.m7284(java.lang.String):com.ironsource.adqualitysdk.sdk.i.jm$c");
        }

        /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
        static void m7285() {
            f2815 = true;
            f2811 = true;
            f2813 = 55;
            f2817 = new char[]{165, 166, 152, 171, 163, 169, 133, 134, '|', 139, 137, 'x', 138, 135, 150, 131, 144, 'z', 140, 127, 128};
        }

        /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
        private static String m7286(String str, int i10, int[] iArr, String str2) throws UnsupportedEncodingException {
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
                    char[] cArr2 = f2817;
                    int i11 = f2813;
                    if (f2811) {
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
                    if (f2815) {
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

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public static synchronized jm m7278() {
        try {
            if (f2804 == null) {
                f2804 = new jm();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f2804;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private synchronized c m7279(Activity activity) {
        if (activity != null) {
            String name = activity.getClass().getName();
            if (m7280().containsKey(name)) {
                return m7280().get(name);
            }
            if (m7276().containsKey(name)) {
                return m7276().get(name);
            }
        }
        return c.m7284(ap.m5057().mo5066());
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public final synchronized boolean m7281(Activity activity) {
        return c.f2820 == m7279(activity);
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final synchronized void m7283(final String str, final c cVar) {
        this.f2807.post(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.jm.5
            @Override // com.ironsource.adqualitysdk.sdk.i.it
            /* JADX INFO: renamed from: ｋ */
            public final void mo4866() {
                synchronized (jm.this) {
                    jm.this.f2806.put(str, cVar);
                }
            }
        });
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private synchronized Map<String, c> m7276() {
        try {
            if (this.f2805 == null) {
                this.f2805 = new HashMap();
                JSONObject jSONObjectMo5067 = ap.m5057().mo5067();
                if (jSONObjectMo5067 != null) {
                    this.f2805 = kb.m7441(jSONObjectMo5067, new kb.e<c>() { // from class: com.ironsource.adqualitysdk.sdk.i.jm.1
                        @Override // com.ironsource.adqualitysdk.sdk.i.kb.e
                        /* JADX INFO: renamed from: ﾒ */
                        public final /* synthetic */ c mo5125(JSONObject jSONObject, String str) {
                            return c.m7284(jSONObject.optString(str));
                        }
                    });
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f2805;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final synchronized boolean m7282(Activity activity) {
        return c.f2819 == m7279(activity);
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private synchronized Map<String, c> m7280() {
        return new HashMap(this.f2806);
    }
}
