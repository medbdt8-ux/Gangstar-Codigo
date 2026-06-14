package com.google.common.graph;

import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.Maps;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes6.dex */
public final class ImmutableNetwork<N, E> extends b1 {

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final t0 f27474a;

        a(NetworkBuilder networkBuilder) {
            this.f27474a = networkBuilder.build();
        }

        public a addEdge(Object obj, Object obj2, Object obj3) {
            this.f27474a.addEdge(obj, obj2, obj3);
            return this;
        }

        public a addNode(Object obj) {
            this.f27474a.addNode(obj);
            return this;
        }

        public ImmutableNetwork<Object, Object> build() {
            return ImmutableNetwork.copyOf(this.f27474a);
        }

        public a addEdge(EndpointPair<Object> endpointPair, Object obj) {
            this.f27474a.addEdge(endpointPair, obj);
            return this;
        }
    }

    private ImmutableNetwork(v0 v0Var) {
        super(NetworkBuilder.from(v0Var), D(v0Var), C(v0Var));
    }

    private static com.google.common.base.d A(final v0 v0Var, final Object obj) {
        return new com.google.common.base.d() { // from class: com.google.common.graph.l0
            @Override // com.google.common.base.d
            public final Object apply(Object obj2) {
                return ImmutableNetwork.E(v0Var, obj, obj2);
            }
        };
    }

    private static w0 B(v0 v0Var, Object obj) {
        if (!v0Var.isDirected()) {
            Map mapAsMap = Maps.asMap(v0Var.incidentEdges(obj), A(v0Var, obj));
            return v0Var.allowsParallelEdges() ? g1.e(mapAsMap) : h1.b(mapAsMap);
        }
        Map mapAsMap2 = Maps.asMap(v0Var.inEdges(obj), H(v0Var));
        Map mapAsMap3 = Maps.asMap(v0Var.outEdges(obj), I(v0Var));
        int size = v0Var.edgesConnecting(obj, obj).size();
        return v0Var.allowsParallelEdges() ? a0.e(mapAsMap2, mapAsMap3, size) : b0.c(mapAsMap2, mapAsMap3, size);
    }

    private static Map C(v0 v0Var) {
        ImmutableMap.b bVarBuilder = ImmutableMap.builder();
        for (Object obj : v0Var.edges()) {
            bVarBuilder.put(obj, v0Var.incidentNodes(obj).nodeU());
        }
        return bVarBuilder.buildOrThrow();
    }

    private static Map D(v0 v0Var) {
        ImmutableMap.b bVarBuilder = ImmutableMap.builder();
        for (Object obj : v0Var.nodes()) {
            bVarBuilder.put(obj, B(v0Var, obj));
        }
        return bVarBuilder.buildOrThrow();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object E(v0 v0Var, Object obj, Object obj2) {
        return v0Var.incidentNodes(obj2).adjacentNode(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object F(v0 v0Var, Object obj) {
        return v0Var.incidentNodes(obj).source();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object G(v0 v0Var, Object obj) {
        return v0Var.incidentNodes(obj).target();
    }

    private static com.google.common.base.d H(final v0 v0Var) {
        return new com.google.common.base.d() { // from class: com.google.common.graph.k0
            @Override // com.google.common.base.d
            public final Object apply(Object obj) {
                return ImmutableNetwork.F(v0Var, obj);
            }
        };
    }

    private static com.google.common.base.d I(final v0 v0Var) {
        return new com.google.common.base.d() { // from class: com.google.common.graph.m0
            @Override // com.google.common.base.d
            public final Object apply(Object obj) {
                return ImmutableNetwork.G(v0Var, obj);
            }
        };
    }

    public static <N, E> ImmutableNetwork<N, E> copyOf(v0 v0Var) {
        return v0Var instanceof ImmutableNetwork ? (ImmutableNetwork) v0Var : new ImmutableNetwork<>(v0Var);
    }

    @Override // com.google.common.graph.b1, com.google.common.graph.r, com.google.common.graph.v0
    public /* bridge */ /* synthetic */ Set adjacentNodes(Object obj) {
        return super.adjacentNodes(obj);
    }

    @Override // com.google.common.graph.b1, com.google.common.graph.r, com.google.common.graph.v0
    public /* bridge */ /* synthetic */ boolean allowsParallelEdges() {
        return super.allowsParallelEdges();
    }

    @Override // com.google.common.graph.b1, com.google.common.graph.r, com.google.common.graph.v0
    public /* bridge */ /* synthetic */ boolean allowsSelfLoops() {
        return super.allowsSelfLoops();
    }

    @Override // com.google.common.graph.b1, com.google.common.graph.r, com.google.common.graph.v0
    public /* bridge */ /* synthetic */ ElementOrder edgeOrder() {
        return super.edgeOrder();
    }

    @Override // com.google.common.graph.b1, com.google.common.graph.r, com.google.common.graph.v0
    public /* bridge */ /* synthetic */ Set edges() {
        return super.edges();
    }

    @Override // com.google.common.graph.b1, com.google.common.graph.r, com.google.common.graph.v0
    public /* bridge */ /* synthetic */ Set edgesConnecting(Object obj, Object obj2) {
        return super.edgesConnecting(obj, obj2);
    }

    @Override // com.google.common.graph.b1, com.google.common.graph.r, com.google.common.graph.v0
    public /* bridge */ /* synthetic */ Set inEdges(Object obj) {
        return super.inEdges(obj);
    }

    @Override // com.google.common.graph.b1, com.google.common.graph.r, com.google.common.graph.v0
    public /* bridge */ /* synthetic */ Set incidentEdges(Object obj) {
        return super.incidentEdges(obj);
    }

    @Override // com.google.common.graph.b1, com.google.common.graph.r, com.google.common.graph.v0
    public /* bridge */ /* synthetic */ EndpointPair incidentNodes(Object obj) {
        return super.incidentNodes(obj);
    }

    @Override // com.google.common.graph.b1, com.google.common.graph.r, com.google.common.graph.v0
    public /* bridge */ /* synthetic */ boolean isDirected() {
        return super.isDirected();
    }

    @Override // com.google.common.graph.b1, com.google.common.graph.r, com.google.common.graph.v0
    public /* bridge */ /* synthetic */ ElementOrder nodeOrder() {
        return super.nodeOrder();
    }

    @Override // com.google.common.graph.b1, com.google.common.graph.r, com.google.common.graph.v0
    public /* bridge */ /* synthetic */ Set nodes() {
        return super.nodes();
    }

    @Override // com.google.common.graph.b1, com.google.common.graph.r, com.google.common.graph.v0
    public /* bridge */ /* synthetic */ Set outEdges(Object obj) {
        return super.outEdges(obj);
    }

    @Override // com.google.common.graph.b1, com.google.common.graph.r, com.google.common.graph.v0, com.google.common.graph.x0, com.google.common.graph.h0
    public /* bridge */ /* synthetic */ Set predecessors(Object obj) {
        return super.predecessors(obj);
    }

    @Override // com.google.common.graph.b1, com.google.common.graph.r, com.google.common.graph.v0, com.google.common.graph.d1, com.google.common.graph.h0
    public /* bridge */ /* synthetic */ Set successors(Object obj) {
        return super.successors(obj);
    }

    @Override // com.google.common.graph.r, com.google.common.graph.v0
    public ImmutableGraph<N> asGraph() {
        return new ImmutableGraph<>(super.asGraph());
    }

    @Deprecated
    public static <N, E> ImmutableNetwork<N, E> copyOf(ImmutableNetwork<N, E> immutableNetwork) {
        return (ImmutableNetwork) Preconditions.checkNotNull(immutableNetwork);
    }
}
