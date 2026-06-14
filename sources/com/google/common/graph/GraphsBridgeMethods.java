package com.google.common.graph;

import java.util.Set;

/* JADX INFO: loaded from: classes6.dex */
abstract class GraphsBridgeMethods {
    public static <N> Set<N> reachableNodes(h0 h0Var, N n10) {
        return Graphs.reachableNodes(h0Var, (Object) n10);
    }

    public static <N> h0 transitiveClosure(h0 h0Var) {
        return Graphs.transitiveClosure(h0Var);
    }
}
