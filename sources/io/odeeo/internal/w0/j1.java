package io.odeeo.internal.w0;

import io.odeeo.internal.w0.d1;
import java.io.Serializable;
import java.util.AbstractMap;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;

/* JADX INFO: loaded from: classes10.dex */
public abstract class j1<K, V> implements Map<K, V>, Serializable {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Map.Entry<?, ?>[] f75944e = new Map.Entry[0];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public transient q1<Map.Entry<K, V>> f75945a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public transient q1<K> f75946b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public transient d1<V> f75947c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public transient r1<K, V> f75948d;

    public class a extends q3<K> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ q3 f75949a;

        public a(q3 q3Var) {
            this.f75949a = q3Var;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f75949a.hasNext();
        }

        @Override // java.util.Iterator
        public K next() {
            return (K) ((Map.Entry) this.f75949a.next()).getKey();
        }
    }

    public static class b<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Comparator<? super V> f75951a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Object[] f75952b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f75953c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f75954d;

        public b() {
            this(4);
        }

        public final void a(int i10) {
            int i11 = i10 * 2;
            Object[] objArr = this.f75952b;
            if (i11 > objArr.length) {
                this.f75952b = Arrays.copyOf(objArr, d1.b.a(objArr.length, i11));
                this.f75954d = false;
            }
        }

        public j1<K, V> build() {
            a();
            this.f75954d = true;
            return w2.a(this.f75953c, this.f75952b);
        }

        public b<K, V> orderEntriesByValue(Comparator<? super V> comparator) {
            io.odeeo.internal.v0.u.checkState(this.f75951a == null, "valueComparator was already set");
            this.f75951a = (Comparator) io.odeeo.internal.v0.u.checkNotNull(comparator, "valueComparator");
            return this;
        }

        public b<K, V> put(K k10, V v10) {
            a(this.f75953c + 1);
            r.a(k10, v10);
            Object[] objArr = this.f75952b;
            int i10 = this.f75953c;
            int i11 = i10 * 2;
            objArr[i11] = k10;
            objArr[i11 + 1] = v10;
            this.f75953c = i10 + 1;
            return this;
        }

        public b<K, V> putAll(Map<? extends K, ? extends V> map) {
            return putAll(map.entrySet());
        }

        public b(int i10) {
            this.f75952b = new Object[i10 * 2];
            this.f75953c = 0;
            this.f75954d = false;
        }

        public b<K, V> putAll(Iterable<? extends Map.Entry<? extends K, ? extends V>> iterable) {
            if (iterable instanceof Collection) {
                a(this.f75953c + ((Collection) iterable).size());
            }
            Iterator<? extends Map.Entry<? extends K, ? extends V>> it = iterable.iterator();
            while (it.hasNext()) {
                put(it.next());
            }
            return this;
        }

        public void a() {
            int i10;
            if (this.f75951a != null) {
                if (this.f75954d) {
                    this.f75952b = Arrays.copyOf(this.f75952b, this.f75953c * 2);
                }
                Map.Entry[] entryArr = new Map.Entry[this.f75953c];
                int i11 = 0;
                while (true) {
                    i10 = this.f75953c;
                    if (i11 >= i10) {
                        break;
                    }
                    Object[] objArr = this.f75952b;
                    int i12 = i11 * 2;
                    entryArr[i11] = new AbstractMap.SimpleImmutableEntry(objArr[i12], objArr[i12 + 1]);
                    i11++;
                }
                Arrays.sort(entryArr, 0, i10, p2.from(this.f75951a).onResultOf(d2.b()));
                for (int i13 = 0; i13 < this.f75953c; i13++) {
                    int i14 = i13 * 2;
                    this.f75952b[i14] = entryArr[i13].getKey();
                    this.f75952b[i14 + 1] = entryArr[i13].getValue();
                }
            }
        }

        public b<K, V> put(Map.Entry<? extends K, ? extends V> entry) {
            return put(entry.getKey(), entry.getValue());
        }
    }

    public static abstract class c<K, V> extends j1<K, V> {

        public class a extends k1<K, V> {
            public a() {
            }

            @Override // io.odeeo.internal.w0.k1
            public j1<K, V> f() {
                return c.this;
            }

            @Override // io.odeeo.internal.w0.q1, io.odeeo.internal.w0.d1, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
            public q3<Map.Entry<K, V>> iterator() {
                return c.this.g();
            }
        }

        @Override // io.odeeo.internal.w0.j1
        public q1<Map.Entry<K, V>> a() {
            return new a();
        }

        @Override // io.odeeo.internal.w0.j1
        public q1<K> b() {
            return new l1(this);
        }

        @Override // io.odeeo.internal.w0.j1
        public d1<V> c() {
            return new m1(this);
        }

        @Override // io.odeeo.internal.w0.j1, java.util.Map
        public /* bridge */ /* synthetic */ Set entrySet() {
            return super.entrySet();
        }

        public abstract q3<Map.Entry<K, V>> g();

        @Override // io.odeeo.internal.w0.j1, java.util.Map
        public /* bridge */ /* synthetic */ Set keySet() {
            return super.keySet();
        }

        @Override // io.odeeo.internal.w0.j1, java.util.Map
        public /* bridge */ /* synthetic */ Collection values() {
            return super.values();
        }
    }

    public final class d extends c<K, q1<V>> {

        public class a extends q3<Map.Entry<K, q1<V>>> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ Iterator f75957a;

            /* JADX INFO: renamed from: io.odeeo.internal.w0.j1$d$a$a, reason: collision with other inner class name */
            public class C1042a extends f<K, q1<V>> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ Map.Entry f75959a;

                public C1042a(Map.Entry entry) {
                    this.f75959a = entry;
                }

                @Override // io.odeeo.internal.w0.f, java.util.Map.Entry
                public K getKey() {
                    return (K) this.f75959a.getKey();
                }

                @Override // io.odeeo.internal.w0.f, java.util.Map.Entry
                public q1<V> getValue() {
                    return q1.of(this.f75959a.getValue());
                }
            }

            public a(Iterator it) {
                this.f75957a = it;
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.f75957a.hasNext();
            }

            @Override // java.util.Iterator
            public Map.Entry<K, q1<V>> next() {
                return new C1042a((Map.Entry) this.f75957a.next());
            }
        }

        public d() {
        }

        @Override // io.odeeo.internal.w0.j1.c, io.odeeo.internal.w0.j1
        public q1<K> b() {
            return j1.this.keySet();
        }

        @Override // io.odeeo.internal.w0.j1, java.util.Map
        public boolean containsKey(Object obj) {
            return j1.this.containsKey(obj);
        }

        @Override // io.odeeo.internal.w0.j1
        public boolean d() {
            return j1.this.d();
        }

        @Override // io.odeeo.internal.w0.j1
        public boolean e() {
            return j1.this.e();
        }

        @Override // io.odeeo.internal.w0.j1.c
        public q3<Map.Entry<K, q1<V>>> g() {
            return new a(j1.this.entrySet().iterator());
        }

        @Override // io.odeeo.internal.w0.j1, java.util.Map
        public int hashCode() {
            return j1.this.hashCode();
        }

        @Override // java.util.Map
        public int size() {
            return j1.this.size();
        }

        public /* synthetic */ d(j1 j1Var, a aVar) {
            this();
        }

        @Override // io.odeeo.internal.w0.j1, java.util.Map
        public q1<V> get(Object obj) {
            Object obj2 = j1.this.get(obj);
            if (obj2 == null) {
                return null;
            }
            return q1.of(obj2);
        }
    }

    public static class e implements Serializable {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Object[] f75961a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Object[] f75962b;

        public e(j1<?, ?> j1Var) {
            this.f75961a = new Object[j1Var.size()];
            this.f75962b = new Object[j1Var.size()];
            q3<Map.Entry<?, ?>> it = j1Var.entrySet().iterator();
            int i10 = 0;
            while (it.hasNext()) {
                Map.Entry<?, ?> next = it.next();
                this.f75961a[i10] = next.getKey();
                this.f75962b[i10] = next.getValue();
                i10++;
            }
        }

        public Object a(b<Object, Object> bVar) {
            int i10 = 0;
            while (true) {
                Object[] objArr = this.f75961a;
                if (i10 >= objArr.length) {
                    return bVar.build();
                }
                bVar.put(objArr[i10], this.f75962b[i10]);
                i10++;
            }
        }

        public Object readResolve() {
            return a(new b<>(this.f75961a.length));
        }
    }

    public static <K, V> b<K, V> builder() {
        return new b<>();
    }

    public static <K, V> b<K, V> builderWithExpectedSize(int i10) {
        r.a(i10, "expectedSize");
        return new b<>(i10);
    }

    public static <K, V> j1<K, V> copyOf(Map<? extends K, ? extends V> map) {
        if ((map instanceof j1) && !(map instanceof SortedMap)) {
            j1<K, V> j1Var = (j1) map;
            if (!j1Var.e()) {
                return j1Var;
            }
        }
        return copyOf(map.entrySet());
    }

    public static <K, V> j1<K, V> of() {
        return (j1<K, V>) w2.f76214i;
    }

    public abstract q1<Map.Entry<K, V>> a();

    public r1<K, V> asMultimap() {
        if (isEmpty()) {
            return r1.of();
        }
        r1<K, V> r1Var = this.f75948d;
        if (r1Var != null) {
            return r1Var;
        }
        r1<K, V> r1Var2 = new r1<>(new d(this, null), size(), null);
        this.f75948d = r1Var2;
        return r1Var2;
    }

    public abstract q1<K> b();

    public abstract d1<V> c();

    @Override // java.util.Map
    @Deprecated
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public boolean containsKey(Object obj) {
        return get(obj) != null;
    }

    @Override // java.util.Map
    public boolean containsValue(Object obj) {
        return values().contains(obj);
    }

    public boolean d() {
        return false;
    }

    public abstract boolean e();

    @Override // java.util.Map
    public boolean equals(Object obj) {
        return d2.b(this, obj);
    }

    public q3<K> f() {
        return new a(entrySet().iterator());
    }

    @Override // java.util.Map
    public abstract V get(Object obj);

    @Override // java.util.Map
    public final V getOrDefault(Object obj, V v10) {
        V v11 = get(obj);
        return v11 != null ? v11 : v10;
    }

    @Override // java.util.Map
    public int hashCode() {
        return e3.a(entrySet());
    }

    @Override // java.util.Map
    public boolean isEmpty() {
        return size() == 0;
    }

    @Override // java.util.Map
    @Deprecated
    public final V put(K k10, V v10) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    @Deprecated
    public final void putAll(Map<? extends K, ? extends V> map) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    @Deprecated
    public final V remove(Object obj) {
        throw new UnsupportedOperationException();
    }

    public String toString() {
        return d2.b(this);
    }

    Object writeReplace() {
        return new e(this);
    }

    public static <K, V> j1<K, V> of(K k10, V v10) {
        r.a(k10, v10);
        return w2.a(1, new Object[]{k10, v10});
    }

    @Override // java.util.Map
    public q1<Map.Entry<K, V>> entrySet() {
        q1<Map.Entry<K, V>> q1Var = this.f75945a;
        if (q1Var != null) {
            return q1Var;
        }
        q1<Map.Entry<K, V>> q1VarA = a();
        this.f75945a = q1VarA;
        return q1VarA;
    }

    @Override // java.util.Map
    public q1<K> keySet() {
        q1<K> q1Var = this.f75946b;
        if (q1Var != null) {
            return q1Var;
        }
        q1<K> q1VarB = b();
        this.f75946b = q1VarB;
        return q1VarB;
    }

    @Override // java.util.Map
    public d1<V> values() {
        d1<V> d1Var = this.f75947c;
        if (d1Var != null) {
            return d1Var;
        }
        d1<V> d1VarC = c();
        this.f75947c = d1VarC;
        return d1VarC;
    }

    public static <K, V> j1<K, V> of(K k10, V v10, K k11, V v11) {
        r.a(k10, v10);
        r.a(k11, v11);
        return w2.a(2, new Object[]{k10, v10, k11, v11});
    }

    public static <K, V> j1<K, V> copyOf(Iterable<? extends Map.Entry<? extends K, ? extends V>> iterable) {
        b bVar = new b(iterable instanceof Collection ? ((Collection) iterable).size() : 4);
        bVar.putAll(iterable);
        return bVar.build();
    }

    public static <K, V> j1<K, V> of(K k10, V v10, K k11, V v11, K k12, V v12) {
        r.a(k10, v10);
        r.a(k11, v11);
        r.a(k12, v12);
        return w2.a(3, new Object[]{k10, v10, k11, v11, k12, v12});
    }

    public static <K, V> j1<K, V> of(K k10, V v10, K k11, V v11, K k12, V v12, K k13, V v13) {
        r.a(k10, v10);
        r.a(k11, v11);
        r.a(k12, v12);
        r.a(k13, v13);
        return w2.a(4, new Object[]{k10, v10, k11, v11, k12, v12, k13, v13});
    }

    public static <K, V> j1<K, V> of(K k10, V v10, K k11, V v11, K k12, V v12, K k13, V v13, K k14, V v14) {
        r.a(k10, v10);
        r.a(k11, v11);
        r.a(k12, v12);
        r.a(k13, v13);
        r.a(k14, v14);
        return w2.a(5, new Object[]{k10, v10, k11, v11, k12, v12, k13, v13, k14, v14});
    }
}
