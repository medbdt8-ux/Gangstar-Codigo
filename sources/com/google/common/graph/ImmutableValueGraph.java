package com.google.common.graph;

import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.Maps;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes6.dex */
public final class ImmutableValueGraph<N, V> extends c1 {

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final u0 f27475a;

        a(ValueGraphBuilder valueGraphBuilder) {
            this.f27475a = valueGraphBuilder.b().incidentEdgeOrder(ElementOrder.stable()).build();
        }

        public a addNode(Object obj) {
            this.f27475a.addNode(obj);
            return this;
        }

        public ImmutableValueGraph<Object, Object> build() {
            return ImmutableValueGraph.copyOf(this.f27475a);
        }

        public a putEdgeValue(Object obj, Object obj2, Object obj3) {
            this.f27475a.putEdgeValue(obj, obj2, obj3);
            return this;
        }

        public a putEdgeValue(EndpointPair<Object> endpointPair, Object obj) {
            this.f27475a.putEdgeValue(endpointPair, obj);
            return this;
        }
    }

    private ImmutableValueGraph(i1 i1Var) {
        super(ValueGraphBuilder.from(i1Var), r(i1Var), i1Var.edges().size());
    }

    public static <N, V> ImmutableValueGraph<N, V> copyOf(i1 i1Var) {
        return i1Var instanceof ImmutableValueGraph ? (ImmutableValueGraph) i1Var : new ImmutableValueGraph<>(i1Var);
    }

    private static i0 q(final i1 i1Var, final Object obj) {
        com.google.common.base.d dVar = new com.google.common.base.d() { // from class: com.google.common.graph.n0
            @Override // com.google.common.base.d
            public final Object apply(Object obj2) {
                return ImmutableValueGraph.s(i1Var, obj, obj2);
            }
        };
        return i1Var.isDirected() ? z.p(obj, i1Var.incidentEdges(obj), dVar) : f1.d(Maps.asMap(i1Var.adjacentNodes(obj), dVar));
    }

    private static ImmutableMap r(i1 i1Var) {
        ImmutableMap.b bVarBuilder = ImmutableMap.builder();
        for (Object obj : i1Var.nodes()) {
            bVarBuilder.put(obj, q(i1Var, obj));
        }
        return bVarBuilder.buildOrThrow();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object s(i1 i1Var, Object obj, Object obj2) {
        Object objEdgeValueOrDefault = i1Var.edgeValueOrDefault(obj, obj2, null);
        Objects.requireNonNull(objEdgeValueOrDefault);
        return objEdgeValueOrDefault;
    }

    @Override // com.google.common.graph.c1, com.google.common.graph.u, com.google.common.graph.c, com.google.common.graph.v, com.google.common.graph.h0
    public /* bridge */ /* synthetic */ Set adjacentNodes(Object obj) {
        return super.adjacentNodes(obj);
    }

    @Override // com.google.common.graph.c1, com.google.common.graph.u, com.google.common.graph.c, com.google.common.graph.v, com.google.common.graph.h0
    public /* bridge */ /* synthetic */ boolean allowsSelfLoops() {
        return super.allowsSelfLoops();
    }

    @Override // com.google.common.graph.c1, com.google.common.graph.u, com.google.common.graph.i1
    public /* bridge */ /* synthetic */ Object edgeValueOrDefault(EndpointPair endpointPair, Object obj) {
        return super.edgeValueOrDefault(endpointPair, obj);
    }

    @Override // com.google.common.graph.c1, com.google.common.graph.u, com.google.common.graph.c, com.google.common.graph.v, com.google.common.graph.h0
    public /* bridge */ /* synthetic */ boolean hasEdgeConnecting(EndpointPair endpointPair) {
        return super.hasEdgeConnecting(endpointPair);
    }

    @Override // com.google.common.graph.u, com.google.common.graph.c, com.google.common.graph.v, com.google.common.graph.h0
    public ElementOrder<N> incidentEdgeOrder() {
        return ElementOrder.stable();
    }

    @Override // com.google.common.graph.c1, com.google.common.graph.u, com.google.common.graph.c, com.google.common.graph.v, com.google.common.graph.h0
    public /* bridge */ /* synthetic */ Set incidentEdges(Object obj) {
        return super.incidentEdges(obj);
    }

    @Override // com.google.common.graph.c1, com.google.common.graph.u, com.google.common.graph.c, com.google.common.graph.v, com.google.common.graph.h0
    public /* bridge */ /* synthetic */ boolean isDirected() {
        return super.isDirected();
    }

    @Override // com.google.common.graph.c1, com.google.common.graph.u, com.google.common.graph.c, com.google.common.graph.v, com.google.common.graph.h0
    public /* bridge */ /* synthetic */ ElementOrder nodeOrder() {
        return super.nodeOrder();
    }

    @Override // com.google.common.graph.c1, com.google.common.graph.u, com.google.common.graph.c, com.google.common.graph.v, com.google.common.graph.h0
    public /* bridge */ /* synthetic */ Set nodes() {
        return super.nodes();
    }

    @Override // com.google.common.graph.c1, com.google.common.graph.u, com.google.common.graph.c, com.google.common.graph.v, com.google.common.graph.x0, com.google.common.graph.h0
    public /* bridge */ /* synthetic */ Set predecessors(Object obj) {
        return super.predecessors(obj);
    }

    @Override // com.google.common.graph.c1, com.google.common.graph.u, com.google.common.graph.c, com.google.common.graph.v, com.google.common.graph.d1, com.google.common.graph.h0
    public /* bridge */ /* synthetic */ Set successors(Object obj) {
        return super.successors(obj);
    }

    @Override // com.google.common.graph.u, com.google.common.graph.i1
    public ImmutableGraph<N> asGraph() {
        return new ImmutableGraph<>(this);
    }

    @Override // com.google.common.graph.c1, com.google.common.graph.u, com.google.common.graph.i1
    public /* bridge */ /* synthetic */ Object edgeValueOrDefault(Object obj, Object obj2, Object obj3) {
        return super.edgeValueOrDefault(obj, obj2, obj3);
    }

    @Override // com.google.common.graph.c1, com.google.common.graph.u, com.google.common.graph.c, com.google.common.graph.v, com.google.common.graph.h0
    public /* bridge */ /* synthetic */ boolean hasEdgeConnecting(Object obj, Object obj2) {
        return super.hasEdgeConnecting(obj, obj2);
    }

    @Deprecated
    public static <N, V> ImmutableValueGraph<N, V> copyOf(ImmutableValueGraph<N, V> immutableValueGraph) {
        return (ImmutableValueGraph) Preconditions.checkNotNull(immutableValueGraph);
    }
}
