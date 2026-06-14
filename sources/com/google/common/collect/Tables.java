package com.google.common.collect;

import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import com.google.common.collect.i5;
import java.io.Serializable;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;
import java.util.SortedSet;
import java.util.function.BinaryOperator;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.stream.Collector;

/* JADX INFO: loaded from: classes6.dex */
public final class Tables {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final com.google.common.base.d f27188a = new a();

    static final class ImmutableCell<R, C, V> extends b implements Serializable {
        private static final long serialVersionUID = 0;
        private final C columnKey;
        private final R rowKey;
        private final V value;

        /* JADX WARN: Multi-variable type inference failed */
        ImmutableCell(Object obj, Object obj2, Object obj3) {
            this.rowKey = obj;
            this.columnKey = obj2;
            this.value = obj3;
        }

        @Override // com.google.common.collect.Tables.b, com.google.common.collect.i5.a
        public C getColumnKey() {
            return this.columnKey;
        }

        @Override // com.google.common.collect.Tables.b, com.google.common.collect.i5.a
        public R getRowKey() {
            return this.rowKey;
        }

        @Override // com.google.common.collect.Tables.b, com.google.common.collect.i5.a
        public V getValue() {
            return this.value;
        }
    }

    private static final class UnmodifiableRowSortedMap<R, C, V> extends UnmodifiableTable<R, C, V> implements z4 {
        private static final long serialVersionUID = 0;

        public UnmodifiableRowSortedMap(z4 z4Var) {
            super(z4Var);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.common.collect.Tables.UnmodifiableTable, com.google.common.collect.m3
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public z4 d() {
            return (z4) super.d();
        }

        @Override // com.google.common.collect.Tables.UnmodifiableTable, com.google.common.collect.r3, com.google.common.collect.i5
        public SortedSet<R> rowKeySet() {
            return Collections.unmodifiableSortedSet(d().rowKeySet());
        }

        @Override // com.google.common.collect.Tables.UnmodifiableTable, com.google.common.collect.r3, com.google.common.collect.i5
        public SortedMap<R, Map<C, V>> rowMap() {
            return Collections.unmodifiableSortedMap(Maps.transformValues((SortedMap) d().rowMap(), Tables.e()));
        }
    }

    private static class UnmodifiableTable<R, C, V> extends r3 implements Serializable {
        private static final long serialVersionUID = 0;
        final i5 delegate;

        UnmodifiableTable(i5 i5Var) {
            this.delegate = (i5) Preconditions.checkNotNull(i5Var);
        }

        @Override // com.google.common.collect.r3, com.google.common.collect.i5
        public Set<i5.a> cellSet() {
            return Collections.unmodifiableSet(super.cellSet());
        }

        @Override // com.google.common.collect.r3, com.google.common.collect.i5
        public void clear() {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.r3, com.google.common.collect.i5
        public Map<R, V> column(C c10) {
            return Collections.unmodifiableMap(super.column(c10));
        }

        @Override // com.google.common.collect.r3, com.google.common.collect.i5
        public Set<C> columnKeySet() {
            return Collections.unmodifiableSet(super.columnKeySet());
        }

        @Override // com.google.common.collect.r3, com.google.common.collect.i5
        public Map<C, Map<R, V>> columnMap() {
            return Collections.unmodifiableMap(Maps.transformValues(super.columnMap(), Tables.e()));
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.common.collect.m3
        public i5 d() {
            return this.delegate;
        }

        @Override // com.google.common.collect.r3, com.google.common.collect.i5
        public V put(R r10, C c10, V v10) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.r3, com.google.common.collect.i5
        public void putAll(i5 i5Var) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.r3, com.google.common.collect.i5
        public V remove(Object obj, Object obj2) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.r3, com.google.common.collect.i5
        public Map<C, V> row(R r10) {
            return Collections.unmodifiableMap(super.row(r10));
        }

        @Override // com.google.common.collect.r3, com.google.common.collect.i5
        public Set<R> rowKeySet() {
            return Collections.unmodifiableSet(super.rowKeySet());
        }

        @Override // com.google.common.collect.r3, com.google.common.collect.i5
        public Map<R, Map<C, V>> rowMap() {
            return Collections.unmodifiableMap(Maps.transformValues(super.rowMap(), Tables.e()));
        }

        @Override // com.google.common.collect.r3, com.google.common.collect.i5
        public Collection<V> values() {
            return Collections.unmodifiableCollection(super.values());
        }
    }

    class a implements com.google.common.base.d {
        a() {
        }

        @Override // com.google.common.base.d
        public Map<Object, Object> apply(Map<Object, Object> map) {
            return Collections.unmodifiableMap(map);
        }
    }

    static abstract class b implements i5.a {
        b() {
        }

        @Override // com.google.common.collect.i5.a
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof i5.a)) {
                return false;
            }
            i5.a aVar = (i5.a) obj;
            return Objects.equal(getRowKey(), aVar.getRowKey()) && Objects.equal(getColumnKey(), aVar.getColumnKey()) && Objects.equal(getValue(), aVar.getValue());
        }

