package com.google.common.graph;

import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.Iterators;
import com.google.common.collect.Maps;
import com.google.common.collect.Sets;
import com.google.common.math.IntMath;
import java.util.AbstractSet;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes6.dex */
public abstract class r implements v0 {

    class a extends h {

        /* JADX INFO: renamed from: com.google.common.graph.r$a$a, reason: collision with other inner class name */
        class C0364a extends AbstractSet {
            C0364a() {
            }

            /* JADX INFO: Access modifiers changed from: private */
            public /* synthetic */ EndpointPair b(Object obj) {
                return r.this.incidentNodes(obj);
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean contains(Object obj) {
                if (!(obj instanceof EndpointPair)) {
                    return false;
                }
                EndpointPair endpointPair = (EndpointPair) obj;
                return a.this.d(endpointPair) && a.this.nodes().contains(endpointPair.nodeU()) && a.this.successors(endpointPair.nodeU()).contains(endpointPair.nodeV());
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
            public Iterator<EndpointPair<Object>> iterator() {
                return Iterators.transform(r.this.edges().iterator(), new com.google.common.base.d() { // from class: com.google.common.graph.q
                    @Override // com.google.common.base.d
                    public final Object apply(Object obj) {
                        return this.f27577a.b(obj);
                    }
                });
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public int size() {
                return r.this.edges().size();
            }
        }

        a() {
        }

        @Override // com.google.common.graph.h, com.google.common.graph.c, com.google.common.graph.v, com.google.common.graph.h0
        public Set<Object> adjacentNodes(Object obj) {
            return r.this.adjacentNodes(obj);
        }

        @Override // com.google.common.graph.h, com.google.common.graph.c, com.google.common.graph.v, com.google.common.graph.h0
        public boolean allowsSelfLoops() {
            return r.this.allowsSelfLoops();
        }

        @Override // com.google.common.graph.h, com.google.common.graph.c, com.google.common.graph.v
        public Set<EndpointPair<Object>> edges() {
            return r.this.allowsParallelEdges() ? super.edges() : new C0364a();
        }

        @Override // com.google.common.graph.h, com.google.common.graph.c, com.google.common.graph.v, com.google.common.graph.h0
        public ElementOrder<Object> incidentEdgeOrder() {
            return ElementOrder.unordered();
        }

        @Override // com.google.common.graph.h, com.google.common.graph.c, com.google.common.graph.v, com.google.common.graph.h0
        public boolean isDirected() {
            return r.this.isDirected();
        }

        @Override // com.google.common.graph.h, com.google.common.graph.c, com.google.common.graph.v, com.google.common.graph.h0
        public ElementOrder<Object> nodeOrder() {
            return r.this.nodeOrder();
        }

        @Override // com.google.common.graph.h, com.google.common.graph.c, com.google.common.graph.v, com.google.common.graph.h0
        public Set<Object> nodes() {
            return r.this.nodes();
        }

        @Override // com.google.common.graph.h, com.google.common.graph.c, com.google.common.graph.v, com.google.common.graph.x0, com.google.common.graph.h0
        public Set<Object> predecessors(Object obj) {
            return r.this.predecessors(obj);
        }

        @Override // com.google.common.graph.h, com.google.common.graph.c, com.google.common.graph.v, com.google.common.graph.d1, com.google.common.graph.h0
        public Set<Object> successors(Object obj) {
            return r.this.successors(obj);
        }
    }

    class b implements com.google.common.base.i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Object f27584a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Object f27585b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ r f27586c;

        b(r rVar, Object obj, Object obj2) {
            this.f27584a = obj;
            this.f27585b = obj2;
            this.f27586c = rVar;
        }

        @Override // com.google.common.base.i
        public boolean apply(Object obj) {
            return this.f27586c.incidentNodes(obj).adjacentNode(this.f27584a).equals(this.f27585b);
        }
    }

    private com.google.common.base.i g(Object obj, Object obj2) {
        return new b(this, obj, obj2);
    }

