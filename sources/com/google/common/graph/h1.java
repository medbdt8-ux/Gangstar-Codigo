package com.google.common.graph;

import com.google.common.collect.HashBiMap;
import com.google.common.collect.ImmutableBiMap;
import java.util.Collections;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes6.dex */
final class h1 extends s {
    h1(Map map) {
        super(map);
    }

    static h1 a() {
        return new h1(HashBiMap.create(2));
    }

    static h1 b(Map map) {
        return new h1(ImmutableBiMap.copyOf(map));
    }

    @Override // com.google.common.graph.s, com.google.common.graph.w0
    public Set<Object> adjacentNodes() {
        return Collections.unmodifiableSet(((com.google.common.collect.k) this.f27591a).values());
    }

    @Override // com.google.common.graph.s, com.google.common.graph.w0
    public Set<Object> edgesConnecting(Object obj) {
        return new c0(((com.google.common.collect.k) this.f27591a).inverse(), obj);
    }
}
