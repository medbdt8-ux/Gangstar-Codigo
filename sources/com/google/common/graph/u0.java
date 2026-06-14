package com.google.common.graph;

import java.util.Set;

/* JADX INFO: loaded from: classes6.dex */
public interface u0 extends i1 {
    boolean addNode(Object obj);

    @Override // com.google.common.graph.i1, com.google.common.graph.v, com.google.common.graph.h0
    /* synthetic */ Set adjacentNodes(Object obj);

    @Override // com.google.common.graph.i1, com.google.common.graph.v, com.google.common.graph.h0
    /* synthetic */ boolean allowsSelfLoops();

    @Override // com.google.common.graph.i1
    /* synthetic */ h0 asGraph();

    @Override // com.google.common.graph.i1, com.google.common.graph.v, com.google.common.graph.h0
    /* synthetic */ int degree(Object obj);

    @Override // com.google.common.graph.i1
    /* synthetic */ Object edgeValueOrDefault(EndpointPair endpointPair, Object obj);

    @Override // com.google.common.graph.i1
    /* synthetic */ Object edgeValueOrDefault(Object obj, Object obj2, Object obj3);

    @Override // com.google.common.graph.i1, com.google.common.graph.v
    /* synthetic */ Set edges();

    @Override // com.google.common.graph.i1, com.google.common.graph.v, com.google.common.graph.h0
    /* synthetic */ boolean hasEdgeConnecting(EndpointPair endpointPair);

    @Override // com.google.common.graph.i1, com.google.common.graph.v, com.google.common.graph.h0
    /* synthetic */ boolean hasEdgeConnecting(Object obj, Object obj2);

    @Override // com.google.common.graph.i1, com.google.common.graph.v, com.google.common.graph.h0
    /* synthetic */ int inDegree(Object obj);

    @Override // com.google.common.graph.i1, com.google.common.graph.v, com.google.common.graph.h0
    /* synthetic */ ElementOrder incidentEdgeOrder();

    @Override // com.google.common.graph.i1, com.google.common.graph.v, com.google.common.graph.h0
    /* synthetic */ Set incidentEdges(Object obj);

    @Override // com.google.common.graph.i1, com.google.common.graph.v, com.google.common.graph.h0
    /* synthetic */ boolean isDirected();

    @Override // com.google.common.graph.i1, com.google.common.graph.v, com.google.common.graph.h0
    /* synthetic */ ElementOrder nodeOrder();

    @Override // com.google.common.graph.i1, com.google.common.graph.v, com.google.common.graph.h0
    /* synthetic */ Set nodes();

    @Override // com.google.common.graph.i1, com.google.common.graph.v, com.google.common.graph.h0
    /* synthetic */ int outDegree(Object obj);

    @Override // com.google.common.graph.i1, com.google.common.graph.v, com.google.common.graph.x0, com.google.common.graph.h0
    /* bridge */ /* synthetic */ default Iterable predecessors(Object obj) {
        return super.predecessors(obj);
    }

    @Override // com.google.common.graph.i1, com.google.common.graph.v, com.google.common.graph.x0, com.google.common.graph.h0
    /* synthetic */ Set predecessors(Object obj);

    Object putEdgeValue(EndpointPair<Object> endpointPair, Object obj);

    Object putEdgeValue(Object obj, Object obj2, Object obj3);

    Object removeEdge(EndpointPair<Object> endpointPair);

    Object removeEdge(Object obj, Object obj2);

    boolean removeNode(Object obj);

    @Override // com.google.common.graph.i1, com.google.common.graph.v, com.google.common.graph.d1, com.google.common.graph.h0
    /* bridge */ /* synthetic */ default Iterable successors(Object obj) {
        return super.successors(obj);
    }

    @Override // com.google.common.graph.i1, com.google.common.graph.v, com.google.common.graph.d1, com.google.common.graph.h0
    /* synthetic */ Set successors(Object obj);
}
