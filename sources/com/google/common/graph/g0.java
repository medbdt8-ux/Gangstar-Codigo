package com.google.common.graph;

import java.util.Set;

/* JADX INFO: loaded from: classes6.dex */
abstract class g0 extends u {
    g0() {
    }

    @Override // com.google.common.graph.u, com.google.common.graph.c, com.google.common.graph.v, com.google.common.graph.h0
    public Set<Object> adjacentNodes(Object obj) {
        return l().adjacentNodes(obj);
    }

    @Override // com.google.common.graph.u, com.google.common.graph.c, com.google.common.graph.v, com.google.common.graph.h0
    public boolean allowsSelfLoops() {
        return l().allowsSelfLoops();
    }

    @Override // com.google.common.graph.c
    protected long c() {
        return l().edges().size();
    }

    @Override // com.google.common.graph.u, com.google.common.graph.c, com.google.common.graph.v, com.google.common.graph.h0
    public int degree(Object obj) {
        return l().degree(obj);
    }

    @Override // com.google.common.graph.u, com.google.common.graph.i1
    public Object edgeValueOrDefault(Object obj, Object obj2, Object obj3) {
        return l().edgeValueOrDefault(obj, obj2, obj3);
    }

    @Override // com.google.common.graph.u, com.google.common.graph.c, com.google.common.graph.v, com.google.common.graph.h0
    public boolean hasEdgeConnecting(Object obj, Object obj2) {
        return l().hasEdgeConnecting(obj, obj2);
    }

    @Override // com.google.common.graph.u, com.google.common.graph.c, com.google.common.graph.v, com.google.common.graph.h0
    public int inDegree(Object obj) {
        return l().inDegree(obj);
    }

    @Override // com.google.common.graph.u, com.google.common.graph.c, com.google.common.graph.v, com.google.common.graph.h0
    public ElementOrder<Object> incidentEdgeOrder() {
        return l().incidentEdgeOrder();
    }

    @Override // com.google.common.graph.u, com.google.common.graph.c, com.google.common.graph.v, com.google.common.graph.h0
    public boolean isDirected() {
        return l().isDirected();
    }

    abstract i1 l();

    @Override // com.google.common.graph.u, com.google.common.graph.c, com.google.common.graph.v, com.google.common.graph.h0
    public ElementOrder<Object> nodeOrder() {
        return l().nodeOrder();
    }

    @Override // com.google.common.graph.u, com.google.common.graph.c, com.google.common.graph.v, com.google.common.graph.h0
    public Set<Object> nodes() {
        return l().nodes();
    }

    @Override // com.google.common.graph.u, com.google.common.graph.c, com.google.common.graph.v, com.google.common.graph.h0
    public int outDegree(Object obj) {
        return l().outDegree(obj);
    }

    @Override // com.google.common.graph.u, com.google.common.graph.i1
    public Object edgeValueOrDefault(EndpointPair<Object> endpointPair, Object obj) {
        return l().edgeValueOrDefault(endpointPair, obj);
    }

    @Override // com.google.common.graph.u, com.google.common.graph.c, com.google.common.graph.v, com.google.common.graph.h0
    public boolean hasEdgeConnecting(EndpointPair<Object> endpointPair) {
        return l().hasEdgeConnecting(endpointPair);
    }

    @Override // com.google.common.graph.u, com.google.common.graph.c, com.google.common.graph.v, com.google.common.graph.x0, com.google.common.graph.h0
    public Set<Object> predecessors(Object obj) {
        return l().predecessors(obj);
    }

    @Override // com.google.common.graph.u, com.google.common.graph.c, com.google.common.graph.v, com.google.common.graph.d1, com.google.common.graph.h0
    public Set<Object> successors(Object obj) {
        return l().successors(obj);
    }
}
