package com.google.common.collect;

import com.google.common.base.Preconditions;
import com.google.common.math.IntMath;
import java.util.AbstractQueue;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Queue;

/* JADX INFO: loaded from: classes6.dex */
public final class MinMaxPriorityQueue<E> extends AbstractQueue<E> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f26922a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final c f26923b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final int f26924c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Object[] f26925e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f26926f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f26927g;

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Comparator f26928a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f26929b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f26930c;

        /* JADX INFO: Access modifiers changed from: private */
        public Ordering c() {
            return Ordering.from(this.f26928a);
        }

        public <T> MinMaxPriorityQueue<T> create() {
            return create(Collections.emptySet());
        }

        public b expectedSize(int i10) {
            Preconditions.checkArgument(i10 >= 0);
            this.f26929b = i10;
            return this;
        }

        public b maximumSize(int i10) {
            Preconditions.checkArgument(i10 > 0);
            this.f26930c = i10;
            return this;
        }

        private b(Comparator comparator) {
            this.f26929b = -1;
            this.f26930c = Integer.MAX_VALUE;
            this.f26928a = (Comparator) Preconditions.checkNotNull(comparator);
        }

        public <T> MinMaxPriorityQueue<T> create(Iterable<? extends T> iterable) {
            MinMaxPriorityQueue<T> minMaxPriorityQueue = new MinMaxPriorityQueue<>(this, MinMaxPriorityQueue.k(this.f26929b, this.f26930c, iterable));
            Iterator<? extends T> it = iterable.iterator();
            while (it.hasNext()) {
                minMaxPriorityQueue.offer(it.next());
            }
            return minMaxPriorityQueue;
        }
    }

    class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Ordering f26931a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        c f26932b;

        c(Ordering ordering) {
            this.f26931a = ordering;
        }

        private int j(int i10) {
            return l(l(i10));
        }

        private int k(int i10) {
            return (i10 * 2) + 1;
        }

        private int l(int i10) {
            return (i10 - 1) / 2;
        }

        private int m(int i10) {
            return (i10 * 2) + 2;
        }

        void a(int i10, Object obj) {
            c cVar;
            int iE = e(i10, obj);
            if (iE == i10) {
                iE = i10;
                cVar = this;
            } else {
                cVar = this.f26932b;
            }
            cVar.b(iE, obj);
        }

        int b(int i10, Object obj) {
            while (i10 > 2) {
                int iJ = j(i10);
                Object objF = MinMaxPriorityQueue.this.f(iJ);
                if (this.f26931a.compare(objF, obj) <= 0) {
                    break;
                }
                MinMaxPriorityQueue.this.f26925e[i10] = objF;
                i10 = iJ;
            }
            MinMaxPriorityQueue.this.f26925e[i10] = obj;
            return i10;
        }

        int c(int i10, int i11) {
            return this.f26931a.compare(MinMaxPriorityQueue.this.f(i10), MinMaxPriorityQueue.this.f(i11));
        }

        int d(int i10, Object obj) {
            int iH = h(i10);
            if (iH <= 0 || this.f26931a.compare(MinMaxPriorityQueue.this.f(iH), obj) >= 0) {
                return e(i10, obj);
            }
            MinMaxPriorityQueue.this.f26925e[i10] = MinMaxPriorityQueue.this.f(iH);
            MinMaxPriorityQueue.this.f26925e[iH] = obj;
            return iH;
        }

        int e(int i10, Object obj) {
            int iM;
            if (i10 == 0) {
                MinMaxPriorityQueue.this.f26925e[0] = obj;
                return 0;
            }
            int iL = l(i10);
            Object objF = MinMaxPriorityQueue.this.f(iL);
            if (iL != 0 && (iM = m(l(iL))) != iL && k(iM) >= MinMaxPriorityQueue.this.f26926f) {
                Object objF2 = MinMaxPriorityQueue.this.f(iM);
                if (this.f26931a.compare(objF2, objF) < 0) {
                    iL = iM;
                    objF = objF2;
                }
            }
            if (this.f26931a.compare(objF, obj) >= 0) {
                MinMaxPriorityQueue.this.f26925e[i10] = obj;
                return i10;
            }
            MinMaxPriorityQueue.this.f26925e[i10] = objF;
            MinMaxPriorityQueue.this.f26925e[iL] = obj;
            return iL;
        }

        int f(int i10) {
            while (true) {
                int i11 = i(i10);
                if (i11 <= 0) {
                    return i10;
                }
                MinMaxPriorityQueue.this.f26925e[i10] = MinMaxPriorityQueue.this.f(i11);
                i10 = i11;
            }
        }

        int g(int i10, int i11) {
            if (i10 >= MinMaxPriorityQueue.this.f26926f) {
                return -1;
            }
            Preconditions.checkState(i10 > 0);
            int iMin = Math.min(i10, MinMaxPriorityQueue.this.f26926f - i11) + i11;
            for (int i12 = i10 + 1; i12 < iMin; i12++) {
                if (c(i12, i10) < 0) {
                    i10 = i12;
                }
            }
            return i10;
        }

        int h(int i10) {
            return g(k(i10), 2);
        }

        int i(int i10) {
            int iK = k(i10);
            if (iK < 0) {
                return -1;
            }
            return g(k(iK), 4);
        }

        int n(Object obj) {
            int iM;
            int iL = l(MinMaxPriorityQueue.this.f26926f);
            if (iL != 0 && (iM = m(l(iL))) != iL && k(iM) >= MinMaxPriorityQueue.this.f26926f) {
                Object objF = MinMaxPriorityQueue.this.f(iM);
                if (this.f26931a.compare(objF, obj) < 0) {
                    MinMaxPriorityQueue.this.f26925e[iM] = obj;
                    MinMaxPriorityQueue.this.f26925e[MinMaxPriorityQueue.this.f26926f] = objF;
                    return iM;
                }
            }
            return MinMaxPriorityQueue.this.f26926f;
        }

        d o(int i10, int i11, Object obj) {
            int iD = d(i11, obj);
            if (iD == i11) {
                return null;
            }
            Object objF = iD < i10 ? MinMaxPriorityQueue.this.f(i10) : MinMaxPriorityQueue.this.f(l(i10));
            if (this.f26932b.b(iD, obj) < i10) {
                return new d(obj, objF);
            }
            return null;
        }
    }

    static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Object f26934a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Object f26935b;

        d(Object obj, Object obj2) {
            this.f26934a = obj;
            this.f26935b = obj2;
        }
    }

    private class e implements Iterator {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f26936a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f26937b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f26938c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Queue f26939e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private List f26940f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private Object f26941g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private boolean f26942h;

        private e() {
            this.f26936a = -1;
            this.f26937b = -1;
            this.f26938c = MinMaxPriorityQueue.this.f26927g;
        }

        private void a() {
            if (MinMaxPriorityQueue.this.f26927g != this.f26938c) {
                throw new ConcurrentModificationException();
            }
        }

        private boolean b(Iterable iterable, Object obj) {
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                if (it.next() == obj) {
                    it.remove();
                    return true;
                }
            }
            return false;
        }

        private void c(int i10) {
            if (this.f26937b < i10) {
                if (this.f26940f != null) {
                    while (i10 < MinMaxPriorityQueue.this.size() && b(this.f26940f, MinMaxPriorityQueue.this.f(i10))) {
                        i10++;
                    }
                }
                this.f26937b = i10;
            }
        }

        private boolean d(Object obj) {
            for (int i10 = 0; i10 < MinMaxPriorityQueue.this.f26926f; i10++) {
                if (MinMaxPriorityQueue.this.f26925e[i10] == obj) {
                    MinMaxPriorityQueue.this.n(i10);
                    return true;
                }
            }
            return false;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            a();
            c(this.f26936a + 1);
            if (this.f26937b < MinMaxPriorityQueue.this.size()) {
                return true;
            }
            Queue queue = this.f26939e;
            return (queue == null || queue.isEmpty()) ? false : true;
        }

        @Override // java.util.Iterator
        public E next() {
            a();
            c(this.f26936a + 1);
            if (this.f26937b < MinMaxPriorityQueue.this.size()) {
                int i10 = this.f26937b;
                this.f26936a = i10;
                this.f26942h = true;
                return (E) MinMaxPriorityQueue.this.f(i10);
            }
            if (this.f26939e != null) {
                this.f26936a = MinMaxPriorityQueue.this.size();
                E e10 = (E) this.f26939e.poll();
                this.f26941g = e10;
                if (e10 != null) {
                    this.f26942h = true;
                    return e10;
                }
            }
            throw new NoSuchElementException("iterator moved past last element in queue.");
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Iterator
        public void remove() {
            l2.e(this.f26942h);
            a();
            this.f26942h = false;
            this.f26938c++;
            if (this.f26936a >= MinMaxPriorityQueue.this.size()) {
                Object obj = this.f26941g;
                Objects.requireNonNull(obj);
                Preconditions.checkState(d(obj));
                this.f26941g = null;
                return;
            }
            d dVarN = MinMaxPriorityQueue.this.n(this.f26936a);
            if (dVarN != null) {
                if (this.f26939e == null || this.f26940f == null) {
                    this.f26939e = new ArrayDeque();
                    this.f26940f = new ArrayList(3);
                }
                if (!b(this.f26940f, dVarN.f26934a)) {
                    this.f26939e.add(dVarN.f26934a);
                }
                if (!b(this.f26939e, dVarN.f26935b)) {
                    this.f26940f.add(dVarN.f26935b);
                }
            }
            this.f26936a--;
            this.f26937b--;
        }
    }

    public static <E extends Comparable<E>> MinMaxPriorityQueue<E> create() {
        return new b(Ordering.natural()).create();
    }

    private int d() {
        int length = this.f26925e.length;
        return e(length < 64 ? (length + 1) * 2 : IntMath.checkedMultiply(length / 2, 3), this.f26924c);
    }

    private static int e(int i10, int i11) {
        return Math.min(i10 - 1, i11) + 1;
    }

    public static b expectedSize(int i10) {
        return new b(Ordering.natural()).expectedSize(i10);
    }

    private d g(int i10, Object obj) {
        c cVarJ = j(i10);
        int iF = cVarJ.f(i10);
        int iB = cVarJ.b(iF, obj);
        if (iB == iF) {
            return cVarJ.o(i10, iF, obj);
        }
        if (iB < i10) {
            return new d(obj, f(i10));
        }
        return null;
    }

    private int h() {
        int i10 = this.f26926f;
        if (i10 != 1) {
            return (i10 == 2 || this.f26923b.c(1, 2) <= 0) ? 1 : 2;
        }
        return 0;
    }

    private void i() {
        if (this.f26926f > this.f26925e.length) {
            Object[] objArr = new Object[d()];
            Object[] objArr2 = this.f26925e;
            System.arraycopy(objArr2, 0, objArr, 0, objArr2.length);
            this.f26925e = objArr;
        }
    }

    private c j(int i10) {
        return l(i10) ? this.f26922a : this.f26923b;
    }

    static int k(int i10, int i11, Iterable iterable) {
        if (i10 == -1) {
            i10 = 11;
        }
        if (iterable instanceof Collection) {
            i10 = Math.max(i10, ((Collection) iterable).size());
        }
        return e(i10, i11);
    }

    static boolean l(int i10) {
        int i11 = ~(~(i10 + 1));
        Preconditions.checkState(i11 > 0, "negative index");
        return (1431655765 & i11) > (i11 & (-1431655766));
    }

    private Object m(int i10) {
        Object objF = f(i10);
        n(i10);
        return objF;
    }

    public static b maximumSize(int i10) {
        return new b(Ordering.natural()).maximumSize(i10);
    }

    public static <B> b orderedBy(Comparator<B> comparator) {
        return new b(comparator);
    }

    @Override // java.util.AbstractQueue, java.util.AbstractCollection, java.util.Collection, java.util.Queue
    public boolean add(E e10) {
        offer(e10);
        return true;
    }

    @Override // java.util.AbstractQueue, java.util.AbstractCollection, java.util.Collection
    public boolean addAll(Collection<? extends E> collection) {
        Iterator<? extends E> it = collection.iterator();
        boolean z10 = false;
        while (it.hasNext()) {
            offer(it.next());
            z10 = true;
        }
        return z10;
    }

    @Override // java.util.AbstractQueue, java.util.AbstractCollection, java.util.Collection
    public void clear() {
        for (int i10 = 0; i10 < this.f26926f; i10++) {
            this.f26925e[i10] = null;
        }
        this.f26926f = 0;
    }

    public Comparator<? super E> comparator() {
        return this.f26922a.f26931a;
    }

    Object f(int i10) {
        Object obj = this.f26925e[i10];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public Iterator<E> iterator() {
        return new e();
    }

    d n(int i10) {
        Preconditions.checkPositionIndex(i10, this.f26926f);
        this.f26927g++;
        int i11 = this.f26926f - 1;
        this.f26926f = i11;
        if (i11 == i10) {
            this.f26925e[i11] = null;
            return null;
        }
        Object objF = f(i11);
        int iN = j(this.f26926f).n(objF);
        if (iN == i10) {
            this.f26925e[this.f26926f] = null;
            return null;
        }
        Object objF2 = f(this.f26926f);
        this.f26925e[this.f26926f] = null;
        d dVarG = g(i10, objF2);
        return iN < i10 ? dVarG == null ? new d(objF, objF2) : new d(objF, dVarG.f26935b) : dVarG;
    }

    @Override // java.util.Queue
    public boolean offer(E e10) {
        Preconditions.checkNotNull(e10);
        this.f26927g++;
        int i10 = this.f26926f;
        this.f26926f = i10 + 1;
        i();
        j(i10).a(i10, e10);
        return this.f26926f <= this.f26924c || pollLast() != e10;
    }

    @Override // java.util.Queue
    public E peek() {
        if (isEmpty()) {
            return null;
        }
        return (E) f(0);
    }

    public E peekFirst() {
        return peek();
    }

    public E peekLast() {
        if (isEmpty()) {
            return null;
        }
        return (E) f(h());
    }

    @Override // java.util.Queue
    public E poll() {
        if (isEmpty()) {
            return null;
        }
        return (E) m(0);
    }

    public E pollFirst() {
        return poll();
    }

    public E pollLast() {
        if (isEmpty()) {
            return null;
        }
        return (E) m(h());
    }

    public E removeFirst() {
        return remove();
    }

    public E removeLast() {
        if (isEmpty()) {
            throw new NoSuchElementException();
        }
        return (E) m(h());
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public int size() {
        return this.f26926f;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public Object[] toArray() {
        int i10 = this.f26926f;
        Object[] objArr = new Object[i10];
        System.arraycopy(this.f26925e, 0, objArr, 0, i10);
        return objArr;
    }

    private MinMaxPriorityQueue(b bVar, int i10) {
        Ordering orderingC = bVar.c();
        c cVar = new c(orderingC);
        this.f26922a = cVar;
        c cVar2 = new c(orderingC.reverse());
        this.f26923b = cVar2;
        cVar.f26932b = cVar2;
        cVar2.f26932b = cVar;
        this.f26924c = bVar.f26930c;
        this.f26925e = new Object[i10];
    }

    public static <E extends Comparable<E>> MinMaxPriorityQueue<E> create(Iterable<? extends E> iterable) {
        return new b(Ordering.natural()).create(iterable);
    }
}
