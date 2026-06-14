package com.google.common.collect;

import com.google.common.base.Preconditions;
import com.google.common.collect.Multimaps;
import com.google.common.collect.Sets;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.AbstractSequentialList;
import java.util.Collections;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes6.dex */
public class LinkedListMultimap<K, V> extends com.google.common.collect.c implements e4, Serializable {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private transient g f26758g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private transient g f26759h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private transient Map f26760i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private transient int f26761j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private transient int f26762k;

    class a extends AbstractSequentialList {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Object f26763a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ LinkedListMultimap f26764b;

        a(LinkedListMultimap linkedListMultimap, Object obj) {
            this.f26763a = obj;
            this.f26764b = linkedListMultimap;
        }

        @Override // java.util.AbstractSequentialList, java.util.AbstractList, java.util.List
        public ListIterator<V> listIterator(int i10) {
            return new i(this.f26763a, i10);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            f fVar = (f) this.f26764b.f26760i.get(this.f26763a);
            if (fVar == null) {
                return 0;
            }
            return fVar.f26777c;
        }
    }

    class b extends AbstractSequentialList {
        b() {
        }

        @Override // java.util.AbstractSequentialList, java.util.AbstractList, java.util.List
        public ListIterator<Map.Entry<K, V>> listIterator(int i10) {
            return new h(i10);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return LinkedListMultimap.this.f26761j;
        }
    }

    class c extends Sets.i {
        c() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return LinkedListMultimap.this.containsKey(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<K> iterator() {
            return new e(LinkedListMultimap.this, null);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            return !LinkedListMultimap.this.removeAll(obj).isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return LinkedListMultimap.this.f26760i.size();
        }
    }

    class d extends AbstractSequentialList {

        class a extends x5 {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ h f26768b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ d f26769c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(d dVar, ListIterator listIterator, h hVar) {
                super(listIterator);
                this.f26768b = hVar;
                this.f26769c = dVar;
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            @Override // com.google.common.collect.w5
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public Object a(Map.Entry entry) {
                return entry.getValue();
            }

            @Override // com.google.common.collect.x5, java.util.ListIterator
            public void set(V v10) {
                this.f26768b.b(v10);
            }
        }

        d() {
        }

        @Override // java.util.AbstractSequentialList, java.util.AbstractList, java.util.List
        public ListIterator<V> listIterator(int i10) {
            h hVar = new h(i10);
            return new a(this, hVar, hVar);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return LinkedListMultimap.this.f26761j;
        }
    }

    private static class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        g f26775a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        g f26776b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f26777c;

        f(g gVar) {
            this.f26775a = gVar;
            this.f26776b = gVar;
            gVar.f26783g = null;
            gVar.f26782f = null;
            this.f26777c = 1;
        }
    }

    static final class g extends com.google.common.collect.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Object f26778a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f26779b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        g f26780c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        g f26781e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        g f26782f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        g f26783g;

        g(Object obj, Object obj2) {
            this.f26778a = obj;
            this.f26779b = obj2;
        }

        @Override // com.google.common.collect.b, java.util.Map.Entry
        public Object getKey() {
            return this.f26778a;
        }

        @Override // com.google.common.collect.b, java.util.Map.Entry
        public Object getValue() {
            return this.f26779b;
        }

        @Override // com.google.common.collect.b, java.util.Map.Entry
        public Object setValue(Object obj) {
            Object obj2 = this.f26779b;
            this.f26779b = obj;
            return obj2;
        }
    }

    private class h implements ListIterator {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f26784a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        g f26785b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        g f26786c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        g f26787e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f26788f;

        h(int i10) {
            this.f26788f = LinkedListMultimap.this.f26762k;
            int size = LinkedListMultimap.this.size();
            Preconditions.checkPositionIndex(i10, size);
            if (i10 < size / 2) {
                this.f26785b = LinkedListMultimap.this.f26758g;
                while (true) {
                    int i11 = i10 - 1;
                    if (i10 <= 0) {
                        break;
                    }
                    next();
                    i10 = i11;
                }
            } else {
                this.f26787e = LinkedListMultimap.this.f26759h;
                this.f26784a = size;
                while (true) {
                    int i12 = i10 + 1;
                    if (i10 >= size) {
                        break;
                    }
                    previous();
                    i10 = i12;
                }
            }
            this.f26786c = null;
        }

