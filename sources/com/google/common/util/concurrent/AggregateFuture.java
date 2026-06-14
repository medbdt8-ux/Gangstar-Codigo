package com.google.common.util.concurrent;

import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableCollection;
import com.google.common.collect.z5;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.logging.Level;

/* JADX INFO: loaded from: classes5.dex */
abstract class AggregateFuture extends j {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final j0 f28175p = new j0(AggregateFuture.class);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private ImmutableCollection f28176m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final boolean f28177n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final boolean f28178o;

    enum ReleaseResourcesReason {
        OUTPUT_FUTURE_DONE,
        ALL_INPUT_FUTURES_PROCESSED
    }

    AggregateFuture(ImmutableCollection immutableCollection, boolean z10, boolean z11) {
        super(immutableCollection.size());
        this.f28176m = (ImmutableCollection) Preconditions.checkNotNull(immutableCollection);
        this.f28177n = z10;
        this.f28178o = z11;
    }

    private static boolean L(Set set, Throwable th) {
        while (th != null) {
            if (!set.add(th)) {
                return false;
            }
            th = th.getCause();
        }
        return true;
    }

    private void N(int i10, Future future) {
        try {
            M(i10, Uninterruptibles.getUninterruptibly(future));
        } catch (ExecutionException e10) {
            Q(e10.getCause());
        } catch (Throwable th) {
            Q(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: O, reason: merged with bridge method [inline-methods] */
    public void T(ImmutableCollection immutableCollection) {
        int iH = H();
        Preconditions.checkState(iH >= 0, "Less than 0 remaining futures");
        if (iH == 0) {
            W(immutableCollection);
        }
    }

    private void Q(Throwable th) {
        Preconditions.checkNotNull(th);
        if (this.f28177n && !setException(th) && L(I(), th)) {
            U(th);
        } else if (th instanceof Error) {
            U(th);
        }
    }

    private static void U(Throwable th) {
        f28175p.a().log(Level.SEVERE, th instanceof Error ? "Input Future failed with Error" : "Got more than one input Future failure. Logging failures after the first", th);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: V, reason: merged with bridge method [inline-methods] */
    public void S(int i10, k0 k0Var) {
        try {
            if (k0Var.isCancelled()) {
                this.f28176m = null;
                cancel(false);
            } else {
                N(i10, k0Var);
            }
            T(null);
        } catch (Throwable th) {
            T(null);
            throw th;
        }
    }

    private void W(ImmutableCollection immutableCollection) {
        if (immutableCollection != null) {
            z5 it = immutableCollection.iterator();
            int i10 = 0;
            while (it.hasNext()) {
                Future future = (Future) it.next();
                if (!future.isCancelled()) {
                    N(i10, future);
                }
                i10++;
            }
        }
        G();
        P();
        X(ReleaseResourcesReason.ALL_INPUT_FUTURES_PROCESSED);
    }

    @Override // com.google.common.util.concurrent.j
    final void F(Set set) {
        Preconditions.checkNotNull(set);
        if (isCancelled()) {
            return;
        }
        Throwable thA = a();
        Objects.requireNonNull(thA);
        L(set, thA);
    }

    abstract void M(int i10, Object obj);

    abstract void P();

    final void R() {
        Objects.requireNonNull(this.f28176m);
        if (this.f28176m.isEmpty()) {
            P();
            return;
        }
        if (!this.f28177n) {
            final ImmutableCollection immutableCollection = this.f28178o ? this.f28176m : null;
            Runnable runnable = new Runnable() { // from class: com.google.common.util.concurrent.i
                @Override // java.lang.Runnable
                public final void run() {
                    this.f28393a.T(immutableCollection);
                }
            };
            z5 it = this.f28176m.iterator();
            while (it.hasNext()) {
                k0 k0Var = (k0) it.next();
                if (k0Var.isDone()) {
                    T(immutableCollection);
                } else {
                    k0Var.addListener(runnable, MoreExecutors.directExecutor());
                }
            }
            return;
        }
        z5 it2 = this.f28176m.iterator();
        final int i10 = 0;
        while (it2.hasNext()) {
            final k0 k0Var2 = (k0) it2.next();
            int i11 = i10 + 1;
            if (k0Var2.isDone()) {
                S(i10, k0Var2);
            } else {
                k0Var2.addListener(new Runnable() { // from class: com.google.common.util.concurrent.h
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f28386a.S(i10, k0Var2);
                    }
                }, MoreExecutors.directExecutor());
            }
            i10 = i11;
        }
    }

    void X(ReleaseResourcesReason releaseResourcesReason) {
        Preconditions.checkNotNull(releaseResourcesReason);
        this.f28176m = null;
    }

    @Override // com.google.common.util.concurrent.AbstractFuture
    protected final void m() {
        super.m();
        ImmutableCollection immutableCollection = this.f28176m;
        X(ReleaseResourcesReason.OUTPUT_FUTURE_DONE);
        if (isCancelled() && (immutableCollection != null)) {
            boolean zB = B();
            z5 it = immutableCollection.iterator();
            while (it.hasNext()) {
                ((Future) it.next()).cancel(zB);
            }
        }
    }

    @Override // com.google.common.util.concurrent.AbstractFuture
    protected final String y() {
        ImmutableCollection immutableCollection = this.f28176m;
        if (immutableCollection == null) {
            return super.y();
        }
        return "futures=" + immutableCollection;
    }
}
