package com.google.common.graph;

import java.util.Set;

/* JADX INFO: loaded from: classes6.dex */
public interface h0 extends v {
    Set<Object> adjacentNodes(Object obj);

    boolean allowsSelfLoops();

    int degree(Object obj);

    @Override // com.google.common.graph.v
    Set<EndpointPair<Object>> edges();

    boolean equals(Object obj);

    boolean hasEdgeConnecting(EndpointPair<Object> endpointPair);

    boolean hasEdgeConnecting(Object obj, Object obj2);

    int hashCode();

    int inDegree(Object obj);

    ElementOrder<Object> incidentEdgeOrder();

    Set<EndpointPair<Object>> incidentEdges(Object obj);

    boolean isDirected();

    ElementOrder<Object> nodeOrder();

    Set<Object> nodes();

    int outDegree(Object obj);

    @Override // 
    Set<Object> predecessors(Object obj);

    @Override // 
    Set<Object> successors(Object obj);
}
