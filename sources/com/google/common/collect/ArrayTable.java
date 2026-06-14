package com.google.common.collect;

import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import com.google.common.collect.Maps;
import com.google.common.collect.Tables;
import com.google.common.collect.i5;
import java.io.Serializable;
import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes6.dex */
public final class ArrayTable<R, C, V> extends i implements Serializable {
    private static final long serialVersionUID = 0;
    private final V[][] array;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private transient f f26425c;
    private final ImmutableMap<C, Integer> columnKeyToIndex;
    private final ImmutableList<C> columnList;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private transient h f26426e;
    private final ImmutableMap<R, Integer> rowKeyToIndex;
    private final ImmutableList<R> rowList;

    class a extends com.google.common.collect.a {
        a(int i10) {
            super(i10);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.common.collect.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public i5.a get(int i10) {
            return ArrayTable.this.p(i10);
        }
    }

    class b extends Tables.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final int f26428a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f26429b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f26430c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ ArrayTable f26431e;

        b(ArrayTable arrayTable, int i10) {
            this.f26430c = i10;
            this.f26431e = arrayTable;
            this.f26428a = i10 / arrayTable.columnList.size();
            this.f26429b = i10 % arrayTable.columnList.size();
        }

        @Override // com.google.common.collect.Tables.b, com.google.common.collect.i5.a
        public C getColumnKey() {
            return (C) this.f26431e.columnList.get(this.f26429b);
        }

        @Override // com.google.common.collect.Tables.b, com.google.common.collect.i5.a
        public R getRowKey() {
            return (R) this.f26431e.rowList.get(this.f26428a);
        }

        @Override // com.google.common.collect.Tables.b, com.google.common.collect.i5.a
        public V getValue() {
            return (V) this.f26431e.at(this.f26428a, this.f26429b);
        }
    }

    class c extends com.google.common.collect.a {
        c(int i10) {
            super(i10);
        }

        @Override // com.google.common.collect.a
        protected Object get(int i10) {
            return ArrayTable.this.q(i10);
        }
    }

    private static abstract class d extends Maps.y {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ImmutableMap f26433a;

        class a extends com.google.common.collect.b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ int f26434a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ d f26435b;

            a(d dVar, int i10) {
                this.f26434a = i10;
                this.f26435b = dVar;
            }

            @Override // com.google.common.collect.b, java.util.Map.Entry
            public Object getKey() {
                return this.f26435b.c(this.f26434a);
            }

            @Override // com.google.common.collect.b, java.util.Map.Entry
            public Object getValue() {
                return this.f26435b.e(this.f26434a);
            }

            @Override // com.google.common.collect.b, java.util.Map.Entry
            public Object setValue(Object obj) {
                return this.f26435b.f(this.f26434a, obj);
            }
        }

        class b extends com.google.common.collect.a {
            b(int i10) {
                super(i10);
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.common.collect.a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Map.Entry get(int i10) {
                return d.this.b(i10);
            }
        }

        /* synthetic */ d(ImmutableMap immutableMap, a aVar) {
            this(immutableMap);
        }

        @Override // com.google.common.collect.Maps.y
        Iterator a() {
            return new b(size());
        }

        Map.Entry b(int i10) {
            Preconditions.checkElementIndex(i10, size());
            return new a(this, i10);
        }

        Object c(int i10) {
            return this.f26433a.keySet().asList().get(i10);
        }

