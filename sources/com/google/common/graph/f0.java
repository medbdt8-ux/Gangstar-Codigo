package com.google.common.graph;

import java.util.Set;

/* JADX INFO: loaded from: classes6.dex */
abstract class f0 extends r {
    f0() {
    }

    @Override // com.google.common.graph.r, com.google.common.graph.v0
    public Set<Object> adjacentEdges(Object obj) {
        return t().adjacentEdges(obj);
    }

    @Override // com.google.common.graph.r, com.google.common.graph.v0
    public Set<Object> adjacentNodes(Object obj) {
        return t().adjacentNodes(obj);
    }

    @Override // com.google.common.graph.r, com.google.common.graph.v0
    public boolean allowsParallelEdges() {
        return t().allowsParallelEdges();
    }

    @Override // com.google.common.graph.r, com.google.common.graph.v0
    public boolean allowsSelfLoops() {
        return t().allowsSelfLoops();
    }

    @Override // com.google.common.graph.r, com.google.common.graph.v0
    public int degree(Object obj) {
        return t().degree(obj);
    }

    @Override // com.google.common.graph.r, com.google.common.graph.v0
    public Object edgeConnectingOrNull(Object obj, Object obj2) {
        return t().edgeConnectingOrNull(obj, obj2);
    }

    @Override // com.google.common.graph.r, com.google.common.graph.v0
    public ElementOrder<Object> edgeOrder() {
        return t().edgeOrder();
    }

    @Override // com.google.common.graph.r, com.google.common.graph.v0
    public Set<Object> edges() {
        return t().edges();
    }

    @Override // com.google.common.graph.r, com.google.common.graph.v0
    public Set<Object> edgesConnecting(Object obj, Object obj2) {
        return t().edgesConnecting(obj, obj2);
    }

    @Override // com.google.common.graph.r, com.google.common.graph.v0
    public boolean hasEdgeConnecting(Object obj, Object obj2) {
        return t().hasEdgeConnecting(obj, obj2);
    }

    @Override // com.google.common.graph.r, com.google.common.graph.v0
    public int inDegree(Object obj) {
        return t().inDegree(obj);
    }

    @Override // com.google.common.graph.r, com.google.common.graph.v0
    public Set<Object> inEdges(Object obj) {
        return t().inEdges(obj);
    }

    @Override // com.google.common.graph.r, com.google.common.graph.v0
    public Set<Object> incidentEdges(Object obj) {
        return t().incidentEdges(obj);
    }

    @Override // com.google.common.graph.r, com.google.common.graph.v0
    public EndpointPair<Object> incidentNodes(Object obj) {
        return t().incidentNodes(obj);
    }

    @Override // com.google.common.graph.r, com.google.common.graph.v0
    public boolean isDirected() {
        return t().isDirected();
    }

    @Override // com.google.common.graph.r, com.google.common.graph.v0
    public ElementOrder<Object> nodeOrder() {
        return t().nodeOrder();
    }

    @Override // com.google.common.graph.r, com.google.common.graph.v0
    public Set<Object> nodes() {
        return t().nodes();
    }

    @Override // com.google.common.graph.r, com.google.common.graph.v0
    public int outDegree(Object obj) {
        return t().outDegree(obj);
    }

    @Override // com.google.common.graph.r, com.google.common.graph.v0
    public Set<Object> outEdges(Object obj) {
        return t().outEdges(obj);
    }

    abstract v0 t();

    @Override // com.google.common.graph.r, com.google.common.graph.v0
    public Object edgeConnectingOrNull(EndpointPair<Object> endpointPair) {
        return t().edgeConnectingOrNull(endpointPair);
    }

    @Override // com.google.common.graph.r, com.google.common.graph.v0
    public Set<Object> edgesConnecting(EndpointPair<Object> endpointPair) {
        return t().edgesConnecting(endpointPair);
    }

    @Override // com.google.common.graph.r, com.google.common.graph.v0
    public boolean hasEdgeConnecting(EndpointPair<Object> endpointPair) {
        return t().hasEdgeConnecting(endpointPair);
    }

    @Override // com.google.common.graph.r, com.google.common.graph.v0, com.google.common.graph.x0, com.google.common.graph.h0
    public Set<Object> predecessors(Object obj) {
        return t().predecessors(obj);
    }

    @Override // com.google.common.graph.r, com.google.common.graph.v0, com.google.common.graph.d1, com.google.common.graph.h0
    public Set<Object> successors(Object obj) {
        return t().successors(obj);
    }
}
