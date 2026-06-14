package com.google.common.collect;

import com.google.common.base.MoreObjects;
import com.google.common.base.Preconditions;
import com.google.common.base.Predicates;
import com.google.common.collect.Maps;
import com.google.common.collect.Multimaps;
import com.google.common.collect.Multisets;
import com.google.common.collect.q4;
import com.google.common.collect.t2;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes6.dex */
class t2 extends com.google.common.collect.c implements z2 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final m4 f27393g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final com.google.common.base.i f27394h;

    class a extends Maps.n0 {

        /* JADX INFO: renamed from: com.google.common.collect.t2$a$a, reason: collision with other inner class name */
        class C0361a extends Maps.q {

            /* JADX INFO: renamed from: com.google.common.collect.t2$a$a$a, reason: collision with other inner class name */
            class C0362a extends AbstractIterator {

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                final Iterator f27397c;

                C0362a() {
                    this.f27397c = t2.this.f27393g.asMap().entrySet().iterator();
                }

                /* JADX INFO: Access modifiers changed from: protected */
                @Override // com.google.common.collect.AbstractIterator
                /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
                public Map.Entry computeNext() {
                    while (this.f27397c.hasNext()) {
                        Map.Entry entry = (Map.Entry) this.f27397c.next();
                        Object key = entry.getKey();
                        Collection collectionN = t2.n((Collection) entry.getValue(), t2.this.new c(key));
                        if (!collectionN.isEmpty()) {
                            return Maps.immutableEntry(key, collectionN);
                        }
                    }
                    return (Map.Entry) a();
                }
            }

            C0361a() {
            }

            @Override // com.google.common.collect.Maps.q
            Map c() {
                return a.this;
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
            public Iterator<Map.Entry<Object, Collection<Object>>> iterator() {
                return new C0362a();
            }

            @Override // com.google.common.collect.Maps.q, com.google.common.collect.Sets.i, java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean removeAll(Collection<?> collection) {
                return t2.this.o(Predicates.in(collection));
            }

            @Override // com.google.common.collect.Maps.q, com.google.common.collect.Sets.i, java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean retainAll(Collection<?> collection) {
                return t2.this.o(Predicates.not(Predicates.in(collection)));
            }

            @Override // com.google.common.collect.Maps.q, java.util.AbstractCollection, java.util.Collection, java.util.Set
            public int size() {
                return Iterators.size(iterator());
            }
        }

        class b extends Maps.z {
            b() {
                super(a.this);
            }

            @Override // com.google.common.collect.Maps.z, java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean remove(Object obj) {
                return a.this.remove(obj) != null;
            }

            @Override // com.google.common.collect.Sets.i, java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean removeAll(Collection<?> collection) {
                return t2.this.o(Maps.y(Predicates.in(collection)));
            }

            @Override // com.google.common.collect.Sets.i, java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean retainAll(Collection<?> collection) {
                return t2.this.o(Maps.y(Predicates.not(Predicates.in(collection))));
            }
        }

        class c extends Maps.m0 {
            c() {
                super(a.this);
            }

            @Override // com.google.common.collect.Maps.m0, java.util.AbstractCollection, java.util.Collection
            public boolean remove(Object obj) {
                if (!(obj instanceof Collection)) {
                    return false;
                }
                Collection collection = (Collection) obj;
                Iterator<Map.Entry<Object, Collection<Object>>> it = t2.this.f27393g.asMap().entrySet().iterator();
                while (it.hasNext()) {
                    Map.Entry<Object, Collection<Object>> next = it.next();
                    Collection collectionN = t2.n(next.getValue(), t2.this.new c(next.getKey()));
                    if (!collectionN.isEmpty() && collection.equals(collectionN)) {
                        if (collectionN.size() == next.getValue().size()) {
                            it.remove();
                            return true;
                        }
                        collectionN.clear();
                        return true;
                    }
                }
                return false;
            }

            @Override // com.google.common.collect.Maps.m0, java.util.AbstractCollection, java.util.Collection
            public boolean removeAll(Collection<?> collection) {
                return t2.this.o(Maps.T(Predicates.in(collection)));
            }

            @Override // com.google.common.collect.Maps.m0, java.util.AbstractCollection, java.util.Collection
            public boolean retainAll(Collection<?> collection) {
                return t2.this.o(Maps.T(Predicates.not(Predicates.in(collection))));
            }
        }

        a() {
        }

        @Override // com.google.common.collect.Maps.n0
        Collection a() {
            return new c();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public void clear() {
            t2.this.clear();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean containsKey(Object obj) {
            return get(obj) != null;
        }

        @Override // com.google.common.collect.Maps.n0
        Set createEntrySet() {
            return new C0361a();
        }

        @Override // com.google.common.collect.Maps.n0
        Set createKeySet() {
            return new b();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Collection<Object> get(Object obj) {
            Collection<Object> collection = t2.this.f27393g.asMap().get(obj);
            if (collection == null) {
                return null;
            }
            Collection<Object> collectionN = t2.n(collection, t2.this.new c(obj));
            if (collectionN.isEmpty()) {
                return null;
            }
            return collectionN;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Collection<Object> remove(Object obj) {
            Collection<Object> collection = t2.this.f27393g.asMap().get(obj);
            if (collection == null) {
                return null;
            }
            ArrayList arrayListNewArrayList = Lists.newArrayList();
            Iterator<Object> it = collection.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                if (t2.this.p(obj, next)) {
                    it.remove();
                    arrayListNewArrayList.add(next);
                }
            }
            if (arrayListNewArrayList.isEmpty()) {
                return null;
            }
            return t2.this.f27393g instanceof b5 ? Collections.unmodifiableSet(Sets.newLinkedHashSet(arrayListNewArrayList)) : Collections.unmodifiableList(arrayListNewArrayList);
        }
    }

    class b extends Multimaps.c {

        class a extends Multisets.i {
            a() {
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static /* synthetic */ boolean e(com.google.common.base.i iVar, Map.Entry entry) {
                return iVar.apply(Multisets.immutableEntry(entry.getKey(), ((Collection) entry.getValue()).size()));
            }

            private boolean f(final com.google.common.base.i iVar) {
                return t2.this.o(new com.google.common.base.i() { // from class: com.google.common.collect.u2
                    @Override // com.google.common.base.i
                    public final boolean apply(Object obj) {
                        return t2.b.a.e(iVar, (Map.Entry) obj);
                    }
                });
            }

            @Override // com.google.common.collect.Multisets.i
            q4 c() {
                return b.this;
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
            public Iterator<q4.a> iterator() {
                return b.this.i();
            }

            @Override // com.google.common.collect.Sets.i, java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean removeAll(Collection<?> collection) {
                return f(Predicates.in(collection));
            }

            @Override // com.google.common.collect.Sets.i, java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean retainAll(Collection<?> collection) {
                return f(Predicates.not(Predicates.in(collection)));
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public int size() {
                return t2.this.keySet().size();
            }
        }

        b() {
            super(t2.this);
        }

        @Override // com.google.common.collect.d, com.google.common.collect.q4
        public Set<q4.a> entrySet() {
            return new a();
        }

        @Override // com.google.common.collect.Multimaps.c, com.google.common.collect.d, com.google.common.collect.q4
        public int remove(Object obj, int i10) {
            l2.b(i10, "occurrences");
            if (i10 == 0) {
                return count(obj);
            }
            Collection<Object> collection = t2.this.f27393g.asMap().get(obj);
            int i11 = 0;
            if (collection == null) {
                return 0;
            }
            Iterator<Object> it = collection.iterator();
            while (it.hasNext()) {
                if (t2.this.p(obj, it.next()) && (i11 = i11 + 1) <= i10) {
                    it.remove();
                }
            }
            return i11;
        }
    }

    final class c implements com.google.common.base.i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Object f27403a;

        c(Object obj) {
            this.f27403a = obj;
        }

        @Override // com.google.common.base.i
        public boolean apply(Object obj) {
            return t2.this.p(this.f27403a, obj);
        }
    }

    t2(m4 m4Var, com.google.common.base.i iVar) {
        this.f27393g = (m4) Preconditions.checkNotNull(m4Var);
        this.f27394h = (com.google.common.base.i) Preconditions.checkNotNull(iVar);
    }

    static Collection n(Collection collection, com.google.common.base.i iVar) {
        return collection instanceof Set ? Sets.filter((Set) collection, iVar) : Collections2.filter(collection, iVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean p(Object obj, Object obj2) {
        return this.f27394h.apply(Maps.immutableEntry(obj, obj2));
    }

    @Override // com.google.common.collect.c, com.google.common.collect.m4
    public void clear() {
        entries().clear();
    }

    @Override // com.google.common.collect.c, com.google.common.collect.m4
    public boolean containsKey(Object obj) {
        return asMap().get(obj) != null;
    }

    @Override // com.google.common.collect.c
    Map d() {
        return new a();
    }

    @Override // com.google.common.collect.z2
    public com.google.common.base.i entryPredicate() {
        return this.f27394h;
    }

    @Override // com.google.common.collect.c
    Collection g() {
        return n(this.f27393g.entries(), this.f27394h);
    }

    @Override // com.google.common.collect.c, com.google.common.collect.m4, com.google.common.collect.e4
    public Collection<Object> get(Object obj) {
        return n(this.f27393g.get(obj), new c(obj));
    }

    @Override // com.google.common.collect.c
    Set h() {
        return asMap().keySet();
    }

    @Override // com.google.common.collect.c
    q4 i() {
        return new b();
    }

    @Override // com.google.common.collect.c
    Collection j() {
        return new a3(this);
    }

    @Override // com.google.common.collect.c
    Iterator k() {
        throw new AssertionError("should never be called");
    }

    boolean o(com.google.common.base.i iVar) {
        Iterator<Map.Entry<Object, Collection<Object>>> it = this.f27393g.asMap().entrySet().iterator();
        boolean z10 = false;
        while (it.hasNext()) {
            Map.Entry<Object, Collection<Object>> next = it.next();
            Object key = next.getKey();
            Collection collectionN = n(next.getValue(), new c(key));
            if (!collectionN.isEmpty() && iVar.apply(Maps.immutableEntry(key, collectionN))) {
                if (collectionN.size() == next.getValue().size()) {
                    it.remove();
                } else {
                    collectionN.clear();
                }
                z10 = true;
            }
        }
        return z10;
    }

    Collection q() {
        return this.f27393g instanceof b5 ? Collections.emptySet() : Collections.emptyList();
    }

    @Override // com.google.common.collect.c, com.google.common.collect.m4, com.google.common.collect.e4
    public Collection<Object> removeAll(Object obj) {
        return (Collection) MoreObjects.firstNonNull(asMap().remove(obj), q());
    }

    @Override // com.google.common.collect.c, com.google.common.collect.m4
    public int size() {
        return entries().size();
    }

    @Override // com.google.common.collect.z2
    public m4 unfiltered() {
        return this.f27393g;
    }
}
