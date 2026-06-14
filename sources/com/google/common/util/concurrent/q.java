package com.google.common.util.concurrent;

import com.google.common.collect.ImmutableCollection;
import com.google.common.collect.Lists;
import com.google.common.util.concurrent.AggregateFuture;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
abstract class q extends AggregateFuture {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private List f28409q;

    static final class a extends q {
        a(ImmutableCollection immutableCollection, boolean z10) {
            super(immutableCollection, z10);
            R();
        }

        @Override // com.google.common.util.concurrent.q
        public /* bridge */ /* synthetic */ Object combine(List list) {
            return combine((List<b>) list);
        }

        @Override // com.google.common.util.concurrent.q
        public List<Object> combine(List<b> list) {
            ArrayList arrayListNewArrayListWithCapacity = Lists.newArrayListWithCapacity(list.size());
            Iterator<b> it = list.iterator();
            while (it.hasNext()) {
                b next = it.next();
                arrayListNewArrayListWithCapacity.add(next != null ? next.f28410a : null);
            }
            return Collections.unmodifiableList(arrayListNewArrayListWithCapacity);
        }
    }

    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Object f28410a;

        b(Object obj) {
            this.f28410a = obj;
        }
    }

    q(ImmutableCollection immutableCollection, boolean z10) {
        super(immutableCollection, z10, true);
        List listEmptyList = immutableCollection.isEmpty() ? Collections.emptyList() : Lists.newArrayListWithCapacity(immutableCollection.size());
        for (int i10 = 0; i10 < immutableCollection.size(); i10++) {
            listEmptyList.add(null);
        }
        this.f28409q = listEmptyList;
    }

    @Override // com.google.common.util.concurrent.AggregateFuture
    final void M(int i10, Object obj) {
        List list = this.f28409q;
        if (list != null) {
            list.set(i10, new b(obj));
        }
    }

    @Override // com.google.common.util.concurrent.AggregateFuture
    final void P() {
        List list = this.f28409q;
        if (list != null) {
            set(combine(list));
        }
    }

    @Override // com.google.common.util.concurrent.AggregateFuture
    void X(AggregateFuture.ReleaseResourcesReason releaseResourcesReason) {
        super.X(releaseResourcesReason);
        this.f28409q = null;
    }

    abstract Object combine(List list);
}
