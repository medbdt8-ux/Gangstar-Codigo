package com.google.common.graph;

import java.util.Set;

/* JADX INFO: loaded from: classes6.dex */
public abstract class h extends c implements h0 {
    @Override // com.google.common.graph.c, com.google.common.graph.v, com.google.common.graph.h0
    public abstract /* synthetic */ Set adjacentNodes(Object obj);

    @Override // com.google.common.graph.c, com.google.common.graph.v, com.google.common.graph.h0
    public abstract /* synthetic */ boolean allowsSelfLoops();

    @Override // com.google.common.graph.c, com.google.common.graph.v, com.google.common.graph.h0
    public /* bridge */ /* synthetic */ int degree(Object obj) {
        return super.degree(obj);
    }

    @Override // com.google.common.graph.c, com.google.common.graph.v
    public /* bridge */ /* synthetic */ Set edges() {
        return super.edges();
    }

    @Override // com.google.common.graph.h0
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof h0)) {
            return false;
        }
        h0 h0Var = (h0) obj;
        return isDirected() == h0Var.isDirected() && nodes().equals(h0Var.nodes()) && edges().equals(h0Var.edges());
    }

    @Override // com.google.common.graph.c, com.google.common.graph.v, com.google.common.graph.h0
    public /* bridge */ /* synthetic */ boolean hasEdgeConnecting(EndpointPair endpointPair) {
        return super.hasEdgeConnecting(endpointPair);
    }

    @Override // com.google.common.graph.h0
    public final int hashCode() {
        return edges().hashCode();
    }

    @Override // com.google.common.graph.c, com.google.common.graph.v, com.google.common.graph.h0
    public /* bridge */ /* synthetic */ int inDegree(Object obj) {
        return super.inDegree(obj);
    }

    @Override // com.google.common.graph.c, com.google.common.graph.v, com.google.common.graph.h0
    public /* bridge */ /* synthetic */ ElementOrder incidentEdgeOrder() {
        return super.incidentEdgeOrder();
    }

    @Override // com.google.common.graph.c, com.google.common.graph.v, com.google.common.graph.h0
    public /* bridge */ /* synthetic */ Set incidentEdges(Object obj) {
        return super.incidentEdges(obj);
    }

    @Override // com.google.common.graph.c, com.google.common.graph.v, com.google.common.graph.h0
    public abstract /* synthetic */ boolean isDirected();

    @Override // com.google.common.graph.c, com.google.common.graph.v, com.google.common.graph.h0
    public abstract /* synthetic */ ElementOrder nodeOrder();

    @Override // com.google.common.graph.c, com.google.common.graph.v, com.google.common.graph.h0
    public abstract /* synthetic */ Set nodes();

    @Override // com.google.common.graph.c, com.google.common.graph.v, com.google.common.graph.h0
    public /* bridge */ /* synthetic */ int outDegree(Object obj) {
        return super.outDegree(obj);
    }

    @Override // com.google.common.graph.c, com.google.common.graph.v, com.google.common.graph.x0, com.google.common.graph.h0
    public /* bridge */ /* synthetic */ Iterable predecessors(Object obj) {
        return super.predecessors(obj);
    }

    @Override // com.google.common.graph.c, com.google.common.graph.v, com.google.common.graph.x0, com.google.common.graph.h0
    public abstract /* synthetic */ Set predecessors(Object obj);

    @Override // com.google.common.graph.c, com.google.common.graph.v, com.google.common.graph.d1, com.google.common.graph.h0
    public /* bridge */ /* synthetic */ Iterable successors(Object obj) {
        return super.successors(obj);
    }

    @Override // com.google.common.graph.c, com.google.common.graph.v, com.google.common.graph.d1, com.google.common.graph.h0
    public abstract /* synthetic */ Set successors(Object obj);

    public String toString() {
        return "isDirected: " + isDirected() + ", allowsSelfLoops: " + allowsSelfLoops() + ", nodes: " + nodes() + ", edges: " + edges();
    }

    @Override // com.google.common.graph.c, com.google.common.graph.v, com.google.common.graph.h0
    public /* bridge */ /* synthetic */ boolean hasEdgeConnecting(Object obj, Object obj2) {
        return super.hasEdgeConnecting(obj, obj2);
    }
}
