package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.Color;
import android.graphics.PointF;
import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.ironsource.D5;
import com.vungle.ads.internal.protos.Sdk;
import io.bidmachine.protobuf.ErrorReason;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes7.dex */
public class kd {

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static int f2941 = 0;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static int f2942 = 1;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static int f2943;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static Map<a, Method> f2944;

    static class a {

        /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
        private static int f2945 = 1;

        /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
        private static int f2946 = 0;

        /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
        private static char f2947 = 6;

        /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
        private static char[] f2948 = {'M', 'e', 't', 'h', 'o', 'd', 'D', 'f', 'i', 'n', '{', 'm', 'O', 'b', 'j', 'c', 'C', 'l', 'a', 's', D5.T, ',', ' ', 'N', '\'', 'A', 'r', 'g', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W'};

        /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
        private Class f2949;

        /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
        private String f2950;

        /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
        private List<Class> f2951;

        public a(Object obj, String str, List<Class> list) {
            if (obj instanceof Class) {
                this.f2949 = (Class) obj;
            } else {
                this.f2949 = obj.getClass();
            }
            this.f2950 = str;
            this.f2951 = list;
        }

        /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
        private static String m7470(String str, int i10, byte b10) {
            String str2;
            Object charArray = str;
            if (str != null) {
                charArray = str.toCharArray();
            }
            char[] cArr = (char[]) charArray;
            synchronized (g.f2124) {
                try {
                    char[] cArr2 = f2948;
                    char c10 = f2947;
                    char[] cArr3 = new char[i10];
                    if (i10 % 2 != 0) {
                        i10--;
                        cArr3[i10] = (char) (cArr[i10] - b10);
                    }
                    if (i10 > 1) {
                        g.f2130 = 0;
                        while (true) {
                            int i11 = g.f2130;
                            if (i11 >= i10) {
                                break;
                            }
                            g.f2127 = cArr[i11];
                            g.f2128 = cArr[g.f2130 + 1];
                            if (g.f2127 == g.f2128) {
                                cArr3[g.f2130] = (char) (g.f2127 - b10);
                                cArr3[g.f2130 + 1] = (char) (g.f2128 - b10);
                            } else {
                                g.f2129 = g.f2127 / c10;
                                g.f2125 = g.f2127 % c10;
                                g.f2131 = g.f2128 / c10;
                                g.f2126 = g.f2128 % c10;
                                if (g.f2125 == g.f2126) {
                                    g.f2129 = ((g.f2129 + c10) - 1) % c10;
                                    g.f2131 = ((g.f2131 + c10) - 1) % c10;
                                    int i12 = (g.f2129 * c10) + g.f2125;
                                    int i13 = (g.f2131 * c10) + g.f2126;
                                    int i14 = g.f2130;
                                    cArr3[i14] = cArr2[i12];
                                    cArr3[i14 + 1] = cArr2[i13];
                                } else if (g.f2129 == g.f2131) {
                                    g.f2125 = ((g.f2125 + c10) - 1) % c10;
                                    g.f2126 = ((g.f2126 + c10) - 1) % c10;
                                    int i15 = (g.f2129 * c10) + g.f2125;
                                    int i16 = (g.f2131 * c10) + g.f2126;
                                    int i17 = g.f2130;
                                    cArr3[i17] = cArr2[i15];
                                    cArr3[i17 + 1] = cArr2[i16];
                                } else {
                                    int i18 = (g.f2129 * c10) + g.f2126;
                                    int i19 = (g.f2131 * c10) + g.f2125;
                                    int i20 = g.f2130;
                                    cArr3[i20] = cArr2[i18];
                                    cArr3[i20 + 1] = cArr2[i19];
                                }
                            }
                            g.f2130 += 2;
                        }
                    }
                    str2 = new String(cArr3);
                } catch (Throwable th) {
                    throw th;
                }
            }
            return str2;
        }

        /* JADX WARN: Code restructure failed: missing block: B:10:0x001d, code lost:
        
            if (r5 == null) goto L26;
         */
        /* JADX WARN: Code restructure failed: missing block: B:12:0x0025, code lost:
        
            if (com.ironsource.adqualitysdk.sdk.i.kd.a.class == r5.getClass()) goto L14;
         */
        /* JADX WARN: Code restructure failed: missing block: B:14:0x0028, code lost:
        
            r5 = (com.ironsource.adqualitysdk.sdk.i.kd.a) r5;
         */
        /* JADX WARN: Code restructure failed: missing block: B:15:0x0032, code lost:
        
            if (r4.f2949.equals(r5.f2949) != false) goto L20;
         */
        /* JADX WARN: Code restructure failed: missing block: B:16:0x0034, code lost:
        
            r5 = com.ironsource.adqualitysdk.sdk.i.kd.a.f2946 + 105;
            com.ironsource.adqualitysdk.sdk.i.kd.a.f2945 = r5 % 128;
         */
        /* JADX WARN: Code restructure failed: missing block: B:17:0x003e, code lost:
        
            if ((r5 % 2) != 0) goto L19;
         */
        /* JADX WARN: Code restructure failed: missing block: B:18:0x0040, code lost:
        
            return true;
         */
        /* JADX WARN: Code restructure failed: missing block: B:19:0x0041, code lost:
        
            return false;
         */
        /* JADX WARN: Code restructure failed: missing block: B:21:0x004a, code lost:
        
            if (r4.f2950.equals(r5.f2950) == true) goto L24;
         */
        /* JADX WARN: Code restructure failed: missing block: B:22:0x004c, code lost:
        
            com.ironsource.adqualitysdk.sdk.i.kd.a.f2946 = (com.ironsource.adqualitysdk.sdk.i.kd.a.f2945 + 49) % 128;
         */
        /* JADX WARN: Code restructure failed: missing block: B:23:0x0054, code lost:
        
            return false;
         */
        /* JADX WARN: Code restructure failed: missing block: B:25:0x005d, code lost:
        
            return r4.f2951.equals(r5.f2951);
         */
        /* JADX WARN: Code restructure failed: missing block: B:26:0x005e, code lost:
        
            return false;
         */
        /* JADX WARN: Code restructure failed: missing block: B:5:0x0011, code lost:
        
            if (r4 == r5) goto L8;
         */
        /* JADX WARN: Code restructure failed: missing block: B:7:0x0014, code lost:
        
            if (r4 == r5) goto L8;
         */
        /* JADX WARN: Code restructure failed: missing block: B:8:0x0016, code lost:
        
            com.ironsource.adqualitysdk.sdk.i.kd.a.f2946 = (r1 + com.vungle.ads.internal.protos.Sdk.SDKError.Reason.INVALID_RI_ENDPOINT_VALUE) % 128;
         */
        /* JADX WARN: Code restructure failed: missing block: B:9:0x001c, code lost:
        
            return true;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final boolean equals(java.lang.Object r5) {
            /*
                r4 = this;
                int r0 = com.ironsource.adqualitysdk.sdk.i.kd.a.f2946
                int r0 = r0 + 67
                int r1 = r0 % 128
                com.ironsource.adqualitysdk.sdk.i.kd.a.f2945 = r1
                int r0 = r0 % 2
                r2 = 1
                r3 = 0
                if (r0 != 0) goto L14
                r0 = 76
                int r0 = r0 / r3
                if (r4 != r5) goto L1d
                goto L16
            L14:
                if (r4 != r5) goto L1d
            L16:
                int r1 = r1 + 123
                int r1 = r1 % 128
                com.ironsource.adqualitysdk.sdk.i.kd.a.f2946 = r1
                return r2
            L1d:
                if (r5 == 0) goto L5e
                java.lang.Class r0 = r5.getClass()
                java.lang.Class<com.ironsource.adqualitysdk.sdk.i.kd$a> r1 = com.ironsource.adqualitysdk.sdk.i.kd.a.class
                if (r1 == r0) goto L28
                goto L5e
            L28:
                com.ironsource.adqualitysdk.sdk.i.kd$a r5 = (com.ironsource.adqualitysdk.sdk.i.kd.a) r5
                java.lang.Class r0 = r4.f2949
                java.lang.Class r1 = r5.f2949
                boolean r0 = r0.equals(r1)
                if (r0 != 0) goto L42
                int r5 = com.ironsource.adqualitysdk.sdk.i.kd.a.f2946
                int r5 = r5 + 105
                int r0 = r5 % 128
                com.ironsource.adqualitysdk.sdk.i.kd.a.f2945 = r0
                int r5 = r5 % 2
                if (r5 != 0) goto L41
                return r2
            L41:
                return r3
            L42:
                java.lang.String r0 = r4.f2950
                java.lang.String r1 = r5.f2950
                boolean r0 = r0.equals(r1)
                if (r0 == r2) goto L55
                int r5 = com.ironsource.adqualitysdk.sdk.i.kd.a.f2945
                int r5 = r5 + 49
                int r5 = r5 % 128
                com.ironsource.adqualitysdk.sdk.i.kd.a.f2946 = r5
                return r3
            L55:
                java.util.List<java.lang.Class> r0 = r4.f2951
                java.util.List<java.lang.Class> r5 = r5.f2951
                boolean r5 = r0.equals(r5)
                return r5
            L5e:
                return r3
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.kd.a.equals(java.lang.Object):boolean");
        }

        public final int hashCode() {
            int i10 = f2945 + 81;
            f2946 = i10 % 128;
            return i10 % 2 != 0 ? (((this.f2949.hashCode() + 42) / this.f2950.hashCode()) % 29) - this.f2951.hashCode() : (((this.f2949.hashCode() * 31) + this.f2950.hashCode()) * 31) + this.f2951.hashCode();
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder(m7470("\u0001\u0002\u0003\u0004\u0005\u0000\u0007\u0000\b\t\n\t\b\u000e\u0003\n¸", 17 - TextUtils.getCapsMode("", 0, 0), (byte) (61 - TextUtils.getCapsMode("", 0, 0))).intern());
            sb2.append(m7470("\u0006\u0011\u000e\u000f\u0003\r\u0004\u000e\f\u0017\u0094\u0094^", 13 - (ViewConfiguration.getLongPressTimeout() >> 16), (byte) (34 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)))).intern());
            sb2.append(this.f2949);
            sb2.append(m7470("\u0016\u0017\u0006\u0005\u0002\u0003\u0004\u0005\u000b\u001d\u0017\u0006\u0002\u0013x", ((Process.getThreadPriority(0) + 20) >> 6) + 15, (byte) (81 - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)))).intern());
            sb2.append(this.f2950);
            sb2.append('\'');
            sb2.append(m7470("\u0016\u0017\u0007\u001d\u001b\u001c\u0011\f\u0013\u0014\u0019\u0007\u0014\u0015", 14 - (ViewConfiguration.getTapTimeout() >> 16), (byte) ((ViewConfiguration.getLongPressTimeout() >> 16) + 22)).intern());
            sb2.append(this.f2951);
            sb2.append('}');
            String string = sb2.toString();
            f2946 = (f2945 + 9) % 128;
            return string;
        }
    }

    static {
        m7452();
        f2944 = new ConcurrentHashMap();
        f2943 = (f2942 + Sdk.SDKError.Reason.JSON_ENCODE_ERROR_VALUE) % 128;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    static void m7452() {
        f2941 = 164;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public static Class m7454(String str, boolean z10) {
        int i10 = f2942 + 59;
        f2943 = i10 % 128;
        try {
            if (i10 % 2 == 0) {
                return Class.forName(str);
            }
            int i11 = 26 / 0;
            return Class.forName(str);
        } catch (Throwable th) {
            if (z10) {
                String strIntern = m7463("�￪\u000b\u0004\u0001\f￭\u0006\u0007\u0001\f\ufffb�\u0004\ufffe", 15 - ExpandableListView.getPackedPositionType(0L), true, 2 - (Process.myPid() >> 22), 268 - TextUtils.indexOf("", "", 0)).intern();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(m7463("￪ￇ\u001a\u001a\b\u0013", (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 6, true, (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)), (ViewConfiguration.getTouchSlop() >> 8) + 253).intern());
                sb2.append(str);
                sb2.append(m7463("\u0017\u0010\u0006ￂ\u0010\u0011\u0016ￂ\b\u0011", ExpandableListView.getPackedPositionType(0L) + 10, false, (Process.myPid() >> 22) + 3, 258 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1))).intern());
                co.m6212(strIntern, sb2.toString(), th);
            }
            int i12 = f2943 + 57;
            f2942 = i12 % 128;
            if (i12 % 2 != 0) {
                return null;
            }
            throw null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x003c A[PHI: r4
      0x003c: PHI (r4v4 java.lang.reflect.Constructor<?>) = (r4v3 java.lang.reflect.Constructor<?>), (r4v5 java.lang.reflect.Constructor<?>) binds: [B:11:0x003a, B:8:0x002c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static java.lang.reflect.Constructor m7460(java.lang.Class r8, java.util.List<java.lang.Object> r9) {
        /*
            int r0 = com.ironsource.adqualitysdk.sdk.i.kd.f2942
            int r0 = r0 + 57
            int r0 = r0 % 128
            com.ironsource.adqualitysdk.sdk.i.kd.f2943 = r0
            java.lang.reflect.Constructor[] r8 = r8.getConstructors()
            int r0 = r8.length
            r1 = 0
            r2 = r1
        Lf:
            r3 = 0
            if (r2 >= r0) goto L53
            int r4 = com.ironsource.adqualitysdk.sdk.i.kd.f2942
            int r4 = r4 + 7
            int r5 = r4 % 128
            com.ironsource.adqualitysdk.sdk.i.kd.f2943 = r5
            int r4 = r4 % 2
            if (r4 == 0) goto L2f
            r4 = r8[r2]
            java.lang.Class[] r5 = r4.getParameterTypes()
            int r5 = r5.length
            int r6 = r9.size()
            r7 = 41
            int r7 = r7 / r1
            if (r5 != r6) goto L50
            goto L3c
        L2f:
            r4 = r8[r2]
            java.lang.Class[] r5 = r4.getParameterTypes()
            int r5 = r5.length
            int r6 = r9.size()
            if (r5 != r6) goto L50
        L3c:
            boolean r5 = m7453(r4, r9)
            if (r5 == 0) goto L50
            int r8 = com.ironsource.adqualitysdk.sdk.i.kd.f2943
            int r8 = r8 + 57
            int r9 = r8 % 128
            com.ironsource.adqualitysdk.sdk.i.kd.f2942 = r9
            int r8 = r8 % 2
            if (r8 == 0) goto L4f
            return r4
        L4f:
            throw r3
        L50:
            int r2 = r2 + 1
            goto Lf
        L53:
            int r8 = com.ironsource.adqualitysdk.sdk.i.kd.f2943
            int r8 = r8 + 5
            int r9 = r8 % 128
            com.ironsource.adqualitysdk.sdk.i.kd.f2942 = r9
            int r8 = r8 % 2
            if (r8 == 0) goto L60
            return r3
        L60:
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.kd.m7460(java.lang.Class, java.util.List):java.lang.reflect.Constructor");
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public static Object m7462(Class cls, List<Object> list, Class... clsArr) throws Exception {
        f2943 = (f2942 + 7) % 128;
        Object objNewInstance = cls.getConstructor(clsArr).newInstance(list.toArray());
        f2943 = (f2942 + 85) % 128;
        return objNewInstance;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static Method m7468(Object obj, String str, List<Object> list) {
        f2942 = (f2943 + 85) % 128;
        Method methodM7456 = m7456(obj.getClass(), str, list, false);
        int i10 = f2942 + 71;
        f2943 = i10 % 128;
        if (i10 % 2 == 0) {
            return methodM7456;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static boolean m7453(Constructor constructor, List<Object> list) {
        f2943 = (f2942 + 45) % 128;
        boolean zM7459 = m7459(constructor.getParameterTypes(), list);
        f2942 = (f2943 + 59) % 128;
        return zM7459;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public static Method m7464(Object obj, String str, List<Object> list) {
        Method methodM7468;
        a aVar = new a(obj, str, m7465(list));
        Method method = f2944.get(aVar);
        if (method != null) {
            if (m7459(method.getParameterTypes(), list)) {
                return method;
            }
            String strIntern = m7463("�￪\u000b\u0004\u0001\f￭\u0006\u0007\u0001\f\ufffb�\u0004\ufffe", 15 - Gravity.getAbsoluteGravity(0, 0), true, (ViewConfiguration.getScrollDefaultDelay() >> 16) + 2, (-16776948) - Color.rgb(0, 0, 0)).intern();
            StringBuilder sb2 = new StringBuilder();
            sb2.append(m7463("\u0003\u0005ￂ\t\u0010\u000b\u0016\u0016\u0007\tￂ\u0014\u0011\u0014\u0014\uffe7ￂ\u0006\u0011\n\u0016\u0007\u000fￂ\u0006\u0007\n\u0005", 28 - (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)), true, 16 - (Process.myTid() >> 22), ExpandableListView.getPackedPositionType(0L) + 258).intern());
            sb2.append(aVar);
            co.m6212(strIntern, sb2.toString(), null);
        }
        if (obj instanceof Class) {
            methodM7468 = m7456((Class) obj, str, list, true);
            if (methodM7468 == null) {
                f2943 = (f2942 + 17) % 128;
                methodM7468 = m7468(Class.class, str, list);
            }
        } else {
            methodM7468 = m7468(obj, str, list);
            f2942 = (f2943 + 67) % 128;
        }
        if (methodM7468 != null) {
            f2943 = (f2942 + 33) % 128;
            f2944.put(aVar, methodM7468);
        }
        return methodM7468;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0099  */
    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean m7469(java.lang.Class r7, java.util.List<java.lang.String> r8) {
        /*
            Method dump skipped, instruction units count: 202
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.kd.m7469(java.lang.Class, java.util.List):boolean");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v6, types: [java.lang.reflect.Method] */
    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public static Method m7451(Object obj, String str, List<Class> list) {
        f2943 = (f2942 + ErrorReason.ERROR_REASON_WAS_EXPIRED_VALUE) % 128;
        try {
            Class<?>[] clsArrM7461 = m7461(list);
            if (obj instanceof Class) {
                f2942 = (f2943 + 67) % 128;
                try {
                    obj = ((Class) obj).getMethod(str, clsArrM7461);
                    return obj;
                } catch (NoSuchMethodException unused) {
                    return Class.class.getMethod(str, clsArrM7461);
                }
            }
            return obj.getClass().getMethod(str, clsArrM7461);
        } catch (NoSuchMethodException e10) {
            String strIntern = m7463("�￪\u000b\u0004\u0001\f￭\u0006\u0007\u0001\f\ufffb�\u0004\ufffe", (ViewConfiguration.getMinimumFlingVelocity() >> 16) + 15, true, Process.getGidForName("") + 3, 267 - TextUtils.lastIndexOf("", '0', 0)).intern();
            StringBuilder sb2 = new StringBuilder();
            sb2.append(m7463("\uffdf￦\r.", 4 - View.combineMeasuredStates(0, 0), false, 2 - View.MeasureSpec.getSize(0), TextUtils.indexOf((CharSequence) "", '0') + 230).intern());
            sb2.append(str);
            sb2.append(m7463("\u0017\u000e\uffc8\f\u0017\u0010\u001c\r\u0015\uffc8ￏ\uffc8\u001a\u0017\u000e\uffc8\f\u0016\u001d", 19 - (ViewConfiguration.getLongPressTimeout() >> 16), true, 11 - KeyEvent.getDeadChar(0, 0), Gravity.getAbsoluteGravity(0, 0) + 252).intern());
            sb2.append(obj);
            co.m6212(strIntern, sb2.toString(), e10);
            return null;
        }
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public static Object m7455(Class cls, List<Object> list) throws Exception {
        f2942 = (f2943 + 77) % 128;
        Object objNewInstance = m7460(cls, list).newInstance(list.toArray());
        f2943 = (f2942 + 97) % 128;
        return objNewInstance;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static Method m7456(Class cls, String str, List<Object> list, boolean z10) {
        for (Method method : cls.getMethods()) {
            if (method.getName().equals(str) && method.getParameterTypes().length == list.size() && Modifier.isStatic(method.getModifiers()) == z10) {
                f2943 = (f2942 + 65) % 128;
                if (m7458(method, list)) {
                    return method;
                }
            }
        }
        f2942 = (f2943 + 69) % 128;
        return null;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static Class[] m7461(List<Class> list) {
        f2942 = (f2943 + 83) % 128;
        Class[] clsArr = new Class[list.size()];
        f2943 = (f2942 + 47) % 128;
        int i10 = 0;
        while (i10 < list.size()) {
            clsArr[i10] = list.get(i10);
            i10++;
            f2943 = (f2942 + ErrorReason.ERROR_REASON_WAS_EXPIRED_VALUE) % 128;
        }
        return clsArr;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static List<Class> m7465(List<Object> list) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (obj != null) {
                arrayList.add(obj.getClass());
                f2943 = (f2942 + 69) % 128;
            } else {
                arrayList.add(Object.class);
                f2942 = (f2943 + 61) % 128;
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static boolean m7458(Method method, List<Object> list) {
        f2943 = (f2942 + 33) % 128;
        boolean zM7459 = m7459(method.getParameterTypes(), list);
        int i10 = f2943 + Sdk.SDKError.Reason.JSON_ENCODE_ERROR_VALUE;
        f2942 = i10 % 128;
        if (i10 % 2 != 0) {
            return zM7459;
        }
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0035  */
    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static boolean m7459(java.lang.Class[] r5, java.util.List<java.lang.Object> r6) {
        /*
            int r0 = com.ironsource.adqualitysdk.sdk.i.kd.f2943
            int r0 = r0 + 107
            int r0 = r0 % 128
            com.ironsource.adqualitysdk.sdk.i.kd.f2942 = r0
            r0 = 0
            r1 = r0
        La:
            int r2 = r5.length
            if (r1 >= r2) goto L52
            java.lang.Object r2 = r6.get(r1)
            if (r2 != 0) goto L35
            int r3 = com.ironsource.adqualitysdk.sdk.i.kd.f2943
            int r3 = r3 + 73
            int r4 = r3 % 128
            com.ironsource.adqualitysdk.sdk.i.kd.f2942 = r4
            int r3 = r3 % 2
            java.lang.Class<java.lang.Object> r4 = java.lang.Object.class
            if (r3 != 0) goto L2d
            r3 = r5[r1]
            boolean r3 = r4.isAssignableFrom(r3)
            r4 = 64
            int r4 = r4 / r0
            if (r3 == 0) goto L3f
            goto L35
        L2d:
            r3 = r5[r1]
            boolean r3 = r4.isAssignableFrom(r3)
            if (r3 == 0) goto L3f
        L35:
            if (r2 == 0) goto L4f
            r3 = r5[r1]
            boolean r2 = m7457(r3, r2)
            if (r2 != 0) goto L4f
        L3f:
            int r5 = com.ironsource.adqualitysdk.sdk.i.kd.f2943
            int r5 = r5 + 89
            int r6 = r5 % 128
            com.ironsource.adqualitysdk.sdk.i.kd.f2942 = r6
            int r5 = r5 % 2
            if (r5 != 0) goto L4e
            r5 = 96
            int r5 = r5 / r0
        L4e:
            return r0
        L4f:
            int r1 = r1 + 1
            goto La
        L52:
            r5 = 1
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.kd.m7459(java.lang.Class[], java.util.List):boolean");
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public static Field[] m7466(Field[] fieldArr, Field[] fieldArr2) {
        f2942 = (f2943 + 49) % 128;
        int length = fieldArr.length;
        int length2 = fieldArr2.length;
        Field[] fieldArr3 = new Field[length + length2];
        System.arraycopy(fieldArr, 0, fieldArr3, 0, length);
        System.arraycopy(fieldArr2, 0, fieldArr3, length, length2);
        f2943 = (f2942 + 27) % 128;
        return fieldArr3;
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0164  */
    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static boolean m7457(java.lang.Class r11, java.lang.Object r12) {
        /*
            Method dump skipped, instruction units count: 435
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.kd.m7457(java.lang.Class, java.lang.Object):boolean");
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public static Method[] m7467(Method[] methodArr, Method[] methodArr2) {
        int i10 = f2942 + 1;
        f2943 = i10 % 128;
        if (i10 % 2 != 0) {
            int length = methodArr.length;
            int length2 = methodArr2.length;
            Method[] methodArr3 = new Method[length >>> length2];
            System.arraycopy(methodArr, 0, methodArr3, 0, length);
            System.arraycopy(methodArr2, 1, methodArr3, length, length2);
            return methodArr3;
        }
        int length3 = methodArr.length;
        int length4 = methodArr2.length;
        Method[] methodArr4 = new Method[length3 + length4];
        System.arraycopy(methodArr, 0, methodArr4, 0, length3);
        System.arraycopy(methodArr2, 0, methodArr4, length3, length4);
        return methodArr4;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static String m7463(String str, int i10, boolean z10, int i11, int i12) {
        String str2;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (b.f640) {
            try {
                char[] cArr2 = new char[i10];
                b.f641 = 0;
                while (true) {
                    int i13 = b.f641;
                    if (i13 >= i10) {
                        break;
                    }
                    b.f643 = cArr[i13];
                    cArr2[b.f641] = (char) (b.f643 + i12);
                    int i14 = b.f641;
                    cArr2[i14] = (char) (cArr2[i14] - f2941);
                    b.f641 = i14 + 1;
                }
                if (i11 > 0) {
                    b.f642 = i11;
                    char[] cArr3 = new char[i10];
                    System.arraycopy(cArr2, 0, cArr3, 0, i10);
                    int i15 = b.f642;
                    System.arraycopy(cArr3, 0, cArr2, i10 - i15, i15);
                    int i16 = b.f642;
                    System.arraycopy(cArr3, i16, cArr2, 0, i10 - i16);
                }
                if (z10) {
                    char[] cArr4 = new char[i10];
                    b.f641 = 0;
                    while (true) {
                        int i17 = b.f641;
                        if (i17 >= i10) {
                            break;
                        }
                        cArr4[i17] = cArr2[(i10 - i17) - 1];
                        b.f641 = i17 + 1;
                    }
                    cArr2 = cArr4;
                }
                str2 = new String(cArr2);
            } catch (Throwable th) {
                throw th;
            }
        }
        return str2;
    }
}
