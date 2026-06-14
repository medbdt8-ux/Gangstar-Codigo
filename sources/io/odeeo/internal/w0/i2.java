package io.odeeo.internal.w0;

import io.odeeo.internal.w0.e3;
import io.odeeo.internal.w0.h2;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Set;

/* JADX INFO: loaded from: classes10.dex */
public final class i2 {

    /* JADX INFO: Add missing generic type declarations: [E] */
    public static class a<E> extends m<E> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ h2 f75904c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ h2 f75905d;

        /* JADX INFO: renamed from: io.odeeo.internal.w0.i2$a$a, reason: collision with other inner class name */
        public class C1041a extends io.odeeo.internal.w0.b<h2.a<E>> {

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ Iterator f75906c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final /* synthetic */ Iterator f75907d;

            public C1041a(Iterator it, Iterator it2) {
                this.f75906c = it;
                this.f75907d = it2;
            }

            @Override // io.odeeo.internal.w0.b
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public h2.a<E> computeNext() {
                if (this.f75906c.hasNext()) {
                    h2.a aVar = (h2.a) this.f75906c.next();
                    Object element = aVar.getElement();
                    return i2.immutableEntry(element, Math.max(aVar.getCount(), a.this.f75905d.count(element)));
                }
                while (this.f75907d.hasNext()) {
                    h2.a aVar2 = (h2.a) this.f75907d.next();
                    Object element2 = aVar2.getElement();
                    if (!a.this.f75904c.contains(element2)) {
                        return i2.immutableEntry(element2, aVar2.getCount());
                    }
                }
                return a();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(h2 h2Var, h2 h2Var2) {
            super(null);
            this.f75904c = h2Var;
            this.f75905d = h2Var2;
        }

        @Override // io.odeeo.internal.w0.h
        public Set<E> a() {
            return e3.union(this.f75904c.elementSet(), this.f75905d.elementSet());
        }

        @Override // io.odeeo.internal.w0.h, java.util.AbstractCollection, java.util.Collection, io.odeeo.internal.w0.h2
        public boolean contains(Object obj) {
            return this.f75904c.contains(obj) || this.f75905d.contains(obj);
        }

        @Override // io.odeeo.internal.w0.h, io.odeeo.internal.w0.h2
        public int count(Object obj) {
            return Math.max(this.f75904c.count(obj), this.f75905d.count(obj));
        }

        @Override // io.odeeo.internal.w0.h
        public Iterator<E> d() {
            throw new AssertionError("should never be called");
        }

        @Override // io.odeeo.internal.w0.h
        public Iterator<h2.a<E>> e() {
            return new C1041a(this.f75904c.entrySet().iterator(), this.f75905d.entrySet().iterator());
        }

        @Override // io.odeeo.internal.w0.h, java.util.AbstractCollection, java.util.Collection
        public boolean isEmpty() {
            return this.f75904c.isEmpty() && this.f75905d.isEmpty();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [E] */
    public static class b<E> extends m<E> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ h2 f75909c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ h2 f75910d;

        public class a extends io.odeeo.internal.w0.b<h2.a<E>> {

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ Iterator f75911c;

            public a(Iterator it) {
                this.f75911c = it;
            }

            @Override // io.odeeo.internal.w0.b
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public h2.a<E> computeNext() {
                while (this.f75911c.hasNext()) {
                    h2.a aVar = (h2.a) this.f75911c.next();
                    Object element = aVar.getElement();
                    int iMin = Math.min(aVar.getCount(), b.this.f75910d.count(element));
                    if (iMin > 0) {
                        return i2.immutableEntry(element, iMin);
                    }
                }
                return a();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(h2 h2Var, h2 h2Var2) {
            super(null);
            this.f75909c = h2Var;
            this.f75910d = h2Var2;
        }

        @Override // io.odeeo.internal.w0.h
        public Set<E> a() {
            return e3.intersection(this.f75909c.elementSet(), this.f75910d.elementSet());
        }

        @Override // io.odeeo.internal.w0.h, io.odeeo.internal.w0.h2
        public int count(Object obj) {
            int iCount = this.f75909c.count(obj);
            if (iCount == 0) {
                return 0;
            }
            return Math.min(iCount, this.f75910d.count(obj));
        }

        @Override // io.odeeo.internal.w0.h
        public Iterator<E> d() {
            throw new AssertionError("should never be called");
        }

        @Override // io.odeeo.internal.w0.h
        public Iterator<h2.a<E>> e() {
            return new a(this.f75909c.entrySet().iterator());
        }
    }

    /* JADX INFO: Add missing generic type declarations: [E] */
    public static class c<E> extends m<E> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ h2 f75913c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ h2 f75914d;

        public class a extends io.odeeo.internal.w0.b<h2.a<E>> {

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ Iterator f75915c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final /* synthetic */ Iterator f75916d;

            public a(Iterator it, Iterator it2) {
                this.f75915c = it;
                this.f75916d = it2;
            }

            @Override // io.odeeo.internal.w0.b
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public h2.a<E> computeNext() {
                if (this.f75915c.hasNext()) {
                    h2.a aVar = (h2.a) this.f75915c.next();
                    Object element = aVar.getElement();
                    return i2.immutableEntry(element, aVar.getCount() + c.this.f75914d.count(element));
                }
                while (this.f75916d.hasNext()) {
                    h2.a aVar2 = (h2.a) this.f75916d.next();
                    Object element2 = aVar2.getElement();
                    if (!c.this.f75913c.contains(element2)) {
                        return i2.immutableEntry(element2, aVar2.getCount());
                    }
                }
                return a();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(h2 h2Var, h2 h2Var2) {
            super(null);
            this.f75913c = h2Var;
            this.f75914d = h2Var2;
        }

        @Override // io.odeeo.internal.w0.h
        public Set<E> a() {
            return e3.union(this.f75913c.elementSet(), this.f75914d.elementSet());
        }

        @Override // io.odeeo.internal.w0.h, java.util.AbstractCollection, java.util.Collection, io.odeeo.internal.w0.h2
        public boolean contains(Object obj) {
            return this.f75913c.contains(obj) || this.f75914d.contains(obj);
        }

        @Override // io.odeeo.internal.w0.h, io.odeeo.internal.w0.h2
        public int count(Object obj) {
            return this.f75913c.count(obj) + this.f75914d.count(obj);
        }

        @Override // io.odeeo.internal.w0.h
        public Iterator<E> d() {
            throw new AssertionError("should never be called");
        }

        @Override // io.odeeo.internal.w0.h
        public Iterator<h2.a<E>> e() {
            return new a(this.f75913c.entrySet().iterator(), this.f75914d.entrySet().iterator());
        }

        @Override // io.odeeo.internal.w0.h, java.util.AbstractCollection, java.util.Collection
        public boolean isEmpty() {
            return this.f75913c.isEmpty() && this.f75914d.isEmpty();
        }

        @Override // io.odeeo.internal.w0.i2.m, java.util.AbstractCollection, java.util.Collection, io.odeeo.internal.w0.h2
        public int size() {
            return io.odeeo.internal.x0.a.saturatedAdd(this.f75913c.size(), this.f75914d.size());
        }
    }

    /* JADX INFO: Add missing generic type declarations: [E] */
    public static class d<E> extends m<E> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ h2 f75918c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ h2 f75919d;

        public class a extends io.odeeo.internal.w0.b<E> {

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ Iterator f75920c;

            public a(Iterator it) {
                this.f75920c = it;
            }

            /* JADX WARN: Type inference fix 'apply assigned field type' failed
            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
             */
            @Override // io.odeeo.internal.w0.b
            public E computeNext() {
                while (this.f75920c.hasNext()) {
                    h2.a aVar = (h2.a) this.f75920c.next();
                    E e10 = (E) aVar.getElement();
                    if (aVar.getCount() > d.this.f75919d.count(e10)) {
                        return e10;
                    }
                }
                return a();
            }
        }

        public class b extends io.odeeo.internal.w0.b<h2.a<E>> {

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ Iterator f75922c;

            public b(Iterator it) {
                this.f75922c = it;
            }

            @Override // io.odeeo.internal.w0.b
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public h2.a<E> computeNext() {
                while (this.f75922c.hasNext()) {
                    h2.a aVar = (h2.a) this.f75922c.next();
                    Object element = aVar.getElement();
                    int count = aVar.getCount() - d.this.f75919d.count(element);
                    if (count > 0) {
                        return i2.immutableEntry(element, count);
                    }
                }
                return a();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(h2 h2Var, h2 h2Var2) {
            super(null);
            this.f75918c = h2Var;
            this.f75919d = h2Var2;
        }

        @Override // io.odeeo.internal.w0.i2.m, io.odeeo.internal.w0.h
        public int c() {
            return w1.size(e());
        }

        @Override // io.odeeo.internal.w0.i2.m, io.odeeo.internal.w0.h, java.util.AbstractCollection, java.util.Collection
        public void clear() {
            throw new UnsupportedOperationException();
        }

        @Override // io.odeeo.internal.w0.h, io.odeeo.internal.w0.h2
        public int count(Object obj) {
            int iCount = this.f75918c.count(obj);
            if (iCount == 0) {
                return 0;
            }
            return Math.max(0, iCount - this.f75919d.count(obj));
        }

        @Override // io.odeeo.internal.w0.h
        public Iterator<E> d() {
            return new a(this.f75918c.entrySet().iterator());
        }

        @Override // io.odeeo.internal.w0.h
        public Iterator<h2.a<E>> e() {
            return new b(this.f75918c.entrySet().iterator());
        }
    }

    public static abstract class e<E> implements h2.a<E> {
        @Override // io.odeeo.internal.w0.h2.a
        public boolean equals(Object obj) {
            if (!(obj instanceof h2.a)) {
                return false;
            }
            h2.a aVar = (h2.a) obj;
            return getCount() == aVar.getCount() && io.odeeo.internal.v0.p.equal(getElement(), aVar.getElement());
        }

        @Override // io.odeeo.internal.w0.h2.a
        public abstract /* synthetic */ int getCount();

        @Override // io.odeeo.internal.w0.h2.a
        public abstract /* synthetic */ Object getElement();

        @Override // io.odeeo.internal.w0.h2.a
        public int hashCode() {
            Object element = getElement();
            return (element == null ? 0 : element.hashCode()) ^ getCount();
        }

        @Override // io.odeeo.internal.w0.h2.a
        public String toString() {
            String strValueOf = String.valueOf(getElement());
            int count = getCount();
            if (count == 1) {
                return strValueOf;
            }
            return strValueOf + " x " + count;
        }
    }

    public static final class f implements Comparator<h2.a<?>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final f f75924a = new f();

        @Override // java.util.Comparator
        public int compare(h2.a<?> aVar, h2.a<?> aVar2) {
            return aVar2.getCount() - aVar.getCount();
        }
    }

    public static abstract class g<E> extends e3.j<E> {
        public abstract h2<E> a();

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            a().clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return a().contains(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean containsAll(Collection<?> collection) {
            return a().containsAll(collection);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean isEmpty() {
            return a().isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public abstract Iterator<E> iterator();

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            return a().remove(obj, Integer.MAX_VALUE) > 0;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return a().entrySet().size();
        }
    }

    public static abstract class h<E> extends e3.j<h2.a<E>> {
        public abstract h2<E> a();

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            a().clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            if (!(obj instanceof h2.a)) {
                return false;
            }
            h2.a aVar = (h2.a) obj;
            return aVar.getCount() > 0 && a().count(aVar.getElement()) == aVar.getCount();
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            if (obj instanceof h2.a) {
                h2.a aVar = (h2.a) obj;
                Object element = aVar.getElement();
                int count = aVar.getCount();
                if (count != 0) {
                    return a().setCount(element, count, 0);
                }
            }
            return false;
        }
    }

    public static final class i<E> extends m<E> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final h2<E> f75925c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final io.odeeo.internal.v0.v<? super E> f75926d;

        public class a implements io.odeeo.internal.v0.v<h2.a<E>> {
            public a() {
            }

            @Override // io.odeeo.internal.v0.v
            public boolean apply(h2.a<E> aVar) {
                return i.this.f75926d.apply(aVar.getElement());
            }
        }

        public i(h2<E> h2Var, io.odeeo.internal.v0.v<? super E> vVar) {
            super(null);
            this.f75925c = (h2) io.odeeo.internal.v0.u.checkNotNull(h2Var);
            this.f75926d = (io.odeeo.internal.v0.v) io.odeeo.internal.v0.u.checkNotNull(vVar);
        }

        @Override // io.odeeo.internal.w0.h
        public Set<E> a() {
            return e3.filter(this.f75925c.elementSet(), this.f75926d);
        }

        @Override // io.odeeo.internal.w0.h, io.odeeo.internal.w0.h2
        public int add(E e10, int i10) {
            io.odeeo.internal.v0.u.checkArgument(this.f75926d.apply(e10), "Element %s does not match predicate %s", e10, this.f75926d);
            return this.f75925c.add(e10, i10);
        }

        @Override // io.odeeo.internal.w0.h
        public Set<h2.a<E>> b() {
            return e3.filter(this.f75925c.entrySet(), new a());
        }

        @Override // io.odeeo.internal.w0.h, io.odeeo.internal.w0.h2
        public int count(Object obj) {
            int iCount = this.f75925c.count(obj);
            if (iCount <= 0 || !this.f75926d.apply(obj)) {
                return 0;
            }
            return iCount;
        }

        @Override // io.odeeo.internal.w0.h
        public Iterator<E> d() {
            throw new AssertionError("should never be called");
        }

        @Override // io.odeeo.internal.w0.h
        public Iterator<h2.a<E>> e() {
            throw new AssertionError("should never be called");
        }

        @Override // io.odeeo.internal.w0.h, io.odeeo.internal.w0.h2
        public int remove(Object obj, int i10) {
            r.a(i10, "occurrences");
            if (i10 == 0) {
                return count(obj);
            }
            if (contains(obj)) {
                return this.f75925c.remove(obj, i10);
            }
            return 0;
        }

        @Override // io.odeeo.internal.w0.i2.m, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, io.odeeo.internal.w0.h2
        public q3<E> iterator() {
            return w1.filter(this.f75925c.iterator(), this.f75926d);
        }
    }

    public static class j<E> extends e<E> implements Serializable {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final E f75928a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f75929b;

        public j(E e10, int i10) {
            this.f75928a = e10;
            this.f75929b = i10;
            r.a(i10, "count");
        }

        @Override // io.odeeo.internal.w0.i2.e, io.odeeo.internal.w0.h2.a
        public final int getCount() {
            return this.f75929b;
        }

        @Override // io.odeeo.internal.w0.i2.e, io.odeeo.internal.w0.h2.a
        public final E getElement() {
            return this.f75928a;
        }

        public j<E> nextInBucket() {
            return null;
        }
    }

    public static final class k<E> implements Iterator<E> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final h2<E> f75930a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Iterator<h2.a<E>> f75931b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public h2.a<E> f75932c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f75933d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f75934e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f75935f;

        public k(h2<E> h2Var, Iterator<h2.a<E>> it) {
            this.f75930a = h2Var;
            this.f75931b = it;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f75933d > 0 || this.f75931b.hasNext();
        }

        @Override // java.util.Iterator
        public E next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            if (this.f75933d == 0) {
                h2.a<E> next = this.f75931b.next();
                this.f75932c = next;
                int count = next.getCount();
                this.f75933d = count;
                this.f75934e = count;
            }
            this.f75933d--;
            this.f75935f = true;
            return this.f75932c.getElement();
        }

        @Override // java.util.Iterator
        public void remove() {
            r.a(this.f75935f);
            if (this.f75934e == 1) {
                this.f75931b.remove();
            } else {
                this.f75930a.remove(this.f75932c.getElement());
            }
            this.f75934e--;
            this.f75935f = false;
        }
    }

    public static class l<E> extends v0<E> implements Serializable {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final h2<? extends E> f75936a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public transient Set<E> f75937b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public transient Set<h2.a<E>> f75938c;

        public l(h2<? extends E> h2Var) {
            this.f75936a = h2Var;
        }

        @Override // io.odeeo.internal.w0.p0, java.util.Collection, java.util.Set
        public boolean add(E e10) {
            throw new UnsupportedOperationException();
        }

        @Override // io.odeeo.internal.w0.p0, java.util.Collection, java.util.Set
        public boolean addAll(Collection<? extends E> collection) {
            throw new UnsupportedOperationException();
        }

        @Override // io.odeeo.internal.w0.v0, io.odeeo.internal.w0.p0, io.odeeo.internal.w0.x0
        /* JADX INFO: renamed from: c */
        public h2<E> delegate() {
            return this.f75936a;
        }

        @Override // io.odeeo.internal.w0.p0, java.util.Collection
        public void clear() {
            throw new UnsupportedOperationException();
        }

        public Set<E> d() {
            return Collections.unmodifiableSet(this.f75936a.elementSet());
        }

        @Override // io.odeeo.internal.w0.v0, io.odeeo.internal.w0.h2
        public Set<E> elementSet() {
            Set<E> set = this.f75937b;
            if (set != null) {
                return set;
            }
            Set<E> setD = d();
            this.f75937b = setD;
            return setD;
        }

        @Override // io.odeeo.internal.w0.v0, io.odeeo.internal.w0.h2
        public Set<h2.a<E>> entrySet() {
            Set<h2.a<E>> set = this.f75938c;
            if (set != null) {
                return set;
            }
            Set<h2.a<E>> setUnmodifiableSet = Collections.unmodifiableSet(this.f75936a.entrySet());
            this.f75938c = setUnmodifiableSet;
            return setUnmodifiableSet;
        }

        @Override // io.odeeo.internal.w0.p0, java.util.Collection, java.lang.Iterable
        public Iterator<E> iterator() {
            return w1.unmodifiableIterator(this.f75936a.iterator());
        }

        @Override // io.odeeo.internal.w0.p0, java.util.Collection, io.odeeo.internal.w0.h2
        public boolean remove(Object obj) {
            throw new UnsupportedOperationException();
        }

        @Override // io.odeeo.internal.w0.p0, java.util.Collection, io.odeeo.internal.w0.h2
        public boolean removeAll(Collection<?> collection) {
            throw new UnsupportedOperationException();
        }

        @Override // io.odeeo.internal.w0.p0, java.util.Collection, io.odeeo.internal.w0.h2
        public boolean retainAll(Collection<?> collection) {
            throw new UnsupportedOperationException();
        }

        @Override // io.odeeo.internal.w0.v0, io.odeeo.internal.w0.h2
        public int setCount(E e10, int i10) {
            throw new UnsupportedOperationException();
        }

        @Override // io.odeeo.internal.w0.v0, io.odeeo.internal.w0.h2
        public int add(E e10, int i10) {
            throw new UnsupportedOperationException();
        }

        @Override // io.odeeo.internal.w0.v0, io.odeeo.internal.w0.h2
        public int remove(Object obj, int i10) {
            throw new UnsupportedOperationException();
        }

        @Override // io.odeeo.internal.w0.v0, io.odeeo.internal.w0.h2
        public boolean setCount(E e10, int i10, int i11) {
            throw new UnsupportedOperationException();
        }
    }

    public static abstract class m<E> extends io.odeeo.internal.w0.h<E> {
        public m() {
        }

        @Override // io.odeeo.internal.w0.h
        public int c() {
            return elementSet().size();
        }

        @Override // io.odeeo.internal.w0.h, java.util.AbstractCollection, java.util.Collection
        public void clear() {
            elementSet().clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, io.odeeo.internal.w0.h2
        public Iterator<E> iterator() {
            return i2.a((h2) this);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, io.odeeo.internal.w0.h2
        public int size() {
            return i2.b((h2<?>) this);
        }

        public /* synthetic */ m(a aVar) {
            this();
        }
    }

    public static boolean a(h2<?> h2Var, Object obj) {
        if (obj == h2Var) {
            return true;
        }
        if (obj instanceof h2) {
            h2 h2Var2 = (h2) obj;
            if (h2Var.size() == h2Var2.size() && h2Var.entrySet().size() == h2Var2.entrySet().size()) {
                for (h2.a aVar : h2Var2.entrySet()) {
                    if (h2Var.count(aVar.getElement()) != aVar.getCount()) {
                        return false;
                    }
                }
                return true;
            }
        }
        return false;
    }

    public static int b(Iterable<?> iterable) {
        if (iterable instanceof h2) {
            return ((h2) iterable).elementSet().size();
        }
        return 11;
    }

    public static boolean c(h2<?> h2Var, Collection<?> collection) {
        io.odeeo.internal.v0.u.checkNotNull(collection);
        if (collection instanceof h2) {
            collection = ((h2) collection).elementSet();
        }
        return h2Var.elementSet().retainAll(collection);
    }

    public static boolean containsOccurrences(h2<?> h2Var, h2<?> h2Var2) {
        io.odeeo.internal.v0.u.checkNotNull(h2Var);
        io.odeeo.internal.v0.u.checkNotNull(h2Var2);
        for (h2.a<?> aVar : h2Var2.entrySet()) {
            if (h2Var.count(aVar.getElement()) < aVar.getCount()) {
                return false;
            }
        }
        return true;
    }

    public static <E> o1<E> copyHighestCountFirst(h2<E> h2Var) {
        h2.a[] aVarArr = (h2.a[]) h2Var.entrySet().toArray(new h2.a[0]);
        Arrays.sort(aVarArr, f.f75924a);
        return o1.a(Arrays.asList(aVarArr));
    }

    public static <E> h2<E> difference(h2<E> h2Var, h2<?> h2Var2) {
        io.odeeo.internal.v0.u.checkNotNull(h2Var);
        io.odeeo.internal.v0.u.checkNotNull(h2Var2);
        return new d(h2Var, h2Var2);
    }

    public static <E> h2<E> filter(h2<E> h2Var, io.odeeo.internal.v0.v<? super E> vVar) {
        if (!(h2Var instanceof i)) {
            return new i(h2Var, vVar);
        }
        i iVar = (i) h2Var;
        return new i(iVar.f75925c, io.odeeo.internal.v0.w.and(iVar.f75926d, vVar));
    }

    public static <E> h2.a<E> immutableEntry(E e10, int i10) {
        return new j(e10, i10);
    }

    public static <E> h2<E> intersection(h2<E> h2Var, h2<?> h2Var2) {
        io.odeeo.internal.v0.u.checkNotNull(h2Var);
        io.odeeo.internal.v0.u.checkNotNull(h2Var2);
        return new b(h2Var, h2Var2);
    }

    public static boolean removeOccurrences(h2<?> h2Var, Iterable<?> iterable) {
        if (iterable instanceof h2) {
            return removeOccurrences(h2Var, (h2<?>) iterable);
        }
        io.odeeo.internal.v0.u.checkNotNull(h2Var);
        io.odeeo.internal.v0.u.checkNotNull(iterable);
        Iterator<?> it = iterable.iterator();
        boolean zRemove = false;
        while (it.hasNext()) {
            zRemove |= h2Var.remove(it.next());
        }
        return zRemove;
    }

    public static boolean retainOccurrences(h2<?> h2Var, h2<?> h2Var2) {
        return b((h2) h2Var, h2Var2);
    }

    public static <E> h2<E> sum(h2<? extends E> h2Var, h2<? extends E> h2Var2) {
        io.odeeo.internal.v0.u.checkNotNull(h2Var);
        io.odeeo.internal.v0.u.checkNotNull(h2Var2);
        return new c(h2Var, h2Var2);
    }

    public static <E> h2<E> union(h2<? extends E> h2Var, h2<? extends E> h2Var2) {
        io.odeeo.internal.v0.u.checkNotNull(h2Var);
        io.odeeo.internal.v0.u.checkNotNull(h2Var2);
        return new a(h2Var, h2Var2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <E> h2<E> unmodifiableMultiset(h2<? extends E> h2Var) {
        return ((h2Var instanceof l) || (h2Var instanceof o1)) ? h2Var : new l((h2) io.odeeo.internal.v0.u.checkNotNull(h2Var));
    }

    public static <E> j3<E> unmodifiableSortedMultiset(j3<E> j3Var) {
        return new s3((j3) io.odeeo.internal.v0.u.checkNotNull(j3Var));
    }

    public static <E> boolean b(h2<E> h2Var, h2<?> h2Var2) {
        io.odeeo.internal.v0.u.checkNotNull(h2Var);
        io.odeeo.internal.v0.u.checkNotNull(h2Var2);
        Iterator<h2.a<E>> it = h2Var.entrySet().iterator();
        boolean z10 = false;
        while (it.hasNext()) {
            h2.a<E> next = it.next();
            int iCount = h2Var2.count(next.getElement());
            if (iCount == 0) {
                it.remove();
            } else if (iCount < next.getCount()) {
                h2Var.setCount(next.getElement(), iCount);
            }
            z10 = true;
        }
        return z10;
    }

    @Deprecated
    public static <E> h2<E> unmodifiableMultiset(o1<E> o1Var) {
        return (h2) io.odeeo.internal.v0.u.checkNotNull(o1Var);
    }

    public static <E> boolean a(h2<E> h2Var, Collection<? extends E> collection) {
        io.odeeo.internal.v0.u.checkNotNull(h2Var);
        io.odeeo.internal.v0.u.checkNotNull(collection);
        if (collection instanceof h2) {
            return a((h2) h2Var, a(collection));
        }
        if (collection.isEmpty()) {
            return false;
        }
        return w1.addAll(h2Var, collection.iterator());
    }

    public static boolean removeOccurrences(h2<?> h2Var, h2<?> h2Var2) {
        io.odeeo.internal.v0.u.checkNotNull(h2Var);
        io.odeeo.internal.v0.u.checkNotNull(h2Var2);
        Iterator<h2.a<?>> it = h2Var.entrySet().iterator();
        boolean z10 = false;
        while (it.hasNext()) {
            h2.a<?> next = it.next();
            int iCount = h2Var2.count(next.getElement());
            if (iCount >= next.getCount()) {
                it.remove();
            } else if (iCount > 0) {
                h2Var.remove(next.getElement(), iCount);
            }
            z10 = true;
        }
        return z10;
    }

    public static <E> boolean a(h2<E> h2Var, h2<? extends E> h2Var2) {
        if (h2Var2 instanceof io.odeeo.internal.w0.e) {
            return a((h2) h2Var, (io.odeeo.internal.w0.e) h2Var2);
        }
        if (h2Var2.isEmpty()) {
            return false;
        }
        for (h2.a<? extends E> aVar : h2Var2.entrySet()) {
            h2Var.add(aVar.getElement(), aVar.getCount());
        }
        return true;
    }

    public static boolean b(h2<?> h2Var, Collection<?> collection) {
        if (collection instanceof h2) {
            collection = ((h2) collection).elementSet();
        }
        return h2Var.elementSet().removeAll(collection);
    }

    public static int b(h2<?> h2Var) {
        Iterator<h2.a<?>> it = h2Var.entrySet().iterator();
        long count = 0;
        while (it.hasNext()) {
            count += (long) it.next().getCount();
        }
        return io.odeeo.internal.y0.d.saturatedCast(count);
    }

    public static <E> boolean a(h2<E> h2Var, io.odeeo.internal.w0.e<? extends E> eVar) {
        if (eVar.isEmpty()) {
            return false;
        }
        eVar.a((h2<? super Object>) h2Var);
        return true;
    }

    public static <E> int a(h2<E> h2Var, E e10, int i10) {
        r.a(i10, "count");
        int iCount = h2Var.count(e10);
        int i11 = i10 - iCount;
        if (i11 > 0) {
            h2Var.add(e10, i11);
        } else if (i11 < 0) {
            h2Var.remove(e10, -i11);
        }
        return iCount;
    }

    public static <E> boolean a(h2<E> h2Var, E e10, int i10, int i11) {
        r.a(i10, "oldCount");
        r.a(i11, "newCount");
        if (h2Var.count(e10) != i10) {
            return false;
        }
        h2Var.setCount(e10, i11);
        return true;
    }

    public static <E> Iterator<E> a(h2<E> h2Var) {
        return new k(h2Var, h2Var.entrySet().iterator());
    }

    public static <T> h2<T> a(Iterable<T> iterable) {
        return (h2) iterable;
    }
}
