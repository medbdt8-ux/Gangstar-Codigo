package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.Color;
import android.os.Process;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.vungle.ads.internal.protos.Sdk;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes7.dex */
public final class kc {

    public interface c {
        /* JADX INFO: renamed from: ﻐ */
        void mo6418(Object obj, Method method, Object[] objArr);
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public static Object m7444(Class<?> cls, Object obj, c cVar) {
        return Proxy.newProxyInstance(Thread.currentThread().getContextClassLoader(), new Class[]{cls, hf.class}, new a(obj, cVar));
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public static boolean m7445(Object obj) {
        return obj != null && Proxy.isProxyClass(obj.getClass()) && (obj instanceof hf);
    }

    static class a implements InvocationHandler {

        /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
        private static int f2933 = 0;

        /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
        private static int f2934 = 1;

        /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
        private static char f2935 = 25608;

        /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
        private static char f2936 = 57927;

        /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
        private static char f2937 = 28207;

        /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
        private static char f2938 = 14791;

        /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
        private c f2939;

        /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
        private Object f2940;

        a(Object obj, c cVar) {
            this.f2940 = obj;
            this.f2939 = cVar;
        }

        /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
        private static boolean m7446(Method method) {
            int i10 = f2933 + 61;
            f2934 = i10 % 128;
            if (i10 % 2 == 0) {
                method.getName().hashCode();
                throw null;
            }
            if (method.getName().hashCode() == 1622498214 && !(!r2.equals(m7448("琯逿▕㲲ྩ\ue0f3歡ꉆ䤚┼탁\uddbd㳽秵婃ዱ﹏䇿ᬍ嘏", (ViewConfiguration.getFadingEdgeLength() >> 16) + 20).intern()))) {
                f2933 = (f2934 + 89) % 128;
                return true;
            }
            int i11 = f2934 + 109;
            f2933 = i11 % 128;
            if (i11 % 2 != 0) {
                int i12 = 64 / 0;
            }
            return false;
        }

        /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
        private static Object[] m7449(Object[] objArr) {
            f2933 = (f2934 + Sdk.SDKError.Reason.TPAT_ERROR_VALUE) % 128;
            if (objArr != null) {
                try {
                    ArrayList arrayList = new ArrayList();
                    int length = objArr.length;
                    int i10 = 0;
                    while (i10 < length) {
                        Object obj = objArr[i10];
                        if (!Proxy.isProxyClass(obj.getClass())) {
                            arrayList.add(obj);
                        } else {
                            arrayList.add(Proxy.getInvocationHandler(obj));
                            f2933 = (f2934 + Sdk.SDKError.Reason.INVALID_RI_ENDPOINT_VALUE) % 128;
                        }
                        i10++;
                        f2934 = (f2933 + 103) % 128;
                    }
                    return arrayList.toArray();
                } catch (Throwable th) {
                    jz.m7384(m7448("밗루\ue68eऻ\ue35a諔諤\ueadb덄સ", (-16777206) - Color.rgb(0, 0, 0)).intern(), m7448("唕龜帒鏪萖䓩琯逿\ue9c3脙퍾᭹뫚鋢퍾᭹憊呖娺땗諤\ueadb嫯ﶦ灁穜뤪\ud905⡮䕴", Color.blue(0) + 29).intern(), th, true);
                }
            }
            return objArr;
        }

        /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
        private Object m7450(Method method) {
            int i10 = f2934 + Sdk.SDKError.Reason.TPAT_ERROR_VALUE;
            f2933 = i10 % 128;
            if (i10 % 2 != 0) {
                throw null;
            }
            if (method != null) {
                String name = method.getName();
                if (name.hashCode() == 1622498214 && name.equals(m7448("琯逿▕㲲ྩ\ue0f3歡ꉆ䤚┼탁\uddbd㳽秵婃ዱ﹏䇿ᬍ嘏", ExpandableListView.getPackedPositionGroup(0L) + 20).intern())) {
                    f2934 = (f2933 + 57) % 128;
                    return m7447();
                }
            }
            return null;
        }

        @Override // java.lang.reflect.InvocationHandler
        public final Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
            int i10 = f2933 + 31;
            f2934 = i10 % 128;
            if (i10 % 2 == 0) {
                m7446(method);
                throw null;
            }
            if (m7446(method)) {
                try {
                    return m7450(method);
                } catch (Throwable th) {
                    String strIntern = m7448("밗루\ue68eऻ\ue35a諔諤\ueadb덄સ", (ViewConfiguration.getTouchSlop() >> 8) + 10).intern();
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(m7448("唕龜帒鏪萖䓩퍾᭹憊呖ꍎ\ue027灁穜\ue157염횡扪穦呿\uf121䬎㥣얈\uea8a뿄⤬Ջ鄳\uf3fe", 30 - View.MeasureSpec.getSize(0)).intern());
                    sb2.append(method.getName());
                    jz.m7384(strIntern, sb2.toString(), th, true);
                    return null;
                }
            }
            try {
                this.f2939.mo6418(obj, method, objArr);
            } catch (Throwable th2) {
                String strIntern2 = m7448("밗루\ue68eऻ\ue35a諔諤\ueadb덄સ", 10 - View.resolveSize(0, 0)).intern();
                StringBuilder sb3 = new StringBuilder();
                sb3.append(m7448("唕龜帒鏪萖䓩퍾᭹憊呖ꍎ\ue027⟗쐦誥醡餳쀼輒ԏ鳡栤侵嬧", 23 - (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1))).intern());
                Object obj2 = this.f2940;
                sb3.append(obj2 != null ? obj2.toString() : m7448("럇粤婃ዱ", (ViewConfiguration.getScrollBarSize() >> 8) + 4).intern());
                sb3.append(m7448("㥣얈\uea8a뿄⤬Ջ졃／", (Process.myPid() >> 22) + 8).intern());
                sb3.append(method.getName());
                jz.m7384(strIntern2, sb3.toString(), th2, true);
            }
            Object obj3 = this.f2940;
            if (obj3 != null) {
                return method.invoke(obj3, objArr);
            }
            if (!Object.class.equals(method.getDeclaringClass())) {
                return null;
            }
            f2934 = (f2933 + 1) % 128;
            return method.invoke(this, m7449(objArr));
        }

        /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
        private Object m7447() {
            int i10 = f2934;
            Object obj = this.f2940;
            int i11 = i10 + 57;
            f2933 = i11 % 128;
            if (i11 % 2 == 0) {
                return obj;
            }
            throw null;
        }

        /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
        private static String m7448(String str, int i10) {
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
                                char c12 = (char) (c10 - (((c11 + i12) ^ ((c11 << 4) + f2938)) ^ ((c11 >>> 5) + f2935)));
                                cArr3[1] = c12;
                                cArr3[0] = (char) (c11 - (((c12 >>> 5) + f2936) ^ ((c12 + i12) ^ ((c12 << 4) + f2937))));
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
}
