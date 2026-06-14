package com.google.common.collect;

import com.google.common.base.Preconditions;
import com.google.common.collect.i5;
import com.google.common.collect.q4;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.Collection;
import java.util.Comparator;
import java.util.Deque;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.NavigableMap;
import java.util.NavigableSet;
import java.util.Queue;
import java.util.RandomAccess;
import java.util.Set;
import java.util.SortedMap;
import java.util.SortedSet;

/* JADX INFO: loaded from: classes6.dex */
abstract class Synchronized {

    static final class SynchronizedAsMap<K, V> extends SynchronizedMap<K, Collection<V>> {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        transient Set f27163e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        transient Collection f27164f;

        SynchronizedAsMap(Map map, Object obj) {
            super(map, obj);
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedMap, java.util.Map
        public boolean containsValue(Object obj) {
            return values().contains(obj);
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedMap, java.util.Map
        public Set<Map.Entry<K, Collection<V>>> entrySet() {
            Set<Map.Entry<K, Collection<V>>> set;
            synchronized (this.mutex) {
                try {
                    if (this.f27163e == null) {
                        this.f27163e = new SynchronizedAsMapEntries(h().entrySet(), this.mutex);
                    }
                    set = this.f27163e;
                } catch (Throwable th) {
                    throw th;
                }
            }
            return set;
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedMap, java.util.Map
        public Collection<Collection<V>> values() {
            Collection<Collection<V>> collection;
            synchronized (this.mutex) {
                try {
                    if (this.f27164f == null) {
                        this.f27164f = new SynchronizedAsMapValues(h().values(), this.mutex);
                    }
                    collection = this.f27164f;
                } catch (Throwable th) {
                    throw th;
                }
            }
            return collection;
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedMap, java.util.Map
        public Collection<V> get(Object obj) {
            Collection<V> collectionA;
            synchronized (this.mutex) {
                Collection collection = (Collection) super.get(obj);
                collectionA = collection == null ? null : Synchronized.A(collection, this.mutex);
            }
            return collectionA;
        }
    }

    static final class SynchronizedAsMapValues<V> extends SynchronizedCollection<Collection<V>> {
        private static final long serialVersionUID = 0;

        class a extends w5 {
            a(Iterator it) {
                super(it);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            @Override // com.google.common.collect.w5
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public Collection a(Collection collection) {
                return Synchronized.A(collection, SynchronizedAsMapValues.this.mutex);
            }
        }

        SynchronizedAsMapValues(Collection collection, Object obj) {
            super(collection, obj);
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Collection<V>> iterator() {
            return new a(super.iterator());
        }
    }

    static final class SynchronizedBiMap<K, V> extends SynchronizedMap<K, V> implements k, Serializable {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private transient Set f27169e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private transient k f27170f;

        @Override // com.google.common.collect.k
        public V forcePut(K k10, V v10) {
            V v11;
            synchronized (this.mutex) {
                v11 = (V) g().forcePut(k10, v10);
            }
            return v11;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.Synchronized.SynchronizedMap
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public k h() {
            return (k) super.h();
        }

        @Override // com.google.common.collect.k
        public k inverse() {
            k kVar;
            synchronized (this.mutex) {
                try {
                    if (this.f27170f == null) {
                        this.f27170f = new SynchronizedBiMap(g().inverse(), this.mutex, this);
                    }
                    kVar = this.f27170f;
                } catch (Throwable th) {
                    throw th;
                }
            }
            return kVar;
        }

        private SynchronizedBiMap(k kVar, Object obj, k kVar2) {
            super(kVar, obj);
            this.f27170f = kVar2;
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedMap, java.util.Map
        public Set<V> values() {
            Set<V> set;
            synchronized (this.mutex) {
                try {
                    if (this.f27169e == null) {
                        this.f27169e = Synchronized.u(g().values(), this.mutex);
                    }
                    set = this.f27169e;
                } catch (Throwable th) {
                    throw th;
                }
            }
            return set;
        }
    }

    static class SynchronizedCollection<E> extends SynchronizedObject implements Collection<E> {
        private static final long serialVersionUID = 0;

        @Override // java.util.Collection
        public boolean add(E e10) {
            boolean zAdd;
            synchronized (this.mutex) {
                zAdd = h().add(e10);
            }
            return zAdd;
        }

        @Override // java.util.Collection
        public boolean addAll(Collection<? extends E> collection) {
            boolean zAddAll;
            synchronized (this.mutex) {
                zAddAll = h().addAll(collection);
            }
            return zAddAll;
        }

        @Override // java.util.Collection
        public void clear() {
            synchronized (this.mutex) {
                h().clear();
            }
        }

        public boolean contains(Object obj) {
            boolean zContains;
            synchronized (this.mutex) {
                zContains = h().contains(obj);
            }
            return zContains;
        }

        public boolean containsAll(Collection<?> collection) {
            boolean zContainsAll;
            synchronized (this.mutex) {
                zContainsAll = h().containsAll(collection);
            }
            return zContainsAll;
        }

        /* JADX INFO: renamed from: g */
        Collection h() {
            return (Collection) super.d();
        }

        @Override // java.util.Collection
        public boolean isEmpty() {
            boolean zIsEmpty;
            synchronized (this.mutex) {
                zIsEmpty = h().isEmpty();
            }
            return zIsEmpty;
        }

        public Iterator<E> iterator() {
            return h().iterator();
        }

        public boolean remove(Object obj) {
            boolean zRemove;
            synchronized (this.mutex) {
                zRemove = h().remove(obj);
            }
            return zRemove;
        }

        public boolean removeAll(Collection<?> collection) {
            boolean zRemoveAll;
            synchronized (this.mutex) {
                zRemoveAll = h().removeAll(collection);
            }
            return zRemoveAll;
        }

        public boolean retainAll(Collection<?> collection) {
            boolean zRetainAll;
            synchronized (this.mutex) {
                zRetainAll = h().retainAll(collection);
            }
            return zRetainAll;
        }

        @Override // java.util.Collection
        public int size() {
            int size;
            synchronized (this.mutex) {
                size = h().size();
            }
            return size;
        }

        public Object[] toArray() {
            Object[] array;
            synchronized (this.mutex) {
                array = h().toArray();
            }
            return array;
        }

        private SynchronizedCollection(Collection collection, Object obj) {
            super(collection, obj);
        }

        public <T> T[] toArray(T[] tArr) {
            T[] tArr2;
            synchronized (this.mutex) {
                tArr2 = (T[]) h().toArray(tArr);
            }
            return tArr2;
        }
    }

    static final class SynchronizedDeque<E> extends SynchronizedQueue<E> implements Deque<E> {
        private static final long serialVersionUID = 0;

        SynchronizedDeque(Deque deque, Object obj) {
            super(deque, obj);
        }

        @Override // java.util.Deque
        public void addFirst(E e10) {
            synchronized (this.mutex) {
                g().addFirst(e10);
            }
        }

        @Override // java.util.Deque
        public void addLast(E e10) {
            synchronized (this.mutex) {
                g().addLast(e10);
            }
        }

        @Override // java.util.Deque
        public Iterator<E> descendingIterator() {
            Iterator<E> itDescendingIterator;
            synchronized (this.mutex) {
                itDescendingIterator = g().descendingIterator();
            }
            return itDescendingIterator;
        }

        @Override // java.util.Deque
        public E getFirst() {
            E e10;
            synchronized (this.mutex) {
                e10 = (E) g().getFirst();
            }
            return e10;
        }

        @Override // java.util.Deque
        public E getLast() {
            E e10;
            synchronized (this.mutex) {
                e10 = (E) g().getLast();
            }
            return e10;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.Synchronized.SynchronizedQueue
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Deque h() {
            return (Deque) super.h();
        }

        @Override // java.util.Deque
        public boolean offerFirst(E e10) {
            boolean zOfferFirst;
            synchronized (this.mutex) {
                zOfferFirst = g().offerFirst(e10);
            }
            return zOfferFirst;
        }

        @Override // java.util.Deque
        public boolean offerLast(E e10) {
            boolean zOfferLast;
            synchronized (this.mutex) {
                zOfferLast = g().offerLast(e10);
            }
            return zOfferLast;
        }

        @Override // java.util.Deque
        public E peekFirst() {
            E e10;
            synchronized (this.mutex) {
                e10 = (E) g().peekFirst();
            }
            return e10;
        }

        @Override // java.util.Deque
        public E peekLast() {
            E e10;
            synchronized (this.mutex) {
                e10 = (E) g().peekLast();
            }
            return e10;
        }

        @Override // java.util.Deque
        public E pollFirst() {
            E e10;
            synchronized (this.mutex) {
                e10 = (E) g().pollFirst();
            }
            return e10;
        }

        @Override // java.util.Deque
        public E pollLast() {
            E e10;
            synchronized (this.mutex) {
                e10 = (E) g().pollLast();
            }
            return e10;
        }

        @Override // java.util.Deque
        public E pop() {
            E e10;
            synchronized (this.mutex) {
                e10 = (E) g().pop();
            }
            return e10;
        }

        @Override // java.util.Deque
        public void push(E e10) {
            synchronized (this.mutex) {
                g().push(e10);
            }
        }

        @Override // java.util.Deque
        public E removeFirst() {
            E e10;
            synchronized (this.mutex) {
                e10 = (E) g().removeFirst();
            }
            return e10;
        }

        @Override // java.util.Deque
        public boolean removeFirstOccurrence(Object obj) {
            boolean zRemoveFirstOccurrence;
            synchronized (this.mutex) {
                zRemoveFirstOccurrence = g().removeFirstOccurrence(obj);
            }
            return zRemoveFirstOccurrence;
        }

        @Override // java.util.Deque
        public E removeLast() {
            E e10;
            synchronized (this.mutex) {
                e10 = (E) g().removeLast();
            }
            return e10;
        }

        @Override // java.util.Deque
        public boolean removeLastOccurrence(Object obj) {
            boolean zRemoveLastOccurrence;
            synchronized (this.mutex) {
                zRemoveLastOccurrence = g().removeLastOccurrence(obj);
            }
            return zRemoveLastOccurrence;
        }
    }

    static final class SynchronizedEntry<K, V> extends SynchronizedObject implements Map.Entry<K, V> {
        private static final long serialVersionUID = 0;

        SynchronizedEntry(Map.Entry entry, Object obj) {
            super(entry, obj);
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            boolean zEquals;
            synchronized (this.mutex) {
                zEquals = g().equals(obj);
            }
            return zEquals;
        }

        Map.Entry g() {
            return (Map.Entry) super.d();
        }

        @Override // java.util.Map.Entry
        public K getKey() {
            K k10;
            synchronized (this.mutex) {
                k10 = (K) g().getKey();
            }
            return k10;
        }

        @Override // java.util.Map.Entry
        public V getValue() {
            V v10;
            synchronized (this.mutex) {
                v10 = (V) g().getValue();
            }
            return v10;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            int iHashCode;
            synchronized (this.mutex) {
                iHashCode = g().hashCode();
            }
            return iHashCode;
        }

        @Override // java.util.Map.Entry
        public V setValue(V v10) {
            V v11;
            synchronized (this.mutex) {
                v11 = (V) g().setValue(v10);
            }
            return v11;
        }
    }

    static class SynchronizedList<E> extends SynchronizedCollection<E> implements List<E> {
        private static final long serialVersionUID = 0;

        SynchronizedList(List list, Object obj) {
            super(list, obj);
        }

        @Override // java.util.List
        public void add(int i10, E e10) {
            synchronized (this.mutex) {
                h().add(i10, e10);
            }
        }

        @Override // java.util.List
        public boolean addAll(int i10, Collection<? extends E> collection) {
            boolean zAddAll;
            synchronized (this.mutex) {
                zAddAll = h().addAll(i10, collection);
            }
            return zAddAll;
        }

        @Override // java.util.Collection, java.util.List
        public boolean equals(Object obj) {
            boolean zEquals;
            if (obj == this) {
                return true;
            }
            synchronized (this.mutex) {
                zEquals = h().equals(obj);
            }
            return zEquals;
        }

        @Override // java.util.List
        public E get(int i10) {
            E e10;
            synchronized (this.mutex) {
                e10 = (E) h().get(i10);
            }
            return e10;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.Synchronized.SynchronizedCollection
        public List h() {
            return (List) super.h();
        }

        @Override // java.util.Collection, java.util.List
        public int hashCode() {
            int iHashCode;
            synchronized (this.mutex) {
                iHashCode = h().hashCode();
            }
            return iHashCode;
        }

        @Override // java.util.List
        public int indexOf(Object obj) {
            int iIndexOf;
            synchronized (this.mutex) {
                iIndexOf = h().indexOf(obj);
            }
            return iIndexOf;
        }

        @Override // java.util.List
        public int lastIndexOf(Object obj) {
            int iLastIndexOf;
            synchronized (this.mutex) {
                iLastIndexOf = h().lastIndexOf(obj);
            }
            return iLastIndexOf;
        }

        @Override // java.util.List
        public ListIterator<E> listIterator() {
            return h().listIterator();
        }

        @Override // java.util.List
        public E remove(int i10) {
            E e10;
            synchronized (this.mutex) {
                e10 = (E) h().remove(i10);
            }
            return e10;
        }

        @Override // java.util.List
        public E set(int i10, E e10) {
            E e11;
            synchronized (this.mutex) {
                e11 = (E) h().set(i10, e10);
            }
            return e11;
        }

        @Override // java.util.List
        public List<E> subList(int i10, int i11) {
            List<E> listJ;
            synchronized (this.mutex) {
                listJ = Synchronized.j(h().subList(i10, i11), this.mutex);
            }
            return listJ;
        }

        @Override // java.util.List
        public ListIterator<E> listIterator(int i10) {
            return h().listIterator(i10);
        }
    }

    static final class SynchronizedListMultimap<K, V> extends SynchronizedMultimap<K, V> implements e4 {
        private static final long serialVersionUID = 0;

        SynchronizedListMultimap(e4 e4Var, Object obj) {
            super(e4Var, obj);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.Synchronized.SynchronizedMultimap
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public e4 g() {
            return (e4) super.g();
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedMultimap, com.google.common.collect.m4, com.google.common.collect.e4
        public List<V> get(K k10) {
            List<V> listJ;
            synchronized (this.mutex) {
                listJ = Synchronized.j(g().get((Object) k10), this.mutex);
            }
            return listJ;
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedMultimap, com.google.common.collect.m4, com.google.common.collect.e4
        public List<V> removeAll(Object obj) {
            List<V> list;
            synchronized (this.mutex) {
                list = (List<V>) g().removeAll(obj);
            }
            return list;
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedMultimap, com.google.common.collect.m4, com.google.common.collect.e4
        public List<V> replaceValues(K k10, Iterable<? extends V> iterable) {
            List<V> list;
            synchronized (this.mutex) {
                list = (List<V>) g().replaceValues((Object) k10, (Iterable<Object>) iterable);
            }
            return list;
        }
    }

    static class SynchronizedMap<K, V> extends SynchronizedObject implements Map<K, V> {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        transient Set f27171a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        transient Collection f27172b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        transient Set f27173c;

        SynchronizedMap(Map map, Object obj) {
            super(map, obj);
        }

        @Override // java.util.Map
        public void clear() {
            synchronized (this.mutex) {
                h().clear();
            }
        }

        @Override // java.util.Map
        public boolean containsKey(Object obj) {
            boolean zContainsKey;
            synchronized (this.mutex) {
                zContainsKey = h().containsKey(obj);
            }
            return zContainsKey;
        }

        public boolean containsValue(Object obj) {
            boolean zContainsValue;
            synchronized (this.mutex) {
                zContainsValue = h().containsValue(obj);
            }
            return zContainsValue;
        }

        public Set<Map.Entry<K, V>> entrySet() {
            Set<Map.Entry<K, V>> set;
            synchronized (this.mutex) {
                try {
                    if (this.f27173c == null) {
                        this.f27173c = Synchronized.u(h().entrySet(), this.mutex);
                    }
                    set = this.f27173c;
                } catch (Throwable th) {
                    throw th;
                }
            }
            return set;
        }

        @Override // java.util.Map
        public boolean equals(Object obj) {
            boolean zEquals;
            if (obj == this) {
                return true;
            }
            synchronized (this.mutex) {
                zEquals = h().equals(obj);
            }
            return zEquals;
        }

        /* JADX INFO: renamed from: g */
        Map h() {
            return (Map) super.d();
        }

        public V get(Object obj) {
            V v10;
            synchronized (this.mutex) {
                v10 = (V) h().get(obj);
            }
            return v10;
        }

        @Override // java.util.Map
        public int hashCode() {
            int iHashCode;
            synchronized (this.mutex) {
                iHashCode = h().hashCode();
            }
            return iHashCode;
        }

        @Override // java.util.Map
        public boolean isEmpty() {
            boolean zIsEmpty;
            synchronized (this.mutex) {
                zIsEmpty = h().isEmpty();
            }
            return zIsEmpty;
        }

        @Override // java.util.Map
        public Set<K> keySet() {
            Set<K> set;
            synchronized (this.mutex) {
                try {
                    if (this.f27171a == null) {
                        this.f27171a = Synchronized.u(h().keySet(), this.mutex);
                    }
                    set = this.f27171a;
                } catch (Throwable th) {
                    throw th;
                }
            }
            return set;
        }

        @Override // java.util.Map
        public V put(K k10, V v10) {
            V v11;
            synchronized (this.mutex) {
                v11 = (V) h().put(k10, v10);
            }
            return v11;
        }

        @Override // java.util.Map
        public void putAll(Map<? extends K, ? extends V> map) {
            synchronized (this.mutex) {
                h().putAll(map);
            }
        }

        @Override // java.util.Map
        public V remove(Object obj) {
            V v10;
            synchronized (this.mutex) {
                v10 = (V) h().remove(obj);
            }
            return v10;
        }

        @Override // java.util.Map
        public int size() {
            int size;
            synchronized (this.mutex) {
                size = h().size();
            }
            return size;
        }

        public Collection<V> values() {
            Collection<V> collection;
            synchronized (this.mutex) {
                try {
                    if (this.f27172b == null) {
                        this.f27172b = Synchronized.h(h().values(), this.mutex);
                    }
                    collection = this.f27172b;
                } catch (Throwable th) {
                    throw th;
                }
            }
            return collection;
        }
    }

    static class SynchronizedObject implements Serializable {
        private static final long serialVersionUID = 0;
        final Object delegate;
        final Object mutex;

        SynchronizedObject(Object obj, Object obj2) {
            this.delegate = Preconditions.checkNotNull(obj);
            this.mutex = obj2 == null ? this : obj2;
        }

        private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
            synchronized (this.mutex) {
                objectOutputStream.defaultWriteObject();
            }
        }

        Object d() {
            return this.delegate;
        }

        public String toString() {
            String string;
            synchronized (this.mutex) {
                string = this.delegate.toString();
            }
            return string;
        }
    }

    static class SynchronizedQueue<E> extends SynchronizedCollection<E> implements Queue<E> {
        private static final long serialVersionUID = 0;

        SynchronizedQueue(Queue queue, Object obj) {
            super(queue, obj);
        }

        @Override // java.util.Queue
        public E element() {
            E e10;
            synchronized (this.mutex) {
                e10 = (E) h().element();
            }
            return e10;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.Synchronized.SynchronizedCollection
        public Queue h() {
            return (Queue) super.h();
        }

        @Override // java.util.Queue
        public boolean offer(E e10) {
            boolean zOffer;
            synchronized (this.mutex) {
                zOffer = h().offer(e10);
            }
            return zOffer;
        }

        @Override // java.util.Queue
        public E peek() {
            E e10;
            synchronized (this.mutex) {
                e10 = (E) h().peek();
            }
            return e10;
        }

        @Override // java.util.Queue
        public E poll() {
            E e10;
            synchronized (this.mutex) {
                e10 = (E) h().poll();
            }
            return e10;
        }

        @Override // java.util.Queue
        public E remove() {
            E e10;
            synchronized (this.mutex) {
                e10 = (E) h().remove();
            }
            return e10;
        }
    }

    static final class SynchronizedRandomAccessList<E> extends SynchronizedList<E> implements RandomAccess {
        private static final long serialVersionUID = 0;

        SynchronizedRandomAccessList(List list, Object obj) {
            super(list, obj);
        }
    }

    static class SynchronizedSet<E> extends SynchronizedCollection<E> implements Set<E> {
        private static final long serialVersionUID = 0;

        SynchronizedSet(Set set, Object obj) {
            super(set, obj);
        }

        public boolean equals(Object obj) {
            boolean zEquals;
            if (obj == this) {
                return true;
            }
            synchronized (this.mutex) {
                zEquals = h().equals(obj);
            }
            return zEquals;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.Synchronized.SynchronizedCollection
        public Set h() {
            return (Set) super.h();
        }

        @Override // java.util.Collection, java.util.Set
        public int hashCode() {
            int iHashCode;
            synchronized (this.mutex) {
                iHashCode = h().hashCode();
            }
            return iHashCode;
        }
    }

    static class SynchronizedSetMultimap<K, V> extends SynchronizedMultimap<K, V> implements b5 {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        transient Set f27185g;

        SynchronizedSetMultimap(b5 b5Var, Object obj) {
            super(b5Var, obj);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.Synchronized.SynchronizedMultimap
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public b5 g() {
            return (b5) super.g();
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedMultimap, com.google.common.collect.m4
        public Set<Map.Entry<K, V>> entries() {
            Set<Map.Entry<K, V>> set;
            synchronized (this.mutex) {
                try {
                    if (this.f27185g == null) {
                        this.f27185g = Synchronized.u(g().entries(), this.mutex);
                    }
                    set = this.f27185g;
                } catch (Throwable th) {
                    throw th;
                }
            }
            return set;
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedMultimap, com.google.common.collect.m4, com.google.common.collect.e4
        public Set<V> get(K k10) {
            Set<V> setU;
            synchronized (this.mutex) {
                setU = Synchronized.u(g().get((Object) k10), this.mutex);
            }
            return setU;
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedMultimap, com.google.common.collect.m4, com.google.common.collect.e4
        public Set<V> removeAll(Object obj) {
            Set<V> set;
            synchronized (this.mutex) {
                set = (Set<V>) g().removeAll(obj);
            }
            return set;
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedMultimap, com.google.common.collect.m4, com.google.common.collect.e4
        public Set<V> replaceValues(K k10, Iterable<? extends V> iterable) {
            Set<V> set;
            synchronized (this.mutex) {
                set = (Set<V>) g().replaceValues((Object) k10, (Iterable<Object>) iterable);
            }
            return set;
        }
    }

    static class SynchronizedSortedMap<K, V> extends SynchronizedMap<K, V> implements SortedMap<K, V> {
        private static final long serialVersionUID = 0;

        SynchronizedSortedMap(SortedMap sortedMap, Object obj) {
            super(sortedMap, obj);
        }

        @Override // java.util.SortedMap
        public Comparator<? super K> comparator() {
            Comparator<? super K> comparator;
            synchronized (this.mutex) {
                comparator = h().comparator();
            }
            return comparator;
        }

        @Override // java.util.SortedMap
        public K firstKey() {
            K k10;
            synchronized (this.mutex) {
                k10 = (K) h().firstKey();
            }
            return k10;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.Synchronized.SynchronizedMap
        public SortedMap h() {
            return (SortedMap) super.h();
        }

        public SortedMap<K, V> headMap(K k10) {
            SortedMap<K, V> sortedMapW;
            synchronized (this.mutex) {
                sortedMapW = Synchronized.w(h().headMap(k10), this.mutex);
            }
            return sortedMapW;
        }

        @Override // java.util.SortedMap
        public K lastKey() {
            K k10;
            synchronized (this.mutex) {
                k10 = (K) h().lastKey();
            }
            return k10;
        }

        public SortedMap<K, V> subMap(K k10, K k11) {
            SortedMap<K, V> sortedMapW;
            synchronized (this.mutex) {
                sortedMapW = Synchronized.w(h().subMap(k10, k11), this.mutex);
            }
            return sortedMapW;
        }

        public SortedMap<K, V> tailMap(K k10) {
            SortedMap<K, V> sortedMapW;
            synchronized (this.mutex) {
                sortedMapW = Synchronized.w(h().tailMap(k10), this.mutex);
            }
            return sortedMapW;
        }
    }

    static class SynchronizedSortedSet<E> extends SynchronizedSet<E> implements SortedSet<E> {
        private static final long serialVersionUID = 0;

        SynchronizedSortedSet(SortedSet sortedSet, Object obj) {
            super(sortedSet, obj);
        }

        @Override // java.util.SortedSet
        public Comparator<? super E> comparator() {
            Comparator<? super E> comparator;
            synchronized (this.mutex) {
                comparator = h().comparator();
            }
            return comparator;
        }

        @Override // java.util.SortedSet
        public E first() {
            E e10;
            synchronized (this.mutex) {
                e10 = (E) h().first();
            }
            return e10;
        }

        public SortedSet<E> headSet(E e10) {
            SortedSet<E> sortedSetX;
            synchronized (this.mutex) {
                sortedSetX = Synchronized.x(h().headSet(e10), this.mutex);
            }
            return sortedSetX;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.Synchronized.SynchronizedSet
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public SortedSet h() {
            return (SortedSet) super.h();
        }

        @Override // java.util.SortedSet
        public E last() {
            E e10;
            synchronized (this.mutex) {
                e10 = (E) h().last();
            }
            return e10;
        }

        public SortedSet<E> subSet(E e10, E e11) {
            SortedSet<E> sortedSetX;
            synchronized (this.mutex) {
                sortedSetX = Synchronized.x(h().subSet(e10, e11), this.mutex);
            }
            return sortedSetX;
        }

        public SortedSet<E> tailSet(E e10) {
            SortedSet<E> sortedSetX;
            synchronized (this.mutex) {
                sortedSetX = Synchronized.x(h().tailSet(e10), this.mutex);
            }
            return sortedSetX;
        }
    }

    static final class SynchronizedTable<R, C, V> extends SynchronizedObject implements i5 {

        class a implements com.google.common.base.d {
            a() {
            }

            @Override // com.google.common.base.d
            public Map<C, V> apply(Map<C, V> map) {
                return Synchronized.l(map, SynchronizedTable.this.mutex);
            }
        }

        class b implements com.google.common.base.d {
            b() {
            }

            @Override // com.google.common.base.d
            public Map<R, V> apply(Map<R, V> map) {
                return Synchronized.l(map, SynchronizedTable.this.mutex);
            }
        }

        SynchronizedTable(i5 i5Var, Object obj) {
            super(i5Var, obj);
        }

        @Override // com.google.common.collect.i5
        public Set<i5.a> cellSet() {
            Set<i5.a> setU;
            synchronized (this.mutex) {
                setU = Synchronized.u(g().cellSet(), this.mutex);
            }
            return setU;
        }

        @Override // com.google.common.collect.i5
        public void clear() {
            synchronized (this.mutex) {
                g().clear();
            }
        }

        @Override // com.google.common.collect.i5
        public Map<R, V> column(C c10) {
            Map<R, V> mapL;
            synchronized (this.mutex) {
                mapL = Synchronized.l(g().column(c10), this.mutex);
            }
            return mapL;
        }

        @Override // com.google.common.collect.i5
        public Set<C> columnKeySet() {
            Set<C> setU;
            synchronized (this.mutex) {
                setU = Synchronized.u(g().columnKeySet(), this.mutex);
            }
            return setU;
        }

        @Override // com.google.common.collect.i5
        public Map<C, Map<R, V>> columnMap() {
            Map<C, Map<R, V>> mapL;
            synchronized (this.mutex) {
                mapL = Synchronized.l(Maps.transformValues(g().columnMap(), new b()), this.mutex);
            }
            return mapL;
        }

        @Override // com.google.common.collect.i5
        public boolean contains(Object obj, Object obj2) {
            boolean zContains;
            synchronized (this.mutex) {
                zContains = g().contains(obj, obj2);
            }
            return zContains;
        }

        @Override // com.google.common.collect.i5
        public boolean containsColumn(Object obj) {
            boolean zContainsColumn;
            synchronized (this.mutex) {
                zContainsColumn = g().containsColumn(obj);
            }
            return zContainsColumn;
        }

        @Override // com.google.common.collect.i5
        public boolean containsRow(Object obj) {
            boolean zContainsRow;
            synchronized (this.mutex) {
                zContainsRow = g().containsRow(obj);
            }
            return zContainsRow;
        }

        @Override // com.google.common.collect.i5
        public boolean containsValue(Object obj) {
            boolean zContainsValue;
            synchronized (this.mutex) {
                zContainsValue = g().containsValue(obj);
            }
            return zContainsValue;
        }

        @Override // com.google.common.collect.i5
        public boolean equals(Object obj) {
            boolean zEquals;
            if (this == obj) {
                return true;
            }
            synchronized (this.mutex) {
                zEquals = g().equals(obj);
            }
            return zEquals;
        }

        i5 g() {
            return (i5) super.d();
        }

        @Override // com.google.common.collect.i5
        public V get(Object obj, Object obj2) {
            V v10;
            synchronized (this.mutex) {
                v10 = (V) g().get(obj, obj2);
            }
            return v10;
        }

        @Override // com.google.common.collect.i5
        public int hashCode() {
            int iHashCode;
            synchronized (this.mutex) {
                iHashCode = g().hashCode();
            }
            return iHashCode;
        }

        @Override // com.google.common.collect.i5
        public boolean isEmpty() {
            boolean zIsEmpty;
            synchronized (this.mutex) {
                zIsEmpty = g().isEmpty();
            }
            return zIsEmpty;
        }

        @Override // com.google.common.collect.i5
        public V put(R r10, C c10, V v10) {
            V v11;
            synchronized (this.mutex) {
                v11 = (V) g().put(r10, c10, v10);
            }
            return v11;
        }

        @Override // com.google.common.collect.i5
        public void putAll(i5 i5Var) {
            synchronized (this.mutex) {
                g().putAll(i5Var);
            }
        }

        @Override // com.google.common.collect.i5
        public V remove(Object obj, Object obj2) {
            V v10;
            synchronized (this.mutex) {
                v10 = (V) g().remove(obj, obj2);
            }
            return v10;
        }

        @Override // com.google.common.collect.i5
        public Map<C, V> row(R r10) {
            Map<C, V> mapL;
            synchronized (this.mutex) {
                mapL = Synchronized.l(g().row(r10), this.mutex);
            }
            return mapL;
        }

        @Override // com.google.common.collect.i5
        public Set<R> rowKeySet() {
            Set<R> setU;
            synchronized (this.mutex) {
                setU = Synchronized.u(g().rowKeySet(), this.mutex);
            }
            return setU;
        }

        @Override // com.google.common.collect.i5
        public Map<R, Map<C, V>> rowMap() {
            Map<R, Map<C, V>> mapL;
            synchronized (this.mutex) {
                mapL = Synchronized.l(Maps.transformValues(g().rowMap(), new a()), this.mutex);
            }
            return mapL;
        }

        @Override // com.google.common.collect.i5
        public int size() {
            int size;
            synchronized (this.mutex) {
                size = g().size();
            }
            return size;
        }

        @Override // com.google.common.collect.i5
        public Collection<V> values() {
            Collection<V> collectionH;
            synchronized (this.mutex) {
                collectionH = Synchronized.h(g().values(), this.mutex);
            }
            return collectionH;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Collection A(Collection collection, Object obj) {
        return collection instanceof SortedSet ? x((SortedSet) collection, obj) : collection instanceof Set ? u((Set) collection, obj) : collection instanceof List ? j((List) collection, obj) : h(collection, obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Set B(Set set, Object obj) {
        return set instanceof SortedSet ? x((SortedSet) set, obj) : u(set, obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    static k g(k kVar, Object obj) {
        return ((kVar instanceof SynchronizedBiMap) || (kVar instanceof ImmutableBiMap)) ? kVar : new SynchronizedBiMap(kVar, obj, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Collection h(Collection collection, Object obj) {
        return new SynchronizedCollection(collection, obj);
    }

    static Deque i(Deque deque, Object obj) {
        return new SynchronizedDeque(deque, obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static List j(List list, Object obj) {
        return list instanceof RandomAccess ? new SynchronizedRandomAccessList(list, obj) : new SynchronizedList(list, obj);
    }

    static e4 k(e4 e4Var, Object obj) {
        return ((e4Var instanceof SynchronizedListMultimap) || (e4Var instanceof j)) ? e4Var : new SynchronizedListMultimap(e4Var, obj);
    }

    static Map l(Map map, Object obj) {
        return new SynchronizedMap(map, obj);
    }

    static m4 m(m4 m4Var, Object obj) {
        return ((m4Var instanceof SynchronizedMultimap) || (m4Var instanceof j)) ? m4Var : new SynchronizedMultimap(m4Var, obj);
    }

    static q4 n(q4 q4Var, Object obj) {
        return ((q4Var instanceof SynchronizedMultiset) || (q4Var instanceof ImmutableMultiset)) ? q4Var : new SynchronizedMultiset(q4Var, obj);
    }

    static NavigableMap o(NavigableMap navigableMap) {
        return p(navigableMap, null);
    }

    static NavigableMap p(NavigableMap navigableMap, Object obj) {
        return new SynchronizedNavigableMap(navigableMap, obj);
    }

    static NavigableSet q(NavigableSet navigableSet) {
        return r(navigableSet, null);
    }

    static NavigableSet r(NavigableSet navigableSet, Object obj) {
        return new SynchronizedNavigableSet(navigableSet, obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Map.Entry s(Map.Entry entry, Object obj) {
        if (entry == null) {
            return null;
        }
        return new SynchronizedEntry(entry, obj);
    }

    static Queue t(Queue queue, Object obj) {
        return queue instanceof SynchronizedQueue ? queue : new SynchronizedQueue(queue, obj);
    }

    static Set u(Set set, Object obj) {
        return new SynchronizedSet(set, obj);
    }

    static b5 v(b5 b5Var, Object obj) {
        return ((b5Var instanceof SynchronizedSetMultimap) || (b5Var instanceof j)) ? b5Var : new SynchronizedSetMultimap(b5Var, obj);
    }

    static SortedMap w(SortedMap sortedMap, Object obj) {
        return new SynchronizedSortedMap(sortedMap, obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static SortedSet x(SortedSet sortedSet, Object obj) {
        return new SynchronizedSortedSet(sortedSet, obj);
    }

    static h5 y(h5 h5Var, Object obj) {
        return h5Var instanceof SynchronizedSortedSetMultimap ? h5Var : new SynchronizedSortedSetMultimap(h5Var, obj);
    }

    static i5 z(i5 i5Var, Object obj) {
        return new SynchronizedTable(i5Var, obj);
    }

    static final class SynchronizedSortedSetMultimap<K, V> extends SynchronizedSetMultimap<K, V> implements h5 {
        private static final long serialVersionUID = 0;

        SynchronizedSortedSetMultimap(h5 h5Var, Object obj) {
            super(h5Var, obj);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.Synchronized.SynchronizedSetMultimap
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public h5 g() {
            return (h5) super.g();
        }

        @Override // com.google.common.collect.h5
        public Comparator<? super V> valueComparator() {
            Comparator<? super V> comparatorValueComparator;
            synchronized (this.mutex) {
                comparatorValueComparator = g().valueComparator();
            }
            return comparatorValueComparator;
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedSetMultimap, com.google.common.collect.Synchronized.SynchronizedMultimap, com.google.common.collect.m4, com.google.common.collect.e4
        public SortedSet<V> get(K k10) {
            SortedSet<V> sortedSetX;
            synchronized (this.mutex) {
                sortedSetX = Synchronized.x(g().get((Object) k10), this.mutex);
            }
            return sortedSetX;
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedSetMultimap, com.google.common.collect.Synchronized.SynchronizedMultimap, com.google.common.collect.m4, com.google.common.collect.e4
        public SortedSet<V> removeAll(Object obj) {
            SortedSet<V> sortedSet;
            synchronized (this.mutex) {
                sortedSet = (SortedSet<V>) g().removeAll(obj);
            }
            return sortedSet;
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedSetMultimap, com.google.common.collect.Synchronized.SynchronizedMultimap, com.google.common.collect.m4, com.google.common.collect.e4
        public SortedSet<V> replaceValues(K k10, Iterable<? extends V> iterable) {
            SortedSet<V> sortedSet;
            synchronized (this.mutex) {
                sortedSet = (SortedSet<V>) g().replaceValues((Object) k10, (Iterable<Object>) iterable);
            }
            return sortedSet;
        }
    }

    static final class SynchronizedAsMapEntries<K, V> extends SynchronizedSet<Map.Entry<K, Collection<V>>> {
        private static final long serialVersionUID = 0;

        class a extends w5 {

            /* JADX INFO: renamed from: com.google.common.collect.Synchronized$SynchronizedAsMapEntries$a$a, reason: collision with other inner class name */
            class C0355a extends i3 {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ Map.Entry f27166a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ a f27167b;

                C0355a(a aVar, Map.Entry entry) {
                    this.f27166a = entry;
                    this.f27167b = aVar;
                }

                /* JADX INFO: Access modifiers changed from: protected */
                @Override // com.google.common.collect.m3
                public Map.Entry d() {
                    return this.f27166a;
                }

                @Override // com.google.common.collect.i3, java.util.Map.Entry
                public Collection<V> getValue() {
                    return Synchronized.A((Collection) this.f27166a.getValue(), SynchronizedAsMapEntries.this.mutex);
                }
            }

            a(Iterator it) {
                super(it);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            @Override // com.google.common.collect.w5
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public Map.Entry a(Map.Entry entry) {
                return new C0355a(this, entry);
            }
        }

        SynchronizedAsMapEntries(Set set, Object obj) {
            super(set, obj);
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            boolean zL;
            synchronized (this.mutex) {
                zL = Maps.l(h(), obj);
            }
            return zL;
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedCollection, java.util.Collection, java.util.Set
        public boolean containsAll(Collection<?> collection) {
            boolean zB;
            synchronized (this.mutex) {
                zB = Collections2.b(h(), collection);
            }
            return zB;
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedSet, java.util.Collection, java.util.Set
        public boolean equals(Object obj) {
            boolean zA;
            if (obj == this) {
                return true;
            }
            synchronized (this.mutex) {
                zA = Sets.a(h(), obj);
            }
            return zA;
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Map.Entry<K, Collection<V>>> iterator() {
            return new a(super.iterator());
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            boolean zB;
            synchronized (this.mutex) {
                zB = Maps.B(h(), obj);
            }
            return zB;
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedCollection, java.util.Collection, java.util.Set
        public boolean removeAll(Collection<?> collection) {
            boolean zRemoveAll;
            synchronized (this.mutex) {
                zRemoveAll = Iterators.removeAll(h().iterator(), collection);
            }
            return zRemoveAll;
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedCollection, java.util.Collection, java.util.Set
        public boolean retainAll(Collection<?> collection) {
            boolean zRetainAll;
            synchronized (this.mutex) {
                zRetainAll = Iterators.retainAll(h().iterator(), collection);
            }
            return zRetainAll;
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedCollection, java.util.Collection, java.util.Set
        public Object[] toArray() {
            Object[] objArrE;
            synchronized (this.mutex) {
                objArrE = ObjectArrays.e(h());
            }
            return objArrE;
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedCollection, java.util.Collection, java.util.Set
        public <T> T[] toArray(T[] tArr) {
            T[] tArr2;
            synchronized (this.mutex) {
                tArr2 = (T[]) ObjectArrays.f(h(), tArr);
            }
            return tArr2;
        }
    }

    static class SynchronizedMultimap<K, V> extends SynchronizedObject implements m4 {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        transient Set f27174a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        transient Collection f27175b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        transient Collection f27176c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        transient Map f27177e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        transient q4 f27178f;

        SynchronizedMultimap(m4 m4Var, Object obj) {
            super(m4Var, obj);
        }

        @Override // com.google.common.collect.m4, com.google.common.collect.e4
        public Map<K, Collection<V>> asMap() {
            Map<K, Collection<V>> map;
            synchronized (this.mutex) {
                try {
                    if (this.f27177e == null) {
                        this.f27177e = new SynchronizedAsMap(g().asMap(), this.mutex);
                    }
                    map = this.f27177e;
                } catch (Throwable th) {
                    throw th;
                }
            }
            return map;
        }

        @Override // com.google.common.collect.m4
        public void clear() {
            synchronized (this.mutex) {
                g().clear();
            }
        }

        @Override // com.google.common.collect.m4, com.google.common.collect.e4
        public boolean containsEntry(Object obj, Object obj2) {
            boolean zContainsEntry;
            synchronized (this.mutex) {
                zContainsEntry = g().containsEntry(obj, obj2);
            }
            return zContainsEntry;
        }

        @Override // com.google.common.collect.m4
        public boolean containsKey(Object obj) {
            boolean zContainsKey;
            synchronized (this.mutex) {
                zContainsKey = g().containsKey(obj);
            }
            return zContainsKey;
        }

        @Override // com.google.common.collect.m4, com.google.common.collect.e4
        public boolean containsValue(Object obj) {
            boolean zContainsValue;
            synchronized (this.mutex) {
                zContainsValue = g().containsValue(obj);
            }
            return zContainsValue;
        }

        @Override // com.google.common.collect.m4
        public Collection<Map.Entry<K, V>> entries() {
            Collection<Map.Entry<K, V>> collection;
            synchronized (this.mutex) {
                try {
                    if (this.f27176c == null) {
                        this.f27176c = Synchronized.A(g().entries(), this.mutex);
                    }
                    collection = this.f27176c;
                } catch (Throwable th) {
                    throw th;
                }
            }
            return collection;
        }

        @Override // com.google.common.collect.m4, com.google.common.collect.e4
        public boolean equals(Object obj) {
            boolean zEquals;
            if (obj == this) {
                return true;
            }
            synchronized (this.mutex) {
                zEquals = g().equals(obj);
            }
            return zEquals;
        }

        m4 g() {
            return (m4) super.d();
        }

        public Collection<V> get(K k10) {
            Collection<V> collectionA;
            synchronized (this.mutex) {
                collectionA = Synchronized.A(g().get(k10), this.mutex);
            }
            return collectionA;
        }

        @Override // com.google.common.collect.m4
        public int hashCode() {
            int iHashCode;
            synchronized (this.mutex) {
                iHashCode = g().hashCode();
            }
            return iHashCode;
        }

        @Override // com.google.common.collect.m4, com.google.common.collect.e4
        public boolean isEmpty() {
            boolean zIsEmpty;
            synchronized (this.mutex) {
                zIsEmpty = g().isEmpty();
            }
            return zIsEmpty;
        }

        @Override // com.google.common.collect.m4, com.google.common.collect.b5, com.google.common.collect.h5
        public Set<K> keySet() {
            Set<K> set;
            synchronized (this.mutex) {
                try {
                    if (this.f27174a == null) {
                        this.f27174a = Synchronized.B(g().keySet(), this.mutex);
                    }
                    set = this.f27174a;
                } catch (Throwable th) {
                    throw th;
                }
            }
            return set;
        }

        @Override // com.google.common.collect.m4, com.google.common.collect.e4
        public q4 keys() {
            q4 q4Var;
            synchronized (this.mutex) {
                try {
                    if (this.f27178f == null) {
                        this.f27178f = Synchronized.n(g().keys(), this.mutex);
                    }
                    q4Var = this.f27178f;
                } catch (Throwable th) {
                    throw th;
                }
            }
            return q4Var;
        }

        @Override // com.google.common.collect.m4, com.google.common.collect.e4
        public boolean put(K k10, V v10) {
            boolean zPut;
            synchronized (this.mutex) {
                zPut = g().put(k10, v10);
            }
            return zPut;
        }

        @Override // com.google.common.collect.m4, com.google.common.collect.e4
        public boolean putAll(K k10, Iterable<? extends V> iterable) {
            boolean zPutAll;
            synchronized (this.mutex) {
                zPutAll = g().putAll(k10, iterable);
            }
            return zPutAll;
        }

        @Override // com.google.common.collect.m4, com.google.common.collect.e4
        public boolean remove(Object obj, Object obj2) {
            boolean zRemove;
            synchronized (this.mutex) {
                zRemove = g().remove(obj, obj2);
            }
            return zRemove;
        }

        public Collection<V> removeAll(Object obj) {
            Collection<V> collection;
            synchronized (this.mutex) {
                collection = (Collection<V>) g().removeAll(obj);
            }
            return collection;
        }

        public Collection<V> replaceValues(K k10, Iterable<? extends V> iterable) {
            Collection<V> collection;
            synchronized (this.mutex) {
                collection = (Collection<V>) g().replaceValues(k10, iterable);
            }
            return collection;
        }

        @Override // com.google.common.collect.m4
        public int size() {
            int size;
            synchronized (this.mutex) {
                size = g().size();
            }
            return size;
        }

        @Override // com.google.common.collect.m4
        public Collection<V> values() {
            Collection<V> collection;
            synchronized (this.mutex) {
                try {
                    if (this.f27175b == null) {
                        this.f27175b = Synchronized.h(g().values(), this.mutex);
                    }
                    collection = this.f27175b;
                } catch (Throwable th) {
                    throw th;
                }
            }
            return collection;
        }

        @Override // com.google.common.collect.m4, com.google.common.collect.e4
        public boolean putAll(m4 m4Var) {
            boolean zPutAll;
            synchronized (this.mutex) {
                zPutAll = g().putAll(m4Var);
            }
            return zPutAll;
        }
    }

    static final class SynchronizedMultiset<E> extends SynchronizedCollection<E> implements q4 {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        transient Set f27179a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        transient Set f27180b;

        SynchronizedMultiset(q4 q4Var, Object obj) {
            super(q4Var, obj);
        }

        @Override // com.google.common.collect.q4
        public int add(E e10, int i10) {
            int iAdd;
            synchronized (this.mutex) {
                iAdd = h().add(e10, i10);
            }
            return iAdd;
        }

        @Override // com.google.common.collect.q4
        public int count(Object obj) {
            int iCount;
            synchronized (this.mutex) {
                iCount = h().count(obj);
            }
            return iCount;
        }

        @Override // com.google.common.collect.q4
        public Set<E> elementSet() {
            Set<E> set;
            synchronized (this.mutex) {
                try {
                    if (this.f27179a == null) {
                        this.f27179a = Synchronized.B(h().elementSet(), this.mutex);
                    }
                    set = this.f27179a;
                } catch (Throwable th) {
                    throw th;
                }
            }
            return set;
        }

        @Override // com.google.common.collect.q4
        public Set<q4.a> entrySet() {
            Set<q4.a> set;
            synchronized (this.mutex) {
                try {
                    if (this.f27180b == null) {
                        this.f27180b = Synchronized.B(h().entrySet(), this.mutex);
                    }
                    set = this.f27180b;
                } catch (Throwable th) {
                    throw th;
                }
            }
            return set;
        }

        @Override // java.util.Collection, com.google.common.collect.q4
        public boolean equals(Object obj) {
            boolean zEquals;
            if (obj == this) {
                return true;
            }
            synchronized (this.mutex) {
                zEquals = h().equals(obj);
            }
            return zEquals;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.Synchronized.SynchronizedCollection
        public q4 h() {
            return (q4) super.h();
        }

        @Override // java.util.Collection, com.google.common.collect.q4
        public int hashCode() {
            int iHashCode;
            synchronized (this.mutex) {
                iHashCode = h().hashCode();
            }
            return iHashCode;
        }

        @Override // com.google.common.collect.q4
        public int remove(Object obj, int i10) {
            int iRemove;
            synchronized (this.mutex) {
                iRemove = h().remove(obj, i10);
            }
            return iRemove;
        }

        @Override // com.google.common.collect.q4
        public int setCount(E e10, int i10) {
            int count;
            synchronized (this.mutex) {
                count = h().setCount(e10, i10);
            }
            return count;
        }

        @Override // com.google.common.collect.q4
        public boolean setCount(E e10, int i10, int i11) {
            boolean count;
            synchronized (this.mutex) {
                count = h().setCount(e10, i10, i11);
            }
            return count;
        }
    }

    static final class SynchronizedNavigableMap<K, V> extends SynchronizedSortedMap<K, V> implements NavigableMap<K, V> {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        transient NavigableSet f27181e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        transient NavigableMap f27182f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        transient NavigableSet f27183g;

        SynchronizedNavigableMap(NavigableMap navigableMap, Object obj) {
            super(navigableMap, obj);
        }

        @Override // java.util.NavigableMap
        public Map.Entry<K, V> ceilingEntry(K k10) {
            Map.Entry<K, V> entryS;
            synchronized (this.mutex) {
                entryS = Synchronized.s(g().ceilingEntry(k10), this.mutex);
            }
            return entryS;
        }

        @Override // java.util.NavigableMap
        public K ceilingKey(K k10) {
            K k11;
            synchronized (this.mutex) {
                k11 = (K) g().ceilingKey(k10);
            }
            return k11;
        }

        @Override // java.util.NavigableMap
        public NavigableSet<K> descendingKeySet() {
            synchronized (this.mutex) {
                try {
                    NavigableSet<K> navigableSet = this.f27181e;
                    if (navigableSet != null) {
                        return navigableSet;
                    }
                    NavigableSet<K> navigableSetR = Synchronized.r(g().descendingKeySet(), this.mutex);
                    this.f27181e = navigableSetR;
                    return navigableSetR;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // java.util.NavigableMap
        public NavigableMap<K, V> descendingMap() {
            synchronized (this.mutex) {
                try {
                    NavigableMap<K, V> navigableMap = this.f27182f;
                    if (navigableMap != null) {
                        return navigableMap;
                    }
                    NavigableMap<K, V> navigableMapP = Synchronized.p(g().descendingMap(), this.mutex);
                    this.f27182f = navigableMapP;
                    return navigableMapP;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // java.util.NavigableMap
        public Map.Entry<K, V> firstEntry() {
            Map.Entry<K, V> entryS;
            synchronized (this.mutex) {
                entryS = Synchronized.s(g().firstEntry(), this.mutex);
            }
            return entryS;
        }

        @Override // java.util.NavigableMap
        public Map.Entry<K, V> floorEntry(K k10) {
            Map.Entry<K, V> entryS;
            synchronized (this.mutex) {
                entryS = Synchronized.s(g().floorEntry(k10), this.mutex);
            }
            return entryS;
        }

        @Override // java.util.NavigableMap
        public K floorKey(K k10) {
            K k11;
            synchronized (this.mutex) {
                k11 = (K) g().floorKey(k10);
            }
            return k11;
        }

        @Override // java.util.NavigableMap
        public NavigableMap<K, V> headMap(K k10, boolean z10) {
            NavigableMap<K, V> navigableMapP;
            synchronized (this.mutex) {
                navigableMapP = Synchronized.p(g().headMap(k10, z10), this.mutex);
            }
            return navigableMapP;
        }

        @Override // java.util.NavigableMap
        public Map.Entry<K, V> higherEntry(K k10) {
            Map.Entry<K, V> entryS;
            synchronized (this.mutex) {
                entryS = Synchronized.s(g().higherEntry(k10), this.mutex);
            }
            return entryS;
        }

        @Override // java.util.NavigableMap
        public K higherKey(K k10) {
            K k11;
            synchronized (this.mutex) {
                k11 = (K) g().higherKey(k10);
            }
            return k11;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.Synchronized.SynchronizedSortedMap
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public NavigableMap h() {
            return (NavigableMap) super.h();
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedMap, java.util.Map
        public Set<K> keySet() {
            return navigableKeySet();
        }

        @Override // java.util.NavigableMap
        public Map.Entry<K, V> lastEntry() {
            Map.Entry<K, V> entryS;
            synchronized (this.mutex) {
                entryS = Synchronized.s(g().lastEntry(), this.mutex);
            }
            return entryS;
        }

        @Override // java.util.NavigableMap
        public Map.Entry<K, V> lowerEntry(K k10) {
            Map.Entry<K, V> entryS;
            synchronized (this.mutex) {
                entryS = Synchronized.s(g().lowerEntry(k10), this.mutex);
            }
            return entryS;
        }

        @Override // java.util.NavigableMap
        public K lowerKey(K k10) {
            K k11;
            synchronized (this.mutex) {
                k11 = (K) g().lowerKey(k10);
            }
            return k11;
        }

        @Override // java.util.NavigableMap
        public NavigableSet<K> navigableKeySet() {
            synchronized (this.mutex) {
                try {
                    NavigableSet<K> navigableSet = this.f27183g;
                    if (navigableSet != null) {
                        return navigableSet;
                    }
                    NavigableSet<K> navigableSetR = Synchronized.r(g().navigableKeySet(), this.mutex);
                    this.f27183g = navigableSetR;
                    return navigableSetR;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // java.util.NavigableMap
        public Map.Entry<K, V> pollFirstEntry() {
            Map.Entry<K, V> entryS;
            synchronized (this.mutex) {
                entryS = Synchronized.s(g().pollFirstEntry(), this.mutex);
            }
            return entryS;
        }

        @Override // java.util.NavigableMap
        public Map.Entry<K, V> pollLastEntry() {
            Map.Entry<K, V> entryS;
            synchronized (this.mutex) {
                entryS = Synchronized.s(g().pollLastEntry(), this.mutex);
            }
            return entryS;
        }

        @Override // java.util.NavigableMap
        public NavigableMap<K, V> subMap(K k10, boolean z10, K k11, boolean z11) {
            NavigableMap<K, V> navigableMapP;
            synchronized (this.mutex) {
                navigableMapP = Synchronized.p(g().subMap(k10, z10, k11, z11), this.mutex);
            }
            return navigableMapP;
        }

        @Override // java.util.NavigableMap
        public NavigableMap<K, V> tailMap(K k10, boolean z10) {
            NavigableMap<K, V> navigableMapP;
            synchronized (this.mutex) {
                navigableMapP = Synchronized.p(g().tailMap(k10, z10), this.mutex);
            }
            return navigableMapP;
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedSortedMap, java.util.SortedMap, java.util.NavigableMap
        public SortedMap<K, V> headMap(K k10) {
            return headMap(k10, false);
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedSortedMap, java.util.SortedMap, java.util.NavigableMap
        public SortedMap<K, V> subMap(K k10, K k11) {
            return subMap(k10, true, k11, false);
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedSortedMap, java.util.SortedMap, java.util.NavigableMap
        public SortedMap<K, V> tailMap(K k10) {
            return tailMap(k10, true);
        }
    }

    static final class SynchronizedNavigableSet<E> extends SynchronizedSortedSet<E> implements NavigableSet<E> {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        transient NavigableSet f27184a;

        SynchronizedNavigableSet(NavigableSet navigableSet, Object obj) {
            super(navigableSet, obj);
        }

        @Override // java.util.NavigableSet
        public E ceiling(E e10) {
            E e11;
            synchronized (this.mutex) {
                e11 = (E) h().ceiling(e10);
            }
            return e11;
        }

        @Override // java.util.NavigableSet
        public Iterator<E> descendingIterator() {
            return h().descendingIterator();
        }

        @Override // java.util.NavigableSet
        public NavigableSet<E> descendingSet() {
            synchronized (this.mutex) {
                try {
                    NavigableSet<E> navigableSet = this.f27184a;
                    if (navigableSet != null) {
                        return navigableSet;
                    }
                    NavigableSet<E> navigableSetR = Synchronized.r(h().descendingSet(), this.mutex);
                    this.f27184a = navigableSetR;
                    return navigableSetR;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // java.util.NavigableSet
        public E floor(E e10) {
            E e11;
            synchronized (this.mutex) {
                e11 = (E) h().floor(e10);
            }
            return e11;
        }

        @Override // java.util.NavigableSet
        public NavigableSet<E> headSet(E e10, boolean z10) {
            NavigableSet<E> navigableSetR;
            synchronized (this.mutex) {
                navigableSetR = Synchronized.r(h().headSet(e10, z10), this.mutex);
            }
            return navigableSetR;
        }

        @Override // java.util.NavigableSet
        public E higher(E e10) {
            E e11;
            synchronized (this.mutex) {
                e11 = (E) h().higher(e10);
            }
            return e11;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.Synchronized.SynchronizedSortedSet
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public NavigableSet h() {
            return (NavigableSet) super.h();
        }

        @Override // java.util.NavigableSet
        public E lower(E e10) {
            E e11;
            synchronized (this.mutex) {
                e11 = (E) h().lower(e10);
            }
            return e11;
        }

        @Override // java.util.NavigableSet
        public E pollFirst() {
            E e10;
            synchronized (this.mutex) {
                e10 = (E) h().pollFirst();
            }
            return e10;
        }

        @Override // java.util.NavigableSet
        public E pollLast() {
            E e10;
            synchronized (this.mutex) {
                e10 = (E) h().pollLast();
            }
            return e10;
        }

        @Override // java.util.NavigableSet
        public NavigableSet<E> subSet(E e10, boolean z10, E e11, boolean z11) {
            NavigableSet<E> navigableSetR;
            synchronized (this.mutex) {
                navigableSetR = Synchronized.r(h().subSet(e10, z10, e11, z11), this.mutex);
            }
            return navigableSetR;
        }

        @Override // java.util.NavigableSet
        public NavigableSet<E> tailSet(E e10, boolean z10) {
            NavigableSet<E> navigableSetR;
            synchronized (this.mutex) {
                navigableSetR = Synchronized.r(h().tailSet(e10, z10), this.mutex);
            }
            return navigableSetR;
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedSortedSet, java.util.SortedSet, java.util.NavigableSet
        public SortedSet<E> headSet(E e10) {
            return headSet(e10, false);
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedSortedSet, java.util.SortedSet, java.util.NavigableSet
        public SortedSet<E> tailSet(E e10) {
            return tailSet(e10, true);
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedSortedSet, java.util.SortedSet, java.util.NavigableSet
        public SortedSet<E> subSet(E e10, E e11) {
            return subSet(e10, true, e11, false);
        }
    }
}
