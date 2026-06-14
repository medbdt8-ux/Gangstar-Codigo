package com.google.common.graph;

import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.Iterables;
import com.google.common.collect.Iterators;
import com.google.common.collect.Maps;
import com.google.common.collect.z5;
import com.google.common.graph.ImmutableGraph;
import java.util.ArrayDeque;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Queue;
import java.util.Set;

/* JADX INFO: loaded from: classes6.dex */
public final class Graphs extends GraphsBridgeMethods {

    private enum NodeVisitState {
        PENDING,
        COMPLETE
    }

    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Object f27466a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Queue f27467b;

        a(Object obj) {
            this.f27466a = obj;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static class b extends e0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final h0 f27468a;

        class a extends o0 {
            a(v vVar, Object obj) {
                super(vVar, obj);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public /* synthetic */ EndpointPair b(EndpointPair endpointPair) {
                return EndpointPair.a(b.this.i(), endpointPair.nodeV(), endpointPair.nodeU());
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
            public Iterator<EndpointPair<Object>> iterator() {
                return Iterators.transform(b.this.i().incidentEdges(this.f27569a).iterator(), new com.google.common.base.d() { // from class: com.google.common.graph.j0
                    @Override // com.google.common.base.d
                    public final Object apply(Object obj) {
                        return this.f27553a.b((EndpointPair) obj);
                    }
                });
            }
        }

        b(h0 h0Var) {
            this.f27468a = h0Var;
        }

        @Override // com.google.common.graph.e0, com.google.common.graph.h, com.google.common.graph.c, com.google.common.graph.v, com.google.common.graph.h0
        public boolean hasEdgeConnecting(Object obj, Object obj2) {
            return i().hasEdgeConnecting(obj2, obj);
        }

        @Override // com.google.common.graph.e0, com.google.common.graph.h, com.google.common.graph.c, com.google.common.graph.v, com.google.common.graph.h0
        public int inDegree(Object obj) {
            return i().outDegree(obj);
        }

        @Override // com.google.common.graph.e0, com.google.common.graph.h, com.google.common.graph.c, com.google.common.graph.v, com.google.common.graph.h0
        public Set<EndpointPair<Object>> incidentEdges(Object obj) {
            return new a(this, obj);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.graph.e0
        /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
        public h0 i() {
            return this.f27468a;
        }

        @Override // com.google.common.graph.e0, com.google.common.graph.h, com.google.common.graph.c, com.google.common.graph.v, com.google.common.graph.h0
        public int outDegree(Object obj) {
            return i().inDegree(obj);
        }

        @Override // com.google.common.graph.e0, com.google.common.graph.h, com.google.common.graph.c, com.google.common.graph.v, com.google.common.graph.h0
        public boolean hasEdgeConnecting(EndpointPair<Object> endpointPair) {
            return i().hasEdgeConnecting(Graphs.g(endpointPair));
        }

        @Override // com.google.common.graph.e0, com.google.common.graph.h, com.google.common.graph.c, com.google.common.graph.v, com.google.common.graph.x0, com.google.common.graph.h0
        public Set<Object> predecessors(Object obj) {
            return i().successors(obj);
        }

        @Override // com.google.common.graph.e0, com.google.common.graph.h, com.google.common.graph.c, com.google.common.graph.v, com.google.common.graph.d1, com.google.common.graph.h0
        public Set<Object> successors(Object obj) {
            return i().predecessors(obj);
        }
    }

    private static class c extends f0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final v0 f27470a;

        c(v0 v0Var) {
            this.f27470a = v0Var;
        }

        @Override // com.google.common.graph.f0, com.google.common.graph.r, com.google.common.graph.v0
        public Object edgeConnectingOrNull(Object obj, Object obj2) {
            return t().edgeConnectingOrNull(obj2, obj);
        }

        @Override // com.google.common.graph.f0, com.google.common.graph.r, com.google.common.graph.v0
        public Set<Object> edgesConnecting(Object obj, Object obj2) {
            return t().edgesConnecting(obj2, obj);
        }

        @Override // com.google.common.graph.f0, com.google.common.graph.r, com.google.common.graph.v0
        public boolean hasEdgeConnecting(Object obj, Object obj2) {
            return t().hasEdgeConnecting(obj2, obj);
        }

        @Override // com.google.common.graph.f0, com.google.common.graph.r, com.google.common.graph.v0
        public int inDegree(Object obj) {
            return t().outDegree(obj);
        }

        @Override // com.google.common.graph.f0, com.google.common.graph.r, com.google.common.graph.v0
        public Set<Object> inEdges(Object obj) {
            return t().outEdges(obj);
        }

        @Override // com.google.common.graph.f0, com.google.common.graph.r, com.google.common.graph.v0
        public EndpointPair<Object> incidentNodes(Object obj) {
            EndpointPair<Object> endpointPairIncidentNodes = t().incidentNodes(obj);
            return EndpointPair.b(this.f27470a, endpointPairIncidentNodes.nodeV(), endpointPairIncidentNodes.nodeU());
        }

        @Override // com.google.common.graph.f0, com.google.common.graph.r, com.google.common.graph.v0
        public int outDegree(Object obj) {
            return t().inDegree(obj);
        }

        @Override // com.google.common.graph.f0, com.google.common.graph.r, com.google.common.graph.v0
        public Set<Object> outEdges(Object obj) {
            return t().inEdges(obj);
        }

        @Override // com.google.common.graph.f0
        v0 t() {
            return this.f27470a;
        }

        @Override // com.google.common.graph.f0, com.google.common.graph.r, com.google.common.graph.v0
        public Object edgeConnectingOrNull(EndpointPair<Object> endpointPair) {
            return t().edgeConnectingOrNull(Graphs.g(endpointPair));
        }

        @Override // com.google.common.graph.f0, com.google.common.graph.r, com.google.common.graph.v0
        public Set<Object> edgesConnecting(EndpointPair<Object> endpointPair) {
            return t().edgesConnecting(Graphs.g(endpointPair));
        }

        @Override // com.google.common.graph.f0, com.google.common.graph.r, com.google.common.graph.v0
        public boolean hasEdgeConnecting(EndpointPair<Object> endpointPair) {
            return t().hasEdgeConnecting(Graphs.g(endpointPair));
        }

        @Override // com.google.common.graph.f0, com.google.common.graph.r, com.google.common.graph.v0, com.google.common.graph.x0, com.google.common.graph.h0
        public Set<Object> predecessors(Object obj) {
            return t().successors(obj);
        }

        @Override // com.google.common.graph.f0, com.google.common.graph.r, com.google.common.graph.v0, com.google.common.graph.d1, com.google.common.graph.h0
        public Set<Object> successors(Object obj) {
            return t().predecessors(obj);
        }
    }

    private static class d extends g0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final i1 f27471a;

        d(i1 i1Var) {
            this.f27471a = i1Var;
        }

        @Override // com.google.common.graph.g0, com.google.common.graph.u, com.google.common.graph.i1
        public Object edgeValueOrDefault(Object obj, Object obj2, Object obj3) {
            return l().edgeValueOrDefault(obj2, obj, obj3);
        }

        @Override // com.google.common.graph.g0, com.google.common.graph.u, com.google.common.graph.c, com.google.common.graph.v, com.google.common.graph.h0
        public boolean hasEdgeConnecting(Object obj, Object obj2) {
            return l().hasEdgeConnecting(obj2, obj);
        }

        @Override // com.google.common.graph.g0, com.google.common.graph.u, com.google.common.graph.c, com.google.common.graph.v, com.google.common.graph.h0
        public int inDegree(Object obj) {
            return l().outDegree(obj);
        }

        @Override // com.google.common.graph.g0
        i1 l() {
            return this.f27471a;
        }

        @Override // com.google.common.graph.g0, com.google.common.graph.u, com.google.common.graph.c, com.google.common.graph.v, com.google.common.graph.h0
        public int outDegree(Object obj) {
            return l().inDegree(obj);
        }

        @Override // com.google.common.graph.g0, com.google.common.graph.u, com.google.common.graph.i1
        public Object edgeValueOrDefault(EndpointPair<Object> endpointPair, Object obj) {
            return l().edgeValueOrDefault(Graphs.g(endpointPair), obj);
        }

        @Override // com.google.common.graph.g0, com.google.common.graph.u, com.google.common.graph.c, com.google.common.graph.v, com.google.common.graph.h0
        public boolean hasEdgeConnecting(EndpointPair<Object> endpointPair) {
            return l().hasEdgeConnecting(Graphs.g(endpointPair));
        }

        @Override // com.google.common.graph.g0, com.google.common.graph.u, com.google.common.graph.c, com.google.common.graph.v, com.google.common.graph.x0, com.google.common.graph.h0
        public Set<Object> predecessors(Object obj) {
            return l().successors(obj);
        }

        @Override // com.google.common.graph.g0, com.google.common.graph.u, com.google.common.graph.c, com.google.common.graph.v, com.google.common.graph.d1, com.google.common.graph.h0
        public Set<Object> successors(Object obj) {
            return l().predecessors(obj);
        }
    }

    private static boolean a(h0 h0Var, Object obj, Object obj2) {
        return h0Var.isDirected() || !Objects.equal(obj2, obj);
    }

    static int b(int i10) {
        Preconditions.checkArgument(i10 >= 0, "Not true that %s is non-negative.", i10);
        return i10;
    }

    static long c(long j10) {
        Preconditions.checkArgument(j10 >= 0, "Not true that %s is non-negative.", j10);
        return j10;
    }

    public static <N> s0 copyOf(h0 h0Var) {
        s0 s0VarBuild = GraphBuilder.from(h0Var).expectedNodeCount(h0Var.nodes().size()).build();
        Iterator<Object> it = h0Var.nodes().iterator();
        while (it.hasNext()) {
            s0VarBuild.addNode(it.next());
        }
        for (EndpointPair<Object> endpointPair : h0Var.edges()) {
            s0VarBuild.putEdge(endpointPair.nodeU(), endpointPair.nodeV());
        }
        return s0VarBuild;
    }

    static int d(int i10) {
        Preconditions.checkArgument(i10 > 0, "Not true that %s is positive.", i10);
        return i10;
    }

    static long e(long j10) {
        Preconditions.checkArgument(j10 > 0, "Not true that %s is positive.", j10);
        return j10;
    }

    private static boolean f(h0 h0Var, Map map, Object obj) {
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.addLast(new a(obj));
        while (!arrayDeque.isEmpty()) {
            a aVar = (a) arrayDeque.removeLast();
            a aVar2 = (a) arrayDeque.peekLast();
            arrayDeque.addLast(aVar);
            Object obj2 = aVar.f27466a;
            Object obj3 = aVar2 == null ? null : aVar2.f27466a;
            if (aVar.f27467b == null) {
                NodeVisitState nodeVisitState = (NodeVisitState) map.get(obj2);
                if (nodeVisitState == NodeVisitState.COMPLETE) {
                    arrayDeque.removeLast();
                } else {
                    NodeVisitState nodeVisitState2 = NodeVisitState.PENDING;
                    if (nodeVisitState == nodeVisitState2) {
                        return true;
                    }
                    map.put(obj2, nodeVisitState2);
                    aVar.f27467b = new ArrayDeque(h0Var.successors(obj2));
                }
            }
            if (!aVar.f27467b.isEmpty()) {
                Object objRemove = aVar.f27467b.remove();
                if (a(h0Var, objRemove, obj3)) {
                    arrayDeque.addLast(new a(objRemove));
                }
            }
            arrayDeque.removeLast();
            map.put(obj2, NodeVisitState.COMPLETE);
        }
        return false;
    }

    static EndpointPair g(EndpointPair endpointPair) {
        return endpointPair.isOrdered() ? EndpointPair.ordered(endpointPair.target(), endpointPair.source()) : endpointPair;
    }

    public static <N> boolean hasCycle(h0 h0Var) {
        int size = h0Var.edges().size();
        if (size == 0) {
            return false;
        }
        if (!h0Var.isDirected() && size >= h0Var.nodes().size()) {
            return true;
        }
        HashMap mapNewHashMapWithExpectedSize = Maps.newHashMapWithExpectedSize(h0Var.nodes().size());
        Iterator<Object> it = h0Var.nodes().iterator();
        while (it.hasNext()) {
            if (f(h0Var, mapNewHashMapWithExpectedSize, it.next())) {
                return true;
            }
        }
        return false;
    }

    public static <N> s0 inducedSubgraph(h0 h0Var, Iterable<? extends N> iterable) {
        s0 s0VarBuild = iterable instanceof Collection ? GraphBuilder.from(h0Var).expectedNodeCount(((Collection) iterable).size()).build() : GraphBuilder.from(h0Var).build();
        Iterator<? extends N> it = iterable.iterator();
        while (it.hasNext()) {
            s0VarBuild.addNode(it.next());
        }
        for (Object obj : s0VarBuild.nodes()) {
            for (Object obj2 : h0Var.successors(obj)) {
                if (s0VarBuild.nodes().contains(obj2)) {
                    s0VarBuild.putEdge(obj, obj2);
                }
            }
        }
        return s0VarBuild;
    }

    public static <N> ImmutableSet<N> reachableNodes(h0 h0Var, N n10) {
        Preconditions.checkArgument(h0Var.nodes().contains(n10), "Node %s is not an element of this graph.", n10);
        return ImmutableSet.copyOf(Traverser.forGraph(h0Var).breadthFirst(n10));
    }

    public static <N> ImmutableGraph<N> transitiveClosure(h0 h0Var) {
        ImmutableGraph.a aVarImmutable = GraphBuilder.from(h0Var).allowsSelfLoops(true).immutable();
        if (h0Var.isDirected()) {
            for (Object obj : h0Var.nodes()) {
                z5 it = reachableNodes(h0Var, obj).iterator();
                while (it.hasNext()) {
                    aVarImmutable.putEdge(obj, it.next());
                }
            }
        } else {
            HashSet hashSet = new HashSet();
            for (Object obj2 : h0Var.nodes()) {
                if (!hashSet.contains(obj2)) {
                    ImmutableSet immutableSetReachableNodes = reachableNodes(h0Var, obj2);
                    hashSet.addAll(immutableSetReachableNodes);
                    int i10 = 1;
                    for (Object obj3 : immutableSetReachableNodes) {
                        int i11 = i10 + 1;
                        Iterator it2 = Iterables.limit(immutableSetReachableNodes, i10).iterator();
                        while (it2.hasNext()) {
                            aVarImmutable.putEdge(obj3, it2.next());
                        }
                        i10 = i11;
                    }
                }
            }
        }
        return (ImmutableGraph<N>) aVarImmutable.build();
    }

    public static <N> h0 transpose(h0 h0Var) {
        return !h0Var.isDirected() ? h0Var : h0Var instanceof b ? ((b) h0Var).f27468a : new b(h0Var);
    }

    public static <N, V> i1 transpose(i1 i1Var) {
        if (!i1Var.isDirected()) {
            return i1Var;
        }
        if (i1Var instanceof d) {
            return ((d) i1Var).f27471a;
        }
        return new d(i1Var);
    }

    public static <N, V> u0 copyOf(i1 i1Var) {
        u0 u0VarBuild = ValueGraphBuilder.from(i1Var).expectedNodeCount(i1Var.nodes().size()).build();
        Iterator<Object> it = i1Var.nodes().iterator();
        while (it.hasNext()) {
            u0VarBuild.addNode(it.next());
        }
        for (EndpointPair<Object> endpointPair : i1Var.edges()) {
            Object objNodeU = endpointPair.nodeU();
            Object objNodeV = endpointPair.nodeV();
            Object objEdgeValueOrDefault = i1Var.edgeValueOrDefault(endpointPair.nodeU(), endpointPair.nodeV(), null);
            java.util.Objects.requireNonNull(objEdgeValueOrDefault);
            u0VarBuild.putEdgeValue(objNodeU, objNodeV, objEdgeValueOrDefault);
        }
        return u0VarBuild;
    }

    public static boolean hasCycle(v0 v0Var) {
        if (v0Var.isDirected() || !v0Var.allowsParallelEdges() || v0Var.edges().size() <= v0Var.asGraph().edges().size()) {
            return hasCycle(v0Var.asGraph());
        }
        return true;
    }

    public static <N, E> v0 transpose(v0 v0Var) {
        if (!v0Var.isDirected()) {
            return v0Var;
        }
        if (v0Var instanceof c) {
            return ((c) v0Var).f27470a;
        }
        return new c(v0Var);
    }

    public static <N, V> u0 inducedSubgraph(i1 i1Var, Iterable<? extends N> iterable) {
        u0 u0VarBuild;
        if (iterable instanceof Collection) {
            u0VarBuild = ValueGraphBuilder.from(i1Var).expectedNodeCount(((Collection) iterable).size()).build();
        } else {
            u0VarBuild = ValueGraphBuilder.from(i1Var).build();
        }
        Iterator<? extends N> it = iterable.iterator();
        while (it.hasNext()) {
            u0VarBuild.addNode(it.next());
        }
        for (Object obj : u0VarBuild.nodes()) {
            for (Object obj2 : i1Var.successors(obj)) {
                if (u0VarBuild.nodes().contains(obj2)) {
                    Object objEdgeValueOrDefault = i1Var.edgeValueOrDefault(obj, obj2, null);
                    java.util.Objects.requireNonNull(objEdgeValueOrDefault);
                    u0VarBuild.putEdgeValue(obj, obj2, objEdgeValueOrDefault);
                }
            }
        }
        return u0VarBuild;
    }

    public static <N, E> t0 copyOf(v0 v0Var) {
        t0 t0VarBuild = NetworkBuilder.from(v0Var).expectedNodeCount(v0Var.nodes().size()).expectedEdgeCount(v0Var.edges().size()).build();
        Iterator<Object> it = v0Var.nodes().iterator();
        while (it.hasNext()) {
            t0VarBuild.addNode(it.next());
        }
        for (Object obj : v0Var.edges()) {
            EndpointPair<Object> endpointPairIncidentNodes = v0Var.incidentNodes(obj);
            t0VarBuild.addEdge(endpointPairIncidentNodes.nodeU(), endpointPairIncidentNodes.nodeV(), obj);
        }
        return t0VarBuild;
    }

    public static <N, E> t0 inducedSubgraph(v0 v0Var, Iterable<? extends N> iterable) {
        t0 t0VarBuild;
        if (iterable instanceof Collection) {
            t0VarBuild = NetworkBuilder.from(v0Var).expectedNodeCount(((Collection) iterable).size()).build();
        } else {
            t0VarBuild = NetworkBuilder.from(v0Var).build();
        }
        Iterator<? extends N> it = iterable.iterator();
        while (it.hasNext()) {
            t0VarBuild.addNode(it.next());
        }
        for (E e10 : t0VarBuild.nodes()) {
            for (Object obj : v0Var.outEdges(e10)) {
                Object objAdjacentNode = v0Var.incidentNodes(obj).adjacentNode(e10);
                if (t0VarBuild.nodes().contains(objAdjacentNode)) {
                    t0VarBuild.addEdge(e10, objAdjacentNode, obj);
                }
            }
        }
        return t0VarBuild;
    }
}
