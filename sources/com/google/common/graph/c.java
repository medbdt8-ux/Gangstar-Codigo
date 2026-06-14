package com.google.common.graph;

import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.Iterators;
import com.google.common.collect.Sets;
import com.google.common.collect.z5;
import com.google.common.math.IntMath;
import com.google.common.primitives.Ints;
import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes6.dex */
abstract class c implements v {

    class a extends AbstractSet {
        a() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            if (!(obj instanceof EndpointPair)) {
                return false;
            }
            EndpointPair endpointPair = (EndpointPair) obj;
            return c.this.d(endpointPair) && c.this.nodes().contains(endpointPair.nodeU()) && c.this.successors(endpointPair.nodeU()).contains(endpointPair.nodeV());
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return Ints.saturatedCast(c.this.c());
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public z5 iterator() {
            return d0.d(c.this);
        }
    }

    class b extends o0 {
        b(v vVar, Object obj) {
            super(vVar, obj);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ EndpointPair d(Object obj) {
            return EndpointPair.ordered(obj, this.f27569a);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ EndpointPair e(Object obj) {
            return EndpointPair.ordered(this.f27569a, obj);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ EndpointPair f(Object obj) {
            return EndpointPair.unordered(this.f27569a, obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public z5 iterator() {
            return this.f27570b.isDirected() ? Iterators.unmodifiableIterator(Iterators.concat(Iterators.transform(this.f27570b.predecessors(this.f27569a).iterator(), new com.google.common.base.d() { // from class: com.google.common.graph.d
                @Override // com.google.common.base.d
                public final Object apply(Object obj) {
                    return this.f27528a.d(obj);
                }
            }), Iterators.transform(Sets.difference(this.f27570b.successors(this.f27569a), ImmutableSet.of(this.f27569a)).iterator(), new com.google.common.base.d() { // from class: com.google.common.graph.e
                @Override // com.google.common.base.d
                public final Object apply(Object obj) {
                    return this.f27534a.e(obj);
                }
            }))) : Iterators.unmodifiableIterator(Iterators.transform(this.f27570b.adjacentNodes(this.f27569a).iterator(), new com.google.common.base.d() { // from class: com.google.common.graph.f
                @Override // com.google.common.base.d
                public final Object apply(Object obj) {
                    return this.f27536a.f(obj);
                }
            }));
        }
    }

    c() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Boolean e(Object obj) {
        return Boolean.valueOf(nodes().contains(obj));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String f(Object obj) {
        return String.format("Node %s that was used to generate this set is no longer in the graph.", obj);
    }

    @Override // com.google.common.graph.v, com.google.common.graph.h0
    public abstract /* synthetic */ Set adjacentNodes(Object obj);

    @Override // com.google.common.graph.v, com.google.common.graph.h0
    public abstract /* synthetic */ boolean allowsSelfLoops();

    protected long c() {
        Iterator it = nodes().iterator();
        long jDegree = 0;
        while (it.hasNext()) {
            jDegree += (long) degree(it.next());
        }
        Preconditions.checkState((1 & jDegree) == 0);
        return jDegree >>> 1;
    }

    protected final boolean d(EndpointPair endpointPair) {
        return endpointPair.isOrdered() == isDirected();
    }

    @Override // com.google.common.graph.v, com.google.common.graph.h0
    public int degree(Object obj) {
        if (isDirected()) {
            return IntMath.saturatedAdd(predecessors(obj).size(), successors(obj).size());
        }
        Set setAdjacentNodes = adjacentNodes(obj);
        return IntMath.saturatedAdd(setAdjacentNodes.size(), (allowsSelfLoops() && setAdjacentNodes.contains(obj)) ? 1 : 0);
    }

    @Override // com.google.common.graph.v
    public Set<EndpointPair<Object>> edges() {
        return new a();
    }

    protected final Set g(Set set, final Object obj) {
        return InvalidatableSet.of(set, new com.google.common.base.k() { // from class: com.google.common.graph.a
            @Override // com.google.common.base.k
            public final Object get() {
                return this.f27502a.e(obj);
            }
        }, new com.google.common.base.k() { // from class: com.google.common.graph.b
            @Override // com.google.common.base.k
            public final Object get() {
                return c.f(obj);
            }
        });
    }

    protected final void h(EndpointPair endpointPair) {
        Preconditions.checkNotNull(endpointPair);
        Preconditions.checkArgument(d(endpointPair), "Mismatch: endpoints' ordering is not compatible with directionality of the graph");
    }

    @Override // com.google.common.graph.v, com.google.common.graph.h0
    public boolean hasEdgeConnecting(Object obj, Object obj2) {
        Preconditions.checkNotNull(obj);
        Preconditions.checkNotNull(obj2);
        return nodes().contains(obj) && successors(obj).contains(obj2);
    }

    @Override // com.google.common.graph.v, com.google.common.graph.h0
    public int inDegree(Object obj) {
        return isDirected() ? predecessors(obj).size() : degree(obj);
    }

    @Override // com.google.common.graph.v, com.google.common.graph.h0
    public ElementOrder<Object> incidentEdgeOrder() {
        return ElementOrder.unordered();
    }

    @Override // com.google.common.graph.v, com.google.common.graph.h0
    public Set<EndpointPair<Object>> incidentEdges(Object obj) {
        Preconditions.checkNotNull(obj);
        Preconditions.checkArgument(nodes().contains(obj), "Node %s is not an element of this graph.", obj);
        return g(new b(this, obj), obj);
    }

    @Override // com.google.common.graph.v, com.google.common.graph.h0
    public abstract /* synthetic */ boolean isDirected();

    @Override // com.google.common.graph.v, com.google.common.graph.h0
    public abstract /* synthetic */ ElementOrder nodeOrder();

    @Override // com.google.common.graph.v, com.google.common.graph.h0
    public abstract /* synthetic */ Set nodes();

    @Override // com.google.common.graph.v, com.google.common.graph.h0
    public int outDegree(Object obj) {
        return isDirected() ? successors(obj).size() : degree(obj);
    }

    @Override // com.google.common.graph.v, com.google.common.graph.x0, com.google.common.graph.h0
    public /* bridge */ /* synthetic */ Iterable predecessors(Object obj) {
        return super.predecessors(obj);
    }

    @Override // com.google.common.graph.v, com.google.common.graph.x0, com.google.common.graph.h0
    public abstract /* synthetic */ Set predecessors(Object obj);

    @Override // com.google.common.graph.v, com.google.common.graph.d1, com.google.common.graph.h0
    public /* bridge */ /* synthetic */ Iterable successors(Object obj) {
        return super.successors(obj);
    }

    @Override // com.google.common.graph.v, com.google.common.graph.d1, com.google.common.graph.h0
    public abstract /* synthetic */ Set successors(Object obj);

    @Override // com.google.common.graph.v, com.google.common.graph.h0
    public boolean hasEdgeConnecting(EndpointPair<Object> endpointPair) {
        Preconditions.checkNotNull(endpointPair);
        if (!d(endpointPair)) {
            return false;
        }
        Object objNodeU = endpointPair.nodeU();
        return nodes().contains(objNodeU) && successors(objNodeU).contains(endpointPair.nodeV());
    }
}