        @Override // com.google.common.collect.i5.a
        public abstract /* synthetic */ Object getColumnKey();

        @Override // com.google.common.collect.i5.a
        public abstract /* synthetic */ Object getRowKey();

        @Override // com.google.common.collect.i5.a
        public abstract /* synthetic */ Object getValue();

        @Override // com.google.common.collect.i5.a
        public int hashCode() {
            return Objects.hashCode(getRowKey(), getColumnKey(), getValue());
        }

        public String toString() {
            return "(" + getRowKey() + "," + getColumnKey() + ")=" + getValue();
        }
    }

    private static class c extends i {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final i5 f27189c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final com.google.common.base.d f27190e;

        class a implements com.google.common.base.d {
            a() {
            }

            @Override // com.google.common.base.d
            public i5.a apply(i5.a aVar) {
                return Tables.immutableCell(aVar.getRowKey(), aVar.getColumnKey(), c.this.f27190e.apply(aVar.getValue()));
            }
        }

        class b implements com.google.common.base.d {
            b() {
            }

            @Override // com.google.common.base.d
            public Map<Object, Object> apply(Map<Object, Object> map) {
                return Maps.transformValues(map, c.this.f27190e);
            }
        }

        /* JADX INFO: renamed from: com.google.common.collect.Tables$c$c, reason: collision with other inner class name */
        class C0356c implements com.google.common.base.d {
            C0356c() {
            }

            @Override // com.google.common.base.d
            public Map<Object, Object> apply(Map<Object, Object> map) {
                return Maps.transformValues(map, c.this.f27190e);
            }
        }

        c(i5 i5Var, com.google.common.base.d dVar) {
            this.f27189c = (i5) Preconditions.checkNotNull(i5Var);
            this.f27190e = (com.google.common.base.d) Preconditions.checkNotNull(dVar);
        }

        @Override // com.google.common.collect.i, com.google.common.collect.i5
        public void clear() {
            this.f27189c.clear();
        }

        @Override // com.google.common.collect.i, com.google.common.collect.i5
        public Map<Object, Object> column(Object obj) {
            return Maps.transformValues(this.f27189c.column(obj), this.f27190e);
        }

        @Override // com.google.common.collect.i, com.google.common.collect.i5
        public Set<Object> columnKeySet() {
            return this.f27189c.columnKeySet();
        }

        @Override // com.google.common.collect.i, com.google.common.collect.i5
        public Map<Object, Map<Object, Object>> columnMap() {
            return Maps.transformValues(this.f27189c.columnMap(), new C0356c());
        }

        @Override // com.google.common.collect.i, com.google.common.collect.i5
        public boolean contains(Object obj, Object obj2) {
            return this.f27189c.contains(obj, obj2);
        }

        @Override // com.google.common.collect.i
        Iterator d() {
            return Iterators.transform(this.f27189c.cellSet().iterator(), j());
        }

        @Override // com.google.common.collect.i, com.google.common.collect.i5
        public Object get(Object obj, Object obj2) {
            if (contains(obj, obj2)) {
                return this.f27190e.apply(r4.a(this.f27189c.get(obj, obj2)));
            }
            return null;
        }

        @Override // com.google.common.collect.i
        Collection h() {
            return Collections2.transform(this.f27189c.values(), this.f27190e);
        }

        com.google.common.base.d j() {
            return new a();
        }

        @Override // com.google.common.collect.i, com.google.common.collect.i5
        public Object put(Object obj, Object obj2, Object obj3) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.i, com.google.common.collect.i5
        public void putAll(i5 i5Var) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.i, com.google.common.collect.i5
        public Object remove(Object obj, Object obj2) {
            if (contains(obj, obj2)) {
                return this.f27190e.apply(r4.a(this.f27189c.remove(obj, obj2)));
            }
            return null;
        }

        @Override // com.google.common.collect.i, com.google.common.collect.i5
        public Map<Object, Object> row(Object obj) {
            return Maps.transformValues(this.f27189c.row(obj), this.f27190e);
        }

        @Override // com.google.common.collect.i, com.google.common.collect.i5
        public Set<Object> rowKeySet() {
            return this.f27189c.rowKeySet();
        }

        @Override // com.google.common.collect.i, com.google.common.collect.i5
        public Map<Object, Map<Object, Object>> rowMap() {
            return Maps.transformValues(this.f27189c.rowMap(), new b());
        }

