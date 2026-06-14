package com.google.common.graph;

import com.google.common.base.Preconditions;
import com.google.common.collect.AbstractIterator;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.Sets;
import java.util.Iterator;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes6.dex */
abstract class d0 extends AbstractIterator {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final v f27529c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Iterator f27530e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    Object f27531f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    Iterator f27532g;

    private static final class b extends d0 {
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.common.collect.AbstractIterator
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public EndpointPair computeNext() {
            while (!this.f27532g.hasNext()) {
                if (!c()) {
                    return (EndpointPair) a();
                }
            }
            Object obj = this.f27531f;
            Objects.requireNonNull(obj);
            return EndpointPair.ordered(obj, this.f27532g.next());
        }

        private b(v vVar) {
            super(vVar);
        }
    }

    private static final class c extends d0 {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private Set f27533h;

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.common.collect.AbstractIterator
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public EndpointPair computeNext() {
            do {
                Objects.requireNonNull(this.f27533h);
                while (this.f27532g.hasNext()) {
                    Object next = this.f27532g.next();
                    if (!this.f27533h.contains(next)) {
                        Object obj = this.f27531f;
                        Objects.requireNonNull(obj);
                        return EndpointPair.unordered(obj, next);
                    }
                }
                this.f27533h.add(this.f27531f);
            } while (c());
            this.f27533h = null;
            return (EndpointPair) a();
        }

        private c(v vVar) {
            super(vVar);
            this.f27533h = Sets.newHashSetWithExpectedSize(vVar.nodes().size() + 1);
        }
    }

    static d0 d(v vVar) {
        return vVar.isDirected() ? new b(vVar) : new c(vVar);
    }

    final boolean c() {
        Preconditions.checkState(!this.f27532g.hasNext());
        if (!this.f27530e.hasNext()) {
            return false;
        }
        Object next = this.f27530e.next();
        this.f27531f = next;
        this.f27532g = this.f27529c.successors(next).iterator();
        return true;
    }

    private d0(v vVar) {
        this.f27531f = null;
        this.f27532g = ImmutableSet.of().iterator();
        this.f27529c = vVar;
        this.f27530e = vVar.nodes().iterator();
    }
}
