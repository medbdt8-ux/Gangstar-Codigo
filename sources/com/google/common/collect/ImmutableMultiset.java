package com.google.common.collect;

import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableCollection;
import com.google.common.collect.q4;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Objects;
import java.util.Set;
import java.util.function.Function;
import java.util.function.ToIntFunction;
import java.util.stream.Collector;

/* JADX INFO: loaded from: classes6.dex */
public abstract class ImmutableMultiset<E> extends ImmutableMultisetGwtSerializationDependencies<E> implements q4 {
    private static final long serialVersionUID = 912559;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private transient ImmutableList f26634b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private transient ImmutableSet f26635c;

    private final class EntrySet extends IndexedImmutableSet<q4.a> {
        private static final long serialVersionUID = 0;

        private EntrySet() {
        }

        private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
            throw new InvalidObjectException("Use EntrySetSerializedForm");
        }

        @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            if (!(obj instanceof q4.a)) {
                return false;
            }
            q4.a aVar = (q4.a) obj;
            return aVar.getCount() > 0 && ImmutableMultiset.this.count(aVar.getElement()) == aVar.getCount();
        }

        @Override // com.google.common.collect.ImmutableSet, java.util.Collection, java.util.Set
        public int hashCode() {
            return ImmutableMultiset.this.hashCode();
        }

        @Override // com.google.common.collect.ImmutableCollection
        boolean isPartialView() {
            return ImmutableMultiset.this.isPartialView();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.IndexedImmutableSet
        /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
        public q4.a get(int i10) {
            return ImmutableMultiset.this.m(i10);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return ImmutableMultiset.this.elementSet().size();
        }

        @Override // com.google.common.collect.IndexedImmutableSet, com.google.common.collect.ImmutableSet, com.google.common.collect.ImmutableCollection
        Object writeReplace() {
            return new EntrySetSerializedForm(ImmutableMultiset.this);
        }

        /* synthetic */ EntrySet(ImmutableMultiset immutableMultiset, a aVar) {
            this();
        }
    }

    static class EntrySetSerializedForm<E> implements Serializable {
        final ImmutableMultiset<E> multiset;

        EntrySetSerializedForm(ImmutableMultiset immutableMultiset) {
            this.multiset = immutableMultiset;
        }

        Object readResolve() {
            return this.multiset.entrySet();
        }
    }

    class a extends z5 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f26636a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f26637b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Iterator f26638c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ ImmutableMultiset f26639e;

        a(ImmutableMultiset immutableMultiset, Iterator it) {
            this.f26638c = it;
            this.f26639e = immutableMultiset;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f26636a > 0 || this.f26638c.hasNext();
        }

        @Override // java.util.Iterator
        public E next() {
            if (this.f26636a <= 0) {
                q4.a aVar = (q4.a) this.f26638c.next();
                this.f26637b = aVar.getElement();
                this.f26636a = aVar.getCount();
            }
            this.f26636a--;
            E e10 = (E) this.f26637b;
            Objects.requireNonNull(e10);
            return e10;
        }
    }

    public static class b extends ImmutableCollection.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        s4 f26640a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        boolean f26641b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f26642c;

        public b() {
            this(4);
        }

        static s4 b(Iterable iterable) {
            if (iterable instanceof RegularImmutableMultiset) {
                return ((RegularImmutableMultiset) iterable).f27059e;
            }
            if (iterable instanceof AbstractMapBasedMultiset) {
                return ((AbstractMapBasedMultiset) iterable).f26415c;
            }
            return null;
        }

        @Override // com.google.common.collect.ImmutableCollection.b
        public /* bridge */ /* synthetic */ ImmutableCollection.b addAll(Iterable iterable) {
            return addAll((Iterable<Object>) iterable);
        }

        public b addCopies(Object obj, int i10) {
            Objects.requireNonNull(this.f26640a);
            if (i10 == 0) {
                return this;
            }
            if (this.f26641b) {
                this.f26640a = new s4(this.f26640a);
                this.f26642c = false;
            }
            this.f26641b = false;
            Preconditions.checkNotNull(obj);
            s4 s4Var = this.f26640a;
            s4Var.put(obj, i10 + s4Var.get(obj));
            return this;
        }

        public b setCount(Object obj, int i10) {
            Objects.requireNonNull(this.f26640a);
            if (i10 == 0 && !this.f26642c) {
                this.f26640a = new t4(this.f26640a);
                this.f26642c = true;
            } else if (this.f26641b) {
                this.f26640a = new s4(this.f26640a);
                this.f26642c = false;
            }
            this.f26641b = false;
            Preconditions.checkNotNull(obj);
            if (i10 == 0) {
                this.f26640a.remove(obj);
            } else {
                this.f26640a.put(Preconditions.checkNotNull(obj), i10);
            }
            return this;
        }

        b(int i10) {
            this.f26641b = false;
            this.f26642c = false;
            this.f26640a = s4.b(i10);
        }

        @Override // com.google.common.collect.ImmutableCollection.b
        public /* bridge */ /* synthetic */ ImmutableCollection.b addAll(Iterator it) {
            return addAll((Iterator<Object>) it);
        }

        @Override // com.google.common.collect.ImmutableCollection.b
        public ImmutableMultiset<Object> build() {
            Objects.requireNonNull(this.f26640a);
            if (this.f26640a.y() == 0) {
                return ImmutableMultiset.of();
            }
            if (this.f26642c) {
                this.f26640a = new s4(this.f26640a);
                this.f26642c = false;
            }
            this.f26641b = true;
            return new RegularImmutableMultiset(this.f26640a);
        }

        @Override // com.google.common.collect.ImmutableCollection.b
        public b add(Object obj) {
            return addCopies(obj, 1);
        }

        @Override // com.google.common.collect.ImmutableCollection.b
        public b addAll(Iterable<Object> iterable) {
            Objects.requireNonNull(this.f26640a);
            if (iterable instanceof q4) {
                q4 q4VarD = Multisets.d(iterable);
                s4 s4VarB = b(q4VarD);
                if (s4VarB != null) {
                    s4 s4Var = this.f26640a;
                    s4Var.c(Math.max(s4Var.y(), s4VarB.y()));
                    for (int iD = s4VarB.d(); iD >= 0; iD = s4VarB.q(iD)) {
                        addCopies(s4VarB.g(iD), s4VarB.i(iD));
                    }
                } else {
                    Set<q4.a> setEntrySet = q4VarD.entrySet();
                    s4 s4Var2 = this.f26640a;
                    s4Var2.c(Math.max(s4Var2.y(), setEntrySet.size()));
                    for (q4.a aVar : q4VarD.entrySet()) {
                        addCopies(aVar.getElement(), aVar.getCount());
                    }
                }
            } else {
                super.addAll(iterable);
            }
            return this;
        }

        @Override // com.google.common.collect.ImmutableCollection.b
        public b add(Object... objArr) {
            super.add(objArr);
            return this;
        }

        b(boolean z10) {
            this.f26641b = false;
            this.f26642c = false;
            this.f26640a = null;
        }

        @Override // com.google.common.collect.ImmutableCollection.b
        public b addAll(Iterator<Object> it) {
            super.addAll(it);
            return this;
        }
    }

    ImmutableMultiset() {
    }

    public static <E> b builder() {
        return new b();
    }

    public static <E> ImmutableMultiset<E> copyOf(E[] eArr) {
        return j(eArr);
    }

    private static ImmutableMultiset j(Object... objArr) {
        return new b().add(objArr).build();
    }

    static ImmutableMultiset k(Collection collection) {
        b bVar = new b(collection.size());
        Iterator<E> it = collection.iterator();
        while (it.hasNext()) {
            q4.a aVar = (q4.a) it.next();
            bVar.addCopies(aVar.getElement(), aVar.getCount());
        }
        return bVar.build();
    }

    private ImmutableSet l() {
        return isEmpty() ? ImmutableSet.of() : new EntrySet(this, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int n(Object obj) {
        return 1;
    }

    public static <E> ImmutableMultiset<E> of() {
        return RegularImmutableMultiset.f27058h;
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    public static <E> Collector<E, ?, ImmutableMultiset<E>> toImmutableMultiset() {
        return j2.r0(Function.identity(), new ToIntFunction() { // from class: com.google.common.collect.t3
            @Override // java.util.function.ToIntFunction
            public final int applyAsInt(Object obj) {
                return ImmutableMultiset.n(obj);
            }
        });
    }

    @Override // com.google.common.collect.ImmutableCollection
    int a(Object[] objArr, int i10) {
        z5 it = entrySet().iterator();
        while (it.hasNext()) {
            q4.a aVar = (q4.a) it.next();
            Arrays.fill(objArr, i10, aVar.getCount() + i10, aVar.getElement());
            i10 += aVar.getCount();
        }
        return i10;
    }

    @Override // com.google.common.collect.q4
    @Deprecated
    public final int add(E e10, int i10) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.ImmutableCollection
    public ImmutableList<E> asList() {
        ImmutableList<E> immutableList = this.f26634b;
        if (immutableList != null) {
            return immutableList;
        }
        ImmutableList<E> immutableListAsList = super.asList();
        this.f26634b = immutableListAsList;
        return immutableListAsList;
    }

    @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        return count(obj) > 0;
    }

    public abstract /* synthetic */ int count(Object obj);

    @Override // com.google.common.collect.q4
    public abstract ImmutableSet<E> elementSet();

    @Override // java.util.Collection, com.google.common.collect.q4
    public boolean equals(Object obj) {
        return Multisets.f(this, obj);
    }

    @Override // java.util.Collection, com.google.common.collect.q4
    public int hashCode() {
        return Sets.b(entrySet());
    }

    abstract q4.a m(int i10);

    @Override // com.google.common.collect.q4
    @Deprecated
    public final int remove(Object obj, int i10) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.q4
    @Deprecated
    public final int setCount(E e10, int i10) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, com.google.common.collect.q4
    public String toString() {
        return entrySet().toString();
    }

    @Override // com.google.common.collect.ImmutableCollection
    abstract Object writeReplace();

    public static <E> ImmutableMultiset<E> copyOf(Iterable<? extends E> iterable) {
        if (iterable instanceof ImmutableMultiset) {
            ImmutableMultiset<E> immutableMultiset = (ImmutableMultiset) iterable;
            if (!immutableMultiset.isPartialView()) {
                return immutableMultiset;
            }
        }
        b bVar = new b(Multisets.g(iterable));
        bVar.addAll((Iterable<Object>) iterable);
        return (ImmutableMultiset<E>) bVar.build();
    }

    public static <E> ImmutableMultiset<E> of(E e10) {
        return j(e10);
    }

    public static <T, E> Collector<T, ?, ImmutableMultiset<E>> toImmutableMultiset(Function<? super T, ? extends E> function, ToIntFunction<? super T> toIntFunction) {
        return j2.r0(function, toIntFunction);
    }

    @Override // com.google.common.collect.q4
    public ImmutableSet<q4.a> entrySet() {
        ImmutableSet<q4.a> immutableSet = this.f26635c;
        if (immutableSet != null) {
            return immutableSet;
        }
        ImmutableSet<q4.a> immutableSetL = l();
        this.f26635c = immutableSetL;
        return immutableSetL;
    }

    @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet, com.google.common.collect.c5
    public z5 iterator() {
        return new a(this, entrySet().iterator());
    }

    @Override // com.google.common.collect.q4
    @Deprecated
    public final boolean setCount(E e10, int i10, int i11) {
        throw new UnsupportedOperationException();
    }

    public static <E> ImmutableMultiset<E> of(E e10, E e11) {
        return j(e10, e11);
    }

    public static <E> ImmutableMultiset<E> of(E e10, E e11, E e12) {
        return j(e10, e11, e12);
    }

    public static <E> ImmutableMultiset<E> of(E e10, E e11, E e12, E e13) {
        return j(e10, e11, e12, e13);
    }

    public static <E> ImmutableMultiset<E> of(E e10, E e11, E e12, E e13, E e14) {
        return j(e10, e11, e12, e13, e14);
    }

    public static <E> ImmutableMultiset<E> of(E e10, E e11, E e12, E e13, E e14, E e15, E... eArr) {
        return (ImmutableMultiset<E>) new b().add((Object) e10).add((Object) e11).add((Object) e12).add((Object) e13).add((Object) e14).add((Object) e15).add((Object[]) eArr).build();
    }

    public static <E> ImmutableMultiset<E> copyOf(Iterator<? extends E> it) {
        return (ImmutableMultiset<E>) new b().addAll((Iterator<Object>) it).build();
    }
}
