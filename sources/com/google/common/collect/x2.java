package com.google.common.collect;

import com.google.common.base.Preconditions;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes6.dex */
class x2 extends com.google.common.collect.c implements z2 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final m4 f27422g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final com.google.common.base.i f27423h;

    static class a extends g3 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Object f27424a;

        a(Object obj) {
            this.f27424a = obj;
        }

        @Override // com.google.common.collect.d3, java.util.Collection, java.util.Queue
        public boolean add(Object obj) {
            add(0, obj);
            return true;
        }

        @Override // com.google.common.collect.d3, java.util.Collection
        public boolean addAll(Collection<Object> collection) {
            addAll(0, collection);
            return true;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.common.collect.m3
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public List d() {
            return Collections.emptyList();
        }

        @Override // com.google.common.collect.g3, java.util.List
        public void add(int i10, Object obj) {
            Preconditions.checkPositionIndex(i10, 0);
            throw new IllegalArgumentException("Key does not satisfy predicate: " + this.f27424a);
        }

        @Override // com.google.common.collect.g3, java.util.List
        public boolean addAll(int i10, Collection<Object> collection) {
            Preconditions.checkNotNull(collection);
            Preconditions.checkPositionIndex(i10, 0);
            throw new IllegalArgumentException("Key does not satisfy predicate: " + this.f27424a);
        }
    }

    static class b extends o3 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Object f27425a;

        b(Object obj) {
            this.f27425a = obj;
        }

        @Override // com.google.common.collect.d3, java.util.Collection, java.util.Queue
        public boolean add(Object obj) {
            throw new IllegalArgumentException("Key does not satisfy predicate: " + this.f27425a);
        }

        @Override // com.google.common.collect.d3, java.util.Collection
        public boolean addAll(Collection<Object> collection) {
            Preconditions.checkNotNull(collection);
            throw new IllegalArgumentException("Key does not satisfy predicate: " + this.f27425a);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.common.collect.m3
        /* JADX INFO: renamed from: j */
        public Set d() {
            return Collections.emptySet();
        }
    }

    class c extends d3 {
        c() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.common.collect.m3
        public Collection d() {
            return Collections2.filter(x2.this.f27422g.entries(), x2.this.entryPredicate());
        }

        @Override // com.google.common.collect.d3, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            if (x2.this.f27422g.containsKey(entry.getKey()) && x2.this.f27423h.apply(entry.getKey())) {
                return x2.this.f27422g.remove(entry.getKey(), entry.getValue());
            }
            return false;
        }
    }

    x2(m4 m4Var, com.google.common.base.i iVar) {
        this.f27422g = (m4) Preconditions.checkNotNull(m4Var);
        this.f27423h = (com.google.common.base.i) Preconditions.checkNotNull(iVar);
    }

    @Override // com.google.common.collect.c, com.google.common.collect.m4
    public void clear() {
        keySet().clear();
    }

    @Override // com.google.common.collect.c, com.google.common.collect.m4
    public boolean containsKey(Object obj) {
        if (this.f27422g.containsKey(obj)) {
            return this.f27423h.apply(obj);
        }
        return false;
    }

    @Override // com.google.common.collect.c
    Map d() {
        return Maps.filterKeys(this.f27422g.asMap(), this.f27423h);
    }

    @Override // com.google.common.collect.z2
    public com.google.common.base.i entryPredicate() {
        return Maps.y(this.f27423h);
    }

    @Override // com.google.common.collect.c
    Collection g() {
        return new c();
    }

    @Override // com.google.common.collect.c, com.google.common.collect.m4, com.google.common.collect.e4
    public Collection<Object> get(Object obj) {
        return this.f27423h.apply(obj) ? this.f27422g.get(obj) : this.f27422g instanceof b5 ? new b(obj) : new a(obj);
    }

    @Override // com.google.common.collect.c
    Set h() {
        return Sets.filter(this.f27422g.keySet(), this.f27423h);
    }

    @Override // com.google.common.collect.c
    q4 i() {
        return Multisets.filter(this.f27422g.keys(), this.f27423h);
    }

    @Override // com.google.common.collect.c
    Collection j() {
        return new a3(this);
    }

    @Override // com.google.common.collect.c
    Iterator k() {
        throw new AssertionError("should never be called");
    }

    Collection m() {
        return this.f27422g instanceof b5 ? Collections.emptySet() : Collections.emptyList();
    }

    @Override // com.google.common.collect.c, com.google.common.collect.m4, com.google.common.collect.e4
    public Collection<Object> removeAll(Object obj) {
        return containsKey(obj) ? this.f27422g.removeAll(obj) : m();
    }

    @Override // com.google.common.collect.c, com.google.common.collect.m4
    public int size() {
        Iterator<Collection<Object>> it = asMap().values().iterator();
        int size = 0;
        while (it.hasNext()) {
            size += it.next().size();
        }
        return size;
    }

    public m4 unfiltered() {
        return this.f27422g;
    }
}
