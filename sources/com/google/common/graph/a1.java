package com.google.common.graph;

import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.z5;
import java.util.Collection;
import java.util.Objects;

/* JADX INFO: loaded from: classes6.dex */
final class a1 extends c1 implements u0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final ElementOrder f27508f;

    a1(i iVar) {
        super(iVar);
        this.f27508f = iVar.f27549d.a();
    }

    private i0 p(Object obj) {
        i0 i0VarQ = q();
        Preconditions.checkState(this.f27524d.h(obj, i0VarQ) == null);
        return i0VarQ;
    }

    private i0 q() {
        return isDirected() ? z.o(this.f27508f) : f1.c(this.f27508f);
    }

    @Override // com.google.common.graph.u0
    public boolean addNode(Object obj) {
        Preconditions.checkNotNull(obj, "node");
        if (m(obj)) {
            return false;
        }
        p(obj);
        return true;
    }

    @Override // com.google.common.graph.u, com.google.common.graph.c, com.google.common.graph.v, com.google.common.graph.h0
    public ElementOrder<Object> incidentEdgeOrder() {
        return this.f27508f;
    }

    @Override // com.google.common.graph.u0
    public Object putEdgeValue(Object obj, Object obj2, Object obj3) {
        Preconditions.checkNotNull(obj, "nodeU");
        Preconditions.checkNotNull(obj2, "nodeV");
        Preconditions.checkNotNull(obj3, "value");
        if (!allowsSelfLoops()) {
            Preconditions.checkArgument(!obj.equals(obj2), "Cannot add self-loop edge on node %s, as self-loops are not allowed. To construct a graph that allows self-loops, call allowsSelfLoops(true) on the Builder.", obj);
        }
        i0 i0VarP = (i0) this.f27524d.e(obj);
        if (i0VarP == null) {
            i0VarP = p(obj);
        }
        Object objAddSuccessor = i0VarP.addSuccessor(obj2, obj3);
        i0 i0VarP2 = (i0) this.f27524d.e(obj2);
        if (i0VarP2 == null) {
            i0VarP2 = p(obj2);
        }
        i0VarP2.addPredecessor(obj, obj3);
        if (objAddSuccessor == null) {
            long j10 = this.f27525e + 1;
            this.f27525e = j10;
            Graphs.e(j10);
        }
        return objAddSuccessor;
    }

    @Override // com.google.common.graph.u0
    public Object removeEdge(Object obj, Object obj2) {
        Preconditions.checkNotNull(obj, "nodeU");
        Preconditions.checkNotNull(obj2, "nodeV");
        i0 i0Var = (i0) this.f27524d.e(obj);
        i0 i0Var2 = (i0) this.f27524d.e(obj2);
        if (i0Var == null || i0Var2 == null) {
            return null;
        }
        Object objRemoveSuccessor = i0Var.removeSuccessor(obj2);
        if (objRemoveSuccessor != null) {
            i0Var2.removePredecessor(obj);
            long j10 = this.f27525e - 1;
            this.f27525e = j10;
            Graphs.c(j10);
        }
        return objRemoveSuccessor;
    }

    @Override // com.google.common.graph.u0
    public boolean removeNode(Object obj) {
        Preconditions.checkNotNull(obj, "node");
        i0 i0Var = (i0) this.f27524d.e(obj);
        if (i0Var == null) {
            return false;
        }
        if (allowsSelfLoops() && i0Var.removeSuccessor(obj) != null) {
            i0Var.removePredecessor(obj);
            this.f27525e--;
        }
        z5 it = ImmutableList.copyOf((Collection) i0Var.successors()).iterator();
        while (it.hasNext()) {
            Object next = it.next();
            i0 i0Var2 = (i0) this.f27524d.g(next);
            Objects.requireNonNull(i0Var2);
            i0Var2.removePredecessor(obj);
            Objects.requireNonNull(i0Var.removeSuccessor(next));
            this.f27525e--;
        }
        if (isDirected()) {
            z5 it2 = ImmutableList.copyOf((Collection) i0Var.predecessors()).iterator();
            while (it2.hasNext()) {
                Object next2 = it2.next();
                i0 i0Var3 = (i0) this.f27524d.g(next2);
                Objects.requireNonNull(i0Var3);
                Preconditions.checkState(i0Var3.removeSuccessor(obj) != null);
                i0Var.removePredecessor(next2);
                this.f27525e--;
            }
        }
        this.f27524d.i(obj);
        Graphs.c(this.f27525e);
        return true;
    }

    @Override // com.google.common.graph.u0
    public Object removeEdge(EndpointPair<Object> endpointPair) {
        h(endpointPair);
        return removeEdge(endpointPair.nodeU(), endpointPair.nodeV());
    }

    @Override // com.google.common.graph.u0
    public Object putEdgeValue(EndpointPair<Object> endpointPair, Object obj) {
        h(endpointPair);
        return putEdgeValue(endpointPair.nodeU(), endpointPair.nodeV(), obj);
    }
}
