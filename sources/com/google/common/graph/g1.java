package com.google.common.graph;

import com.google.common.base.Preconditions;
import com.google.common.collect.HashMultiset;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.q4;
import java.lang.ref.Reference;
import java.lang.ref.SoftReference;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes6.dex */
final class g1 extends s {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private transient Reference f27543b;

    class a extends r0 {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Object f27544c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ g1 f27545e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(g1 g1Var, Map map, Object obj, Object obj2) {
            super(map, obj);
            this.f27544c = obj2;
            this.f27545e = g1Var;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return this.f27545e.b().count(this.f27544c);
        }
    }

    private g1(Map map) {
        super(map);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public q4 b() {
        q4 q4Var = (q4) c(this.f27543b);
        if (q4Var != null) {
            return q4Var;
        }
        HashMultiset hashMultisetCreate = HashMultiset.create(this.f27591a.values());
        this.f27543b = new SoftReference(hashMultisetCreate);
        return hashMultisetCreate;
    }

    private static Object c(Reference reference) {
        if (reference == null) {
            return null;
        }
        return reference.get();
    }

    static g1 d() {
        return new g1(new HashMap(2, 1.0f));
    }

    static g1 e(Map map) {
        return new g1(ImmutableMap.copyOf(map));
    }

    @Override // com.google.common.graph.s, com.google.common.graph.w0
    public void addInEdge(Object obj, Object obj2, boolean z10) {
        if (z10) {
            return;
        }
        addOutEdge(obj, obj2);
    }

    @Override // com.google.common.graph.s, com.google.common.graph.w0
    public void addOutEdge(Object obj, Object obj2) {
        super.addOutEdge(obj, obj2);
        q4 q4Var = (q4) c(this.f27543b);
        if (q4Var != null) {
            Preconditions.checkState(q4Var.add(obj2));
        }
    }

    @Override // com.google.common.graph.s, com.google.common.graph.w0
    public Set<Object> adjacentNodes() {
        return Collections.unmodifiableSet(b().elementSet());
    }

    @Override // com.google.common.graph.s, com.google.common.graph.w0
    public Set<Object> edgesConnecting(Object obj) {
        return new a(this, this.f27591a, obj, obj);
    }

    @Override // com.google.common.graph.s, com.google.common.graph.w0
    public Object removeInEdge(Object obj, boolean z10) {
        if (z10) {
            return null;
        }
        return removeOutEdge(obj);
    }

    @Override // com.google.common.graph.s, com.google.common.graph.w0
    public Object removeOutEdge(Object obj) {
        Object objRemoveOutEdge = super.removeOutEdge(obj);
        q4 q4Var = (q4) c(this.f27543b);
        if (q4Var != null) {
            Preconditions.checkState(q4Var.remove(objRemoveOutEdge));
        }
        return objRemoveOutEdge;
    }
}
