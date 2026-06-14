package kotlin.collections;

import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
final class ReversedList<T> extends h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f77599a;

    public static final class a implements ListIterator, pc.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ListIterator f77600a;

        a(int i10) {
            this.f77600a = ReversedList.this.f77599a.listIterator(CollectionsKt__ReversedViewsKt.g(ReversedList.this, i10));
        }

        @Override // java.util.ListIterator
        public void add(T t10) {
            this.f77600a.add(t10);
            this.f77600a.previous();
        }

        public final ListIterator<T> getDelegateIterator() {
            return this.f77600a;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public boolean hasNext() {
            return this.f77600a.hasPrevious();
        }

        @Override // java.util.ListIterator
        public boolean hasPrevious() {
            return this.f77600a.hasNext();
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public T next() {
            return (T) this.f77600a.previous();
        }

        @Override // java.util.ListIterator
        public int nextIndex() {
            return CollectionsKt__ReversedViewsKt.f(ReversedList.this, this.f77600a.previousIndex());
        }

        @Override // java.util.ListIterator
        public T previous() {
            return (T) this.f77600a.next();
        }

        @Override // java.util.ListIterator
        public int previousIndex() {
            return CollectionsKt__ReversedViewsKt.f(ReversedList.this, this.f77600a.nextIndex());
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public void remove() {
            this.f77600a.remove();
        }

        @Override // java.util.ListIterator
        public void set(T t10) {
            this.f77600a.set(t10);
        }
    }

    public ReversedList(@NotNull List<T> delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.f77599a = delegate;
    }

    @Override // kotlin.collections.h, java.util.AbstractList, java.util.List
    public void add(int i10, T t10) {
        this.f77599a.add(CollectionsKt__ReversedViewsKt.g(this, i10), t10);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        this.f77599a.clear();
    }

    @Override // java.util.AbstractList, java.util.List
    public T get(int i10) {
        return (T) this.f77599a.get(CollectionsKt__ReversedViewsKt.e(this, i10));
    }

    @Override // kotlin.collections.h
    public int getSize() {
        return this.f77599a.size();
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    @NotNull
    public Iterator<T> iterator() {
        return listIterator(0);
    }

    @Override // java.util.AbstractList, java.util.List
    @NotNull
    public ListIterator<T> listIterator() {
        return listIterator(0);
    }

    @Override // kotlin.collections.h
    public T removeAt(int i10) {
        return (T) this.f77599a.remove(CollectionsKt__ReversedViewsKt.e(this, i10));
    }

    @Override // kotlin.collections.h, java.util.AbstractList, java.util.List
    public T set(int i10, T t10) {
        return (T) this.f77599a.set(CollectionsKt__ReversedViewsKt.e(this, i10), t10);
    }

    @Override // java.util.AbstractList, java.util.List
    @NotNull
    public ListIterator<T> listIterator(int i10) {
        return new a(i10);
    }
}
