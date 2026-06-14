package com.google.common.graph;

import com.google.common.base.Preconditions;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes6.dex */
class c1 extends u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f27521a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f27522b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ElementOrder f27523c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final p0 f27524d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    long f27525e;

    class a extends o0 {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ i0 f27526c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ c1 f27527e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(c1 c1Var, v vVar, Object obj, i0 i0Var) {
            super(vVar, obj);
            this.f27526c = i0Var;
            this.f27527e = c1Var;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<EndpointPair<Object>> iterator() {
            return this.f27526c.incidentEdgeIterator(this.f27569a);
        }
    }

    c1(i iVar) {
        this(iVar, iVar.f27548c.b(((Integer) iVar.f27550e.or(10)).intValue()), 0L);
    }

    private final i0 l(Object obj) {
        i0 i0Var = (i0) this.f27524d.e(obj);
        if (i0Var != null) {
            return i0Var;
        }
        Preconditions.checkNotNull(obj);
        throw new IllegalArgumentException("Node " + obj + " is not an element of this graph.");
    }

    private final Object n(Object obj, Object obj2, Object obj3) {
        i0 i0Var = (i0) this.f27524d.e(obj);
        Object objValue = i0Var == null ? null : i0Var.value(obj2);
        return objValue == null ? obj3 : objValue;
    }

    private final boolean o(Object obj, Object obj2) {
        i0 i0Var = (i0) this.f27524d.e(obj);
        return i0Var != null && i0Var.successors().contains(obj2);
    }

    @Override // com.google.common.graph.u, com.google.common.graph.c, com.google.common.graph.v, com.google.common.graph.h0
    public Set<Object> adjacentNodes(Object obj) {
        return g(l(obj).adjacentNodes(), obj);
    }

    @Override // com.google.common.graph.u, com.google.common.graph.c, com.google.common.graph.v, com.google.common.graph.h0
    public boolean allowsSelfLoops() {
        return this.f27522b;
    }

    @Override // com.google.common.graph.c
    protected long c() {
        return this.f27525e;
    }

    @Override // com.google.common.graph.u, com.google.common.graph.i1
    public Object edgeValueOrDefault(Object obj, Object obj2, Object obj3) {
        return n(Preconditions.checkNotNull(obj), Preconditions.checkNotNull(obj2), obj3);
    }

    @Override // com.google.common.graph.u, com.google.common.graph.c, com.google.common.graph.v, com.google.common.graph.h0
    public boolean hasEdgeConnecting(Object obj, Object obj2) {
        return o(Preconditions.checkNotNull(obj), Preconditions.checkNotNull(obj2));
    }

    @Override // com.google.common.graph.u, com.google.common.graph.c, com.google.common.graph.v, com.google.common.graph.h0
    public Set<EndpointPair<Object>> incidentEdges(Object obj) {
        return g(new a(this, this, obj, l(obj)), obj);
    }

    @Override // com.google.common.graph.u, com.google.common.graph.c, com.google.common.graph.v, com.google.common.graph.h0
    public boolean isDirected() {
        return this.f27521a;
    }

    final boolean m(Object obj) {
        return this.f27524d.d(obj);
    }

    @Override // com.google.common.graph.u, com.google.common.graph.c, com.google.common.graph.v, com.google.common.graph.h0
    public ElementOrder<Object> nodeOrder() {
        return this.f27523c;
    }

    @Override // com.google.common.graph.u, com.google.common.graph.c, com.google.common.graph.v, com.google.common.graph.h0
    public Set<Object> nodes() {
        return this.f27524d.j();
    }

    @Override // com.google.common.graph.u, com.google.common.graph.i1
    public Object edgeValueOrDefault(EndpointPair<Object> endpointPair, Object obj) {
        h(endpointPair);
        return n(endpointPair.nodeU(), endpointPair.nodeV(), obj);
    }

    @Override // com.google.common.graph.u, com.google.common.graph.c, com.google.common.graph.v, com.google.common.graph.h0
    public boolean hasEdgeConnecting(EndpointPair<Object> endpointPair) {
        Preconditions.checkNotNull(endpointPair);
        return d(endpointPair) && o(endpointPair.nodeU(), endpointPair.nodeV());
    }

    @Override // com.google.common.graph.u, com.google.common.graph.c, com.google.common.graph.v, com.google.common.graph.x0, com.google.common.graph.h0
    public Set<Object> predecessors(Object obj) {
        return g(l(obj).predecessors(), obj);
    }

    @Override // com.google.common.graph.u, com.google.common.graph.c, com.google.common.graph.v, com.google.common.graph.d1, com.google.common.graph.h0
    public Set<Object> successors(Object obj) {
        return g(l(obj).successors(), obj);
    }

    c1(i iVar, Map map, long j10) {
        p0 p0Var;
        this.f27521a = iVar.f27546a;
        this.f27522b = iVar.f27547b;
        this.f27523c = iVar.f27548c.a();
        if (map instanceof TreeMap) {
            p0Var = new q0(map);
        } else {
            p0Var = new p0(map);
        }
        this.f27524d = p0Var;
        this.f27525e = Graphs.c(j10);
    }
}
