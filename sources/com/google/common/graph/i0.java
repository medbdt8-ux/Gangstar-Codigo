package com.google.common.graph;

import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes6.dex */
interface i0 {
    void addPredecessor(Object obj, Object obj2);

    Object addSuccessor(Object obj, Object obj2);

    Set<Object> adjacentNodes();

    Iterator<EndpointPair<Object>> incidentEdgeIterator(Object obj);

    Set<Object> predecessors();

    void removePredecessor(Object obj);

    Object removeSuccessor(Object obj);

    Set<Object> successors();

    Object value(Object obj);
}
