package com.google.common.collect;

import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import com.google.common.collect.Sets;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.Arrays;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;

/* JADX INFO: loaded from: classes6.dex */
public final class LinkedHashMultimap<K, V> extends LinkedHashMultimapGwtSerializationDependencies<K, V> {
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    transient int f26742i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private transient ValueEntry f26743j;

    static final class ValueEntry<K, V> extends ImmutableEntry<K, V> implements c {
        ValueEntry<K, V> nextInValueBucket;
        private ValueEntry<K, V> predecessorInMultimap;
        private c predecessorInValueSet;
        final int smearedValueHash;
        private ValueEntry<K, V> successorInMultimap;
        private c successorInValueSet;

        ValueEntry(Object obj, Object obj2, int i10, ValueEntry valueEntry) {
            super(obj, obj2);
            this.smearedValueHash = i10;
            this.nextInValueBucket = valueEntry;
        }

        static ValueEntry d() {
            return new ValueEntry(null, null, 0, null);
        }

        boolean a(Object obj, int i10) {
            return this.smearedValueHash == i10 && Objects.equal(getValue(), obj);
        }

        public ValueEntry<K, V> getPredecessorInMultimap() {
            ValueEntry<K, V> valueEntry = this.predecessorInMultimap;
            java.util.Objects.requireNonNull(valueEntry);
            return valueEntry;
        }

        @Override // com.google.common.collect.LinkedHashMultimap.c
        public c getPredecessorInValueSet() {
            c cVar = this.predecessorInValueSet;
            java.util.Objects.requireNonNull(cVar);
            return cVar;
        }

        public ValueEntry<K, V> getSuccessorInMultimap() {
            ValueEntry<K, V> valueEntry = this.successorInMultimap;
            java.util.Objects.requireNonNull(valueEntry);
            return valueEntry;
        }

        @Override // com.google.common.collect.LinkedHashMultimap.c
        public c getSuccessorInValueSet() {
            c cVar = this.successorInValueSet;
            java.util.Objects.requireNonNull(cVar);
            return cVar;
        }

        public void setPredecessorInMultimap(ValueEntry<K, V> valueEntry) {
            this.predecessorInMultimap = valueEntry;
        }

        @Override // com.google.common.collect.LinkedHashMultimap.c
        public void setPredecessorInValueSet(c cVar) {
            this.predecessorInValueSet = cVar;
        }

        public void setSuccessorInMultimap(ValueEntry<K, V> valueEntry) {
            this.successorInMultimap = valueEntry;
        }

        @Override // com.google.common.collect.LinkedHashMultimap.c
        public void setSuccessorInValueSet(c cVar) {
            this.successorInValueSet = cVar;
        }
    }

    class a implements Iterator {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        ValueEntry f26744a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        ValueEntry f26745b;

        a() {
            this.f26744a = LinkedHashMultimap.this.f26743j.getSuccessorInMultimap();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f26744a != LinkedHashMultimap.this.f26743j;
        }

        @Override // java.util.Iterator
        public void remove() {
            Preconditions.checkState(this.f26745b != null, "no calls to next() since the last call to remove()");
            LinkedHashMultimap.this.remove(this.f26745b.getKey(), this.f26745b.getValue());
            this.f26745b = null;
        }

