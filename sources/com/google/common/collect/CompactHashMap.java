package com.google.common.collect;

import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import com.google.common.primitives.Ints;
import java.io.IOException;
import java.io.InvalidObjectException;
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
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;

/* JADX INFO: loaded from: classes6.dex */
class CompactHashMap<K, V> extends AbstractMap<K, V> implements Serializable {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final Object f26462k = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private transient Object f26463a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    transient int[] f26464b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    transient Object[] f26465c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    transient Object[] f26466e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private transient int f26467f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private transient int f26468g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private transient Set f26469h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private transient Set f26470i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private transient Collection f26471j;

    class a extends e {
        a() {
            super(CompactHashMap.this, null);
        }

        @Override // com.google.common.collect.CompactHashMap.e
        Object b(int i10) {
            return CompactHashMap.this.F(i10);
        }
    }

    class b extends e {
        b() {
            super(CompactHashMap.this, null);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.CompactHashMap.e
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public Map.Entry b(int i10) {
            return new g(i10);
        }
    }

    class c extends e {
        c() {
            super(CompactHashMap.this, null);
        }

        @Override // com.google.common.collect.CompactHashMap.e
        Object b(int i10) {
            return CompactHashMap.this.V(i10);
        }
    }

    class d extends AbstractSet {
        d() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            CompactHashMap.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            Map mapV = CompactHashMap.this.v();
            if (mapV != null) {
                return mapV.entrySet().contains(obj);
            }
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            int iC = CompactHashMap.this.C(entry.getKey());
            return iC != -1 && Objects.equal(CompactHashMap.this.V(iC), entry.getValue());
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Map.Entry<K, V>> iterator() {
            return CompactHashMap.this.x();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            Map mapV = CompactHashMap.this.v();
            if (mapV != null) {
                return mapV.entrySet().remove(obj);
            }
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            if (CompactHashMap.this.I()) {
                return false;
            }
            int iA = CompactHashMap.this.A();
            int iF = m2.f(entry.getKey(), entry.getValue(), iA, CompactHashMap.this.M(), CompactHashMap.this.K(), CompactHashMap.this.L(), CompactHashMap.this.N());
            if (iF == -1) {
                return false;
            }
            CompactHashMap.this.H(iF, iA);
            CompactHashMap.e(CompactHashMap.this);
            CompactHashMap.this.B();
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return CompactHashMap.this.size();
        }
    }

    class f extends AbstractSet {
        f() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            CompactHashMap.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return CompactHashMap.this.containsKey(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<K> iterator() {
            return CompactHashMap.this.G();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            Map mapV = CompactHashMap.this.v();
            return mapV != null ? mapV.keySet().remove(obj) : CompactHashMap.this.J(obj) != CompactHashMap.f26462k;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return CompactHashMap.this.size();
        }
    }

    final class g extends com.google.common.collect.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Object f26481a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f26482b;

        g(int i10) {
            this.f26481a = CompactHashMap.this.F(i10);
            this.f26482b = i10;
        }

        private void d() {
            int i10 = this.f26482b;
            if (i10 == -1 || i10 >= CompactHashMap.this.size() || !Objects.equal(this.f26481a, CompactHashMap.this.F(this.f26482b))) {
                this.f26482b = CompactHashMap.this.C(this.f26481a);
            }
        }

        @Override // com.google.common.collect.b, java.util.Map.Entry
        public K getKey() {
            return (K) this.f26481a;
        }

        @Override // com.google.common.collect.b, java.util.Map.Entry
        public V getValue() {
            Map mapV = CompactHashMap.this.v();
            if (mapV != null) {
                return (V) r4.a(mapV.get(this.f26481a));
            }
            d();
            int i10 = this.f26482b;
            return i10 == -1 ? (V) r4.b() : (V) CompactHashMap.this.V(i10);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.common.collect.b, java.util.Map.Entry
        public V setValue(V v10) {
            Map mapV = CompactHashMap.this.v();
            if (mapV != 0) {
                return (V) r4.a(mapV.put(this.f26481a, v10));
            }
            d();
            int i10 = this.f26482b;
            if (i10 == -1) {
                CompactHashMap.this.put(this.f26481a, v10);
                return (V) r4.b();
            }
            V v11 = (V) CompactHashMap.this.V(i10);
            CompactHashMap.this.U(this.f26482b, v10);
            return v11;
        }
    }

