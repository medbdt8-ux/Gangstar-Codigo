package com.google.common.base;

import java.io.Serializable;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public final class Functions {

    private static class ConstantFunction<E> implements d, Serializable {
        private static final long serialVersionUID = 0;
        private final E value;

        public ConstantFunction(E e10) {
            this.value = e10;
        }

        @Override // com.google.common.base.d
        public E apply(Object obj) {
            return this.value;
        }

        @Override // com.google.common.base.d
        public boolean equals(Object obj) {
            if (obj instanceof ConstantFunction) {
                return Objects.equal(this.value, ((ConstantFunction) obj).value);
            }
            return false;
        }

        public int hashCode() {
            E e10 = this.value;
            if (e10 == null) {
                return 0;
            }
            return e10.hashCode();
        }

        public String toString() {
            return "Functions.constant(" + this.value + ")";
        }
    }

    private static class ForMapWithDefault<K, V> implements d, Serializable {
        private static final long serialVersionUID = 0;
        final V defaultValue;
        final Map<K, ? extends V> map;

        /* JADX WARN: Multi-variable type inference failed */
        ForMapWithDefault(Map map, Object obj) {
            this.map = (Map) Preconditions.checkNotNull(map);
            this.defaultValue = obj;
        }

        @Override // com.google.common.base.d
        public V apply(K k10) {
            V v10 = this.map.get(k10);
            return (v10 != null || this.map.containsKey(k10)) ? (V) f.a(v10) : this.defaultValue;
        }

        @Override // com.google.common.base.d
        public boolean equals(Object obj) {
            if (!(obj instanceof ForMapWithDefault)) {
                return false;
            }
            ForMapWithDefault forMapWithDefault = (ForMapWithDefault) obj;
            return this.map.equals(forMapWithDefault.map) && Objects.equal(this.defaultValue, forMapWithDefault.defaultValue);
        }

        public int hashCode() {
            return Objects.hashCode(this.map, this.defaultValue);
        }

        public String toString() {
            return "Functions.forMap(" + this.map + ", defaultValue=" + this.defaultValue + ")";
        }
    }

    private static class FunctionComposition<A, B, C> implements d, Serializable {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final d f26032f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final d f26033g;

        public FunctionComposition(d dVar, d dVar2) {
            this.f26033g = (d) Preconditions.checkNotNull(dVar);
            this.f26032f = (d) Preconditions.checkNotNull(dVar2);
        }

        @Override // com.google.common.base.d
        public C apply(A a10) {
            return (C) this.f26033g.apply(this.f26032f.apply(a10));
        }

        @Override // com.google.common.base.d
        public boolean equals(Object obj) {
            if (!(obj instanceof FunctionComposition)) {
                return false;
            }
            FunctionComposition functionComposition = (FunctionComposition) obj;
            return this.f26032f.equals(functionComposition.f26032f) && this.f26033g.equals(functionComposition.f26033g);
        }

        public int hashCode() {
            return this.f26032f.hashCode() ^ this.f26033g.hashCode();
        }

        public String toString() {
            return this.f26033g + "(" + this.f26032f + ")";
        }
    }

    private static class FunctionForMapNoDefault<K, V> implements d, Serializable {
        private static final long serialVersionUID = 0;
        final Map<K, V> map;

        FunctionForMapNoDefault(Map map) {
            this.map = (Map) Preconditions.checkNotNull(map);
        }

        @Override // com.google.common.base.d
        public V apply(K k10) {
            V v10 = this.map.get(k10);
            Preconditions.checkArgument(v10 != null || this.map.containsKey(k10), "Key '%s' not present in map", k10);
            return (V) f.a(v10);
        }

        @Override // com.google.common.base.d
        public boolean equals(Object obj) {
            if (obj instanceof FunctionForMapNoDefault) {
                return this.map.equals(((FunctionForMapNoDefault) obj).map);
            }
            return false;
        }

        public int hashCode() {
            return this.map.hashCode();
        }

        public String toString() {
            return "Functions.forMap(" + this.map + ")";
        }
    }

    private enum IdentityFunction implements d {
        INSTANCE;

        @Override // com.google.common.base.d
        public Object apply(Object obj) {
            return obj;
        }

        @Override // java.lang.Enum
        public String toString() {
            return "Functions.identity()";
        }
    }

    private static class PredicateFunction<T> implements d, Serializable {
        private static final long serialVersionUID = 0;
        private final i predicate;

        @Override // com.google.common.base.d
        public boolean equals(Object obj) {
            if (obj instanceof PredicateFunction) {
                return this.predicate.equals(((PredicateFunction) obj).predicate);
            }
            return false;
        }

        public int hashCode() {
            return this.predicate.hashCode();
        }

        public String toString() {
            return "Functions.forPredicate(" + this.predicate + ")";
        }

        private PredicateFunction(i iVar) {
            this.predicate = (i) Preconditions.checkNotNull(iVar);
        }

        @Override // com.google.common.base.d
        public Boolean apply(T t10) {
            return Boolean.valueOf(this.predicate.apply(t10));
        }
    }

    private static class SupplierFunction<F, T> implements d, Serializable {
        private static final long serialVersionUID = 0;
        private final k supplier;

        @Override // com.google.common.base.d
        public T apply(F f10) {
            return (T) this.supplier.get();
        }

        @Override // com.google.common.base.d
        public boolean equals(Object obj) {
            if (obj instanceof SupplierFunction) {
                return this.supplier.equals(((SupplierFunction) obj).supplier);
            }
            return false;
        }

        public int hashCode() {
            return this.supplier.hashCode();
        }

        public String toString() {
            return "Functions.forSupplier(" + this.supplier + ")";
        }

        private SupplierFunction(k kVar) {
            this.supplier = (k) Preconditions.checkNotNull(kVar);
        }
    }

    private enum ToStringFunction implements d {
        INSTANCE;

        @Override // java.lang.Enum
        public String toString() {
            return "Functions.toStringFunction()";
        }

        @Override // com.google.common.base.d
        public String apply(Object obj) {
            Preconditions.checkNotNull(obj);
            return obj.toString();
        }
    }

    public static <A, B, C> d compose(d dVar, d dVar2) {
        return new FunctionComposition(dVar, dVar2);
    }

    public static <E> d constant(E e10) {
        return new ConstantFunction(e10);
    }

    public static <K, V> d forMap(Map<K, V> map) {
        return new FunctionForMapNoDefault(map);
    }

    public static <T> d forPredicate(i iVar) {
        return new PredicateFunction(iVar);
    }

    public static <F, T> d forSupplier(k kVar) {
        return new SupplierFunction(kVar);
    }

    public static <E> d identity() {
        return IdentityFunction.INSTANCE;
    }

    public static d toStringFunction() {
        return ToStringFunction.INSTANCE;
    }

    public static <K, V> d forMap(Map<K, ? extends V> map, V v10) {
        return new ForMapWithDefault(map, v10);
    }
}
