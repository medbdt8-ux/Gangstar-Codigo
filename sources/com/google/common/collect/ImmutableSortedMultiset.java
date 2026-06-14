package com.google.common.collect;

import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableCollection;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMultiset;
import com.google.common.collect.q4;
import com.google.common.math.IntMath;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.function.BiConsumer;
import java.util.function.BinaryOperator;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.function.ToIntFunction;
import java.util.stream.Collector;

/* JADX INFO: loaded from: classes6.dex */
public abstract class ImmutableSortedMultiset<E> extends ImmutableMultiset<E> implements e5 {
    private static final long serialVersionUID = 912559;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    transient ImmutableSortedMultiset f26675e;

    private static final class SerializedForm<E> implements Serializable {
        final Comparator<? super E> comparator;
        final int[] counts;
        final E[] elements;

        SerializedForm(e5 e5Var) {
            this.comparator = e5Var.comparator();
            int size = e5Var.entrySet().size();
            this.elements = (E[]) new Object[size];
            this.counts = new int[size];
            int i10 = 0;
            for (q4.a aVar : e5Var.entrySet()) {
                ((E[]) this.elements)[i10] = aVar.getElement();
                this.counts[i10] = aVar.getCount();
                i10++;
            }
        }

        Object readResolve() {
            int length = this.elements.length;
            a aVar = new a(this.comparator);
            for (int i10 = 0; i10 < length; i10++) {
                aVar.addCopies((Object) this.elements[i10], this.counts[i10]);
            }
            return aVar.build();
        }
    }

    public static class a extends ImmutableMultiset.b {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final Comparator f26676d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        Object[] f26677e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int[] f26678f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f26679g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private boolean f26680h;

        public a(Comparator<Object> comparator) {
            super(true);
            this.f26676d = (Comparator) Preconditions.checkNotNull(comparator);
            this.f26677e = new Object[4];
            this.f26678f = new int[4];
        }

        private void c(boolean z10) {
            int i10 = this.f26679g;
            if (i10 == 0) {
                return;
            }
            Object[] objArrCopyOf = Arrays.copyOf(this.f26677e, i10);
            Arrays.sort(objArrCopyOf, this.f26676d);
            int i11 = 1;
            for (int i12 = 1; i12 < objArrCopyOf.length; i12++) {
                if (this.f26676d.compare(objArrCopyOf[i11 - 1], objArrCopyOf[i12]) < 0) {
                    objArrCopyOf[i11] = objArrCopyOf[i12];
                    i11++;
                }
            }
            Arrays.fill(objArrCopyOf, i11, this.f26679g, (Object) null);
            if (z10) {
                int i13 = i11 * 4;
                int i14 = this.f26679g;
                if (i13 > i14 * 3) {
                    objArrCopyOf = Arrays.copyOf(objArrCopyOf, IntMath.saturatedAdd(i14, (i14 / 2) + 1));
                }
            }
            int[] iArr = new int[objArrCopyOf.length];
            for (int i15 = 0; i15 < this.f26679g; i15++) {
                int iBinarySearch = Arrays.binarySearch(objArrCopyOf, 0, i11, this.f26677e[i15], this.f26676d);
                int i16 = this.f26678f[i15];
                if (i16 >= 0) {
                    iArr[iBinarySearch] = iArr[iBinarySearch] + i16;
                } else {
                    iArr[iBinarySearch] = ~i16;
                }
            }
            this.f26677e = objArrCopyOf;
            this.f26678f = iArr;
            this.f26679g = i11;
        }

        private void d() {
            c(false);
            int i10 = 0;
            int i11 = 0;
            while (true) {
                int i12 = this.f26679g;
                if (i10 >= i12) {
                    Arrays.fill(this.f26677e, i11, i12, (Object) null);
                    Arrays.fill(this.f26678f, i11, this.f26679g, 0);
                    this.f26679g = i11;
                    return;
                }
                int[] iArr = this.f26678f;
                int i13 = iArr[i10];
                if (i13 > 0) {
                    Object[] objArr = this.f26677e;
                    objArr[i11] = objArr[i10];
                    iArr[i11] = i13;
                    i11++;
                }
                i10++;
            }
        }

