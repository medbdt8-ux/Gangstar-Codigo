package com.google.common.graph;

/* JADX INFO: loaded from: classes6.dex */
final class y0 extends e0 implements s0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final u0 f27597a;

    y0(i iVar) {
        this.f27597a = new a1(iVar);
    }

    @Override // com.google.common.graph.s0
    public boolean addNode(Object obj) {
        return this.f27597a.addNode(obj);
    }

    @Override // com.google.common.graph.e0
    v i() {
        return this.f27597a;
    }

    @Override // com.google.common.graph.s0
    public boolean putEdge(Object obj, Object obj2) {
        return this.f27597a.putEdgeValue(obj, obj2, GraphConstants$Presence.EDGE_EXISTS) == null;
    }

    @Override // com.google.common.graph.s0
    public boolean removeEdge(Object obj, Object obj2) {
        return this.f27597a.removeEdge(obj, obj2) != null;
    }

    @Override // com.google.common.graph.s0
    public boolean removeNode(Object obj) {
        return this.f27597a.removeNode(obj);
    }

    @Override // com.google.common.graph.s0
    public boolean putEdge(EndpointPair<Object> endpointPair) {
        h(endpointPair);
        return putEdge(endpointPair.nodeU(), endpointPair.nodeV());
    }

    @Override // com.google.common.graph.s0
    public boolean removeEdge(EndpointPair<Object> endpointPair) {
        h(endpointPair);
        return removeEdge(endpointPair.nodeU(), endpointPair.nodeV());
    }
}
