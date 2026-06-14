package com.google.common.collect;

import com.google.common.base.MoreObjects;
import com.google.common.base.Preconditions;
import com.google.common.collect.Multisets;
import com.google.common.collect.q4;
import com.google.common.primitives.Ints;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.Comparator;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NavigableSet;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes6.dex */
public final class TreeMultiset<E> extends h implements Serializable {
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final transient f f27210e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final transient GeneralRange f27211f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final transient e f27212g;

    private enum Aggregate {
        SIZE { // from class: com.google.common.collect.TreeMultiset.Aggregate.1
            @Override // com.google.common.collect.TreeMultiset.Aggregate
            int e(e eVar) {
                return eVar.f27226b;
            }

            @Override // com.google.common.collect.TreeMultiset.Aggregate
            long f(e eVar) {
                if (eVar == null) {
                    return 0L;
                }
                return eVar.f27228d;
            }
        },
        DISTINCT { // from class: com.google.common.collect.TreeMultiset.Aggregate.2
            @Override // com.google.common.collect.TreeMultiset.Aggregate
            int e(e eVar) {
                return 1;
            }

            @Override // com.google.common.collect.TreeMultiset.Aggregate
            long f(e eVar) {
                if (eVar == null) {
                    return 0L;
                }
                return eVar.f27227c;
            }
        };

        abstract int e(e eVar);

        abstract long f(e eVar);

        /* synthetic */ Aggregate(a aVar) {
            this();
        }
    }

    class a extends Multisets.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ e f27216a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ TreeMultiset f27217b;

        a(TreeMultiset treeMultiset, e eVar) {
            this.f27216a = eVar;
            this.f27217b = treeMultiset;
        }

        @Override // com.google.common.collect.Multisets.f, com.google.common.collect.q4.a
        public int getCount() {
            int iW = this.f27216a.w();
            return iW == 0 ? this.f27217b.count(getElement()) : iW;
        }

