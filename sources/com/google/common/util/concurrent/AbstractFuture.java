package com.google.common.util.concurrent;

import com.google.common.base.Preconditions;
import com.google.common.base.Strings;
import com.google.common.util.concurrent.internal.InternalFutures;
import com.ironsource.C3411b4;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.tapjoy.TJAdUnitConstants;
import java.lang.reflect.Field;
import java.security.AccessController;
import java.security.PrivilegedActionException;
import java.security.PrivilegedExceptionAction;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
import java.util.logging.Logger;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractFuture extends com.google.common.util.concurrent.internal.a implements k0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final boolean f28136e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static final j0 f28137f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final b f28138g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final Object f28139h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private volatile Object f28140a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile d f28141b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile k f28142c;

    private static final class Failure {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final Failure f28143b = new Failure(new Throwable("Failure occurred while trying to finish a future.") { // from class: com.google.common.util.concurrent.AbstractFuture.Failure.1
            @Override // java.lang.Throwable
            public synchronized Throwable fillInStackTrace() {
                return this;
            }
        });

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Throwable f28144a;

        Failure(Throwable th) {
            this.f28144a = (Throwable) Preconditions.checkNotNull(th);
        }
    }

    private static abstract class b {
        private b() {
        }

        abstract boolean a(AbstractFuture abstractFuture, d dVar, d dVar2);

        abstract boolean b(AbstractFuture abstractFuture, Object obj, Object obj2);

        abstract boolean c(AbstractFuture abstractFuture, k kVar, k kVar2);

        abstract d d(AbstractFuture abstractFuture, d dVar);

        abstract k e(AbstractFuture abstractFuture, k kVar);

        abstract void f(k kVar, k kVar2);

        abstract void g(k kVar, Thread thread);
    }

    private static final class c {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        static final c f28145c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        static final c f28146d;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final boolean f28147a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Throwable f28148b;

        static {
            if (AbstractFuture.f28136e) {
                f28146d = null;
                f28145c = null;
            } else {
                f28146d = new c(false, null);
                f28145c = new c(true, null);
            }
        }

        c(boolean z10, Throwable th) {
            this.f28147a = z10;
            this.f28148b = th;
        }
    }

    private static final class e extends b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final AtomicReferenceFieldUpdater f28153a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final AtomicReferenceFieldUpdater f28154b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final AtomicReferenceFieldUpdater f28155c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final AtomicReferenceFieldUpdater f28156d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final AtomicReferenceFieldUpdater f28157e;

        e(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater5) {
            super();
            this.f28153a = atomicReferenceFieldUpdater;
            this.f28154b = atomicReferenceFieldUpdater2;
            this.f28155c = atomicReferenceFieldUpdater3;
            this.f28156d = atomicReferenceFieldUpdater4;
            this.f28157e = atomicReferenceFieldUpdater5;
        }

        @Override // com.google.common.util.concurrent.AbstractFuture.b
        boolean a(AbstractFuture abstractFuture, d dVar, d dVar2) {
            return androidx.concurrent.futures.a.a(this.f28156d, abstractFuture, dVar, dVar2);
        }

        @Override // com.google.common.util.concurrent.AbstractFuture.b
        boolean b(AbstractFuture abstractFuture, Object obj, Object obj2) {
            return androidx.concurrent.futures.a.a(this.f28157e, abstractFuture, obj, obj2);
        }

        @Override // com.google.common.util.concurrent.AbstractFuture.b
        boolean c(AbstractFuture abstractFuture, k kVar, k kVar2) {
            return androidx.concurrent.futures.a.a(this.f28155c, abstractFuture, kVar, kVar2);
        }

        @Override // com.google.common.util.concurrent.AbstractFuture.b
        d d(AbstractFuture abstractFuture, d dVar) {
            return (d) this.f28156d.getAndSet(abstractFuture, dVar);
        }

        @Override // com.google.common.util.concurrent.AbstractFuture.b
        k e(AbstractFuture abstractFuture, k kVar) {
            return (k) this.f28155c.getAndSet(abstractFuture, kVar);
        }

        @Override // com.google.common.util.concurrent.AbstractFuture.b
        void f(k kVar, k kVar2) {
            this.f28154b.lazySet(kVar, kVar2);
        }

        @Override // com.google.common.util.concurrent.AbstractFuture.b
        void g(k kVar, Thread thread) {
            this.f28153a.lazySet(kVar, thread);
        }
    }

    private static final class f implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final AbstractFuture f28158a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final k0 f28159b;

        f(AbstractFuture abstractFuture, k0 k0Var) {
            this.f28158a = abstractFuture;
            this.f28159b = k0Var;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f28158a.f28140a != this) {
                return;
            }
            if (AbstractFuture.f28138g.b(this.f28158a, this, AbstractFuture.u(this.f28159b))) {
                AbstractFuture.r(this.f28158a, false);
            }
        }
    }

    private static final class g extends b {
        private g() {
            super();
        }

        @Override // com.google.common.util.concurrent.AbstractFuture.b
        boolean a(AbstractFuture abstractFuture, d dVar, d dVar2) {
            synchronized (abstractFuture) {
                try {
                    if (abstractFuture.f28141b != dVar) {
                        return false;
                    }
                    abstractFuture.f28141b = dVar2;
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // com.google.common.util.concurrent.AbstractFuture.b
        boolean b(AbstractFuture abstractFuture, Object obj, Object obj2) {
            synchronized (abstractFuture) {
                try {
                    if (abstractFuture.f28140a != obj) {
                        return false;
                    }
                    abstractFuture.f28140a = obj2;
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // com.google.common.util.concurrent.AbstractFuture.b
        boolean c(AbstractFuture abstractFuture, k kVar, k kVar2) {
            synchronized (abstractFuture) {
                try {
                    if (abstractFuture.f28142c != kVar) {
                        return false;
                    }
                    abstractFuture.f28142c = kVar2;
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // com.google.common.util.concurrent.AbstractFuture.b
        d d(AbstractFuture abstractFuture, d dVar) {
            d dVar2;
            synchronized (abstractFuture) {
                try {
                    dVar2 = abstractFuture.f28141b;
                    if (dVar2 != dVar) {
                        abstractFuture.f28141b = dVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return dVar2;
        }

        @Override // com.google.common.util.concurrent.AbstractFuture.b
        k e(AbstractFuture abstractFuture, k kVar) {
            k kVar2;
            synchronized (abstractFuture) {
                try {
                    kVar2 = abstractFuture.f28142c;
                    if (kVar2 != kVar) {
                        abstractFuture.f28142c = kVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return kVar2;
        }

        @Override // com.google.common.util.concurrent.AbstractFuture.b
        void f(k kVar, k kVar2) {
            kVar.f28168b = kVar2;
        }

        @Override // com.google.common.util.concurrent.AbstractFuture.b
        void g(k kVar, Thread thread) {
            kVar.f28167a = thread;
        }
    }

    interface h extends k0 {
        @Override // com.google.common.util.concurrent.k0
        /* synthetic */ void addListener(Runnable runnable, Executor executor);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static abstract class i extends AbstractFuture implements h {
        i() {
        }

        @Override // com.google.common.util.concurrent.AbstractFuture, com.google.common.util.concurrent.k0
        public void addListener(Runnable runnable, Executor executor) {
            super.addListener(runnable, executor);
        }

        @Override // com.google.common.util.concurrent.AbstractFuture, java.util.concurrent.Future
        public boolean cancel(boolean z10) {
            return super.cancel(z10);
        }

        @Override // com.google.common.util.concurrent.AbstractFuture, java.util.concurrent.Future
        public Object get() throws ExecutionException, InterruptedException {
            return super.get();
        }

        @Override // com.google.common.util.concurrent.AbstractFuture, java.util.concurrent.Future
        public boolean isCancelled() {
            return super.isCancelled();
        }

        @Override // com.google.common.util.concurrent.AbstractFuture, java.util.concurrent.Future
        public final boolean isDone() {
            return super.isDone();
        }

        @Override // com.google.common.util.concurrent.AbstractFuture, java.util.concurrent.Future
        public final Object get(long j10, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
            return super.get(j10, timeUnit);
        }
    }

    private static final class j extends b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final Unsafe f28160a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final long f28161b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        static final long f28162c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        static final long f28163d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        static final long f28164e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        static final long f28165f;

        class a implements PrivilegedExceptionAction {
            a() {
            }

            @Override // java.security.PrivilegedExceptionAction
            public Unsafe run() throws Exception {
                for (Field field : Unsafe.class.getDeclaredFields()) {
                    field.setAccessible(true);
                    Object obj = field.get(null);
                    if (Unsafe.class.isInstance(obj)) {
                        return (Unsafe) Unsafe.class.cast(obj);
                    }
                }
                throw new NoSuchFieldError("the Unsafe");
            }
        }

        static {
            Unsafe unsafe;
            try {
                try {
                    unsafe = Unsafe.getUnsafe();
                } catch (PrivilegedActionException e10) {
                    throw new RuntimeException("Could not initialize intrinsics", e10.getCause());
                }
            } catch (SecurityException unused) {
                unsafe = (Unsafe) AccessController.doPrivileged(new a());
            }
            try {
                f28162c = unsafe.objectFieldOffset(AbstractFuture.class.getDeclaredField("c"));
                f28161b = unsafe.objectFieldOffset(AbstractFuture.class.getDeclaredField(DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B));
                f28163d = unsafe.objectFieldOffset(AbstractFuture.class.getDeclaredField("a"));
                f28164e = unsafe.objectFieldOffset(k.class.getDeclaredField("a"));
                f28165f = unsafe.objectFieldOffset(k.class.getDeclaredField(DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B));
                f28160a = unsafe;
            } catch (NoSuchFieldException e11) {
                throw new RuntimeException(e11);
            }
        }

        private j() {
            super();
        }

        @Override // com.google.common.util.concurrent.AbstractFuture.b
        boolean a(AbstractFuture abstractFuture, d dVar, d dVar2) {
            return com.google.android.gms.internal.ads.o.a(f28160a, abstractFuture, f28161b, dVar, dVar2);
        }

        @Override // com.google.common.util.concurrent.AbstractFuture.b
        boolean b(AbstractFuture abstractFuture, Object obj, Object obj2) {
            return com.google.android.gms.internal.ads.o.a(f28160a, abstractFuture, f28163d, obj, obj2);
        }

        @Override // com.google.common.util.concurrent.AbstractFuture.b
        boolean c(AbstractFuture abstractFuture, k kVar, k kVar2) {
            return com.google.android.gms.internal.ads.o.a(f28160a, abstractFuture, f28162c, kVar, kVar2);
        }

        @Override // com.google.common.util.concurrent.AbstractFuture.b
        d d(AbstractFuture abstractFuture, d dVar) {
            d dVar2;
            do {
                dVar2 = abstractFuture.f28141b;
                if (dVar == dVar2) {
                    return dVar2;
                }
            } while (!a(abstractFuture, dVar2, dVar));
            return dVar2;
        }

        @Override // com.google.common.util.concurrent.AbstractFuture.b
        k e(AbstractFuture abstractFuture, k kVar) {
            k kVar2;
            do {
                kVar2 = abstractFuture.f28142c;
                if (kVar == kVar2) {
                    return kVar2;
                }
            } while (!c(abstractFuture, kVar2, kVar));
            return kVar2;
        }

        @Override // com.google.common.util.concurrent.AbstractFuture.b
        void f(k kVar, k kVar2) {
            f28160a.putObject(kVar, f28165f, kVar2);
        }

        @Override // com.google.common.util.concurrent.AbstractFuture.b
        void g(k kVar, Thread thread) {
            f28160a.putObject(kVar, f28164e, thread);
        }
    }

    private static final class k {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        static final k f28166c = new k(false);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        volatile Thread f28167a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        volatile k f28168b;

        k(boolean z10) {
        }

        void a(k kVar) {
            AbstractFuture.f28138g.f(this, kVar);
        }

        void b() {
            Thread thread = this.f28167a;
            if (thread != null) {
                this.f28167a = null;
                LockSupport.unpark(thread);
            }
        }

        k() {
            AbstractFuture.f28138g.g(this, Thread.currentThread());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Error] */
    /* JADX WARN: Type inference failed for: r0v5, types: [java.util.logging.Logger] */
    /* JADX WARN: Type inference failed for: r3v3, types: [com.google.common.util.concurrent.AbstractFuture$a] */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r3v9 */
    static {
        boolean z10;
        b gVar;
        try {
            z10 = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", TJAdUnitConstants.String.FALSE));
        } catch (SecurityException unused) {
            z10 = false;
        }
        f28136e = z10;
        f28137f = new j0(AbstractFuture.class);
        ?? r32 = 0;
        r32 = 0;
        try {
            gVar = new j();
            e = null;
        } catch (Error | Exception e10) {
            e = e10;
            try {
                gVar = new e(AtomicReferenceFieldUpdater.newUpdater(k.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(k.class, k.class, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B), AtomicReferenceFieldUpdater.newUpdater(AbstractFuture.class, k.class, "c"), AtomicReferenceFieldUpdater.newUpdater(AbstractFuture.class, d.class, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B), AtomicReferenceFieldUpdater.newUpdater(AbstractFuture.class, Object.class, "a"));
            } catch (Error | Exception e11) {
                gVar = new g();
                r32 = e11;
            }
        }
        f28138g = gVar;
        if (r32 != 0) {
            j0 j0Var = f28137f;
            Logger loggerA = j0Var.a();
            Level level = Level.SEVERE;
            loggerA.log(level, "UnsafeAtomicHelper is broken!", e);
            j0Var.a().log(level, "SafeAtomicHelper is broken!", r32);
        }
        f28139h = new Object();
    }

    protected AbstractFuture() {
    }

    private void A(k kVar) {
        kVar.f28167a = null;
        while (true) {
            k kVar2 = this.f28142c;
            if (kVar2 == k.f28166c) {
                return;
            }
            k kVar3 = null;
            while (kVar2 != null) {
                k kVar4 = kVar2.f28168b;
                if (kVar2.f28167a != null) {
                    kVar3 = kVar2;
                } else if (kVar3 != null) {
                    kVar3.f28168b = kVar4;
                    if (kVar3.f28167a == null) {
                        break;
                    }
                } else if (!f28138g.c(this, kVar2, kVar4)) {
                    break;
                }
                kVar2 = kVar4;
            }
            return;
        }
    }

    private void k(StringBuilder sb2) {
        try {
            Object objV = v(this);
            sb2.append("SUCCESS, result=[");
            n(sb2, objV);
            sb2.append(C3411b4.j.f36702e);
        } catch (CancellationException unused) {
            sb2.append("CANCELLED");
        } catch (ExecutionException e10) {
            sb2.append("FAILURE, cause=[");
            sb2.append(e10.getCause());
            sb2.append(C3411b4.j.f36702e);
        } catch (Exception e11) {
            sb2.append("UNKNOWN, cause=[");
            sb2.append(e11.getClass());
            sb2.append(" thrown from get()]");
        }
    }

    private void l(StringBuilder sb2) {
        String strEmptyToNull;
        int length = sb2.length();
        sb2.append("PENDING");
        Object obj = this.f28140a;
        if (obj instanceof f) {
            sb2.append(", setFuture=[");
            o(sb2, ((f) obj).f28159b);
            sb2.append(C3411b4.j.f36702e);
        } else {
            try {
                strEmptyToNull = Strings.emptyToNull(y());
            } catch (Exception | StackOverflowError e10) {
                strEmptyToNull = "Exception thrown from implementation: " + e10.getClass();
            }
            if (strEmptyToNull != null) {
                sb2.append(", info=[");
                sb2.append(strEmptyToNull);
                sb2.append(C3411b4.j.f36702e);
            }
        }
        if (isDone()) {
            sb2.delete(length, sb2.length());
            k(sb2);
        }
    }

    private void n(StringBuilder sb2, Object obj) {
        if (obj == null) {
            sb2.append("null");
        } else {
            if (obj == this) {
                sb2.append("this future");
                return;
            }
            sb2.append(obj.getClass().getName());
            sb2.append("@");
            sb2.append(Integer.toHexString(System.identityHashCode(obj)));
        }
    }

    private void o(StringBuilder sb2, Object obj) {
        try {
            if (obj == this) {
                sb2.append("this future");
            } else {
                sb2.append(obj);
            }
        } catch (Exception e10) {
            e = e10;
            sb2.append("Exception thrown from implementation: ");
            sb2.append(e.getClass());
        } catch (StackOverflowError e11) {
            e = e11;
            sb2.append("Exception thrown from implementation: ");
            sb2.append(e.getClass());
        }
    }

    private static CancellationException p(String str, Throwable th) {
        CancellationException cancellationException = new CancellationException(str);
        cancellationException.initCause(th);
        return cancellationException;
    }

    private d q(d dVar) {
        d dVar2 = dVar;
        d dVarD = f28138g.d(this, d.f28149d);
        while (dVarD != null) {
            d dVar3 = dVarD.f28152c;
            dVarD.f28152c = dVar2;
            dVar2 = dVarD;
            dVarD = dVar3;
        }
        return dVar2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void r(AbstractFuture abstractFuture, boolean z10) {
        d dVar = null;
        while (true) {
            abstractFuture.z();
            if (z10) {
                abstractFuture.w();
                z10 = false;
            }
            abstractFuture.m();
            d dVarQ = abstractFuture.q(dVar);
            while (dVarQ != null) {
                dVar = dVarQ.f28152c;
                Runnable runnable = dVarQ.f28150a;
                Objects.requireNonNull(runnable);
                Runnable runnable2 = runnable;
                if (runnable2 instanceof f) {
                    f fVar = (f) runnable2;
                    abstractFuture = fVar.f28158a;
                    if (abstractFuture.f28140a == fVar) {
                        if (f28138g.b(abstractFuture, fVar, u(fVar.f28159b))) {
                            break;
                        }
                    } else {
                        continue;
                    }
                } else {
                    Executor executor = dVarQ.f28151b;
                    Objects.requireNonNull(executor);
                    s(runnable2, executor);
                }
                dVarQ = dVar;
            }
            return;
        }
    }

    private static void s(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (Exception e10) {
            f28137f.a().log(Level.SEVERE, "RuntimeException while executing runnable " + runnable + " with executor " + executor, (Throwable) e10);
        }
    }

    private Object t(Object obj) throws ExecutionException {
        if (obj instanceof c) {
            throw p("Task was cancelled.", ((c) obj).f28148b);
        }
        if (obj instanceof Failure) {
            throw new ExecutionException(((Failure) obj).f28144a);
        }
        return obj == f28139h ? o0.b() : obj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static Object u(k0 k0Var) {
        Throwable thTryInternalFastPathGetFailure;
        if (k0Var instanceof h) {
            Object cVar = ((AbstractFuture) k0Var).f28140a;
            if (cVar instanceof c) {
                c cVar2 = (c) cVar;
                if (cVar2.f28147a) {
                    cVar = cVar2.f28148b != null ? new c(false, cVar2.f28148b) : c.f28146d;
                }
            }
            Objects.requireNonNull(cVar);
            return cVar;
        }
        if ((k0Var instanceof com.google.common.util.concurrent.internal.a) && (thTryInternalFastPathGetFailure = InternalFutures.tryInternalFastPathGetFailure((com.google.common.util.concurrent.internal.a) k0Var)) != null) {
            return new Failure(thTryInternalFastPathGetFailure);
        }
        boolean zIsCancelled = k0Var.isCancelled();
        if ((!f28136e) && zIsCancelled) {
            c cVar3 = c.f28146d;
            Objects.requireNonNull(cVar3);
            return cVar3;
        }
        try {
            Object objV = v(k0Var);
            if (!zIsCancelled) {
                return objV == null ? f28139h : objV;
            }
            return new c(false, new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: " + k0Var));
        } catch (Error e10) {
            e = e10;
            return new Failure(e);
        } catch (CancellationException e11) {
            if (zIsCancelled) {
                return new c(false, e11);
            }
            return new Failure(new IllegalArgumentException("get() threw CancellationException, despite reporting isCancelled() == false: " + k0Var, e11));
        } catch (ExecutionException e12) {
            if (!zIsCancelled) {
                return new Failure(e12.getCause());
            }
            return new c(false, new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: " + k0Var, e12));
        } catch (Exception e13) {
            e = e13;
            return new Failure(e);
        }
    }

    private static Object v(Future future) {
        Object obj;
        boolean z10 = false;
        while (true) {
            try {
                obj = future.get();
                break;
            } catch (InterruptedException unused) {
                z10 = true;
            } catch (Throwable th) {
                if (z10) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (z10) {
            Thread.currentThread().interrupt();
        }
        return obj;
    }

    private void z() {
        for (k kVarE = f28138g.e(this, k.f28166c); kVarE != null; kVarE = kVarE.f28168b) {
            kVarE.b();
        }
    }

    protected final boolean B() {
        Object obj = this.f28140a;
        return (obj instanceof c) && ((c) obj).f28147a;
    }

    @Override // com.google.common.util.concurrent.internal.a
    protected final Throwable a() {
        if (!(this instanceof h)) {
            return null;
        }
        Object obj = this.f28140a;
        if (obj instanceof Failure) {
            return ((Failure) obj).f28144a;
        }
        return null;
    }

    @Override // com.google.common.util.concurrent.k0
    public void addListener(Runnable runnable, Executor executor) {
        d dVar;
        Preconditions.checkNotNull(runnable, "Runnable was null.");
        Preconditions.checkNotNull(executor, "Executor was null.");
        if (!isDone() && (dVar = this.f28141b) != d.f28149d) {
            d dVar2 = new d(runnable, executor);
            do {
                dVar2.f28152c = dVar;
                if (f28138g.a(this, dVar, dVar2)) {
                    return;
                } else {
                    dVar = this.f28141b;
                }
            } while (dVar != d.f28149d);
        }
        s(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z10) {
        c cVar;
        Object obj = this.f28140a;
        if (!(obj == null) && !(obj instanceof f)) {
            return false;
        }
        if (f28136e) {
            cVar = new c(z10, new CancellationException("Future.cancel() was called."));
        } else {
            cVar = z10 ? c.f28145c : c.f28146d;
            Objects.requireNonNull(cVar);
        }
        AbstractFuture abstractFuture = this;
        boolean z11 = false;
        while (true) {
            if (f28138g.b(abstractFuture, obj, cVar)) {
                r(abstractFuture, z10);
                if (!(obj instanceof f)) {
                    return true;
                }
                k0 k0Var = ((f) obj).f28159b;
                if (!(k0Var instanceof h)) {
                    k0Var.cancel(z10);
                    return true;
                }
                abstractFuture = (AbstractFuture) k0Var;
                obj = abstractFuture.f28140a;
                if (!(obj == null) && !(obj instanceof f)) {
                    return true;
                }
                z11 = true;
            } else {
                obj = abstractFuture.f28140a;
                if (!(obj instanceof f)) {
                    return z11;
                }
            }
        }
    }

    @Override // java.util.concurrent.Future
    public Object get(long j10, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        long nanos = timeUnit.toNanos(j10);
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj = this.f28140a;
        if ((obj != null) && (!(obj instanceof f))) {
            return t(obj);
        }
        long jNanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
        if (nanos >= 1000) {
            k kVar = this.f28142c;
            if (kVar != k.f28166c) {
                k kVar2 = new k();
                do {
                    kVar2.a(kVar);
                    if (f28138g.c(this, kVar, kVar2)) {
                        do {
                            p0.a(this, nanos);
                            if (Thread.interrupted()) {
                                A(kVar2);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.f28140a;
                            if ((obj2 != null) && (!(obj2 instanceof f))) {
                                return t(obj2);
                            }
                            nanos = jNanoTime - System.nanoTime();
                        } while (nanos >= 1000);
                        A(kVar2);
                    } else {
                        kVar = this.f28142c;
                    }
                } while (kVar != k.f28166c);
            }
            Object obj3 = this.f28140a;
            Objects.requireNonNull(obj3);
            return t(obj3);
        }
        while (nanos > 0) {
            Object obj4 = this.f28140a;
            if ((obj4 != null) && (!(obj4 instanceof f))) {
                return t(obj4);
            }
            if (Thread.interrupted()) {
                throw new InterruptedException();
            }
            nanos = jNanoTime - System.nanoTime();
        }
        String string = toString();
        String string2 = timeUnit.toString();
        Locale locale = Locale.ROOT;
        String lowerCase = string2.toLowerCase(locale);
        String str = "Waited " + j10 + " " + timeUnit.toString().toLowerCase(locale);
        if (nanos + 1000 < 0) {
            String str2 = str + " (plus ";
            long j11 = -nanos;
            long jConvert = timeUnit.convert(j11, TimeUnit.NANOSECONDS);
            long nanos2 = j11 - timeUnit.toNanos(jConvert);
            boolean z10 = jConvert == 0 || nanos2 > 1000;
            if (jConvert > 0) {
                String str3 = str2 + jConvert + " " + lowerCase;
                if (z10) {
                    str3 = str3 + ",";
                }
                str2 = str3 + " ";
            }
            if (z10) {
                str2 = str2 + nanos2 + " nanoseconds ";
            }
            str = str2 + "delay)";
        }
        if (isDone()) {
            throw new TimeoutException(str + " but future completed as timeout expired");
        }
        throw new TimeoutException(str + " for " + string);
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return this.f28140a instanceof c;
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        return (!(r0 instanceof f)) & (this.f28140a != null);
    }

    protected void m() {
    }

    protected boolean set(Object obj) {
        if (obj == null) {
            obj = f28139h;
        }
        if (!f28138g.b(this, null, obj)) {
            return false;
        }
        r(this, false);
        return true;
    }

    protected boolean setException(Throwable th) {
        if (!f28138g.b(this, null, new Failure((Throwable) Preconditions.checkNotNull(th)))) {
            return false;
        }
        r(this, false);
        return true;
    }

    protected boolean setFuture(k0 k0Var) {
        Failure failure;
        Preconditions.checkNotNull(k0Var);
        Object obj = this.f28140a;
        if (obj == null) {
            if (k0Var.isDone()) {
                if (!f28138g.b(this, null, u(k0Var))) {
                    return false;
                }
                r(this, false);
                return true;
            }
            f fVar = new f(this, k0Var);
            if (f28138g.b(this, null, fVar)) {
                try {
                    k0Var.addListener(fVar, DirectExecutor.INSTANCE);
                } catch (Throwable th) {
                    try {
                        failure = new Failure(th);
                    } catch (Error | Exception unused) {
                        failure = Failure.f28143b;
                    }
                    f28138g.b(this, fVar, failure);
                }
                return true;
            }
            obj = this.f28140a;
        }
        if (obj instanceof c) {
            k0Var.cancel(((c) obj).f28147a);
        }
        return false;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        if (getClass().getName().startsWith("com.google.common.util.concurrent.")) {
            sb2.append(getClass().getSimpleName());
        } else {
            sb2.append(getClass().getName());
        }
        sb2.append('@');
        sb2.append(Integer.toHexString(System.identityHashCode(this)));
        sb2.append("[status=");
        if (isCancelled()) {
            sb2.append("CANCELLED");
        } else if (isDone()) {
            k(sb2);
        } else {
            l(sb2);
        }
        sb2.append(C3411b4.j.f36702e);
        return sb2.toString();
    }

    protected void w() {
    }

    final void x(Future future) {
        if ((future != null) && isCancelled()) {
            future.cancel(B());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected String y() {
        if (!(this instanceof ScheduledFuture)) {
            return null;
        }
        return "remaining delay=[" + ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS) + " ms]";
    }

    private static final class d {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        static final d f28149d = new d();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Runnable f28150a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Executor f28151b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        d f28152c;

        d(Runnable runnable, Executor executor) {
            this.f28150a = runnable;
            this.f28151b = executor;
        }

        d() {
            this.f28150a = null;
            this.f28151b = null;
        }
    }

    @Override // java.util.concurrent.Future
    public Object get() throws ExecutionException, InterruptedException {
        Object obj;
        if (!Thread.interrupted()) {
            Object obj2 = this.f28140a;
            if ((obj2 != null) & (!(obj2 instanceof f))) {
                return t(obj2);
            }
            k kVar = this.f28142c;
            if (kVar != k.f28166c) {
                k kVar2 = new k();
                do {
                    kVar2.a(kVar);
                    if (f28138g.c(this, kVar, kVar2)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.f28140a;
                            } else {
                                A(kVar2);
                                throw new InterruptedException();
                            }
                        } while (!((obj != null) & (!(obj instanceof f))));
                        return t(obj);
                    }
                    kVar = this.f28142c;
                } while (kVar != k.f28166c);
            }
            Object obj3 = this.f28140a;
            Objects.requireNonNull(obj3);
            return t(obj3);
        }
        throw new InterruptedException();
    }
}
