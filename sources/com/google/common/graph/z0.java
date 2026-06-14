package com.google.common.graph;

import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.z5;
import java.util.Collection;
import java.util.Objects;

/* JADX INFO: loaded from: classes6.dex */
final class z0 extends b1 implements t0 {
    z0(NetworkBuilder networkBuilder) {
        super(networkBuilder);
    }

    private w0 x(Object obj) {
        w0 w0VarY = y();
        Preconditions.checkState(this.f27515f.h(obj, w0VarY) == null);
        return w0VarY;
    }

    private w0 y() {
        return isDirected() ? allowsParallelEdges() ? a0.d() : b0.b() : allowsParallelEdges() ? g1.d() : h1.a();
    }

    @Override // com.google.common.graph.t0
    public boolean addEdge(Object obj, Object obj2, Object obj3) {
        Preconditions.checkNotNull(obj, "nodeU");
        Preconditions.checkNotNull(obj2, "nodeV");
        Preconditions.checkNotNull(obj3, "edge");
        if (v(obj3)) {
            EndpointPair<Object> endpointPairIncidentNodes = incidentNodes(obj3);
            EndpointPair endpointPairB = EndpointPair.b(this, obj, obj2);
            Preconditions.checkArgument(endpointPairIncidentNodes.equals(endpointPairB), "Edge %s already exists between the following nodes: %s, so it cannot be reused to connect the following nodes: %s.", obj3, endpointPairIncidentNodes, endpointPairB);
            return false;
        }
        w0 w0VarX = (w0) this.f27515f.e(obj);
        if (!allowsParallelEdges()) {
            Preconditions.checkArgument(w0VarX == null || !w0VarX.successors().contains(obj2), "Nodes %s and %s are already connected by a different edge. To construct a graph that allows parallel edges, call allowsParallelEdges(true) on the Builder.", obj, obj2);
        }
        boolean zEquals = obj.equals(obj2);
        if (!allowsSelfLoops()) {
            Preconditions.checkArgument(!zEquals, "Cannot add self-loop edge on node %s, as self-loops are not allowed. To construct a graph that allows self-loops, call allowsSelfLoops(true) on the Builder.", obj);
        }
        if (w0VarX == null) {
            w0VarX = x(obj);
        }
        w0VarX.addOutEdge(obj3, obj2);
        w0 w0VarX2 = (w0) this.f27515f.e(obj2);
        if (w0VarX2 == null) {
            w0VarX2 = x(obj2);
        }
        w0VarX2.addInEdge(obj3, obj, zEquals);
        this.f27516g.h(obj3, obj);
        return true;
    }

    @Override // com.google.common.graph.t0
    public boolean addNode(Object obj) {
        Preconditions.checkNotNull(obj, "node");
        if (w(obj)) {
            return false;
        }
        x(obj);
        return true;
    }

    @Override // com.google.common.graph.t0
    public boolean removeEdge(Object obj) {
        Preconditions.checkNotNull(obj, "edge");
        Object objE = this.f27516g.e(obj);
        boolean z10 = false;
        if (objE == null) {
            return false;
        }
        w0 w0Var = (w0) this.f27515f.e(objE);
        Objects.requireNonNull(w0Var);
        w0 w0Var2 = w0Var;
        Object objAdjacentNode = w0Var2.adjacentNode(obj);
        w0 w0Var3 = (w0) this.f27515f.e(objAdjacentNode);
        Objects.requireNonNull(w0Var3);
        w0 w0Var4 = w0Var3;
        w0Var2.removeOutEdge(obj);
        if (allowsSelfLoops() && objE.equals(objAdjacentNode)) {
            z10 = true;
        }
        w0Var4.removeInEdge(obj, z10);
        this.f27516g.i(obj);
        return true;
    }

    @Override // com.google.common.graph.t0
    public boolean removeNode(Object obj) {
        Preconditions.checkNotNull(obj, "node");
        w0 w0Var = (w0) this.f27515f.e(obj);
        if (w0Var == null) {
            return false;
        }
        z5 it = ImmutableList.copyOf((Collection) w0Var.incidentEdges()).iterator();
        while (it.hasNext()) {
            removeEdge(it.next());
        }
        this.f27515f.i(obj);
        return true;
    }

    @Override // com.google.common.graph.t0
    public boolean addEdge(EndpointPair<Object> endpointPair, Object obj) {
        s(endpointPair);
        return addEdge(endpointPair.nodeU(), endpointPair.nodeV(), obj);
    }
}
