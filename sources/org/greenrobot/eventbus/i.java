package org.greenrobot.eventbus;

import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes10.dex */
class i {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Map f81410d = new ConcurrentHashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final a[] f81411e = new a[4];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List f81412a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f81413b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f81414c;

    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final List f81415a = new ArrayList();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Map f81416b = new HashMap();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final Map f81417c = new HashMap();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final StringBuilder f81418d = new StringBuilder(128);

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        Class f81419e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        Class f81420f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        boolean f81421g;

        a() {
        }

        private boolean b(Method method, Class cls) {
            this.f81418d.setLength(0);
            this.f81418d.append(method.getName());
            StringBuilder sb2 = this.f81418d;
            sb2.append('>');
            sb2.append(cls.getName());
            String string = this.f81418d.toString();
            Class<?> declaringClass = method.getDeclaringClass();
            Class cls2 = (Class) this.f81417c.put(string, declaringClass);
            if (cls2 == null || cls2.isAssignableFrom(declaringClass)) {
                return true;
            }
            this.f81417c.put(string, cls2);
            return false;
        }

        boolean a(Method method, Class cls) {
            Object objPut = this.f81416b.put(cls, method);
            if (objPut == null) {
                return true;
            }
            if (objPut instanceof Method) {
                if (!b((Method) objPut, cls)) {
                    throw new IllegalStateException();
                }
                this.f81416b.put(cls, this);
            }
            return b(method, cls);
        }

        void c(Class cls) {
            this.f81420f = cls;
            this.f81419e = cls;
            this.f81421g = false;
        }

        void d() {
            if (this.f81421g) {
                this.f81420f = null;
                return;
            }
            Class superclass = this.f81420f.getSuperclass();
            this.f81420f = superclass;
            String name = superclass.getName();
            if (name.startsWith("java.") || name.startsWith("javax.") || name.startsWith("android.") || name.startsWith("androidx.")) {
                this.f81420f = null;
            }
        }

        void e() {
            this.f81415a.clear();
            this.f81416b.clear();
            this.f81417c.clear();
            this.f81418d.setLength(0);
            this.f81419e = null;
            this.f81420f = null;
            this.f81421g = false;
        }
    }

    i(List list, boolean z10, boolean z11) {
        this.f81412a = list;
        this.f81413b = z10;
        this.f81414c = z11;
    }

    static void a() {
        f81410d.clear();
    }

    private List c(Class cls) {
        a aVarH = h();
        aVarH.c(cls);
        while (aVarH.f81420f != null) {
            g(aVarH);
            e(aVarH);
            aVarH.d();
        }
        return f(aVarH);
    }

    private List d(Class cls) {
        a aVarH = h();
        aVarH.c(cls);
        while (aVarH.f81420f != null) {
            e(aVarH);
            aVarH.d();
        }
        return f(aVarH);
    }

    private void e(a aVar) {
        Method[] methods;
        try {
            try {
                methods = aVar.f81420f.getDeclaredMethods();
            } catch (Throwable unused) {
                methods = aVar.f81420f.getMethods();
                aVar.f81421g = true;
            }
            for (Method method : methods) {
                int modifiers = method.getModifiers();
                if ((modifiers & 1) != 0 && (modifiers & 5192) == 0) {
                    Class<?>[] parameterTypes = method.getParameterTypes();
                    if (parameterTypes.length == 1) {
                        rd.c cVar = (rd.c) method.getAnnotation(rd.c.class);
                        if (cVar != null) {
                            Class<?> cls = parameterTypes[0];
                            if (aVar.a(method, cls)) {
                                aVar.f81415a.add(new h(method, cls, cVar.threadMode(), cVar.priority(), cVar.sticky()));
                            }
                        }
                    } else if (this.f81413b && method.isAnnotationPresent(rd.c.class)) {
                        throw new EventBusException("@Subscribe method " + (method.getDeclaringClass().getName() + "." + method.getName()) + "must have exactly 1 parameter but has " + parameterTypes.length);
                    }
                } else if (this.f81413b && method.isAnnotationPresent(rd.c.class)) {
                    throw new EventBusException((method.getDeclaringClass().getName() + "." + method.getName()) + " is a illegal @Subscribe method: must be public, non-static, and non-abstract");
                }
            }
        } catch (LinkageError e10) {
            String str = "Could not inspect methods of " + aVar.f81420f.getName();
            throw new EventBusException(this.f81414c ? str + ". Please consider using EventBus annotation processor to avoid reflection." : str + ". Please make this class visible to EventBus annotation processor to avoid reflection.", e10);
        }
    }

    private List f(a aVar) {
        ArrayList arrayList = new ArrayList(aVar.f81415a);
        aVar.e();
        synchronized (f81411e) {
            int i10 = 0;
            while (true) {
                if (i10 >= 4) {
                    break;
                }
                try {
                    a[] aVarArr = f81411e;
                    if (aVarArr[i10] == null) {
                        aVarArr[i10] = aVar;
                        break;
                    }
                    i10++;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return arrayList;
    }

    private td.a g(a aVar) {
        aVar.getClass();
        List list = this.f81412a;
        if (list != null) {
            Iterator it = list.iterator();
            if (it.hasNext()) {
                coil.intercept.a.a(it.next());
                throw null;
            }
        }
        return null;
    }

    private a h() {
        synchronized (f81411e) {
            for (int i10 = 0; i10 < 4; i10++) {
                try {
                    a[] aVarArr = f81411e;
                    a aVar = aVarArr[i10];
                    if (aVar != null) {
                        aVarArr[i10] = null;
                        return aVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return new a();
        }
    }

    List b(Class cls) {
        Map map = f81410d;
        List list = (List) map.get(cls);
        if (list != null) {
            return list;
        }
        List listD = this.f81414c ? d(cls) : c(cls);
        if (!listD.isEmpty()) {
            map.put(cls, listD);
            return listD;
        }
        throw new EventBusException("Subscriber " + cls + " and its super classes have no public methods with the @Subscribe annotation");
    }
}
