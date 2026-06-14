package com.google.common.collect;

import com.google.common.base.MoreObjects;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.Tables;
import com.google.common.collect.i5;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.function.BinaryOperator;
import java.util.function.Function;
import java.util.stream.Collector;

/* JADX INFO: loaded from: classes6.dex */
public abstract class ImmutableTable<R, C, V> extends i implements Serializable {
    private static final long serialVersionUID = 912559;

    static final class SerializedForm implements Serializable {
        private static final long serialVersionUID = 0;
        private final int[] cellColumnIndices;
        private final int[] cellRowIndices;
        private final Object[] cellValues;
        private final Object[] columnKeys;
        private final Object[] rowKeys;

        private SerializedForm(Object[] objArr, Object[] objArr2, Object[] objArr3, int[] iArr, int[] iArr2) {
            this.rowKeys = objArr;
            this.columnKeys = objArr2;
            this.cellValues = objArr3;
            this.cellRowIndices = iArr;
            this.cellColumnIndices = iArr2;
        }

        static SerializedForm a(ImmutableTable immutableTable, int[] iArr, int[] iArr2) {
            return new SerializedForm(immutableTable.rowKeySet().toArray(), immutableTable.columnKeySet().toArray(), immutableTable.values().toArray(), iArr, iArr2);
        }

        Object readResolve() {
            Object[] objArr = this.cellValues;
            if (objArr.length == 0) {
                return ImmutableTable.of();
            }
            int i10 = 0;
            if (objArr.length == 1) {
                return ImmutableTable.of(this.rowKeys[0], this.columnKeys[0], objArr[0]);
            }
            ImmutableList.a aVar = new ImmutableList.a(objArr.length);
            while (true) {
                Object[] objArr2 = this.cellValues;
                if (i10 >= objArr2.length) {
                    return RegularImmutableTable.s(aVar.build(), ImmutableSet.copyOf(this.rowKeys), ImmutableSet.copyOf(this.columnKeys));
                }
                aVar.add((Object) ImmutableTable.k(this.rowKeys[this.cellRowIndices[i10]], this.columnKeys[this.cellColumnIndices[i10]], objArr2[i10]));
                i10++;
            }
        }
    }

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List f26684a = Lists.newArrayList();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Comparator f26685b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Comparator f26686c;

        a a(a aVar) {
            this.f26684a.addAll(aVar.f26684a);
            return this;
        }

        public ImmutableTable<Object, Object, Object> build() {
            return buildOrThrow();
        }

        public ImmutableTable<Object, Object, Object> buildOrThrow() {
            int size = this.f26684a.size();
            return size != 0 ? size != 1 ? RegularImmutableTable.q(this.f26684a, this.f26685b, this.f26686c) : new SingletonImmutableTable((i5.a) Iterables.getOnlyElement(this.f26684a)) : ImmutableTable.of();
        }

        public a orderColumnsBy(Comparator<Object> comparator) {
            this.f26686c = (Comparator) Preconditions.checkNotNull(comparator, "columnComparator");
            return this;
        }

        public a orderRowsBy(Comparator<Object> comparator) {
            this.f26685b = (Comparator) Preconditions.checkNotNull(comparator, "rowComparator");
            return this;
        }

        public a put(Object obj, Object obj2, Object obj3) {
            this.f26684a.add(ImmutableTable.k(obj, obj2, obj3));
            return this;
        }

        public a putAll(i5 i5Var) {
            Iterator<i5.a> it = i5Var.cellSet().iterator();
            while (it.hasNext()) {
                put(it.next());
            }
            return this;
        }

