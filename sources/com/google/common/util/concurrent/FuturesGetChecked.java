package com.google.common.util.concurrent;

import com.google.common.base.Preconditions;
import com.google.common.collect.Ordering;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes5.dex */
abstract class FuturesGetChecked {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Ordering f28287a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Ordering f28288b;

    static class GetCheckedTypeValidatorHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final a f28289a = a();

        enum WeakSetValidator implements a {
            INSTANCE;


            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private static final Set f28291b = new CopyOnWriteArraySet();

            @Override // com.google.common.util.concurrent.FuturesGetChecked.a
            public void validateClass(Class<? extends Exception> cls) {
                Iterator it = f28291b.iterator();
                while (it.hasNext()) {
                    if (cls.equals(((WeakReference) it.next()).get())) {
                        return;
                    }
                }
                FuturesGetChecked.e(cls);
                Set set = f28291b;
                if (set.size() > 1000) {
                    set.clear();
                }
                set.add(new WeakReference(cls));
            }
        }

        static a a() {
            return FuturesGetChecked.q();
        }
    }

    interface a {
        void validateClass(Class<? extends Exception> cls);
    }

    static {
        Ordering orderingReverse = Ordering.natural().onResultOf(new com.google.common.base.d() { // from class: com.google.common.util.concurrent.c0
            @Override // com.google.common.base.d
            public final Object apply(Object obj) {
                return FuturesGetChecked.k((List) obj);
            }
        }).compound(Ordering.natural().onResultOf(new com.google.common.base.d() { // from class: com.google.common.util.concurrent.d0
            @Override // com.google.common.base.d
            public final Object apply(Object obj) {
                return FuturesGetChecked.l((List) obj);
            }
        })).reverse();
        f28287a = orderingReverse;
        f28288b = orderingReverse.onResultOf(new com.google.common.base.d() { // from class: com.google.common.util.concurrent.e0
            @Override // com.google.common.base.d
            public final Object apply(Object obj) {
                return FuturesGetChecked.m((Constructor) obj);
            }
        });
    }

    private static a d() {
        return GetCheckedTypeValidatorHolder.f28289a;
    }

    static void e(Class cls) {
        Preconditions.checkArgument(j(cls), "Futures.getChecked exception type (%s) must not be a RuntimeException", cls);
        Preconditions.checkArgument(i(cls), "Futures.getChecked exception type (%s) must be an accessible class with an accessible constructor whose parameters (if any) must be of type String and/or Throwable", cls);
    }

    static Object f(a aVar, Future future, Class cls) throws Exception {
        aVar.validateClass(cls);
        try {
            return future.get();
        } catch (InterruptedException e10) {
            Thread.currentThread().interrupt();
            throw o(cls, e10);
        } catch (ExecutionException e11) {
            r(e11.getCause(), cls);
            throw new AssertionError();
        }
    }

    static Object g(Future future, Class cls) {
        return f(d(), future, cls);
    }

    static Object h(Future future, Class cls, long j10, TimeUnit timeUnit) throws Exception {
        d().validateClass(cls);
        try {
            return future.get(j10, timeUnit);
        } catch (InterruptedException e10) {
            Thread.currentThread().interrupt();
            throw o(cls, e10);
        } catch (ExecutionException e11) {
            r(e11.getCause(), cls);
            throw new AssertionError();
        } catch (TimeoutException e12) {
            throw o(cls, e12);
        }
    }

    private static boolean i(Class cls) {
        try {
            o(cls, new Exception());
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    static boolean j(Class cls) {
        return !RuntimeException.class.isAssignableFrom(cls);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Comparable k(List list) {
        return Boolean.valueOf(list.contains(String.class));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Comparable l(List list) {
        return Boolean.valueOf(list.contains(Throwable.class));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ List m(Constructor constructor) {
        return Arrays.asList(constructor.getParameterTypes());
    }

    private static Object n(Constructor constructor, Throwable th) {
        Class<?>[] parameterTypes = constructor.getParameterTypes();
        Object[] objArr = new Object[parameterTypes.length];
        for (int i10 = 0; i10 < parameterTypes.length; i10++) {
            Class<?> cls = parameterTypes[i10];
            if (cls.equals(String.class)) {
                objArr[i10] = th.toString();
            } else {
                if (!cls.equals(Throwable.class)) {
                    return null;
                }
                objArr[i10] = th;
            }
        }
        try {
            return constructor.newInstance(objArr);
        } catch (IllegalAccessException | IllegalArgumentException | InstantiationException | InvocationTargetException unused) {
            return null;
        }
    }

    private static Exception o(Class cls, Throwable th) {
        Iterator it = p(Arrays.asList(cls.getConstructors())).iterator();
        while (it.hasNext()) {
            Exception exc = (Exception) n((Constructor) it.next(), th);
            if (exc != null) {
                if (exc.getCause() == null) {
                    exc.initCause(th);
                }
                return exc;
            }
        }
        throw new IllegalArgumentException("No appropriate constructor for exception of type " + cls + " in response to chained exception", th);
    }

    private static List p(List list) {
        return f28288b.sortedCopy(list);
    }

    static a q() {
        return GetCheckedTypeValidatorHolder.WeakSetValidator.INSTANCE;
    }

    private static void r(Throwable th, Class cls) throws Exception {
        if (th instanceof Error) {
            throw new ExecutionError((Error) th);
        }
        if (!(th instanceof RuntimeException)) {
            throw o(cls, th);
        }
        throw new UncheckedExecutionException(th);
    }
}
