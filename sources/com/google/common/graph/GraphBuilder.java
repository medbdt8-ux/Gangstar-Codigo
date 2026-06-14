package com.google.common.graph;

import com.google.common.base.Optional;
import com.google.common.base.Preconditions;
import com.google.common.graph.ElementOrder;
import com.google.common.graph.ImmutableGraph;

/* JADX INFO: loaded from: classes6.dex */
public final class GraphBuilder<N> extends i {
    private GraphBuilder(boolean z10) {
        super(z10);
    }

    private GraphBuilder a() {
        return this;
    }

    public static GraphBuilder<Object> directed() {
        return new GraphBuilder<>(true);
    }

    public static <N> GraphBuilder<N> from(h0 h0Var) {
        return new GraphBuilder(h0Var.isDirected()).allowsSelfLoops(h0Var.allowsSelfLoops()).nodeOrder(h0Var.nodeOrder()).incidentEdgeOrder(h0Var.incidentEdgeOrder());
    }

    public static GraphBuilder<Object> undirected() {
        return new GraphBuilder<>(false);
    }

    public GraphBuilder<N> allowsSelfLoops(boolean z10) {
        this.f27547b = z10;
        return this;
    }

    GraphBuilder b() {
        GraphBuilder graphBuilder = new GraphBuilder(this.f27546a);
        graphBuilder.f27547b = this.f27547b;
        graphBuilder.f27548c = this.f27548c;
        graphBuilder.f27550e = this.f27550e;
        graphBuilder.f27549d = this.f27549d;
        return graphBuilder;
    }

    public <N1 extends N> s0 build() {
        return new y0(this);
    }

    public GraphBuilder<N> expectedNodeCount(int i10) {
        this.f27550e = Optional.of(Integer.valueOf(Graphs.b(i10)));
        return this;
    }

    public <N1 extends N> ImmutableGraph.a immutable() {
        return new ImmutableGraph.a(a());
    }

    public <N1 extends N> GraphBuilder<N1> incidentEdgeOrder(ElementOrder<N1> elementOrder) {
        Preconditions.checkArgument(elementOrder.type() == ElementOrder.Type.UNORDERED || elementOrder.type() == ElementOrder.Type.STABLE, "The given elementOrder (%s) is unsupported. incidentEdgeOrder() only supports ElementOrder.unordered() and ElementOrder.stable().", elementOrder);
        GraphBuilder<N1> graphBuilderA = a();
        graphBuilderA.f27549d = (ElementOrder) Preconditions.checkNotNull(elementOrder);
        return graphBuilderA;
    }

    public <N1 extends N> GraphBuilder<N1> nodeOrder(ElementOrder<N1> elementOrder) {
        GraphBuilder<N1> graphBuilderA = a();
        graphBuilderA.f27548c = (ElementOrder) Preconditions.checkNotNull(elementOrder);
        return graphBuilderA;
    }
}
