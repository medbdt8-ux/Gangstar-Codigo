package com.google.common.graph;

import com.google.common.base.Preconditions;
import com.google.common.collect.z5;
import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes6.dex */
class p0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f27572a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile transient Map.Entry f27573b;

    class a extends AbstractSet {

        /* JADX INFO: renamed from: com.google.common.graph.p0$a$a, reason: collision with other inner class name */
        class C0363a extends z5 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Iterator f27575a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ a f27576b;

            C0363a(a aVar, Iterator it) {
                this.f27575a = it;
                this.f27576b = aVar;
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.f27575a.hasNext();
            }

            @Override // java.util.Iterator
            public Object next() {
                Map.Entry entry = (Map.Entry) this.f27575a.next();
                p0.this.f27573b = entry;
                return entry.getKey();
            }
        }

        a() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return p0.this.d(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return p0.this.f27572a.size();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public z5 iterator() {
            return new C0363a(this, p0.this.f27572a.entrySet().iterator());
        }
    }

    p0(Map map) {
        this.f27572a = (Map) Preconditions.checkNotNull(map);
    }

    void c() {
        this.f27573b = null;
    }

    final boolean d(Object obj) {
        return f(obj) != null || this.f27572a.containsKey(obj);
    }

    Object e(Object obj) {
        Preconditions.checkNotNull(obj);
        Object objF = f(obj);
        return objF == null ? g(obj) : objF;
    }

    Object f(Object obj) {
        Map.Entry entry = this.f27573b;
        if (entry == null || entry.getKey() != obj) {
            return null;
        }
        return entry.getValue();
    }

    final Object g(Object obj) {
        Preconditions.checkNotNull(obj);
        return this.f27572a.get(obj);
    }

    final Object h(Object obj, Object obj2) {
        Preconditions.checkNotNull(obj);
        Preconditions.checkNotNull(obj2);
        c();
        return this.f27572a.put(obj, obj2);
    }

    final Object i(Object obj) {
        Preconditions.checkNotNull(obj);
        c();
        return this.f27572a.remove(obj);
    }

    final Set j() {
        return new a();
    }
}