        public a put(i5.a aVar) {
            if (aVar instanceof Tables.ImmutableCell) {
                Preconditions.checkNotNull(aVar.getRowKey(), "row");
                Preconditions.checkNotNull(aVar.getColumnKey(), "column");
                Preconditions.checkNotNull(aVar.getValue(), "value");
                this.f26684a.add(aVar);
            } else {
                put(aVar.getRowKey(), aVar.getColumnKey(), aVar.getValue());
            }
            return this;
        }
    }

    ImmutableTable() {
    }

    public static <R, C, V> a builder() {
        return new a();
    }

    public static <R, C, V> ImmutableTable<R, C, V> copyOf(i5 i5Var) {
        return i5Var instanceof ImmutableTable ? (ImmutableTable) i5Var : l(i5Var.cellSet());
    }

    static i5.a k(Object obj, Object obj2, Object obj3) {
        return Tables.immutableCell(Preconditions.checkNotNull(obj, "rowKey"), Preconditions.checkNotNull(obj2, "columnKey"), Preconditions.checkNotNull(obj3, "value"));
    }

    static ImmutableTable l(Iterable iterable) {
        a aVarBuilder = builder();
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            aVarBuilder.put((i5.a) it.next());
        }
        return aVarBuilder.build();
    }

    public static <R, C, V> ImmutableTable<R, C, V> of() {
        return SparseImmutableTable.f27125c;
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    public static <T, R, C, V> Collector<T, ?, ImmutableTable<R, C, V>> toImmutableTable(Function<? super T, ? extends R> function, Function<? super T, ? extends C> function2, Function<? super T, ? extends V> function3) {
        return u5.r(function, function2, function3);
    }

    @Override // com.google.common.collect.i, com.google.common.collect.i5
    @Deprecated
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.i, com.google.common.collect.i5
    public abstract ImmutableMap<C, Map<R, V>> columnMap();

    @Override // com.google.common.collect.i, com.google.common.collect.i5
    public boolean contains(Object obj, Object obj2) {
        return get(obj, obj2) != null;
    }

    @Override // com.google.common.collect.i, com.google.common.collect.i5
    public /* bridge */ /* synthetic */ boolean containsColumn(Object obj) {
        return super.containsColumn(obj);
    }

    @Override // com.google.common.collect.i, com.google.common.collect.i5
    public /* bridge */ /* synthetic */ boolean containsRow(Object obj) {
        return super.containsRow(obj);
    }

    @Override // com.google.common.collect.i, com.google.common.collect.i5
    public boolean containsValue(Object obj) {
        return values().contains(obj);
    }

    @Override // com.google.common.collect.i, com.google.common.collect.i5
    public /* bridge */ /* synthetic */ boolean equals(Object obj) {
        return super.equals(obj);
    }

    @Override // com.google.common.collect.i, com.google.common.collect.i5
    public /* bridge */ /* synthetic */ Object get(Object obj, Object obj2) {
        return super.get(obj, obj2);
    }

    @Override // com.google.common.collect.i, com.google.common.collect.i5
    public /* bridge */ /* synthetic */ int hashCode() {
        return super.hashCode();
    }

    @Override // com.google.common.collect.i
    final Iterator i() {
        throw new AssertionError("should never be called");
    }

    @Override // com.google.common.collect.i, com.google.common.collect.i5
    public /* bridge */ /* synthetic */ boolean isEmpty() {
        return super.isEmpty();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.common.collect.i
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public final z5 d() {
        throw new AssertionError("should never be called");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.common.collect.i
    /* JADX INFO: renamed from: m */
    public abstract ImmutableSet g();

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.common.collect.i
    /* JADX INFO: renamed from: n */
    public abstract ImmutableCollection h();

    @Override // com.google.common.collect.i, com.google.common.collect.i5
    @Deprecated
    public final V put(R r10, C c10, V v10) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.i, com.google.common.collect.i5
    @Deprecated
    public final void putAll(i5 i5Var) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.i, com.google.common.collect.i5
    @Deprecated
    public final V remove(Object obj, Object obj2) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.i, com.google.common.collect.i5
    public abstract ImmutableMap<R, Map<C, V>> rowMap();

    @Override // com.google.common.collect.i, com.google.common.collect.i5
    public abstract /* synthetic */ int size();

    @Override // com.google.common.collect.i
    public /* bridge */ /* synthetic */ String toString() {
        return super.toString();
    }

    abstract Object writeReplace();

    public static <R, C, V> ImmutableTable<R, C, V> of(R r10, C c10, V v10) {
        return new SingletonImmutableTable(r10, c10, v10);
    }

    public static <T, R, C, V> Collector<T, ?, ImmutableTable<R, C, V>> toImmutableTable(Function<? super T, ? extends R> function, Function<? super T, ? extends C> function2, Function<? super T, ? extends V> function3, BinaryOperator<V> binaryOperator) {
        return u5.s(function, function2, function3, binaryOperator);
    }

    @Override // com.google.common.collect.i, com.google.common.collect.i5
    public ImmutableSet<i5.a> cellSet() {
        return (ImmutableSet) super.cellSet();
    }

    @Override // com.google.common.collect.i, com.google.common.collect.i5
    public ImmutableMap<R, V> column(C c10) {
        Preconditions.checkNotNull(c10, "columnKey");
        return (ImmutableMap) MoreObjects.firstNonNull((ImmutableMap) columnMap().get(c10), ImmutableMap.of());
    }

    @Override // com.google.common.collect.i, com.google.common.collect.i5
    public ImmutableSet<C> columnKeySet() {
        return columnMap().keySet();
    }

    @Override // com.google.common.collect.i, com.google.common.collect.i5
    public ImmutableMap<C, V> row(R r10) {
        Preconditions.checkNotNull(r10, "rowKey");
        return (ImmutableMap) MoreObjects.firstNonNull((ImmutableMap) rowMap().get(r10), ImmutableMap.of());
    }

    @Override // com.google.common.collect.i, com.google.common.collect.i5
    public ImmutableSet<R> rowKeySet() {
        return rowMap().keySet();
    }

    @Override // com.google.common.collect.i, com.google.common.collect.i5
    public ImmutableCollection<V> values() {
        return (ImmutableCollection) super.values();
    }
}
