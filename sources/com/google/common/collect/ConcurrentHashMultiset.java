package com.google.common.collect;

import com.google.common.base.Preconditions;
import com.google.common.collect.a5;
import com.google.common.collect.d;
import com.google.common.collect.q4;
import com.google.common.math.IntMath;
import com.google.common.primitives.Ints;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes6.dex */
public final class ConcurrentHashMultiset<E> extends com.google.common.collect.d implements Serializable {
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final transient ConcurrentMap f26505c;

    class a extends o3 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Set f26506a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ConcurrentHashMultiset f26507b;

        a(ConcurrentHashMultiset concurrentHashMultiset, Set set) {
            this.f26506a = set;
            this.f26507b = concurrentHashMultiset;
        }

        @Override // com.google.common.collect.d3, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return obj != null && Collections2.f(this.f26506a, obj);
        }

        @Override // com.google.common.collect.d3, java.util.Collection, java.util.Set
        public boolean containsAll(Collection<?> collection) {
            return f(collection);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.common.collect.m3
        /* JADX INFO: renamed from: j */
        public Set d() {
            return this.f26506a;
        }

        @Override // com.google.common.collect.d3, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            return obj != null && Collections2.g(this.f26506a, obj);
        }

        @Override // com.google.common.collect.d3, java.util.Collection, java.util.Set
        public boolean removeAll(Collection<?> collection) {
            return k(collection);
        }
    }

    class b extends AbstractIterator {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Iterator f26508c;

        b() {
            this.f26508c = ConcurrentHashMultiset.this.f26505c.entrySet().iterator();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.common.collect.AbstractIterator
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public q4.a computeNext() {
            while (this.f26508c.hasNext()) {
                Map.Entry entry = (Map.Entry) this.f26508c.next();
                int i10 = ((AtomicInteger) entry.getValue()).get();
                if (i10 != 0) {
                    return Multisets.immutableEntry(entry.getKey(), i10);
                }
            }
            return (q4.a) a();
        }
    }

    class c extends f3 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private q4.a f26510a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Iterator f26511b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ ConcurrentHashMultiset f26512c;

        c(ConcurrentHashMultiset concurrentHashMultiset, Iterator it) {
            this.f26511b = it;
            this.f26512c = concurrentHashMultiset;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.common.collect.m3
        public Iterator d() {
            return this.f26511b;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.common.collect.f3, java.util.Iterator
        public void remove() {
            Preconditions.checkState(this.f26510a != null, "no calls to next() since the last call to remove()");
            this.f26512c.setCount(this.f26510a.getElement(), 0);
            this.f26510a = null;
        }

        @Override // com.google.common.collect.f3, java.util.Iterator
        public q4.a next() {
            q4.a aVar = (q4.a) super.next();
            this.f26510a = aVar;
            return aVar;
        }
    }

    private class d extends d.b {
        private d() {
            super();
        }

        private List e() {
            ArrayList arrayListNewArrayListWithExpectedSize = Lists.newArrayListWithExpectedSize(size());
            Iterators.addAll(arrayListNewArrayListWithExpectedSize, iterator());
            return arrayListNewArrayListWithExpectedSize;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.d.b, com.google.common.collect.Multisets.i
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public ConcurrentHashMultiset c() {
            return ConcurrentHashMultiset.this;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public Object[] toArray() {
            return e().toArray();
        }

        /* synthetic */ d(ConcurrentHashMultiset concurrentHashMultiset, a aVar) {
            this();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public <T> T[] toArray(T[] tArr) {
            return (T[]) e().toArray(tArr);
        }
    }

    private static class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final a5.b f26514a = a5.a(ConcurrentHashMultiset.class, "countMap");
    }

    ConcurrentHashMultiset(ConcurrentMap concurrentMap) {
        Preconditions.checkArgument(concurrentMap.isEmpty(), "the backing map (%s) must be empty", concurrentMap);
        this.f26505c = concurrentMap;
    }

    public static <E> ConcurrentHashMultiset<E> create() {
        return new ConcurrentHashMultiset<>(new ConcurrentHashMap());
    }

    /* JADX WARN: Multi-variable type inference failed */
    private List k() {
        ArrayList arrayListNewArrayListWithExpectedSize = Lists.newArrayListWithExpectedSize(size());
        for (q4.a aVar : entrySet()) {
            Object element = aVar.getElement();
            for (int count = aVar.getCount(); count > 0; count--) {
                arrayListNewArrayListWithExpectedSize.add(element);
            }
        }
        return arrayListNewArrayListWithExpectedSize;
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        Object object = objectInputStream.readObject();
        Objects.requireNonNull(object);
        e.f26514a.b(this, (ConcurrentMap) object);
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeObject(this.f26505c);
    }

    @Override // com.google.common.collect.d, com.google.common.collect.q4
    public int add(E e10, int i10) {
        AtomicInteger atomicInteger;
        int i11;
        AtomicInteger atomicInteger2;
        Preconditions.checkNotNull(e10);
        if (i10 == 0) {
            return count(e10);
        }
        l2.d(i10, "occurrences");
        do {
            atomicInteger = (AtomicInteger) Maps.G(this.f26505c, e10);
            if (atomicInteger == null && (atomicInteger = (AtomicInteger) this.f26505c.putIfAbsent(e10, new AtomicInteger(i10))) == null) {
                return 0;
            }
            do {
                i11 = atomicInteger.get();
                if (i11 == 0) {
                    atomicInteger2 = new AtomicInteger(i10);
                    if (this.f26505c.putIfAbsent(e10, atomicInteger2) == null) {
                        break;
                    }
                } else {
                    try {
                    } catch (ArithmeticException unused) {
                        throw new IllegalArgumentException("Overflow adding " + i10 + " occurrences to a count of " + i11);
                    }
                }
            } while (!atomicInteger.compareAndSet(i11, IntMath.checkedAdd(i11, i10)));
            return i11;
        } while (!this.f26505c.replace(e10, atomicInteger, atomicInteger2));
        return 0;
    }

    @Override // com.google.common.collect.d, java.util.AbstractCollection, java.util.Collection
    public void clear() {
        this.f26505c.clear();
    }

    @Override // com.google.common.collect.d, java.util.AbstractCollection, java.util.Collection, com.google.common.collect.q4
    public /* bridge */ /* synthetic */ boolean contains(Object obj) {
        return super.contains(obj);
    }

    @Override // com.google.common.collect.d, com.google.common.collect.q4
    public int count(Object obj) {
        AtomicInteger atomicInteger = (AtomicInteger) Maps.G(this.f26505c, obj);
        if (atomicInteger == null) {
            return 0;
        }
        return atomicInteger.get();
    }

    @Override // com.google.common.collect.d
    @Deprecated
    public Set<q4.a> createEntrySet() {
        return new d(this, null);
    }

    @Override // com.google.common.collect.d
    Set d() {
        return new a(this, this.f26505c.keySet());
    }

    @Override // com.google.common.collect.d, com.google.common.collect.q4
    public /* bridge */ /* synthetic */ Set elementSet() {
        return super.elementSet();
    }

    @Override // com.google.common.collect.d, com.google.common.collect.q4
    public /* bridge */ /* synthetic */ Set entrySet() {
        return super.entrySet();
    }

    @Override // com.google.common.collect.d
    int g() {
        return this.f26505c.size();
    }

    @Override // com.google.common.collect.d
    Iterator h() {
        throw new AssertionError("should never be called");
    }

    @Override // com.google.common.collect.d
    Iterator i() {
        return new c(this, new b());
    }

    @Override // com.google.common.collect.d, java.util.AbstractCollection, java.util.Collection
    public boolean isEmpty() {
        return this.f26505c.isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, com.google.common.collect.q4
    public Iterator<E> iterator() {
        return Multisets.h(this);
    }

    @Override // com.google.common.collect.d, com.google.common.collect.q4
    public int remove(Object obj, int i10) {
        int i11;
        int iMax;
        if (i10 == 0) {
            return count(obj);
        }
        l2.d(i10, "occurrences");
        AtomicInteger atomicInteger = (AtomicInteger) Maps.G(this.f26505c, obj);
        if (atomicInteger == null) {
            return 0;
        }
        do {
            i11 = atomicInteger.get();
            if (i11 == 0) {
                return 0;
            }
            iMax = Math.max(0, i11 - i10);
        } while (!atomicInteger.compareAndSet(i11, iMax));
        if (iMax == 0) {
            this.f26505c.remove(obj, atomicInteger);
        }
        return i11;
    }

    public boolean removeExactly(Object obj, int i10) {
        int i11;
        int i12;
        if (i10 == 0) {
            return true;
        }
        l2.d(i10, "occurrences");
        AtomicInteger atomicInteger = (AtomicInteger) Maps.G(this.f26505c, obj);
        if (atomicInteger == null) {
            return false;
        }
        do {
            i11 = atomicInteger.get();
            if (i11 < i10) {
                return false;
            }
            i12 = i11 - i10;
        } while (!atomicInteger.compareAndSet(i11, i12));
        if (i12 == 0) {
            this.f26505c.remove(obj, atomicInteger);
        }
        return true;
    }

    @Override // com.google.common.collect.d, com.google.common.collect.q4
    public int setCount(E e10, int i10) {
        AtomicInteger atomicInteger;
        int i11;
        AtomicInteger atomicInteger2;
        Preconditions.checkNotNull(e10);
        l2.b(i10, "count");
        do {
            atomicInteger = (AtomicInteger) Maps.G(this.f26505c, e10);
            if (atomicInteger == null && (i10 == 0 || (atomicInteger = (AtomicInteger) this.f26505c.putIfAbsent(e10, new AtomicInteger(i10))) == null)) {
                return 0;
            }
            do {
                i11 = atomicInteger.get();
                if (i11 == 0) {
                    if (i10 != 0) {
                        atomicInteger2 = new AtomicInteger(i10);
                        if (this.f26505c.putIfAbsent(e10, atomicInteger2) == null) {
                            break;
                        }
                    } else {
                        return 0;
                    }
                }
            } while (!atomicInteger.compareAndSet(i11, i10));
            if (i10 == 0) {
                this.f26505c.remove(e10, atomicInteger);
            }
            return i11;
        } while (!this.f26505c.replace(e10, atomicInteger, atomicInteger2));
        return 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, com.google.common.collect.q4
    public int size() {
        Iterator<E> it = this.f26505c.values().iterator();
        long j10 = 0;
        while (it.hasNext()) {
            j10 += (long) ((AtomicInteger) it.next()).get();
        }
        return Ints.saturatedCast(j10);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public Object[] toArray() {
        return k().toArray();
    }

    public static <E> ConcurrentHashMultiset<E> create(Iterable<? extends E> iterable) {
        ConcurrentHashMultiset<E> concurrentHashMultisetCreate = create();
        Iterables.addAll(concurrentHashMultisetCreate, iterable);
        return concurrentHashMultisetCreate;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public <T> T[] toArray(T[] tArr) {
        return (T[]) k().toArray(tArr);
    }

    public static <E> ConcurrentHashMultiset<E> create(ConcurrentMap<E, AtomicInteger> concurrentMap) {
        return new ConcurrentHashMultiset<>(concurrentMap);
    }

    @Override // com.google.common.collect.d, com.google.common.collect.q4
    public boolean setCount(E e10, int i10, int i11) {
        Preconditions.checkNotNull(e10);
        l2.b(i10, "oldCount");
        l2.b(i11, "newCount");
        AtomicInteger atomicInteger = (AtomicInteger) Maps.G(this.f26505c, e10);
        if (atomicInteger == null) {
            if (i10 != 0) {
                return false;
            }
            return i11 == 0 || this.f26505c.putIfAbsent(e10, new AtomicInteger(i11)) == null;
        }
        int i12 = atomicInteger.get();
        if (i12 == i10) {
            if (i12 == 0) {
                if (i11 == 0) {
                    this.f26505c.remove(e10, atomicInteger);
                    return true;
                }
                AtomicInteger atomicInteger2 = new AtomicInteger(i11);
                return this.f26505c.putIfAbsent(e10, atomicInteger2) == null || this.f26505c.replace(e10, atomicInteger, atomicInteger2);
            }
            if (atomicInteger.compareAndSet(i12, i11)) {
                if (i11 == 0) {
                    this.f26505c.remove(e10, atomicInteger);
                }
                return true;
            }
        }
        return false;
    }
}
