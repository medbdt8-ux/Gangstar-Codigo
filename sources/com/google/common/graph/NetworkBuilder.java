package com.google.common.graph;

import com.google.common.base.Optional;
import com.google.common.base.Preconditions;
import com.google.common.graph.ImmutableNetwork;

/* JADX INFO: loaded from: classes6.dex */
public final class NetworkBuilder<N, E> extends i {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    boolean f27479f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    ElementOrder f27480g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    Optional f27481h;

    private NetworkBuilder(boolean z10) {
        super(z10);
        this.f27479f = false;
        this.f27480g = ElementOrder.insertion();
        this.f27481h = Optional.absent();
    }

    private NetworkBuilder a() {
        return this;
    }

    public static NetworkBuilder<Object, Object> directed() {
        return new NetworkBuilder<>(true);
    }

    public static <N, E> NetworkBuilder<N, E> from(v0 v0Var) {
        return new NetworkBuilder(v0Var.isDirected()).allowsParallelEdges(v0Var.allowsParallelEdges()).allowsSelfLoops(v0Var.allowsSelfLoops()).nodeOrder(v0Var.nodeOrder()).edgeOrder(v0Var.edgeOrder());
    }

    public static NetworkBuilder<Object, Object> undirected() {
        return new NetworkBuilder<>(false);
    }

    public NetworkBuilder<N, E> allowsParallelEdges(boolean z10) {
        this.f27479f = z10;
        return this;
    }

    public NetworkBuilder<N, E> allowsSelfLoops(boolean z10) {
        this.f27547b = z10;
        return this;
    }

    public <N1 extends N, E1 extends E> t0 build() {
        return new z0(this);
    }

    public <E1 extends E> NetworkBuilder<N, E1> edgeOrder(ElementOrder<E1> elementOrder) {
        NetworkBuilder<N, E1> networkBuilderA = a();
        networkBuilderA.f27480g = (ElementOrder) Preconditions.checkNotNull(elementOrder);
        return networkBuilderA;
    }

    public NetworkBuilder<N, E> expectedEdgeCount(int i10) {
        this.f27481h = Optional.of(Integer.valueOf(Graphs.b(i10)));
        return this;
    }

    public NetworkBuilder<N, E> expectedNodeCount(int i10) {
        this.f27550e = Optional.of(Integer.valueOf(Graphs.b(i10)));
        return this;
    }

    public <N1 extends N, E1 extends E> ImmutableNetwork.a immutable() {
        return new ImmutableNetwork.a(a());
    }

    public <N1 extends N> NetworkBuilder<N1, E> nodeOrder(ElementOrder<N1> elementOrder) {
        NetworkBuilder<N1, E> networkBuilderA = a();
        networkBuilderA.f27548c = (ElementOrder) Preconditions.checkNotNull(elementOrder);
        return networkBuilderA;
    }
}
