package io.odeeo.internal.q2;

import android.os.Handler;
import android.os.Looper;
import io.odeeo.internal.q2.c;
import io.odeeo.internal.q2.f;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes10.dex */
public class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final o f74151a = d();

    public static class a extends o {

        /* JADX INFO: renamed from: io.odeeo.internal.q2.o$a$a, reason: collision with other inner class name */
        public static class ExecutorC1006a implements Executor {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final Handler f74152a = new Handler(Looper.getMainLooper());

            @Override // java.util.concurrent.Executor
            public void execute(Runnable runnable) {
                this.f74152a.post(runnable);
            }
        }

        @Override // io.odeeo.internal.q2.o
        public int a() {
            return 2;
        }

        @Override // io.odeeo.internal.q2.o
        public List<? extends f.a> b() {
            return Collections.singletonList(m.f74104a);
        }

        @Override // io.odeeo.internal.q2.o
        public int c() {
            return 1;
        }

        @Override // io.odeeo.internal.q2.o
        public Executor defaultCallbackExecutor() {
            return new ExecutorC1006a();
        }

        @Override // io.odeeo.internal.q2.o
        public boolean a(Method method) {
            return method.isDefault();
        }

        @Override // io.odeeo.internal.q2.o
        public List<? extends c.a> a(Executor executor) {
            if (executor != null) {
                return Arrays.asList(e.f74042a, new g(executor));
            }
            throw new AssertionError();
        }
    }

    public static class b extends o {
        @Override // io.odeeo.internal.q2.o
        public int a() {
            return 2;
        }

        @Override // io.odeeo.internal.q2.o
        public List<? extends f.a> b() {
            return Collections.singletonList(m.f74104a);
        }

        @Override // io.odeeo.internal.q2.o
        public int c() {
            return 1;
        }

        @Override // io.odeeo.internal.q2.o
        public boolean a(Method method) {
            return method.isDefault();
        }

        @Override // io.odeeo.internal.q2.o
        public Object a(Method method, Class<?> cls, Object obj, Object... objArr) throws Throwable {
            Constructor declaredConstructor = vb.a.a().getDeclaredConstructor(Class.class, Integer.TYPE);
            declaredConstructor.setAccessible(true);
            return vb.b.a(declaredConstructor.newInstance(cls, -1)).unreflectSpecial(method, cls).bindTo(obj).invokeWithArguments(objArr);
        }

        @Override // io.odeeo.internal.q2.o
        public List<? extends c.a> a(Executor executor) {
            ArrayList arrayList = new ArrayList(2);
            arrayList.add(e.f74042a);
            arrayList.add(new g(executor));
            return Collections.unmodifiableList(arrayList);
        }
    }

    public static o d() {
        try {
            try {
                Class.forName("android.os.Build");
                return new a();
            } catch (ClassNotFoundException unused) {
                return new o();
            }
        } catch (ClassNotFoundException unused2) {
            Class.forName("java.util.Optional");
            return new b();
        }
    }

    public static o e() {
        return f74151a;
    }

    public int a() {
        return 1;
    }

    public List<? extends f.a> b() {
        return Collections.emptyList();
    }

    public int c() {
        return 0;
    }

    public Executor defaultCallbackExecutor() {
        return null;
    }

    public boolean a(Method method) {
        return false;
    }

    public List<? extends c.a> a(Executor executor) {
        return Collections.singletonList(new g(executor));
    }

    public Object a(Method method, Class<?> cls, Object obj, Object... objArr) throws Throwable {
        throw new UnsupportedOperationException();
    }
}
