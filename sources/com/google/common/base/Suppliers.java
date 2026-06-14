package com.google.common.base;

import com.google.common.base.Suppliers;
import j$.time.Duration;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes6.dex */
public final class Suppliers {

    static class ExpiringMemoizingSupplier<T> implements k, Serializable {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private transient Object f26118a = new Object();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        volatile transient Object f26119b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        volatile transient long f26120c;
        final k delegate;
        final long durationNanos;

        ExpiringMemoizingSupplier(k kVar, long j10) {
            this.delegate = kVar;
            this.durationNanos = j10;
        }

        private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
            objectInputStream.defaultReadObject();
            this.f26118a = new Object();
        }

        @Override // com.google.common.base.k
        public T get() {
            long j10 = this.f26120c;
            long jNanoTime = System.nanoTime();
            if (j10 == 0 || jNanoTime - j10 >= 0) {
                synchronized (this.f26118a) {
                    try {
                        if (j10 == this.f26120c) {
                            T t10 = (T) this.delegate.get();
                            this.f26119b = t10;
                            long j11 = jNanoTime + this.durationNanos;
                            if (j11 == 0) {
                                j11 = 1;
                            }
                            this.f26120c = j11;
                            return t10;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            return (T) f.a(this.f26119b);
        }

        public String toString() {
            return "Suppliers.memoizeWithExpiration(" + this.delegate + ", " + this.durationNanos + ", NANOS)";
        }
    }

    static class MemoizingSupplier<T> implements k, Serializable {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private transient Object f26121a = new Object();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        volatile transient boolean f26122b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        transient Object f26123c;
        final k delegate;

        MemoizingSupplier(k kVar) {
            this.delegate = (k) Preconditions.checkNotNull(kVar);
        }

        private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
            objectInputStream.defaultReadObject();
            this.f26121a = new Object();
        }

        @Override // com.google.common.base.k
        public T get() {
            if (!this.f26122b) {
                synchronized (this.f26121a) {
                    try {
                        if (!this.f26122b) {
                            T t10 = (T) this.delegate.get();
                            this.f26123c = t10;
                            this.f26122b = true;
                            return t10;
                        }
                    } finally {
                    }
                }
            }
            return (T) f.a(this.f26123c);
        }

        public String toString() {
            Object obj;
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Suppliers.memoize(");
            if (this.f26122b) {
                obj = "<supplier that returned " + this.f26123c + ">";
            } else {
                obj = this.delegate;
            }
            sb2.append(obj);
            sb2.append(")");
            return sb2.toString();
        }
    }

    private static class SupplierComposition<F, T> implements k, Serializable {
        private static final long serialVersionUID = 0;
        final d function;
        final k supplier;

        SupplierComposition(d dVar, k kVar) {
            this.function = (d) Preconditions.checkNotNull(dVar);
            this.supplier = (k) Preconditions.checkNotNull(kVar);
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof SupplierComposition)) {
                return false;
            }
            SupplierComposition supplierComposition = (SupplierComposition) obj;
            return this.function.equals(supplierComposition.function) && this.supplier.equals(supplierComposition.supplier);
        }

        @Override // com.google.common.base.k
        public T get() {
            return (T) this.function.apply(this.supplier.get());
        }

        public int hashCode() {
            return Objects.hashCode(this.function, this.supplier);
        }

        public String toString() {
            return "Suppliers.compose(" + this.function + ", " + this.supplier + ")";
        }
    }

    private enum SupplierFunctionImpl implements b {
        INSTANCE;

        @Override // java.lang.Enum
        public String toString() {
            return "Suppliers.supplierFunction()";
        }

        @Override // com.google.common.base.Suppliers.b, com.google.common.base.d
        public Object apply(k kVar) {
            return kVar.get();
        }
    }

    private static class SupplierOfInstance<T> implements k, Serializable {
        private static final long serialVersionUID = 0;
        final T instance;

        /* JADX WARN: Multi-variable type inference failed */
        SupplierOfInstance(Object obj) {
            this.instance = obj;
        }

        public boolean equals(Object obj) {
            if (obj instanceof SupplierOfInstance) {
                return Objects.equal(this.instance, ((SupplierOfInstance) obj).instance);
            }
            return false;
        }

        @Override // com.google.common.base.k
        public T get() {
            return this.instance;
        }

        public int hashCode() {
            return Objects.hashCode(this.instance);
        }

        public String toString() {
            return "Suppliers.ofInstance(" + this.instance + ")";
        }
    }

    private static class ThreadSafeSupplier<T> implements k, Serializable {
        private static final long serialVersionUID = 0;
        final k delegate;

        ThreadSafeSupplier(k kVar) {
            this.delegate = (k) Preconditions.checkNotNull(kVar);
        }

        @Override // com.google.common.base.k
        public T get() {
            T t10;
            synchronized (this.delegate) {
                t10 = (T) this.delegate.get();
            }
            return t10;
        }

        public String toString() {
            return "Suppliers.synchronizedSupplier(" + this.delegate + ")";
        }
    }

    static class a implements k {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final k f26126e = new k() { // from class: com.google.common.base.l
            @Override // com.google.common.base.k
            public final Object get() {
                return Suppliers.a.b();
            }
        };

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Object f26127a = new Object();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private volatile k f26128b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Object f26129c;

        a(k kVar) {
            this.f26128b = (k) Preconditions.checkNotNull(kVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ Void b() {
            throw new IllegalStateException();
        }

        @Override // com.google.common.base.k
        public Object get() {
            k kVar = this.f26128b;
            k kVar2 = f26126e;
            if (kVar != kVar2) {
                synchronized (this.f26127a) {
                    try {
                        if (this.f26128b != kVar2) {
                            Object obj = this.f26128b.get();
                            this.f26129c = obj;
                            this.f26128b = kVar2;
                            return obj;
                        }
                    } finally {
                    }
                }
            }
            return f.a(this.f26129c);
        }

        public String toString() {
            Object obj = this.f26128b;
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Suppliers.memoize(");
            if (obj == f26126e) {
                obj = "<supplier that returned " + this.f26129c + ">";
            }
            sb2.append(obj);
            sb2.append(")");
            return sb2.toString();
        }
    }

    private interface b extends d {
        @Override // com.google.common.base.d
        /* synthetic */ Object apply(Object obj);
    }

    public static <F, T> k compose(d dVar, k kVar) {
        return new SupplierComposition(dVar, kVar);
    }

    public static <T> k memoize(k kVar) {
        return ((kVar instanceof a) || (kVar instanceof MemoizingSupplier)) ? kVar : kVar instanceof Serializable ? new MemoizingSupplier(kVar) : new a(kVar);
    }

    public static <T> k memoizeWithExpiration(k kVar, long j10, TimeUnit timeUnit) {
        Preconditions.checkNotNull(kVar);
        Preconditions.checkArgument(j10 > 0, "duration (%s %s) must be > 0", j10, timeUnit);
        return new ExpiringMemoizingSupplier(kVar, timeUnit.toNanos(j10));
    }

    public static <T> k ofInstance(T t10) {
        return new SupplierOfInstance(t10);
    }

    public static <T> d supplierFunction() {
        return SupplierFunctionImpl.INSTANCE;
    }

    public static <T> k synchronizedSupplier(k kVar) {
        return new ThreadSafeSupplier(kVar);
    }

    public static <T> k memoizeWithExpiration(k kVar, Duration duration) {
        Preconditions.checkNotNull(kVar);
        Preconditions.checkArgument((duration.isNegative() || duration.isZero()) ? false : true, "duration (%s) must be > 0", duration);
        return new ExpiringMemoizingSupplier(kVar, e.a(duration));
    }
}