        @Override // com.google.common.collect.i, com.google.common.collect.i5
        public int size() {
            return this.f27189c.size();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static class d extends i {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final i5 f27194c;

        d(i5 i5Var) {
            this.f27194c = (i5) Preconditions.checkNotNull(i5Var);
        }

        @Override // com.google.common.collect.i, com.google.common.collect.i5
        public void clear() {
            this.f27194c.clear();
        }

        @Override // com.google.common.collect.i, com.google.common.collect.i5
        public Map<Object, Object> column(Object obj) {
            return this.f27194c.row(obj);
        }

        @Override // com.google.common.collect.i, com.google.common.collect.i5
        public Set<Object> columnKeySet() {
            return this.f27194c.rowKeySet();
        }

        @Override // com.google.common.collect.i, com.google.common.collect.i5
        public Map<Object, Map<Object, Object>> columnMap() {
            return this.f27194c.rowMap();
        }

        @Override // com.google.common.collect.i, com.google.common.collect.i5
        public boolean contains(Object obj, Object obj2) {
            return this.f27194c.contains(obj2, obj);
        }

        @Override // com.google.common.collect.i, com.google.common.collect.i5
        public boolean containsColumn(Object obj) {
            return this.f27194c.containsRow(obj);
        }

        @Override // com.google.common.collect.i, com.google.common.collect.i5
        public boolean containsRow(Object obj) {
            return this.f27194c.containsColumn(obj);
        }

        @Override // com.google.common.collect.i, com.google.common.collect.i5
        public boolean containsValue(Object obj) {
            return this.f27194c.containsValue(obj);
        }

        @Override // com.google.common.collect.i
        Iterator d() {
            return Iterators.transform(this.f27194c.cellSet().iterator(), new com.google.common.base.d() { // from class: com.google.common.collect.v5
                @Override // com.google.common.base.d
                public final Object apply(Object obj) {
                    return Tables.a((i5.a) obj);
                }
            });
        }

        @Override // com.google.common.collect.i, com.google.common.collect.i5
        public Object get(Object obj, Object obj2) {
            return this.f27194c.get(obj2, obj);
        }

        @Override // com.google.common.collect.i, com.google.common.collect.i5
        public Object put(Object obj, Object obj2, Object obj3) {
            return this.f27194c.put(obj2, obj, obj3);
        }

        @Override // com.google.common.collect.i, com.google.common.collect.i5
        public void putAll(i5 i5Var) {
            this.f27194c.putAll(Tables.transpose(i5Var));
        }

        @Override // com.google.common.collect.i, com.google.common.collect.i5
        public Object remove(Object obj, Object obj2) {
            return this.f27194c.remove(obj2, obj);
        }

        @Override // com.google.common.collect.i, com.google.common.collect.i5
        public Map<Object, Object> row(Object obj) {
            return this.f27194c.column(obj);
        }

        @Override // com.google.common.collect.i, com.google.common.collect.i5
        public Set<Object> rowKeySet() {
            return this.f27194c.columnKeySet();
        }

        @Override // com.google.common.collect.i, com.google.common.collect.i5
        public Map<Object, Map<Object, Object>> rowMap() {
            return this.f27194c.columnMap();
        }

        @Override // com.google.common.collect.i, com.google.common.collect.i5
        public int size() {
            return this.f27194c.size();
        }

        @Override // com.google.common.collect.i, com.google.common.collect.i5
        public Collection<Object> values() {
            return this.f27194c.values();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ i5.a a(i5.a aVar) {
        return d(aVar);
    }

    static boolean c(i5 i5Var, Object obj) {
        if (obj == i5Var) {
            return true;
        }
        if (obj instanceof i5) {
            return i5Var.cellSet().equals(((i5) obj).cellSet());
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static i5.a d(i5.a aVar) {
        return immutableCell(aVar.getColumnKey(), aVar.getRowKey(), aVar.getValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static com.google.common.base.d e() {
        return f27188a;
    }

    public static <R, C, V> i5.a immutableCell(R r10, C c10, V v10) {
        return new ImmutableCell(r10, c10, v10);
    }

    public static <R, C, V> i5 newCustomTable(Map<R, Map<C, V>> map, com.google.common.base.k kVar) {
        Preconditions.checkArgument(map.isEmpty());
        Preconditions.checkNotNull(kVar);
        return new StandardTable(map, kVar);
    }

    public static <R, C, V> i5 synchronizedTable(i5 i5Var) {
        return Synchronized.z(i5Var, null);
    }

    public static <T, R, C, V, I extends i5> Collector<T, ?, I> toTable(Function<? super T, ? extends R> function, Function<? super T, ? extends C> function2, Function<? super T, ? extends V> function3, Supplier<I> supplier) {
        return u5.u(function, function2, function3, supplier);
    }

    public static <R, C, V1, V2> i5 transformValues(i5 i5Var, com.google.common.base.d dVar) {
        return new c(i5Var, dVar);
    }

    public static <R, C, V> i5 transpose(i5 i5Var) {
        return i5Var instanceof d ? ((d) i5Var).f27194c : new d(i5Var);
    }

    public static <R, C, V> z4 unmodifiableRowSortedTable(z4 z4Var) {
        return new UnmodifiableRowSortedMap(z4Var);
    }

    public static <R, C, V> i5 unmodifiableTable(i5 i5Var) {
        return new UnmodifiableTable(i5Var);
    }

    public static <T, R, C, V, I extends i5> Collector<T, ?, I> toTable(Function<? super T, ? extends R> function, Function<? super T, ? extends C> function2, Function<? super T, ? extends V> function3, BinaryOperator<V> binaryOperator, Supplier<I> supplier) {
        return u5.t(function, function2, function3, binaryOperator, supplier);
    }
}
