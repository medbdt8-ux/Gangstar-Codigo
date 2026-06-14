package com.google.common.graph;

import com.google.common.collect.HashBiMap;
import com.google.common.collect.ImmutableBiMap;
import java.util.Collections;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes6.dex */
final class b0 extends g {
    b0(Map map, Map map2, int i10) {
        super(map, map2, i10);
    }

    static b0 b() {
        return new b0(HashBiMap.create(2), HashBiMap.create(2), 0);
    }

    static b0 c(Map map, Map map2, int i10) {
        return new b0(ImmutableBiMap.copyOf(map), ImmutableBiMap.copyOf(map2), i10);
    }

    @Override // com.google.common.graph.g, com.google.common.graph.w0
    public Set<Object> edgesConnecting(Object obj) {
        return new c0(((com.google.common.collect.k) this.f27540b).inverse(), obj);
    }

    @Override // com.google.common.graph.g, com.google.common.graph.w0
    public Set<Object> predecessors() {
        return Collections.unmodifiableSet(((com.google.common.collect.k) this.f27539a).values());
    }

    @Override // com.google.common.graph.g, com.google.common.graph.w0
    public Set<Object> successors() {
        return Collections.unmodifiableSet(((com.google.common.collect.k) this.f27540b).values());
    }
}
