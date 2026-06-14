package com.google.common.collect;

import com.google.common.base.Preconditions;
import com.google.common.collect.g5;
import com.google.common.collect.q4;
import java.util.Comparator;
import java.util.Iterator;
import java.util.NavigableSet;

/* JADX INFO: loaded from: classes6.dex */
abstract class h extends d implements e5 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private transient e5 f27329c;
    final Comparator<Object> comparator;

    class a extends s2 {
        a() {
        }

        @Override // com.google.common.collect.s2, com.google.common.collect.d3, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Object> iterator() {
            return h.this.descendingIterator();
        }

        @Override // com.google.common.collect.s2
        Iterator l() {
            return h.this.l();
        }

        @Override // com.google.common.collect.s2
        e5 m() {
            return h.this;
        }
    }

    h() {
        this(Ordering.natural());
    }

    public Comparator<Object> comparator() {
        return this.comparator;
    }

    @Override // com.google.common.collect.d, com.google.common.collect.q4
    public abstract /* synthetic */ int count(Object obj);

    Iterator descendingIterator() {
        return Multisets.h(descendingMultiset());
    }

    public e5 descendingMultiset() {
        e5 e5Var = this.f27329c;
        if (e5Var != null) {
            return e5Var;
        }
        e5 e5VarJ = j();
        this.f27329c = e5VarJ;
        return e5VarJ;
    }

    public q4.a firstEntry() {
        Iterator itI = i();
        if (itI.hasNext()) {
            return (q4.a) itI.next();
        }
        return null;
    }

    public abstract /* synthetic */ e5 headMultiset(Object obj, BoundType boundType);

    e5 j() {
        return new a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.common.collect.d
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public NavigableSet d() {
        return new g5.b(this);
    }

    abstract Iterator l();

    public q4.a lastEntry() {
        Iterator itL = l();
        if (itL.hasNext()) {
            return (q4.a) itL.next();
        }
        return null;
    }

    public q4.a pollFirstEntry() {
        Iterator itI = i();
        if (!itI.hasNext()) {
            return null;
        }
        q4.a aVar = (q4.a) itI.next();
        q4.a aVarImmutableEntry = Multisets.immutableEntry(aVar.getElement(), aVar.getCount());
        itI.remove();
        return aVarImmutableEntry;
    }

    public q4.a pollLastEntry() {
        Iterator itL = l();
        if (!itL.hasNext()) {
            return null;
        }
        q4.a aVar = (q4.a) itL.next();
        q4.a aVarImmutableEntry = Multisets.immutableEntry(aVar.getElement(), aVar.getCount());
        itL.remove();
        return aVarImmutableEntry;
    }

    public e5 subMultiset(Object obj, BoundType boundType, Object obj2, BoundType boundType2) {
        Preconditions.checkNotNull(boundType);
        Preconditions.checkNotNull(boundType2);
        return tailMultiset(obj, boundType).headMultiset(obj2, boundType2);
    }

    public abstract /* synthetic */ e5 tailMultiset(Object obj, BoundType boundType);

    h(Comparator comparator) {
        this.comparator = (Comparator) Preconditions.checkNotNull(comparator);
    }

    @Override // com.google.common.collect.d, com.google.common.collect.q4
    public NavigableSet<Object> elementSet() {
        return (NavigableSet) super.elementSet();
    }
}
