package com.google.common.graph;

import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableSet;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes6.dex */
abstract class b1 extends r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f27510a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f27511b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f27512c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ElementOrder f27513d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final ElementOrder f27514e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final p0 f27515f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final p0 f27516g;

    b1(NetworkBuilder networkBuilder) {
        this(networkBuilder, networkBuilder.f27548c.b(((Integer) networkBuilder.f27550e.or(10)).intValue()), networkBuilder.f27480g.b(((Integer) networkBuilder.f27481h.or(20)).intValue()));
    }

    @Override // com.google.common.graph.r, com.google.common.graph.v0
    public Set<Object> adjacentNodes(Object obj) {
        return q(t(obj).adjacentNodes(), obj);
    }

    @Override // com.google.common.graph.r, com.google.common.graph.v0
    public boolean allowsParallelEdges() {
        return this.f27511b;
    }

    @Override // com.google.common.graph.r, com.google.common.graph.v0
    public boolean allowsSelfLoops() {
        return this.f27512c;
    }

    @Override // com.google.common.graph.r, com.google.common.graph.v0
    public ElementOrder<Object> edgeOrder() {
        return this.f27514e;
    }

    @Override // com.google.common.graph.r, com.google.common.graph.v0
    public Set<Object> edges() {
        return this.f27516g.j();
    }

    @Override // com.google.common.graph.r, com.google.common.graph.v0
    public Set<Object> edgesConnecting(Object obj, Object obj2) {
        w0 w0VarT = t(obj);
        if (!this.f27512c && obj == obj2) {
            return ImmutableSet.of();
        }
        Preconditions.checkArgument(w(obj2), "Node %s is not an element of this graph.", obj2);
        return r(w0VarT.edgesConnecting(obj2), obj, obj2);
    }

    @Override // com.google.common.graph.r, com.google.common.graph.v0
    public Set<Object> inEdges(Object obj) {
        return q(t(obj).inEdges(), obj);
    }

    @Override // com.google.common.graph.r, com.google.common.graph.v0
    public Set<Object> incidentEdges(Object obj) {
        return q(t(obj).incidentEdges(), obj);
    }

    @Override // com.google.common.graph.r, com.google.common.graph.v0
    public EndpointPair<Object> incidentNodes(Object obj) {
        Object objU = u(obj);
        w0 w0Var = (w0) this.f27515f.e(objU);
        Objects.requireNonNull(w0Var);
        return EndpointPair.b(this, objU, w0Var.adjacentNode(obj));
    }

    @Override // com.google.common.graph.r, com.google.common.graph.v0
    public boolean isDirected() {
        return this.f27510a;
    }

    @Override // com.google.common.graph.r, com.google.common.graph.v0
    public ElementOrder<Object> nodeOrder() {
        return this.f27513d;
    }

    @Override // com.google.common.graph.r, com.google.common.graph.v0
    public Set<Object> nodes() {
        return this.f27515f.j();
    }

    @Override // com.google.common.graph.r, com.google.common.graph.v0
    public Set<Object> outEdges(Object obj) {
        return q(t(obj).outEdges(), obj);
    }

    final w0 t(Object obj) {
        w0 w0Var = (w0) this.f27515f.e(obj);
        if (w0Var != null) {
            return w0Var;
        }
        Preconditions.checkNotNull(obj);
        throw new IllegalArgumentException(String.format("Node %s is not an element of this graph.", obj));
    }

    final Object u(Object obj) {
        Object objE = this.f27516g.e(obj);
        if (objE != null) {
            return objE;
        }
        Preconditions.checkNotNull(obj);
        throw new IllegalArgumentException(String.format("Edge %s is not an element of this graph.", obj));
    }

    final boolean v(Object obj) {
        return this.f27516g.d(obj);
    }

    final boolean w(Object obj) {
        return this.f27515f.d(obj);
    }

    @Override // com.google.common.graph.r, com.google.common.graph.v0, com.google.common.graph.x0, com.google.common.graph.h0
    public Set<Object> predecessors(Object obj) {
        return q(t(obj).predecessors(), obj);
    }

    @Override // com.google.common.graph.r, com.google.common.graph.v0, com.google.common.graph.d1, com.google.common.graph.h0
    public Set<Object> successors(Object obj) {
        return q(t(obj).successors(), obj);
    }

    b1(NetworkBuilder networkBuilder, Map map, Map map2) {
        p0 p0Var;
        this.f27510a = networkBuilder.f27546a;
        this.f27511b = networkBuilder.f27479f;
        this.f27512c = networkBuilder.f27547b;
        this.f27513d = networkBuilder.f27548c.a();
        this.f27514e = networkBuilder.f27480g.a();
        if (map instanceof TreeMap) {
            p0Var = new q0(map);
        } else {
            p0Var = new p0(map);
        }
        this.f27515f = p0Var;
        this.f27516g = new p0(map2);
    }
}
