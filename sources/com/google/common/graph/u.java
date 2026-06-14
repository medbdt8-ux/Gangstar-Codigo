package com.google.common.graph;

import com.google.common.collect.Maps;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes6.dex */
public abstract class u extends c implements i1 {

    class a extends h {
        a() {
        }

        @Override // com.google.common.graph.h, com.google.common.graph.c, com.google.common.graph.v, com.google.common.graph.h0
        public Set<Object> adjacentNodes(Object obj) {
            return u.this.adjacentNodes(obj);
        }

        @Override // com.google.common.graph.h, com.google.common.graph.c, com.google.common.graph.v, com.google.common.graph.h0
        public boolean allowsSelfLoops() {
            return u.this.allowsSelfLoops();
        }

        @Override // com.google.common.graph.h, com.google.common.graph.c, com.google.common.graph.v, com.google.common.graph.h0
        public int degree(Object obj) {
            return u.this.degree(obj);
        }

        @Override // com.google.common.graph.h, com.google.common.graph.c, com.google.common.graph.v
        public Set<EndpointPair<Object>> edges() {
            return u.this.edges();
        }

        @Override // com.google.common.graph.h, com.google.common.graph.c, com.google.common.graph.v, com.google.common.graph.h0
        public int inDegree(Object obj) {
            return u.this.inDegree(obj);
        }

        @Override // com.google.common.graph.h, com.google.common.graph.c, com.google.common.graph.v, com.google.common.graph.h0
        public ElementOrder<Object> incidentEdgeOrder() {
            return u.this.incidentEdgeOrder();
        }

        @Override // com.google.common.graph.h, com.google.common.graph.c, com.google.common.graph.v, com.google.common.graph.h0
        public boolean isDirected() {
            return u.this.isDirected();
        }

        @Override // com.google.common.graph.h, com.google.common.graph.c, com.google.common.graph.v, com.google.common.graph.h0
        public ElementOrder<Object> nodeOrder() {
            return u.this.nodeOrder();
        }

        @Override // com.google.common.graph.h, com.google.common.graph.c, com.google.common.graph.v, com.google.common.graph.h0
        public Set<Object> nodes() {
            return u.this.nodes();
        }

        @Override // com.google.common.graph.h, com.google.common.graph.c, com.google.common.graph.v, com.google.common.graph.h0
        public int outDegree(Object obj) {
            return u.this.outDegree(obj);
        }

        @Override // com.google.common.graph.h, com.google.common.graph.c, com.google.common.graph.v, com.google.common.graph.x0, com.google.common.graph.h0
        public Set<Object> predecessors(Object obj) {
            return u.this.predecessors(obj);
        }

        @Override // com.google.common.graph.h, com.google.common.graph.c, com.google.common.graph.v, com.google.common.graph.d1, com.google.common.graph.h0
        public Set<Object> successors(Object obj) {
            return u.this.successors(obj);
        }
    }

    private static Map j(final i1 i1Var) {
        return Maps.asMap(i1Var.edges(), new com.google.common.base.d() { // from class: com.google.common.graph.t
            @Override // com.google.common.base.d
            public final Object apply(Object obj) {
                return u.k(i1Var, (EndpointPair) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object k(i1 i1Var, EndpointPair endpointPair) {
        Object objEdgeValueOrDefault = i1Var.edgeValueOrDefault(endpointPair.nodeU(), endpointPair.nodeV(), null);
        Objects.requireNonNull(objEdgeValueOrDefault);
        return objEdgeValueOrDefault;
    }

    @Override // com.google.common.graph.c, com.google.common.graph.v, com.google.common.graph.h0
    public abstract /* synthetic */ Set adjacentNodes(Object obj);

    @Override // com.google.common.graph.c, com.google.common.graph.v, com.google.common.graph.h0
    public abstract /* synthetic */ boolean allowsSelfLoops();

    public h0 asGraph() {
        return new a();
    }

    @Override // com.google.common.graph.c, com.google.common.graph.v, com.google.common.graph.h0
    public /* bridge */ /* synthetic */ int degree(Object obj) {
        return super.degree(obj);
    }

    public abstract /* synthetic */ Object edgeValueOrDefault(EndpointPair endpointPair, Object obj);

    public abstract /* synthetic */ Object edgeValueOrDefault(Object obj, Object obj2, Object obj3);

    @Override // com.google.common.graph.c, com.google.common.graph.v
    public /* bridge */ /* synthetic */ Set edges() {
        return super.edges();
    }

    @Override // com.google.common.graph.i1
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof i1)) {
            return false;
        }
        i1 i1Var = (i1) obj;
        return isDirected() == i1Var.isDirected() && nodes().equals(i1Var.nodes()) && j(this).equals(j(i1Var));
    }

    @Override // com.google.common.graph.c, com.google.common.graph.v, com.google.common.graph.h0
    public /* bridge */ /* synthetic */ boolean hasEdgeConnecting(EndpointPair endpointPair) {
        return super.hasEdgeConnecting(endpointPair);
    }

    @Override // com.google.common.graph.i1
    public final int hashCode() {
        return j(this).hashCode();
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
        return "isDirected: " + isDirected() + ", allowsSelfLoops: " + allowsSelfLoops() + ", nodes: " + nodes() + ", edges: " + j(this);
    }

    @Override // com.google.common.graph.c, com.google.common.graph.v, com.google.common.graph.h0
    public /* bridge */ /* synthetic */ boolean hasEdgeConnecting(Object obj, Object obj2) {
        return super.hasEdgeConnecting(obj, obj2);
    }
}
