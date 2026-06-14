package com.google.common.collect;

import com.google.common.collect.ImmutableMultiset;
import com.google.common.collect.q4;
import com.google.common.primitives.Ints;
import java.io.Serializable;

/* JADX INFO: loaded from: classes6.dex */
class RegularImmutableMultiset<E> extends ImmutableMultiset<E> {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    static final RegularImmutableMultiset f27058h = new RegularImmutableMultiset(s4.a());

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final transient s4 f27059e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final transient int f27060f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private transient ImmutableSet f27061g;

    private final class ElementSet extends IndexedImmutableSet<E> {
        private ElementSet() {
        }

        @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return RegularImmutableMultiset.this.contains(obj);
        }

        @Override // com.google.common.collect.IndexedImmutableSet
        Object get(int i10) {
            return RegularImmutableMultiset.this.f27059e.g(i10);
        }

        @Override // com.google.common.collect.ImmutableCollection
        boolean isPartialView() {
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return RegularImmutableMultiset.this.f27059e.y();
        }

        @Override // com.google.common.collect.IndexedImmutableSet, com.google.common.collect.ImmutableSet, com.google.common.collect.ImmutableCollection
        Object writeReplace() {
            return super.writeReplace();
        }
    }

    private static class SerializedForm implements Serializable {
        private static final long serialVersionUID = 0;
        final int[] counts;
        final Object[] elements;

        SerializedForm(q4 q4Var) {
            int size = q4Var.entrySet().size();
            this.elements = new Object[size];
            this.counts = new int[size];
            int i10 = 0;
            for (q4.a aVar : q4Var.entrySet()) {
                this.elements[i10] = aVar.getElement();
                this.counts[i10] = aVar.getCount();
                i10++;
            }
        }

        Object readResolve() {
            ImmutableMultiset.b bVar = new ImmutableMultiset.b(this.elements.length);
            int i10 = 0;
            while (true) {
                Object[] objArr = this.elements;
                if (i10 >= objArr.length) {
                    return bVar.build();
                }
                bVar.addCopies(objArr[i10], this.counts[i10]);
                i10++;
            }
        }
    }

    RegularImmutableMultiset(s4 s4Var) {
        this.f27059e = s4Var;
        long jI = 0;
        for (int i10 = 0; i10 < s4Var.y(); i10++) {
            jI += (long) s4Var.i(i10);
        }
        this.f27060f = Ints.saturatedCast(jI);
    }

    @Override // com.google.common.collect.ImmutableMultiset, com.google.common.collect.q4
    public int count(Object obj) {
        return this.f27059e.get(obj);
    }

    @Override // com.google.common.collect.ImmutableCollection
    boolean isPartialView() {
        return false;
    }

    @Override // com.google.common.collect.ImmutableMultiset
    q4.a m(int i10) {
        return this.f27059e.e(i10);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, com.google.common.collect.q4
    public int size() {
        return this.f27060f;
    }

    @Override // com.google.common.collect.ImmutableMultiset, com.google.common.collect.ImmutableCollection
    Object writeReplace() {
        return new SerializedForm(this);
    }

    @Override // com.google.common.collect.ImmutableMultiset, com.google.common.collect.q4
    public ImmutableSet<E> elementSet() {
        ImmutableSet<E> immutableSet = this.f27061g;
        if (immutableSet != null) {
            return immutableSet;
        }
        ElementSet elementSet = new ElementSet();
        this.f27061g = elementSet;
        return elementSet;
    }
}
