package com.google.common.collect;

import com.google.common.base.Preconditions;
import com.google.common.base.Predicates;
import com.google.common.math.IntMath;
import com.tapjoy.TJAdUnitConstants;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes6.dex */
public final class Collections2 {

    static class a extends AbstractCollection {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Collection f26448a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final com.google.common.base.i f26449b;

        a(Collection collection, com.google.common.base.i iVar) {
            this.f26448a = collection;
            this.f26449b = iVar;
        }

        a a(com.google.common.base.i iVar) {
            return new a(this.f26448a, Predicates.and(this.f26449b, iVar));
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean add(Object obj) {
            Preconditions.checkArgument(this.f26449b.apply(obj));
            return this.f26448a.add(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean addAll(Collection<Object> collection) {
            Iterator<Object> it = collection.iterator();
            while (it.hasNext()) {
                Preconditions.checkArgument(this.f26449b.apply(it.next()));
            }
            return this.f26448a.addAll(collection);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            Iterables.removeIf(this.f26448a, this.f26449b);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object obj) {
            if (Collections2.f(this.f26448a, obj)) {
                return this.f26449b.apply(obj);
            }
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean containsAll(Collection<?> collection) {
            return Collections2.b(this, collection);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean isEmpty() {
            return !Iterables.any(this.f26448a, this.f26449b);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator<Object> iterator() {
            return Iterators.filter(this.f26448a.iterator(), this.f26449b);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean remove(Object obj) {
            return contains(obj) && this.f26448a.remove(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean removeAll(Collection<?> collection) {
            Iterator it = this.f26448a.iterator();
            boolean z10 = false;
            while (it.hasNext()) {
                Object next = it.next();
                if (this.f26449b.apply(next) && collection.contains(next)) {
                    it.remove();
                    z10 = true;
                }
            }
            return z10;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean retainAll(Collection<?> collection) {
            Iterator it = this.f26448a.iterator();
            boolean z10 = false;
            while (it.hasNext()) {
                Object next = it.next();
                if (this.f26449b.apply(next) && !collection.contains(next)) {
                    it.remove();
                    z10 = true;
                }
            }
            return z10;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            Iterator it = this.f26448a.iterator();
            int i10 = 0;
            while (it.hasNext()) {
                if (this.f26449b.apply(it.next())) {
                    i10++;
                }
            }
            return i10;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public Object[] toArray() {
            return Lists.newArrayList(iterator()).toArray();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public <T> T[] toArray(T[] tArr) {
            return (T[]) Lists.newArrayList(iterator()).toArray(tArr);
        }
    }

    private static final class b extends AbstractCollection {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final ImmutableList f26450a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Comparator f26451b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final int f26452c;

        b(Iterable iterable, Comparator comparator) {
            ImmutableList immutableListSortedCopyOf = ImmutableList.sortedCopyOf(comparator, iterable);
            this.f26450a = immutableListSortedCopyOf;
            this.f26451b = comparator;
            this.f26452c = a(immutableListSortedCopyOf, comparator);
        }

        private static int a(List list, Comparator comparator) {
            int i10 = 1;
            int iSaturatedMultiply = 1;
            int i11 = 1;
            while (i10 < list.size()) {
                if (comparator.compare(list.get(i10 - 1), list.get(i10)) < 0) {
                    iSaturatedMultiply = IntMath.saturatedMultiply(iSaturatedMultiply, IntMath.binomial(i10, i11));
                    if (iSaturatedMultiply == Integer.MAX_VALUE) {
                        return Integer.MAX_VALUE;
                    }
                    i11 = 0;
                }
                i10++;
                i11++;
            }
            return IntMath.saturatedMultiply(iSaturatedMultiply, IntMath.binomial(i10, i11));
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object obj) {
            if (!(obj instanceof List)) {
                return false;
            }
            return Collections2.d(this.f26450a, (List) obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean isEmpty() {
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator<List<Object>> iterator() {
            return new c(this.f26450a, this.f26451b);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return this.f26452c;
        }

        @Override // java.util.AbstractCollection
        public String toString() {
            return "orderedPermutationCollection(" + this.f26450a + ")";
        }
    }

    private static final class c extends AbstractIterator {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        List f26453c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final Comparator f26454e;

        c(List list, Comparator comparator) {
            this.f26453c = Lists.newArrayList(list);
            this.f26454e = comparator;
        }

        void c() {
            int iE = e();
            if (iE == -1) {
                this.f26453c = null;
                return;
            }
            Objects.requireNonNull(this.f26453c);
            Collections.swap(this.f26453c, iE, f(iE));
            Collections.reverse(this.f26453c.subList(iE + 1, this.f26453c.size()));
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.common.collect.AbstractIterator
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public List computeNext() {
            List list = this.f26453c;
            if (list == null) {
                return (List) a();
            }
            ImmutableList immutableListCopyOf = ImmutableList.copyOf((Collection) list);
            c();
            return immutableListCopyOf;
        }

        int e() {
            Objects.requireNonNull(this.f26453c);
            for (int size = this.f26453c.size() - 2; size >= 0; size--) {
                if (this.f26454e.compare(this.f26453c.get(size), this.f26453c.get(size + 1)) < 0) {
                    return size;
                }
            }
            return -1;
        }

        int f(int i10) {
            Objects.requireNonNull(this.f26453c);
            Object obj = this.f26453c.get(i10);
            for (int size = this.f26453c.size() - 1; size > i10; size--) {
                if (this.f26454e.compare(obj, this.f26453c.get(size)) < 0) {
                    return size;
                }
            }
            throw new AssertionError("this statement should be unreachable");
        }
    }

    private static final class d extends AbstractCollection {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final ImmutableList f26455a;

        d(ImmutableList immutableList) {
            this.f26455a = immutableList;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object obj) {
            if (!(obj instanceof List)) {
                return false;
            }
            return Collections2.d(this.f26455a, (List) obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean isEmpty() {
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator<List<Object>> iterator() {
            return new e(this.f26455a);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return IntMath.factorial(this.f26455a.size());
        }

        @Override // java.util.AbstractCollection
        public String toString() {
            return "permutations(" + this.f26455a + ")";
        }
    }

    private static class e extends AbstractIterator {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final List f26456c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final int[] f26457e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final int[] f26458f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        int f26459g;

        e(List list) {
            this.f26456c = new ArrayList(list);
            int size = list.size();
            int[] iArr = new int[size];
            this.f26457e = iArr;
            int[] iArr2 = new int[size];
            this.f26458f = iArr2;
            Arrays.fill(iArr, 0);
            Arrays.fill(iArr2, 1);
            this.f26459g = Integer.MAX_VALUE;
        }

        void c() {
            int size = this.f26456c.size() - 1;
            this.f26459g = size;
            if (size == -1) {
                return;
            }
            int i10 = 0;
            while (true) {
                int[] iArr = this.f26457e;
                int i11 = this.f26459g;
                int i12 = iArr[i11];
                int i13 = this.f26458f[i11] + i12;
                if (i13 < 0) {
                    e();
                } else if (i13 != i11 + 1) {
                    Collections.swap(this.f26456c, (i11 - i12) + i10, (i11 - i13) + i10);
                    this.f26457e[this.f26459g] = i13;
                    return;
                } else {
                    if (i11 == 0) {
                        return;
                    }
                    i10++;
                    e();
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.common.collect.AbstractIterator
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public List computeNext() {
            if (this.f26459g <= 0) {
                return (List) a();
            }
            ImmutableList immutableListCopyOf = ImmutableList.copyOf((Collection) this.f26456c);
            c();
            return immutableListCopyOf;
        }

        void e() {
            int[] iArr = this.f26458f;
            int i10 = this.f26459g;
            iArr[i10] = -iArr[i10];
            this.f26459g = i10 - 1;
        }
    }

    static class f extends AbstractCollection {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Collection f26460a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final com.google.common.base.d f26461b;

        f(Collection collection, com.google.common.base.d dVar) {
            this.f26460a = (Collection) Preconditions.checkNotNull(collection);
            this.f26461b = (com.google.common.base.d) Preconditions.checkNotNull(dVar);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            this.f26460a.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean isEmpty() {
            return this.f26460a.isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator<Object> iterator() {
            return Iterators.transform(this.f26460a.iterator(), this.f26461b);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return this.f26460a.size();
        }
    }

    static boolean b(Collection collection, Collection collection2) {
        Iterator it = collection2.iterator();
        while (it.hasNext()) {
            if (!collection.contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    private static s4 c(Collection collection) {
        s4 s4Var = new s4();
        for (Object obj : collection) {
            s4Var.put(obj, s4Var.get(obj) + 1);
        }
        return s4Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean d(List list, List list2) {
        if (list.size() != list2.size()) {
            return false;
        }
        s4 s4VarC = c(list);
        s4 s4VarC2 = c(list2);
        if (list.size() != list2.size()) {
            return false;
        }
        for (int i10 = 0; i10 < list.size(); i10++) {
            if (s4VarC.i(i10) != s4VarC2.get(s4VarC.g(i10))) {
                return false;
            }
        }
        return true;
    }

    static StringBuilder e(int i10) {
        l2.b(i10, TJAdUnitConstants.String.SIZE);
        return new StringBuilder((int) Math.min(((long) i10) * 8, 1073741824L));
    }

    static boolean f(Collection collection, Object obj) {
        Preconditions.checkNotNull(collection);
        try {
            return collection.contains(obj);
        } catch (ClassCastException | NullPointerException unused) {
            return false;
        }
    }

    public static <E> Collection<E> filter(Collection<E> collection, com.google.common.base.i iVar) {
        return collection instanceof a ? ((a) collection).a(iVar) : new a((Collection) Preconditions.checkNotNull(collection), (com.google.common.base.i) Preconditions.checkNotNull(iVar));
    }

    static boolean g(Collection collection, Object obj) {
        Preconditions.checkNotNull(collection);
        try {
            return collection.remove(obj);
        } catch (ClassCastException | NullPointerException unused) {
            return false;
        }
    }

    static String h(Collection collection) {
        StringBuilder sbE = e(collection.size());
        sbE.append('[');
        boolean z10 = true;
        for (Object obj : collection) {
            if (!z10) {
                sbE.append(", ");
            }
            if (obj == collection) {
                sbE.append("(this Collection)");
            } else {
                sbE.append(obj);
            }
            z10 = false;
        }
        sbE.append(']');
        return sbE.toString();
    }

    public static <E extends Comparable<? super E>> Collection<List<E>> orderedPermutations(Iterable<E> iterable) {
        return orderedPermutations(iterable, Ordering.natural());
    }

    public static <E> Collection<List<E>> permutations(Collection<E> collection) {
        return new d(ImmutableList.copyOf((Collection) collection));
    }

    public static <F, T> Collection<T> transform(Collection<F> collection, com.google.common.base.d dVar) {
        return new f(collection, dVar);
    }

    public static <E> Collection<List<E>> orderedPermutations(Iterable<E> iterable, Comparator<? super E> comparator) {
        return new b(iterable, comparator);
    }
}
