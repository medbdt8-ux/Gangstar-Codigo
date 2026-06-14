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
final class a0 extends g {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private transient Reference f27504d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private transient Reference f27505e;

    class a extends r0 {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Object f27506c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ a0 f27507e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(a0 a0Var, Map map, Object obj, Object obj2) {
            super(map, obj);
            this.f27506c = obj2;
            this.f27507e = a0Var;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return this.f27507e.g().count(this.f27506c);
        }
    }

    private a0(Map map, Map map2, int i10) {
        super(map, map2, i10);
    }

    private static Object c(Reference reference) {
        if (reference == null) {
            return null;
        }
        return reference.get();
    }

    static a0 d() {
        return new a0(new HashMap(2, 1.0f), new HashMap(2, 1.0f), 0);
    }

    static a0 e(Map map, Map map2, int i10) {
        return new a0(ImmutableMap.copyOf(map), ImmutableMap.copyOf(map2), i10);
    }

    private q4 f() {
        q4 q4Var = (q4) c(this.f27504d);
        if (q4Var != null) {
            return q4Var;
        }
        HashMultiset hashMultisetCreate = HashMultiset.create(this.f27539a.values());
        this.f27504d = new SoftReference(hashMultisetCreate);
        return hashMultisetCreate;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public q4 g() {
        q4 q4Var = (q4) c(this.f27505e);
        if (q4Var != null) {
            return q4Var;
        }
        HashMultiset hashMultisetCreate = HashMultiset.create(this.f27540b.values());
        this.f27505e = new SoftReference(hashMultisetCreate);
        return hashMultisetCreate;
    }

    @Override // com.google.common.graph.g, com.google.common.graph.w0
    public void addInEdge(Object obj, Object obj2, boolean z10) {
        super.addInEdge(obj, obj2, z10);
        q4 q4Var = (q4) c(this.f27504d);
        if (q4Var != null) {
            Preconditions.checkState(q4Var.add(obj2));
        }
    }

    @Override // com.google.common.graph.g, com.google.common.graph.w0
    public void addOutEdge(Object obj, Object obj2) {
        super.addOutEdge(obj, obj2);
        q4 q4Var = (q4) c(this.f27505e);
        if (q4Var != null) {
            Preconditions.checkState(q4Var.add(obj2));
        }
    }

    @Override // com.google.common.graph.g, com.google.common.graph.w0
    public Set<Object> edgesConnecting(Object obj) {
        return new a(this, this.f27540b, obj, obj);
    }

    @Override // com.google.common.graph.g, com.google.common.graph.w0
    public Set<Object> predecessors() {
        return Collections.unmodifiableSet(f().elementSet());
    }

    @Override // com.google.common.graph.g, com.google.common.graph.w0
    public Object removeInEdge(Object obj, boolean z10) {
        Object objRemoveInEdge = super.removeInEdge(obj, z10);
        q4 q4Var = (q4) c(this.f27504d);
        if (q4Var != null) {
            Preconditions.checkState(q4Var.remove(objRemoveInEdge));
        }
        return objRemoveInEdge;
    }

    @Override // com.google.common.graph.g, com.google.common.graph.w0
    public Object removeOutEdge(Object obj) {
        Object objRemoveOutEdge = super.removeOutEdge(obj);
        q4 q4Var = (q4) c(this.f27505e);
        if (q4Var != null) {
            Preconditions.checkState(q4Var.remove(objRemoveOutEdge));
        }
        return objRemoveOutEdge;
    }

    @Override // com.google.common.graph.g, com.google.common.graph.w0
    public Set<Object> successors() {
        return Collections.unmodifiableSet(g().elementSet());
    }
}
