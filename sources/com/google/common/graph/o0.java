package com.google.common.graph;

import java.util.AbstractSet;
import java.util.Set;

/* JADX INFO: loaded from: classes6.dex */
abstract class o0 extends AbstractSet {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Object f27569a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final v f27570b;

    o0(v vVar, Object obj) {
        this.f27570b = vVar;
        this.f27569a = obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        if (!(obj instanceof EndpointPair)) {
            return false;
        }
        EndpointPair endpointPair = (EndpointPair) obj;
        if (this.f27570b.isDirected()) {
            if (!endpointPair.isOrdered()) {
                return false;
            }
            Object objSource = endpointPair.source();
            Object objTarget = endpointPair.target();
            return (this.f27569a.equals(objSource) && this.f27570b.successors(this.f27569a).contains(objTarget)) || (this.f27569a.equals(objTarget) && this.f27570b.predecessors(this.f27569a).contains(objSource));
        }
        if (endpointPair.isOrdered()) {
            return false;
        }
        Set<Object> setAdjacentNodes = this.f27570b.adjacentNodes(this.f27569a);
        Object objNodeU = endpointPair.nodeU();
        Object objNodeV = endpointPair.nodeV();
        return (this.f27569a.equals(objNodeV) && setAdjacentNodes.contains(objNodeU)) || (this.f27569a.equals(objNodeU) && setAdjacentNodes.contains(objNodeV));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean remove(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        return this.f27570b.isDirected() ? (this.f27570b.inDegree(this.f27569a) + this.f27570b.outDegree(this.f27569a)) - (this.f27570b.successors(this.f27569a).contains(this.f27569a) ? 1 : 0) : this.f27570b.adjacentNodes(this.f27569a).size();
    }
}
