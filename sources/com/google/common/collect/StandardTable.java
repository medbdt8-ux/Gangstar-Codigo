package com.google.common.collect;

import com.google.common.base.Preconditions;
import com.google.common.base.Predicates;
import com.google.common.collect.Maps;
import com.google.common.collect.Sets;
import com.google.common.collect.i5;
import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes6.dex */
class StandardTable<R, C, V> extends com.google.common.collect.i implements Serializable {
    private static final long serialVersionUID = 0;
    final Map<R, Map<C, V>> backingMap;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private transient Set f27127c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private transient Map f27128e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private transient f f27129f;
    final com.google.common.base.k factory;

    private class b implements Iterator {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Iterator f27130a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Map.Entry f27131b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Iterator f27132c;

        private b() {
            this.f27130a = StandardTable.this.backingMap.entrySet().iterator();
            this.f27132c = Iterators.g();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f27130a.hasNext() || this.f27132c.hasNext();
        }

        @Override // java.util.Iterator
        public void remove() {
            this.f27132c.remove();
            Map.Entry entry = this.f27131b;
            Objects.requireNonNull(entry);
            if (((Map) entry.getValue()).isEmpty()) {
                this.f27130a.remove();
                this.f27131b = null;
            }
        }

        @Override // java.util.Iterator
        public i5.a next() {
            if (!this.f27132c.hasNext()) {
                Map.Entry entry = (Map.Entry) this.f27130a.next();
                this.f27131b = entry;
                this.f27132c = ((Map) entry.getValue()).entrySet().iterator();
            }
            Objects.requireNonNull(this.f27131b);
            Map.Entry entry2 = (Map.Entry) this.f27132c.next();
            return Tables.immutableCell(this.f27131b.getKey(), entry2.getKey(), entry2.getValue());
        }
    }

    private class c extends Maps.n0 {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final Object f27134e;