        private void e() {
            int i10 = this.f26679g;
            Object[] objArr = this.f26677e;
            if (i10 == objArr.length) {
                c(true);
            } else if (this.f26680h) {
                this.f26677e = Arrays.copyOf(objArr, objArr.length);
            }
            this.f26680h = false;
        }

        @Override // com.google.common.collect.ImmutableMultiset.b, com.google.common.collect.ImmutableCollection.b
        public /* bridge */ /* synthetic */ ImmutableCollection.b addAll(Iterable iterable) {
            return addAll((Iterable<Object>) iterable);
        }

        @Override // com.google.common.collect.ImmutableMultiset.b, com.google.common.collect.ImmutableCollection.b
        public /* bridge */ /* synthetic */ ImmutableCollection.b addAll(Iterator it) {
            return addAll((Iterator<Object>) it);
        }

        @Override // com.google.common.collect.ImmutableMultiset.b
        public a addCopies(Object obj, int i10) {
            Preconditions.checkNotNull(obj);
            l2.b(i10, "occurrences");
            if (i10 == 0) {
                return this;
            }
            e();
            Object[] objArr = this.f26677e;
            int i11 = this.f26679g;
            objArr[i11] = obj;
            this.f26678f[i11] = i10;
            this.f26679g = i11 + 1;
            return this;
        }

        @Override // com.google.common.collect.ImmutableMultiset.b
        public a setCount(Object obj, int i10) {
            Preconditions.checkNotNull(obj);
            l2.b(i10, "count");
            e();
            Object[] objArr = this.f26677e;
            int i11 = this.f26679g;
            objArr[i11] = obj;
            this.f26678f[i11] = ~i10;
            this.f26679g = i11 + 1;
            return this;
        }

        @Override // com.google.common.collect.ImmutableMultiset.b, com.google.common.collect.ImmutableCollection.b
        public /* bridge */ /* synthetic */ ImmutableMultiset.b addAll(Iterable iterable) {
            return addAll((Iterable<Object>) iterable);
        }

        @Override // com.google.common.collect.ImmutableMultiset.b, com.google.common.collect.ImmutableCollection.b
        public ImmutableSortedMultiset<Object> build() {
            d();
            int i10 = this.f26679g;
            if (i10 == 0) {
                return ImmutableSortedMultiset.u(this.f26676d);
            }
            RegularImmutableSortedSet regularImmutableSortedSet = (RegularImmutableSortedSet) ImmutableSortedSet.p(this.f26676d, i10, this.f26677e);
            long[] jArr = new long[this.f26679g + 1];
            int i11 = 0;
            while (i11 < this.f26679g) {
                int i12 = i11 + 1;
                jArr[i12] = jArr[i11] + ((long) this.f26678f[i11]);
                i11 = i12;
            }
            this.f26680h = true;
            return new RegularImmutableSortedMultiset(regularImmutableSortedSet, jArr, 0, this.f26679g);
        }

        @Override // com.google.common.collect.ImmutableMultiset.b, com.google.common.collect.ImmutableCollection.b
        public /* bridge */ /* synthetic */ ImmutableMultiset.b addAll(Iterator it) {
            return addAll((Iterator<Object>) it);
        }

        @Override // com.google.common.collect.ImmutableMultiset.b, com.google.common.collect.ImmutableCollection.b
        public a add(Object obj) {
            return addCopies(obj, 1);
        }

        @Override // com.google.common.collect.ImmutableMultiset.b, com.google.common.collect.ImmutableCollection.b
        public a addAll(Iterable<Object> iterable) {
            if (iterable instanceof q4) {
                for (q4.a aVar : ((q4) iterable).entrySet()) {
                    addCopies(aVar.getElement(), aVar.getCount());
                }
            } else {
                Iterator<Object> it = iterable.iterator();
                while (it.hasNext()) {
                    add(it.next());
                }
            }
            return this;
        }

        @Override // com.google.common.collect.ImmutableMultiset.b, com.google.common.collect.ImmutableCollection.b
        public a add(Object... objArr) {
            for (Object obj : objArr) {
                add(obj);
            }
            return this;
        }

        @Override // com.google.common.collect.ImmutableMultiset.b, com.google.common.collect.ImmutableCollection.b
        public a addAll(Iterator<Object> it) {
            while (it.hasNext()) {
                add(it.next());
            }
            return this;
        }
    }

