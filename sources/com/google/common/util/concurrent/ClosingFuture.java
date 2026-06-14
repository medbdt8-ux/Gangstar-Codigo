package com.google.common.util.concurrent;

import com.google.common.base.Functions;
import com.google.common.base.MoreObjects;
import com.google.common.base.Preconditions;
import com.google.common.collect.FluentIterable;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.Lists;
import com.google.common.util.concurrent.Futures;
import java.io.Closeable;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicReference;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes5.dex */
public final class ClosingFuture<V> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final j0 f28184d = new j0(ClosingFuture.class);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AtomicReference f28185a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final CloseableList f28186b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final FluentFuture f28187c;

    enum State {
        OPEN,
        SUBSUMED,
        WILL_CLOSE,
        CLOSING,
        CLOSED,
        WILL_CREATE_VALUE_AND_CLOSER
    }

    class a implements Runnable {
        a(w wVar) {
        }

        @Override // java.lang.Runnable
        public void run() {
            ClosingFuture.r(null, ClosingFuture.this);
        }
    }

    class b implements Callable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ CloseableList f28196a;

        b(m mVar, CloseableList closeableList) {
            this.f28196a = closeableList;
        }

        @Override // java.util.concurrent.Callable
        public V call() throws Exception {
            t unused = this.f28196a.closer;
            throw null;
        }

        public String toString() {
            throw null;
        }
    }

    class c implements com.google.common.util.concurrent.k {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ CloseableList f28197a;

        c(k kVar, CloseableList closeableList) {
            this.f28197a = closeableList;
        }

        @Override // com.google.common.util.concurrent.k
        public k0 call() throws Exception {
            CloseableList closeableList = new CloseableList(null);
            try {
                t unused = closeableList.closer;
                throw null;
            } catch (Throwable th) {
                this.f28197a.b(closeableList, MoreExecutors.directExecutor());
                throw th;
            }
        }

        public String toString() {
            throw null;
        }
    }

    class d implements z {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Executor f28199b;

        d(Executor executor) {
            this.f28199b = executor;
        }

        @Override // com.google.common.util.concurrent.z
        public void onFailure(Throwable th) {
        }

        @Override // com.google.common.util.concurrent.z
        public void onSuccess(AutoCloseable autoCloseable) {
            ClosingFuture.this.f28186b.closer.eventuallyClose(autoCloseable, this.f28199b);
        }
    }

    class e implements com.google.common.util.concurrent.l {
        e(n nVar) {
        }

        @Override // com.google.common.util.concurrent.l
        public k0 apply(V v10) throws Exception {
            return ClosingFuture.this.f28186b.d(null, v10);
        }

        public String toString() {
            throw null;
        }
    }

    class f implements com.google.common.util.concurrent.l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ l f28201a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ClosingFuture f28202b;

        f(ClosingFuture closingFuture, l lVar) {
            this.f28201a = lVar;
            this.f28202b = closingFuture;
        }

        @Override // com.google.common.util.concurrent.l
        public k0 apply(V v10) throws Exception {
            return this.f28202b.f28186b.c(this.f28201a, v10);
        }

        public String toString() {
            return this.f28201a.toString();
        }
    }

    class g implements l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.google.common.util.concurrent.l f28203a;

        g(com.google.common.util.concurrent.l lVar) {
            this.f28203a = lVar;
        }

        @Override // com.google.common.util.concurrent.ClosingFuture.l
        public ClosingFuture<U> apply(t tVar, V v10) throws Exception {
            return ClosingFuture.from(this.f28203a.apply(v10));
        }
    }

    class h implements com.google.common.util.concurrent.l {
        h(n nVar) {
        }

        public String toString() {
            throw null;
        }

        @Override // com.google.common.util.concurrent.l
        public k0 apply(Throwable th) throws Exception {
            return ClosingFuture.this.f28186b.d(null, th);
        }
    }

    class i implements com.google.common.util.concurrent.l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ l f28205a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ClosingFuture f28206b;

        i(ClosingFuture closingFuture, l lVar) {
            this.f28205a = lVar;
            this.f28206b = closingFuture;
        }

        public String toString() {
            return this.f28205a.toString();
        }

        @Override // com.google.common.util.concurrent.l
        public k0 apply(Throwable th) throws Exception {
            return this.f28206b.f28186b.c(this.f28205a, th);
        }
    }

    class j implements Runnable {
        j() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ClosingFuture closingFuture = ClosingFuture.this;
            State state = State.WILL_CLOSE;
            State state2 = State.CLOSING;
            closingFuture.l(state, state2);
            ClosingFuture.this.m();
            ClosingFuture.this.l(state2, State.CLOSED);
        }
    }

    public interface k {
    }

    public interface l {
        ClosingFuture<Object> apply(t tVar, Object obj) throws Exception;
    }

    public interface m {
    }

    public interface n {
        Object apply(t tVar, Object obj);
    }

    public static class o {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final CloseableList f28208a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f28209b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        protected final ImmutableList f28210c;

        class a implements Callable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ d f28211a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ o f28212b;

            a(o oVar, d dVar) {
                this.f28211a = dVar;
                this.f28212b = oVar;
            }

            @Override // java.util.concurrent.Callable
            public V call() throws Exception {
                return (V) new u(this.f28212b.f28210c, null).c(this.f28211a, this.f28212b.f28208a);
            }

            public String toString() {
                return this.f28211a.toString();
            }
        }

        class b implements com.google.common.util.concurrent.k {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ c f28213a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ o f28214b;

            b(o oVar, c cVar) {
                this.f28213a = cVar;
                this.f28214b = oVar;
            }

            @Override // com.google.common.util.concurrent.k
            public k0 call() throws Exception {
                return new u(this.f28214b.f28210c, null).d(this.f28213a, this.f28214b.f28208a);
            }

            public String toString() {
                return this.f28213a.toString();
            }
        }

        public interface c {
            ClosingFuture<Object> call(t tVar, u uVar) throws Exception;
        }

        public interface d {
            Object call(t tVar, u uVar) throws Exception;
        }

        /* synthetic */ o(boolean z10, Iterable iterable, b bVar) {
            this(z10, iterable);
        }

        private Futures.c c() {
            return this.f28209b ? Futures.whenAllSucceed(d()) : Futures.whenAllComplete(d());
        }

        private ImmutableList d() {
            return FluentIterable.from(this.f28210c).transform(new com.google.common.base.d() { // from class: com.google.common.util.concurrent.p
                @Override // com.google.common.base.d
                public final Object apply(Object obj) {
                    return ClosingFuture.b((ClosingFuture) obj);
                }
            }).toList();
        }

        public <V> ClosingFuture<V> call(d dVar, Executor executor) {
            ClosingFuture<V> closingFuture = new ClosingFuture<>(c().call(new a(this, dVar), executor), (b) null);
            ((ClosingFuture) closingFuture).f28186b.b(this.f28208a, MoreExecutors.directExecutor());
            return closingFuture;
        }

        public <V> ClosingFuture<V> callAsync(c cVar, Executor executor) {
            ClosingFuture<V> closingFuture = new ClosingFuture<>(c().callAsync(new b(this, cVar), executor), (b) null);
            ((ClosingFuture) closingFuture).f28186b.b(this.f28208a, MoreExecutors.directExecutor());
            return closingFuture;
        }

        private o(boolean z10, Iterable iterable) {
            this.f28208a = new CloseableList(null);
            this.f28209b = z10;
            this.f28210c = ImmutableList.copyOf(iterable);
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                ((ClosingFuture) it.next()).i(this.f28208a);
            }
        }
    }

    public static final class p extends o {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final ClosingFuture f28215d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final ClosingFuture f28216e;

        class a implements o.d {
            a(d dVar) {
            }

            @Override // com.google.common.util.concurrent.ClosingFuture.o.d
            public Object call(t tVar, u uVar) throws Exception {
                uVar.getDone(p.this.f28215d);
                uVar.getDone(p.this.f28216e);
                throw null;
            }

            public String toString() {
                throw null;
            }
        }

        class b implements o.c {
            b(c cVar) {
            }

            @Override // com.google.common.util.concurrent.ClosingFuture.o.c
            public ClosingFuture<Object> call(t tVar, u uVar) throws Exception {
                uVar.getDone(p.this.f28215d);
                uVar.getDone(p.this.f28216e);
                throw null;
            }

            public String toString() {
                throw null;
            }
        }

        public interface c {
        }

        public interface d {
        }

        /* synthetic */ p(ClosingFuture closingFuture, ClosingFuture closingFuture2, b bVar) {
            this(closingFuture, closingFuture2);
        }

        public <U> ClosingFuture<U> call(d dVar, Executor executor) {
            return call(new a(dVar), executor);
        }

        public <U> ClosingFuture<U> callAsync(c cVar, Executor executor) {
            return callAsync(new b(cVar), executor);
        }

        private p(ClosingFuture closingFuture, ClosingFuture closingFuture2) {
            super(true, ImmutableList.of(closingFuture, closingFuture2), null);
            this.f28215d = closingFuture;
            this.f28216e = closingFuture2;
        }
    }

    public static final class q extends o {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final ClosingFuture f28219d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final ClosingFuture f28220e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final ClosingFuture f28221f;

        class a implements o.d {
            a(d dVar) {
            }

            @Override // com.google.common.util.concurrent.ClosingFuture.o.d
            public Object call(t tVar, u uVar) throws Exception {
                uVar.getDone(q.this.f28219d);
                uVar.getDone(q.this.f28220e);
                uVar.getDone(q.this.f28221f);
                throw null;
            }

            public String toString() {
                throw null;
            }
        }

        class b implements o.c {
            b(c cVar) {
            }

            @Override // com.google.common.util.concurrent.ClosingFuture.o.c
            public ClosingFuture<Object> call(t tVar, u uVar) throws Exception {
                uVar.getDone(q.this.f28219d);
                uVar.getDone(q.this.f28220e);
                uVar.getDone(q.this.f28221f);
                throw null;
            }

            public String toString() {
                throw null;
            }
        }

        public interface c {
        }

        public interface d {
        }

        /* synthetic */ q(ClosingFuture closingFuture, ClosingFuture closingFuture2, ClosingFuture closingFuture3, b bVar) {
            this(closingFuture, closingFuture2, closingFuture3);
        }

        public <U> ClosingFuture<U> call(d dVar, Executor executor) {
            return call(new a(dVar), executor);
        }

        public <U> ClosingFuture<U> callAsync(c cVar, Executor executor) {
            return callAsync(new b(cVar), executor);
        }

        private q(ClosingFuture closingFuture, ClosingFuture closingFuture2, ClosingFuture closingFuture3) {
            super(true, ImmutableList.of(closingFuture, closingFuture2, closingFuture3), null);
            this.f28219d = closingFuture;
            this.f28220e = closingFuture2;
            this.f28221f = closingFuture3;
        }
    }

    public static final class r extends o {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final ClosingFuture f28224d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final ClosingFuture f28225e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final ClosingFuture f28226f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final ClosingFuture f28227g;

        class a implements o.d {
            a(d dVar) {
            }

            @Override // com.google.common.util.concurrent.ClosingFuture.o.d
            public Object call(t tVar, u uVar) throws Exception {
                uVar.getDone(r.this.f28224d);
                uVar.getDone(r.this.f28225e);
                uVar.getDone(r.this.f28226f);
                uVar.getDone(r.this.f28227g);
                throw null;
            }

            public String toString() {
                throw null;
            }
        }

        class b implements o.c {
            b(c cVar) {
            }

            @Override // com.google.common.util.concurrent.ClosingFuture.o.c
            public ClosingFuture<Object> call(t tVar, u uVar) throws Exception {
                uVar.getDone(r.this.f28224d);
                uVar.getDone(r.this.f28225e);
                uVar.getDone(r.this.f28226f);
                uVar.getDone(r.this.f28227g);
                throw null;
            }

            public String toString() {
                throw null;
            }
        }

        public interface c {
        }

        public interface d {
        }

        /* synthetic */ r(ClosingFuture closingFuture, ClosingFuture closingFuture2, ClosingFuture closingFuture3, ClosingFuture closingFuture4, b bVar) {
            this(closingFuture, closingFuture2, closingFuture3, closingFuture4);
        }

        public <U> ClosingFuture<U> call(d dVar, Executor executor) {
            return call(new a(dVar), executor);
        }

        public <U> ClosingFuture<U> callAsync(c cVar, Executor executor) {
            return callAsync(new b(cVar), executor);
        }

        private r(ClosingFuture closingFuture, ClosingFuture closingFuture2, ClosingFuture closingFuture3, ClosingFuture closingFuture4) {
            super(true, ImmutableList.of(closingFuture, closingFuture2, closingFuture3, closingFuture4), null);
            this.f28224d = closingFuture;
            this.f28225e = closingFuture2;
            this.f28226f = closingFuture3;
            this.f28227g = closingFuture4;
        }
    }

    public static final class s extends o {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final ClosingFuture f28230d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final ClosingFuture f28231e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final ClosingFuture f28232f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final ClosingFuture f28233g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final ClosingFuture f28234h;

        class a implements o.d {
            a(d dVar) {
            }

            @Override // com.google.common.util.concurrent.ClosingFuture.o.d
            public Object call(t tVar, u uVar) throws Exception {
                uVar.getDone(s.this.f28230d);
                uVar.getDone(s.this.f28231e);
                uVar.getDone(s.this.f28232f);
                uVar.getDone(s.this.f28233g);
                uVar.getDone(s.this.f28234h);
                throw null;
            }

            public String toString() {
                throw null;
            }
        }

        class b implements o.c {
            b(c cVar) {
            }

            @Override // com.google.common.util.concurrent.ClosingFuture.o.c
            public ClosingFuture<Object> call(t tVar, u uVar) throws Exception {
                uVar.getDone(s.this.f28230d);
                uVar.getDone(s.this.f28231e);
                uVar.getDone(s.this.f28232f);
                uVar.getDone(s.this.f28233g);
                uVar.getDone(s.this.f28234h);
                throw null;
            }

            public String toString() {
                throw null;
            }
        }

        public interface c {
        }

        public interface d {
        }

        /* synthetic */ s(ClosingFuture closingFuture, ClosingFuture closingFuture2, ClosingFuture closingFuture3, ClosingFuture closingFuture4, ClosingFuture closingFuture5, b bVar) {
            this(closingFuture, closingFuture2, closingFuture3, closingFuture4, closingFuture5);
        }

        public <U> ClosingFuture<U> call(d dVar, Executor executor) {
            return call(new a(dVar), executor);
        }

        public <U> ClosingFuture<U> callAsync(c cVar, Executor executor) {
            return callAsync(new b(cVar), executor);
        }

        private s(ClosingFuture closingFuture, ClosingFuture closingFuture2, ClosingFuture closingFuture3, ClosingFuture closingFuture4, ClosingFuture closingFuture5) {
            super(true, ImmutableList.of(closingFuture, closingFuture2, closingFuture3, closingFuture4, closingFuture5), null);
            this.f28230d = closingFuture;
            this.f28231e = closingFuture2;
            this.f28232f = closingFuture3;
            this.f28233g = closingFuture4;
            this.f28234h = closingFuture5;
        }
    }

    public static final class t {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final CloseableList f28237a;

        t(CloseableList closeableList) {
            this.f28237a = closeableList;
        }

        public <C extends AutoCloseable> C eventuallyClose(C c10, Executor executor) {
            Preconditions.checkNotNull(executor);
            if (c10 != null) {
                this.f28237a.b(c10, executor);
            }
            return c10;
        }
    }

    public static final class u {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ImmutableList f28238a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private volatile boolean f28239b;

        /* synthetic */ u(ImmutableList immutableList, b bVar) {
            this(immutableList);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public Object c(o.d dVar, CloseableList closeableList) {
            this.f28239b = true;
            CloseableList closeableList2 = new CloseableList(null);
            try {
                return dVar.call(closeableList2.closer, this);
            } finally {
                closeableList.b(closeableList2, MoreExecutors.directExecutor());
                this.f28239b = false;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public FluentFuture d(o.c cVar, CloseableList closeableList) {
            this.f28239b = true;
            CloseableList closeableList2 = new CloseableList(null);
            try {
                ClosingFuture<Object> closingFutureCall = cVar.call(closeableList2.closer, this);
                closingFutureCall.i(closeableList);
                return ((ClosingFuture) closingFutureCall).f28187c;
            } finally {
                closeableList.b(closeableList2, MoreExecutors.directExecutor());
                this.f28239b = false;
            }
        }

        public final <D> D getDone(ClosingFuture<D> closingFuture) throws ExecutionException {
            Preconditions.checkState(this.f28239b);
            Preconditions.checkArgument(this.f28238a.contains(closingFuture));
            return (D) Futures.getDone(((ClosingFuture) closingFuture).f28187c);
        }

        private u(ImmutableList immutableList) {
            this.f28238a = (ImmutableList) Preconditions.checkNotNull(immutableList);
        }
    }

    public static final class v {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ClosingFuture f28240a;

        v(ClosingFuture closingFuture) {
            this.f28240a = (ClosingFuture) Preconditions.checkNotNull(closingFuture);
        }

        public void closeAsync() {
            this.f28240a.m();
        }

        public Object get() throws ExecutionException {
            return Futures.getDone(this.f28240a.f28187c);
        }
    }

    public interface w {
        void a(v vVar);
    }

    /* synthetic */ ClosingFuture(k0 k0Var, b bVar) {
        this(k0Var);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ FluentFuture b(ClosingFuture closingFuture) {
        return closingFuture.f28187c;
    }

    @Deprecated
    public static <C extends AutoCloseable> ClosingFuture<C> eventuallyClosing(k0 k0Var, Executor executor) {
        Preconditions.checkNotNull(executor);
        ClosingFuture<C> closingFuture = new ClosingFuture<>(Futures.nonCancellationPropagating(k0Var));
        Futures.addCallback(k0Var, new d(executor), MoreExecutors.directExecutor());
        return closingFuture;
    }

    public static <V> ClosingFuture<V> from(k0 k0Var) {
        return new ClosingFuture<>(k0Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i(CloseableList closeableList) {
        l(State.OPEN, State.SUBSUMED);
        closeableList.b(this.f28186b, MoreExecutors.directExecutor());
    }

    private ClosingFuture j(Class cls, l lVar, Executor executor) {
        Preconditions.checkNotNull(lVar);
        return p(this.f28187c.catchingAsync(cls, new i(this, lVar), executor));
    }

    private ClosingFuture k(Class cls, n nVar, Executor executor) {
        Preconditions.checkNotNull(nVar);
        return p(this.f28187c.catchingAsync(cls, new h(nVar), executor));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l(State state, State state2) {
        Preconditions.checkState(o(state, state2), "Expected state to be %s, but it was %s", state, state2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m() {
        f28184d.a().log(Level.FINER, "closing {0}", this);
        this.f28186b.close();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void n(final AutoCloseable autoCloseable, Executor executor) {
        if (autoCloseable == null) {
            return;
        }
        try {
            executor.execute(new Runnable() { // from class: com.google.common.util.concurrent.o
                @Override // java.lang.Runnable
                public final void run() {
                    ClosingFuture.q(autoCloseable);
                }
            });
        } catch (RejectedExecutionException e10) {
            j0 j0Var = f28184d;
            Logger loggerA = j0Var.a();
            Level level = Level.WARNING;
            if (loggerA.isLoggable(level)) {
                j0Var.a().log(level, String.format("while submitting close to %s; will close inline", executor), (Throwable) e10);
            }
            n(autoCloseable, MoreExecutors.directExecutor());
        }
    }

    private boolean o(State state, State state2) {
        return androidx.compose.animation.core.a.a(this.f28185a, state, state2);
    }

    private ClosingFuture p(FluentFuture fluentFuture) {
        ClosingFuture closingFuture = new ClosingFuture(fluentFuture);
        i(closingFuture.f28186b);
        return closingFuture;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void q(AutoCloseable autoCloseable) {
        try {
            autoCloseable.close();
        } catch (Exception e10) {
            q0.b(e10);
            f28184d.a().log(Level.WARNING, "thrown by close()", (Throwable) e10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void r(w wVar, ClosingFuture closingFuture) {
        wVar.a(new v(closingFuture));
    }

    public static <V> ClosingFuture<V> submit(m mVar, Executor executor) {
        Preconditions.checkNotNull(mVar);
        CloseableList closeableList = new CloseableList(null);
        TrustedListenableFutureTask trustedListenableFutureTaskE = TrustedListenableFutureTask.E(new b(mVar, closeableList));
        executor.execute(trustedListenableFutureTaskE);
        return new ClosingFuture<>(trustedListenableFutureTaskE, closeableList);
    }

    public static <V> ClosingFuture<V> submitAsync(k kVar, Executor executor) {
        Preconditions.checkNotNull(kVar);
        CloseableList closeableList = new CloseableList(null);
        TrustedListenableFutureTask trustedListenableFutureTaskC = TrustedListenableFutureTask.C(new c(kVar, closeableList));
        executor.execute(trustedListenableFutureTaskC);
        return new ClosingFuture<>(trustedListenableFutureTaskC, closeableList);
    }

    public static o whenAllComplete(Iterable<? extends ClosingFuture<?>> iterable) {
        return new o(false, iterable, null);
    }

    public static o whenAllSucceed(Iterable<? extends ClosingFuture<?>> iterable) {
        return new o(true, iterable, null);
    }

    public static <V, U> l withoutCloser(com.google.common.util.concurrent.l lVar) {
        Preconditions.checkNotNull(lVar);
        return new g(lVar);
    }

    public boolean cancel(boolean z10) {
        f28184d.a().log(Level.FINER, "cancelling {0}", this);
        boolean zCancel = this.f28187c.cancel(z10);
        if (zCancel) {
            m();
        }
        return zCancel;
    }

    public <X extends Throwable> ClosingFuture<V> catching(Class<X> cls, n nVar, Executor executor) {
        return k(cls, nVar, executor);
    }

    public <X extends Throwable> ClosingFuture<V> catchingAsync(Class<X> cls, l lVar, Executor executor) {
        return j(cls, lVar, executor);
    }

    protected void finalize() {
        if (((State) this.f28185a.get()).equals(State.OPEN)) {
            f28184d.a().log(Level.SEVERE, "Uh oh! An open ClosingFuture has leaked and will close: {0}", this);
            finishToFuture();
        }
    }

    public FluentFuture<V> finishToFuture() {
        if (o(State.OPEN, State.WILL_CLOSE)) {
            f28184d.a().log(Level.FINER, "will close {0}", this);
            this.f28187c.addListener(new j(), MoreExecutors.directExecutor());
        } else {
            int iOrdinal = ((State) this.f28185a.get()).ordinal();
            if (iOrdinal == 0) {
                throw new AssertionError();
            }
            if (iOrdinal == 1) {
                throw new IllegalStateException("Cannot call finishToFuture() after deriving another step");
            }
            if (iOrdinal == 2 || iOrdinal == 3 || iOrdinal == 4) {
                throw new IllegalStateException("Cannot call finishToFuture() twice");
            }
            if (iOrdinal == 5) {
                throw new IllegalStateException("Cannot call finishToFuture() after calling finishToValueAndCloser()");
            }
        }
        return this.f28187c;
    }

    public void finishToValueAndCloser(w wVar, Executor executor) {
        Preconditions.checkNotNull(wVar);
        if (o(State.OPEN, State.WILL_CREATE_VALUE_AND_CLOSER)) {
            this.f28187c.addListener(new a(wVar), executor);
            return;
        }
        int iOrdinal = ((State) this.f28185a.get()).ordinal();
        if (iOrdinal == 1) {
            throw new IllegalStateException("Cannot call finishToValueAndCloser() after deriving another step");
        }
        if (iOrdinal == 2 || iOrdinal == 3 || iOrdinal == 4) {
            throw new IllegalStateException("Cannot call finishToValueAndCloser() after calling finishToFuture()");
        }
        if (iOrdinal == 5) {
            throw new IllegalStateException("Cannot call finishToValueAndCloser() twice");
        }
        throw new AssertionError(this.f28185a);
    }

    public k0 statusFuture() {
        return Futures.nonCancellationPropagating(this.f28187c.transform(Functions.constant(null), MoreExecutors.directExecutor()));
    }

    public String toString() {
        return MoreObjects.toStringHelper(this).add("state", this.f28185a.get()).addValue(this.f28187c).toString();
    }

    public <U> ClosingFuture<U> transform(n nVar, Executor executor) {
        Preconditions.checkNotNull(nVar);
        return p(this.f28187c.transformAsync(new e(nVar), executor));
    }

    public <U> ClosingFuture<U> transformAsync(l lVar, Executor executor) {
        Preconditions.checkNotNull(lVar);
        return p(this.f28187c.transformAsync(new f(this, lVar), executor));
    }

    private static final class CloseableList extends IdentityHashMap<AutoCloseable, Executor> implements Closeable {
        private volatile boolean closed;
        private final t closer;
        private volatile CountDownLatch whenClosed;

        private CloseableList() {
            this.closer = new t(this);
        }

        void b(AutoCloseable autoCloseable, Executor executor) {
            Preconditions.checkNotNull(executor);
            if (autoCloseable == null) {
                return;
            }
            synchronized (this) {
                try {
                    if (this.closed) {
                        ClosingFuture.n(autoCloseable, executor);
                    } else {
                        put(autoCloseable, executor);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        FluentFuture c(l lVar, Object obj) {
            CloseableList closeableList = new CloseableList();
            try {
                ClosingFuture<Object> closingFutureApply = lVar.apply(closeableList.closer, obj);
                closingFutureApply.i(closeableList);
                return ((ClosingFuture) closingFutureApply).f28187c;
            } finally {
                b(closeableList, MoreExecutors.directExecutor());
            }
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (this.closed) {
                return;
            }
            synchronized (this) {
                try {
                    if (this.closed) {
                        return;
                    }
                    this.closed = true;
                    for (Map.Entry<AutoCloseable, Executor> entry : entrySet()) {
                        ClosingFuture.n(entry.getKey(), entry.getValue());
                    }
                    clear();
                    if (this.whenClosed != null) {
                        this.whenClosed.countDown();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        k0 d(n nVar, Object obj) {
            CloseableList closeableList = new CloseableList();
            try {
                return Futures.immediateFuture(nVar.apply(closeableList.closer, obj));
            } finally {
                b(closeableList, MoreExecutors.directExecutor());
            }
        }

        /* synthetic */ CloseableList(b bVar) {
            this();
        }
    }

    private ClosingFuture(k0 k0Var) {
        this(k0Var, new CloseableList(null));
    }

    public static o whenAllComplete(ClosingFuture<?> closingFuture, ClosingFuture<?>... closingFutureArr) {
        return whenAllComplete(Lists.asList(closingFuture, closingFutureArr));
    }

    public static <V1, V2> p whenAllSucceed(ClosingFuture<V1> closingFuture, ClosingFuture<V2> closingFuture2) {
        return new p(closingFuture, closingFuture2, null);
    }

    private ClosingFuture(k0 k0Var, CloseableList closeableList) {
        this.f28185a = new AtomicReference(State.OPEN);
        this.f28187c = FluentFuture.from(k0Var);
        this.f28186b = closeableList;
    }

    public static <V1, V2, V3> q whenAllSucceed(ClosingFuture<V1> closingFuture, ClosingFuture<V2> closingFuture2, ClosingFuture<V3> closingFuture3) {
        return new q(closingFuture, closingFuture2, closingFuture3, null);
    }

    public static <V1, V2, V3, V4> r whenAllSucceed(ClosingFuture<V1> closingFuture, ClosingFuture<V2> closingFuture2, ClosingFuture<V3> closingFuture3, ClosingFuture<V4> closingFuture4) {
        return new r(closingFuture, closingFuture2, closingFuture3, closingFuture4, null);
    }

    public static <V1, V2, V3, V4, V5> s whenAllSucceed(ClosingFuture<V1> closingFuture, ClosingFuture<V2> closingFuture2, ClosingFuture<V3> closingFuture3, ClosingFuture<V4> closingFuture4, ClosingFuture<V5> closingFuture5) {
        return new s(closingFuture, closingFuture2, closingFuture3, closingFuture4, closingFuture5, null);
    }

    public static o whenAllSucceed(ClosingFuture<?> closingFuture, ClosingFuture<?> closingFuture2, ClosingFuture<?> closingFuture3, ClosingFuture<?> closingFuture4, ClosingFuture<?> closingFuture5, ClosingFuture<?> closingFuture6, ClosingFuture<?>... closingFutureArr) {
        return whenAllSucceed(FluentIterable.of(closingFuture, closingFuture2, closingFuture3, closingFuture4, closingFuture5, closingFuture6).append(closingFutureArr));
    }
}