        @Override // com.google.common.collect.Maps.y, java.util.AbstractMap, java.util.Map
        public void clear() {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean containsKey(Object obj) {
            return this.f26433a.containsKey(obj);
        }

        abstract String d();

        abstract Object e(int i10);

        abstract Object f(int i10, Object obj);

        @Override // java.util.AbstractMap, java.util.Map
        public Object get(Object obj) {
            Integer num = (Integer) this.f26433a.get(obj);
            if (num == null) {
                return null;
            }
            return e(num.intValue());
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean isEmpty() {
            return this.f26433a.isEmpty();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Set<Object> keySet() {
            return this.f26433a.keySet();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Object put(Object obj, Object obj2) {
            Integer num = (Integer) this.f26433a.get(obj);
            if (num != null) {
                return f(num.intValue(), obj2);
            }
            throw new IllegalArgumentException(d() + " " + obj + " not in " + this.f26433a.keySet());
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Object remove(Object obj) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.Maps.y, java.util.AbstractMap, java.util.Map
        public int size() {
            return this.f26433a.size();
        }

        private d(ImmutableMap immutableMap) {
            this.f26433a = immutableMap;
        }
    }

    private class e extends d {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f26437b;

        e(int i10) {
            super(ArrayTable.this.rowKeyToIndex, null);
            this.f26437b = i10;
        }

        @Override // com.google.common.collect.ArrayTable.d
        String d() {
            return "Row";
        }

        @Override // com.google.common.collect.ArrayTable.d
        Object e(int i10) {
            return ArrayTable.this.at(i10, this.f26437b);
        }

        @Override // com.google.common.collect.ArrayTable.d
        Object f(int i10, Object obj) {
            return ArrayTable.this.set(i10, this.f26437b, obj);
        }
    }

    private class f extends d {
        /* synthetic */ f(ArrayTable arrayTable, a aVar) {
            this();
        }

        @Override // com.google.common.collect.ArrayTable.d
        String d() {
            return "Column";
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.ArrayTable.d
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public Map e(int i10) {
            return new e(i10);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.ArrayTable.d
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public Map f(int i10, Map map) {
            throw new UnsupportedOperationException();
        }

        private f() {
            super(ArrayTable.this.columnKeyToIndex, null);
        }

        @Override // com.google.common.collect.ArrayTable.d, java.util.AbstractMap, java.util.Map
        public Map<R, V> put(C c10, Map<R, V> map) {
            throw new UnsupportedOperationException();
        }
    }

    private class g extends d {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f26440b;

        g(int i10) {
            super(ArrayTable.this.columnKeyToIndex, null);
            this.f26440b = i10;
        }

        @Override // com.google.common.collect.ArrayTable.d
        String d() {
            return "Column";
        }

        @Override // com.google.common.collect.ArrayTable.d
        Object e(int i10) {
            return ArrayTable.this.at(this.f26440b, i10);
        }

        @Override // com.google.common.collect.ArrayTable.d
        Object f(int i10, Object obj) {
            return ArrayTable.this.set(this.f26440b, i10, obj);
        }
    }

    private class h extends d {
        /* synthetic */ h(ArrayTable arrayTable, a aVar) {
            this();
        }

        @Override // com.google.common.collect.ArrayTable.d
        String d() {
            return "Row";
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.ArrayTable.d
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public Map e(int i10) {
            return new g(i10);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.ArrayTable.d
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public Map f(int i10, Map map) {
            throw new UnsupportedOperationException();
        }

        private h() {
            super(ArrayTable.this.rowKeyToIndex, null);
        }

        @Override // com.google.common.collect.ArrayTable.d, java.util.AbstractMap, java.util.Map
        public Map<C, V> put(R r10, Map<C, V> map) {
            throw new UnsupportedOperationException();
        }
    }

    private ArrayTable(Iterable iterable, Iterable iterable2) {
        ImmutableList<R> immutableListCopyOf = ImmutableList.copyOf(iterable);
        this.rowList = immutableListCopyOf;
        ImmutableList<C> immutableListCopyOf2 = ImmutableList.copyOf(iterable2);
        this.columnList = immutableListCopyOf2;
        Preconditions.checkArgument(immutableListCopyOf.isEmpty() == immutableListCopyOf2.isEmpty());
        this.rowKeyToIndex = Maps.u(immutableListCopyOf);
        this.columnKeyToIndex = Maps.u(immutableListCopyOf2);
        this.array = (V[][]) ((Object[][]) Array.newInstance((Class<?>) Object.class, immutableListCopyOf.size(), immutableListCopyOf2.size()));
        eraseAll();
    }

    public static <R, C, V> ArrayTable<R, C, V> create(Iterable<? extends R> iterable, Iterable<? extends C> iterable2) {
        return new ArrayTable<>(iterable, iterable2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public i5.a p(int i10) {
        return new b(this, i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Object q(int i10) {
        return at(i10 / this.columnList.size(), i10 % this.columnList.size());
    }

    public V at(int i10, int i11) {
        Preconditions.checkElementIndex(i10, this.rowList.size());
        Preconditions.checkElementIndex(i11, this.columnList.size());
        return this.array[i10][i11];
    }

    @Override // com.google.common.collect.i, com.google.common.collect.i5
    public Set<i5.a> cellSet() {
        return super.cellSet();
    }

    @Override // com.google.common.collect.i, com.google.common.collect.i5
    @Deprecated
    public void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.i, com.google.common.collect.i5
    public Map<R, V> column(C c10) {
        Preconditions.checkNotNull(c10);
        Integer num = this.columnKeyToIndex.get(c10);
        return num == null ? Collections.emptyMap() : new e(num.intValue());
    }

    public ImmutableList<C> columnKeyList() {
        return this.columnList;
    }

    @Override // com.google.common.collect.i, com.google.common.collect.i5
    public Map<C, Map<R, V>> columnMap() {
        f fVar = this.f26425c;
        if (fVar != null) {
            return fVar;
        }
        f fVar2 = new f(this, null);
        this.f26425c = fVar2;
        return fVar2;
    }

    @Override // com.google.common.collect.i, com.google.common.collect.i5
    public boolean contains(Object obj, Object obj2) {
        return containsRow(obj) && containsColumn(obj2);
    }

    @Override // com.google.common.collect.i, com.google.common.collect.i5
    public boolean containsColumn(Object obj) {
        return this.columnKeyToIndex.containsKey(obj);
    }

    @Override // com.google.common.collect.i, com.google.common.collect.i5
    public boolean containsRow(Object obj) {
        return this.rowKeyToIndex.containsKey(obj);
    }

    @Override // com.google.common.collect.i, com.google.common.collect.i5
    public boolean containsValue(Object obj) {
        for (V[] vArr : this.array) {
            for (V v10 : vArr) {
                if (Objects.equal(obj, v10)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // com.google.common.collect.i
    Iterator d() {
        return new a(size());
    }

    @Override // com.google.common.collect.i, com.google.common.collect.i5
    public /* bridge */ /* synthetic */ boolean equals(Object obj) {
        return super.equals(obj);
    }

    public V erase(Object obj, Object obj2) {
        Integer num = this.rowKeyToIndex.get(obj);
        Integer num2 = this.columnKeyToIndex.get(obj2);
        if (num == null || num2 == null) {
            return null;
        }
        return set(num.intValue(), num2.intValue(), null);
    }

    public void eraseAll() {
        for (V[] vArr : this.array) {
            Arrays.fill(vArr, (Object) null);
        }
    }

    @Override // com.google.common.collect.i, com.google.common.collect.i5
    public V get(Object obj, Object obj2) {
        Integer num = this.rowKeyToIndex.get(obj);
        Integer num2 = this.columnKeyToIndex.get(obj2);
        if (num == null || num2 == null) {
            return null;
        }
        return at(num.intValue(), num2.intValue());
    }

    @Override // com.google.common.collect.i, com.google.common.collect.i5
    public /* bridge */ /* synthetic */ int hashCode() {
        return super.hashCode();
    }

    @Override // com.google.common.collect.i
    Iterator i() {
        return new c(size());
    }

    @Override // com.google.common.collect.i, com.google.common.collect.i5
    public boolean isEmpty() {
        return this.rowList.isEmpty() || this.columnList.isEmpty();
    }

    @Override // com.google.common.collect.i, com.google.common.collect.i5
    public V put(R r10, C c10, V v10) {
        Preconditions.checkNotNull(r10);
        Preconditions.checkNotNull(c10);
        Integer num = this.rowKeyToIndex.get(r10);
        Preconditions.checkArgument(num != null, "Row %s not in %s", r10, this.rowList);
        Integer num2 = this.columnKeyToIndex.get(c10);
        Preconditions.checkArgument(num2 != null, "Column %s not in %s", c10, this.columnList);
        return set(num.intValue(), num2.intValue(), v10);
    }

    @Override // com.google.common.collect.i, com.google.common.collect.i5
    public void putAll(i5 i5Var) {
        super.putAll(i5Var);
    }

    @Override // com.google.common.collect.i, com.google.common.collect.i5
    @Deprecated
    public V remove(Object obj, Object obj2) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.i, com.google.common.collect.i5
    public Map<C, V> row(R r10) {
        Preconditions.checkNotNull(r10);
        Integer num = this.rowKeyToIndex.get(r10);
        return num == null ? Collections.emptyMap() : new g(num.intValue());
    }

    public ImmutableList<R> rowKeyList() {
        return this.rowList;
    }

    @Override // com.google.common.collect.i, com.google.common.collect.i5
    public Map<R, Map<C, V>> rowMap() {
        h hVar = this.f26426e;
        if (hVar != null) {
            return hVar;
        }
        h hVar2 = new h(this, null);
        this.f26426e = hVar2;
        return hVar2;
    }

    public V set(int i10, int i11, V v10) {
        Preconditions.checkElementIndex(i10, this.rowList.size());
        Preconditions.checkElementIndex(i11, this.columnList.size());
        V[] vArr = this.array[i10];
        V v11 = vArr[i11];
        vArr[i11] = v10;
        return v11;
    }

    @Override // com.google.common.collect.i, com.google.common.collect.i5
    public int size() {
        return this.rowList.size() * this.columnList.size();
    }

    public V[][] toArray(Class<V> cls) {
        V[][] vArr = (V[][]) ((Object[][]) Array.newInstance((Class<?>) cls, this.rowList.size(), this.columnList.size()));
        for (int i10 = 0; i10 < this.rowList.size(); i10++) {
            V[] vArr2 = this.array[i10];
            System.arraycopy(vArr2, 0, vArr[i10], 0, vArr2.length);
        }
        return vArr;
    }

    @Override // com.google.common.collect.i
    public /* bridge */ /* synthetic */ String toString() {
        return super.toString();
    }

    @Override // com.google.common.collect.i, com.google.common.collect.i5
    public Collection<V> values() {
        return (Collection<V>) super.values();
    }

    public static <R, C, V> ArrayTable<R, C, V> create(i5 i5Var) {
        return i5Var instanceof ArrayTable ? new ArrayTable<>((ArrayTable) i5Var) : new ArrayTable<>(i5Var);
    }

    @Override // com.google.common.collect.i, com.google.common.collect.i5
    public ImmutableSet<C> columnKeySet() {
        return this.columnKeyToIndex.keySet();
    }

    @Override // com.google.common.collect.i, com.google.common.collect.i5
    public ImmutableSet<R> rowKeySet() {
        return this.rowKeyToIndex.keySet();
    }

    private ArrayTable(i5 i5Var) {
        this(i5Var.rowKeySet(), i5Var.columnKeySet());
        putAll(i5Var);
    }

    private ArrayTable(ArrayTable arrayTable) {
        ImmutableList<R> immutableList = arrayTable.rowList;
        this.rowList = immutableList;
        ImmutableList<C> immutableList2 = arrayTable.columnList;
        this.columnList = immutableList2;
        this.rowKeyToIndex = arrayTable.rowKeyToIndex;
        this.columnKeyToIndex = arrayTable.columnKeyToIndex;
        V[][] vArr = (V[][]) ((Object[][]) Array.newInstance((Class<?>) Object.class, immutableList.size(), immutableList2.size()));
        this.array = vArr;
        for (int i10 = 0; i10 < this.rowList.size(); i10++) {
            V[] vArr2 = arrayTable.array[i10];
            System.arraycopy(vArr2, 0, vArr[i10], 0, vArr2.length);
        }
    }
}
