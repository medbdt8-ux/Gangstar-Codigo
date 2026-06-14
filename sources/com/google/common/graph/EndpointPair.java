package com.google.common.graph;

import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import com.google.common.collect.Iterators;
import com.google.common.collect.z5;
import com.ironsource.C3411b4;
import java.util.Iterator;

/* JADX INFO: loaded from: classes6.dex */
public abstract class EndpointPair<N> implements Iterable<N> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f27459a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f27460b;

    private static final class b extends EndpointPair {
        @Override // com.google.common.graph.EndpointPair
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof EndpointPair)) {
                return false;
            }
            EndpointPair endpointPair = (EndpointPair) obj;
            if (isOrdered() != endpointPair.isOrdered()) {
                return false;
            }
            return source().equals(endpointPair.source()) && target().equals(endpointPair.target());
        }

        @Override // com.google.common.graph.EndpointPair
        public int hashCode() {
            return Objects.hashCode(source(), target());
        }

        @Override // com.google.common.graph.EndpointPair
        public boolean isOrdered() {
            return true;
        }

        @Override // com.google.common.graph.EndpointPair, java.lang.Iterable
        public /* bridge */ /* synthetic */ Iterator iterator() {
            return super.iterator();
        }

        @Override // com.google.common.graph.EndpointPair
        public Object source() {
            return nodeU();
        }

        @Override // com.google.common.graph.EndpointPair
        public Object target() {
            return nodeV();
        }

        public String toString() {
            return "<" + source() + " -> " + target() + ">";
        }

        private b(Object obj, Object obj2) {
            super(obj, obj2);
        }
    }

    private static final class c extends EndpointPair {
        @Override // com.google.common.graph.EndpointPair
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof EndpointPair)) {
                return false;
            }
            EndpointPair endpointPair = (EndpointPair) obj;
            if (isOrdered() != endpointPair.isOrdered()) {
                return false;
            }
            return nodeU().equals(endpointPair.nodeU()) ? nodeV().equals(endpointPair.nodeV()) : nodeU().equals(endpointPair.nodeV()) && nodeV().equals(endpointPair.nodeU());
        }

        @Override // com.google.common.graph.EndpointPair
        public int hashCode() {
            return nodeU().hashCode() + nodeV().hashCode();
        }

        @Override // com.google.common.graph.EndpointPair
        public boolean isOrdered() {
            return false;
        }

        @Override // com.google.common.graph.EndpointPair, java.lang.Iterable
        public /* bridge */ /* synthetic */ Iterator iterator() {
            return super.iterator();
        }

        @Override // com.google.common.graph.EndpointPair
        public Object source() {
            throw new UnsupportedOperationException("Cannot call source()/target() on a EndpointPair from an undirected graph. Consider calling adjacentNode(node) if you already have a node, or nodeU()/nodeV() if you don't.");
        }

        @Override // com.google.common.graph.EndpointPair
        public Object target() {
            throw new UnsupportedOperationException("Cannot call source()/target() on a EndpointPair from an undirected graph. Consider calling adjacentNode(node) if you already have a node, or nodeU()/nodeV() if you don't.");
        }

        public String toString() {
            return C3411b4.j.f36700d + nodeU() + ", " + nodeV() + C3411b4.j.f36702e;
        }

        private c(Object obj, Object obj2) {
            super(obj, obj2);
        }
    }

    static EndpointPair a(h0 h0Var, Object obj, Object obj2) {
        return h0Var.isDirected() ? ordered(obj, obj2) : unordered(obj, obj2);
    }

    static EndpointPair b(v0 v0Var, Object obj, Object obj2) {
        return v0Var.isDirected() ? ordered(obj, obj2) : unordered(obj, obj2);
    }

    public static <N> EndpointPair<N> ordered(N n10, N n11) {
        return new b(n10, n11);
    }

    public static <N> EndpointPair<N> unordered(N n10, N n11) {
        return new c(n11, n10);
    }

    public final N adjacentNode(N n10) {
        if (n10.equals(this.f27459a)) {
            return (N) this.f27460b;
        }
        if (n10.equals(this.f27460b)) {
            return (N) this.f27459a;
        }
        throw new IllegalArgumentException("EndpointPair " + this + " does not contain node " + n10);
    }

    public abstract boolean equals(Object obj);

    public abstract int hashCode();

    public abstract boolean isOrdered();

    public final N nodeU() {
        return (N) this.f27459a;
    }

    public final N nodeV() {
        return (N) this.f27460b;
    }

    public abstract N source();

    public abstract N target();

    private EndpointPair(Object obj, Object obj2) {
        this.f27459a = Preconditions.checkNotNull(obj);
        this.f27460b = Preconditions.checkNotNull(obj2);
    }

    @Override // java.lang.Iterable
    public final z5 iterator() {
        return Iterators.forArray(this.f27459a, this.f27460b);
    }
}
