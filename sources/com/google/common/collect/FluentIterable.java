package com.google.common.collect;

import com.google.common.base.Joiner;
import com.google.common.base.Optional;
import com.google.common.base.Preconditions;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.SortedSet;

/* JADX INFO: loaded from: classes6.dex */
public abstract class FluentIterable<E> implements Iterable<E> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Optional f26544a;

    class a extends FluentIterable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Iterable f26545b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Iterable iterable, Iterable iterable2) {
            super(iterable);
            this.f26545b = iterable2;
        }

        @Override // java.lang.Iterable
        public Iterator<E> iterator() {
            return this.f26545b.iterator();
        }
    }

    class b extends FluentIterable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Iterable f26546b;

        b(Iterable iterable) {
            this.f26546b = iterable;
        }

        @Override // java.lang.Iterable
        public Iterator<T> iterator() {
            return Iterators.concat(Iterators.transform(this.f26546b.iterator(), new c3()));
        }
    }

    class c extends FluentIterable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Iterable[] f26547b;

        class a extends com.google.common.collect.a {
            a(int i10) {
                super(i10);
            }

            @Override // com.google.common.collect.a
            public Iterator<Object> get(int i10) {
                return c.this.f26547b[i10].iterator();
            }
        }

        c(Iterable[] iterableArr) {
            this.f26547b = iterableArr;
        }

        @Override // java.lang.Iterable
        public Iterator<Object> iterator() {
            return Iterators.concat(new a(this.f26547b.length));
        }
    }

    protected FluentIterable() {
        this.f26544a = Optional.absent();
    }

    private static FluentIterable a(Iterable... iterableArr) {
        for (Iterable iterable : iterableArr) {
            Preconditions.checkNotNull(iterable);
        }
        return new c(iterableArr);
    }

    private Iterable c() {
        return (Iterable) this.f26544a.or(this);
    }

    public static <T> FluentIterable<T> concat(Iterable<? extends T> iterable, Iterable<? extends T> iterable2) {
        return a(iterable, iterable2);
    }

    public static <E> FluentIterable<E> from(Iterable<E> iterable) {
        return iterable instanceof FluentIterable ? (FluentIterable) iterable : new a(iterable, iterable);
    }

    public static <E> FluentIterable<E> of() {
        return from(Collections.emptyList());
    }

    public final boolean allMatch(com.google.common.base.i iVar) {
        return Iterables.all(c(), iVar);
    }

    public final boolean anyMatch(com.google.common.base.i iVar) {
        return Iterables.any(c(), iVar);
    }

    public final FluentIterable<E> append(Iterable<? extends E> iterable) {
        return concat(c(), iterable);
    }

    public final boolean contains(Object obj) {
        return Iterables.contains(c(), obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <C extends Collection<? super E>> C copyInto(C c10) {
        Preconditions.checkNotNull(c10);
        Iterable iterableC = c();
        if (iterableC instanceof Collection) {
            c10.addAll((Collection) iterableC);
        } else {
            Iterator it = iterableC.iterator();
            while (it.hasNext()) {
                c10.add(it.next());
            }
        }
        return c10;
    }

    public final FluentIterable<E> cycle() {
        return from(Iterables.cycle(c()));
    }

    public final FluentIterable<E> filter(com.google.common.base.i iVar) {
        return from(Iterables.filter(c(), iVar));
    }

    public final Optional<E> first() {
        Iterator it = c().iterator();
        return it.hasNext() ? Optional.of(it.next()) : Optional.absent();
    }

    public final Optional<E> firstMatch(com.google.common.base.i iVar) {
        return Iterables.tryFind(c(), iVar);
    }

    public final E get(int i10) {
        return (E) Iterables.get(c(), i10);
    }

    public final <K> ImmutableListMultimap<K, E> index(com.google.common.base.d dVar) {
        return Multimaps.index(c(), dVar);
    }

    public final boolean isEmpty() {
        return !c().iterator().hasNext();
    }

    public final String join(Joiner joiner) {
        return joiner.join(this);
    }

    public final Optional<E> last() {
        Object next;
        Iterable iterableC = c();
        if (iterableC instanceof List) {
            List list = (List) iterableC;
            return list.isEmpty() ? Optional.absent() : Optional.of(list.get(list.size() - 1));
        }
        Iterator it = iterableC.iterator();
        if (!it.hasNext()) {
            return Optional.absent();
        }
        if (iterableC instanceof SortedSet) {
            return Optional.of(((SortedSet) iterableC).last());
        }
        do {
            next = it.next();
        } while (it.hasNext());
        return Optional.of(next);
    }

    public final FluentIterable<E> limit(int i10) {
        return from(Iterables.limit(c(), i10));
    }

    public final int size() {
        return Iterables.size(c());
    }

    public final FluentIterable<E> skip(int i10) {
        return from(Iterables.skip(c(), i10));
    }

    public final E[] toArray(Class<E> cls) {
        return (E[]) Iterables.toArray(c(), cls);
    }

    public final ImmutableList<E> toList() {
        return ImmutableList.copyOf(c());
    }

    public final <V> ImmutableMap<E, V> toMap(com.google.common.base.d dVar) {
        return Maps.toMap(c(), dVar);
    }

    public final ImmutableMultiset<E> toMultiset() {
        return ImmutableMultiset.copyOf(c());
    }

    public final ImmutableSet<E> toSet() {
        return ImmutableSet.copyOf(c());
    }

    public final ImmutableList<E> toSortedList(Comparator<? super E> comparator) {
        return Ordering.from(comparator).immutableSortedCopy(c());
    }

    public final ImmutableSortedSet<E> toSortedSet(Comparator<? super E> comparator) {
        return ImmutableSortedSet.copyOf(comparator, c());
    }

    public String toString() {
        return Iterables.toString(c());
    }

    public final <T> FluentIterable<T> transform(com.google.common.base.d dVar) {
        return from(Iterables.transform(c(), dVar));
    }

    public <T> FluentIterable<T> transformAndConcat(com.google.common.base.d dVar) {
        return concat(transform(dVar));
    }

    public final <K> ImmutableMap<K, E> uniqueIndex(com.google.common.base.d dVar) {
        return Maps.uniqueIndex(c(), dVar);
    }

    public static <T> FluentIterable<T> concat(Iterable<? extends T> iterable, Iterable<? extends T> iterable2, Iterable<? extends T> iterable3) {
        return a(iterable, iterable2, iterable3);
    }

    public static <E> FluentIterable<E> of(E e10, E... eArr) {
        return from(Lists.asList(e10, eArr));
    }

    public final FluentIterable<E> append(E... eArr) {
        return concat(c(), Arrays.asList(eArr));
    }

    public final <T> FluentIterable<T> filter(Class<T> cls) {
        return from(Iterables.filter((Iterable<?>) c(), cls));
    }

    FluentIterable(Iterable iterable) {
        this.f26544a = Optional.of(iterable);
    }

    public static <T> FluentIterable<T> concat(Iterable<? extends T> iterable, Iterable<? extends T> iterable2, Iterable<? extends T> iterable3, Iterable<? extends T> iterable4) {
        return a(iterable, iterable2, iterable3, iterable4);
    }

    @SafeVarargs
    public static <T> FluentIterable<T> concat(Iterable<? extends T>... iterableArr) {
        return a((Iterable[]) Arrays.copyOf(iterableArr, iterableArr.length));
    }

    public static <E> FluentIterable<E> from(E[] eArr) {
        return from(Arrays.asList(eArr));
    }

    public static <T> FluentIterable<T> concat(Iterable<? extends Iterable<? extends T>> iterable) {
        Preconditions.checkNotNull(iterable);
        return new b(iterable);
    }

    @Deprecated
    public static <E> FluentIterable<E> from(FluentIterable<E> fluentIterable) {
        return (FluentIterable) Preconditions.checkNotNull(fluentIterable);
    }
}
