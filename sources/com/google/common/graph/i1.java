package com.google.common.graph;

import java.util.Set;

/* JADX INFO: loaded from: classes6.dex */
public interface i1 extends v {
    @Override // com.google.common.graph.v, com.google.common.graph.h0
    Set<Object> adjacentNodes(Object obj);

    @Override // com.google.common.graph.v, com.google.common.graph.h0
    boolean allowsSelfLoops();

    h0 asGraph();

    @Override // com.google.common.graph.v, com.google.common.graph.h0
    int degree(Object obj);

    Object edgeValueOrDefault(EndpointPair<Object> endpointPair, Object obj);

    Object edgeValueOrDefault(Object obj, Object obj2, Object obj3);

    @Override // com.google.common.graph.v
    Set<EndpointPair<Object>> edges();

    boolean equals(Object obj);

    @Override // com.google.common.graph.v, com.google.common.graph.h0
    boolean hasEdgeConnecting(EndpointPair<Object> endpointPair);

    @Override // com.google.common.graph.v, com.google.common.graph.h0
    boolean hasEdgeConnecting(Object obj, Object obj2);

    int hashCode();

    @Override // com.google.common.graph.v, com.google.common.graph.h0
    int inDegree(Object obj);

    @Override // com.google.common.graph.v, com.google.common.graph.h0
    ElementOrder<Object> incidentEdgeOrder();

    @Override // com.google.common.graph.v, com.google.common.graph.h0
    Set<EndpointPair<Object>> incidentEdges(Object obj);

    @Override // com.google.common.graph.v, com.google.common.graph.h0
    boolean isDirected();

    @Override // com.google.common.graph.v, com.google.common.graph.h0
    ElementOrder<Object> nodeOrder();

    @Override // com.google.common.graph.v, com.google.common.graph.h0
    Set<Object> nodes();

    @Override // com.google.common.graph.v, com.google.common.graph.h0
    int outDegree(Object obj);

    @Override // com.google.common.graph.v, com.google.common.graph.x0, com.google.common.graph.h0
    Set<Object> predecessors(Object obj);

    @Override // com.google.common.graph.v, com.google.common.graph.d1, com.google.common.graph.h0
    Set<Object> successors(Object obj);
}
