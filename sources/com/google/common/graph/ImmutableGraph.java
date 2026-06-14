package com.google.common.graph;

import com.google.common.base.Functions;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.Maps;
import java.util.Set;

/* JADX INFO: loaded from: classes6.dex */
public class ImmutableGraph<N> extends e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final v f27472a;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final s0 f27473a;

        a(GraphBuilder graphBuilder) {
            this.f27473a = graphBuilder.b().incidentEdgeOrder(ElementOrder.stable()).build();
        }

        public a addNode(Object obj) {
            this.f27473a.addNode(obj);
            return this;
        }

        public ImmutableGraph<Object> build() {
            return ImmutableGraph.copyOf(this.f27473a);
        }

        public a putEdge(Object obj, Object obj2) {
            this.f27473a.putEdge(obj, obj2);
            return this;
        }

        public a putEdge(EndpointPair<Object> endpointPair) {
            this.f27473a.putEdge(endpointPair);
            return this;
        }
    }

    ImmutableGraph(v vVar) {
        this.f27472a = vVar;
    }

    public static <N> ImmutableGraph<N> copyOf(h0 h0Var) {
        return h0Var instanceof ImmutableGraph ? (ImmutableGraph) h0Var : new ImmutableGraph<>(new c1(GraphBuilder.from(h0Var), k(h0Var), h0Var.edges().size()));
    }

    private static i0 j(h0 h0Var, Object obj) {
        com.google.common.base.d dVarConstant = Functions.constant(GraphConstants$Presence.EDGE_EXISTS);
        return h0Var.isDirected() ? z.p(obj, h0Var.incidentEdges(obj), dVarConstant) : f1.d(Maps.asMap(h0Var.adjacentNodes(obj), dVarConstant));
    }

    private static ImmutableMap k(h0 h0Var) {
        ImmutableMap.b bVarBuilder = ImmutableMap.builder();
        for (Object obj : h0Var.nodes()) {
            bVarBuilder.put(obj, j(h0Var, obj));
        }
        return bVarBuilder.buildOrThrow();
    }

    @Override // com.google.common.graph.e0, com.google.common.graph.h, com.google.common.graph.c, com.google.common.graph.v, com.google.common.graph.h0
    public /* bridge */ /* synthetic */ Set adjacentNodes(Object obj) {
        return super.adjacentNodes(obj);
    }

    @Override // com.google.common.graph.e0, com.google.common.graph.h, com.google.common.graph.c, com.google.common.graph.v, com.google.common.graph.h0
    public /* bridge */ /* synthetic */ boolean allowsSelfLoops() {
        return super.allowsSelfLoops();
    }

    @Override // com.google.common.graph.e0, com.google.common.graph.h, com.google.common.graph.c, com.google.common.graph.v, com.google.common.graph.h0
    public /* bridge */ /* synthetic */ int degree(Object obj) {
        return super.degree(obj);
    }

    @Override // com.google.common.graph.e0, com.google.common.graph.h, com.google.common.graph.c, com.google.common.graph.v, com.google.common.graph.h0
    public /* bridge */ /* synthetic */ boolean hasEdgeConnecting(EndpointPair endpointPair) {
        return super.hasEdgeConnecting(endpointPair);
    }

    @Override // com.google.common.graph.e0
    v i() {
        return this.f27472a;
    }

    @Override // com.google.common.graph.e0, com.google.common.graph.h, com.google.common.graph.c, com.google.common.graph.v, com.google.common.graph.h0
    public /* bridge */ /* synthetic */ int inDegree(Object obj) {
        return super.inDegree(obj);
    }

    @Override // com.google.common.graph.e0, com.google.common.graph.h, com.google.common.graph.c, com.google.common.graph.v, com.google.common.graph.h0
    public ElementOrder<N> incidentEdgeOrder() {
        return ElementOrder.stable();
    }

    @Override // com.google.common.graph.e0, com.google.common.graph.h, com.google.common.graph.c, com.google.common.graph.v, com.google.common.graph.h0
    public /* bridge */ /* synthetic */ Set incidentEdges(Object obj) {
        return super.incidentEdges(obj);
    }

    @Override // com.google.common.graph.e0, com.google.common.graph.h, com.google.common.graph.c, com.google.common.graph.v, com.google.common.graph.h0
    public /* bridge */ /* synthetic */ boolean isDirected() {
        return super.isDirected();
    }

    @Override // com.google.common.graph.e0, com.google.common.graph.h, com.google.common.graph.c, com.google.common.graph.v, com.google.common.graph.h0
    public /* bridge */ /* synthetic */ ElementOrder nodeOrder() {
        return super.nodeOrder();
    }

    @Override // com.google.common.graph.e0, com.google.common.graph.h, com.google.common.graph.c, com.google.common.graph.v, com.google.common.graph.h0
    public /* bridge */ /* synthetic */ Set nodes() {
        return super.nodes();
    }

    @Override // com.google.common.graph.e0, com.google.common.graph.h, com.google.common.graph.c, com.google.common.graph.v, com.google.common.graph.h0
    public /* bridge */ /* synthetic */ int outDegree(Object obj) {
        return super.outDegree(obj);
    }

    @Override // com.google.common.graph.e0, com.google.common.graph.h, com.google.common.graph.c, com.google.common.graph.v, com.google.common.graph.x0, com.google.common.graph.h0
    public /* bridge */ /* synthetic */ Set predecessors(Object obj) {
        return super.predecessors(obj);
    }

    @Override // com.google.common.graph.e0, com.google.common.graph.h, com.google.common.graph.c, com.google.common.graph.v, com.google.common.graph.d1, com.google.common.graph.h0
    public /* bridge */ /* synthetic */ Set successors(Object obj) {
        return super.successors(obj);
    }

    @Override // com.google.common.graph.e0, com.google.common.graph.h, com.google.common.graph.c, com.google.common.graph.v, com.google.common.graph.h0
    public /* bridge */ /* synthetic */ boolean hasEdgeConnecting(Object obj, Object obj2) {
        return super.hasEdgeConnecting(obj, obj2);
    }

    @Deprecated
    public static <N> ImmutableGraph<N> copyOf(ImmutableGraph<N> immutableGraph) {
        return (ImmutableGraph) Preconditions.checkNotNull(immutableGraph);
    }
}
