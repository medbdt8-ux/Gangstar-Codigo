package com.google.common.graph;

import com.google.common.base.Preconditions;
import java.util.Collections;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes6.dex */
abstract class s implements w0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Map f27591a;

    s(Map map) {
        this.f27591a = (Map) Preconditions.checkNotNull(map);
    }

    @Override // com.google.common.graph.w0
    public void addInEdge(Object obj, Object obj2, boolean z10) {
        if (z10) {
            return;
        }
        addOutEdge(obj, obj2);
    }

    @Override // com.google.common.graph.w0
    public void addOutEdge(Object obj, Object obj2) {
        Preconditions.checkState(this.f27591a.put(obj, obj2) == null);
    }

    @Override // com.google.common.graph.w0
    public Object adjacentNode(Object obj) {
        Object obj2 = this.f27591a.get(obj);
        Objects.requireNonNull(obj2);
        return obj2;
    }

    @Override // com.google.common.graph.w0
    public abstract /* synthetic */ Set adjacentNodes();

    @Override // com.google.common.graph.w0
    public abstract /* synthetic */ Set edgesConnecting(Object obj);

    @Override // com.google.common.graph.w0
    public Set<Object> inEdges() {
        return incidentEdges();
    }

    @Override // com.google.common.graph.w0
    public Set<Object> incidentEdges() {
        return Collections.unmodifiableSet(this.f27591a.keySet());
    }

    @Override // com.google.common.graph.w0
    public Set<Object> outEdges() {
        return incidentEdges();
    }

    @Override // com.google.common.graph.w0
    public Set<Object> predecessors() {
        return adjacentNodes();
    }

    @Override // com.google.common.graph.w0
    public Object removeInEdge(Object obj, boolean z10) {
        if (z10) {
            return null;
        }
        return removeOutEdge(obj);
    }

    @Override // com.google.common.graph.w0
    public Object removeOutEdge(Object obj) {
        Object objRemove = this.f27591a.remove(obj);
        Objects.requireNonNull(objRemove);
        return objRemove;
    }

    @Override // com.google.common.graph.w0
    public Set<Object> successors() {
        return adjacentNodes();
    }
}