    ImmutableSortedMultiset() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void A(Object obj, q4 q4Var, Function function, ToIntFunction toIntFunction) {
        q4Var.add(Preconditions.checkNotNull(function.apply(obj)), toIntFunction.applyAsInt(obj));
    }

    @Deprecated
    public static <E> a builder() {
        throw new UnsupportedOperationException();
    }

    /* JADX WARN: Incorrect types in method signature: <E::Ljava/lang/Comparable<-TE;>;>([TE;)Lcom/google/common/collect/ImmutableSortedMultiset<TE;>; */
    public static ImmutableSortedMultiset copyOf(Comparable[] comparableArr) {
        return copyOf(Ordering.natural(), Arrays.asList(comparableArr));
    }

    public static <E> ImmutableSortedMultiset<E> copyOfSorted(e5 e5Var) {
        return t(e5Var.comparator(), Lists.newArrayList(e5Var.entrySet()));
    }

    public static <E extends Comparable<?>> a naturalOrder() {
        return new a(Ordering.natural());
    }

    public static <E> ImmutableSortedMultiset<E> of() {
        return RegularImmutableSortedMultiset.f27070k;
    }

    public static <E> a orderedBy(Comparator<E> comparator) {
        return new a(comparator);
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    public static <E extends Comparable<?>> a reverseOrder() {
        return new a(Ordering.natural().reverse());
    }

    private static ImmutableSortedMultiset t(Comparator comparator, Collection collection) {
        if (collection.isEmpty()) {
            return u(comparator);
        }
        ImmutableList.a aVar = new ImmutableList.a(collection.size());
        long[] jArr = new long[collection.size() + 1];
        Iterator<E> it = collection.iterator();
        int i10 = 0;
        while (it.hasNext()) {
            q4.a aVar2 = (q4.a) it.next();
            aVar.add(aVar2.getElement());
            int i11 = i10 + 1;
            jArr[i11] = jArr[i10] + ((long) aVar2.getCount());
            i10 = i11;
        }
        return new RegularImmutableSortedMultiset(new RegularImmutableSortedSet(aVar.build(), comparator), jArr, 0, collection.size());
    }

    @Deprecated
    public static <E> Collector<E, ?, ImmutableMultiset<E>> toImmutableMultiset() {
        throw new UnsupportedOperationException();
    }

    public static <E> Collector<E, ?, ImmutableSortedMultiset<E>> toImmutableSortedMultiset(Comparator<? super E> comparator) {
        return toImmutableSortedMultiset(comparator, Function.identity(), new ToIntFunction() { // from class: com.google.common.collect.b4
            @Override // java.util.function.ToIntFunction
            public final int applyAsInt(Object obj) {
                return ImmutableSortedMultiset.v(obj);
            }
        });
    }

    static ImmutableSortedMultiset u(Comparator comparator) {
        return Ordering.natural().equals(comparator) ? RegularImmutableSortedMultiset.f27070k : new RegularImmutableSortedMultiset(comparator);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int v(Object obj) {
        return 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ q4 y(q4 q4Var, q4 q4Var2) {
        q4Var.addAll(q4Var2);
        return q4Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ImmutableSortedMultiset z(Comparator comparator, q4 q4Var) {
        return t(comparator, q4Var.entrySet());
    }

    @Override // com.google.common.collect.e5, com.google.common.collect.c5
    public final Comparator<? super E> comparator() {
        return elementSet().comparator();
    }

    @Override // com.google.common.collect.ImmutableMultiset, com.google.common.collect.q4
    public abstract /* synthetic */ int count(Object obj);

    @Override // com.google.common.collect.ImmutableMultiset, com.google.common.collect.q4
    public abstract ImmutableSortedSet<E> elementSet();

    public abstract /* synthetic */ q4.a firstEntry();

    public abstract ImmutableSortedMultiset<E> headMultiset(E e10, BoundType boundType);

    public abstract /* synthetic */ q4.a lastEntry();

    @Override // com.google.common.collect.e5
    @Deprecated
    public final q4.a pollFirstEntry() {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.e5
    @Deprecated
    public final q4.a pollLastEntry() {
        throw new UnsupportedOperationException();
    }

    public abstract ImmutableSortedMultiset<E> tailMultiset(E e10, BoundType boundType);

    @Override // com.google.common.collect.ImmutableMultiset, com.google.common.collect.ImmutableCollection
    Object writeReplace() {
        return new SerializedForm(this);
    }

    public static <E> ImmutableSortedMultiset<E> copyOf(Iterable<? extends E> iterable) {
        return copyOf(Ordering.natural(), iterable);
    }

    /* JADX WARN: Incorrect types in method signature: <E::Ljava/lang/Comparable<-TE;>;>(TE;)Lcom/google/common/collect/ImmutableSortedMultiset<TE;>; */
    public static ImmutableSortedMultiset of(Comparable comparable) {
        return new RegularImmutableSortedMultiset((RegularImmutableSortedSet) ImmutableSortedSet.of(comparable), new long[]{0, 1}, 0, 1);
    }

    @Deprecated
    public static <T, E> Collector<T, ?, ImmutableMultiset<E>> toImmutableMultiset(Function<? super T, ? extends E> function, ToIntFunction<? super T> toIntFunction) {
        throw new UnsupportedOperationException();
    }

    public static <T, E> Collector<T, ?, ImmutableSortedMultiset<E>> toImmutableSortedMultiset(final Comparator<? super E> comparator, final Function<? super T, ? extends E> function, final ToIntFunction<? super T> toIntFunction) {
        Preconditions.checkNotNull(comparator);
        Preconditions.checkNotNull(function);
        Preconditions.checkNotNull(toIntFunction);
        return Collector.of(new Supplier() { // from class: com.google.common.collect.x3
            @Override // java.util.function.Supplier
            public final Object get() {
                return TreeMultiset.create(comparator);
            }
        }, new BiConsumer() { // from class: com.google.common.collect.y3
            @Override // java.util.function.BiConsumer
            public final void accept(Object obj, Object obj2) {
                ImmutableSortedMultiset.A(obj2, (q4) obj, function, toIntFunction);
            }
        }, new BinaryOperator() { // from class: com.google.common.collect.z3
            @Override // java.util.function.BiFunction
            public final Object apply(Object obj, Object obj2) {
                return ImmutableSortedMultiset.y((q4) obj, (q4) obj2);
            }
        }, new Function() { // from class: com.google.common.collect.a4
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ImmutableSortedMultiset.z(comparator, (q4) obj);
            }
        }, new Collector.Characteristics[0]);
    }

    public ImmutableSortedMultiset<E> descendingMultiset() {
        ImmutableSortedMultiset<E> immutableSortedMultisetU = this.f26675e;
        if (immutableSortedMultisetU == null) {
            immutableSortedMultisetU = isEmpty() ? u(Ordering.from(comparator()).reverse()) : new DescendingImmutableSortedMultiset<>(this);
            this.f26675e = immutableSortedMultisetU;
        }
        return immutableSortedMultisetU;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.collect.e5
    public ImmutableSortedMultiset<E> subMultiset(E e10, BoundType boundType, E e11, BoundType boundType2) {
        Preconditions.checkArgument(comparator().compare(e10, e11) <= 0, "Expected lowerBound <= upperBound but %s > %s", e10, e11);
        return tailMultiset((Object) e10, boundType).headMultiset((Object) e11, boundType2);
    }

    public static <E> ImmutableSortedMultiset<E> copyOf(Iterator<? extends E> it) {
        return copyOf(Ordering.natural(), it);
    }

    /* JADX WARN: Incorrect types in method signature: <E::Ljava/lang/Comparable<-TE;>;>(TE;TE;)Lcom/google/common/collect/ImmutableSortedMultiset<TE;>; */
    public static ImmutableSortedMultiset of(Comparable comparable, Comparable comparable2) {
        return copyOf(Ordering.natural(), Arrays.asList(comparable, comparable2));
    }

    public static <E> ImmutableSortedMultiset<E> copyOf(Comparator<? super E> comparator, Iterator<? extends E> it) {
        Preconditions.checkNotNull(comparator);
        return (ImmutableSortedMultiset<E>) new a(comparator).addAll((Iterator<Object>) it).build();
    }

    /* JADX WARN: Incorrect types in method signature: <E::Ljava/lang/Comparable<-TE;>;>(TE;TE;TE;)Lcom/google/common/collect/ImmutableSortedMultiset<TE;>; */
    public static ImmutableSortedMultiset of(Comparable comparable, Comparable comparable2, Comparable comparable3) {
        return copyOf(Ordering.natural(), Arrays.asList(comparable, comparable2, comparable3));
    }

    /* JADX WARN: Incorrect types in method signature: <E::Ljava/lang/Comparable<-TE;>;>(TE;TE;TE;TE;)Lcom/google/common/collect/ImmutableSortedMultiset<TE;>; */
    public static ImmutableSortedMultiset of(Comparable comparable, Comparable comparable2, Comparable comparable3, Comparable comparable4) {
        return copyOf(Ordering.natural(), Arrays.asList(comparable, comparable2, comparable3, comparable4));
    }

    public static <E> ImmutableSortedMultiset<E> copyOf(Comparator<? super E> comparator, Iterable<? extends E> iterable) {
        if (iterable instanceof ImmutableSortedMultiset) {
            ImmutableSortedMultiset<E> immutableSortedMultiset = (ImmutableSortedMultiset) iterable;
            if (comparator.equals(immutableSortedMultiset.comparator())) {
                return immutableSortedMultiset.isPartialView() ? t(comparator, immutableSortedMultiset.entrySet().asList()) : immutableSortedMultiset;
            }
        }
        return (ImmutableSortedMultiset<E>) new a(comparator).addAll((Iterable<Object>) iterable).build();
    }

    /* JADX WARN: Incorrect types in method signature: <E::Ljava/lang/Comparable<-TE;>;>(TE;TE;TE;TE;TE;)Lcom/google/common/collect/ImmutableSortedMultiset<TE;>; */
    public static ImmutableSortedMultiset of(Comparable comparable, Comparable comparable2, Comparable comparable3, Comparable comparable4, Comparable comparable5) {
        return copyOf(Ordering.natural(), Arrays.asList(comparable, comparable2, comparable3, comparable4, comparable5));
    }

    /* JADX WARN: Incorrect types in method signature: <E::Ljava/lang/Comparable<-TE;>;>(TE;TE;TE;TE;TE;TE;[TE;)Lcom/google/common/collect/ImmutableSortedMultiset<TE;>; */
    public static ImmutableSortedMultiset of(Comparable comparable, Comparable comparable2, Comparable comparable3, Comparable comparable4, Comparable comparable5, Comparable comparable6, Comparable... comparableArr) {
        ArrayList arrayListNewArrayListWithCapacity = Lists.newArrayListWithCapacity(comparableArr.length + 6);
        Collections.addAll(arrayListNewArrayListWithCapacity, comparable, comparable2, comparable3, comparable4, comparable5, comparable6);
        Collections.addAll(arrayListNewArrayListWithCapacity, comparableArr);
        return copyOf(Ordering.natural(), arrayListNewArrayListWithCapacity);
    }

    @Deprecated
    public static <Z> ImmutableSortedMultiset<Z> copyOf(Z[] zArr) {
        throw new UnsupportedOperationException();
    }

    @Deprecated
    public static <E> ImmutableSortedMultiset<E> of(E e10) {
        throw new UnsupportedOperationException();
    }

    @Deprecated
    public static <E> ImmutableSortedMultiset<E> of(E e10, E e11) {
        throw new UnsupportedOperationException();
    }

    @Deprecated
    public static <E> ImmutableSortedMultiset<E> of(E e10, E e11, E e12) {
        throw new UnsupportedOperationException();
    }

    @Deprecated
    public static <E> ImmutableSortedMultiset<E> of(E e10, E e11, E e12, E e13) {
        throw new UnsupportedOperationException();
    }

    @Deprecated
    public static <E> ImmutableSortedMultiset<E> of(E e10, E e11, E e12, E e13, E e14) {
        throw new UnsupportedOperationException();
    }

    @Deprecated
    public static <E> ImmutableSortedMultiset<E> of(E e10, E e11, E e12, E e13, E e14, E e15, E... eArr) {
        throw new UnsupportedOperationException();
    }
}
