package com.ironsource.adqualitysdk.sdk.i;

import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public final class hr {

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private hr f2371;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private dn f2372;

    static class e {

        /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
        private hv f2373;

        /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
        private int f2374;

        private e() {
        }

        /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
        public final hv m6904() {
            return this.f2373;
        }

        /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
        public final void m6905(hv hvVar) {
            this.f2373 = hvVar;
            this.f2374 = hvVar.m6927();
        }

        /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
        public final boolean m6906(Method method) {
            if (this.f2373 == null || (method.getModifiers() & this.f2373.m6879()) != this.f2373.m6879() || (method.getModifiers() & this.f2373.m6878()) != 0 || this.f2373.m6929().contains(method.getReturnType())) {
                return false;
            }
            Class<?>[] parameterTypes = method.getParameterTypes();
            if (this.f2373.m6924() != -1 && this.f2373.m6924() != parameterTypes.length) {
                return false;
            }
            List<Class> listM6928 = this.f2373.m6928();
            if (listM6928 != null) {
                if (listM6928.size() != parameterTypes.length) {
                    return false;
                }
                for (int i10 = 0; i10 < listM6928.size(); i10++) {
                    if (!listM6928.get(i10).equals(parameterTypes[i10])) {
                        return false;
                    }
                }
            }
            if (this.f2373.m6925() != null ? this.f2373.m6926() ? method.getReturnType().equals(this.f2373.m6925()) : this.f2373.m6925().isAssignableFrom(method.getReturnType()) : true) {
                int i11 = this.f2374;
                if (i11 == 0) {
                    return true;
                }
                this.f2374 = i11 - 1;
            }
            return false;
        }

        /* synthetic */ e(byte b10) {
            this();
        }
    }

    public hr() {
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public static Method m6893(Class cls, hv hvVar) {
        ArrayList arrayList = new ArrayList();
        m6894(cls, hvVar, arrayList);
        if (arrayList.isEmpty()) {
            return null;
        }
        return (Method) arrayList.get(0);
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static void m6894(Class cls, hv hvVar, List<Method> list) {
        e eVar = new e((byte) 0);
        eVar.m6905(hvVar);
        m6897(cls, eVar, list);
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static List<Method> m6895(Class cls, hv hvVar) {
        ArrayList arrayList = new ArrayList();
        m6894(cls, hvVar, arrayList);
        return arrayList;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final du m6899(String str) {
        du duVar;
        hr hrVar = this;
        do {
            duVar = hrVar.f2372.m6608().get(str);
            if (duVar != null) {
                break;
            }
            hrVar = hrVar.f2371;
        } while (hrVar != null);
        return duVar;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final hr m6901() {
        return this.f2371;
    }

    public hr(dn dnVar, hr hrVar) {
        this.f2372 = dnVar;
        this.f2371 = hrVar;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final dl m6900(String str) {
        dl dlVar;
        hr hrVar = this;
        do {
            dlVar = hrVar.f2372.m6605().get(str);
            if (dlVar != null) {
                break;
            }
            hrVar = hrVar.f2371;
        } while (hrVar != null);
        return dlVar;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static void m6897(Class cls, e eVar, List<Method> list) {
        List<Method> listAsList;
        hv hvVarM6904 = eVar.m6904();
        if (hvVarM6904 != null && hvVarM6904.m6880()) {
            listAsList = m6896(cls, hvVarM6904.m6880(), hvVarM6904.m6877());
        } else {
            listAsList = Arrays.asList(cls.getDeclaredMethods());
        }
        for (Method method : listAsList) {
            if (eVar.m6906(method)) {
                list.add(method);
            }
        }
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final String m6902() {
        return this.f2372.m6609();
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public final List<Cdo> m6898() {
        ArrayList arrayList = new ArrayList(this.f2372.m6604());
        hr hrVar = this.f2371;
        if (hrVar != null) {
            arrayList.addAll(hrVar.m6898());
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static List<Method> m6896(Class cls, boolean z10, int i10) {
        Method[] methodArrM7467 = new Method[0];
        if (cls != null) {
            methodArrM7467 = kd.m7467(cls.getDeclaredMethods(), cls.getMethods());
            if (!z10) {
                return Arrays.asList(methodArrM7467);
            }
            Class superclass = cls.getSuperclass();
            for (int i11 = 0; superclass != null && i11 != i10; i11++) {
                methodArrM7467 = kd.m7467(kd.m7467(methodArrM7467, superclass.getDeclaredMethods()), superclass.getMethods());
                superclass = superclass.getSuperclass();
            }
        }
        return Arrays.asList(methodArrM7467);
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final List<String> m6903() {
        ArrayList arrayList = new ArrayList(this.f2372.m6607());
        hr hrVar = this.f2371;
        if (hrVar != null) {
            arrayList.addAll(hrVar.m6903());
        }
        return arrayList;
    }
}
