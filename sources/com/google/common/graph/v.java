package com.google.common.graph;

import java.util.Set;

/* JADX INFO: loaded from: classes6.dex */
interface v extends d1, x0 {
    Set<Object> adjacentNodes(Object obj);

    boolean allowsSelfLoops();

    int degree(Object obj);

    Set<EndpointPair<Object>> edges();

    boolean hasEdgeConnecting(EndpointPair<Object> endpointPair);

    boolean hasEdgeConnecting(Object obj, Object obj2);

    int inDegree(Object obj);

    ElementOrder<Object> incidentEdgeOrder();

    Set<EndpointPair<Object>> incidentEdges(Object obj);

    boolean isDirected();

    ElementOrder<Object> nodeOrder();

    Set<Object> nodes();

    int outDegree(Object obj);

    @Override // com.google.common.graph.x0, com.google.common.graph.h0
    Set<Object> predecessors(Object obj);

    @Override // com.google.common.graph.d1, com.google.common.graph.h0
    Set<Object> successors(Object obj);
}
