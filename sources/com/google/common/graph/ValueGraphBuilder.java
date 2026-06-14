package com.google.common.graph;

import com.google.common.base.Optional;
import com.google.common.base.Preconditions;
import com.google.common.graph.ElementOrder;
import com.google.common.graph.ImmutableValueGraph;

/* JADX INFO: loaded from: classes6.dex */
public final class ValueGraphBuilder<N, V> extends i {
    private ValueGraphBuilder(boolean z10) {
        super(z10);
    }

    private ValueGraphBuilder a() {
        return this;
    }

    public static ValueGraphBuilder<Object, Object> directed() {
        return new ValueGraphBuilder<>(true);
    }

    public static <N, V> ValueGraphBuilder<N, V> from(i1 i1Var) {
        return new ValueGraphBuilder(i1Var.isDirected()).allowsSelfLoops(i1Var.allowsSelfLoops()).nodeOrder(i1Var.nodeOrder()).incidentEdgeOrder(i1Var.incidentEdgeOrder());
    }

    public static ValueGraphBuilder<Object, Object> undirected() {
        return new ValueGraphBuilder<>(false);
    }

    public ValueGraphBuilder<N, V> allowsSelfLoops(boolean z10) {
        this.f27547b = z10;
        return this;
    }

    ValueGraphBuilder b() {
        ValueGraphBuilder valueGraphBuilder = new ValueGraphBuilder(this.f27546a);
        valueGraphBuilder.f27547b = this.f27547b;
        valueGraphBuilder.f27548c = this.f27548c;
        valueGraphBuilder.f27550e = this.f27550e;
        valueGraphBuilder.f27549d = this.f27549d;
        return valueGraphBuilder;
    }

    public <N1 extends N, V1 extends V> u0 build() {
        return new a1(this);
    }

    public ValueGraphBuilder<N, V> expectedNodeCount(int i10) {
        this.f27550e = Optional.of(Integer.valueOf(Graphs.b(i10)));
        return this;
    }

    public <N1 extends N, V1 extends V> ImmutableValueGraph.a immutable() {
        return new ImmutableValueGraph.a(a());
    }

    public <N1 extends N> ValueGraphBuilder<N1, V> incidentEdgeOrder(ElementOrder<N1> elementOrder) {
        Preconditions.checkArgument(elementOrder.type() == ElementOrder.Type.UNORDERED || elementOrder.type() == ElementOrder.Type.STABLE, "The given elementOrder (%s) is unsupported. incidentEdgeOrder() only supports ElementOrder.unordered() and ElementOrder.stable().", elementOrder);
        ValueGraphBuilder<N1, V> valueGraphBuilderA = a();
        valueGraphBuilderA.f27549d = (ElementOrder) Preconditions.checkNotNull(elementOrder);
        return valueGraphBuilderA;
    }

    public <N1 extends N> ValueGraphBuilder<N1, V> nodeOrder(ElementOrder<N1> elementOrder) {
        ValueGraphBuilder<N1, V> valueGraphBuilderA = a();
        valueGraphBuilderA.f27548c = (ElementOrder) Preconditions.checkNotNull(elementOrder);
        return valueGraphBuilderA;
    }
}
