package com.google.common.collect;

import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableCollection;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.Arrays;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;

/* JADX INFO: loaded from: classes6.dex */
public final class HashBiMap<K, V> extends AbstractMap<K, V> implements k, Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    transient Object[] f26549a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    transient Object[] f26550b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    transient int f26551c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    transient int f26552e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private transient int[] f26553f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private transient int[] f26554g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private transient int[] f26555h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private transient int[] f26556i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private transient int f26557j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private transient int f26558k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private transient int[] f26559l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private transient int[] f26560m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private transient Set f26561n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private transient Set f26562o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private transient Set f26563p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private transient k f26564q;

    static class Inverse<K, V> extends AbstractMap<V, K> implements k, Serializable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private transient Set f26565a;
        private final HashBiMap<K, V> forward;

        Inverse(HashBiMap hashBiMap) {
            this.forward = hashBiMap;
        }

        private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
            objectInputStream.defaultReadObject();
            ((HashBiMap) this.forward).f26564q = this;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public void clear() {
            this.forward.clear();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean containsKey(Object obj) {
            return this.forward.containsValue(obj);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean containsValue(Object obj) {
            return this.forward.containsKey(obj);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Set<Map.Entry<V, K>> entrySet() {
            Set<Map.Entry<V, K>> set = this.f26565a;
            if (set != null) {
                return set;
            }
            d dVar = new d(this.forward);
            this.f26565a = dVar;
            return dVar;
        }

        @Override // com.google.common.collect.k
        public K forcePut(V v10, K k10) {
            return (K) this.forward.w(v10, k10, true);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public K get(Object obj) {
            return (K) this.forward.q(obj);
        }

        @Override // com.google.common.collect.k
        public k inverse() {
            return this.forward;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Set<V> keySet() {
            return this.forward.values();
        }

        @Override // java.util.AbstractMap, java.util.Map, com.google.common.collect.k
        public K put(V v10, K k10) {
            return (K) this.forward.w(v10, k10, false);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public K remove(Object obj) {
            return (K) this.forward.B(obj);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public int size() {
            return this.forward.f26551c;
        }

        @Override // java.util.AbstractMap, java.util.Map, com.google.common.collect.k
        public Set<K> values() {
            return this.forward.keySet();
        }
    }

    final class a extends com.google.common.collect.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Object f26566a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f26567b;

        a(int i10) {
            this.f26566a = r4.a(HashBiMap.this.f26549a[i10]);
            this.f26567b = i10;
        }

        void d() {
            int i10 = this.f26567b;
            if (i10 != -1) {
                HashBiMap hashBiMap = HashBiMap.this;
                if (i10 <= hashBiMap.f26551c && Objects.equal(hashBiMap.f26549a[i10], this.f26566a)) {
                    return;
                }
            }
            this.f26567b = HashBiMap.this.m(this.f26566a);
        }

        @Override // com.google.common.collect.b, java.util.Map.Entry
        public K getKey() {
            return (K) this.f26566a;
        }

        @Override // com.google.common.collect.b, java.util.Map.Entry
        public V getValue() {
            d();
            int i10 = this.f26567b;
            return i10 == -1 ? (V) r4.b() : (V) r4.a(HashBiMap.this.f26550b[i10]);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.common.collect.b, java.util.Map.Entry
        public V setValue(V v10) {
            d();
            int i10 = this.f26567b;
            if (i10 == -1) {
                HashBiMap.this.put(this.f26566a, v10);
                return (V) r4.b();
            }
            V v11 = (V) r4.a(HashBiMap.this.f26550b[i10]);
            if (Objects.equal(v11, v10)) {
                return v10;
            }
            HashBiMap.this.D(this.f26567b, v10, false);
            return v11;
        }
    }

    static final class b extends com.google.common.collect.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final HashBiMap f26569a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Object f26570b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f26571c;

        b(HashBiMap hashBiMap, int i10) {
            this.f26569a = hashBiMap;
            this.f26570b = r4.a(hashBiMap.f26550b[i10]);
            this.f26571c = i10;
        }

        private void d() {
            int i10 = this.f26571c;
            if (i10 != -1) {
                HashBiMap hashBiMap = this.f26569a;
                if (i10 <= hashBiMap.f26551c && Objects.equal(this.f26570b, hashBiMap.f26550b[i10])) {
                    return;
                }
            }
            this.f26571c = this.f26569a.o(this.f26570b);
        }

        @Override // com.google.common.collect.b, java.util.Map.Entry
        public Object getKey() {
            return this.f26570b;
        }

        @Override // com.google.common.collect.b, java.util.Map.Entry
        public Object getValue() {
            d();
            int i10 = this.f26571c;
            return i10 == -1 ? r4.b() : r4.a(this.f26569a.f26549a[i10]);
        }

        @Override // com.google.common.collect.b, java.util.Map.Entry
        public Object setValue(Object obj) {
            d();
            int i10 = this.f26571c;
            if (i10 == -1) {
                this.f26569a.w(this.f26570b, obj, false);
                return r4.b();
            }
            Object objA = r4.a(this.f26569a.f26549a[i10]);
            if (Objects.equal(objA, obj)) {
                return obj;
            }
            this.f26569a.C(this.f26571c, obj, false);
            return objA;
        }
    }

    final class c extends g {
        c() {
            super(HashBiMap.this);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            Object value = entry.getValue();
            int iM = HashBiMap.this.m(key);
            return iM != -1 && Objects.equal(value, HashBiMap.this.f26550b[iM]);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.HashBiMap.g
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public Map.Entry c(int i10) {
            return new a(i10);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            Object value = entry.getValue();
            int iD = s3.d(key);
            int iN = HashBiMap.this.n(key, iD);
            if (iN == -1 || !Objects.equal(value, HashBiMap.this.f26550b[iN])) {
                return false;
            }
            HashBiMap.this.z(iN, iD);
            return true;
        }
    }

    static class d extends g {
        d(HashBiMap hashBiMap) {
            super(hashBiMap);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            Object value = entry.getValue();
            int iO = this.f26575a.o(key);
            return iO != -1 && Objects.equal(this.f26575a.f26549a[iO], value);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.HashBiMap.g
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public Map.Entry c(int i10) {
            return new b(this.f26575a, i10);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            Object value = entry.getValue();
            int iD = s3.d(key);
            int iP = this.f26575a.p(key, iD);
            if (iP == -1 || !Objects.equal(this.f26575a.f26549a[iP], value)) {
                return false;
            }
            this.f26575a.A(iP, iD);
            return true;
        }
    }

    final class e extends g {
        e() {
            super(HashBiMap.this);
        }

        @Override // com.google.common.collect.HashBiMap.g
        Object c(int i10) {
            return r4.a(HashBiMap.this.f26549a[i10]);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return HashBiMap.this.containsKey(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            int iD = s3.d(obj);
            int iN = HashBiMap.this.n(obj, iD);
            if (iN == -1) {
                return false;
            }
            HashBiMap.this.z(iN, iD);
            return true;
        }
    }

    final class f extends g {
        f() {
            super(HashBiMap.this);
        }

        @Override // com.google.common.collect.HashBiMap.g
        Object c(int i10) {
            return r4.a(HashBiMap.this.f26550b[i10]);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return HashBiMap.this.containsValue(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            int iD = s3.d(obj);
            int iP = HashBiMap.this.p(obj, iD);
            if (iP == -1) {
                return false;
            }
            HashBiMap.this.A(iP, iD);
            return true;
        }
    }

    static abstract class g extends AbstractSet {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final HashBiMap f26575a;

        class a implements Iterator {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private int f26576a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private int f26577b = -1;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private int f26578c;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            private int f26579e;

            a() {
                this.f26576a = g.this.f26575a.f26557j;
                HashBiMap hashBiMap = g.this.f26575a;
                this.f26578c = hashBiMap.f26552e;
                this.f26579e = hashBiMap.f26551c;
            }

            private void a() {
                if (g.this.f26575a.f26552e != this.f26578c) {
                    throw new ConcurrentModificationException();
                }
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                a();
                return this.f26576a != -2 && this.f26579e > 0;
            }

            @Override // java.util.Iterator
            public Object next() {
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                Object objC = g.this.c(this.f26576a);
                this.f26577b = this.f26576a;
                this.f26576a = g.this.f26575a.f26560m[this.f26576a];
                this.f26579e--;
                return objC;
            }

            @Override // java.util.Iterator
            public void remove() {
                a();
                l2.e(this.f26577b != -1);
                g.this.f26575a.x(this.f26577b);
                int i10 = this.f26576a;
                HashBiMap hashBiMap = g.this.f26575a;
                if (i10 == hashBiMap.f26551c) {
                    this.f26576a = this.f26577b;
                }
                this.f26577b = -1;
                this.f26578c = hashBiMap.f26552e;
            }
        }

        g(HashBiMap hashBiMap) {
            this.f26575a = hashBiMap;
        }

        abstract Object c(int i10);

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            this.f26575a.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Object> iterator() {
            return new a();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return this.f26575a.f26551c;
        }
    }

    private HashBiMap(int i10) {
        r(i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void C(int i10, Object obj, boolean z10) {
        int i11;
        Preconditions.checkArgument(i10 != -1);
        int iD = s3.d(obj);
        int iN = n(obj, iD);
        int i12 = this.f26558k;
        if (iN == -1) {
            i11 = -2;
        } else {
            if (!z10) {
                throw new IllegalArgumentException("Key already present in map: " + obj);
            }
            i12 = this.f26559l[iN];
            i11 = this.f26560m[iN];
            z(iN, iD);
            if (i10 == this.f26551c) {
                i10 = iN;
            }
        }
        if (i12 == i10) {
            i12 = this.f26559l[i10];
        } else if (i12 == this.f26551c) {
            i12 = iN;
        }
        if (i11 == i10) {
            iN = this.f26560m[i10];
        } else if (i11 != this.f26551c) {
            iN = i11;
        }
        E(this.f26559l[i10], this.f26560m[i10]);
        h(i10, s3.d(this.f26549a[i10]));
        this.f26549a[i10] = obj;
        s(i10, s3.d(obj));
        E(i12, i10);
        E(i10, iN);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void D(int i10, Object obj, boolean z10) {
        Preconditions.checkArgument(i10 != -1);
        int iD = s3.d(obj);
        int iP = p(obj, iD);
        if (iP != -1) {
            if (!z10) {
                throw new IllegalArgumentException("Value already present in map: " + obj);
            }
            A(iP, iD);
            if (i10 == this.f26551c) {
                i10 = iP;
            }
        }
        i(i10, s3.d(this.f26550b[i10]));
        this.f26550b[i10] = obj;
        t(i10, iD);
    }

    private void E(int i10, int i11) {
        if (i10 == -2) {
            this.f26557j = i11;
        } else {
            this.f26560m[i10] = i11;
        }
        if (i11 == -2) {
            this.f26558k = i10;
        } else {
            this.f26559l[i11] = i10;
        }
    }

    public static <K, V> HashBiMap<K, V> create() {
        return create(16);
    }

    private int f(int i10) {
        return i10 & (this.f26553f.length - 1);
    }

    private static int[] g(int i10) {
        int[] iArr = new int[i10];
        Arrays.fill(iArr, -1);
        return iArr;
    }

    private void h(int i10, int i11) {
        Preconditions.checkArgument(i10 != -1);
        int iF = f(i11);
        int[] iArr = this.f26553f;
        int i12 = iArr[iF];
        if (i12 == i10) {
            int[] iArr2 = this.f26555h;
            iArr[iF] = iArr2[i10];
            iArr2[i10] = -1;
            return;
        }
        int i13 = this.f26555h[i12];
        while (true) {
            int i14 = i12;
            i12 = i13;
            if (i12 == -1) {
                throw new AssertionError("Expected to find entry with key " + this.f26549a[i10]);
            }
            if (i12 == i10) {
                int[] iArr3 = this.f26555h;
                iArr3[i14] = iArr3[i10];
                iArr3[i10] = -1;
                return;
            }
            i13 = this.f26555h[i12];
        }
    }

    private void i(int i10, int i11) {
        Preconditions.checkArgument(i10 != -1);
        int iF = f(i11);
        int[] iArr = this.f26554g;
        int i12 = iArr[iF];
        if (i12 == i10) {
            int[] iArr2 = this.f26556i;
            iArr[iF] = iArr2[i10];
            iArr2[i10] = -1;
            return;
        }
        int i13 = this.f26556i[i12];
        while (true) {
            int i14 = i12;
            i12 = i13;
            if (i12 == -1) {
                throw new AssertionError("Expected to find entry with value " + this.f26550b[i10]);
            }
            if (i12 == i10) {
                int[] iArr3 = this.f26556i;
                iArr3[i14] = iArr3[i10];
                iArr3[i10] = -1;
                return;
            }
            i13 = this.f26556i[i12];
        }
    }

    private void j(int i10) {
        int[] iArr = this.f26555h;
        if (iArr.length < i10) {
            int iA = ImmutableCollection.b.a(iArr.length, i10);
            this.f26549a = Arrays.copyOf(this.f26549a, iA);
            this.f26550b = Arrays.copyOf(this.f26550b, iA);
            this.f26555h = k(this.f26555h, iA);
            this.f26556i = k(this.f26556i, iA);
            this.f26559l = k(this.f26559l, iA);
            this.f26560m = k(this.f26560m, iA);
        }
        if (this.f26553f.length < i10) {
            int iA2 = s3.a(i10, 1.0d);
            this.f26553f = g(iA2);
            this.f26554g = g(iA2);
            for (int i11 = 0; i11 < this.f26551c; i11++) {
                int iF = f(s3.d(this.f26549a[i11]));
                int[] iArr2 = this.f26555h;
                int[] iArr3 = this.f26553f;
                iArr2[i11] = iArr3[iF];
                iArr3[iF] = i11;
                int iF2 = f(s3.d(this.f26550b[i11]));
                int[] iArr4 = this.f26556i;
                int[] iArr5 = this.f26554g;
                iArr4[i11] = iArr5[iF2];
                iArr5[iF2] = i11;
            }
        }
    }

    private static int[] k(int[] iArr, int i10) {
        int length = iArr.length;
        int[] iArrCopyOf = Arrays.copyOf(iArr, i10);
        Arrays.fill(iArrCopyOf, length, i10, -1);
        return iArrCopyOf;
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        int iH = a5.h(objectInputStream);
        r(16);
        a5.c(this, objectInputStream, iH);
    }

    private void s(int i10, int i11) {
        Preconditions.checkArgument(i10 != -1);
        int iF = f(i11);
        int[] iArr = this.f26555h;
        int[] iArr2 = this.f26553f;
        iArr[i10] = iArr2[iF];
        iArr2[iF] = i10;
    }

    private void t(int i10, int i11) {
        Preconditions.checkArgument(i10 != -1);
        int iF = f(i11);
        int[] iArr = this.f26556i;
        int[] iArr2 = this.f26554g;
        iArr[i10] = iArr2[iF];
        iArr2[iF] = i10;
    }

    private void u(int i10, int i11) {
        int i12;
        int i13;
        if (i10 == i11) {
            return;
        }
        int i14 = this.f26559l[i10];
        int i15 = this.f26560m[i10];
        E(i14, i11);
        E(i11, i15);
        Object[] objArr = this.f26549a;
        Object obj = objArr[i10];
        Object[] objArr2 = this.f26550b;
        Object obj2 = objArr2[i10];
        objArr[i11] = obj;
        objArr2[i11] = obj2;
        int iF = f(s3.d(obj));
        int[] iArr = this.f26553f;
        int i16 = iArr[iF];
        if (i16 == i10) {
            iArr[iF] = i11;
        } else {
            int i17 = this.f26555h[i16];
            while (true) {
                i12 = i16;
                i16 = i17;
                if (i16 == i10) {
                    break;
                } else {
                    i17 = this.f26555h[i16];
                }
            }
            this.f26555h[i12] = i11;
        }
        int[] iArr2 = this.f26555h;
        iArr2[i11] = iArr2[i10];
        iArr2[i10] = -1;
        int iF2 = f(s3.d(obj2));
        int[] iArr3 = this.f26554g;
        int i18 = iArr3[iF2];
        if (i18 == i10) {
            iArr3[iF2] = i11;
        } else {
            int i19 = this.f26556i[i18];
            while (true) {
                i13 = i18;
                i18 = i19;
                if (i18 == i10) {
                    break;
                } else {
                    i19 = this.f26556i[i18];
                }
            }
            this.f26556i[i13] = i11;
        }
        int[] iArr4 = this.f26556i;
        iArr4[i11] = iArr4[i10];
        iArr4[i10] = -1;
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        a5.i(this, objectOutputStream);
    }

    private void y(int i10, int i11, int i12) {
        Preconditions.checkArgument(i10 != -1);
        h(i10, i11);
        i(i10, i12);
        E(this.f26559l[i10], this.f26560m[i10]);
        u(this.f26551c - 1, i10);
        Object[] objArr = this.f26549a;
        int i13 = this.f26551c;
        objArr[i13 - 1] = null;
        this.f26550b[i13 - 1] = null;
        this.f26551c = i13 - 1;
        this.f26552e++;
    }

    void A(int i10, int i11) {
        y(i10, s3.d(this.f26549a[i10]), i11);
    }

    Object B(Object obj) {
        int iD = s3.d(obj);
        int iP = p(obj, iD);
        if (iP == -1) {
            return null;
        }
        Object obj2 = this.f26549a[iP];
        A(iP, iD);
        return obj2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        Arrays.fill(this.f26549a, 0, this.f26551c, (Object) null);
        Arrays.fill(this.f26550b, 0, this.f26551c, (Object) null);
        Arrays.fill(this.f26553f, -1);
        Arrays.fill(this.f26554g, -1);
        Arrays.fill(this.f26555h, 0, this.f26551c, -1);
        Arrays.fill(this.f26556i, 0, this.f26551c, -1);
        Arrays.fill(this.f26559l, 0, this.f26551c, -1);
        Arrays.fill(this.f26560m, 0, this.f26551c, -1);
        this.f26551c = 0;
        this.f26557j = -2;
        this.f26558k = -2;
        this.f26552e++;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        return m(obj) != -1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsValue(Object obj) {
        return o(obj) != -1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        Set<Map.Entry<K, V>> set = this.f26563p;
        if (set != null) {
            return set;
        }
        c cVar = new c();
        this.f26563p = cVar;
        return cVar;
    }

    @Override // com.google.common.collect.k
    public V forcePut(K k10, V v10) {
        return (V) v(k10, v10, true);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V get(Object obj) {
        int iM = m(obj);
        if (iM == -1) {
            return null;
        }
        return (V) this.f26550b[iM];
    }

    @Override // com.google.common.collect.k
    public k inverse() {
        k kVar = this.f26564q;
        if (kVar != null) {
            return kVar;
        }
        Inverse inverse = new Inverse(this);
        this.f26564q = inverse;
        return inverse;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<K> keySet() {
        Set<K> set = this.f26561n;
        if (set != null) {
            return set;
        }
        e eVar = new e();
        this.f26561n = eVar;
        return eVar;
    }

    int l(Object obj, int i10, int[] iArr, int[] iArr2, Object[] objArr) {
        int i11 = iArr[f(i10)];
        while (i11 != -1) {
            if (Objects.equal(objArr[i11], obj)) {
                return i11;
            }
            i11 = iArr2[i11];
        }
        return -1;
    }

    int m(Object obj) {
        return n(obj, s3.d(obj));
    }

    int n(Object obj, int i10) {
        return l(obj, i10, this.f26553f, this.f26555h, this.f26549a);
    }

    int o(Object obj) {
        return p(obj, s3.d(obj));
    }

    int p(Object obj, int i10) {
        return l(obj, i10, this.f26554g, this.f26556i, this.f26550b);
    }

    @Override // java.util.AbstractMap, java.util.Map, com.google.common.collect.k
    public V put(K k10, V v10) {
        return (V) v(k10, v10, false);
    }

    Object q(Object obj) {
        int iO = o(obj);
        if (iO == -1) {
            return null;
        }
        return this.f26549a[iO];
    }

    void r(int i10) {
        l2.b(i10, "expectedSize");
        int iA = s3.a(i10, 1.0d);
        this.f26551c = 0;
        this.f26549a = new Object[i10];
        this.f26550b = new Object[i10];
        this.f26553f = g(iA);
        this.f26554g = g(iA);
        this.f26555h = g(i10);
        this.f26556i = g(i10);
        this.f26557j = -2;
        this.f26558k = -2;
        this.f26559l = g(i10);
        this.f26560m = g(i10);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V remove(Object obj) {
        int iD = s3.d(obj);
        int iN = n(obj, iD);
        if (iN == -1) {
            return null;
        }
        V v10 = (V) this.f26550b[iN];
        z(iN, iD);
        return v10;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return this.f26551c;
    }

    Object v(Object obj, Object obj2, boolean z10) {
        int iD = s3.d(obj);
        int iN = n(obj, iD);
        if (iN != -1) {
            Object obj3 = this.f26550b[iN];
            if (Objects.equal(obj3, obj2)) {
                return obj2;
            }
            D(iN, obj2, z10);
            return obj3;
        }
        int iD2 = s3.d(obj2);
        int iP = p(obj2, iD2);
        if (!z10) {
            Preconditions.checkArgument(iP == -1, "Value already present: %s", obj2);
        } else if (iP != -1) {
            A(iP, iD2);
        }
        j(this.f26551c + 1);
        Object[] objArr = this.f26549a;
        int i10 = this.f26551c;
        objArr[i10] = obj;
        this.f26550b[i10] = obj2;
        s(i10, iD);
        t(this.f26551c, iD2);
        E(this.f26558k, this.f26551c);
        E(this.f26551c, -2);
        this.f26551c++;
        this.f26552e++;
        return null;
    }

    Object w(Object obj, Object obj2, boolean z10) {
        int iD = s3.d(obj);
        int iP = p(obj, iD);
        if (iP != -1) {
            Object obj3 = this.f26549a[iP];
            if (Objects.equal(obj3, obj2)) {
                return obj2;
            }
            C(iP, obj2, z10);
            return obj3;
        }
        int i10 = this.f26558k;
        int iD2 = s3.d(obj2);
        int iN = n(obj2, iD2);
        if (!z10) {
            Preconditions.checkArgument(iN == -1, "Key already present: %s", obj2);
        } else if (iN != -1) {
            i10 = this.f26559l[iN];
            z(iN, iD2);
        }
        j(this.f26551c + 1);
        Object[] objArr = this.f26549a;
        int i11 = this.f26551c;
        objArr[i11] = obj2;
        this.f26550b[i11] = obj;
        s(i11, iD2);
        t(this.f26551c, iD);
        int i12 = i10 == -2 ? this.f26557j : this.f26560m[i10];
        E(i10, this.f26551c);
        E(this.f26551c, i12);
        this.f26551c++;
        this.f26552e++;
        return null;
    }

    void x(int i10) {
        z(i10, s3.d(this.f26549a[i10]));
    }

    void z(int i10, int i11) {
        y(i10, i11, s3.d(this.f26550b[i10]));
    }

    public static <K, V> HashBiMap<K, V> create(int i10) {
        return new HashBiMap<>(i10);
    }

    @Override // java.util.AbstractMap, java.util.Map, com.google.common.collect.k
    public Set<V> values() {
        Set<V> set = this.f26562o;
        if (set != null) {
            return set;
        }
        f fVar = new f();
        this.f26562o = fVar;
        return fVar;
    }

    public static <K, V> HashBiMap<K, V> create(Map<? extends K, ? extends V> map) {
        HashBiMap<K, V> hashBiMapCreate = create(map.size());
        hashBiMapCreate.putAll(map);
        return hashBiMapCreate;
    }
}
