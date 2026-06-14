package com.google.common.graph;

import java.util.Set;

/* JADX INFO: loaded from: classes6.dex */
public interface t0 extends v0 {
    boolean addEdge(EndpointPair<Object> endpointPair, Object obj);

    boolean addEdge(Object obj, Object obj2, Object obj3);

    boolean addNode(Object obj);

    @Override // com.google.common.graph.v0
    /* synthetic */ Set adjacentEdges(Object obj);

    @Override // com.google.common.graph.v0
    /* synthetic */ Set adjacentNodes(Object obj);

    @Override // com.google.common.graph.v0
    /* synthetic */ boolean allowsParallelEdges();

    @Override // com.google.common.graph.v0
    /* synthetic */ boolean allowsSelfLoops();

    @Override // com.google.common.graph.v0
    /* synthetic */ h0 asGraph();

    @Override // com.google.common.graph.v0
    /* synthetic */ int degree(Object obj);

    @Override // com.google.common.graph.v0
    /* synthetic */ Object edgeConnectingOrNull(EndpointPair endpointPair);

    @Override // com.google.common.graph.v0
    /* synthetic */ Object edgeConnectingOrNull(Object obj, Object obj2);

    @Override // com.google.common.graph.v0
    /* synthetic */ ElementOrder edgeOrder();

    @Override // com.google.common.graph.v0
    /* synthetic */ Set edges();

    @Override // com.google.common.graph.v0
    /* synthetic */ Set edgesConnecting(EndpointPair endpointPair);

    @Override // com.google.common.graph.v0
    /* synthetic */ Set edgesConnecting(Object obj, Object obj2);

    @Override // com.google.common.graph.v0
    /* synthetic */ boolean hasEdgeConnecting(EndpointPair endpointPair);

    @Override // com.google.common.graph.v0
    /* synthetic */ boolean hasEdgeConnecting(Object obj, Object obj2);

    @Override // com.google.common.graph.v0
    /* synthetic */ int inDegree(Object obj);

    @Override // com.google.common.graph.v0
    /* synthetic */ Set inEdges(Object obj);

    @Override // com.google.common.graph.v0
    /* synthetic */ Set incidentEdges(Object obj);

    @Override // com.google.common.graph.v0
    /* synthetic */ EndpointPair incidentNodes(Object obj);

    @Override // com.google.common.graph.v0
    /* synthetic */ boolean isDirected();

    @Override // com.google.common.graph.v0
    /* synthetic */ ElementOrder nodeOrder();

    @Override // com.google.common.graph.v0
    /* synthetic */ Set nodes();

    @Override // com.google.common.graph.v0
    /* synthetic */ int outDegree(Object obj);

    @Override // com.google.common.graph.v0
    /* synthetic */ Set outEdges(Object obj);

    @Override // com.google.common.graph.v0, com.google.common.graph.x0, com.google.common.graph.h0
    /* bridge */ /* synthetic */ default Iterable predecessors(Object obj) {
        return super.predecessors(obj);
    }

    @Override // com.google.common.graph.v0, com.google.common.graph.x0, com.google.common.graph.h0
    /* synthetic */ Set predecessors(Object obj);

    boolean removeEdge(Object obj);

    boolean removeNode(Object obj);

    @Override // com.google.common.graph.v0, com.google.common.graph.d1, com.google.common.graph.h0
    /* bridge */ /* synthetic */ default Iterable successors(Object obj) {
        return super.successors(obj);
    }

    @Override // com.google.common.graph.v0, com.google.common.graph.d1, com.google.common.graph.h0
    /* synthetic */ Set successors(Object obj);
}
