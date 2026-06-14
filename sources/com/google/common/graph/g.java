package com.google.common.graph;

import com.google.common.base.Preconditions;
import com.google.common.collect.Iterables;
import com.google.common.collect.Iterators;
import com.google.common.collect.Sets;
import com.google.common.collect.z5;
import com.google.common.math.IntMath;
import java.util.AbstractSet;
import java.util.Collections;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes6.dex */
abstract class g implements w0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Map f27539a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Map f27540b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f27541c;

    class a extends AbstractSet {
        a() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return g.this.f27539a.containsKey(obj) || g.this.f27540b.containsKey(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return IntMath.saturatedAdd(g.this.f27539a.size(), g.this.f27540b.size() - g.this.f27541c);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public z5 iterator() {
            return Iterators.unmodifiableIterator((g.this.f27541c == 0 ? Iterables.concat(g.this.f27539a.keySet(), g.this.f27540b.keySet()) : Sets.union(g.this.f27539a.keySet(), g.this.f27540b.keySet())).iterator());
        }
    }

    g(Map map, Map map2, int i10) {
        this.f27539a = (Map) Preconditions.checkNotNull(map);
        this.f27540b = (Map) Preconditions.checkNotNull(map2);
        this.f27541c = Graphs.b(i10);
        Preconditions.checkState(i10 <= map.size() && i10 <= map2.size());
    }

    @Override // com.google.common.graph.w0
    public void addInEdge(Object obj, Object obj2, boolean z10) {
        Preconditions.checkNotNull(obj);
        Preconditions.checkNotNull(obj2);
        if (z10) {
            int i10 = this.f27541c + 1;
            this.f27541c = i10;
            Graphs.d(i10);
        }
        Preconditions.checkState(this.f27539a.put(obj, obj2) == null);
    }

    @Override // com.google.common.graph.w0
    public void addOutEdge(Object obj, Object obj2) {
        Preconditions.checkNotNull(obj);
        Preconditions.checkNotNull(obj2);
        Preconditions.checkState(this.f27540b.put(obj, obj2) == null);
    }

    @Override // com.google.common.graph.w0
    public Object adjacentNode(Object obj) {
        Object obj2 = this.f27540b.get(obj);
        Objects.requireNonNull(obj2);
        return obj2;
    }

    @Override // com.google.common.graph.w0
    public Set<Object> adjacentNodes() {
        return Sets.union(predecessors(), successors());
    }

    @Override // com.google.common.graph.w0
    public abstract /* synthetic */ Set edgesConnecting(Object obj);

    @Override // com.google.common.graph.w0
    public Set<Object> inEdges() {
        return Collections.unmodifiableSet(this.f27539a.keySet());
    }

    @Override // com.google.common.graph.w0
    public Set<Object> incidentEdges() {
        return new a();
    }

    @Override // com.google.common.graph.w0
    public Set<Object> outEdges() {
        return Collections.unmodifiableSet(this.f27540b.keySet());
    }

    @Override // com.google.common.graph.w0
    public abstract /* synthetic */ Set predecessors();

    @Override // com.google.common.graph.w0
    public Object removeInEdge(Object obj, boolean z10) {
        if (z10) {
            int i10 = this.f27541c - 1;
            this.f27541c = i10;
            Graphs.b(i10);
        }
        Object objRemove = this.f27539a.remove(obj);
        Objects.requireNonNull(objRemove);
        return objRemove;
    }

    @Override // com.google.common.graph.w0
    public Object removeOutEdge(Object obj) {
        Object objRemove = this.f27540b.remove(obj);
        Objects.requireNonNull(objRemove);
        return objRemove;
    }

    @Override // com.google.common.graph.w0
    public abstract /* synthetic */ Set successors();
}