        @Override // com.google.common.collect.Multisets.f, com.google.common.collect.q4.a
        public E getElement() {
            return (E) this.f27216a.x();
        }
    }

    class b implements Iterator {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        e f27218a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        q4.a f27219b;

        b() {
            this.f27218a = TreeMultiset.this.x();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f27218a == null) {
                return false;
            }
            if (!TreeMultiset.this.f27211f.n(this.f27218a.x())) {
                return true;
            }
            this.f27218a = null;
            return false;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Iterator
        public void remove() {
            Preconditions.checkState(this.f27219b != null, "no calls to next() since the last call to remove()");
            TreeMultiset.this.setCount(this.f27219b.getElement(), 0);
            this.f27219b = null;
        }

        @Override // java.util.Iterator
        public q4.a next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            TreeMultiset treeMultiset = TreeMultiset.this;
            e eVar = this.f27218a;
            Objects.requireNonNull(eVar);
            q4.a aVarB = treeMultiset.B(eVar);
            this.f27219b = aVarB;
            if (this.f27218a.L() == TreeMultiset.this.f27212g) {
                this.f27218a = null;
            } else {
                this.f27218a = this.f27218a.L();
            }
            return aVarB;
        }
    }

    class c implements Iterator {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        e f27221a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        q4.a f27222b = null;

        c() {
            this.f27221a = TreeMultiset.this.y();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f27221a == null) {
                return false;
            }
            if (!TreeMultiset.this.f27211f.o(this.f27221a.x())) {
                return true;
            }
            this.f27221a = null;
            return false;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Iterator
        public void remove() {
            Preconditions.checkState(this.f27222b != null, "no calls to next() since the last call to remove()");
            TreeMultiset.this.setCount(this.f27222b.getElement(), 0);
            this.f27222b = null;
        }

        @Override // java.util.Iterator
        public q4.a next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            Objects.requireNonNull(this.f27221a);
            q4.a aVarB = TreeMultiset.this.B(this.f27221a);
            this.f27222b = aVarB;
            if (this.f27221a.z() == TreeMultiset.this.f27212g) {
                this.f27221a = null;
            } else {
                this.f27221a = this.f27221a.z();
            }
            return aVarB;
        }
    }

    static /* synthetic */ class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f27224a;

        static {
            int[] iArr = new int[BoundType.values().length];
            f27224a = iArr;
            try {
                iArr[BoundType.OPEN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f27224a[BoundType.CLOSED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    private static final class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Object f27234a;

        private f() {
        }

        void a() {
            this.f27234a = null;
        }

        public void checkAndSet(Object obj, Object obj2) {
            if (this.f27234a != obj) {
                throw new ConcurrentModificationException();
            }
            this.f27234a = obj2;
        }

        public Object get() {
            return this.f27234a;
        }

        /* synthetic */ f(a aVar) {
            this();
        }
    }

    TreeMultiset(f fVar, GeneralRange generalRange, e eVar) {
        super(generalRange.d());
        this.f27210e = fVar;
        this.f27211f = generalRange;
        this.f27212g = eVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void A(e eVar, e eVar2, e eVar3) {
        z(eVar, eVar2);
        z(eVar2, eVar3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public q4.a B(e eVar) {
        return new a(this, eVar);
    }

    public static <E extends Comparable> TreeMultiset<E> create() {
        return new TreeMultiset<>(Ordering.natural());
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        Object object = objectInputStream.readObject();
        Objects.requireNonNull(object);
        Comparator comparator = (Comparator) object;
        a5.a(h.class, "comparator").b(this, comparator);
        a5.a(TreeMultiset.class, "range").b(this, GeneralRange.a(comparator));
        a5.a(TreeMultiset.class, "rootReference").b(this, new f(null));
        e eVar = new e();
        a5.a(TreeMultiset.class, "header").b(this, eVar);
        z(eVar, eVar);
        a5.f(this, objectInputStream);
    }

    private long t(Aggregate aggregate, e eVar) {
        long jF;
        long jT;
        if (eVar == null) {
            return 0L;
        }
        int iCompare = comparator().compare(r4.a(this.f27211f.j()), eVar.x());
        if (iCompare > 0) {
            return t(aggregate, eVar.f27231g);
        }
        if (iCompare == 0) {
            int i10 = d.f27224a[this.f27211f.i().ordinal()];
            if (i10 != 1) {
                if (i10 == 2) {
                    return aggregate.f(eVar.f27231g);
                }
                throw new AssertionError();
            }
            jF = aggregate.e(eVar);
            jT = aggregate.f(eVar.f27231g);
        } else {
            jF = aggregate.f(eVar.f27231g) + ((long) aggregate.e(eVar));
            jT = t(aggregate, eVar.f27230f);
        }
        return jF + jT;
    }

    private long u(Aggregate aggregate, e eVar) {
        long jF;
        long jU;
        if (eVar == null) {
            return 0L;
        }
        int iCompare = comparator().compare(r4.a(this.f27211f.h()), eVar.x());
        if (iCompare < 0) {
            return u(aggregate, eVar.f27230f);
        }
        if (iCompare == 0) {
            int i10 = d.f27224a[this.f27211f.g().ordinal()];
            if (i10 != 1) {
                if (i10 == 2) {
                    return aggregate.f(eVar.f27230f);
                }
                throw new AssertionError();
            }
            jF = aggregate.e(eVar);
            jU = aggregate.f(eVar.f27230f);
        } else {
            jF = aggregate.f(eVar.f27230f) + ((long) aggregate.e(eVar));
            jU = u(aggregate, eVar.f27231g);
        }
        return jF + jU;
    }

    private long v(Aggregate aggregate) {
        e eVar = (e) this.f27210e.get();
        long jF = aggregate.f(eVar);
        if (this.f27211f.k()) {
            jF -= u(aggregate, eVar);
        }
        return this.f27211f.l() ? jF - t(aggregate, eVar) : jF;
    }

    static int w(e eVar) {
        if (eVar == null) {
            return 0;
        }
        return eVar.f27227c;
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeObject(elementSet().comparator());
        a5.k(this, objectOutputStream);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public e x() {
        e eVarL;
        e eVar = (e) this.f27210e.get();
        if (eVar == null) {
            return null;
        }
        if (this.f27211f.k()) {
            Object objA = r4.a(this.f27211f.h());
            eVarL = eVar.s(comparator(), objA);
            if (eVarL == null) {
                return null;
            }
            if (this.f27211f.g() == BoundType.OPEN && comparator().compare(objA, eVarL.x()) == 0) {
                eVarL = eVarL.L();
            }
        } else {
            eVarL = this.f27212g.L();
        }
        if (eVarL == this.f27212g || !this.f27211f.e(eVarL.x())) {
            return null;
        }
        return eVarL;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public e y() {
        e eVarZ;
        e eVar = (e) this.f27210e.get();
        if (eVar == null) {
            return null;
        }
        if (this.f27211f.l()) {
            Object objA = r4.a(this.f27211f.j());
            eVarZ = eVar.v(comparator(), objA);
            if (eVarZ == null) {
                return null;
            }
            if (this.f27211f.i() == BoundType.OPEN && comparator().compare(objA, eVarZ.x()) == 0) {
                eVarZ = eVarZ.z();
            }
        } else {
            eVarZ = this.f27212g.z();
        }
        if (eVarZ == this.f27212g || !this.f27211f.e(eVarZ.x())) {
            return null;
        }
        return eVarZ;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void z(e eVar, e eVar2) {
        eVar.f27233i = eVar2;
        eVar2.f27232h = eVar;
    }

    @Override // com.google.common.collect.d, com.google.common.collect.q4
    public int add(E e10, int i10) {
        l2.b(i10, "occurrences");
        if (i10 == 0) {
            return count(e10);
        }
        Preconditions.checkArgument(this.f27211f.e(e10));
        e eVar = (e) this.f27210e.get();
        if (eVar != null) {
            int[] iArr = new int[1];
            this.f27210e.checkAndSet(eVar, eVar.o(comparator(), e10, i10, iArr));
            return iArr[0];
        }
        comparator().compare(e10, e10);
        e eVar2 = new e(e10, i10);
        e eVar3 = this.f27212g;
        A(eVar3, eVar2, eVar3);
        this.f27210e.checkAndSet(eVar, eVar2);
        return 0;
    }

    @Override // com.google.common.collect.d, java.util.AbstractCollection, java.util.Collection
    public void clear() {
        if (this.f27211f.k() || this.f27211f.l()) {
            Iterators.b(i());
            return;
        }
        e eVarL = this.f27212g.L();
        while (true) {
            e eVar = this.f27212g;
            if (eVarL == eVar) {
                z(eVar, eVar);
                this.f27210e.a();
                return;
            }
            e eVarL2 = eVarL.L();
            eVarL.f27226b = 0;
            eVarL.f27230f = null;
            eVarL.f27231g = null;
            eVarL.f27232h = null;
            eVarL.f27233i = null;
            eVarL = eVarL2;
        }
    }

    @Override // com.google.common.collect.h, com.google.common.collect.e5, com.google.common.collect.c5
    public /* bridge */ /* synthetic */ Comparator comparator() {
        return super.comparator();
    }

    @Override // com.google.common.collect.d, java.util.AbstractCollection, java.util.Collection, com.google.common.collect.q4
    public /* bridge */ /* synthetic */ boolean contains(Object obj) {
        return super.contains(obj);
    }

    @Override // com.google.common.collect.h, com.google.common.collect.d, com.google.common.collect.q4
    public int count(Object obj) {
        try {
            e eVar = (e) this.f27210e.get();
            if (this.f27211f.e(obj) && eVar != null) {
                return eVar.t(comparator(), obj);
            }
        } catch (ClassCastException | NullPointerException unused) {
        }
        return 0;
    }

    @Override // com.google.common.collect.h, com.google.common.collect.e5
    public /* bridge */ /* synthetic */ e5 descendingMultiset() {
        return super.descendingMultiset();
    }

    @Override // com.google.common.collect.h, com.google.common.collect.d, com.google.common.collect.q4
    public /* bridge */ /* synthetic */ NavigableSet elementSet() {
        return super.elementSet();
    }

    @Override // com.google.common.collect.d, com.google.common.collect.q4
    public /* bridge */ /* synthetic */ Set entrySet() {
        return super.entrySet();
    }

    @Override // com.google.common.collect.h, com.google.common.collect.e5
    public /* bridge */ /* synthetic */ q4.a firstEntry() {
        return super.firstEntry();
    }

    @Override // com.google.common.collect.d
    int g() {
        return Ints.saturatedCast(v(Aggregate.DISTINCT));
    }

    @Override // com.google.common.collect.d
    Iterator h() {
        return Multisets.e(i());
    }

    @Override // com.google.common.collect.h, com.google.common.collect.e5
    public e5 headMultiset(E e10, BoundType boundType) {
        return new TreeMultiset(this.f27210e, this.f27211f.m(GeneralRange.p(comparator(), e10, boundType)), this.f27212g);
    }

    @Override // com.google.common.collect.d
    Iterator i() {
        return new b();
    }

    @Override // com.google.common.collect.d, java.util.AbstractCollection, java.util.Collection
    public /* bridge */ /* synthetic */ boolean isEmpty() {
        return super.isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, com.google.common.collect.q4
    public Iterator<E> iterator() {
        return Multisets.h(this);
    }

    @Override // com.google.common.collect.h
    Iterator l() {
        return new c();
    }

    @Override // com.google.common.collect.h, com.google.common.collect.e5
    public /* bridge */ /* synthetic */ q4.a lastEntry() {
        return super.lastEntry();
    }

    @Override // com.google.common.collect.h, com.google.common.collect.e5
    public /* bridge */ /* synthetic */ q4.a pollFirstEntry() {
        return super.pollFirstEntry();
    }

    @Override // com.google.common.collect.h, com.google.common.collect.e5
    public /* bridge */ /* synthetic */ q4.a pollLastEntry() {
        return super.pollLastEntry();
    }

    @Override // com.google.common.collect.d, com.google.common.collect.q4
    public int remove(Object obj, int i10) {
        l2.b(i10, "occurrences");
        if (i10 == 0) {
            return count(obj);
        }
        e eVar = (e) this.f27210e.get();
        int[] iArr = new int[1];
        try {
            if (this.f27211f.e(obj) && eVar != null) {
                this.f27210e.checkAndSet(eVar, eVar.E(comparator(), obj, i10, iArr));
                return iArr[0];
            }
        } catch (ClassCastException | NullPointerException unused) {
        }
        return 0;
    }

    @Override // com.google.common.collect.d, com.google.common.collect.q4
    public int setCount(E e10, int i10) {
        l2.b(i10, "count");
        if (!this.f27211f.e(e10)) {
            Preconditions.checkArgument(i10 == 0);
            return 0;
        }
        e eVar = (e) this.f27210e.get();
        if (eVar == null) {
            if (i10 > 0) {
                add(e10, i10);
            }
            return 0;
        }
        int[] iArr = new int[1];
        this.f27210e.checkAndSet(eVar, eVar.K(comparator(), e10, i10, iArr));
        return iArr[0];
    }

    @Override // java.util.AbstractCollection, java.util.Collection, com.google.common.collect.q4
    public int size() {
        return Ints.saturatedCast(v(Aggregate.SIZE));
    }

    @Override // com.google.common.collect.h, com.google.common.collect.e5
    public /* bridge */ /* synthetic */ e5 subMultiset(Object obj, BoundType boundType, Object obj2, BoundType boundType2) {
        return super.subMultiset(obj, boundType, obj2, boundType2);
    }

    @Override // com.google.common.collect.h, com.google.common.collect.e5
    public e5 tailMultiset(E e10, BoundType boundType) {
        return new TreeMultiset(this.f27210e, this.f27211f.m(GeneralRange.f(comparator(), e10, boundType)), this.f27212g);
    }

    public static <E> TreeMultiset<E> create(Comparator<? super E> comparator) {
        return comparator == null ? new TreeMultiset<>(Ordering.natural()) : new TreeMultiset<>(comparator);
    }

    public static <E extends Comparable> TreeMultiset<E> create(Iterable<? extends E> iterable) {
        TreeMultiset<E> treeMultisetCreate = create();
        Iterables.addAll(treeMultisetCreate, iterable);
        return treeMultisetCreate;
    }

    TreeMultiset(Comparator comparator) {
        super(comparator);
        this.f27211f = GeneralRange.a(comparator);
        e eVar = new e();
        this.f27212g = eVar;
        z(eVar, eVar);
        this.f27210e = new f(null);
    }

    private static final class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Object f27225a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f27226b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f27227c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private long f27228d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f27229e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private e f27230f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private e f27231g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private e f27232h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private e f27233i;

        e(Object obj, int i10) {
            Preconditions.checkArgument(i10 > 0);
            this.f27225a = obj;
            this.f27226b = i10;
            this.f27228d = i10;
            this.f27227c = 1;
            this.f27229e = 1;
            this.f27230f = null;
            this.f27231g = null;
        }

        private e A() {
            int iR = r();
            if (iR == -2) {
                Objects.requireNonNull(this.f27231g);
                if (this.f27231g.r() > 0) {
                    this.f27231g = this.f27231g.I();
                }
                return H();
            }
            if (iR != 2) {
                C();
                return this;
            }
            Objects.requireNonNull(this.f27230f);
            if (this.f27230f.r() < 0) {
                this.f27230f = this.f27230f.H();
            }
            return I();
        }

        private void B() {
            D();
            C();
        }

        private void C() {
            this.f27229e = Math.max(y(this.f27230f), y(this.f27231g)) + 1;
        }

        private void D() {
            this.f27227c = TreeMultiset.w(this.f27230f) + 1 + TreeMultiset.w(this.f27231g);
            this.f27228d = ((long) this.f27226b) + M(this.f27230f) + M(this.f27231g);
        }

        private e F(e eVar) {
            e eVar2 = this.f27231g;
            if (eVar2 == null) {
                return this.f27230f;
            }
            this.f27231g = eVar2.F(eVar);
            this.f27227c--;
            this.f27228d -= (long) eVar.f27226b;
            return A();
        }

        private e G(e eVar) {
            e eVar2 = this.f27230f;
            if (eVar2 == null) {
                return this.f27231g;
            }
            this.f27230f = eVar2.G(eVar);
            this.f27227c--;
            this.f27228d -= (long) eVar.f27226b;
            return A();
        }

        private e H() {
            Preconditions.checkState(this.f27231g != null);
            e eVar = this.f27231g;
            this.f27231g = eVar.f27230f;
            eVar.f27230f = this;
            eVar.f27228d = this.f27228d;
            eVar.f27227c = this.f27227c;
            B();
            eVar.C();
            return eVar;
        }

        private e I() {
            Preconditions.checkState(this.f27230f != null);
            e eVar = this.f27230f;
            this.f27230f = eVar.f27231g;
            eVar.f27231g = this;
            eVar.f27228d = this.f27228d;
            eVar.f27227c = this.f27227c;
            B();
            eVar.C();
            return eVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public e L() {
            e eVar = this.f27233i;
            Objects.requireNonNull(eVar);
            return eVar;
        }

        private static long M(e eVar) {
            if (eVar == null) {
                return 0L;
            }
            return eVar.f27228d;
        }

        private e p(Object obj, int i10) {
            this.f27230f = new e(obj, i10);
            TreeMultiset.A(z(), this.f27230f, this);
            this.f27229e = Math.max(2, this.f27229e);
            this.f27227c++;
            this.f27228d += (long) i10;
            return this;
        }

        private e q(Object obj, int i10) {
            e eVar = new e(obj, i10);
            this.f27231g = eVar;
            TreeMultiset.A(this, eVar, L());
            this.f27229e = Math.max(2, this.f27229e);
            this.f27227c++;
            this.f27228d += (long) i10;
            return this;
        }

        private int r() {
            return y(this.f27230f) - y(this.f27231g);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public e s(Comparator comparator, Object obj) {
            int iCompare = comparator.compare(obj, x());
            if (iCompare < 0) {
                e eVar = this.f27230f;
                return eVar == null ? this : (e) MoreObjects.firstNonNull(eVar.s(comparator, obj), this);
            }
            if (iCompare == 0) {
                return this;
            }
            e eVar2 = this.f27231g;
            if (eVar2 == null) {
                return null;
            }
            return eVar2.s(comparator, obj);
        }

        private e u() {
            int i10 = this.f27226b;
            this.f27226b = 0;
            TreeMultiset.z(z(), L());
            e eVar = this.f27230f;
            if (eVar == null) {
                return this.f27231g;
            }
            e eVar2 = this.f27231g;
            if (eVar2 == null) {
                return eVar;
            }
            if (eVar.f27229e >= eVar2.f27229e) {
                e eVarZ = z();
                eVarZ.f27230f = this.f27230f.F(eVarZ);
                eVarZ.f27231g = this.f27231g;
                eVarZ.f27227c = this.f27227c - 1;
                eVarZ.f27228d = this.f27228d - ((long) i10);
                return eVarZ.A();
            }
            e eVarL = L();
            eVarL.f27231g = this.f27231g.G(eVarL);
            eVarL.f27230f = this.f27230f;
            eVarL.f27227c = this.f27227c - 1;
            eVarL.f27228d = this.f27228d - ((long) i10);
            return eVarL.A();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public e v(Comparator comparator, Object obj) {
            int iCompare = comparator.compare(obj, x());
            if (iCompare > 0) {
                e eVar = this.f27231g;
                return eVar == null ? this : (e) MoreObjects.firstNonNull(eVar.v(comparator, obj), this);
            }
            if (iCompare == 0) {
                return this;
            }
            e eVar2 = this.f27230f;
            if (eVar2 == null) {
                return null;
            }
            return eVar2.v(comparator, obj);
        }

        private static int y(e eVar) {
            if (eVar == null) {
                return 0;
            }
            return eVar.f27229e;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public e z() {
            e eVar = this.f27232h;
            Objects.requireNonNull(eVar);
            return eVar;
        }

        e E(Comparator comparator, Object obj, int i10, int[] iArr) {
            int iCompare = comparator.compare(obj, x());
            if (iCompare < 0) {
                e eVar = this.f27230f;
                if (eVar == null) {
                    iArr[0] = 0;
                    return this;
                }
                this.f27230f = eVar.E(comparator, obj, i10, iArr);
                int i11 = iArr[0];
                if (i11 > 0) {
                    if (i10 >= i11) {
                        this.f27227c--;
                        this.f27228d -= (long) i11;
                    } else {
                        this.f27228d -= (long) i10;
                    }
                }
                return i11 == 0 ? this : A();
            }
            if (iCompare <= 0) {
                int i12 = this.f27226b;
                iArr[0] = i12;
                if (i10 >= i12) {
                    return u();
                }
                this.f27226b = i12 - i10;
                this.f27228d -= (long) i10;
                return this;
            }
            e eVar2 = this.f27231g;
            if (eVar2 == null) {
                iArr[0] = 0;
                return this;
            }
            this.f27231g = eVar2.E(comparator, obj, i10, iArr);
            int i13 = iArr[0];
            if (i13 > 0) {
                if (i10 >= i13) {
                    this.f27227c--;
                    this.f27228d -= (long) i13;
                } else {
                    this.f27228d -= (long) i10;
                }
            }
            return A();
        }

        e J(Comparator comparator, Object obj, int i10, int i11, int[] iArr) {
            int iCompare = comparator.compare(obj, x());
            if (iCompare < 0) {
                e eVar = this.f27230f;
                if (eVar == null) {
                    iArr[0] = 0;
                    return (i10 != 0 || i11 <= 0) ? this : p(obj, i11);
                }
                this.f27230f = eVar.J(comparator, obj, i10, i11, iArr);
                int i12 = iArr[0];
                if (i12 == i10) {
                    if (i11 == 0 && i12 != 0) {
                        this.f27227c--;
                    } else if (i11 > 0 && i12 == 0) {
                        this.f27227c++;
                    }
                    this.f27228d += (long) (i11 - i12);
                }
                return A();
            }
            if (iCompare <= 0) {
                int i13 = this.f27226b;
                iArr[0] = i13;
                if (i10 == i13) {
                    if (i11 == 0) {
                        return u();
                    }
                    this.f27228d += (long) (i11 - i13);
                    this.f27226b = i11;
                }
                return this;
            }
            e eVar2 = this.f27231g;
            if (eVar2 == null) {
                iArr[0] = 0;
                return (i10 != 0 || i11 <= 0) ? this : q(obj, i11);
            }
            this.f27231g = eVar2.J(comparator, obj, i10, i11, iArr);
            int i14 = iArr[0];
            if (i14 == i10) {
                if (i11 == 0 && i14 != 0) {
                    this.f27227c--;
                } else if (i11 > 0 && i14 == 0) {
                    this.f27227c++;
                }
                this.f27228d += (long) (i11 - i14);
            }
            return A();
        }

        e K(Comparator comparator, Object obj, int i10, int[] iArr) {
            int iCompare = comparator.compare(obj, x());
            if (iCompare < 0) {
                e eVar = this.f27230f;
                if (eVar == null) {
                    iArr[0] = 0;
                    return i10 > 0 ? p(obj, i10) : this;
                }
                this.f27230f = eVar.K(comparator, obj, i10, iArr);
                if (i10 == 0 && iArr[0] != 0) {
                    this.f27227c--;
                } else if (i10 > 0 && iArr[0] == 0) {
                    this.f27227c++;
                }
                this.f27228d += (long) (i10 - iArr[0]);
                return A();
            }
            if (iCompare <= 0) {
                int i11 = this.f27226b;
                iArr[0] = i11;
                if (i10 == 0) {
                    return u();
                }
                this.f27228d += (long) (i10 - i11);
                this.f27226b = i10;
                return this;
            }
            e eVar2 = this.f27231g;
            if (eVar2 == null) {
                iArr[0] = 0;
                return i10 > 0 ? q(obj, i10) : this;
            }
            this.f27231g = eVar2.K(comparator, obj, i10, iArr);
            if (i10 == 0 && iArr[0] != 0) {
                this.f27227c--;
            } else if (i10 > 0 && iArr[0] == 0) {
                this.f27227c++;
            }
            this.f27228d += (long) (i10 - iArr[0]);
            return A();
        }

        e o(Comparator comparator, Object obj, int i10, int[] iArr) {
            int iCompare = comparator.compare(obj, x());
            if (iCompare < 0) {
                e eVar = this.f27230f;
                if (eVar == null) {
                    iArr[0] = 0;
                    return p(obj, i10);
                }
                int i11 = eVar.f27229e;
                e eVarO = eVar.o(comparator, obj, i10, iArr);
                this.f27230f = eVarO;
                if (iArr[0] == 0) {
                    this.f27227c++;
                }
                this.f27228d += (long) i10;
                return eVarO.f27229e == i11 ? this : A();
            }
            if (iCompare <= 0) {
                int i12 = this.f27226b;
                iArr[0] = i12;
                long j10 = i10;
                Preconditions.checkArgument(((long) i12) + j10 <= 2147483647L);
                this.f27226b += i10;
                this.f27228d += j10;
                return this;
            }
            e eVar2 = this.f27231g;
            if (eVar2 == null) {
                iArr[0] = 0;
                return q(obj, i10);
            }
            int i13 = eVar2.f27229e;
            e eVarO2 = eVar2.o(comparator, obj, i10, iArr);
            this.f27231g = eVarO2;
            if (iArr[0] == 0) {
                this.f27227c++;
            }
            this.f27228d += (long) i10;
            return eVarO2.f27229e == i13 ? this : A();
        }

        int t(Comparator comparator, Object obj) {
            int iCompare = comparator.compare(obj, x());
            if (iCompare < 0) {
                e eVar = this.f27230f;
                if (eVar == null) {
                    return 0;
                }
                return eVar.t(comparator, obj);
            }
            if (iCompare <= 0) {
                return this.f27226b;
            }
            e eVar2 = this.f27231g;
            if (eVar2 == null) {
                return 0;
            }
            return eVar2.t(comparator, obj);
        }

        public String toString() {
            return Multisets.immutableEntry(x(), w()).toString();
        }

        int w() {
            return this.f27226b;
        }

        Object x() {
            return r4.a(this.f27225a);
        }

        e() {
            this.f27225a = null;
            this.f27226b = 1;
        }
    }

    @Override // com.google.common.collect.d, com.google.common.collect.q4
    public boolean setCount(E e10, int i10, int i11) {
        l2.b(i11, "newCount");
        l2.b(i10, "oldCount");
        Preconditions.checkArgument(this.f27211f.e(e10));
        e eVar = (e) this.f27210e.get();
        if (eVar != null) {
            int[] iArr = new int[1];
            this.f27210e.checkAndSet(eVar, eVar.J(comparator(), e10, i10, i11, iArr));
            return iArr[0] == i10;
        }
        if (i10 != 0) {
            return false;
        }
        if (i11 > 0) {
            add(e10, i11);
        }
        return true;
    }
}