    class h extends AbstractCollection {
        h() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            CompactHashMap.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator<V> iterator() {
            return CompactHashMap.this.W();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return CompactHashMap.this.size();
        }
    }

    CompactHashMap() {
        D(3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int A() {
        return (1 << (this.f26467f & 31)) - 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int C(Object obj) {
        if (I()) {
            return -1;
        }
        int iD = s3.d(obj);
        int iA = A();
        int iH = m2.h(M(), iD & iA);
        if (iH == 0) {
            return -1;
        }
        int iB = m2.b(iD, iA);
        do {
            int i10 = iH - 1;
            int iW = w(i10);
            if (m2.b(iW, iA) == iB && Objects.equal(obj, F(i10))) {
                return i10;
            }
            iH = m2.c(iW, iA);
        } while (iH != 0);
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Object F(int i10) {
        return L()[i10];
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Object J(Object obj) {
        if (I()) {
            return f26462k;
        }
        int iA = A();
        int iF = m2.f(obj, null, iA, M(), K(), L(), null);
        if (iF == -1) {
            return f26462k;
        }
        Object objV = V(iF);
        H(iF, iA);
        this.f26468g--;
        B();
        return objV;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int[] K() {
        int[] iArr = this.f26464b;
        java.util.Objects.requireNonNull(iArr);
        return iArr;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Object[] L() {
        Object[] objArr = this.f26465c;
        java.util.Objects.requireNonNull(objArr);
        return objArr;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Object M() {
        Object obj = this.f26463a;
        java.util.Objects.requireNonNull(obj);
        return obj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Object[] N() {
        Object[] objArr = this.f26466e;
        java.util.Objects.requireNonNull(objArr);
        return objArr;
    }

    private void P(int i10) {
        int iMin;
        int length = K().length;
        if (i10 <= length || (iMin = Math.min(1073741823, (Math.max(1, length >>> 1) + length) | 1)) == length) {
            return;
        }
        O(iMin);
    }

    private int Q(int i10, int i11, int i12, int i13) {
        Object objA = m2.a(i11);
        int i14 = i11 - 1;
        if (i13 != 0) {
            m2.i(objA, i12 & i14, i13 + 1);
        }
        Object objM = M();
        int[] iArrK = K();
        for (int i15 = 0; i15 <= i10; i15++) {
            int iH = m2.h(objM, i15);
            while (iH != 0) {
                int i16 = iH - 1;
                int i17 = iArrK[i16];
                int iB = m2.b(i17, i10) | i15;
                int i18 = iB & i14;
                int iH2 = m2.h(objA, i18);
                m2.i(objA, i18, iH);
                iArrK[i16] = m2.d(iB, iH2, i14);
                iH = m2.c(i17, i10);
            }
        }
        this.f26463a = objA;
        S(i14);
        return i14;
    }

    private void R(int i10, int i11) {
        K()[i10] = i11;
    }

    private void S(int i10) {
        this.f26467f = m2.d(this.f26467f, 32 - Integer.numberOfLeadingZeros(i10), 31);
    }

    private void T(int i10, Object obj) {
        L()[i10] = obj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void U(int i10, Object obj) {
        N()[i10] = obj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Object V(int i10) {
        return N()[i10];
    }

    public static <K, V> CompactHashMap<K, V> create() {
        return new CompactHashMap<>();
    }

    public static <K, V> CompactHashMap<K, V> createWithExpectedSize(int i10) {
        return new CompactHashMap<>(i10);
    }

    static /* synthetic */ int e(CompactHashMap compactHashMap) {
        int i10 = compactHashMap.f26468g;
        compactHashMap.f26468g = i10 - 1;
        return i10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        int i10 = objectInputStream.readInt();
        if (i10 < 0) {
            throw new InvalidObjectException("Invalid size: " + i10);
        }
        D(i10);
        for (int i11 = 0; i11 < i10; i11++) {
            put(objectInputStream.readObject(), objectInputStream.readObject());
        }
    }

    private int w(int i10) {
        return K()[i10];
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeInt(size());
        Iterator itX = x();
        while (itX.hasNext()) {
            Map.Entry entry = (Map.Entry) itX.next();
            objectOutputStream.writeObject(entry.getKey());
            objectOutputStream.writeObject(entry.getValue());
        }
    }

    void B() {
        this.f26467f += 32;
    }

    void D(int i10) {
        Preconditions.checkArgument(i10 >= 0, "Expected size must be >= 0");
        this.f26467f = Ints.constrainToRange(i10, 1, 1073741823);
    }

    void E(int i10, Object obj, Object obj2, int i11, int i12) {
        R(i10, m2.d(i11, 0, i12));
        T(i10, obj);
        U(i10, obj2);
    }

    Iterator G() {
        Map mapV = v();
        return mapV != null ? mapV.keySet().iterator() : new a();
    }

    void H(int i10, int i11) {
        Object objM = M();
        int[] iArrK = K();
        Object[] objArrL = L();
        Object[] objArrN = N();
        int size = size();
        int i12 = size - 1;
        if (i10 >= i12) {
            objArrL[i10] = null;
            objArrN[i10] = null;
            iArrK[i10] = 0;
            return;
        }
        Object obj = objArrL[i12];
        objArrL[i10] = obj;
        objArrN[i10] = objArrN[i12];
        objArrL[i12] = null;
        objArrN[i12] = null;
        iArrK[i10] = iArrK[i12];
        iArrK[i12] = 0;
        int iD = s3.d(obj) & i11;
        int iH = m2.h(objM, iD);
        if (iH == size) {
            m2.i(objM, iD, i10 + 1);
            return;
        }
        while (true) {
            int i13 = iH - 1;
            int i14 = iArrK[i13];
            int iC = m2.c(i14, i11);
            if (iC == size) {
                iArrK[i13] = m2.d(i14, i10 + 1, i11);
                return;
            }
            iH = iC;
        }
    }

    boolean I() {
        return this.f26463a == null;
    }

    void O(int i10) {
        this.f26464b = Arrays.copyOf(K(), i10);
        this.f26465c = Arrays.copyOf(L(), i10);
        this.f26466e = Arrays.copyOf(N(), i10);
    }

    Iterator W() {
        Map mapV = v();
        return mapV != null ? mapV.values().iterator() : new c();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        if (I()) {
            return;
        }
        B();
        Map mapV = v();
        if (mapV != null) {
            this.f26467f = Ints.constrainToRange(size(), 3, 1073741823);
            mapV.clear();
            this.f26463a = null;
            this.f26468g = 0;
            return;
        }
        Arrays.fill(L(), 0, this.f26468g, (Object) null);
        Arrays.fill(N(), 0, this.f26468g, (Object) null);
        m2.g(M());
        Arrays.fill(K(), 0, this.f26468g, 0);
        this.f26468g = 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        Map mapV = v();
        return mapV != null ? mapV.containsKey(obj) : C(obj) != -1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsValue(Object obj) {
        Map mapV = v();
        if (mapV != null) {
            return mapV.containsValue(obj);
        }
        for (int i10 = 0; i10 < this.f26468g; i10++) {
            if (Objects.equal(obj, V(i10))) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        Set<Map.Entry<K, V>> set = this.f26470i;
        if (set != null) {
            return set;
        }
        Set<Map.Entry<K, V>> setR = r();
        this.f26470i = setR;
        return setR;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V get(Object obj) {
        Map mapV = v();
        if (mapV != null) {
            return (V) mapV.get(obj);
        }
        int iC = C(obj);
        if (iC == -1) {
            return null;
        }
        n(iC);
        return (V) V(iC);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean isEmpty() {
        return size() == 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<K> keySet() {
        Set<K> set = this.f26469h;
        if (set != null) {
            return set;
        }
        Set<K> setT = t();
        this.f26469h = setT;
        return setT;
    }

    void n(int i10) {
    }

    int o(int i10, int i11) {
        return i10 - 1;
    }

    int p() {
        Preconditions.checkState(I(), "Arrays already allocated");
        int i10 = this.f26467f;
        int iJ = m2.j(i10);
        this.f26463a = m2.a(iJ);
        S(iJ - 1);
        this.f26464b = new int[i10];
        this.f26465c = new Object[i10];
        this.f26466e = new Object[i10];
        return i10;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V put(K k10, V v10) {
        int iQ;
        int i10;
        if (I()) {
            p();
        }
        Map mapV = v();
        if (mapV != null) {
            return (V) mapV.put(k10, v10);
        }
        int[] iArrK = K();
        Object[] objArrL = L();
        Object[] objArrN = N();
        int i11 = this.f26468g;
        int i12 = i11 + 1;
        int iD = s3.d(k10);
        int iA = A();
        int i13 = iD & iA;
        int iH = m2.h(M(), i13);
        if (iH != 0) {
            int iB = m2.b(iD, iA);
            int i14 = 0;
            while (true) {
                int i15 = iH - 1;
                int i16 = iArrK[i15];
                if (m2.b(i16, iA) == iB && Objects.equal(k10, objArrL[i15])) {
                    V v11 = (V) objArrN[i15];
                    objArrN[i15] = v10;
                    n(i15);
                    return v11;
                }
                int iC = m2.c(i16, iA);
                i14++;
                if (iC != 0) {
                    iH = iC;
                } else {
                    if (i14 >= 9) {
                        return (V) q().put(k10, v10);
                    }
                    if (i12 > iA) {
                        iQ = Q(iA, m2.e(iA), iD, i11);
                    } else {
                        iArrK[i15] = m2.d(i16, i12, iA);
                    }
                }
            }
            i10 = iA;
        } else if (i12 > iA) {
            iQ = Q(iA, m2.e(iA), iD, i11);
            i10 = iQ;
        } else {
            m2.i(M(), i13, i12);
            i10 = iA;
        }
        P(i12);
        E(i11, k10, v10, iD, i10);
        this.f26468g = i12;
        B();
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    Map q() {
        Map mapS = s(A() + 1);
        int iY = y();
        while (iY >= 0) {
            mapS.put(F(iY), V(iY));
            iY = z(iY);
        }
        this.f26463a = mapS;
        this.f26464b = null;
        this.f26465c = null;
        this.f26466e = null;
        B();
        return mapS;
    }

    Set r() {
        return new d();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V remove(Object obj) {
        Map mapV = v();
        if (mapV != null) {
            return (V) mapV.remove(obj);
        }
        V v10 = (V) J(obj);
        if (v10 == f26462k) {
            return null;
        }
        return v10;
    }

    Map s(int i10) {
        return new LinkedHashMap(i10, 1.0f);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        Map mapV = v();
        return mapV != null ? mapV.size() : this.f26468g;
    }

    Set t() {
        return new f();
    }

    public void trimToSize() {
        if (I()) {
            return;
        }
        Map<? extends K, ? extends V> mapV = v();
        if (mapV != null) {
            Map mapS = s(size());
            mapS.putAll(mapV);
            this.f26463a = mapS;
            return;
        }
        int i10 = this.f26468g;
        if (i10 < K().length) {
            O(i10);
        }
        int iJ = m2.j(i10);
        int iA = A();
        if (iJ < iA) {
            Q(iA, iJ, 0, 0);
        }
    }

    Collection u() {
        return new h();
    }

    Map v() {
        Object obj = this.f26463a;
        if (obj instanceof Map) {
            return (Map) obj;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Collection<V> values() {
        Collection<V> collection = this.f26471j;
        if (collection != null) {
            return collection;
        }
        Collection<V> collectionU = u();
        this.f26471j = collectionU;
        return collectionU;
    }

    Iterator x() {
        Map mapV = v();
        return mapV != null ? mapV.entrySet().iterator() : new b();
    }

    int y() {
        return isEmpty() ? -1 : 0;
    }

    int z(int i10) {
        int i11 = i10 + 1;
        if (i11 < this.f26468g) {
            return i11;
        }
        return -1;
    }

    CompactHashMap(int i10) {
        D(i10);
    }

    private abstract class e implements Iterator {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f26476a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f26477b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f26478c;

        private e() {
            this.f26476a = CompactHashMap.this.f26467f;
            this.f26477b = CompactHashMap.this.y();
            this.f26478c = -1;
        }

        private void a() {
            if (CompactHashMap.this.f26467f != this.f26476a) {
                throw new ConcurrentModificationException();
            }
        }

        abstract Object b(int i10);

        void c() {
            this.f26476a += 32;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f26477b >= 0;
        }

        @Override // java.util.Iterator
        public Object next() {
            a();
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            int i10 = this.f26477b;
            this.f26478c = i10;
            Object objB = b(i10);
            this.f26477b = CompactHashMap.this.z(this.f26477b);
            return objB;
        }

        @Override // java.util.Iterator
        public void remove() {
            a();
            l2.e(this.f26478c >= 0);
            c();
            CompactHashMap compactHashMap = CompactHashMap.this;
            compactHashMap.remove(compactHashMap.F(this.f26478c));
            this.f26477b = CompactHashMap.this.o(this.f26477b, this.f26478c);
            this.f26478c = -1;
        }

        /* synthetic */ e(CompactHashMap compactHashMap, a aVar) {
            this();
        }
    }
}
