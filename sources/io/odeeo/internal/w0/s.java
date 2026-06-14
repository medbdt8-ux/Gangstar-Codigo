package io.odeeo.internal.w0;

import com.tapjoy.TJAdUnitConstants;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes10.dex */
public final class s {

    public static class a<E> extends AbstractCollection<E> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Collection<E> f76082a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final io.odeeo.internal.v0.v<? super E> f76083b;

        public a(Collection<E> collection, io.odeeo.internal.v0.v<? super E> vVar) {
            this.f76082a = collection;
            this.f76083b = vVar;
        }

        public a<E> a(io.odeeo.internal.v0.v<? super E> vVar) {
            return new a<>(this.f76082a, io.odeeo.internal.v0.w.and(this.f76083b, vVar));
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean add(E e10) {
            io.odeeo.internal.v0.u.checkArgument(this.f76083b.apply(e10));
            return this.f76082a.add(e10);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean addAll(Collection<? extends E> collection) {
            Iterator<? extends E> it = collection.iterator();
            while (it.hasNext()) {
                io.odeeo.internal.v0.u.checkArgument(this.f76083b.apply(it.next()));
            }
            return this.f76082a.addAll(collection);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            v1.removeIf(this.f76082a, this.f76083b);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object obj) {
            if (s.a((Collection<?>) this.f76082a, obj)) {
                return this.f76083b.apply(obj);
            }
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean containsAll(Collection<?> collection) {
            return s.a((Collection<?>) this, collection);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean isEmpty() {
            return !v1.any(this.f76082a, this.f76083b);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator<E> iterator() {
            return w1.filter(this.f76082a.iterator(), this.f76083b);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean remove(Object obj) {
            return contains(obj) && this.f76082a.remove(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean removeAll(Collection<?> collection) {
            Iterator<E> it = this.f76082a.iterator();
            boolean z10 = false;
            while (it.hasNext()) {
                E next = it.next();
                if (this.f76083b.apply(next) && collection.contains(next)) {
                    it.remove();
                    z10 = true;
                }
            }
            return z10;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean retainAll(Collection<?> collection) {
            Iterator<E> it = this.f76082a.iterator();
            boolean z10 = false;
            while (it.hasNext()) {
                E next = it.next();
                if (this.f76083b.apply(next) && !collection.contains(next)) {
                    it.remove();
                    z10 = true;
                }
            }
            return z10;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            Iterator<E> it = this.f76082a.iterator();
            int i10 = 0;
            while (it.hasNext()) {
                if (this.f76083b.apply(it.next())) {
                    i10++;
                }
            }
            return i10;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public Object[] toArray() {
            return z1.newArrayList(iterator()).toArray();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public <T> T[] toArray(T[] tArr) {
            return (T[]) z1.newArrayList(iterator()).toArray(tArr);
        }
    }

    public static final class b<E> extends AbstractCollection<List<E>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final h1<E> f76084a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Comparator<? super E> f76085b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f76086c;

        public b(Iterable<E> iterable, Comparator<? super E> comparator) {
            h1<E> h1VarSortedCopyOf = h1.sortedCopyOf(comparator, iterable);
            this.f76084a = h1VarSortedCopyOf;
            this.f76085b = comparator;
            this.f76086c = a(h1VarSortedCopyOf, comparator);
        }

        public static <E> int a(List<E> list, Comparator<? super E> comparator) {
            int i10 = 1;
            int iSaturatedMultiply = 1;
            int i11 = 1;
            while (i10 < list.size()) {
                if (comparator.compare(list.get(i10 - 1), list.get(i10)) < 0) {
                    iSaturatedMultiply = io.odeeo.internal.x0.a.saturatedMultiply(iSaturatedMultiply, io.odeeo.internal.x0.a.binomial(i10, i11));
                    if (iSaturatedMultiply == Integer.MAX_VALUE) {
                        return Integer.MAX_VALUE;
                    }
                    i11 = 0;
                }
                i10++;
                i11++;
            }
            return io.odeeo.internal.x0.a.saturatedMultiply(iSaturatedMultiply, io.odeeo.internal.x0.a.binomial(i10, i11));
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object obj) {
            if (!(obj instanceof List)) {
                return false;
            }
            return s.b(this.f76084a, (List) obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean isEmpty() {
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator<List<E>> iterator() {
            return new c(this.f76084a, this.f76085b);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return this.f76086c;
        }

        @Override // java.util.AbstractCollection
        public String toString() {
            return "orderedPermutationCollection(" + this.f76084a + ")";
        }
    }

    public static final class c<E> extends io.odeeo.internal.w0.b<List<E>> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public List<E> f76087c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final Comparator<? super E> f76088d;

        public c(List<E> list, Comparator<? super E> comparator) {
            this.f76087c = z1.newArrayList(list);
            this.f76088d = comparator;
        }

        public int a(int i10) {
            E e10 = this.f76087c.get(i10);
            for (int size = this.f76087c.size() - 1; size > i10; size--) {
                if (this.f76088d.compare(e10, this.f76087c.get(size)) < 0) {
                    return size;
                }
            }
            throw new AssertionError("this statement should be unreachable");
        }

        public void c() {
            int iE = e();
            if (iE == -1) {
                this.f76087c = null;
                return;
            }
            Collections.swap(this.f76087c, iE, a(iE));
            Collections.reverse(this.f76087c.subList(iE + 1, this.f76087c.size()));
        }

        @Override // io.odeeo.internal.w0.b
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public List<E> computeNext() {
            List<E> list = this.f76087c;
            if (list == null) {
                return a();
            }
            h1 h1VarCopyOf = h1.copyOf((Collection) list);
            c();
            return h1VarCopyOf;
        }

        public int e() {
            for (int size = this.f76087c.size() - 2; size >= 0; size--) {
                if (this.f76088d.compare(this.f76087c.get(size), this.f76087c.get(size + 1)) < 0) {
                    return size;
                }
            }
            return -1;
        }
    }

    public static final class d<E> extends AbstractCollection<List<E>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final h1<E> f76089a;

        public d(h1<E> h1Var) {
            this.f76089a = h1Var;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object obj) {
            if (!(obj instanceof List)) {
                return false;
            }
            return s.b(this.f76089a, (List) obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean isEmpty() {
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator<List<E>> iterator() {
            return new e(this.f76089a);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return io.odeeo.internal.x0.a.factorial(this.f76089a.size());
        }

        @Override // java.util.AbstractCollection
        public String toString() {
            return "permutations(" + this.f76089a + ")";
        }
    }

    public static class e<E> extends io.odeeo.internal.w0.b<List<E>> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final List<E> f76090c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int[] f76091d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int[] f76092e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f76093f;

        public e(List<E> list) {
            this.f76090c = new ArrayList(list);
            int size = list.size();
            int[] iArr = new int[size];
            this.f76091d = iArr;
            int[] iArr2 = new int[size];
            this.f76092e = iArr2;
            Arrays.fill(iArr, 0);
            Arrays.fill(iArr2, 1);
            this.f76093f = Integer.MAX_VALUE;
        }

        public void c() {
            int size = this.f76090c.size() - 1;
            this.f76093f = size;
            if (size == -1) {
                return;
            }
            int i10 = 0;
            while (true) {
                int[] iArr = this.f76091d;
                int i11 = this.f76093f;
                int i12 = iArr[i11];
                int i13 = this.f76092e[i11] + i12;
                if (i13 < 0) {
                    e();
                } else if (i13 != i11 + 1) {
                    Collections.swap(this.f76090c, (i11 - i12) + i10, (i11 - i13) + i10);
                    this.f76091d[this.f76093f] = i13;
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

        @Override // io.odeeo.internal.w0.b
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public List<E> computeNext() {
            if (this.f76093f <= 0) {
                return a();
            }
            h1 h1VarCopyOf = h1.copyOf((Collection) this.f76090c);
            c();
            return h1VarCopyOf;
        }

        public void e() {
            int[] iArr = this.f76092e;
            int i10 = this.f76093f;
            iArr[i10] = -iArr[i10];
            this.f76093f = i10 - 1;
        }
    }

    public static class f<F, T> extends AbstractCollection<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Collection<F> f76094a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final io.odeeo.internal.v0.k<? super F, ? extends T> f76095b;

        public f(Collection<F> collection, io.odeeo.internal.v0.k<? super F, ? extends T> kVar) {
            this.f76094a = (Collection) io.odeeo.internal.v0.u.checkNotNull(collection);
            this.f76095b = (io.odeeo.internal.v0.k) io.odeeo.internal.v0.u.checkNotNull(kVar);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            this.f76094a.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean isEmpty() {
            return this.f76094a.isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator<T> iterator() {
            return w1.transform(this.f76094a.iterator(), this.f76095b);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return this.f76094a.size();
        }
    }

    public static boolean b(List<?> list, List<?> list2) {
        if (list.size() != list2.size()) {
            return false;
        }
        n2 n2VarA = a((Collection) list);
        n2 n2VarA2 = a((Collection) list2);
        if (list.size() != list2.size()) {
            return false;
        }
        for (int i10 = 0; i10 < list.size(); i10++) {
            if (n2VarA.d(i10) != n2VarA2.get(n2VarA.c(i10))) {
                return false;
            }
        }
        return true;
    }

    public static <E> Collection<E> filter(Collection<E> collection, io.odeeo.internal.v0.v<? super E> vVar) {
        return collection instanceof a ? ((a) collection).a(vVar) : new a((Collection) io.odeeo.internal.v0.u.checkNotNull(collection), (io.odeeo.internal.v0.v) io.odeeo.internal.v0.u.checkNotNull(vVar));
    }

    public static <E extends Comparable<? super E>> Collection<List<E>> orderedPermutations(Iterable<E> iterable) {
        return orderedPermutations(iterable, p2.natural());
    }

    public static <E> Collection<List<E>> permutations(Collection<E> collection) {
        return new d(h1.copyOf((Collection) collection));
    }

    public static <F, T> Collection<T> transform(Collection<F> collection, io.odeeo.internal.v0.k<? super F, T> kVar) {
        return new f(collection, kVar);
    }

    public static boolean a(Collection<?> collection, Object obj) {
        io.odeeo.internal.v0.u.checkNotNull(collection);
        try {
            return collection.contains(obj);
        } catch (ClassCastException | NullPointerException unused) {
            return false;
        }
    }

    public static <E> Collection<List<E>> orderedPermutations(Iterable<E> iterable, Comparator<? super E> comparator) {
        return new b(iterable, comparator);
    }

    public static boolean a(Collection<?> collection, Collection<?> collection2) {
        Iterator<?> it = collection2.iterator();
        while (it.hasNext()) {
            if (!collection.contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    public static StringBuilder a(int i10) {
        r.a(i10, TJAdUnitConstants.String.SIZE);
        return new StringBuilder((int) Math.min(((long) i10) * 8, 1073741824L));
    }

    public static <T> Collection<T> a(Iterable<T> iterable) {
        return (Collection) iterable;
    }

    public static <E> n2<E> a(Collection<E> collection) {
        n2<E> n2Var = new n2<>();
        for (E e10 : collection) {
            n2Var.put(e10, n2Var.get(e10) + 1);
        }
        return n2Var;
    }
}
