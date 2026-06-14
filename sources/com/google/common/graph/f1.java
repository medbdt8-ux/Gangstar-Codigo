package com.google.common.graph;

import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.Iterators;
import com.google.common.graph.ElementOrder;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes6.dex */
final class f1 implements i0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f27537a;

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f27538a;

        static {
            int[] iArr = new int[ElementOrder.Type.values().length];
            f27538a = iArr;
            try {
                iArr[ElementOrder.Type.UNORDERED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f27538a[ElementOrder.Type.STABLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    private f1(Map map) {
        this.f27537a = (Map) Preconditions.checkNotNull(map);
    }

    static f1 c(ElementOrder elementOrder) {
        int i10 = a.f27538a[elementOrder.type().ordinal()];
        if (i10 == 1) {
            return new f1(new HashMap(2, 1.0f));
        }
        if (i10 == 2) {
            return new f1(new LinkedHashMap(2, 1.0f));
        }
        throw new AssertionError(elementOrder.type());
    }

    static f1 d(Map map) {
        return new f1(ImmutableMap.copyOf(map));
    }

    @Override // com.google.common.graph.i0
    public void addPredecessor(Object obj, Object obj2) {
        addSuccessor(obj, obj2);
    }

    @Override // com.google.common.graph.i0
    public Object addSuccessor(Object obj, Object obj2) {
        return this.f27537a.put(obj, obj2);
    }

    @Override // com.google.common.graph.i0
    public Set<Object> adjacentNodes() {
        return Collections.unmodifiableSet(this.f27537a.keySet());
    }

    @Override // com.google.common.graph.i0
    public Iterator<EndpointPair<Object>> incidentEdgeIterator(final Object obj) {
        return Iterators.transform(this.f27537a.keySet().iterator(), new com.google.common.base.d() { // from class: com.google.common.graph.e1
            @Override // com.google.common.base.d
            public final Object apply(Object obj2) {
                return EndpointPair.unordered(obj, obj2);
            }
        });
    }

    @Override // com.google.common.graph.i0
    public Set<Object> predecessors() {
        return adjacentNodes();
    }

    @Override // com.google.common.graph.i0
    public void removePredecessor(Object obj) {
        removeSuccessor(obj);
    }

    @Override // com.google.common.graph.i0
    public Object removeSuccessor(Object obj) {
        return this.f27537a.remove(obj);
    }

    @Override // com.google.common.graph.i0
    public Set<Object> successors() {
        return adjacentNodes();
    }

    @Override // com.google.common.graph.i0
    public Object value(Object obj) {
        return this.f27537a.get(obj);
    }
}