        @Override // java.util.Iterator
        public Map.Entry<K, V> next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            ValueEntry valueEntry = this.f26744a;
            this.f26745b = valueEntry;
            this.f26744a = valueEntry.getSuccessorInMultimap();
            return valueEntry;
        }
    }

    final class b extends Sets.i implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Object f26747a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        ValueEntry[] f26748b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f26749c = 0;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f26750e = 0;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private c f26751f = this;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private c f26752g = this;

        class a implements Iterator {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            c f26754a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            ValueEntry f26755b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            int f26756c;

            a() {
                this.f26754a = b.this.f26751f;
                this.f26756c = b.this.f26750e;
            }

            private void a() {
                if (b.this.f26750e != this.f26756c) {
                    throw new ConcurrentModificationException();
                }
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                a();
                return this.f26754a != b.this;
            }

            @Override // java.util.Iterator
            public V next() {
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                ValueEntry valueEntry = (ValueEntry) this.f26754a;
                V value = valueEntry.getValue();
                this.f26755b = valueEntry;
                this.f26754a = valueEntry.getSuccessorInValueSet();
                return value;
            }

            @Override // java.util.Iterator
            public void remove() {
                a();
                Preconditions.checkState(this.f26755b != null, "no calls to next() since the last call to remove()");
                b.this.remove(this.f26755b.getValue());
                this.f26756c = b.this.f26750e;
                this.f26755b = null;
            }
        }

        b(Object obj, int i10) {
            this.f26747a = obj;
            this.f26748b = new ValueEntry[s3.a(i10, 1.0d)];
        }

        private int c() {
            return this.f26748b.length - 1;
        }

        private void d() {
            if (s3.b(this.f26749c, this.f26748b.length, 1.0d)) {
                int length = this.f26748b.length * 2;
                ValueEntry<K, V>[] valueEntryArr = new ValueEntry[length];
                this.f26748b = valueEntryArr;
                int i10 = length - 1;
                for (c successorInValueSet = this.f26751f; successorInValueSet != this; successorInValueSet = successorInValueSet.getSuccessorInValueSet()) {
                    ValueEntry<K, V> valueEntry = (ValueEntry) successorInValueSet;
                    int i11 = valueEntry.smearedValueHash & i10;
                    valueEntry.nextInValueBucket = valueEntryArr[i11];
                    valueEntryArr[i11] = valueEntry;
                }
            }
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean add(V v10) {
            int iD = s3.d(v10);
            int iC = c() & iD;
            ValueEntry<K, V> valueEntry = this.f26748b[iC];
            for (ValueEntry<K, V> valueEntry2 = valueEntry; valueEntry2 != null; valueEntry2 = valueEntry2.nextInValueBucket) {
                if (valueEntry2.a(v10, iD)) {
                    return false;
                }
            }
            ValueEntry valueEntry3 = new ValueEntry(this.f26747a, v10, iD, valueEntry);
            LinkedHashMultimap.Q(this.f26752g, valueEntry3);
            LinkedHashMultimap.Q(valueEntry3, this);
            LinkedHashMultimap.P(LinkedHashMultimap.this.f26743j.getPredecessorInMultimap(), valueEntry3);
            LinkedHashMultimap.P(valueEntry3, LinkedHashMultimap.this.f26743j);
            this.f26748b[iC] = valueEntry3;
            this.f26749c++;
            this.f26750e++;
            d();
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            Arrays.fill(this.f26748b, (Object) null);
            this.f26749c = 0;
            for (c successorInValueSet = this.f26751f; successorInValueSet != this; successorInValueSet = successorInValueSet.getSuccessorInValueSet()) {
                LinkedHashMultimap.N((ValueEntry) successorInValueSet);
            }
            LinkedHashMultimap.Q(this, this);
            this.f26750e++;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            int iD = s3.d(obj);
            for (ValueEntry<K, V> valueEntry = this.f26748b[c() & iD]; valueEntry != null; valueEntry = valueEntry.nextInValueBucket) {
                if (valueEntry.a(obj, iD)) {
                    return true;
                }
            }
            return false;
        }

        @Override // com.google.common.collect.LinkedHashMultimap.c
        public c getPredecessorInValueSet() {
            return this.f26752g;
        }

        @Override // com.google.common.collect.LinkedHashMultimap.c
        public c getSuccessorInValueSet() {
            return this.f26751f;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<V> iterator() {
            return new a();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            int iD = s3.d(obj);
            int iC = c() & iD;
            ValueEntry<K, V> valueEntry = null;
            for (ValueEntry<K, V> valueEntry2 = this.f26748b[iC]; valueEntry2 != null; valueEntry2 = valueEntry2.nextInValueBucket) {
                if (valueEntry2.a(obj, iD)) {
                    if (valueEntry == null) {
                        this.f26748b[iC] = valueEntry2.nextInValueBucket;
                    } else {
                        valueEntry.nextInValueBucket = valueEntry2.nextInValueBucket;
                    }
                    LinkedHashMultimap.O(valueEntry2);
                    LinkedHashMultimap.N(valueEntry2);
                    this.f26749c--;
                    this.f26750e++;
                    return true;
                }
                valueEntry = valueEntry2;
            }
            return false;
        }

        @Override // com.google.common.collect.LinkedHashMultimap.c
        public void setPredecessorInValueSet(c cVar) {
            this.f26752g = cVar;
        }

        @Override // com.google.common.collect.LinkedHashMultimap.c
        public void setSuccessorInValueSet(c cVar) {
            this.f26751f = cVar;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return this.f26749c;
        }
    }

    private interface c {
        c getPredecessorInValueSet();

        c getSuccessorInValueSet();

        void setPredecessorInValueSet(c cVar);

        void setSuccessorInValueSet(c cVar);
    }

    private LinkedHashMultimap(int i10, int i11) {
        super(v4.f(i10));
        this.f26742i = 2;
        l2.b(i11, "expectedValuesPerKey");
        this.f26742i = i11;
        ValueEntry valueEntryD = ValueEntry.d();
        this.f26743j = valueEntryD;
        P(valueEntryD, valueEntryD);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void N(ValueEntry valueEntry) {
        P(valueEntry.getPredecessorInMultimap(), valueEntry.getSuccessorInMultimap());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void O(c cVar) {
        Q(cVar.getPredecessorInValueSet(), cVar.getSuccessorInValueSet());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void P(ValueEntry valueEntry, ValueEntry valueEntry2) {
        valueEntry.setSuccessorInMultimap(valueEntry2);
        valueEntry2.setPredecessorInMultimap(valueEntry);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void Q(c cVar, c cVar2) {
        cVar.setSuccessorInValueSet(cVar2);
        cVar2.setPredecessorInValueSet(cVar);
    }

    public static <K, V> LinkedHashMultimap<K, V> create() {
        return new LinkedHashMultimap<>(16, 2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        ValueEntry valueEntryD = ValueEntry.d();
        this.f26743j = valueEntryD;
        P(valueEntryD, valueEntryD);
        this.f26742i = 2;
        int i10 = objectInputStream.readInt();
        Map mapF = v4.f(12);
        for (int i11 = 0; i11 < i10; i11++) {
            Object object = objectInputStream.readObject();
            mapF.put(object, v(object));
        }
        int i12 = objectInputStream.readInt();
        for (int i13 = 0; i13 < i12; i13++) {
            Object object2 = objectInputStream.readObject();
            Object object3 = objectInputStream.readObject();
            Collection collection = (Collection) mapF.get(object2);
            java.util.Objects.requireNonNull(collection);
            collection.add(object3);
        }
        C(mapF);
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeInt(keySet().size());
        Iterator<K> it = keySet().iterator();
        while (it.hasNext()) {
            objectOutputStream.writeObject(it.next());
        }
        objectOutputStream.writeInt(size());
        for (Map.Entry<K, V> entry : entries()) {
            objectOutputStream.writeObject(entry.getKey());
            objectOutputStream.writeObject(entry.getValue());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.common.collect.AbstractMapBasedMultimap
    /* JADX INFO: renamed from: M, reason: merged with bridge method [inline-methods] */
    public Set u() {
        return v4.g(this.f26742i);
    }

    @Override // com.google.common.collect.AbstractSetMultimap, com.google.common.collect.c, com.google.common.collect.m4, com.google.common.collect.e4
    public /* bridge */ /* synthetic */ Map asMap() {
        return super.asMap();
    }

    @Override // com.google.common.collect.AbstractMapBasedMultimap, com.google.common.collect.c, com.google.common.collect.m4
    public void clear() {
        super.clear();
        ValueEntry valueEntry = this.f26743j;
        P(valueEntry, valueEntry);
    }

    @Override // com.google.common.collect.c, com.google.common.collect.m4, com.google.common.collect.e4
    public /* bridge */ /* synthetic */ boolean containsEntry(Object obj, Object obj2) {
        return super.containsEntry(obj, obj2);
    }

    @Override // com.google.common.collect.AbstractMapBasedMultimap, com.google.common.collect.c, com.google.common.collect.m4
    public /* bridge */ /* synthetic */ boolean containsKey(Object obj) {
        return super.containsKey(obj);
    }

    @Override // com.google.common.collect.c, com.google.common.collect.m4, com.google.common.collect.e4
    public /* bridge */ /* synthetic */ boolean containsValue(Object obj) {
        return super.containsValue(obj);
    }

    @Override // com.google.common.collect.AbstractSetMultimap, com.google.common.collect.c, com.google.common.collect.m4, com.google.common.collect.e4
    public /* bridge */ /* synthetic */ boolean equals(Object obj) {
        return super.equals(obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.collect.AbstractSetMultimap, com.google.common.collect.AbstractMapBasedMultimap, com.google.common.collect.c, com.google.common.collect.m4, com.google.common.collect.e4
    public /* bridge */ /* synthetic */ Set get(Object obj) {
        return super.get(obj);
    }

    @Override // com.google.common.collect.c, com.google.common.collect.m4
    public /* bridge */ /* synthetic */ int hashCode() {
        return super.hashCode();
    }

    @Override // com.google.common.collect.c, com.google.common.collect.m4, com.google.common.collect.e4
    public /* bridge */ /* synthetic */ boolean isEmpty() {
        return super.isEmpty();
    }

    @Override // com.google.common.collect.AbstractMapBasedMultimap, com.google.common.collect.c
    Iterator k() {
        return new a();
    }

    @Override // com.google.common.collect.c, com.google.common.collect.m4, com.google.common.collect.b5, com.google.common.collect.h5
    public Set<K> keySet() {
        return (Set<K>) super.keySet();
    }

    @Override // com.google.common.collect.c, com.google.common.collect.m4, com.google.common.collect.e4
    public /* bridge */ /* synthetic */ q4 keys() {
        return super.keys();
    }

    @Override // com.google.common.collect.AbstractMapBasedMultimap, com.google.common.collect.c
    Iterator l() {
        return Maps.R(k());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.collect.AbstractSetMultimap, com.google.common.collect.AbstractMapBasedMultimap, com.google.common.collect.c, com.google.common.collect.m4, com.google.common.collect.e4
    public /* bridge */ /* synthetic */ boolean put(Object obj, Object obj2) {
        return super.put(obj, obj2);
    }

    @Override // com.google.common.collect.c, com.google.common.collect.m4, com.google.common.collect.e4
    public /* bridge */ /* synthetic */ boolean putAll(m4 m4Var) {
        return super.putAll(m4Var);
    }

    @Override // com.google.common.collect.c, com.google.common.collect.m4, com.google.common.collect.e4
    public /* bridge */ /* synthetic */ boolean remove(Object obj, Object obj2) {
        return super.remove(obj, obj2);
    }

    @Override // com.google.common.collect.AbstractSetMultimap, com.google.common.collect.AbstractMapBasedMultimap, com.google.common.collect.c, com.google.common.collect.m4, com.google.common.collect.e4
    public /* bridge */ /* synthetic */ Set removeAll(Object obj) {
        return super.removeAll(obj);
    }

    @Override // com.google.common.collect.AbstractMapBasedMultimap, com.google.common.collect.c, com.google.common.collect.m4
    public /* bridge */ /* synthetic */ int size() {
        return super.size();
    }

    @Override // com.google.common.collect.c
    public /* bridge */ /* synthetic */ String toString() {
        return super.toString();
    }

    @Override // com.google.common.collect.AbstractMapBasedMultimap
    Collection v(Object obj) {
        return new b(obj, this.f26742i);
    }

    @Override // com.google.common.collect.AbstractMapBasedMultimap, com.google.common.collect.c, com.google.common.collect.m4
    public Collection<V> values() {
        return super.values();
    }

    public static <K, V> LinkedHashMultimap<K, V> create(int i10, int i11) {
        return new LinkedHashMultimap<>(Maps.k(i10), Maps.k(i11));
    }

    @Override // com.google.common.collect.AbstractSetMultimap, com.google.common.collect.AbstractMapBasedMultimap, com.google.common.collect.c, com.google.common.collect.m4
    public Set<Map.Entry<K, V>> entries() {
        return super.entries();
    }

    @Override // com.google.common.collect.c, com.google.common.collect.m4, com.google.common.collect.e4
    public /* bridge */ /* synthetic */ boolean putAll(Object obj, Iterable iterable) {
        return super.putAll(obj, iterable);
    }

    @Override // com.google.common.collect.AbstractSetMultimap, com.google.common.collect.AbstractMapBasedMultimap, com.google.common.collect.c, com.google.common.collect.m4, com.google.common.collect.e4
    public Set<V> replaceValues(K k10, Iterable<? extends V> iterable) {
        return super.replaceValues((Object) k10, (Iterable) iterable);
    }

    public static <K, V> LinkedHashMultimap<K, V> create(m4 m4Var) {
        LinkedHashMultimap<K, V> linkedHashMultimapCreate = create(m4Var.keySet().size(), 2);
        linkedHashMultimapCreate.putAll(m4Var);
        return linkedHashMultimapCreate;
    }
}