        private class a extends Sets.i {
            private a() {
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public void clear() {
                c.this.b(Predicates.alwaysTrue());
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean contains(Object obj) {
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                return StandardTable.this.m(entry.getKey(), c.this.f27134e, entry.getValue());
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean isEmpty() {
                c cVar = c.this;
                return !StandardTable.this.containsColumn(cVar.f27134e);
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
            public Iterator<Map.Entry<R, V>> iterator() {
                return new b();
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean remove(Object obj) {
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                return StandardTable.this.r(entry.getKey(), c.this.f27134e, entry.getValue());
            }

            @Override // com.google.common.collect.Sets.i, java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean retainAll(Collection<?> collection) {
                return c.this.b(Predicates.not(Predicates.in(collection)));
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public int size() {
                Iterator<Map<C, V>> it = StandardTable.this.backingMap.values().iterator();
                int i10 = 0;
                while (it.hasNext()) {
                    if (it.next().containsKey(c.this.f27134e)) {
                        i10++;
                    }
                }
                return i10;
            }
        }

        private class b extends AbstractIterator {

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final Iterator f27137c;

            class a extends com.google.common.collect.b {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ Map.Entry f27139a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ b f27140b;

                a(b bVar, Map.Entry entry) {
                    this.f27139a = entry;
                    this.f27140b = bVar;
                }

                @Override // com.google.common.collect.b, java.util.Map.Entry
                public R getKey() {
                    return (R) this.f27139a.getKey();
                }

                @Override // com.google.common.collect.b, java.util.Map.Entry
                public V getValue() {
                    return (V) ((Map) this.f27139a.getValue()).get(c.this.f27134e);
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // com.google.common.collect.b, java.util.Map.Entry
                public V setValue(V v10) {
                    return (V) r4.a(((Map) this.f27139a.getValue()).put(c.this.f27134e, Preconditions.checkNotNull(v10)));
                }
            }

            private b() {
                this.f27137c = StandardTable.this.backingMap.entrySet().iterator();
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.common.collect.AbstractIterator
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public Map.Entry computeNext() {
                while (this.f27137c.hasNext()) {
                    Map.Entry entry = (Map.Entry) this.f27137c.next();
                    if (((Map) entry.getValue()).containsKey(c.this.f27134e)) {
                        return new a(this, entry);
                    }
                }
                return (Map.Entry) a();
            }
        }

        /* JADX INFO: renamed from: com.google.common.collect.StandardTable$c$c, reason: collision with other inner class name */
        private class C0352c extends Maps.z {
            C0352c() {
                super(c.this);
            }

            @Override // com.google.common.collect.Maps.z, java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean contains(Object obj) {
                c cVar = c.this;
                return StandardTable.this.contains(obj, cVar.f27134e);
            }

            @Override // com.google.common.collect.Maps.z, java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean remove(Object obj) {
                c cVar = c.this;
                return StandardTable.this.remove(obj, cVar.f27134e) != null;
            }

            @Override // com.google.common.collect.Sets.i, java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean retainAll(Collection<?> collection) {
                return c.this.b(Maps.y(Predicates.not(Predicates.in(collection))));
            }
        }

        private class d extends Maps.m0 {
            d() {
                super(c.this);
            }

            @Override // com.google.common.collect.Maps.m0, java.util.AbstractCollection, java.util.Collection
            public boolean remove(Object obj) {
                return obj != null && c.this.b(Maps.T(Predicates.equalTo(obj)));
            }

            @Override // com.google.common.collect.Maps.m0, java.util.AbstractCollection, java.util.Collection
            public boolean removeAll(Collection<?> collection) {
                return c.this.b(Maps.T(Predicates.in(collection)));
            }

            @Override // com.google.common.collect.Maps.m0, java.util.AbstractCollection, java.util.Collection
            public boolean retainAll(Collection<?> collection) {
                return c.this.b(Maps.T(Predicates.not(Predicates.in(collection))));
            }
        }

        c(Object obj) {
            this.f27134e = Preconditions.checkNotNull(obj);
        }

        @Override // com.google.common.collect.Maps.n0
        Collection a() {
            return new d();
        }

        boolean b(com.google.common.base.i iVar) {
            Iterator<Map.Entry<R, Map<C, V>>> it = StandardTable.this.backingMap.entrySet().iterator();
            boolean z10 = false;
            while (it.hasNext()) {
                Map.Entry<R, Map<C, V>> next = it.next();
                Map<C, V> value = next.getValue();
                V v10 = value.get(this.f27134e);
                if (v10 != null && iVar.apply(Maps.immutableEntry(next.getKey(), v10))) {
                    value.remove(this.f27134e);
                    if (value.isEmpty()) {
                        it.remove();
                    }
                    z10 = true;
                }
            }
            return z10;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean containsKey(Object obj) {
            return StandardTable.this.contains(obj, this.f27134e);
        }

        @Override // com.google.common.collect.Maps.n0
        Set createEntrySet() {
            return new a();
        }

        @Override // com.google.common.collect.Maps.n0
        Set createKeySet() {
            return new C0352c();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public V get(Object obj) {
            return (V) StandardTable.this.get(obj, this.f27134e);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.AbstractMap, java.util.Map
        public V put(R r10, V v10) {
            return (V) StandardTable.this.put(r10, this.f27134e, v10);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public V remove(Object obj) {
            return (V) StandardTable.this.remove(obj, this.f27134e);
        }
    }

    private class d extends AbstractIterator {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final Map f27143c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final Iterator f27144e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        Iterator f27145f;

        private d() {
            this.f27143c = (Map) StandardTable.this.factory.get();
            this.f27144e = StandardTable.this.backingMap.values().iterator();
            this.f27145f = Iterators.e();
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.common.collect.AbstractIterator
        protected Object computeNext() {
            while (true) {
                if (this.f27145f.hasNext()) {
                    Map.Entry entry = (Map.Entry) this.f27145f.next();
                    if (!this.f27143c.containsKey(entry.getKey())) {
                        this.f27143c.put(entry.getKey(), entry.getValue());
                        return entry.getKey();
                    }
                } else {
                    if (!this.f27144e.hasNext()) {
                        return a();
                    }
                    this.f27145f = ((Map) this.f27144e.next()).entrySet().iterator();
                }
            }
        }
    }

    private class e extends i {
        private e() {
            super();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return StandardTable.this.containsColumn(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<C> iterator() {
            return StandardTable.this.n();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            boolean z10 = false;
            if (obj == null) {
                return false;
            }
            Iterator<Map<C, V>> it = StandardTable.this.backingMap.values().iterator();
            while (it.hasNext()) {
                Map<C, V> next = it.next();
                if (next.keySet().remove(obj)) {
                    if (next.isEmpty()) {
                        it.remove();
                    }
                    z10 = true;
                }
            }
            return z10;
        }

        @Override // com.google.common.collect.Sets.i, java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean removeAll(Collection<?> collection) {
            Preconditions.checkNotNull(collection);
            Iterator<Map<C, V>> it = StandardTable.this.backingMap.values().iterator();
            boolean z10 = false;
            while (it.hasNext()) {
                Map<C, V> next = it.next();
                if (Iterators.removeAll(next.keySet().iterator(), collection)) {
                    if (next.isEmpty()) {
                        it.remove();
                    }
                    z10 = true;
                }
            }
            return z10;
        }

        @Override // com.google.common.collect.Sets.i, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean retainAll(Collection<?> collection) {
            Preconditions.checkNotNull(collection);
            Iterator<Map<C, V>> it = StandardTable.this.backingMap.values().iterator();
            boolean z10 = false;
            while (it.hasNext()) {
                Map<C, V> next = it.next();
                if (next.keySet().retainAll(collection)) {
                    if (next.isEmpty()) {
                        it.remove();
                    }
                    z10 = true;
                }
            }
            return z10;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return Iterators.size(iterator());
        }
    }

    private class f extends Maps.n0 {

        private final class a extends i {

            /* JADX INFO: renamed from: com.google.common.collect.StandardTable$f$a$a, reason: collision with other inner class name */
            class C0353a implements com.google.common.base.d {
                C0353a() {
                }

                @Override // com.google.common.base.d
                public Map<R, V> apply(C c10) {
                    return StandardTable.this.column(c10);
                }
            }

            private a() {
                super();
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean contains(Object obj) {
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                if (!StandardTable.this.containsColumn(entry.getKey())) {
                    return false;
                }
                Map<R, V> map = f.this.get(entry.getKey());
                Objects.requireNonNull(map);
                return map.equals(entry.getValue());
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
            public Iterator<Map.Entry<C, Map<R, V>>> iterator() {
                return Maps.i(StandardTable.this.columnKeySet(), new C0353a());
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean remove(Object obj) {
                if (!contains(obj) || !(obj instanceof Map.Entry)) {
                    return false;
                }
                StandardTable.this.q(((Map.Entry) obj).getKey());
                return true;
            }

            @Override // com.google.common.collect.Sets.i, java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean removeAll(Collection<?> collection) {
                Preconditions.checkNotNull(collection);
                return Sets.e(this, collection.iterator());
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.google.common.collect.Sets.i, java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean retainAll(Collection<?> collection) {
                Preconditions.checkNotNull(collection);
                boolean z10 = false;
                for (Object obj : Lists.newArrayList(StandardTable.this.columnKeySet().iterator())) {
                    if (!collection.contains(Maps.immutableEntry(obj, StandardTable.this.column(obj)))) {
                        StandardTable.this.q(obj);
                        z10 = true;
                    }
                }
                return z10;
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public int size() {
                return StandardTable.this.columnKeySet().size();
            }
        }

        private class b extends Maps.m0 {
            b() {
                super(f.this);
            }

            @Override // com.google.common.collect.Maps.m0, java.util.AbstractCollection, java.util.Collection
            public boolean remove(Object obj) {
                for (Map.Entry<Object, Object> entry : f.this.entrySet()) {
                    if (((Map) entry.getValue()).equals(obj)) {
                        StandardTable.this.q(entry.getKey());
                        return true;
                    }
                }
                return false;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.google.common.collect.Maps.m0, java.util.AbstractCollection, java.util.Collection
            public boolean removeAll(Collection<?> collection) {
                Preconditions.checkNotNull(collection);
                boolean z10 = false;
                for (Object obj : Lists.newArrayList(StandardTable.this.columnKeySet().iterator())) {
                    if (collection.contains(StandardTable.this.column(obj))) {
                        StandardTable.this.q(obj);
                        z10 = true;
                    }
                }
                return z10;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.google.common.collect.Maps.m0, java.util.AbstractCollection, java.util.Collection
            public boolean retainAll(Collection<?> collection) {
                Preconditions.checkNotNull(collection);
                boolean z10 = false;
                for (Object obj : Lists.newArrayList(StandardTable.this.columnKeySet().iterator())) {
                    if (!collection.contains(StandardTable.this.column(obj))) {
                        StandardTable.this.q(obj);
                        z10 = true;
                    }
                }
                return z10;
            }
        }

        private f() {
        }

        @Override // com.google.common.collect.Maps.n0
        Collection a() {
            return new b();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean containsKey(Object obj) {
            return StandardTable.this.containsColumn(obj);
        }

        @Override // com.google.common.collect.Maps.n0
        public Set<Map.Entry<C, Map<R, V>>> createEntrySet() {
            return new a();
        }

        @Override // com.google.common.collect.Maps.n0, java.util.AbstractMap, java.util.Map
        public Set<C> keySet() {
            return StandardTable.this.columnKeySet();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Map<R, V> get(Object obj) {
            if (!StandardTable.this.containsColumn(obj)) {
                return null;
            }
            StandardTable standardTable = StandardTable.this;
            Objects.requireNonNull(obj);
            return standardTable.column(obj);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Map<R, V> remove(Object obj) {
            if (StandardTable.this.containsColumn(obj)) {
                return StandardTable.this.q(obj);
            }
            return null;
        }
    }

    class g extends Maps.y {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Object f27152a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Map f27153b;

        class a implements Iterator {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Iterator f27155a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ g f27156b;

            a(g gVar, Iterator it) {
                this.f27155a = it;
                this.f27156b = gVar;
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.f27155a.hasNext();
            }

            @Override // java.util.Iterator
            public void remove() {
                this.f27155a.remove();
                this.f27156b.c();
            }

            @Override // java.util.Iterator
            public Map.Entry<C, V> next() {
                return this.f27156b.e((Map.Entry) this.f27155a.next());
            }
        }

        class b extends i3 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Map.Entry f27157a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ g f27158b;

            b(g gVar, Map.Entry entry) {
                this.f27157a = entry;
                this.f27158b = gVar;
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.common.collect.m3
            public Map.Entry d() {
                return this.f27157a;
            }

            @Override // com.google.common.collect.i3, java.util.Map.Entry
            public boolean equals(Object obj) {
                return standardEquals(obj);
            }

            @Override // com.google.common.collect.i3, java.util.Map.Entry
            public V setValue(V v10) {
                return (V) super.setValue(Preconditions.checkNotNull(v10));
            }
        }

        g(Object obj) {
            this.f27152a = Preconditions.checkNotNull(obj);
        }

        @Override // com.google.common.collect.Maps.y
        Iterator a() {
            d();
            Map map = this.f27153b;
            return map == null ? Iterators.g() : new a(this, map.entrySet().iterator());
        }

        Map b() {
            return StandardTable.this.backingMap.get(this.f27152a);
        }

        void c() {
            d();
            Map map = this.f27153b;
            if (map == null || !map.isEmpty()) {
                return;
            }
            StandardTable.this.backingMap.remove(this.f27152a);
            this.f27153b = null;
        }

        @Override // com.google.common.collect.Maps.y, java.util.AbstractMap, java.util.Map
        public void clear() {
            d();
            Map map = this.f27153b;
            if (map != null) {
                map.clear();
            }
            c();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean containsKey(Object obj) {
            Map map;
            d();
            return (obj == null || (map = this.f27153b) == null || !Maps.F(map, obj)) ? false : true;
        }

        final void d() {
            Map map = this.f27153b;
            if (map == null || (map.isEmpty() && StandardTable.this.backingMap.containsKey(this.f27152a))) {
                this.f27153b = b();
            }
        }

        Map.Entry e(Map.Entry entry) {
            return new b(this, entry);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public V get(Object obj) {
            Map map;
            d();
            if (obj == null || (map = this.f27153b) == null) {
                return null;
            }
            return (V) Maps.G(map, obj);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.AbstractMap, java.util.Map
        public V put(C c10, V v10) {
            Preconditions.checkNotNull(c10);
            Preconditions.checkNotNull(v10);
            Map map = this.f27153b;
            return (map == null || map.isEmpty()) ? (V) StandardTable.this.put(this.f27152a, c10, v10) : (V) this.f27153b.put(c10, v10);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public V remove(Object obj) {
            d();
            Map map = this.f27153b;
            if (map == null) {
                return null;
            }
            V v10 = (V) Maps.H(map, obj);
            c();
            return v10;
        }

        @Override // com.google.common.collect.Maps.y, java.util.AbstractMap, java.util.Map
        public int size() {
            d();
            Map map = this.f27153b;
            if (map == null) {
                return 0;
            }
            return map.size();
        }
    }

    class h extends Maps.n0 {

        private final class a extends i {

            /* JADX INFO: renamed from: com.google.common.collect.StandardTable$h$a$a, reason: collision with other inner class name */
            class C0354a implements com.google.common.base.d {
                C0354a() {
                }

                @Override // com.google.common.base.d
                public Map<C, V> apply(R r10) {
                    return StandardTable.this.row(r10);
                }
            }

            private a() {
                super();
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean contains(Object obj) {
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                return entry.getKey() != null && (entry.getValue() instanceof Map) && Collections2.f(StandardTable.this.backingMap.entrySet(), entry);
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
            public Iterator<Map.Entry<R, Map<C, V>>> iterator() {
                return Maps.i(StandardTable.this.backingMap.keySet(), new C0354a());
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean remove(Object obj) {
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                return entry.getKey() != null && (entry.getValue() instanceof Map) && StandardTable.this.backingMap.entrySet().remove(entry);
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public int size() {
                return StandardTable.this.backingMap.size();
            }
        }

        h() {
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean containsKey(Object obj) {
            return StandardTable.this.containsRow(obj);
        }

        @Override // com.google.common.collect.Maps.n0
        protected Set createEntrySet() {
            return new a();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Map<C, V> get(Object obj) {
            if (!StandardTable.this.containsRow(obj)) {
                return null;
            }
            StandardTable standardTable = StandardTable.this;
            Objects.requireNonNull(obj);
            return standardTable.row(obj);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Map<C, V> remove(Object obj) {
            if (obj == null) {
                return null;
            }
            return StandardTable.this.backingMap.remove(obj);
        }
    }

    private abstract class i extends Sets.i {
        private i() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            StandardTable.this.backingMap.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean isEmpty() {
            return StandardTable.this.backingMap.isEmpty();
        }
    }

    StandardTable(Map map, com.google.common.base.k kVar) {
        this.backingMap = map;
        this.factory = kVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean m(Object obj, Object obj2, Object obj3) {
        return obj3 != null && obj3.equals(get(obj, obj2));
    }

    private Map p(Object obj) {
        Map<C, V> map = this.backingMap.get(obj);
        if (map != null) {
            return map;
        }
        Map<C, V> map2 = (Map) this.factory.get();
        this.backingMap.put(obj, map2);
        return map2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Map q(Object obj) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<Map.Entry<R, Map<C, V>>> it = this.backingMap.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<R, Map<C, V>> next = it.next();
            V vRemove = next.getValue().remove(obj);
            if (vRemove != null) {
                linkedHashMap.put(next.getKey(), vRemove);
                if (next.getValue().isEmpty()) {
                    it.remove();
                }
            }
        }
        return linkedHashMap;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean r(Object obj, Object obj2, Object obj3) {
        if (!m(obj, obj2, obj3)) {
            return false;
        }
        remove(obj, obj2);
        return true;
    }

    @Override // com.google.common.collect.i, com.google.common.collect.i5
    public Set<i5.a> cellSet() {
        return super.cellSet();
    }

    @Override // com.google.common.collect.i, com.google.common.collect.i5
    public void clear() {
        this.backingMap.clear();
    }

    @Override // com.google.common.collect.i, com.google.common.collect.i5
    public Map<R, V> column(C c10) {
        return new c(c10);
    }

    @Override // com.google.common.collect.i, com.google.common.collect.i5
    public Set<C> columnKeySet() {
        Set<C> set = this.f27127c;
        if (set != null) {
            return set;
        }
        e eVar = new e();
        this.f27127c = eVar;
        return eVar;
    }

    @Override // com.google.common.collect.i, com.google.common.collect.i5
    public Map<C, Map<R, V>> columnMap() {
        f fVar = this.f27129f;
        if (fVar != null) {
            return fVar;
        }
        f fVar2 = new f();
        this.f27129f = fVar2;
        return fVar2;
    }

    @Override // com.google.common.collect.i, com.google.common.collect.i5
    public boolean contains(Object obj, Object obj2) {
        return (obj == null || obj2 == null || !super.contains(obj, obj2)) ? false : true;
    }

    @Override // com.google.common.collect.i, com.google.common.collect.i5
    public boolean containsColumn(Object obj) {
        if (obj == null) {
            return false;
        }
        Iterator<Map<C, V>> it = this.backingMap.values().iterator();
        while (it.hasNext()) {
            if (Maps.F(it.next(), obj)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.common.collect.i, com.google.common.collect.i5
    public boolean containsRow(Object obj) {
        return obj != null && Maps.F(this.backingMap, obj);
    }

    @Override // com.google.common.collect.i, com.google.common.collect.i5
    public boolean containsValue(Object obj) {
        return obj != null && super.containsValue(obj);
    }

    @Override // com.google.common.collect.i
    Iterator d() {
        return new b();
    }

    @Override // com.google.common.collect.i, com.google.common.collect.i5
    public V get(Object obj, Object obj2) {
        if (obj == null || obj2 == null) {
            return null;
        }
        return (V) super.get(obj, obj2);
    }

    @Override // com.google.common.collect.i, com.google.common.collect.i5
    public boolean isEmpty() {
        return this.backingMap.isEmpty();
    }

    Iterator n() {
        return new d();
    }

    Map o() {
        return new h();
    }

    @Override // com.google.common.collect.i, com.google.common.collect.i5
    public V put(R r10, C c10, V v10) {
        Preconditions.checkNotNull(r10);
        Preconditions.checkNotNull(c10);
        Preconditions.checkNotNull(v10);
        return (V) p(r10).put(c10, v10);
    }

    @Override // com.google.common.collect.i, com.google.common.collect.i5
    public V remove(Object obj, Object obj2) {
        Map map;
        if (obj == null || obj2 == null || (map = (Map) Maps.G(this.backingMap, obj)) == null) {
            return null;
        }
        V v10 = (V) map.remove(obj2);
        if (map.isEmpty()) {
            this.backingMap.remove(obj);
        }
        return v10;
    }

    @Override // com.google.common.collect.i, com.google.common.collect.i5
    public Map<C, V> row(R r10) {
        return new g(r10);
    }

    @Override // com.google.common.collect.i, com.google.common.collect.i5
    public Set<R> rowKeySet() {
        return rowMap().keySet();
    }

    @Override // com.google.common.collect.i, com.google.common.collect.i5
    public Map<R, Map<C, V>> rowMap() {
        Map<R, Map<C, V>> map = this.f27128e;
        if (map != null) {
            return map;
        }
        Map<R, Map<C, V>> mapO = o();
        this.f27128e = mapO;
        return mapO;
    }

    @Override // com.google.common.collect.i, com.google.common.collect.i5
    public int size() {
        Iterator<Map<C, V>> it = this.backingMap.values().iterator();
        int size = 0;
        while (it.hasNext()) {
            size += it.next().size();
        }
        return size;
    }

    @Override // com.google.common.collect.i, com.google.common.collect.i5
    public Collection<V> values() {
        return (Collection<V>) super.values();
    }
}
