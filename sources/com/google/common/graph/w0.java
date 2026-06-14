package com.google.common.graph;

import java.util.Set;

/* JADX INFO: loaded from: classes6.dex */
interface w0 {
    void addInEdge(Object obj, Object obj2, boolean z10);

    void addOutEdge(Object obj, Object obj2);

    Object adjacentNode(Object obj);

    Set<Object> adjacentNodes();

    Set<Object> edgesConnecting(Object obj);

    Set<Object> inEdges();

    Set<Object> incidentEdges();

    Set<Object> outEdges();

    Set<Object> predecessors();

    Object removeInEdge(Object obj, boolean z10);

    Object removeOutEdge(Object obj);

    Set<Object> successors();
}
