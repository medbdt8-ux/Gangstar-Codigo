package io.odeeo.internal.w0;

import io.odeeo.internal.w0.h1;
import java.util.AbstractList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes10.dex */
public final class q<E> extends AbstractList<List<E>> implements RandomAccess {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final transient h1<List<E>> f76069a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final transient int[] f76070b;

    public class a extends h1<E> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ int f76071c;

        public a(int i10) {
            this.f76071c = i10;
        }

        @Override // java.util.List
        public E get(int i10) {
            io.odeeo.internal.v0.u.checkElementIndex(i10, size());
            return (E) ((List) q.this.f76069a.get(i10)).get(q.this.a(this.f76071c, i10));
        }

        @Override // io.odeeo.internal.w0.d1
        public boolean isPartialView() {
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return q.this.f76069a.size();
        }
    }

    public q(h1<List<E>> h1Var) {
        this.f76069a = h1Var;
        int[] iArr = new int[h1Var.size() + 1];
        iArr[h1Var.size()] = 1;
        try {
            for (int size = h1Var.size() - 1; size >= 0; size--) {
                iArr[size] = io.odeeo.internal.x0.a.checkedMultiply(iArr[size + 1], h1Var.get(size).size());
            }
            this.f76070b = iArr;
        } catch (ArithmeticException unused) {
            throw new IllegalArgumentException("Cartesian product too large; must have size at most Integer.MAX_VALUE");
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    @Override // java.util.AbstractList, java.util.List
    public int indexOf(Object obj) {
        if (!(obj instanceof List)) {
            return -1;
        }
        List list = (List) obj;
        if (list.size() != this.f76069a.size()) {
            return -1;
        }
        ListIterator<E> listIterator = list.listIterator();
        int i10 = 0;
        while (listIterator.hasNext()) {
            int iNextIndex = listIterator.nextIndex();
            int iIndexOf = this.f76069a.get(iNextIndex).indexOf(listIterator.next());
            if (iIndexOf == -1) {
                return -1;
            }
            i10 += iIndexOf * this.f76070b[iNextIndex + 1];
        }
        return i10;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f76070b[0];
    }

    @Override // java.util.AbstractList, java.util.List
    public h1<E> get(int i10) {
        io.odeeo.internal.v0.u.checkElementIndex(i10, size());
        return new a(i10);
    }

    public static <E> List<List<E>> a(List<? extends List<? extends E>> list) {
        h1.a aVar = new h1.a(list.size());
        Iterator<? extends List<? extends E>> it = list.iterator();
        while (it.hasNext()) {
            h1 h1VarCopyOf = h1.copyOf((Collection) it.next());
            if (h1VarCopyOf.isEmpty()) {
                return h1.of();
            }
            aVar.add(h1VarCopyOf);
        }
        return new q(aVar.build());
    }

    public final int a(int i10, int i11) {
        return (i10 / this.f76070b[i11 + 1]) % this.f76069a.get(i11).size();
    }
}
