package com.google.common.util.concurrent;

import com.google.common.base.Preconditions;
import com.google.common.util.concurrent.FluentFuture;
import com.ironsource.C3411b4;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes5.dex */
abstract class g extends FluentFuture.a implements Runnable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    k0 f28384i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    Object f28385j;

    private static final class a extends g {
        a(k0 k0Var, l lVar) {
            super(k0Var, lVar);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.util.concurrent.g
        /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
        public k0 E(l lVar, Object obj) throws Exception {
            k0 k0VarApply = lVar.apply(obj);
            Preconditions.checkNotNull(k0VarApply, "AsyncFunction.apply returned null instead of a Future. Did you mean to return immediateFuture(null)? %s", lVar);
            return k0VarApply;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.util.concurrent.g
        /* JADX INFO: renamed from: H, reason: merged with bridge method [inline-methods] */
        public void F(k0 k0Var) {
            setFuture(k0Var);
        }
    }

    private static final class b extends g {
        b(k0 k0Var, com.google.common.base.d dVar) {
            super(k0Var, dVar);
        }

        @Override // com.google.common.util.concurrent.g
        void F(Object obj) {
            set(obj);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.util.concurrent.g
        /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
        public Object E(com.google.common.base.d dVar, Object obj) {
            return dVar.apply(obj);
        }
    }

    g(k0 k0Var, Object obj) {
        this.f28384i = (k0) Preconditions.checkNotNull(k0Var);
        this.f28385j = Preconditions.checkNotNull(obj);
    }

    static k0 C(k0 k0Var, com.google.common.base.d dVar, Executor executor) {
        Preconditions.checkNotNull(dVar);
        b bVar = new b(k0Var, dVar);
        k0Var.addListener(bVar, MoreExecutors.d(executor, bVar));
        return bVar;
    }

    static k0 D(k0 k0Var, l lVar, Executor executor) {
        Preconditions.checkNotNull(executor);
        a aVar = new a(k0Var, lVar);
        k0Var.addListener(aVar, MoreExecutors.d(executor, aVar));
        return aVar;
    }

    abstract Object E(Object obj, Object obj2);

    abstract void F(Object obj);

    @Override // com.google.common.util.concurrent.AbstractFuture
    protected final void m() {
        x(this.f28384i);
        this.f28384i = null;
        this.f28385j = null;
    }

    @Override // java.lang.Runnable
    public final void run() {
        k0 k0Var = this.f28384i;
        Object obj = this.f28385j;
        if ((isCancelled() | (k0Var == null)) || (obj == null)) {
            return;
        }
        this.f28384i = null;
        if (k0Var.isCancelled()) {
            setFuture(k0Var);
            return;
        }
        try {
            try {
                Object objE = E(obj, Futures.getDone(k0Var));
                this.f28385j = null;
                F(objE);
            } catch (Throwable th) {
                try {
                    q0.b(th);
                    setException(th);
                } finally {
                    this.f28385j = null;
                }
            }
        } catch (Error e10) {
            setException(e10);
        } catch (CancellationException unused) {
            cancel(false);
        } catch (ExecutionException e11) {
            setException(e11.getCause());
        } catch (Exception e12) {
            setException(e12);
        }
    }

    @Override // com.google.common.util.concurrent.AbstractFuture
    protected String y() {
        String str;
        k0 k0Var = this.f28384i;
        Object obj = this.f28385j;
        String strY = super.y();
        if (k0Var != null) {
            str = "inputFuture=[" + k0Var + "], ";
        } else {
            str = "";
        }
        if (obj != null) {
            return str + "function=[" + obj + C3411b4.j.f36702e;
        }
        if (strY == null) {
            return null;
        }
        return str + strY;
    }
}
