package com.google.common.graph;

import com.google.common.base.Preconditions;
import com.google.common.collect.AbstractIterator;
import com.google.common.collect.z5;
import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
abstract class r0 extends AbstractSet {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f27587a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f27588b;

    class a extends AbstractIterator {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Iterator f27589c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ r0 f27590e;

        a(r0 r0Var, Iterator it) {
            this.f27589c = it;
            this.f27590e = r0Var;
        }

        @Override // com.google.common.collect.AbstractIterator
        protected Object computeNext() {
            while (this.f27589c.hasNext()) {
                Map.Entry entry = (Map.Entry) this.f27589c.next();
                if (this.f27590e.f27588b.equals(entry.getValue())) {
                    return entry.getKey();
                }
            }
            return a();
        }
    }

    r0(Map map, Object obj) {
        this.f27587a = (Map) Preconditions.checkNotNull(map);
        this.f27588b = Preconditions.checkNotNull(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        return this.f27588b.equals(this.f27587a.get(obj));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public z5 iterator() {
        return new a(this, this.f27587a.entrySet().iterator());
    }
}
