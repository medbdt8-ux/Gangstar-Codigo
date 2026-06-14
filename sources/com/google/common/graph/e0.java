package com.google.common.graph;

import java.util.Set;

/* JADX INFO: loaded from: classes6.dex */
abstract class e0 extends h {
    e0() {
    }

    @Override // com.google.common.graph.h, com.google.common.graph.c, com.google.common.graph.v, com.google.common.graph.h0
    public Set<Object> adjacentNodes(Object obj) {
        return i().adjacentNodes(obj);
    }

    @Override // com.google.common.graph.h, com.google.common.graph.c, com.google.common.graph.v, com.google.common.graph.h0
    public boolean allowsSelfLoops() {
        return i().allowsSelfLoops();
    }

    @Override // com.google.common.graph.c
    protected long c() {
        return i().edges().size();
    }

    @Override // com.google.common.graph.h, com.google.common.graph.c, com.google.common.graph.v, com.google.common.graph.h0
    public int degree(Object obj) {
        return i().degree(obj);
    }

    @Override // com.google.common.graph.h, com.google.common.graph.c, com.google.common.graph.v, com.google.common.graph.h0
    public boolean hasEdgeConnecting(Object obj, Object obj2) {
        return i().hasEdgeConnecting(obj, obj2);
    }

    abstract v i();

    @Override // com.google.common.graph.h, com.google.common.graph.c, com.google.common.graph.v, com.google.common.graph.h0
    public int inDegree(Object obj) {
        return i().inDegree(obj);
    }

    @Override // com.google.common.graph.h, com.google.common.graph.c, com.google.common.graph.v, com.google.common.graph.h0
    public ElementOrder<Object> incidentEdgeOrder() {
        return i().incidentEdgeOrder();
    }

    @Override // com.google.common.graph.h, com.google.common.graph.c, com.google.common.graph.v, com.google.common.graph.h0
    public Set<EndpointPair<Object>> incidentEdges(Object obj) {
        return i().incidentEdges(obj);
    }

    @Override // com.google.common.graph.h, com.google.common.graph.c, com.google.common.graph.v, com.google.common.graph.h0
    public boolean isDirected() {
        return i().isDirected();
    }

    @Override // com.google.common.graph.h, com.google.common.graph.c, com.google.common.graph.v, com.google.common.graph.h0
    public ElementOrder<Object> nodeOrder() {
        return i().nodeOrder();
    }

    @Override // com.google.common.graph.h, com.google.common.graph.c, com.google.common.graph.v, com.google.common.graph.h0
    public Set<Object> nodes() {
        return i().nodes();
    }

    @Override // com.google.common.graph.h, com.google.common.graph.c, com.google.common.graph.v, com.google.common.graph.h0
    public int outDegree(Object obj) {
        return i().outDegree(obj);
    }

    @Override // com.google.common.graph.h, com.google.common.graph.c, com.google.common.graph.v, com.google.common.graph.h0
    public boolean hasEdgeConnecting(EndpointPair<Object> endpointPair) {
        return i().hasEdgeConnecting(endpointPair);
    }

    @Override // com.google.common.graph.h, com.google.common.graph.c, com.google.common.graph.v, com.google.common.graph.x0, com.google.common.graph.h0
    public Set<Object> predecessors(Object obj) {
        return i().predecessors(obj);
    }

    @Override // com.google.common.graph.h, com.google.common.graph.c, com.google.common.graph.v, com.google.common.graph.d1, com.google.common.graph.h0
    public Set<Object> successors(Object obj) {
        return i().successors(obj);
    }
}
