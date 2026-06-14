package io.odeeo.internal.w0;

import io.odeeo.internal.w0.c2.i;
import io.odeeo.internal.w0.c2.n;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.util.AbstractCollection;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes10.dex */
public class c2<K, V, E extends i<K, V, E>, S extends n<K, V, E, S>> extends AbstractMap<K, V> implements ConcurrentMap<K, V>, Serializable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final c0<Object, Object, e> f75592j = new a();
    private static final long serialVersionUID = 5;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final transient int f75593a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final transient int f75594b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final transient n<K, V, E, S>[] f75595c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f75596d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final io.odeeo.internal.v0.i<Object> f75597e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final transient j<K, V, E, S> f75598f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public transient Set<K> f75599g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public transient Collection<V> f75600h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public transient Set<Map.Entry<K, V>> f75601i;

    public static class a implements c0<Object, Object, e> {
        @Override // io.odeeo.internal.w0.c2.c0
        public void clear() {
        }

        @Override // io.odeeo.internal.w0.c2.c0
        public c0<Object, Object, e> copyFor(ReferenceQueue<Object> referenceQueue, e eVar) {
            return this;
        }

        @Override // io.odeeo.internal.w0.c2.c0
        public Object get() {
            return null;
        }

        @Override // io.odeeo.internal.w0.c2.c0
        public e getEntry() {
            return null;
        }
    }

    public static final class a0<K, V> extends n<K, V, z<K, V>, a0<K, V>> {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final ReferenceQueue<K> f75602h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final ReferenceQueue<V> f75603i;

        public a0(c2<K, V, z<K, V>, a0<K, V>> c2Var, int i10, int i11) {
            super(c2Var, i10, i11);
            this.f75602h = new ReferenceQueue<>();
            this.f75603i = new ReferenceQueue<>();
        }

        @Override // io.odeeo.internal.w0.c2.n
        public void c() {
            a(this.f75602h);
        }

        @Override // io.odeeo.internal.w0.c2.n
        public void d() {
            b(this.f75602h);
            c(this.f75603i);
        }

        public c0<K, V, z<K, V>> getWeakValueReferenceForTesting(i<K, V, ?> iVar) {
            return castForTesting((i) iVar).getValueReference();
        }

        @Override // io.odeeo.internal.w0.c2.n
        /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
        public a0<K, V> i() {
            return this;
        }

        public c0<K, V, z<K, V>> newWeakValueReferenceForTesting(i<K, V, ?> iVar, V v10) {
            return new d0(this.f75603i, v10, castForTesting((i) iVar));
        }

        public void setWeakValueReferenceForTesting(i<K, V, ?> iVar, c0<K, V, ? extends i<K, V, ?>> c0Var) {
            z<K, V> zVarCastForTesting = castForTesting((i) iVar);
            c0 c0Var2 = zVarCastForTesting.f75651c;
            zVarCastForTesting.f75651c = c0Var;
            c0Var2.clear();
        }

        public z<K, V> castForTesting(i<K, V, ?> iVar) {
            return (z) iVar;
        }
    }

    public static abstract class b<K, V> extends q0<K, V> implements Serializable {
        private static final long serialVersionUID = 3;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p f75604a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final p f75605b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final io.odeeo.internal.v0.i<Object> f75606c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final io.odeeo.internal.v0.i<Object> f75607d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f75608e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public transient ConcurrentMap<K, V> f75609f;

        public b(p pVar, p pVar2, io.odeeo.internal.v0.i<Object> iVar, io.odeeo.internal.v0.i<Object> iVar2, int i10, ConcurrentMap<K, V> concurrentMap) {
            this.f75604a = pVar;
            this.f75605b = pVar2;
            this.f75606c = iVar;
            this.f75607d = iVar2;
            this.f75608e = i10;
            this.f75609f = concurrentMap;
        }

        public b2 b(ObjectInputStream objectInputStream) throws IOException {
            return new b2().initialCapacity(objectInputStream.readInt()).a(this.f75604a).b(this.f75605b).a(this.f75606c).concurrencyLevel(this.f75608e);
        }

        @Override // io.odeeo.internal.w0.q0, io.odeeo.internal.w0.s0, io.odeeo.internal.w0.x0
        /* JADX INFO: renamed from: d */
        public ConcurrentMap<K, V> delegate() {
            return this.f75609f;
        }

        public void a(ObjectOutputStream objectOutputStream) throws IOException {
            objectOutputStream.writeInt(this.f75609f.size());
            for (Map.Entry<K, V> entry : this.f75609f.entrySet()) {
                objectOutputStream.writeObject(entry.getKey());
                objectOutputStream.writeObject(entry.getValue());
            }
            objectOutputStream.writeObject(null);
        }

        public void a(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
            while (true) {
                Object object = objectInputStream.readObject();
                if (object == null) {
                    return;
                }
                this.f75609f.put((K) object, (V) objectInputStream.readObject());
            }
        }
    }

    public interface b0<K, V, E extends i<K, V, E>> extends i<K, V, E> {
        void clearValue();

        @Override // io.odeeo.internal.w0.c2.i
        /* synthetic */ int getHash();

        @Override // io.odeeo.internal.w0.c2.i
        /* synthetic */ Object getKey();

        @Override // io.odeeo.internal.w0.c2.i
        /* synthetic */ i getNext();

        @Override // io.odeeo.internal.w0.c2.i
        /* synthetic */ Object getValue();

        c0<K, V, E> getValueReference();
    }

    public static abstract class c<K, V, E extends i<K, V, E>> implements i<K, V, E> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final K f75610a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f75611b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final E f75612c;

        public c(K k10, int i10, E e10) {
            this.f75610a = k10;
            this.f75611b = i10;
            this.f75612c = e10;
        }

        @Override // io.odeeo.internal.w0.c2.i
        public int getHash() {
            return this.f75611b;
        }

        @Override // io.odeeo.internal.w0.c2.i
        public K getKey() {
            return this.f75610a;
        }

        @Override // io.odeeo.internal.w0.c2.i
        public E getNext() {
            return this.f75612c;
        }

        @Override // io.odeeo.internal.w0.c2.i
        public abstract /* synthetic */ Object getValue();
    }

    public interface c0<K, V, E extends i<K, V, E>> {
        void clear();

        c0<K, V, E> copyFor(ReferenceQueue<V> referenceQueue, E e10);

        V get();

        E getEntry();
    }

    public static abstract class d<K, V, E extends i<K, V, E>> extends WeakReference<K> implements i<K, V, E> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f75613a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final E f75614b;

        public d(ReferenceQueue<K> referenceQueue, K k10, int i10, E e10) {
            super(k10, referenceQueue);
            this.f75613a = i10;
            this.f75614b = e10;
        }

        @Override // io.odeeo.internal.w0.c2.i
        public int getHash() {
            return this.f75613a;
        }

        @Override // io.odeeo.internal.w0.c2.i
        public K getKey() {
            return get();
        }

        @Override // io.odeeo.internal.w0.c2.i
        public E getNext() {
            return this.f75614b;
        }

        @Override // io.odeeo.internal.w0.c2.i
        public abstract /* synthetic */ Object getValue();
    }

    public static final class d0<K, V, E extends i<K, V, E>> extends WeakReference<V> implements c0<K, V, E> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final E f75615a;

        public d0(ReferenceQueue<V> referenceQueue, V v10, E e10) {
            super(v10, referenceQueue);
            this.f75615a = e10;
        }

        @Override // io.odeeo.internal.w0.c2.c0
        public c0<K, V, E> copyFor(ReferenceQueue<V> referenceQueue, E e10) {
            return new d0(referenceQueue, get(), e10);
        }

        @Override // io.odeeo.internal.w0.c2.c0
        public E getEntry() {
            return this.f75615a;
        }
    }

    public static final class e implements i<Object, Object, e> {
        public e() {
            throw new AssertionError();
        }

        @Override // io.odeeo.internal.w0.c2.i
        public int getHash() {
            throw new AssertionError();
        }

        @Override // io.odeeo.internal.w0.c2.i
        public Object getKey() {
            throw new AssertionError();
        }

        @Override // io.odeeo.internal.w0.c2.i
        public Object getValue() {
            throw new AssertionError();
        }

        @Override // io.odeeo.internal.w0.c2.i
        public e getNext() {
            throw new AssertionError();
        }
    }

    public final class e0 extends io.odeeo.internal.w0.f<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final K f75616a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public V f75617b;

        public e0(K k10, V v10) {
            this.f75616a = k10;
            this.f75617b = v10;
        }

        @Override // io.odeeo.internal.w0.f, java.util.Map.Entry
        public boolean equals(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            return this.f75616a.equals(entry.getKey()) && this.f75617b.equals(entry.getValue());
        }

        @Override // io.odeeo.internal.w0.f, java.util.Map.Entry
        public K getKey() {
            return this.f75616a;
        }

        @Override // io.odeeo.internal.w0.f, java.util.Map.Entry
        public V getValue() {
            return this.f75617b;
        }

        @Override // io.odeeo.internal.w0.f, java.util.Map.Entry
        public int hashCode() {
            return this.f75616a.hashCode() ^ this.f75617b.hashCode();
        }

        @Override // io.odeeo.internal.w0.f, java.util.Map.Entry
        public V setValue(V v10) {
            V v11 = (V) c2.this.put(this.f75616a, v10);
            this.f75617b = v10;
            return v11;
        }
    }

    public final class f extends c2<K, V, E, S>.h<Map.Entry<K, V>> {
        public f() {
            super();
        }

        @Override // io.odeeo.internal.w0.c2.h, java.util.Iterator
        public Map.Entry<K, V> next() {
            return b();
        }
    }

    public final class g extends m<Map.Entry<K, V>> {
        public g() {
            super(null);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            c2.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            Map.Entry entry;
            Object key;
            Object obj2;
            return (obj instanceof Map.Entry) && (key = (entry = (Map.Entry) obj).getKey()) != null && (obj2 = c2.this.get(key)) != null && c2.this.b().equivalent(entry.getValue(), obj2);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean isEmpty() {
            return c2.this.isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Map.Entry<K, V>> iterator() {
            return new f();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            Map.Entry entry;
            Object key;
            return (obj instanceof Map.Entry) && (key = (entry = (Map.Entry) obj).getKey()) != null && c2.this.remove(key, entry.getValue());
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return c2.this.size();
        }
    }

    public interface i<K, V, E extends i<K, V, E>> {
        int getHash();

        K getKey();

        E getNext();

        V getValue();
    }

    public interface j<K, V, E extends i<K, V, E>, S extends n<K, V, E, S>> {
        E copy(S s10, E e10, E e11);

        p keyStrength();

        E newEntry(S s10, K k10, int i10, E e10);

        S newSegment(c2<K, V, E, S> c2Var, int i10, int i11);

        void setValue(S s10, E e10, V v10);

        p valueStrength();
    }

    public final class k extends c2<K, V, E, S>.h<K> {
        public k() {
            super();
        }

        @Override // io.odeeo.internal.w0.c2.h, java.util.Iterator
        public K next() {
            return b().getKey();
        }
    }

    public final class l extends m<K> {
        public l() {
            super(null);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            c2.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return c2.this.containsKey(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean isEmpty() {
            return c2.this.isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<K> iterator() {
            return new k();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            return c2.this.remove(obj) != null;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return c2.this.size();
        }
    }

    public static abstract class m<E> extends AbstractSet<E> {
        public m() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public Object[] toArray() {
            return c2.b(this).toArray();
        }

        public /* synthetic */ m(a aVar) {
            this();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public <T> T[] toArray(T[] tArr) {
            return (T[]) c2.b(this).toArray(tArr);
        }
    }

    public static abstract class n<K, V, E extends i<K, V, E>, S extends n<K, V, E, S>> extends ReentrantLock {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final c2<K, V, E, S> f75631a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public volatile int f75632b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f75633c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f75634d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public volatile AtomicReferenceArray<E> f75635e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f75636f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final AtomicInteger f75637g = new AtomicInteger();

        public n(c2<K, V, E, S> c2Var, int i10, int i11) {
            this.f75631a = c2Var;
            this.f75636f = i11;
            a(b(i10));
        }

        public void a(E e10, V v10) {
            this.f75631a.f75598f.setValue(i(), e10, v10);
        }

        public AtomicReferenceArray<E> b(int i10) {
            return new AtomicReferenceArray<>(i10);
        }

        public void c() {
        }

        public void d() {
        }

        public V e(Object obj, int i10) {
            lock();
            try {
                f();
                AtomicReferenceArray<E> atomicReferenceArray = this.f75635e;
                int length = (atomicReferenceArray.length() - 1) & i10;
                E e10 = atomicReferenceArray.get(length);
                for (i next = e10; next != null; next = next.getNext()) {
                    Object key = next.getKey();
                    if (next.getHash() == i10 && key != null && this.f75631a.f75597e.equivalent(obj, key)) {
                        V v10 = (V) next.getValue();
                        if (v10 == null && !b(next)) {
                            return null;
                        }
                        this.f75633c++;
                        i iVarB = b(e10, next);
                        int i11 = this.f75632b - 1;
                        atomicReferenceArray.set(length, (E) iVarB);
                        this.f75632b = i11;
                        return v10;
                    }
                }
                return null;
            } finally {
                unlock();
            }
        }

        public void f() {
            h();
        }

        public void g() {
            h();
        }

        public void h() {
            if (tryLock()) {
                try {
                    d();
                    this.f75637g.set(0);
                } finally {
                    unlock();
                }
            }
        }

        public abstract S i();

        public void j() {
            if (tryLock()) {
                try {
                    d();
                } finally {
                    unlock();
                }
            }
        }

        public E a(E e10, E e11) {
            return (E) this.f75631a.f75598f.copy(i(), e10, e11);
        }

        public void b(ReferenceQueue<K> referenceQueue) {
            int i10 = 0;
            do {
                Reference<? extends K> referencePoll = referenceQueue.poll();
                if (referencePoll == null) {
                    return;
                }
                this.f75631a.b((i) referencePoll);
                i10++;
            } while (i10 != 16);
        }

        public void c(ReferenceQueue<V> referenceQueue) {
            int i10 = 0;
            do {
                Reference<? extends V> referencePoll = referenceQueue.poll();
                if (referencePoll == null) {
                    return;
                }
                this.f75631a.a((c0) referencePoll);
                i10++;
            } while (i10 != 16);
        }

        public E d(Object obj, int i10) {
            return (E) c(obj, i10);
        }

        public void a(AtomicReferenceArray<E> atomicReferenceArray) {
            int length = (atomicReferenceArray.length() * 3) / 4;
            this.f75634d = length;
            if (length == this.f75636f) {
                this.f75634d = length + 1;
            }
            this.f75635e = atomicReferenceArray;
        }

        public V b(Object obj, int i10) {
            try {
                i iVarD = d(obj, i10);
                if (iVarD == null) {
                    e();
                    return null;
                }
                V v10 = (V) iVarD.getValue();
                if (v10 == null) {
                    j();
                }
                return v10;
            } finally {
                e();
            }
        }

        public E c(Object obj, int i10) {
            if (this.f75632b == 0) {
                return null;
            }
            for (E e10 = (E) a(i10); e10 != null; e10 = (E) e10.getNext()) {
                if (e10.getHash() == i10) {
                    Object key = e10.getKey();
                    if (key == null) {
                        j();
                    } else if (this.f75631a.f75597e.equivalent(obj, key)) {
                        return e10;
                    }
                }
            }
            return null;
        }

        public <T> void a(ReferenceQueue<T> referenceQueue) {
            while (referenceQueue.poll() != null) {
            }
        }

        public E a(int i10) {
            return this.f75635e.get(i10 & (r0.length() - 1));
        }

        public boolean a(Object obj, int i10) {
            try {
                boolean z10 = false;
                if (this.f75632b == 0) {
                    return false;
                }
                i iVarD = d(obj, i10);
                if (iVarD != null) {
                    if (iVarD.getValue() != null) {
                        z10 = true;
                    }
                }
                return z10;
            } finally {
                e();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public void b() {
            AtomicReferenceArray<E> atomicReferenceArray = this.f75635e;
            int length = atomicReferenceArray.length();
            if (length >= 1073741824) {
                return;
            }
            int i10 = this.f75632b;
            AtomicReferenceArray<E> atomicReferenceArrayB = b(length << 1);
            this.f75634d = (atomicReferenceArrayB.length() * 3) / 4;
            int length2 = atomicReferenceArrayB.length() - 1;
            for (int i11 = 0; i11 < length; i11++) {
                E next = atomicReferenceArray.get(i11);
                if (next != null) {
                    i next2 = next.getNext();
                    int hash = next.getHash() & length2;
                    if (next2 == null) {
                        atomicReferenceArrayB.set(hash, next);
                    } else {
                        i iVar = next;
                        while (next2 != null) {
                            int hash2 = next2.getHash() & length2;
                            if (hash2 != hash) {
                                iVar = next2;
                                hash = hash2;
                            }
                            next2 = next2.getNext();
                        }
                        atomicReferenceArrayB.set(hash, iVar);
                        while (next != iVar) {
                            int hash3 = next.getHash() & length2;
                            i iVarA = a(next, (i) atomicReferenceArrayB.get(hash3));
                            if (iVarA != null) {
                                atomicReferenceArrayB.set(hash3, iVarA);
                            } else {
                                i10--;
                            }
                            next = next.getNext();
                        }
                    }
                }
            }
            this.f75635e = atomicReferenceArrayB;
            this.f75632b = i10;
        }

        public V a(K k10, int i10, V v10, boolean z10) {
            lock();
            try {
                f();
                int i11 = this.f75632b + 1;
                if (i11 > this.f75634d) {
                    b();
                    i11 = this.f75632b + 1;
                }
                AtomicReferenceArray<E> atomicReferenceArray = this.f75635e;
                int length = (atomicReferenceArray.length() - 1) & i10;
                E e10 = atomicReferenceArray.get(length);
                for (i next = e10; next != null; next = next.getNext()) {
                    Object key = next.getKey();
                    if (next.getHash() == i10 && key != null && this.f75631a.f75597e.equivalent(k10, key)) {
                        V v11 = (V) next.getValue();
                        if (v11 == null) {
                            this.f75633c++;
                            a(next, v10);
                            this.f75632b = this.f75632b;
                            unlock();
                            return null;
                        }
                        if (z10) {
                            unlock();
                            return v11;
                        }
                        this.f75633c++;
                        a(next, v10);
                        unlock();
                        return v11;
                    }
                }
                this.f75633c++;
                i iVarNewEntry = this.f75631a.f75598f.newEntry(i(), k10, i10, e10);
                a(iVarNewEntry, v10);
                atomicReferenceArray.set(length, (E) iVarNewEntry);
                this.f75632b = i11;
                unlock();
                return null;
            } catch (Throwable th) {
                unlock();
                throw th;
            }
        }

        public void e() {
            if ((this.f75637g.incrementAndGet() & 63) == 0) {
                g();
            }
        }

        public V b(K k10, int i10, V v10) {
            lock();
            try {
                f();
                AtomicReferenceArray<E> atomicReferenceArray = this.f75635e;
                int length = (atomicReferenceArray.length() - 1) & i10;
                E e10 = atomicReferenceArray.get(length);
                for (i next = e10; next != null; next = next.getNext()) {
                    Object key = next.getKey();
                    if (next.getHash() == i10 && key != null && this.f75631a.f75597e.equivalent(k10, key)) {
                        V v11 = (V) next.getValue();
                        if (v11 == null) {
                            if (b(next)) {
                                this.f75633c++;
                                i iVarB = b(e10, next);
                                int i11 = this.f75632b - 1;
                                atomicReferenceArray.set(length, (E) iVarB);
                                this.f75632b = i11;
                            }
                            return null;
                        }
                        this.f75633c++;
                        a(next, v10);
                        return v11;
                    }
                }
                return null;
            } finally {
                unlock();
            }
        }

        public boolean a(K k10, int i10, V v10, V v11) {
            lock();
            try {
                f();
                AtomicReferenceArray<E> atomicReferenceArray = this.f75635e;
                int length = (atomicReferenceArray.length() - 1) & i10;
                E e10 = atomicReferenceArray.get(length);
                for (i next = e10; next != null; next = next.getNext()) {
                    Object key = next.getKey();
                    if (next.getHash() == i10 && key != null && this.f75631a.f75597e.equivalent(k10, key)) {
                        Object value = next.getValue();
                        if (value == null) {
                            if (b(next)) {
                                this.f75633c++;
                                i iVarB = b(e10, next);
                                int i11 = this.f75632b - 1;
                                atomicReferenceArray.set(length, (E) iVarB);
                                this.f75632b = i11;
                            }
                            return false;
                        }
                        if (!this.f75631a.b().equivalent(v10, value)) {
                            return false;
                        }
                        this.f75633c++;
                        a(next, v11);
                        return true;
                    }
                }
                return false;
            } finally {
                unlock();
            }
        }

        public E b(E e10, E e11) {
            int i10 = this.f75632b;
            E e12 = (E) e11.getNext();
            while (e10 != e11) {
                i iVarA = a((i) e10, (i) e12);
                if (iVarA != null) {
                    e12 = (E) iVarA;
                } else {
                    i10--;
                }
                e10 = (E) e10.getNext();
            }
            this.f75632b = i10;
            return e12;
        }

        public static <K, V, E extends i<K, V, E>> boolean b(E e10) {
            return e10.getValue() == null;
        }

        /* JADX WARN: Code restructure failed: missing block: B:12:0x003d, code lost:
        
            if (r8.f75631a.b().equivalent(r11, r4.getValue()) == false) goto L14;
         */
        /* JADX WARN: Code restructure failed: missing block: B:13:0x003f, code lost:
        
            r5 = true;
         */
        /* JADX WARN: Code restructure failed: missing block: B:15:0x0045, code lost:
        
            if (b(r4) == false) goto L21;
         */
        /* JADX WARN: Code restructure failed: missing block: B:16:0x0047, code lost:
        
            r8.f75633c++;
            r9 = b(r3, r4);
            r10 = r8.f75632b - 1;
            r0.set(r1, (E) r9);
            r8.f75632b = r10;
         */
        /* JADX WARN: Code restructure failed: missing block: B:18:0x005b, code lost:
        
            return r5;
         */
        /* JADX WARN: Code restructure failed: missing block: B:22:0x0061, code lost:
        
            return false;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public boolean a(java.lang.Object r9, int r10, java.lang.Object r11) {
            /*
                r8 = this;
                r8.lock()
                r8.f()     // Catch: java.lang.Throwable -> L5c
                java.util.concurrent.atomic.AtomicReferenceArray<E extends io.odeeo.internal.w0.c2$i<K, V, E>> r0 = r8.f75635e     // Catch: java.lang.Throwable -> L5c
                int r1 = r0.length()     // Catch: java.lang.Throwable -> L5c
                r2 = 1
                int r1 = r1 - r2
                r1 = r1 & r10
                java.lang.Object r3 = r0.get(r1)     // Catch: java.lang.Throwable -> L5c
                io.odeeo.internal.w0.c2$i r3 = (io.odeeo.internal.w0.c2.i) r3     // Catch: java.lang.Throwable -> L5c
                r4 = r3
            L16:
                r5 = 0
                if (r4 == 0) goto L67
                java.lang.Object r6 = r4.getKey()     // Catch: java.lang.Throwable -> L5c
                int r7 = r4.getHash()     // Catch: java.lang.Throwable -> L5c
                if (r7 != r10) goto L62
                if (r6 == 0) goto L62
                io.odeeo.internal.w0.c2<K, V, E extends io.odeeo.internal.w0.c2$i<K, V, E>, S extends io.odeeo.internal.w0.c2$n<K, V, E, S>> r7 = r8.f75631a     // Catch: java.lang.Throwable -> L5c
                io.odeeo.internal.v0.i<java.lang.Object> r7 = r7.f75597e     // Catch: java.lang.Throwable -> L5c
                boolean r6 = r7.equivalent(r9, r6)     // Catch: java.lang.Throwable -> L5c
                if (r6 == 0) goto L62
                java.lang.Object r9 = r4.getValue()     // Catch: java.lang.Throwable -> L5c
                io.odeeo.internal.w0.c2<K, V, E extends io.odeeo.internal.w0.c2$i<K, V, E>, S extends io.odeeo.internal.w0.c2$n<K, V, E, S>> r10 = r8.f75631a     // Catch: java.lang.Throwable -> L5c
                io.odeeo.internal.v0.i r10 = r10.b()     // Catch: java.lang.Throwable -> L5c
                boolean r9 = r10.equivalent(r11, r9)     // Catch: java.lang.Throwable -> L5c
                if (r9 == 0) goto L41
                r5 = r2
                goto L47
            L41:
                boolean r9 = b(r4)     // Catch: java.lang.Throwable -> L5c
                if (r9 == 0) goto L5e
            L47:
                int r9 = r8.f75633c     // Catch: java.lang.Throwable -> L5c
                int r9 = r9 + r2
                r8.f75633c = r9     // Catch: java.lang.Throwable -> L5c
                io.odeeo.internal.w0.c2$i r9 = r8.b(r3, r4)     // Catch: java.lang.Throwable -> L5c
                int r10 = r8.f75632b     // Catch: java.lang.Throwable -> L5c
                int r10 = r10 - r2
                r0.set(r1, r9)     // Catch: java.lang.Throwable -> L5c
                r8.f75632b = r10     // Catch: java.lang.Throwable -> L5c
                r8.unlock()
                return r5
            L5c:
                r9 = move-exception
                goto L6b
            L5e:
                r8.unlock()
                return r5
            L62:
                io.odeeo.internal.w0.c2$i r4 = r4.getNext()     // Catch: java.lang.Throwable -> L5c
                goto L16
            L67:
                r8.unlock()
                return r5
            L6b:
                r8.unlock()
                throw r9
            */
            throw new UnsupportedOperationException("Method not decompiled: io.odeeo.internal.w0.c2.n.a(java.lang.Object, int, java.lang.Object):boolean");
        }

        public void a() {
            if (this.f75632b != 0) {
                lock();
                try {
                    AtomicReferenceArray<E> atomicReferenceArray = this.f75635e;
                    for (int i10 = 0; i10 < atomicReferenceArray.length(); i10++) {
                        atomicReferenceArray.set(i10, null);
                    }
                    c();
                    this.f75637g.set(0);
                    this.f75633c++;
                    this.f75632b = 0;
                    unlock();
                } catch (Throwable th) {
                    unlock();
                    throw th;
                }
            }
        }

        public boolean a(E e10, int i10) {
            lock();
            try {
                AtomicReferenceArray<E> atomicReferenceArray = this.f75635e;
                int length = i10 & (atomicReferenceArray.length() - 1);
                E e11 = atomicReferenceArray.get(length);
                for (i next = e11; next != null; next = next.getNext()) {
                    if (next == e10) {
                        this.f75633c++;
                        i iVarB = b(e11, next);
                        int i11 = this.f75632b - 1;
                        atomicReferenceArray.set(length, (E) iVarB);
                        this.f75632b = i11;
                        return true;
                    }
                }
                unlock();
                return false;
            } finally {
                unlock();
            }
        }

        public boolean a(K k10, int i10, c0<K, V, E> c0Var) {
            lock();
            try {
                AtomicReferenceArray<E> atomicReferenceArray = this.f75635e;
                int length = (atomicReferenceArray.length() - 1) & i10;
                E e10 = atomicReferenceArray.get(length);
                for (i next = e10; next != null; next = next.getNext()) {
                    Object key = next.getKey();
                    if (next.getHash() == i10 && key != null && this.f75631a.f75597e.equivalent(k10, key)) {
                        if (((b0) next).getValueReference() != c0Var) {
                            return false;
                        }
                        this.f75633c++;
                        i iVarB = b(e10, next);
                        int i11 = this.f75632b - 1;
                        atomicReferenceArray.set(length, (E) iVarB);
                        this.f75632b = i11;
                        return true;
                    }
                }
                return false;
            } finally {
                unlock();
            }
        }

        public V a(E e10) {
            if (e10.getKey() == null) {
                j();
                return null;
            }
            V v10 = (V) e10.getValue();
            if (v10 != null) {
                return v10;
            }
            j();
            return null;
        }
    }

    public static final class o<K, V> extends b<K, V> {
        private static final long serialVersionUID = 3;

        public o(p pVar, p pVar2, io.odeeo.internal.v0.i<Object> iVar, io.odeeo.internal.v0.i<Object> iVar2, int i10, ConcurrentMap<K, V> concurrentMap) {
            super(pVar, pVar2, iVar, iVar2, i10, concurrentMap);
        }

        private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
            objectInputStream.defaultReadObject();
            this.f75609f = b(objectInputStream).makeMap();
            a(objectInputStream);
        }

        private Object readResolve() {
            return this.f75609f;
        }

        private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
            objectOutputStream.defaultWriteObject();
            a(objectOutputStream);
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static abstract class p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final p f75638a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final p f75639b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final /* synthetic */ p[] f75640c;

        public enum a extends p {
            public a(String str, int i10) {
                super(str, i10, null);
            }

            @Override // io.odeeo.internal.w0.c2.p
            public io.odeeo.internal.v0.i<Object> a() {
                return io.odeeo.internal.v0.i.equals();
            }
        }

        public enum b extends p {
            public b(String str, int i10) {
                super(str, i10, null);
            }

            @Override // io.odeeo.internal.w0.c2.p
            public io.odeeo.internal.v0.i<Object> a() {
                return io.odeeo.internal.v0.i.identity();
            }
        }

        static {
            a aVar = new a("STRONG", 0);
            f75638a = aVar;
            b bVar = new b("WEAK", 1);
            f75639b = bVar;
            f75640c = new p[]{aVar, bVar};
        }

        public p(String str, int i10) {
        }

        public static p valueOf(String str) {
            return (p) Enum.valueOf(p.class, str);
        }

        public static p[] values() {
            return (p[]) f75640c.clone();
        }

        public abstract io.odeeo.internal.v0.i<Object> a();

        public /* synthetic */ p(String str, int i10, a aVar) {
            this(str, i10);
        }
    }

    public static final class q<K, V> extends c<K, V, q<K, V>> implements u<K, V, q<K, V>> {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public volatile V f75641d;

        public static final class a<K, V> implements j<K, V, q<K, V>, r<K, V>> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final a<?, ?> f75642a = new a<>();

            public static <K, V> a<K, V> a() {
                return (a<K, V>) f75642a;
            }

            @Override // io.odeeo.internal.w0.c2.j
            public p keyStrength() {
                return p.f75638a;
            }

            @Override // io.odeeo.internal.w0.c2.j
            public p valueStrength() {
                return p.f75638a;
            }

            @Override // io.odeeo.internal.w0.c2.j
            public q<K, V> copy(r<K, V> rVar, q<K, V> qVar, q<K, V> qVar2) {
                return qVar.a((q) qVar2);
            }

            @Override // io.odeeo.internal.w0.c2.j
            public q<K, V> newEntry(r<K, V> rVar, K k10, int i10, q<K, V> qVar) {
                return new q<>(k10, i10, qVar);
            }

            @Override // io.odeeo.internal.w0.c2.j
            public r<K, V> newSegment(c2<K, V, q<K, V>, r<K, V>> c2Var, int i10, int i11) {
                return new r<>(c2Var, i10, i11);
            }

            @Override // io.odeeo.internal.w0.c2.j
            public void setValue(r<K, V> rVar, q<K, V> qVar, V v10) {
                qVar.a(v10);
            }
        }

        public q(K k10, int i10, q<K, V> qVar) {
            super(k10, i10, qVar);
            this.f75641d = null;
        }

        public void a(V v10) {
            this.f75641d = v10;
        }

        @Override // io.odeeo.internal.w0.c2.c, io.odeeo.internal.w0.c2.i
        public V getValue() {
            return this.f75641d;
        }

        public q<K, V> a(q<K, V> qVar) {
            q<K, V> qVar2 = new q<>(this.f75610a, this.f75611b, qVar);
            qVar2.f75641d = this.f75641d;
            return qVar2;
        }
    }

    public static final class r<K, V> extends n<K, V, q<K, V>, r<K, V>> {
        public r(c2<K, V, q<K, V>, r<K, V>> c2Var, int i10, int i11) {
            super(c2Var, i10, i11);
        }

        @Override // io.odeeo.internal.w0.c2.n
        /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
        public r<K, V> i() {
            return this;
        }

        public q<K, V> castForTesting(i<K, V, ?> iVar) {
            return (q) iVar;
        }
    }

    public static final class s<K, V> extends c<K, V, s<K, V>> implements b0<K, V, s<K, V>> {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public volatile c0<K, V, s<K, V>> f75643d;

        public static final class a<K, V> implements j<K, V, s<K, V>, t<K, V>> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final a<?, ?> f75644a = new a<>();

            public static <K, V> a<K, V> a() {
                return (a<K, V>) f75644a;
            }

            @Override // io.odeeo.internal.w0.c2.j
            public p keyStrength() {
                return p.f75638a;
            }

            @Override // io.odeeo.internal.w0.c2.j
            public p valueStrength() {
                return p.f75639b;
            }

            @Override // io.odeeo.internal.w0.c2.j
            public s<K, V> copy(t<K, V> tVar, s<K, V> sVar, s<K, V> sVar2) {
                if (n.b(sVar)) {
                    return null;
                }
                return sVar.a(tVar.f75645h, sVar2);
            }

            @Override // io.odeeo.internal.w0.c2.j
            public s<K, V> newEntry(t<K, V> tVar, K k10, int i10, s<K, V> sVar) {
                return new s<>(k10, i10, sVar);
            }

            @Override // io.odeeo.internal.w0.c2.j
            public t<K, V> newSegment(c2<K, V, s<K, V>, t<K, V>> c2Var, int i10, int i11) {
                return new t<>(c2Var, i10, i11);
            }

            @Override // io.odeeo.internal.w0.c2.j
            public void setValue(t<K, V> tVar, s<K, V> sVar, V v10) {
                sVar.a(v10, tVar.f75645h);
            }
        }

        public s(K k10, int i10, s<K, V> sVar) {
            super(k10, i10, sVar);
            this.f75643d = c2.a();
        }

        @Override // io.odeeo.internal.w0.c2.b0
        public void clearValue() {
            this.f75643d.clear();
        }

        @Override // io.odeeo.internal.w0.c2.c, io.odeeo.internal.w0.c2.i
        public V getValue() {
            return this.f75643d.get();
        }

        @Override // io.odeeo.internal.w0.c2.b0
        public c0<K, V, s<K, V>> getValueReference() {
            return this.f75643d;
        }

        public void a(V v10, ReferenceQueue<V> referenceQueue) {
            c0<K, V, s<K, V>> c0Var = this.f75643d;
            this.f75643d = new d0(referenceQueue, v10, this);
            c0Var.clear();
        }

        public s<K, V> a(ReferenceQueue<V> referenceQueue, s<K, V> sVar) {
            s<K, V> sVar2 = new s<>(this.f75610a, this.f75611b, sVar);
            sVar2.f75643d = this.f75643d.copyFor(referenceQueue, sVar2);
            return sVar2;
        }
    }

    public static final class t<K, V> extends n<K, V, s<K, V>, t<K, V>> {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final ReferenceQueue<V> f75645h;

        public t(c2<K, V, s<K, V>, t<K, V>> c2Var, int i10, int i11) {
            super(c2Var, i10, i11);
            this.f75645h = new ReferenceQueue<>();
        }

        @Override // io.odeeo.internal.w0.c2.n
        public void c() {
            a(this.f75645h);
        }

        @Override // io.odeeo.internal.w0.c2.n
        public void d() {
            c(this.f75645h);
        }

        public c0<K, V, s<K, V>> getWeakValueReferenceForTesting(i<K, V, ?> iVar) {
            return castForTesting((i) iVar).getValueReference();
        }

        @Override // io.odeeo.internal.w0.c2.n
        /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
        public t<K, V> i() {
            return this;
        }

        public c0<K, V, s<K, V>> newWeakValueReferenceForTesting(i<K, V, ?> iVar, V v10) {
            return new d0(this.f75645h, v10, castForTesting((i) iVar));
        }

        public void setWeakValueReferenceForTesting(i<K, V, ?> iVar, c0<K, V, ? extends i<K, V, ?>> c0Var) {
            s<K, V> sVarCastForTesting = castForTesting((i) iVar);
            c0 c0Var2 = sVarCastForTesting.f75643d;
            sVarCastForTesting.f75643d = c0Var;
            c0Var2.clear();
        }

        public s<K, V> castForTesting(i<K, V, ?> iVar) {
            return (s) iVar;
        }
    }

    public interface u<K, V, E extends i<K, V, E>> extends i<K, V, E> {
        @Override // io.odeeo.internal.w0.c2.i
        /* synthetic */ int getHash();

        @Override // io.odeeo.internal.w0.c2.i
        /* synthetic */ Object getKey();

        @Override // io.odeeo.internal.w0.c2.i
        /* synthetic */ i getNext();

        @Override // io.odeeo.internal.w0.c2.i
        /* synthetic */ Object getValue();
    }

    public final class v extends c2<K, V, E, S>.h<V> {
        public v() {
            super();
        }

        @Override // io.odeeo.internal.w0.c2.h, java.util.Iterator
        public V next() {
            return b().getValue();
        }
    }

    public final class w extends AbstractCollection<V> {
        public w() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            c2.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object obj) {
            return c2.this.containsValue(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean isEmpty() {
            return c2.this.isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator<V> iterator() {
            return new v();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return c2.this.size();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public Object[] toArray() {
            return c2.b(this).toArray();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public <T> T[] toArray(T[] tArr) {
            return (T[]) c2.b(this).toArray(tArr);
        }
    }

    public static final class x<K, V> extends d<K, V, x<K, V>> implements u<K, V, x<K, V>> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public volatile V f75648c;

        public static final class a<K, V> implements j<K, V, x<K, V>, y<K, V>> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final a<?, ?> f75649a = new a<>();

            public static <K, V> a<K, V> a() {
                return (a<K, V>) f75649a;
            }

            @Override // io.odeeo.internal.w0.c2.j
            public p keyStrength() {
                return p.f75639b;
            }

            @Override // io.odeeo.internal.w0.c2.j
            public p valueStrength() {
                return p.f75638a;
            }

            @Override // io.odeeo.internal.w0.c2.j
            public x<K, V> copy(y<K, V> yVar, x<K, V> xVar, x<K, V> xVar2) {
                if (xVar.getKey() == null) {
                    return null;
                }
                return xVar.a(yVar.f75650h, xVar2);
            }

            @Override // io.odeeo.internal.w0.c2.j
            public x<K, V> newEntry(y<K, V> yVar, K k10, int i10, x<K, V> xVar) {
                return new x<>(yVar.f75650h, k10, i10, xVar);
            }

            @Override // io.odeeo.internal.w0.c2.j
            public y<K, V> newSegment(c2<K, V, x<K, V>, y<K, V>> c2Var, int i10, int i11) {
                return new y<>(c2Var, i10, i11);
            }

            @Override // io.odeeo.internal.w0.c2.j
            public void setValue(y<K, V> yVar, x<K, V> xVar, V v10) {
                xVar.a(v10);
            }
        }

        public x(ReferenceQueue<K> referenceQueue, K k10, int i10, x<K, V> xVar) {
            super(referenceQueue, k10, i10, xVar);
            this.f75648c = null;
        }

        public void a(V v10) {
            this.f75648c = v10;
        }

        @Override // io.odeeo.internal.w0.c2.d, io.odeeo.internal.w0.c2.i
        public V getValue() {
            return this.f75648c;
        }

        public x<K, V> a(ReferenceQueue<K> referenceQueue, x<K, V> xVar) {
            x<K, V> xVar2 = new x<>(referenceQueue, getKey(), this.f75613a, xVar);
            xVar2.a(this.f75648c);
            return xVar2;
        }
    }

    public static final class y<K, V> extends n<K, V, x<K, V>, y<K, V>> {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final ReferenceQueue<K> f75650h;

        public y(c2<K, V, x<K, V>, y<K, V>> c2Var, int i10, int i11) {
            super(c2Var, i10, i11);
            this.f75650h = new ReferenceQueue<>();
        }

        @Override // io.odeeo.internal.w0.c2.n
        public void c() {
            a(this.f75650h);
        }

        @Override // io.odeeo.internal.w0.c2.n
        public void d() {
            b(this.f75650h);
        }

        @Override // io.odeeo.internal.w0.c2.n
        /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
        public y<K, V> i() {
            return this;
        }

        public x<K, V> castForTesting(i<K, V, ?> iVar) {
            return (x) iVar;
        }
    }

    public static final class z<K, V> extends d<K, V, z<K, V>> implements b0<K, V, z<K, V>> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public volatile c0<K, V, z<K, V>> f75651c;

        public static final class a<K, V> implements j<K, V, z<K, V>, a0<K, V>> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final a<?, ?> f75652a = new a<>();

            public static <K, V> a<K, V> a() {
                return (a<K, V>) f75652a;
            }

            @Override // io.odeeo.internal.w0.c2.j
            public p keyStrength() {
                return p.f75639b;
            }

            @Override // io.odeeo.internal.w0.c2.j
            public p valueStrength() {
                return p.f75639b;
            }

            @Override // io.odeeo.internal.w0.c2.j
            public z<K, V> copy(a0<K, V> a0Var, z<K, V> zVar, z<K, V> zVar2) {
                if (zVar.getKey() == null || n.b(zVar)) {
                    return null;
                }
                return zVar.a(a0Var.f75602h, a0Var.f75603i, zVar2);
            }

            @Override // io.odeeo.internal.w0.c2.j
            public z<K, V> newEntry(a0<K, V> a0Var, K k10, int i10, z<K, V> zVar) {
                return new z<>(a0Var.f75602h, k10, i10, zVar);
            }

            @Override // io.odeeo.internal.w0.c2.j
            public a0<K, V> newSegment(c2<K, V, z<K, V>, a0<K, V>> c2Var, int i10, int i11) {
                return new a0<>(c2Var, i10, i11);
            }

            @Override // io.odeeo.internal.w0.c2.j
            public void setValue(a0<K, V> a0Var, z<K, V> zVar, V v10) {
                zVar.a(v10, a0Var.f75603i);
            }
        }

        public z(ReferenceQueue<K> referenceQueue, K k10, int i10, z<K, V> zVar) {
            super(referenceQueue, k10, i10, zVar);
            this.f75651c = c2.a();
        }

        @Override // io.odeeo.internal.w0.c2.b0
        public void clearValue() {
            this.f75651c.clear();
        }

        @Override // io.odeeo.internal.w0.c2.d, io.odeeo.internal.w0.c2.i
        public V getValue() {
            return this.f75651c.get();
        }

        @Override // io.odeeo.internal.w0.c2.b0
        public c0<K, V, z<K, V>> getValueReference() {
            return this.f75651c;
        }

        public z<K, V> a(ReferenceQueue<K> referenceQueue, ReferenceQueue<V> referenceQueue2, z<K, V> zVar) {
            z<K, V> zVar2 = new z<>(referenceQueue, getKey(), this.f75613a, zVar);
            zVar2.f75651c = this.f75651c.copyFor(referenceQueue2, zVar2);
            return zVar2;
        }

        public void a(V v10, ReferenceQueue<V> referenceQueue) {
            c0<K, V, z<K, V>> c0Var = this.f75651c;
            this.f75651c = new d0(referenceQueue, v10, this);
            c0Var.clear();
        }
    }

    public c2(b2 b2Var, j<K, V, E, S> jVar) {
        this.f75596d = Math.min(b2Var.a(), 65536);
        this.f75597e = b2Var.c();
        this.f75598f = jVar;
        int iMin = Math.min(b2Var.b(), 1073741824);
        int i10 = 0;
        int i11 = 1;
        int i12 = 0;
        int i13 = 1;
        while (i13 < this.f75596d) {
            i12++;
            i13 <<= 1;
        }
        this.f75594b = 32 - i12;
        this.f75593a = i13 - 1;
        this.f75595c = a(i13);
        int i14 = iMin / i13;
        while (i11 < (i13 * i14 < iMin ? i14 + 1 : i14)) {
            i11 <<= 1;
        }
        while (true) {
            n<K, V, E, S>[] nVarArr = this.f75595c;
            if (i10 >= nVarArr.length) {
                return;
            }
            nVarArr[i10] = a(i11, -1);
            i10++;
        }
    }

    public static int b(int i10) {
        int i11 = i10 + ((i10 << 15) ^ (-12931));
        int i12 = i11 ^ (i11 >>> 10);
        int i13 = i12 + (i12 << 3);
        int i14 = i13 ^ (i13 >>> 6);
        int i15 = i14 + (i14 << 2) + (i14 << 14);
        return i15 ^ (i15 >>> 16);
    }

    public n<K, V, E, S> c(int i10) {
        return this.f75595c[(i10 >>> this.f75594b) & this.f75593a];
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        for (n<K, V, E, S> nVar : this.f75595c) {
            nVar.a();
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        if (obj == null) {
            return false;
        }
        int iA = a(obj);
        return c(iA).a(obj, iA);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v1, types: [int] */
    /* JADX WARN: Type inference failed for: r10v3 */
    /* JADX WARN: Type inference failed for: r13v0 */
    /* JADX WARN: Type inference failed for: r13v1, types: [int] */
    /* JADX WARN: Type inference failed for: r13v3 */
    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsValue(Object obj) {
        boolean z10 = false;
        if (obj == null) {
            return false;
        }
        n<K, V, E, S>[] nVarArr = this.f75595c;
        long j10 = -1;
        int i10 = 0;
        while (i10 < 3) {
            int length = nVarArr.length;
            long j11 = 0;
            for (?? r10 = z10; r10 < length; r10++) {
                n<K, V, E, S> nVar = nVarArr[r10];
                int i11 = nVar.f75632b;
                AtomicReferenceArray<E> atomicReferenceArray = nVar.f75635e;
                for (?? r13 = z10; r13 < atomicReferenceArray.length(); r13++) {
                    for (E next = atomicReferenceArray.get(r13); next != null; next = next.getNext()) {
                        V vA = nVar.a(next);
                        if (vA != null && b().equivalent(obj, vA)) {
                            return true;
                        }
                    }
                }
                j11 += (long) nVar.f75633c;
                z10 = false;
            }
            if (j11 == j10) {
                return false;
            }
            i10++;
            j10 = j11;
            z10 = false;
        }
        return z10;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        Set<Map.Entry<K, V>> set = this.f75601i;
        if (set != null) {
            return set;
        }
        g gVar = new g();
        this.f75601i = gVar;
        return gVar;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V get(Object obj) {
        if (obj == null) {
            return null;
        }
        int iA = a(obj);
        return c(iA).b(obj, iA);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean isEmpty() {
        n<K, V, E, S>[] nVarArr = this.f75595c;
        long j10 = 0;
        for (int i10 = 0; i10 < nVarArr.length; i10++) {
            if (nVarArr[i10].f75632b != 0) {
                return false;
            }
            j10 += (long) nVarArr[i10].f75633c;
        }
        if (j10 == 0) {
            return true;
        }
        for (int i11 = 0; i11 < nVarArr.length; i11++) {
            if (nVarArr[i11].f75632b != 0) {
                return false;
            }
            j10 -= (long) nVarArr[i11].f75633c;
        }
        return j10 == 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<K> keySet() {
        Set<K> set = this.f75599g;
        if (set != null) {
            return set;
        }
        l lVar = new l();
        this.f75599g = lVar;
        return lVar;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V put(K k10, V v10) {
        io.odeeo.internal.v0.u.checkNotNull(k10);
        io.odeeo.internal.v0.u.checkNotNull(v10);
        int iA = a(k10);
        return c(iA).a((Object) k10, iA, (Object) v10, false);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void putAll(Map<? extends K, ? extends V> map) {
        for (Map.Entry<? extends K, ? extends V> entry : map.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public V putIfAbsent(K k10, V v10) {
        io.odeeo.internal.v0.u.checkNotNull(k10);
        io.odeeo.internal.v0.u.checkNotNull(v10);
        int iA = a(k10);
        return c(iA).a((Object) k10, iA, (Object) v10, true);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V remove(Object obj) {
        if (obj == null) {
            return null;
        }
        int iA = a(obj);
        return c(iA).e(obj, iA);
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public boolean replace(K k10, V v10, V v11) {
        io.odeeo.internal.v0.u.checkNotNull(k10);
        io.odeeo.internal.v0.u.checkNotNull(v11);
        if (v10 == null) {
            return false;
        }
        int iA = a(k10);
        return c(iA).a(k10, iA, v10, v11);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        long j10 = 0;
        for (n<K, V, E, S> nVar : this.f75595c) {
            j10 += (long) nVar.f75632b;
        }
        return io.odeeo.internal.y0.d.saturatedCast(j10);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Collection<V> values() {
        Collection<V> collection = this.f75600h;
        if (collection != null) {
            return collection;
        }
        w wVar = new w();
        this.f75600h = wVar;
        return wVar;
    }

    public Object writeReplace() {
        return new o(this.f75598f.keyStrength(), this.f75598f.valueStrength(), this.f75597e, this.f75598f.valueStrength().a(), this.f75596d, this);
    }

    public static <K, V> c2<K, V, ? extends i<K, V, ?>, ?> a(b2 b2Var) {
        p pVarD = b2Var.d();
        p pVar = p.f75638a;
        if (pVarD == pVar && b2Var.e() == pVar) {
            return new c2<>(b2Var, q.a.a());
        }
        if (b2Var.d() == pVar && b2Var.e() == p.f75639b) {
            return new c2<>(b2Var, s.a.a());
        }
        p pVarD2 = b2Var.d();
        p pVar2 = p.f75639b;
        if (pVarD2 == pVar2 && b2Var.e() == pVar) {
            return new c2<>(b2Var, x.a.a());
        }
        if (b2Var.d() == pVar2 && b2Var.e() == pVar2) {
            return new c2<>(b2Var, z.a.a());
        }
        throw new AssertionError();
    }

    public void b(E e10) {
        int hash = e10.getHash();
        c(hash).a((i) e10, hash);
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public boolean remove(Object obj, Object obj2) {
        if (obj == null || obj2 == null) {
            return false;
        }
        int iA = a(obj);
        return c(iA).a(obj, iA, obj2);
    }

    public io.odeeo.internal.v0.i<Object> b() {
        return this.f75598f.valueStrength().a();
    }

    public static <E> ArrayList<E> b(Collection<E> collection) {
        ArrayList<E> arrayList = new ArrayList<>(collection.size());
        w1.addAll(arrayList, collection.iterator());
        return arrayList;
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public V replace(K k10, V v10) {
        io.odeeo.internal.v0.u.checkNotNull(k10);
        io.odeeo.internal.v0.u.checkNotNull(v10);
        int iA = a(k10);
        return c(iA).b(k10, iA, v10);
    }

    public abstract class h<T> implements Iterator<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f75621a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f75622b = -1;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public n<K, V, E, S> f75623c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public AtomicReferenceArray<E> f75624d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public E f75625e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public c2<K, V, E, S>.e0 f75626f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public c2<K, V, E, S>.e0 f75627g;

        public h() {
            this.f75621a = c2.this.f75595c.length - 1;
            a();
        }

        public final void a() {
            this.f75626f = null;
            if (c() || d()) {
                return;
            }
            while (true) {
                int i10 = this.f75621a;
                if (i10 < 0) {
                    return;
                }
                n<K, V, E, S>[] nVarArr = c2.this.f75595c;
                this.f75621a = i10 - 1;
                n<K, V, E, S> nVar = nVarArr[i10];
                this.f75623c = nVar;
                if (nVar.f75632b != 0) {
                    this.f75624d = this.f75623c.f75635e;
                    this.f75622b = r0.length() - 1;
                    if (d()) {
                        return;
                    }
                }
            }
        }

        public c2<K, V, E, S>.e0 b() {
            c2<K, V, E, S>.e0 e0Var = this.f75626f;
            if (e0Var == null) {
                throw new NoSuchElementException();
            }
            this.f75627g = e0Var;
            a();
            return this.f75627g;
        }

        public boolean c() {
            E e10 = this.f75625e;
            if (e10 == null) {
                return false;
            }
            this.f75625e = (E) e10.getNext();
            while (true) {
                E e11 = this.f75625e;
                if (e11 == null) {
                    return false;
                }
                if (a(e11)) {
                    return true;
                }
                this.f75625e = (E) this.f75625e.getNext();
            }
        }

        public boolean d() {
            while (true) {
                int i10 = this.f75622b;
                if (i10 < 0) {
                    return false;
                }
                AtomicReferenceArray<E> atomicReferenceArray = this.f75624d;
                this.f75622b = i10 - 1;
                E e10 = atomicReferenceArray.get(i10);
                this.f75625e = e10;
                if (e10 != null && (a(e10) || c())) {
                    return true;
                }
            }
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f75626f != null;
        }

        @Override // java.util.Iterator
        public abstract T next();

        @Override // java.util.Iterator
        public void remove() {
            io.odeeo.internal.w0.r.a(this.f75627g != null);
            c2.this.remove(this.f75627g.getKey());
            this.f75627g = null;
        }

        public boolean a(E e10) {
            try {
                Object key = e10.getKey();
                Object objA = c2.this.a((i) e10);
                if (objA == null) {
                    this.f75623c.e();
                    return false;
                }
                this.f75626f = new e0(key, objA);
                this.f75623c.e();
                return true;
            } catch (Throwable th) {
                this.f75623c.e();
                throw th;
            }
        }
    }

    public static <K, V, E extends i<K, V, E>> c0<K, V, E> a() {
        return (c0<K, V, E>) f75592j;
    }

    public int a(Object obj) {
        return b(this.f75597e.hash(obj));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void a(c0<K, V, E> c0Var) {
        i entry = c0Var.getEntry();
        int hash = entry.getHash();
        c(hash).a(entry.getKey(), hash, (c0<Object, V, E>) c0Var);
    }

    public n<K, V, E, S> a(int i10, int i11) {
        return this.f75598f.newSegment(this, i10, i11);
    }

    public V a(E e10) {
        V v10;
        if (e10.getKey() == null || (v10 = (V) e10.getValue()) == null) {
            return null;
        }
        return v10;
    }

    public final n<K, V, E, S>[] a(int i10) {
        return new n[i10];
    }
}
