package com.google.common.collect;

import com.google.common.base.Equivalence;
import com.google.common.base.Preconditions;
import com.google.common.collect.MapMaker;
import com.google.common.collect.MapMakerInternalMap.Segment;
import com.google.common.collect.MapMakerInternalMap.h;
import com.google.common.primitives.Ints;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.util.AbstractCollection;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes6.dex */
class MapMakerInternalMap<K, V, E extends h, S extends Segment<K, V, E, S>> extends AbstractMap<K, V> implements ConcurrentMap<K, V>, Serializable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    static final v f26813i = new a();
    private static final long serialVersionUID = 5;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final transient int f26814a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final transient int f26815b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final transient Segment[] f26816c;
    final int concurrencyLevel;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final transient i f26817e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    transient Set f26818f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    transient Collection f26819g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    transient Set f26820h;
    final Equivalence<Object> keyEquivalence;

    static abstract class AbstractSerializationProxy<K, V> extends e3 implements Serializable {
        private static final long serialVersionUID = 3;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        transient ConcurrentMap f26821a;
        final int concurrencyLevel;
        final Equivalence<Object> keyEquivalence;
        final Strength keyStrength;
        final Equivalence<Object> valueEquivalence;
        final Strength valueStrength;

        AbstractSerializationProxy(Strength strength, Strength strength2, Equivalence equivalence, Equivalence equivalence2, int i10, ConcurrentMap concurrentMap) {
            this.keyStrength = strength;
            this.valueStrength = strength2;
            this.keyEquivalence = equivalence;
            this.valueEquivalence = equivalence2;
            this.concurrencyLevel = i10;
            this.f26821a = concurrentMap;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.common.collect.h3, com.google.common.collect.m3
        public ConcurrentMap d() {
            return this.f26821a;
        }

        /* JADX WARN: Multi-variable type inference failed */
        void e(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
            while (true) {
                Object object = objectInputStream.readObject();
                if (object == null) {
                    return;
                }
                this.f26821a.put(object, objectInputStream.readObject());
            }
        }

        MapMaker f(ObjectInputStream objectInputStream) throws IOException {
            return new MapMaker().initialCapacity(objectInputStream.readInt()).g(this.keyStrength).h(this.valueStrength).f(this.keyEquivalence).concurrencyLevel(this.concurrencyLevel);
        }

        void g(ObjectOutputStream objectOutputStream) throws IOException {
            objectOutputStream.writeInt(this.f26821a.size());
            for (Map.Entry<K, V> entry : this.f26821a.entrySet()) {
                objectOutputStream.writeObject(entry.getKey());
                objectOutputStream.writeObject(entry.getValue());
            }
            objectOutputStream.writeObject(null);
        }
    }

    static abstract class Segment<K, V, E extends h, S extends Segment<K, V, E, S>> extends ReentrantLock {
        volatile int count;
        final MapMakerInternalMap<K, V, E, S> map;
        int modCount;
        final AtomicInteger readCount = new AtomicInteger();
        volatile AtomicReferenceArray<E> table;
        int threshold;

        Segment(MapMakerInternalMap mapMakerInternalMap, int i10) {
            this.map = mapMakerInternalMap;
            p(t(i10));
        }

        static boolean q(h hVar) {
            return hVar.getValue() == null;
        }

        /* JADX WARN: Code restructure failed: missing block: B:12:0x003d, code lost:
        
            if (r8.map.m().equivalent(r11, r4.getValue()) == false) goto L14;
         */
        /* JADX WARN: Code restructure failed: missing block: B:13:0x003f, code lost:
        
            r5 = true;
         */
        /* JADX WARN: Code restructure failed: missing block: B:15:0x0045, code lost:
        
            if (q(r4) == false) goto L21;
         */
        /* JADX WARN: Code restructure failed: missing block: B:16:0x0047, code lost:
        
            r8.modCount++;
            r9 = B(r3, r4);
            r10 = r8.count - 1;
            r0.set(r1, (E) r9);
            r8.count = r10;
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
        boolean A(java.lang.Object r9, int r10, java.lang.Object r11) {
            /*
                r8 = this;
                r8.lock()
                r8.v()     // Catch: java.lang.Throwable -> L5c
                java.util.concurrent.atomic.AtomicReferenceArray<E extends com.google.common.collect.MapMakerInternalMap$h> r0 = r8.table     // Catch: java.lang.Throwable -> L5c
                int r1 = r0.length()     // Catch: java.lang.Throwable -> L5c
                r2 = 1
                int r1 = r1 - r2
                r1 = r1 & r10
                java.lang.Object r3 = r0.get(r1)     // Catch: java.lang.Throwable -> L5c
                com.google.common.collect.MapMakerInternalMap$h r3 = (com.google.common.collect.MapMakerInternalMap.h) r3     // Catch: java.lang.Throwable -> L5c
                r4 = r3
            L16:
                r5 = 0
                if (r4 == 0) goto L67
                java.lang.Object r6 = r4.getKey()     // Catch: java.lang.Throwable -> L5c
                int r7 = r4.getHash()     // Catch: java.lang.Throwable -> L5c
                if (r7 != r10) goto L62
                if (r6 == 0) goto L62
                com.google.common.collect.MapMakerInternalMap<K, V, E extends com.google.common.collect.MapMakerInternalMap$h, S extends com.google.common.collect.MapMakerInternalMap$Segment<K, V, E, S>> r7 = r8.map     // Catch: java.lang.Throwable -> L5c
                com.google.common.base.Equivalence<java.lang.Object> r7 = r7.keyEquivalence     // Catch: java.lang.Throwable -> L5c
                boolean r6 = r7.equivalent(r9, r6)     // Catch: java.lang.Throwable -> L5c
                if (r6 == 0) goto L62
                java.lang.Object r9 = r4.getValue()     // Catch: java.lang.Throwable -> L5c
                com.google.common.collect.MapMakerInternalMap<K, V, E extends com.google.common.collect.MapMakerInternalMap$h, S extends com.google.common.collect.MapMakerInternalMap$Segment<K, V, E, S>> r10 = r8.map     // Catch: java.lang.Throwable -> L5c
                com.google.common.base.Equivalence r10 = r10.m()     // Catch: java.lang.Throwable -> L5c
                boolean r9 = r10.equivalent(r11, r9)     // Catch: java.lang.Throwable -> L5c
                if (r9 == 0) goto L41
                r5 = r2
                goto L47
            L41:
                boolean r9 = q(r4)     // Catch: java.lang.Throwable -> L5c
                if (r9 == 0) goto L5e
            L47:
                int r9 = r8.modCount     // Catch: java.lang.Throwable -> L5c
                int r9 = r9 + r2
                r8.modCount = r9     // Catch: java.lang.Throwable -> L5c
                com.google.common.collect.MapMakerInternalMap$h r9 = r8.B(r3, r4)     // Catch: java.lang.Throwable -> L5c
                int r10 = r8.count     // Catch: java.lang.Throwable -> L5c
                int r10 = r10 - r2
                r0.set(r1, r9)     // Catch: java.lang.Throwable -> L5c
                r8.count = r10     // Catch: java.lang.Throwable -> L5c
                r8.unlock()
                return r5
            L5c:
                r9 = move-exception
                goto L6b
            L5e:
                r8.unlock()
                return r5
            L62:
                com.google.common.collect.MapMakerInternalMap$h r4 = r4.getNext()     // Catch: java.lang.Throwable -> L5c
                goto L16
            L67:
                r8.unlock()
                return r5
            L6b:
                r8.unlock()
                throw r9
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.common.collect.MapMakerInternalMap.Segment.A(java.lang.Object, int, java.lang.Object):boolean");
        }

        h B(h hVar, h hVar2) {
            int i10 = this.count;
            h next = hVar2.getNext();
            while (hVar != hVar2) {
                h hVarG = g(hVar, next);
                if (hVarG != null) {
                    next = hVarG;
                } else {
                    i10--;
                }
                hVar = hVar.getNext();
            }
            this.count = i10;
            return next;
        }

        Object C(Object obj, int i10, Object obj2) {
            lock();
            try {
                v();
                AtomicReferenceArray<E> atomicReferenceArray = this.table;
                int length = (atomicReferenceArray.length() - 1) & i10;
                E e10 = atomicReferenceArray.get(length);
                for (h next = e10; next != null; next = next.getNext()) {
                    Object key = next.getKey();
                    if (next.getHash() == i10 && key != null && this.map.keyEquivalence.equivalent(obj, key)) {
                        Object value = next.getValue();
                        if (value != null) {
                            this.modCount++;
                            H(next, obj2);
                            return value;
                        }
                        if (q(next)) {
                            this.modCount++;
                            h hVarB = B(e10, next);
                            int i11 = this.count - 1;
                            atomicReferenceArray.set(length, (E) hVarB);
                            this.count = i11;
                        }
                        return null;
                    }
                }
                return null;
            } finally {
                unlock();
            }
        }

        boolean D(Object obj, int i10, Object obj2, Object obj3) {
            lock();
            try {
                v();
                AtomicReferenceArray<E> atomicReferenceArray = this.table;
                int length = (atomicReferenceArray.length() - 1) & i10;
                E e10 = atomicReferenceArray.get(length);
                for (h next = e10; next != null; next = next.getNext()) {
                    Object key = next.getKey();
                    if (next.getHash() == i10 && key != null && this.map.keyEquivalence.equivalent(obj, key)) {
                        Object value = next.getValue();
                        if (value != null) {
                            if (!this.map.m().equivalent(obj2, value)) {
                                return false;
                            }
                            this.modCount++;
                            H(next, obj3);
                            return true;
                        }
                        if (q(next)) {
                            this.modCount++;
                            h hVarB = B(e10, next);
                            int i11 = this.count - 1;
                            atomicReferenceArray.set(length, (E) hVarB);
                            this.count = i11;
                        }
                        return false;
                    }
                }
                return false;
            } finally {
                unlock();
            }
        }

        void E() {
            F();
        }

        void F() {
            if (tryLock()) {
                try {
                    s();
                    this.readCount.set(0);
                } finally {
                    unlock();
                }
            }
        }

        abstract Segment G();

        void H(h hVar, Object obj) {
            this.map.f26817e.setValue(G(), hVar, obj);
        }

        void I() {
            if (tryLock()) {
                try {
                    s();
                } finally {
                    unlock();
                }
            }
        }

        void d() {
            if (this.count != 0) {
                lock();
                try {
                    AtomicReferenceArray<E> atomicReferenceArray = this.table;
                    for (int i10 = 0; i10 < atomicReferenceArray.length(); i10++) {
                        atomicReferenceArray.set(i10, null);
                    }
                    r();
                    this.readCount.set(0);
                    this.modCount++;
                    this.count = 0;
                    unlock();
                } catch (Throwable th) {
                    unlock();
                    throw th;
                }
            }
        }

        void e(ReferenceQueue referenceQueue) {
            while (referenceQueue.poll() != null) {
            }
        }

        boolean f(Object obj, int i10) {
            try {
                boolean z10 = false;
                if (this.count == 0) {
                    return false;
                }
                h hVarN = n(obj, i10);
                if (hVarN != null) {
                    if (hVarN.getValue() != null) {
                        z10 = true;
                    }
                }
                return z10;
            } finally {
                u();
            }
        }

        h g(h hVar, h hVar2) {
            return this.map.f26817e.copy(G(), hVar, hVar2);
        }

        void h(ReferenceQueue referenceQueue) {
            int i10 = 0;
            do {
                Object objPoll = referenceQueue.poll();
                if (objPoll == null) {
                    return;
                }
                this.map.h((h) objPoll);
                i10++;
            } while (i10 != 16);
        }

        void i(ReferenceQueue referenceQueue) {
            int i10 = 0;
            do {
                Object objPoll = referenceQueue.poll();
                if (objPoll == null) {
                    return;
                }
                this.map.i((v) objPoll);
                i10++;
            } while (i10 != 16);
        }

        /* JADX WARN: Multi-variable type inference failed */
        void j() {
            AtomicReferenceArray<E> atomicReferenceArray = this.table;
            int length = atomicReferenceArray.length();
            if (length >= 1073741824) {
                return;
            }
            int i10 = this.count;
            AtomicReferenceArray<E> atomicReferenceArray2 = (AtomicReferenceArray<E>) t(length << 1);
            this.threshold = (atomicReferenceArray2.length() * 3) / 4;
            int length2 = atomicReferenceArray2.length() - 1;
            for (int i11 = 0; i11 < length; i11++) {
                E next = atomicReferenceArray.get(i11);
                if (next != null) {
                    h next2 = next.getNext();
                    int hash = next.getHash() & length2;
                    if (next2 == null) {
                        atomicReferenceArray2.set(hash, next);
                    } else {
                        h hVar = next;
                        while (next2 != null) {
                            int hash2 = next2.getHash() & length2;
                            if (hash2 != hash) {
                                hVar = next2;
                                hash = hash2;
                            }
                            next2 = next2.getNext();
                        }
                        atomicReferenceArray2.set(hash, hVar);
                        while (next != hVar) {
                            int hash3 = next.getHash() & length2;
                            h hVarG = g(next, (h) atomicReferenceArray2.get(hash3));
                            if (hVarG != null) {
                                atomicReferenceArray2.set(hash3, hVarG);
                            } else {
                                i10--;
                            }
                            next = next.getNext();
                        }
                    }
                }
            }
            this.table = atomicReferenceArray2;
            this.count = i10;
        }

        Object k(Object obj, int i10) {
            try {
                h hVarN = n(obj, i10);
                if (hVarN == null) {
                    u();
                    return null;
                }
                Object value = hVarN.getValue();
                if (value == null) {
                    I();
                }
                return value;
            } finally {
                u();
            }
        }

        h l(Object obj, int i10) {
            if (this.count == 0) {
                return null;
            }
            for (h hVarM = m(i10); hVarM != null; hVarM = hVarM.getNext()) {
                if (hVarM.getHash() == i10) {
                    Object key = hVarM.getKey();
                    if (key == null) {
                        I();
                    } else if (this.map.keyEquivalence.equivalent(obj, key)) {
                        return hVarM;
                    }
                }
            }
            return null;
        }

        h m(int i10) {
            return this.table.get(i10 & (r0.length() - 1));
        }

        h n(Object obj, int i10) {
            return l(obj, i10);
        }

        Object o(h hVar) {
            if (hVar.getKey() == null) {
                I();
                return null;
            }
            Object value = hVar.getValue();
            if (value != null) {
                return value;
            }
            I();
            return null;
        }

        void p(AtomicReferenceArray atomicReferenceArray) {
            this.threshold = (atomicReferenceArray.length() * 3) / 4;
            this.table = atomicReferenceArray;
        }

        void r() {
        }

        void s() {
        }

        AtomicReferenceArray t(int i10) {
            return new AtomicReferenceArray(i10);
        }

        void u() {
            if ((this.readCount.incrementAndGet() & 63) == 0) {
                E();
            }
        }

        void v() {
            F();
        }

        Object w(Object obj, int i10, Object obj2, boolean z10) {
            lock();
            try {
                v();
                int i11 = this.count + 1;
                if (i11 > this.threshold) {
                    j();
                    i11 = this.count + 1;
                }
                AtomicReferenceArray<E> atomicReferenceArray = this.table;
                int length = (atomicReferenceArray.length() - 1) & i10;
                E e10 = atomicReferenceArray.get(length);
                for (h next = e10; next != null; next = next.getNext()) {
                    Object key = next.getKey();
                    if (next.getHash() == i10 && key != null && this.map.keyEquivalence.equivalent(obj, key)) {
                        Object value = next.getValue();
                        if (value == null) {
                            this.modCount++;
                            H(next, obj2);
                            this.count = this.count;
                            unlock();
                            return null;
                        }
                        if (z10) {
                            unlock();
                            return value;
                        }
                        this.modCount++;
                        H(next, obj2);
                        unlock();
                        return value;
                    }
                }
                this.modCount++;
                h hVarNewEntry = this.map.f26817e.newEntry(G(), obj, i10, e10);
                H(hVarNewEntry, obj2);
                atomicReferenceArray.set(length, (E) hVarNewEntry);
                this.count = i11;
                unlock();
                return null;
            } catch (Throwable th) {
                unlock();
                throw th;
            }
        }

        boolean x(h hVar, int i10) {
            lock();
            try {
                AtomicReferenceArray<E> atomicReferenceArray = this.table;
                int length = i10 & (atomicReferenceArray.length() - 1);
                E e10 = atomicReferenceArray.get(length);
                for (h next = e10; next != null; next = next.getNext()) {
                    if (next == hVar) {
                        this.modCount++;
                        h hVarB = B(e10, next);
                        int i11 = this.count - 1;
                        atomicReferenceArray.set(length, (E) hVarB);
                        this.count = i11;
                        return true;
                    }
                }
                unlock();
                return false;
            } finally {
                unlock();
            }
        }

        boolean y(Object obj, int i10, v vVar) {
            lock();
            try {
                AtomicReferenceArray<E> atomicReferenceArray = this.table;
                int length = (atomicReferenceArray.length() - 1) & i10;
                E e10 = atomicReferenceArray.get(length);
                for (h next = e10; next != null; next = next.getNext()) {
                    Object key = next.getKey();
                    if (next.getHash() == i10 && key != null && this.map.keyEquivalence.equivalent(obj, key)) {
                        if (((u) next).getValueReference() != vVar) {
                            return false;
                        }
                        this.modCount++;
                        h hVarB = B(e10, next);
                        int i11 = this.count - 1;
                        atomicReferenceArray.set(length, (E) hVarB);
                        this.count = i11;
                        return true;
                    }
                }
                return false;
            } finally {
                unlock();
            }
        }

        Object z(Object obj, int i10) {
            lock();
            try {
                v();
                AtomicReferenceArray<E> atomicReferenceArray = this.table;
                int length = (atomicReferenceArray.length() - 1) & i10;
                E e10 = atomicReferenceArray.get(length);
                for (h next = e10; next != null; next = next.getNext()) {
                    Object key = next.getKey();
                    if (next.getHash() == i10 && key != null && this.map.keyEquivalence.equivalent(obj, key)) {
                        Object value = next.getValue();
                        if (value == null && !q(next)) {
                            return null;
                        }
                        this.modCount++;
                        h hVarB = B(e10, next);
                        int i11 = this.count - 1;
                        atomicReferenceArray.set(length, (E) hVarB);
                        this.count = i11;
                        return value;
                    }
                }
                return null;
            } finally {
                unlock();
            }
        }
    }

    private static final class SerializationProxy<K, V> extends AbstractSerializationProxy<K, V> {
        private static final long serialVersionUID = 3;

        SerializationProxy(Strength strength, Strength strength2, Equivalence equivalence, Equivalence equivalence2, int i10, ConcurrentMap concurrentMap) {
            super(strength, strength2, equivalence, equivalence2, i10, concurrentMap);
        }

        private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
            objectInputStream.defaultReadObject();
            this.f26821a = f(objectInputStream).makeMap();
            e(objectInputStream);
        }

        private Object readResolve() {
            return this.f26821a;
        }

        private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
            objectOutputStream.defaultWriteObject();
            g(objectOutputStream);
        }
    }

    enum Strength {
        STRONG { // from class: com.google.common.collect.MapMakerInternalMap.Strength.1
            @Override // com.google.common.collect.MapMakerInternalMap.Strength
            Equivalence g() {
                return Equivalence.equals();
            }
        },
        WEAK { // from class: com.google.common.collect.MapMakerInternalMap.Strength.2
            @Override // com.google.common.collect.MapMakerInternalMap.Strength
            Equivalence g() {
                return Equivalence.identity();
            }
        };

        abstract Equivalence g();

        /* synthetic */ Strength(a aVar) {
            this();
        }
    }

    static final class StrongKeyDummyValueSegment<K> extends Segment<K, MapMaker.Dummy, l, StrongKeyDummyValueSegment<K>> {
        StrongKeyDummyValueSegment(MapMakerInternalMap mapMakerInternalMap, int i10) {
            super(mapMakerInternalMap, i10);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
        public StrongKeyDummyValueSegment G() {
            return this;
        }

        public l castForTesting(h hVar) {
            return (l) hVar;
        }
    }

    static final class StrongKeyStrongValueSegment<K, V> extends Segment<K, V, m, StrongKeyStrongValueSegment<K, V>> {
        StrongKeyStrongValueSegment(MapMakerInternalMap mapMakerInternalMap, int i10) {
            super(mapMakerInternalMap, i10);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
        public StrongKeyStrongValueSegment G() {
            return this;
        }

        public m castForTesting(h hVar) {
            return (m) hVar;
        }
    }

    static final class StrongKeyWeakValueSegment<K, V> extends Segment<K, V, n, StrongKeyWeakValueSegment<K, V>> {
        private final ReferenceQueue<V> queueForValues;

        StrongKeyWeakValueSegment(MapMakerInternalMap mapMakerInternalMap, int i10) {
            super(mapMakerInternalMap, i10);
            this.queueForValues = new ReferenceQueue<>();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        /* JADX INFO: renamed from: K, reason: merged with bridge method [inline-methods] */
        public StrongKeyWeakValueSegment G() {
            return this;
        }

        public v getWeakValueReferenceForTesting(h hVar) {
            return castForTesting(hVar).getValueReference();
        }

        public v newWeakValueReferenceForTesting(h hVar, V v10) {
            return new w(this.queueForValues, v10, castForTesting(hVar));
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        void r() {
            e(this.queueForValues);
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        void s() {
            i(this.queueForValues);
        }

        public void setWeakValueReferenceForTesting(h hVar, v vVar) {
            n nVarCastForTesting = castForTesting(hVar);
            v vVar2 = nVarCastForTesting.f26845c;
            nVarCastForTesting.f26845c = vVar;
            vVar2.clear();
        }

        public n castForTesting(h hVar) {
            return (n) hVar;
        }
    }

    static final class WeakKeyDummyValueSegment<K> extends Segment<K, MapMaker.Dummy, r, WeakKeyDummyValueSegment<K>> {
        private final ReferenceQueue<K> queueForKeys;

        WeakKeyDummyValueSegment(MapMakerInternalMap mapMakerInternalMap, int i10) {
            super(mapMakerInternalMap, i10);
            this.queueForKeys = new ReferenceQueue<>();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        /* JADX INFO: renamed from: K, reason: merged with bridge method [inline-methods] */
        public WeakKeyDummyValueSegment G() {
            return this;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        void r() {
            e(this.queueForKeys);
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        void s() {
            h(this.queueForKeys);
        }

        public r castForTesting(h hVar) {
            return (r) hVar;
        }
    }

    static final class WeakKeyStrongValueSegment<K, V> extends Segment<K, V, s, WeakKeyStrongValueSegment<K, V>> {
        private final ReferenceQueue<K> queueForKeys;

        WeakKeyStrongValueSegment(MapMakerInternalMap mapMakerInternalMap, int i10) {
            super(mapMakerInternalMap, i10);
            this.queueForKeys = new ReferenceQueue<>();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        /* JADX INFO: renamed from: K, reason: merged with bridge method [inline-methods] */
        public WeakKeyStrongValueSegment G() {
            return this;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        void r() {
            e(this.queueForKeys);
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        void s() {
            h(this.queueForKeys);
        }

        public s castForTesting(h hVar) {
            return (s) hVar;
        }
    }

    static final class WeakKeyWeakValueSegment<K, V> extends Segment<K, V, t, WeakKeyWeakValueSegment<K, V>> {
        private final ReferenceQueue<K> queueForKeys;
        private final ReferenceQueue<V> queueForValues;

        WeakKeyWeakValueSegment(MapMakerInternalMap mapMakerInternalMap, int i10) {
            super(mapMakerInternalMap, i10);
            this.queueForKeys = new ReferenceQueue<>();
            this.queueForValues = new ReferenceQueue<>();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        /* JADX INFO: renamed from: L, reason: merged with bridge method [inline-methods] */
        public WeakKeyWeakValueSegment G() {
            return this;
        }

        public v getWeakValueReferenceForTesting(h hVar) {
            return castForTesting(hVar).getValueReference();
        }

        public v newWeakValueReferenceForTesting(h hVar, V v10) {
            return new w(this.queueForValues, v10, castForTesting(hVar));
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        void r() {
            e(this.queueForKeys);
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        void s() {
            h(this.queueForKeys);
            i(this.queueForValues);
        }

        public void setWeakValueReferenceForTesting(h hVar, v vVar) {
            t tVarCastForTesting = castForTesting(hVar);
            v vVar2 = tVarCastForTesting.f26855b;
            tVarCastForTesting.f26855b = vVar;
            vVar2.clear();
        }

        public t castForTesting(h hVar) {
            return (t) hVar;
        }
    }

    class a implements v {
        a() {
        }

        @Override // com.google.common.collect.MapMakerInternalMap.v
        public void clear() {
        }

        public v copyFor(ReferenceQueue<Object> referenceQueue, d dVar) {
            return this;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.v
        public Object get() {
            return null;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.v
        public d getEntry() {
            return null;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.v
        public /* bridge */ /* synthetic */ v copyFor(ReferenceQueue referenceQueue, h hVar) {
            coil.intercept.a.a(hVar);
            return copyFor((ReferenceQueue<Object>) referenceQueue, (d) null);
        }

        @Override // com.google.common.collect.MapMakerInternalMap.v
        public /* bridge */ /* synthetic */ h getEntry() {
            getEntry();
            return null;
        }
    }

    static abstract class b implements h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Object f26825a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f26826b;

        b(Object obj, int i10) {
            this.f26825a = obj;
            this.f26826b = i10;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.h
        public final int getHash() {
            return this.f26826b;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.h
        public final Object getKey() {
            return this.f26825a;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.h
        public h getNext() {
            return null;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.h
        public abstract /* synthetic */ Object getValue();
    }

    static abstract class c extends WeakReference implements h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final int f26827a;

        c(ReferenceQueue referenceQueue, Object obj, int i10) {
            super(obj, referenceQueue);
            this.f26827a = i10;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.h
        public final int getHash() {
            return this.f26827a;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.h
        public final Object getKey() {
            return get();
        }

        @Override // com.google.common.collect.MapMakerInternalMap.h
        public h getNext() {
            return null;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.h
        public abstract /* synthetic */ Object getValue();
    }

    static final class d implements h {
    }

    final class e extends g {
        e() {
            super();
        }

        @Override // com.google.common.collect.MapMakerInternalMap.g, java.util.Iterator
        public Map.Entry<K, V> next() {
            return c();
        }
    }

    final class f extends AbstractSet {
        f() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            MapMakerInternalMap.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            Map.Entry entry;
            Object key;
            Object obj2;
            return (obj instanceof Map.Entry) && (key = (entry = (Map.Entry) obj).getKey()) != null && (obj2 = MapMakerInternalMap.this.get(key)) != null && MapMakerInternalMap.this.m().equivalent(entry.getValue(), obj2);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean isEmpty() {
            return MapMakerInternalMap.this.isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Map.Entry<K, V>> iterator() {
            return new e();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            Map.Entry entry;
            Object key;
            return (obj instanceof Map.Entry) && (key = (entry = (Map.Entry) obj).getKey()) != null && MapMakerInternalMap.this.remove(key, entry.getValue());
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return MapMakerInternalMap.this.size();
        }
    }

    abstract class g implements Iterator {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f26830a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f26831b = -1;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Segment f26832c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        AtomicReferenceArray f26833e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        h f26834f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        x f26835g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        x f26836h;

        g() {
            this.f26830a = MapMakerInternalMap.this.f26816c.length - 1;
            a();
        }

        final void a() {
            this.f26835g = null;
            if (d() || e()) {
                return;
            }
            while (true) {
                int i10 = this.f26830a;
                if (i10 < 0) {
                    return;
                }
                Segment[] segmentArr = MapMakerInternalMap.this.f26816c;
                this.f26830a = i10 - 1;
                Segment segment = segmentArr[i10];
                this.f26832c = segment;
                if (segment.count != 0) {
                    this.f26833e = this.f26832c.table;
                    this.f26831b = r0.length() - 1;
                    if (e()) {
                        return;
                    }
                }
            }
        }

        boolean b(h hVar) {
            try {
                Object key = hVar.getKey();
                Object objE = MapMakerInternalMap.this.e(hVar);
                if (objE == null) {
                    this.f26832c.u();
                    return false;
                }
                this.f26835g = new x(key, objE);
                this.f26832c.u();
                return true;
            } catch (Throwable th) {
                this.f26832c.u();
                throw th;
            }
        }

        x c() {
            x xVar = this.f26835g;
            if (xVar == null) {
                throw new NoSuchElementException();
            }
            this.f26836h = xVar;
            a();
            return this.f26836h;
        }

        boolean d() {
            h hVar = this.f26834f;
            if (hVar == null) {
                return false;
            }
            while (true) {
                this.f26834f = hVar.getNext();
                h hVar2 = this.f26834f;
                if (hVar2 == null) {
                    return false;
                }
                if (b(hVar2)) {
                    return true;
                }
                hVar = this.f26834f;
            }
        }

        boolean e() {
            while (true) {
                int i10 = this.f26831b;
                if (i10 < 0) {
                    return false;
                }
                AtomicReferenceArray atomicReferenceArray = this.f26833e;
                this.f26831b = i10 - 1;
                h hVar = (h) atomicReferenceArray.get(i10);
                this.f26834f = hVar;
                if (hVar != null && (b(hVar) || d())) {
                    return true;
                }
            }
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f26835g != null;
        }

        @Override // java.util.Iterator
        public abstract Object next();

        @Override // java.util.Iterator
        public void remove() {
            l2.e(this.f26836h != null);
            MapMakerInternalMap.this.remove(this.f26836h.getKey());
            this.f26836h = null;
        }
    }

    interface h {
        int getHash();

        Object getKey();

        h getNext();

        Object getValue();
    }

    interface i {
        h copy(Segment<Object, Object, Object, Object> segment, h hVar, h hVar2);

        Strength keyStrength();

        h newEntry(Segment<Object, Object, Object, Object> segment, Object obj, int i10, h hVar);

        Segment<Object, Object, Object, Object> newSegment(MapMakerInternalMap<Object, Object, h, Segment<Object, Object, Object, Object>> mapMakerInternalMap, int i10);

        void setValue(Segment<Object, Object, Object, Object> segment, h hVar, Object obj);

        Strength valueStrength();
    }

    final class j extends g {
        j() {
            super();
        }

        @Override // com.google.common.collect.MapMakerInternalMap.g, java.util.Iterator
        public K next() {
            return (K) c().getKey();
        }
    }

    final class k extends AbstractSet {
        k() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            MapMakerInternalMap.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return MapMakerInternalMap.this.containsKey(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean isEmpty() {
            return MapMakerInternalMap.this.isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<K> iterator() {
            return new j();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            return MapMakerInternalMap.this.remove(obj) != null;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return MapMakerInternalMap.this.size();
        }
    }

    static class l extends b implements o {

        static final class a implements i {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private static final a f26840a = new a();

            a() {
            }

            static a a() {
                return f26840a;
            }

            @Override // com.google.common.collect.MapMakerInternalMap.i
            public Strength keyStrength() {
                return Strength.STRONG;
            }

            @Override // com.google.common.collect.MapMakerInternalMap.i
            public /* bridge */ /* synthetic */ Segment newSegment(MapMakerInternalMap mapMakerInternalMap, int i10) {
                return newSegment((MapMakerInternalMap<Object, MapMaker.Dummy, l, StrongKeyDummyValueSegment<Object>>) mapMakerInternalMap, i10);
            }

            @Override // com.google.common.collect.MapMakerInternalMap.i
            public void setValue(StrongKeyDummyValueSegment<Object> strongKeyDummyValueSegment, l lVar, MapMaker.Dummy dummy) {
            }

            @Override // com.google.common.collect.MapMakerInternalMap.i
            public Strength valueStrength() {
                return Strength.STRONG;
            }

            @Override // com.google.common.collect.MapMakerInternalMap.i
            public l copy(StrongKeyDummyValueSegment<Object> strongKeyDummyValueSegment, l lVar, l lVar2) {
                return newEntry(strongKeyDummyValueSegment, lVar.f26825a, lVar.f26826b, lVar2);
            }

            @Override // com.google.common.collect.MapMakerInternalMap.i
            public l newEntry(StrongKeyDummyValueSegment<Object> strongKeyDummyValueSegment, Object obj, int i10, l lVar) {
                return lVar == null ? new l(obj, i10, null) : new b(obj, i10, lVar);
            }

            @Override // com.google.common.collect.MapMakerInternalMap.i
            public StrongKeyDummyValueSegment<Object> newSegment(MapMakerInternalMap<Object, MapMaker.Dummy, l, StrongKeyDummyValueSegment<Object>> mapMakerInternalMap, int i10) {
                return new StrongKeyDummyValueSegment<>(mapMakerInternalMap, i10);
            }
        }

        private static final class b extends l {

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private final l f26841c;

            b(Object obj, int i10, l lVar) {
                super(obj, i10, null);
                this.f26841c = lVar;
            }

            @Override // com.google.common.collect.MapMakerInternalMap.l, com.google.common.collect.MapMakerInternalMap.b, com.google.common.collect.MapMakerInternalMap.h
            public /* bridge */ /* synthetic */ Object getValue() {
                return super.getValue();
            }

            @Override // com.google.common.collect.MapMakerInternalMap.b, com.google.common.collect.MapMakerInternalMap.h
            public l getNext() {
                return this.f26841c;
            }
        }

        /* synthetic */ l(Object obj, int i10, a aVar) {
            this(obj, i10);
        }

        private l(Object obj, int i10) {
            super(obj, i10);
        }

        @Override // com.google.common.collect.MapMakerInternalMap.b, com.google.common.collect.MapMakerInternalMap.h
        public final MapMaker.Dummy getValue() {
            return MapMaker.Dummy.VALUE;
        }
    }

    static class m extends b implements o {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private volatile Object f26842c;

        static final class a implements i {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private static final a f26843a = new a();

            a() {
            }

            static a a() {
                return f26843a;
            }

            @Override // com.google.common.collect.MapMakerInternalMap.i
            public Strength keyStrength() {
                return Strength.STRONG;
            }

            @Override // com.google.common.collect.MapMakerInternalMap.i
            public /* bridge */ /* synthetic */ Segment newSegment(MapMakerInternalMap mapMakerInternalMap, int i10) {
                return newSegment((MapMakerInternalMap<Object, Object, m, StrongKeyStrongValueSegment<Object, Object>>) mapMakerInternalMap, i10);
            }

            @Override // com.google.common.collect.MapMakerInternalMap.i
            public Strength valueStrength() {
                return Strength.STRONG;
            }

            @Override // com.google.common.collect.MapMakerInternalMap.i
            public m copy(StrongKeyStrongValueSegment<Object, Object> strongKeyStrongValueSegment, m mVar, m mVar2) {
                m mVarNewEntry = newEntry(strongKeyStrongValueSegment, mVar.f26825a, mVar.f26826b, mVar2);
                mVarNewEntry.f26842c = mVar.f26842c;
                return mVarNewEntry;
            }

            @Override // com.google.common.collect.MapMakerInternalMap.i
            public m newEntry(StrongKeyStrongValueSegment<Object, Object> strongKeyStrongValueSegment, Object obj, int i10, m mVar) {
                return mVar == null ? new m(obj, i10, null) : new b(obj, i10, mVar);
            }

            @Override // com.google.common.collect.MapMakerInternalMap.i
            public StrongKeyStrongValueSegment<Object, Object> newSegment(MapMakerInternalMap<Object, Object, m, StrongKeyStrongValueSegment<Object, Object>> mapMakerInternalMap, int i10) {
                return new StrongKeyStrongValueSegment<>(mapMakerInternalMap, i10);
            }

            @Override // com.google.common.collect.MapMakerInternalMap.i
            public void setValue(StrongKeyStrongValueSegment<Object, Object> strongKeyStrongValueSegment, m mVar, Object obj) {
                mVar.f26842c = obj;
            }
        }

        private static final class b extends m {

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            private final m f26844e;

            b(Object obj, int i10, m mVar) {
                super(obj, i10, null);
                this.f26844e = mVar;
            }

            @Override // com.google.common.collect.MapMakerInternalMap.b, com.google.common.collect.MapMakerInternalMap.h
            public m getNext() {
                return this.f26844e;
            }
        }

        /* synthetic */ m(Object obj, int i10, a aVar) {
            this(obj, i10);
        }

        @Override // com.google.common.collect.MapMakerInternalMap.b, com.google.common.collect.MapMakerInternalMap.h
        public final Object getValue() {
            return this.f26842c;
        }

        private m(Object obj, int i10) {
            super(obj, i10);
            this.f26842c = null;
        }
    }

    static class n extends b implements u {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private volatile v f26845c;

        static final class a implements i {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private static final a f26846a = new a();

            a() {
            }

            static a a() {
                return f26846a;
            }

            @Override // com.google.common.collect.MapMakerInternalMap.i
            public Strength keyStrength() {
                return Strength.STRONG;
            }

            @Override // com.google.common.collect.MapMakerInternalMap.i
            public /* bridge */ /* synthetic */ Segment newSegment(MapMakerInternalMap mapMakerInternalMap, int i10) {
                return newSegment((MapMakerInternalMap<Object, Object, n, StrongKeyWeakValueSegment<Object, Object>>) mapMakerInternalMap, i10);
            }

            @Override // com.google.common.collect.MapMakerInternalMap.i
            public Strength valueStrength() {
                return Strength.WEAK;
            }

            @Override // com.google.common.collect.MapMakerInternalMap.i
            public n copy(StrongKeyWeakValueSegment<Object, Object> strongKeyWeakValueSegment, n nVar, n nVar2) {
                if (Segment.q(nVar)) {
                    return null;
                }
                n nVarNewEntry = newEntry(strongKeyWeakValueSegment, nVar.f26825a, nVar.f26826b, nVar2);
                nVarNewEntry.f26845c = nVar.f26845c.copyFor(((StrongKeyWeakValueSegment) strongKeyWeakValueSegment).queueForValues, nVarNewEntry);
                return nVarNewEntry;
            }

            @Override // com.google.common.collect.MapMakerInternalMap.i
            public n newEntry(StrongKeyWeakValueSegment<Object, Object> strongKeyWeakValueSegment, Object obj, int i10, n nVar) {
                return nVar == null ? new n(obj, i10, null) : new b(obj, i10, nVar);
            }

            @Override // com.google.common.collect.MapMakerInternalMap.i
            public StrongKeyWeakValueSegment<Object, Object> newSegment(MapMakerInternalMap<Object, Object, n, StrongKeyWeakValueSegment<Object, Object>> mapMakerInternalMap, int i10) {
                return new StrongKeyWeakValueSegment<>(mapMakerInternalMap, i10);
            }

            @Override // com.google.common.collect.MapMakerInternalMap.i
            public void setValue(StrongKeyWeakValueSegment<Object, Object> strongKeyWeakValueSegment, n nVar, Object obj) {
                v vVar = nVar.f26845c;
                nVar.f26845c = new w(((StrongKeyWeakValueSegment) strongKeyWeakValueSegment).queueForValues, obj, nVar);
                vVar.clear();
            }
        }

        private static final class b extends n {

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            private final n f26847e;

            b(Object obj, int i10, n nVar) {
                super(obj, i10, null);
                this.f26847e = nVar;
            }

            @Override // com.google.common.collect.MapMakerInternalMap.b, com.google.common.collect.MapMakerInternalMap.h
            public n getNext() {
                return this.f26847e;
            }
        }

        /* synthetic */ n(Object obj, int i10, a aVar) {
            this(obj, i10);
        }

        @Override // com.google.common.collect.MapMakerInternalMap.b, com.google.common.collect.MapMakerInternalMap.h
        public final Object getValue() {
            return this.f26845c.get();
        }

        @Override // com.google.common.collect.MapMakerInternalMap.u
        public final v getValueReference() {
            return this.f26845c;
        }

        private n(Object obj, int i10) {
            super(obj, i10);
            this.f26845c = MapMakerInternalMap.l();
        }
    }

    interface o extends h {
        @Override // com.google.common.collect.MapMakerInternalMap.h
        /* synthetic */ int getHash();

        @Override // com.google.common.collect.MapMakerInternalMap.h
        /* synthetic */ Object getKey();

        @Override // com.google.common.collect.MapMakerInternalMap.h
        /* synthetic */ h getNext();

        @Override // com.google.common.collect.MapMakerInternalMap.h
        /* synthetic */ Object getValue();
    }

    final class p extends g {
        p() {
            super();
        }

        @Override // com.google.common.collect.MapMakerInternalMap.g, java.util.Iterator
        public V next() {
            return (V) c().getValue();
        }
    }

    final class q extends AbstractCollection {
        q() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            MapMakerInternalMap.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object obj) {
            return MapMakerInternalMap.this.containsValue(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean isEmpty() {
            return MapMakerInternalMap.this.isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator<V> iterator() {
            return new p();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return MapMakerInternalMap.this.size();
        }
    }

    static class r extends c implements o {

        static final class a implements i {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private static final a f26850a = new a();

            a() {
            }

            static a a() {
                return f26850a;
            }

            @Override // com.google.common.collect.MapMakerInternalMap.i
            public Strength keyStrength() {
                return Strength.WEAK;
            }

            @Override // com.google.common.collect.MapMakerInternalMap.i
            public /* bridge */ /* synthetic */ Segment newSegment(MapMakerInternalMap mapMakerInternalMap, int i10) {
                return newSegment((MapMakerInternalMap<Object, MapMaker.Dummy, r, WeakKeyDummyValueSegment<Object>>) mapMakerInternalMap, i10);
            }

            @Override // com.google.common.collect.MapMakerInternalMap.i
            public void setValue(WeakKeyDummyValueSegment<Object> weakKeyDummyValueSegment, r rVar, MapMaker.Dummy dummy) {
            }

            @Override // com.google.common.collect.MapMakerInternalMap.i
            public Strength valueStrength() {
                return Strength.STRONG;
            }

            @Override // com.google.common.collect.MapMakerInternalMap.i
            public r copy(WeakKeyDummyValueSegment<Object> weakKeyDummyValueSegment, r rVar, r rVar2) {
                Object key = rVar.getKey();
                if (key == null) {
                    return null;
                }
                return newEntry(weakKeyDummyValueSegment, key, rVar.f26827a, rVar2);
            }

            @Override // com.google.common.collect.MapMakerInternalMap.i
            public r newEntry(WeakKeyDummyValueSegment<Object> weakKeyDummyValueSegment, Object obj, int i10, r rVar) {
                return rVar == null ? new r(((WeakKeyDummyValueSegment) weakKeyDummyValueSegment).queueForKeys, obj, i10, null) : new b(((WeakKeyDummyValueSegment) weakKeyDummyValueSegment).queueForKeys, obj, i10, rVar, null);
            }

            @Override // com.google.common.collect.MapMakerInternalMap.i
            public WeakKeyDummyValueSegment<Object> newSegment(MapMakerInternalMap<Object, MapMaker.Dummy, r, WeakKeyDummyValueSegment<Object>> mapMakerInternalMap, int i10) {
                return new WeakKeyDummyValueSegment<>(mapMakerInternalMap, i10);
            }
        }

        private static final class b extends r {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final r f26851b;

            /* synthetic */ b(ReferenceQueue referenceQueue, Object obj, int i10, r rVar, a aVar) {
                this(referenceQueue, obj, i10, rVar);
            }

            @Override // com.google.common.collect.MapMakerInternalMap.r, com.google.common.collect.MapMakerInternalMap.c, com.google.common.collect.MapMakerInternalMap.h
            public /* bridge */ /* synthetic */ Object getValue() {
                return super.getValue();
            }

            private b(ReferenceQueue referenceQueue, Object obj, int i10, r rVar) {
                super(referenceQueue, obj, i10, null);
                this.f26851b = rVar;
            }

            @Override // com.google.common.collect.MapMakerInternalMap.c, com.google.common.collect.MapMakerInternalMap.h
            public r getNext() {
                return this.f26851b;
            }
        }

        /* synthetic */ r(ReferenceQueue referenceQueue, Object obj, int i10, a aVar) {
            this(referenceQueue, obj, i10);
        }

        private r(ReferenceQueue referenceQueue, Object obj, int i10) {
            super(referenceQueue, obj, i10);
        }

        @Override // com.google.common.collect.MapMakerInternalMap.c, com.google.common.collect.MapMakerInternalMap.h
        public final MapMaker.Dummy getValue() {
            return MapMaker.Dummy.VALUE;
        }
    }

    static class s extends c implements o {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private volatile Object f26852b;

        static final class a implements i {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private static final a f26853a = new a();

            a() {
            }

            static a a() {
                return f26853a;
            }

            @Override // com.google.common.collect.MapMakerInternalMap.i
            public Strength keyStrength() {
                return Strength.WEAK;
            }

            @Override // com.google.common.collect.MapMakerInternalMap.i
            public /* bridge */ /* synthetic */ Segment newSegment(MapMakerInternalMap mapMakerInternalMap, int i10) {
                return newSegment((MapMakerInternalMap<Object, Object, s, WeakKeyStrongValueSegment<Object, Object>>) mapMakerInternalMap, i10);
            }

            @Override // com.google.common.collect.MapMakerInternalMap.i
            public Strength valueStrength() {
                return Strength.STRONG;
            }

            @Override // com.google.common.collect.MapMakerInternalMap.i
            public s copy(WeakKeyStrongValueSegment<Object, Object> weakKeyStrongValueSegment, s sVar, s sVar2) {
                Object key = sVar.getKey();
                if (key == null) {
                    return null;
                }
                s sVarNewEntry = newEntry(weakKeyStrongValueSegment, key, sVar.f26827a, sVar2);
                sVarNewEntry.f26852b = sVar.f26852b;
                return sVarNewEntry;
            }

            @Override // com.google.common.collect.MapMakerInternalMap.i
            public s newEntry(WeakKeyStrongValueSegment<Object, Object> weakKeyStrongValueSegment, Object obj, int i10, s sVar) {
                return sVar == null ? new s(((WeakKeyStrongValueSegment) weakKeyStrongValueSegment).queueForKeys, obj, i10, null) : new b(((WeakKeyStrongValueSegment) weakKeyStrongValueSegment).queueForKeys, obj, i10, sVar, null);
            }

            @Override // com.google.common.collect.MapMakerInternalMap.i
            public WeakKeyStrongValueSegment<Object, Object> newSegment(MapMakerInternalMap<Object, Object, s, WeakKeyStrongValueSegment<Object, Object>> mapMakerInternalMap, int i10) {
                return new WeakKeyStrongValueSegment<>(mapMakerInternalMap, i10);
            }

            @Override // com.google.common.collect.MapMakerInternalMap.i
            public void setValue(WeakKeyStrongValueSegment<Object, Object> weakKeyStrongValueSegment, s sVar, Object obj) {
                sVar.f26852b = obj;
            }
        }

        private static final class b extends s {

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private final s f26854c;

            /* synthetic */ b(ReferenceQueue referenceQueue, Object obj, int i10, s sVar, a aVar) {
                this(referenceQueue, obj, i10, sVar);
            }

            private b(ReferenceQueue referenceQueue, Object obj, int i10, s sVar) {
                super(referenceQueue, obj, i10, null);
                this.f26854c = sVar;
            }

            @Override // com.google.common.collect.MapMakerInternalMap.c, com.google.common.collect.MapMakerInternalMap.h
            public s getNext() {
                return this.f26854c;
            }
        }

        /* synthetic */ s(ReferenceQueue referenceQueue, Object obj, int i10, a aVar) {
            this(referenceQueue, obj, i10);
        }

        @Override // com.google.common.collect.MapMakerInternalMap.c, com.google.common.collect.MapMakerInternalMap.h
        public final Object getValue() {
            return this.f26852b;
        }

        private s(ReferenceQueue referenceQueue, Object obj, int i10) {
            super(referenceQueue, obj, i10);
            this.f26852b = null;
        }
    }

    static class t extends c implements u {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private volatile v f26855b;

        static final class a implements i {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private static final a f26856a = new a();

            a() {
            }

            static a a() {
                return f26856a;
            }

            @Override // com.google.common.collect.MapMakerInternalMap.i
            public Strength keyStrength() {
                return Strength.WEAK;
            }

            @Override // com.google.common.collect.MapMakerInternalMap.i
            public /* bridge */ /* synthetic */ Segment newSegment(MapMakerInternalMap mapMakerInternalMap, int i10) {
                return newSegment((MapMakerInternalMap<Object, Object, t, WeakKeyWeakValueSegment<Object, Object>>) mapMakerInternalMap, i10);
            }

            @Override // com.google.common.collect.MapMakerInternalMap.i
            public Strength valueStrength() {
                return Strength.WEAK;
            }

            @Override // com.google.common.collect.MapMakerInternalMap.i
            public t copy(WeakKeyWeakValueSegment<Object, Object> weakKeyWeakValueSegment, t tVar, t tVar2) {
                Object key = tVar.getKey();
                if (key == null || Segment.q(tVar)) {
                    return null;
                }
                t tVarNewEntry = newEntry(weakKeyWeakValueSegment, key, tVar.f26827a, tVar2);
                tVarNewEntry.f26855b = tVar.f26855b.copyFor(((WeakKeyWeakValueSegment) weakKeyWeakValueSegment).queueForValues, tVarNewEntry);
                return tVarNewEntry;
            }

            @Override // com.google.common.collect.MapMakerInternalMap.i
            public t newEntry(WeakKeyWeakValueSegment<Object, Object> weakKeyWeakValueSegment, Object obj, int i10, t tVar) {
                return tVar == null ? new t(((WeakKeyWeakValueSegment) weakKeyWeakValueSegment).queueForKeys, obj, i10) : new b(((WeakKeyWeakValueSegment) weakKeyWeakValueSegment).queueForKeys, obj, i10, tVar);
            }

            @Override // com.google.common.collect.MapMakerInternalMap.i
            public WeakKeyWeakValueSegment<Object, Object> newSegment(MapMakerInternalMap<Object, Object, t, WeakKeyWeakValueSegment<Object, Object>> mapMakerInternalMap, int i10) {
                return new WeakKeyWeakValueSegment<>(mapMakerInternalMap, i10);
            }

            @Override // com.google.common.collect.MapMakerInternalMap.i
            public void setValue(WeakKeyWeakValueSegment<Object, Object> weakKeyWeakValueSegment, t tVar, Object obj) {
                v vVar = tVar.f26855b;
                tVar.f26855b = new w(((WeakKeyWeakValueSegment) weakKeyWeakValueSegment).queueForValues, obj, tVar);
                vVar.clear();
            }
        }

        private static final class b extends t {

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private final t f26857c;

            b(ReferenceQueue referenceQueue, Object obj, int i10, t tVar) {
                super(referenceQueue, obj, i10);
                this.f26857c = tVar;
            }

            @Override // com.google.common.collect.MapMakerInternalMap.c, com.google.common.collect.MapMakerInternalMap.h
            public t getNext() {
                return this.f26857c;
            }
        }

        t(ReferenceQueue referenceQueue, Object obj, int i10) {
            super(referenceQueue, obj, i10);
            this.f26855b = MapMakerInternalMap.l();
        }

        @Override // com.google.common.collect.MapMakerInternalMap.c, com.google.common.collect.MapMakerInternalMap.h
        public final Object getValue() {
            return this.f26855b.get();
        }

        @Override // com.google.common.collect.MapMakerInternalMap.u
        public final v getValueReference() {
            return this.f26855b;
        }
    }

    interface u extends h {
        @Override // com.google.common.collect.MapMakerInternalMap.h
        /* synthetic */ int getHash();

        @Override // com.google.common.collect.MapMakerInternalMap.h
        /* synthetic */ Object getKey();

        @Override // com.google.common.collect.MapMakerInternalMap.h
        /* synthetic */ h getNext();

        @Override // com.google.common.collect.MapMakerInternalMap.h
        /* synthetic */ Object getValue();

        v getValueReference();
    }

    interface v {
        void clear();

        v copyFor(ReferenceQueue<Object> referenceQueue, h hVar);

        Object get();

        h getEntry();
    }

    static final class w extends WeakReference implements v {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final h f26858a;

        w(ReferenceQueue referenceQueue, Object obj, h hVar) {
            super(obj, referenceQueue);
            this.f26858a = hVar;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.v
        public v copyFor(ReferenceQueue<Object> referenceQueue, h hVar) {
            return new w(referenceQueue, get(), hVar);
        }

        @Override // com.google.common.collect.MapMakerInternalMap.v
        public h getEntry() {
            return this.f26858a;
        }
    }

    final class x extends com.google.common.collect.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Object f26859a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f26860b;

        x(Object obj, Object obj2) {
            this.f26859a = obj;
            this.f26860b = obj2;
        }

        @Override // com.google.common.collect.b, java.util.Map.Entry
        public boolean equals(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            return this.f26859a.equals(entry.getKey()) && this.f26860b.equals(entry.getValue());
        }

        @Override // com.google.common.collect.b, java.util.Map.Entry
        public K getKey() {
            return (K) this.f26859a;
        }

        @Override // com.google.common.collect.b, java.util.Map.Entry
        public V getValue() {
            return (V) this.f26860b;
        }

        @Override // com.google.common.collect.b, java.util.Map.Entry
        public int hashCode() {
            return this.f26859a.hashCode() ^ this.f26860b.hashCode();
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.common.collect.b, java.util.Map.Entry
        public V setValue(V v10) {
            V v11 = (V) MapMakerInternalMap.this.put(this.f26859a, v10);
            this.f26860b = v10;
            return v11;
        }
    }

    private MapMakerInternalMap(MapMaker mapMaker, i iVar) {
        this.concurrencyLevel = Math.min(mapMaker.a(), 65536);
        this.keyEquivalence = mapMaker.c();
        this.f26817e = iVar;
        int iMin = Math.min(mapMaker.b(), 1073741824);
        int i10 = 0;
        int i11 = 1;
        int i12 = 0;
        int i13 = 1;
        while (i13 < this.concurrencyLevel) {
            i12++;
            i13 <<= 1;
        }
        this.f26815b = 32 - i12;
        this.f26814a = i13 - 1;
        this.f26816c = g(i13);
        int i14 = iMin / i13;
        while (i11 < (i13 * i14 < iMin ? i14 + 1 : i14)) {
            i11 <<= 1;
        }
        while (true) {
            Segment[] segmentArr = this.f26816c;
            if (i10 >= segmentArr.length) {
                return;
            }
            segmentArr[i10] = b(i11);
            i10++;
        }
    }

    static MapMakerInternalMap a(MapMaker mapMaker) {
        Strength strengthD = mapMaker.d();
        Strength strength = Strength.STRONG;
        if (strengthD == strength && mapMaker.e() == strength) {
            return new MapMakerInternalMap(mapMaker, m.a.a());
        }
        if (mapMaker.d() == strength && mapMaker.e() == Strength.WEAK) {
            return new MapMakerInternalMap(mapMaker, n.a.a());
        }
        Strength strengthD2 = mapMaker.d();
        Strength strength2 = Strength.WEAK;
        if (strengthD2 == strength2 && mapMaker.e() == strength) {
            return new MapMakerInternalMap(mapMaker, s.a.a());
        }
        if (mapMaker.d() == strength2 && mapMaker.e() == strength2) {
            return new MapMakerInternalMap(mapMaker, t.a.a());
        }
        throw new AssertionError();
    }

    static MapMakerInternalMap c(MapMaker mapMaker) {
        Strength strengthD = mapMaker.d();
        Strength strength = Strength.STRONG;
        if (strengthD == strength && mapMaker.e() == strength) {
            return new MapMakerInternalMap(mapMaker, l.a.a());
        }
        Strength strengthD2 = mapMaker.d();
        Strength strength2 = Strength.WEAK;
        if (strengthD2 == strength2 && mapMaker.e() == strength) {
            return new MapMakerInternalMap(mapMaker, r.a.a());
        }
        if (mapMaker.e() == strength2) {
            throw new IllegalArgumentException("Map cannot have both weak and dummy values");
        }
        throw new AssertionError();
    }

    static int j(int i10) {
        int i11 = i10 + ((i10 << 15) ^ (-12931));
        int i12 = i11 ^ (i11 >>> 10);
        int i13 = i12 + (i12 << 3);
        int i14 = i13 ^ (i13 >>> 6);
        int i15 = i14 + (i14 << 2) + (i14 << 14);
        return i15 ^ (i15 >>> 16);
    }

    static v l() {
        return f26813i;
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializationProxy");
    }

    Segment b(int i10) {
        return this.f26817e.newSegment(this, i10);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        for (Segment segment : this.f26816c) {
            segment.d();
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        if (obj == null) {
            return false;
        }
        int iF = f(obj);
        return k(iF).f(obj, iF);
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
        Segment[] segmentArr = this.f26816c;
        long j10 = -1;
        int i10 = 0;
        while (i10 < 3) {
            int length = segmentArr.length;
            long j11 = 0;
            for (?? r10 = z10; r10 < length; r10++) {
                Segment segment = segmentArr[r10];
                int i11 = segment.count;
                AtomicReferenceArray<E> atomicReferenceArray = segment.table;
                for (?? r13 = z10; r13 < atomicReferenceArray.length(); r13++) {
                    for (E next = atomicReferenceArray.get(r13); next != null; next = next.getNext()) {
                        Object objO = segment.o(next);
                        if (objO != null && m().equivalent(obj, objO)) {
                            return true;
                        }
                    }
                }
                j11 += (long) segment.modCount;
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

    h d(Object obj) {
        if (obj == null) {
            return null;
        }
        int iF = f(obj);
        return k(iF).l(obj, iF);
    }

    Object e(h hVar) {
        if (hVar.getKey() == null) {
            return null;
        }
        return hVar.getValue();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        Set<Map.Entry<K, V>> set = this.f26820h;
        if (set != null) {
            return set;
        }
        f fVar = new f();
        this.f26820h = fVar;
        return fVar;
    }

    int f(Object obj) {
        return j(this.keyEquivalence.hash(obj));
    }

    final Segment[] g(int i10) {
        return new Segment[i10];
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V get(Object obj) {
        if (obj == null) {
            return null;
        }
        int iF = f(obj);
        return (V) k(iF).k(obj, iF);
    }

    void h(h hVar) {
        int hash = hVar.getHash();
        k(hash).x(hVar, hash);
    }

    void i(v vVar) {
        h entry = vVar.getEntry();
        int hash = entry.getHash();
        k(hash).y(entry.getKey(), hash, vVar);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean isEmpty() {
        Segment[] segmentArr = this.f26816c;
        long j10 = 0;
        for (int i10 = 0; i10 < segmentArr.length; i10++) {
            if (segmentArr[i10].count != 0) {
                return false;
            }
            j10 += (long) segmentArr[i10].modCount;
        }
        if (j10 == 0) {
            return true;
        }
        for (int i11 = 0; i11 < segmentArr.length; i11++) {
            if (segmentArr[i11].count != 0) {
                return false;
            }
            j10 -= (long) segmentArr[i11].modCount;
        }
        return j10 == 0;
    }

    Segment k(int i10) {
        return this.f26816c[(i10 >>> this.f26815b) & this.f26814a];
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<K> keySet() {
        Set<K> set = this.f26818f;
        if (set != null) {
            return set;
        }
        k kVar = new k();
        this.f26818f = kVar;
        return kVar;
    }

    Equivalence m() {
        return this.f26817e.valueStrength().g();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V put(K k10, V v10) {
        Preconditions.checkNotNull(k10);
        Preconditions.checkNotNull(v10);
        int iF = f(k10);
        return (V) k(iF).w(k10, iF, v10, false);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void putAll(Map<? extends K, ? extends V> map) {
        for (Map.Entry<? extends K, ? extends V> entry : map.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public V putIfAbsent(K k10, V v10) {
        Preconditions.checkNotNull(k10);
        Preconditions.checkNotNull(v10);
        int iF = f(k10);
        return (V) k(iF).w(k10, iF, v10, true);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V remove(Object obj) {
        if (obj == null) {
            return null;
        }
        int iF = f(obj);
        return (V) k(iF).z(obj, iF);
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public boolean replace(K k10, V v10, V v11) {
        Preconditions.checkNotNull(k10);
        Preconditions.checkNotNull(v11);
        if (v10 == null) {
            return false;
        }
        int iF = f(k10);
        return k(iF).D(k10, iF, v10, v11);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        long j10 = 0;
        for (Segment segment : this.f26816c) {
            j10 += (long) segment.count;
        }
        return Ints.saturatedCast(j10);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Collection<V> values() {
        Collection<V> collection = this.f26819g;
        if (collection != null) {
            return collection;
        }
        q qVar = new q();
        this.f26819g = qVar;
        return qVar;
    }

    Object writeReplace() {
        return new SerializationProxy(this.f26817e.keyStrength(), this.f26817e.valueStrength(), this.keyEquivalence, this.f26817e.valueStrength().g(), this.concurrencyLevel, this);
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public boolean remove(Object obj, Object obj2) {
        if (obj == null || obj2 == null) {
            return false;
        }
        int iF = f(obj);
        return k(iF).A(obj, iF, obj2);
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public V replace(K k10, V v10) {
        Preconditions.checkNotNull(k10);
        Preconditions.checkNotNull(v10);
        int iF = f(k10);
        return (V) k(iF).C(k10, iF, v10);
    }
}
