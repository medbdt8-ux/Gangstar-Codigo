package io.odeeo.internal.w0;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.Arrays;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;

/* JADX INFO: loaded from: classes10.dex */
public class t<K, V> extends AbstractMap<K, V> implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public transient int[] f76106a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public transient long[] f76107b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public transient Object[] f76108c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public transient Object[] f76109d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public transient float f76110e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public transient int f76111f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public transient int f76112g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public transient int f76113h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public transient Set<K> f76114i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public transient Set<Map.Entry<K, V>> f76115j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public transient Collection<V> f76116k;

    public class a extends t<K, V>.e<K> {
        public a() {
            super(t.this, null);
        }

        @Override // io.odeeo.internal.w0.t.e
        public K a(int i10) {
            return (K) t.this.f76108c[i10];
        }
    }

    public class b extends t<K, V>.e<Map.Entry<K, V>> {
        public b() {
            super(t.this, null);
        }

        @Override // io.odeeo.internal.w0.t.e
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Map.Entry<K, V> a(int i10) {
            return new g(i10);
        }
    }

    public class c extends t<K, V>.e<V> {
        public c() {
            super(t.this, null);
        }

        @Override // io.odeeo.internal.w0.t.e
        public V a(int i10) {
            return (V) t.this.f76109d[i10];
        }
    }

    public class d extends AbstractSet<Map.Entry<K, V>> {
        public d() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            t.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            int iA = t.this.a(entry.getKey());
            return iA != -1 && io.odeeo.internal.v0.p.equal(t.this.f76109d[iA], entry.getValue());
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Map.Entry<K, V>> iterator() {
            return t.this.d();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            int iA = t.this.a(entry.getKey());
            if (iA == -1 || !io.odeeo.internal.v0.p.equal(t.this.f76109d[iA], entry.getValue())) {
                return false;
            }
            t.this.f(iA);
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return t.this.f76113h;
        }
    }

    public class f extends AbstractSet<K> {
        public f() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            t.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return t.this.containsKey(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<K> iterator() {
            return t.this.g();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            int iA = t.this.a(obj);
            if (iA == -1) {
                return false;
            }
            t.this.f(iA);
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return t.this.f76113h;
        }
    }

    public final class g extends io.odeeo.internal.w0.f<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final K f76126a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f76127b;

        public g(int i10) {
            this.f76126a = (K) t.this.f76108c[i10];
            this.f76127b = i10;
        }

        public final void a() {
            int i10 = this.f76127b;
            if (i10 == -1 || i10 >= t.this.size() || !io.odeeo.internal.v0.p.equal(this.f76126a, t.this.f76108c[this.f76127b])) {
                this.f76127b = t.this.a(this.f76126a);
            }
        }

        @Override // io.odeeo.internal.w0.f, java.util.Map.Entry
        public K getKey() {
            return this.f76126a;
        }

        @Override // io.odeeo.internal.w0.f, java.util.Map.Entry
        public V getValue() {
            a();
            int i10 = this.f76127b;
            if (i10 == -1) {
                return null;
            }
            return (V) t.this.f76109d[i10];
        }

        @Override // io.odeeo.internal.w0.f, java.util.Map.Entry
        public V setValue(V v10) {
            a();
            int i10 = this.f76127b;
            if (i10 == -1) {
                t.this.put(this.f76126a, v10);
                return null;
            }
            Object[] objArr = t.this.f76109d;
            V v11 = (V) objArr[i10];
            objArr[i10] = v10;
            return v11;
        }
    }

    public class h extends AbstractCollection<V> {
        public h() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            t.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator<V> iterator() {
            return t.this.h();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return t.this.f76113h;
        }
    }

    public t() {
        a(3, 1.0f);
    }

    public static int b(long j10) {
        return (int) j10;
    }

    public static <K, V> t<K, V> create() {
        return new t<>();
    }

    public static <K, V> t<K, V> createWithExpectedSize(int i10) {
        return new t<>(i10);
    }

    public static long[] d(int i10) {
        long[] jArr = new long[i10];
        Arrays.fill(jArr, -1L);
        return jArr;
    }

    public static int[] e(int i10) {
        int[] iArr = new int[i10];
        Arrays.fill(iArr, -1);
        return iArr;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        a(3, 1.0f);
        int i10 = objectInputStream.readInt();
        while (true) {
            i10--;
            if (i10 < 0) {
                return;
            } else {
                put(objectInputStream.readObject(), objectInputStream.readObject());
            }
        }
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeInt(this.f76113h);
        for (int i10 = 0; i10 < this.f76113h; i10++) {
            objectOutputStream.writeObject(this.f76108c[i10]);
            objectOutputStream.writeObject(this.f76109d[i10]);
        }
    }

    public int a(int i10, int i11) {
        return i10 - 1;
    }

    public void c(int i10) {
        int size = size() - 1;
        if (i10 >= size) {
            this.f76108c[i10] = null;
            this.f76109d[i10] = null;
            this.f76107b[i10] = -1;
            return;
        }
        Object[] objArr = this.f76108c;
        objArr[i10] = objArr[size];
        Object[] objArr2 = this.f76109d;
        objArr2[i10] = objArr2[size];
        objArr[size] = null;
        objArr2[size] = null;
        long[] jArr = this.f76107b;
        long j10 = jArr[size];
        jArr[i10] = j10;
        jArr[size] = -1;
        int iA = a(j10) & f();
        int[] iArr = this.f76106a;
        int i11 = iArr[iA];
        if (i11 == size) {
            iArr[iA] = i10;
            return;
        }
        while (true) {
            long j11 = this.f76107b[i11];
            int iB = b(j11);
            if (iB == size) {
                this.f76107b[i11] = a(j11, i10);
                return;
            }
            i11 = iB;
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        this.f76111f++;
        Arrays.fill(this.f76108c, 0, this.f76113h, (Object) null);
        Arrays.fill(this.f76109d, 0, this.f76113h, (Object) null);
        Arrays.fill(this.f76106a, -1);
        Arrays.fill(this.f76107b, -1L);
        this.f76113h = 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        return a(obj) != -1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsValue(Object obj) {
        for (int i10 = 0; i10 < this.f76113h; i10++) {
            if (io.odeeo.internal.v0.p.equal(obj, this.f76109d[i10])) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        Set<Map.Entry<K, V>> set = this.f76115j;
        if (set != null) {
            return set;
        }
        Set<Map.Entry<K, V>> setA = a();
        this.f76115j = setA;
        return setA;
    }

    public final int f() {
        return this.f76106a.length - 1;
    }

    public void g(int i10) {
        this.f76108c = Arrays.copyOf(this.f76108c, i10);
        this.f76109d = Arrays.copyOf(this.f76109d, i10);
        long[] jArr = this.f76107b;
        int length = jArr.length;
        long[] jArrCopyOf = Arrays.copyOf(jArr, i10);
        if (i10 > length) {
            Arrays.fill(jArrCopyOf, length, i10, -1L);
        }
        this.f76107b = jArrCopyOf;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V get(Object obj) {
        int iA = a(obj);
        a(iA);
        if (iA == -1) {
            return null;
        }
        return (V) this.f76109d[iA];
    }

    public final void h(int i10) {
        int length = this.f76107b.length;
        if (i10 > length) {
            int iMax = Math.max(1, length >>> 1) + length;
            if (iMax < 0) {
                iMax = Integer.MAX_VALUE;
            }
            if (iMax != length) {
                g(iMax);
            }
        }
    }

    public final void i(int i10) {
        if (this.f76106a.length >= 1073741824) {
            this.f76112g = Integer.MAX_VALUE;
            return;
        }
        int i11 = ((int) (i10 * this.f76110e)) + 1;
        int[] iArrE = e(i10);
        long[] jArr = this.f76107b;
        int length = iArrE.length - 1;
        for (int i12 = 0; i12 < this.f76113h; i12++) {
            int iA = a(jArr[i12]);
            int i13 = iA & length;
            int i14 = iArrE[i13];
            iArrE[i13] = i12;
            jArr[i12] = (((long) iA) << 32) | (((long) i14) & 4294967295L);
        }
        this.f76112g = i11;
        this.f76106a = iArrE;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean isEmpty() {
        return this.f76113h == 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<K> keySet() {
        Set<K> set = this.f76114i;
        if (set != null) {
            return set;
        }
        Set<K> setB = b();
        this.f76114i = setB;
        return setB;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V put(K k10, V v10) {
        long[] jArr = this.f76107b;
        Object[] objArr = this.f76108c;
        Object[] objArr2 = this.f76109d;
        int iA = b1.a(k10);
        int iF = f() & iA;
        int i10 = this.f76113h;
        int[] iArr = this.f76106a;
        int i11 = iArr[iF];
        if (i11 == -1) {
            iArr[iF] = i10;
        } else {
            while (true) {
                long j10 = jArr[i11];
                if (a(j10) == iA && io.odeeo.internal.v0.p.equal(k10, objArr[i11])) {
                    V v11 = (V) objArr2[i11];
                    objArr2[i11] = v10;
                    a(i11);
                    return v11;
                }
                int iB = b(j10);
                if (iB == -1) {
                    jArr[i11] = a(j10, i10);
                    break;
                }
                i11 = iB;
            }
        }
        if (i10 == Integer.MAX_VALUE) {
            throw new IllegalStateException("Cannot contain more than Integer.MAX_VALUE elements!");
        }
        int i12 = i10 + 1;
        h(i12);
        a(i10, k10, v10, iA);
        this.f76113h = i12;
        if (i10 >= this.f76112g) {
            i(this.f76106a.length * 2);
        }
        this.f76111f++;
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V remove(Object obj) {
        return a(obj, b1.a(obj));
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return this.f76113h;
    }

    public void trimToSize() {
        int i10 = this.f76113h;
        if (i10 < this.f76107b.length) {
            g(i10);
        }
        int iMax = Math.max(1, Integer.highestOneBit((int) (i10 / this.f76110e)));
        if (iMax < 1073741824 && ((double) i10) / ((double) iMax) > this.f76110e) {
            iMax <<= 1;
        }
        if (iMax < this.f76106a.length) {
            i(iMax);
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Collection<V> values() {
        Collection<V> collection = this.f76116k;
        if (collection != null) {
            return collection;
        }
        Collection<V> collectionC = c();
        this.f76116k = collectionC;
        return collectionC;
    }

    public static int a(long j10) {
        return (int) (j10 >>> 32);
    }

    public int b(int i10) {
        int i11 = i10 + 1;
        if (i11 < this.f76113h) {
            return i11;
        }
        return -1;
    }

    public final V f(int i10) {
        return a(this.f76108c[i10], a(this.f76107b[i10]));
    }

    public t(int i10) {
        this(i10, 1.0f);
    }

    public static long a(long j10, int i10) {
        return (j10 & (-4294967296L)) | (((long) i10) & 4294967295L);
    }

    public Set<K> b() {
        return new f();
    }

    public Iterator<Map.Entry<K, V>> d() {
        return new b();
    }

    public int e() {
        return isEmpty() ? -1 : 0;
    }

    public abstract class e<T> implements Iterator<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f76121a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f76122b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f76123c;

        public e() {
            this.f76121a = t.this.f76111f;
            this.f76122b = t.this.e();
            this.f76123c = -1;
        }

        public abstract T a(int i10);

        public final void a() {
            if (t.this.f76111f != this.f76121a) {
                throw new ConcurrentModificationException();
            }
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f76122b >= 0;
        }

        @Override // java.util.Iterator
        public T next() {
            a();
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            int i10 = this.f76122b;
            this.f76123c = i10;
            T tA = a(i10);
            this.f76122b = t.this.b(this.f76122b);
            return tA;
        }

        @Override // java.util.Iterator
        public void remove() {
            a();
            r.a(this.f76123c >= 0);
            this.f76121a++;
            t.this.f(this.f76123c);
            this.f76122b = t.this.a(this.f76122b, this.f76123c);
            this.f76123c = -1;
        }

        public /* synthetic */ e(t tVar, a aVar) {
            this();
        }
    }

    public t(int i10, float f10) {
        a(i10, f10);
    }

    public void a(int i10) {
    }

    public Iterator<V> h() {
        return new c();
    }

    public void a(int i10, float f10) {
        io.odeeo.internal.v0.u.checkArgument(i10 >= 0, "Initial capacity must be non-negative");
        io.odeeo.internal.v0.u.checkArgument(f10 > 0.0f, "Illegal load factor");
        int iA = b1.a(i10, f10);
        this.f76106a = e(iA);
        this.f76110e = f10;
        this.f76108c = new Object[i10];
        this.f76109d = new Object[i10];
        this.f76107b = d(i10);
        this.f76112g = Math.max(1, (int) (iA * f10));
    }

    public Iterator<K> g() {
        return new a();
    }

    public void a(int i10, K k10, V v10, int i11) {
        this.f76107b[i10] = (((long) i11) << 32) | 4294967295L;
        this.f76108c[i10] = k10;
        this.f76109d[i10] = v10;
    }

    public Collection<V> c() {
        return new h();
    }

    public final int a(Object obj) {
        int iA = b1.a(obj);
        int iB = this.f76106a[f() & iA];
        while (iB != -1) {
            long j10 = this.f76107b[iB];
            if (a(j10) == iA && io.odeeo.internal.v0.p.equal(obj, this.f76108c[iB])) {
                return iB;
            }
            iB = b(j10);
        }
        return -1;
    }

    public final V a(Object obj, int i10) {
        int iF = f() & i10;
        int i11 = this.f76106a[iF];
        if (i11 == -1) {
            return null;
        }
        int i12 = -1;
        while (true) {
            if (a(this.f76107b[i11]) == i10 && io.odeeo.internal.v0.p.equal(obj, this.f76108c[i11])) {
                V v10 = (V) this.f76109d[i11];
                if (i12 == -1) {
                    this.f76106a[iF] = b(this.f76107b[i11]);
                } else {
                    long[] jArr = this.f76107b;
                    jArr[i12] = a(jArr[i12], b(jArr[i11]));
                }
                c(i11);
                this.f76113h--;
                this.f76111f++;
                return v10;
            }
            int iB = b(this.f76107b[i11]);
            if (iB == -1) {
                return null;
            }
            i12 = i11;
            i11 = iB;
        }
    }

    public Set<Map.Entry<K, V>> a() {
        return new d();
    }
}