        private void a() {
            if (LinkedListMultimap.this.f26762k != this.f26788f) {
                throw new ConcurrentModificationException();
            }
        }

        void b(Object obj) {
            Preconditions.checkState(this.f26786c != null);
            this.f26786c.f26779b = obj;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public boolean hasNext() {
            a();
            return this.f26785b != null;
        }

        @Override // java.util.ListIterator
        public boolean hasPrevious() {
            a();
            return this.f26787e != null;
        }

        @Override // java.util.ListIterator
        public int nextIndex() {
            return this.f26784a;
        }

        @Override // java.util.ListIterator
        public int previousIndex() {
            return this.f26784a - 1;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public void remove() {
            a();
            Preconditions.checkState(this.f26786c != null, "no calls to next() since the last call to remove()");
            g gVar = this.f26786c;
            if (gVar != this.f26785b) {
                this.f26787e = gVar.f26781e;
                this.f26784a--;
            } else {
                this.f26785b = gVar.f26780c;
            }
            LinkedListMultimap.this.z(gVar);
            this.f26786c = null;
            this.f26788f = LinkedListMultimap.this.f26762k;
        }

        @Override // java.util.ListIterator
        public void add(Map.Entry<K, V> entry) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public g next() {
            a();
            g gVar = this.f26785b;
            if (gVar == null) {
                throw new NoSuchElementException();
            }
            this.f26786c = gVar;
            this.f26787e = gVar;
            this.f26785b = gVar.f26780c;
            this.f26784a++;
            return gVar;
        }

        @Override // java.util.ListIterator
        public g previous() {
            a();
            g gVar = this.f26787e;
            if (gVar == null) {
                throw new NoSuchElementException();
            }
            this.f26786c = gVar;
            this.f26785b = gVar;
            this.f26787e = gVar.f26781e;
            this.f26784a--;
            return gVar;
        }

        @Override // java.util.ListIterator
        public void set(Map.Entry<K, V> entry) {
            throw new UnsupportedOperationException();
        }
    }

    LinkedListMultimap() {
        this(12);
    }

    public static <K, V> LinkedListMultimap<K, V> create() {
        return new LinkedListMultimap<>();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        this.f26760i = CompactLinkedHashMap.create();
        int i10 = objectInputStream.readInt();
        for (int i11 = 0; i11 < i10; i11++) {
            put(objectInputStream.readObject(), objectInputStream.readObject());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public g u(Object obj, Object obj2, g gVar) {
        g gVar2 = new g(obj, obj2);
        if (this.f26758g == null) {
            this.f26759h = gVar2;
            this.f26758g = gVar2;
            this.f26760i.put(obj, new f(gVar2));
            this.f26762k++;
        } else if (gVar == null) {
            g gVar3 = this.f26759h;
            Objects.requireNonNull(gVar3);
            gVar3.f26780c = gVar2;
            gVar2.f26781e = this.f26759h;
            this.f26759h = gVar2;
            f fVar = (f) this.f26760i.get(obj);
            if (fVar == null) {
                this.f26760i.put(obj, new f(gVar2));
                this.f26762k++;
            } else {
                fVar.f26777c++;
                g gVar4 = fVar.f26776b;
                gVar4.f26782f = gVar2;
                gVar2.f26783g = gVar4;
                fVar.f26776b = gVar2;
            }
        } else {
            f fVar2 = (f) this.f26760i.get(obj);
            Objects.requireNonNull(fVar2);
            fVar2.f26777c++;
            gVar2.f26781e = gVar.f26781e;
            gVar2.f26783g = gVar.f26783g;
            gVar2.f26780c = gVar;
            gVar2.f26782f = gVar;
            g gVar5 = gVar.f26783g;
            if (gVar5 == null) {
                fVar2.f26775a = gVar2;
            } else {
                gVar5.f26782f = gVar2;
            }
            g gVar6 = gVar.f26781e;
            if (gVar6 == null) {
                this.f26758g = gVar2;
            } else {
                gVar6.f26780c = gVar2;
            }
            gVar.f26781e = gVar2;
            gVar.f26783g = gVar2;
        }
        this.f26761j++;
        return gVar2;
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeInt(size());
        for (Map.Entry<K, V> entry : entries()) {
            objectOutputStream.writeObject(entry.getKey());
            objectOutputStream.writeObject(entry.getValue());
        }
    }

    private List x(Object obj) {
        return Collections.unmodifiableList(Lists.newArrayList(new i(obj)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void y(Object obj) {
        Iterators.b(new i(obj));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void z(g gVar) {
        g gVar2 = gVar.f26781e;
        if (gVar2 != null) {
            gVar2.f26780c = gVar.f26780c;
        } else {
            this.f26758g = gVar.f26780c;
        }
        g gVar3 = gVar.f26780c;
        if (gVar3 != null) {
            gVar3.f26781e = gVar2;
        } else {
            this.f26759h = gVar2;
        }
        if (gVar.f26783g == null && gVar.f26782f == null) {
            f fVar = (f) this.f26760i.remove(gVar.f26778a);
            Objects.requireNonNull(fVar);
            fVar.f26777c = 0;
            this.f26762k++;
        } else {
            f fVar2 = (f) this.f26760i.get(gVar.f26778a);
            Objects.requireNonNull(fVar2);
            fVar2.f26777c--;
            g gVar4 = gVar.f26783g;
            if (gVar4 == null) {
                g gVar5 = gVar.f26782f;
                Objects.requireNonNull(gVar5);
                fVar2.f26775a = gVar5;
            } else {
                gVar4.f26782f = gVar.f26782f;
            }
            g gVar6 = gVar.f26782f;
            if (gVar6 == null) {
                g gVar7 = gVar.f26783g;
                Objects.requireNonNull(gVar7);
                fVar2.f26776b = gVar7;
            } else {
                gVar6.f26783g = gVar.f26783g;
            }
        }
        this.f26761j--;
    }

    @Override // com.google.common.collect.c, com.google.common.collect.m4, com.google.common.collect.e4
    public /* bridge */ /* synthetic */ Map asMap() {
        return super.asMap();
    }

    @Override // com.google.common.collect.c, com.google.common.collect.m4
    public void clear() {
        this.f26758g = null;
        this.f26759h = null;
        this.f26760i.clear();
        this.f26761j = 0;
        this.f26762k++;
    }

    @Override // com.google.common.collect.c, com.google.common.collect.m4, com.google.common.collect.e4
    public /* bridge */ /* synthetic */ boolean containsEntry(Object obj, Object obj2) {
        return super.containsEntry(obj, obj2);
    }

    @Override // com.google.common.collect.c, com.google.common.collect.m4
    public boolean containsKey(Object obj) {
        return this.f26760i.containsKey(obj);
    }

    @Override // com.google.common.collect.c, com.google.common.collect.m4, com.google.common.collect.e4
    public boolean containsValue(Object obj) {
        return values().contains(obj);
    }

    @Override // com.google.common.collect.c
    Map d() {
        return new Multimaps.a(this);
    }

    @Override // com.google.common.collect.c, com.google.common.collect.m4, com.google.common.collect.e4
    public /* bridge */ /* synthetic */ boolean equals(Object obj) {
        return super.equals(obj);
    }

    @Override // com.google.common.collect.c
    Set h() {
        return new c();
    }

    @Override // com.google.common.collect.c, com.google.common.collect.m4
    public /* bridge */ /* synthetic */ int hashCode() {
        return super.hashCode();
    }

    @Override // com.google.common.collect.c
    q4 i() {
        return new Multimaps.c(this);
    }

    @Override // com.google.common.collect.c, com.google.common.collect.m4, com.google.common.collect.e4
    public boolean isEmpty() {
        return this.f26758g == null;
    }

    @Override // com.google.common.collect.c
    Iterator k() {
        throw new AssertionError("should never be called");
    }

    @Override // com.google.common.collect.c, com.google.common.collect.m4, com.google.common.collect.b5, com.google.common.collect.h5
    public /* bridge */ /* synthetic */ Set keySet() {
        return super.keySet();
    }

    @Override // com.google.common.collect.c, com.google.common.collect.m4, com.google.common.collect.e4
    public /* bridge */ /* synthetic */ q4 keys() {
        return super.keys();
    }

    @Override // com.google.common.collect.c, com.google.common.collect.m4, com.google.common.collect.e4
    public boolean put(K k10, V v10) {
        u(k10, v10, null);
        return true;
    }

    @Override // com.google.common.collect.c, com.google.common.collect.m4, com.google.common.collect.e4
    public /* bridge */ /* synthetic */ boolean putAll(m4 m4Var) {
        return super.putAll(m4Var);
    }

    @Override // com.google.common.collect.c, com.google.common.collect.m4, com.google.common.collect.e4
    public /* bridge */ /* synthetic */ boolean remove(Object obj, Object obj2) {
        return super.remove(obj, obj2);
    }

    @Override // com.google.common.collect.c, com.google.common.collect.m4
    public int size() {
        return this.f26761j;
    }

    @Override // com.google.common.collect.c
    public /* bridge */ /* synthetic */ String toString() {
        return super.toString();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.common.collect.c
    /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
    public List g() {
        return new b();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.common.collect.c
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public List j() {
        return new d();
    }

    private LinkedListMultimap(int i10) {
        this.f26760i = v4.d(i10);
    }

    public static <K, V> LinkedListMultimap<K, V> create(int i10) {
        return new LinkedListMultimap<>(i10);
    }

    @Override // com.google.common.collect.c, com.google.common.collect.m4
    public List<Map.Entry<K, V>> entries() {
        return (List) super.entries();
    }

    @Override // com.google.common.collect.c, com.google.common.collect.m4, com.google.common.collect.e4
    public List<V> get(K k10) {
        return new a(this, k10);
    }

    @Override // com.google.common.collect.c, com.google.common.collect.m4, com.google.common.collect.e4
    public /* bridge */ /* synthetic */ boolean putAll(Object obj, Iterable iterable) {
        return super.putAll(obj, iterable);
    }

    @Override // com.google.common.collect.c, com.google.common.collect.m4, com.google.common.collect.e4
    public List<V> removeAll(Object obj) {
        List<V> listX = x(obj);
        y(obj);
        return listX;
    }

    @Override // com.google.common.collect.c, com.google.common.collect.m4, com.google.common.collect.e4
    public List<V> replaceValues(K k10, Iterable<? extends V> iterable) {
        List<V> listX = x(k10);
        i iVar = new i(k10);
        Iterator<? extends V> it = iterable.iterator();
        while (iVar.hasNext() && it.hasNext()) {
            iVar.next();
            iVar.set(it.next());
        }
        while (iVar.hasNext()) {
            iVar.next();
            iVar.remove();
        }
        while (it.hasNext()) {
            iVar.add(it.next());
        }
        return listX;
    }

    @Override // com.google.common.collect.c, com.google.common.collect.m4
    public List<V> values() {
        return (List) super.values();
    }

    public static <K, V> LinkedListMultimap<K, V> create(m4 m4Var) {
        return new LinkedListMultimap<>(m4Var);
    }

    private class e implements Iterator {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Set f26770a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        g f26771b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        g f26772c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f26773e;

        private e() {
            this.f26770a = Sets.newHashSetWithExpectedSize(LinkedListMultimap.this.keySet().size());
            this.f26771b = LinkedListMultimap.this.f26758g;
            this.f26773e = LinkedListMultimap.this.f26762k;
        }

        private void a() {
            if (LinkedListMultimap.this.f26762k != this.f26773e) {
                throw new ConcurrentModificationException();
            }
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            a();
            return this.f26771b != null;
        }

        @Override // java.util.Iterator
        public K next() {
            g gVar;
            a();
            g gVar2 = this.f26771b;
            if (gVar2 == null) {
                throw new NoSuchElementException();
            }
            this.f26772c = gVar2;
            this.f26770a.add(gVar2.f26778a);
            do {
                gVar = this.f26771b.f26780c;
                this.f26771b = gVar;
                if (gVar == null) {
                    break;
                }
            } while (!this.f26770a.add(gVar.f26778a));
            return (K) this.f26772c.f26778a;
        }

        @Override // java.util.Iterator
        public void remove() {
            a();
            Preconditions.checkState(this.f26772c != null, "no calls to next() since the last call to remove()");
            LinkedListMultimap.this.y(this.f26772c.f26778a);
            this.f26772c = null;
            this.f26773e = LinkedListMultimap.this.f26762k;
        }

        /* synthetic */ e(LinkedListMultimap linkedListMultimap, a aVar) {
            this();
        }
    }

    private class i implements ListIterator {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Object f26790a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f26791b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        g f26792c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        g f26793e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        g f26794f;

        i(Object obj) {
            this.f26790a = obj;
            f fVar = (f) LinkedListMultimap.this.f26760i.get(obj);
            this.f26792c = fVar == null ? null : fVar.f26775a;
        }

        @Override // java.util.ListIterator
        public void add(V v10) {
            this.f26794f = LinkedListMultimap.this.u(this.f26790a, v10, this.f26792c);
            this.f26791b++;
            this.f26793e = null;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public boolean hasNext() {
            return this.f26792c != null;
        }

        @Override // java.util.ListIterator
        public boolean hasPrevious() {
            return this.f26794f != null;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public V next() {
            g gVar = this.f26792c;
            if (gVar == null) {
                throw new NoSuchElementException();
            }
            this.f26793e = gVar;
            this.f26794f = gVar;
            this.f26792c = gVar.f26782f;
            this.f26791b++;
            return (V) gVar.f26779b;
        }

        @Override // java.util.ListIterator
        public int nextIndex() {
            return this.f26791b;
        }

        @Override // java.util.ListIterator
        public V previous() {
            g gVar = this.f26794f;
            if (gVar == null) {
                throw new NoSuchElementException();
            }
            this.f26793e = gVar;
            this.f26792c = gVar;
            this.f26794f = gVar.f26783g;
            this.f26791b--;
            return (V) gVar.f26779b;
        }

        @Override // java.util.ListIterator
        public int previousIndex() {
            return this.f26791b - 1;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public void remove() {
            Preconditions.checkState(this.f26793e != null, "no calls to next() since the last call to remove()");
            g gVar = this.f26793e;
            if (gVar != this.f26792c) {
                this.f26794f = gVar.f26783g;
                this.f26791b--;
            } else {
                this.f26792c = gVar.f26782f;
            }
            LinkedListMultimap.this.z(gVar);
            this.f26793e = null;
        }

        @Override // java.util.ListIterator
        public void set(V v10) {
            Preconditions.checkState(this.f26793e != null);
            this.f26793e.f26779b = v10;
        }

        public i(K k10, int i10) {
            f fVar = (f) LinkedListMultimap.this.f26760i.get(k10);
            int i11 = fVar == null ? 0 : fVar.f26777c;
            Preconditions.checkPositionIndex(i10, i11);
            if (i10 >= i11 / 2) {
                this.f26794f = fVar == null ? null : fVar.f26776b;
                this.f26791b = i11;
                while (true) {
                    int i12 = i10 + 1;
                    if (i10 >= i11) {
                        break;
                    }
                    previous();
                    i10 = i12;
                }
            } else {
                this.f26792c = fVar == null ? null : fVar.f26775a;
                while (true) {
                    int i13 = i10 - 1;
                    if (i10 <= 0) {
                        break;
                    }
                    next();
                    i10 = i13;
                }
            }
            this.f26790a = k10;
            this.f26793e = null;
        }
    }

    private LinkedListMultimap(m4 m4Var) {
        this(m4Var.keySet().size());
        putAll(m4Var);
    }
}
