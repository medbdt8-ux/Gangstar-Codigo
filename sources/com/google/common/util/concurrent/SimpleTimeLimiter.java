package com.google.common.util.concurrent;

import com.google.common.base.Preconditions;
import com.google.common.collect.ObjectArrays;
import com.google.common.collect.Sets;
import com.google.common.util.concurrent.SimpleTimeLimiter;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes5.dex */
public final class SimpleTimeLimiter implements c1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ExecutorService f28338a;

    class a implements InvocationHandler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Object f28339a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ long f28340b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ TimeUnit f28341c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Set f28342d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ SimpleTimeLimiter f28343e;

        a(SimpleTimeLimiter simpleTimeLimiter, Object obj, long j10, TimeUnit timeUnit, Set set) {
            this.f28339a = obj;
            this.f28340b = j10;
            this.f28341c = timeUnit;
            this.f28342d = set;
            this.f28343e = simpleTimeLimiter;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ Object b(Method method, Object obj, Object[] objArr) throws Exception {
            try {
                return method.invoke(obj, objArr);
            } catch (InvocationTargetException e10) {
                throw SimpleTimeLimiter.h(e10, false);
            }
        }

        @Override // java.lang.reflect.InvocationHandler
        public Object invoke(Object obj, final Method method, final Object[] objArr) throws Throwable {
            final Object obj2 = this.f28339a;
            return this.f28343e.c(new Callable() { // from class: com.google.common.util.concurrent.s0
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return SimpleTimeLimiter.a.b(method, obj2, objArr);
                }
            }, this.f28340b, this.f28341c, this.f28342d.contains(method));
        }
    }

    private SimpleTimeLimiter(ExecutorService executorService) {
        this.f28338a = (ExecutorService) Preconditions.checkNotNull(executorService);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public Object c(Callable callable, long j10, TimeUnit timeUnit, boolean z10) throws Exception {
        Preconditions.checkNotNull(callable);
        Preconditions.checkNotNull(timeUnit);
        d(j10);
        Future futureSubmit = this.f28338a.submit(callable);
        try {
            futureSubmit = z10 ? futureSubmit.get(j10, timeUnit) : Uninterruptibles.getUninterruptibly(futureSubmit, j10, timeUnit);
            return futureSubmit;
        } catch (InterruptedException e10) {
            futureSubmit.cancel(true);
            throw e10;
        } catch (ExecutionException e11) {
            throw h(e11, true);
        } catch (TimeoutException e12) {
            futureSubmit.cancel(true);
            throw new UncheckedTimeoutException(e12);
        }
    }

    public static SimpleTimeLimiter create(ExecutorService executorService) {
        return new SimpleTimeLimiter(executorService);
    }

    private static void d(long j10) {
        Preconditions.checkArgument(j10 > 0, "timeout must be positive: %s", j10);
    }

    private static boolean e(Method method) {
        for (Class<?> cls : method.getExceptionTypes()) {
            if (cls == InterruptedException.class) {
                return true;
            }
        }
        return false;
    }

    private static Set f(Class cls) {
        HashSet hashSetNewHashSet = Sets.newHashSet();
        for (Method method : cls.getMethods()) {
            if (e(method)) {
                hashSetNewHashSet.add(method);
            }
        }
        return hashSetNewHashSet;
    }

    private static Object g(Class cls, InvocationHandler invocationHandler) {
        return cls.cast(Proxy.newProxyInstance(cls.getClassLoader(), new Class[]{cls}, invocationHandler));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Exception h(Exception exc, boolean z10) throws Exception {
        Throwable cause = exc.getCause();
        if (cause == null) {
            throw exc;
        }
        if (z10) {
            cause.setStackTrace((StackTraceElement[]) ObjectArrays.concat(cause.getStackTrace(), exc.getStackTrace(), StackTraceElement.class));
        }
        if (cause instanceof Exception) {
            throw ((Exception) cause);
        }
        if (cause instanceof Error) {
            throw ((Error) cause);
        }
        throw exc;
    }

    private void i(Throwable th) throws ExecutionException {
        if (th instanceof Error) {
            throw new ExecutionError((Error) th);
        }
        if (!(th instanceof RuntimeException)) {
            throw new ExecutionException(th);
        }
        throw new UncheckedExecutionException(th);
    }

    private void j(Throwable th) {
        if (!(th instanceof Error)) {
            throw new UncheckedExecutionException(th);
        }
        throw new ExecutionError((Error) th);
    }

    @Override // com.google.common.util.concurrent.c1
    public <T> T callUninterruptiblyWithTimeout(Callable<T> callable, long j10, TimeUnit timeUnit) throws ExecutionException, TimeoutException {
        Preconditions.checkNotNull(callable);
        Preconditions.checkNotNull(timeUnit);
        d(j10);
        Future<T> futureSubmit = this.f28338a.submit(callable);
        try {
            return (T) Uninterruptibles.getUninterruptibly(futureSubmit, j10, timeUnit);
        } catch (ExecutionException e10) {
            i(e10.getCause());
            throw new AssertionError();
        } catch (TimeoutException e11) {
            futureSubmit.cancel(true);
            throw e11;
        }
    }

    @Override // com.google.common.util.concurrent.c1
    public <T> T callWithTimeout(Callable<T> callable, long j10, TimeUnit timeUnit) throws Throwable {
        Preconditions.checkNotNull(callable);
        Preconditions.checkNotNull(timeUnit);
        d(j10);
        Future<T> futureSubmit = this.f28338a.submit(callable);
        try {
            return futureSubmit.get(j10, timeUnit);
        } catch (InterruptedException e10) {
            e = e10;
            futureSubmit.cancel(true);
            throw e;
        } catch (ExecutionException e11) {
            i(e11.getCause());
            throw new AssertionError();
        } catch (TimeoutException e12) {
            e = e12;
            futureSubmit.cancel(true);
            throw e;
        }
    }

    @Override // com.google.common.util.concurrent.c1
    public <T> T newProxy(T t10, Class<T> cls, long j10, TimeUnit timeUnit) {
        Preconditions.checkNotNull(t10);
        Preconditions.checkNotNull(cls);
        Preconditions.checkNotNull(timeUnit);
        d(j10);
        Preconditions.checkArgument(cls.isInterface(), "interfaceType must be an interface type");
        return (T) g(cls, new a(this, t10, j10, timeUnit, f(cls)));
    }

    @Override // com.google.common.util.concurrent.c1
    public void runUninterruptiblyWithTimeout(Runnable runnable, long j10, TimeUnit timeUnit) throws TimeoutException {
        Preconditions.checkNotNull(runnable);
        Preconditions.checkNotNull(timeUnit);
        d(j10);
        Future<?> futureSubmit = this.f28338a.submit(runnable);
        try {
            Uninterruptibles.getUninterruptibly(futureSubmit, j10, timeUnit);
        } catch (ExecutionException e10) {
            j(e10.getCause());
            throw new AssertionError();
        } catch (TimeoutException e11) {
            futureSubmit.cancel(true);
            throw e11;
        }
    }

    @Override // com.google.common.util.concurrent.c1
    public void runWithTimeout(Runnable runnable, long j10, TimeUnit timeUnit) throws Throwable {
        Preconditions.checkNotNull(runnable);
        Preconditions.checkNotNull(timeUnit);
        d(j10);
        Future<?> futureSubmit = this.f28338a.submit(runnable);
        try {
            futureSubmit.get(j10, timeUnit);
        } catch (InterruptedException e10) {
            e = e10;
            futureSubmit.cancel(true);
            throw e;
        } catch (ExecutionException e11) {
            j(e11.getCause());
            throw new AssertionError();
        } catch (TimeoutException e12) {
            e = e12;
            futureSubmit.cancel(true);
            throw e;
        }
    }
}