    private static Map h(final v0 v0Var) {
        return Maps.asMap(v0Var.edges(), new com.google.common.base.d() { // from class: com.google.common.graph.p
            @Override // com.google.common.base.d
            public final Object apply(Object obj) {
                return v0Var.incidentNodes(obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Boolean k(Object obj) {
        return Boolean.valueOf(edges().contains(obj));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String l(Object obj) {
        return String.format("Edge %s that was used to generate this set is no longer in the graph.", obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Boolean m(Object obj) {
        return Boolean.valueOf(nodes().contains(obj));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String n(Object obj) {
        return String.format("Node %s that was used to generate this set is no longer in the graph.", obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Boolean o(Object obj, Object obj2) {
        return Boolean.valueOf(nodes().contains(obj) && nodes().contains(obj2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String p(Object obj, Object obj2) {
        return String.format("Node %s or node %s that were used to generate this set are no longer in the graph.", obj, obj2);
    }

    @Override // com.google.common.graph.v0
    public Set<Object> adjacentEdges(Object obj) {
        EndpointPair endpointPairIncidentNodes = incidentNodes(obj);
        return i(Sets.difference(Sets.union(incidentEdges(endpointPairIncidentNodes.nodeU()), incidentEdges(endpointPairIncidentNodes.nodeV())), ImmutableSet.of(obj)), obj);
    }

    @Override // com.google.common.graph.v0
    public abstract /* synthetic */ Set adjacentNodes(Object obj);

    @Override // com.google.common.graph.v0
    public abstract /* synthetic */ boolean allowsParallelEdges();

    @Override // com.google.common.graph.v0
    public abstract /* synthetic */ boolean allowsSelfLoops();

    @Override // com.google.common.graph.v0
    public h0 asGraph() {
        return new a();
    }

    @Override // com.google.common.graph.v0
    public int degree(Object obj) {
        return isDirected() ? IntMath.saturatedAdd(inEdges(obj).size(), outEdges(obj).size()) : IntMath.saturatedAdd(incidentEdges(obj).size(), edgesConnecting(obj, obj).size());
    }

    @Override // com.google.common.graph.v0
    public Object edgeConnectingOrNull(Object obj, Object obj2) {
        Set<Object> setEdgesConnecting = edgesConnecting(obj, obj2);
        int size = setEdgesConnecting.size();
        if (size == 0) {
            return null;
        }
        if (size == 1) {
            return setEdgesConnecting.iterator().next();
        }
        throw new IllegalArgumentException(String.format("Cannot call edgeConnecting() when parallel edges exist between %s and %s. Consider calling edgesConnecting() instead.", obj, obj2));
    }

    @Override // com.google.common.graph.v0
    public abstract /* synthetic */ ElementOrder edgeOrder();

    @Override // com.google.common.graph.v0
    public abstract /* synthetic */ Set edges();

    @Override // com.google.common.graph.v0
    public Set<Object> edgesConnecting(Object obj, Object obj2) {
        Set setOutEdges = outEdges(obj);
        Set setInEdges = inEdges(obj2);
        return r(setOutEdges.size() <= setInEdges.size() ? Collections.unmodifiableSet(Sets.filter(setOutEdges, g(obj, obj2))) : Collections.unmodifiableSet(Sets.filter(setInEdges, g(obj2, obj))), obj, obj2);
    }

    @Override // com.google.common.graph.v0
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof v0)) {
            return false;
        }
        v0 v0Var = (v0) obj;
        return isDirected() == v0Var.isDirected() && nodes().equals(v0Var.nodes()) && h(this).equals(h(v0Var));
    }

    @Override // com.google.common.graph.v0
    public boolean hasEdgeConnecting(Object obj, Object obj2) {
        Preconditions.checkNotNull(obj);
        Preconditions.checkNotNull(obj2);
        return nodes().contains(obj) && successors(obj).contains(obj2);
    }

    @Override // com.google.common.graph.v0
    public final int hashCode() {
        return h(this).hashCode();
    }

    protected final Set i(Set set, final Object obj) {
        return InvalidatableSet.of(set, new com.google.common.base.k() { // from class: com.google.common.graph.n
            @Override // com.google.common.base.k
            public final Object get() {
                return this.f27564a.k(obj);
            }
        }, new com.google.common.base.k() { // from class: com.google.common.graph.o
            @Override // com.google.common.base.k
            public final Object get() {
                return r.l(obj);
            }
        });
    }

    @Override // com.google.common.graph.v0
    public int inDegree(Object obj) {
        return isDirected() ? inEdges(obj).size() : degree(obj);
    }

    @Override // com.google.common.graph.v0
    public abstract /* synthetic */ Set inEdges(Object obj);

    @Override // com.google.common.graph.v0
    public abstract /* synthetic */ Set incidentEdges(Object obj);

    @Override // com.google.common.graph.v0
    public abstract /* synthetic */ EndpointPair incidentNodes(Object obj);

    @Override // com.google.common.graph.v0
    public abstract /* synthetic */ boolean isDirected();

    protected final boolean j(EndpointPair endpointPair) {
        return endpointPair.isOrdered() == isDirected();
    }

    @Override // com.google.common.graph.v0
    public abstract /* synthetic */ ElementOrder nodeOrder();

    @Override // com.google.common.graph.v0
    public abstract /* synthetic */ Set nodes();

    @Override // com.google.common.graph.v0
    public int outDegree(Object obj) {
        return isDirected() ? outEdges(obj).size() : degree(obj);
    }

    @Override // com.google.common.graph.v0
    public abstract /* synthetic */ Set outEdges(Object obj);

    @Override // com.google.common.graph.v0, com.google.common.graph.x0, com.google.common.graph.h0
    public /* bridge */ /* synthetic */ Iterable predecessors(Object obj) {
        return super.predecessors(obj);
    }

    @Override // com.google.common.graph.v0, com.google.common.graph.x0, com.google.common.graph.h0
    public abstract /* synthetic */ Set predecessors(Object obj);

    protected final Set q(Set set, final Object obj) {
        return InvalidatableSet.of(set, new com.google.common.base.k() { // from class: com.google.common.graph.j
            @Override // com.google.common.base.k
            public final Object get() {
                return this.f27551a.m(obj);
            }
        }, new com.google.common.base.k() { // from class: com.google.common.graph.k
            @Override // com.google.common.base.k
            public final Object get() {
                return r.n(obj);
            }
        });
    }

    protected final Set r(Set set, final Object obj, final Object obj2) {
        return InvalidatableSet.of(set, new com.google.common.base.k() { // from class: com.google.common.graph.l
            @Override // com.google.common.base.k
            public final Object get() {
                return this.f27556a.o(obj, obj2);
            }
        }, new com.google.common.base.k() { // from class: com.google.common.graph.m
            @Override // com.google.common.base.k
            public final Object get() {
                return r.p(obj, obj2);
            }
        });
    }

    protected final void s(EndpointPair endpointPair) {
        Preconditions.checkNotNull(endpointPair);
        Preconditions.checkArgument(j(endpointPair), "Mismatch: endpoints' ordering is not compatible with directionality of the graph");
    }

    @Override // com.google.common.graph.v0, com.google.common.graph.d1, com.google.common.graph.h0
    public /* bridge */ /* synthetic */ Iterable successors(Object obj) {
        return super.successors(obj);
    }

    @Override // com.google.common.graph.v0, com.google.common.graph.d1, com.google.common.graph.h0
    public abstract /* synthetic */ Set successors(Object obj);

    public String toString() {
        return "isDirected: " + isDirected() + ", allowsParallelEdges: " + allowsParallelEdges() + ", allowsSelfLoops: " + allowsSelfLoops() + ", nodes: " + nodes() + ", edges: " + h(this);
    }

    @Override // com.google.common.graph.v0
    public boolean hasEdgeConnecting(EndpointPair<Object> endpointPair) {
        Preconditions.checkNotNull(endpointPair);
        if (j(endpointPair)) {
            return hasEdgeConnecting(endpointPair.nodeU(), endpointPair.nodeV());
        }
        return false;
    }

    @Override // com.google.common.graph.v0
    public Object edgeConnectingOrNull(EndpointPair<Object> endpointPair) {
        s(endpointPair);
        return edgeConnectingOrNull(endpointPair.nodeU(), endpointPair.nodeV());
    }

    @Override // com.google.common.graph.v0
    public Set<Object> edgesConnecting(EndpointPair<Object> endpointPair) {
        s(endpointPair);
        return edgesConnecting(endpointPair.nodeU(), endpointPair.nodeV());
    }
}
