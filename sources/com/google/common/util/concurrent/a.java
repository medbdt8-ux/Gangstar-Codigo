package com.google.common.util.concurrent;

import com.google.common.base.Preconditions;
import com.google.common.util.concurrent.FluentFuture;
import com.google.common.util.concurrent.internal.InternalFutures;
import com.ironsource.C3411b4;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes5.dex */
abstract class a extends FluentFuture.a implements Runnable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    k0 f28365i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    Class f28366j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    Object f28367k;

    /* JADX INFO: renamed from: com.google.common.util.concurrent.a$a, reason: collision with other inner class name */
    private static final class C0368a extends a {
        C0368a(k0 k0Var, Class cls, l lVar) {
            super(k0Var, cls, lVar);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.util.concurrent.a
        /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
        public k0 E(l lVar, Throwable th) throws Exception {
            k0 k0VarApply = lVar.apply(th);
            Preconditions.checkNotNull(k0VarApply, "AsyncFunction.apply returned null instead of a Future. Did you mean to return immediateFuture(null)? %s", lVar);
            return k0VarApply;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.util.concurrent.a
        /* JADX INFO: renamed from: H, reason: merged with bridge method [inline-methods] */
        public void F(k0 k0Var) {
            setFuture(k0Var);
        }
    }

    private static final class b extends a {
        b(k0 k0Var, Class cls, com.google.common.base.d dVar) {
            super(k0Var, cls, dVar);
        }

        @Override // com.google.common.util.concurrent.a
        void F(Object obj) {
            set(obj);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.util.concurrent.a
        /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
        public Object E(com.google.common.base.d dVar, Throwable th) {
            return dVar.apply(th);
        }
    }

    a(k0 k0Var, Class cls, Object obj) {
        this.f28365i = (k0) Preconditions.checkNotNull(k0Var);
        this.f28366j = (Class) Preconditions.checkNotNull(cls);
        this.f28367k = Preconditions.checkNotNull(obj);
    }

    static k0 C(k0 k0Var, Class cls, com.google.common.base.d dVar, Executor executor) {
        b bVar = new b(k0Var, cls, dVar);
        k0Var.addListener(bVar, MoreExecutors.d(executor, bVar));
        return bVar;
    }

    static k0 D(k0 k0Var, Class cls, l lVar, Executor executor) {
        C0368a c0368a = new C0368a(k0Var, cls, lVar);
        k0Var.addListener(c0368a, MoreExecutors.d(executor, c0368a));
        return c0368a;
    }

    abstract Object E(Object obj, Throwable th);

    abstract void F(Object obj);

    @Override // com.google.common.util.concurrent.AbstractFuture
    protected final void m() {
        x(this.f28365i);
        this.f28365i = null;
        this.f28366j = null;
        this.f28367k = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        k0 k0Var = this.f28365i;
        Class cls = this.f28366j;
        Object obj = this.f28367k;
        if (((obj == null) || ((k0Var == 0) | (cls == null))) || isCancelled()) {
            return;
        }
        this.f28365i = null;
        try {
            th = k0Var instanceof com.google.common.util.concurrent.internal.a ? InternalFutures.tryInternalFastPathGetFailure((com.google.common.util.concurrent.internal.a) k0Var) : null;
        } catch (ExecutionException e10) {
            Throwable cause = e10.getCause();
            if (cause == null) {
                cause = new NullPointerException("Future type " + k0Var.getClass() + " threw " + e10.getClass() + " without a cause");
            }
            th = cause;
        } catch (Throwable th) {
            th = th;
        }
        Object done = th == null ? Futures.getDone(k0Var) : null;
        if (th == null) {
            set(o0.a(done));
            return;
        }
        if (!q0.a(th, cls)) {
            setFuture(k0Var);
            return;
        }
        try {
            Object objE = E(obj, th);
            this.f28366j = null;
            this.f28367k = null;
            F(objE);
        } catch (Throwable th2) {
            try {
                q0.b(th2);
                setException(th2);
            } finally {
                this.f28366j = null;
                this.f28367k = null;
            }
        }
    }

    @Override // com.google.common.util.concurrent.AbstractFuture
    protected String y() {
        String str;
        k0 k0Var = this.f28365i;
        Class cls = this.f28366j;
        Object obj = this.f28367k;
        String strY = super.y();
        if (k0Var != null) {
            str = "inputFuture=[" + k0Var + "], ";
        } else {
            str = "";
        }
        if (cls == null || obj == null) {
            if (strY == null) {
                return null;
            }
            return str + strY;
        }
        return str + "exceptionType=[" + cls + "], fallback=[" + obj + C3411b4.j.f36702e;
    }
}
