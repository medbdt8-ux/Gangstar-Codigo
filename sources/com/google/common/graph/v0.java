package com.google.common.graph;

import java.util.Set;

/* JADX INFO: loaded from: classes6.dex */
public interface v0 extends d1, x0 {
    Set<Object> adjacentEdges(Object obj);

    Set<Object> adjacentNodes(Object obj);

    boolean allowsParallelEdges();

    boolean allowsSelfLoops();

    h0 asGraph();

    int degree(Object obj);

    Object edgeConnectingOrNull(EndpointPair<Object> endpointPair);

    Object edgeConnectingOrNull(Object obj, Object obj2);

    ElementOrder<Object> edgeOrder();

    Set<Object> edges();

    Set<Object> edgesConnecting(EndpointPair<Object> endpointPair);

    Set<Object> edgesConnecting(Object obj, Object obj2);

    boolean equals(Object obj);

    boolean hasEdgeConnecting(EndpointPair<Object> endpointPair);

    boolean hasEdgeConnecting(Object obj, Object obj2);

    int hashCode();

    int inDegree(Object obj);

    Set<Object> inEdges(Object obj);

    Set<Object> incidentEdges(Object obj);

    EndpointPair<Object> incidentNodes(Object obj);

    boolean isDirected();

    ElementOrder<Object> nodeOrder();

    Set<Object> nodes();

    int outDegree(Object obj);

    Set<Object> outEdges(Object obj);

    @Override // com.google.common.graph.x0, com.google.common.graph.h0
    Set<Object> predecessors(Object obj);

    @Override // com.google.common.graph.d1, com.google.common.graph.h0
    Set<Object> successors(Object obj);
}
