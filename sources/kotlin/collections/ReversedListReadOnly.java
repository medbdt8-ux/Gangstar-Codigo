package kotlin.collections;

import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
class ReversedListReadOnly<T> extends d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f77602a;

    public static final class a implements ListIterator, pc.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ListIterator f77603a;

        a(int i10) {
            this.f77603a = ReversedListReadOnly.this.f77602a.listIterator(CollectionsKt__ReversedViewsKt.g(ReversedListReadOnly.this, i10));
        }

        @Override // java.util.ListIterator
        public void add(T t10) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        public final ListIterator<T> getDelegateIterator() {
            return this.f77603a;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public boolean hasNext() {
            return this.f77603a.hasPrevious();
        }

        @Override // java.util.ListIterator
        public boolean hasPrevious() {
            return this.f77603a.hasNext();
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public T next() {
            return (T) this.f77603a.previous();
        }

        @Override // java.util.ListIterator
        public int nextIndex() {
            return CollectionsKt__ReversedViewsKt.f(ReversedListReadOnly.this, this.f77603a.previousIndex());
        }

        @Override // java.util.ListIterator
        public T previous() {
            return (T) this.f77603a.next();
        }

        @Override // java.util.ListIterator
        public int previousIndex() {
            return CollectionsKt__ReversedViewsKt.f(ReversedListReadOnly.this, this.f77603a.nextIndex());
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.ListIterator
        public void set(T t10) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public ReversedListReadOnly(@NotNull List<? extends T> delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.f77602a = delegate;
    }

    @Override // kotlin.collections.d, java.util.List
    public T get(int i10) {
        return (T) this.f77602a.get(CollectionsKt__ReversedViewsKt.e(this, i10));
    }

    @Override // kotlin.collections.d, kotlin.collections.b
    public int getSize() {
        return this.f77602a.size();
    }

    @Override // kotlin.collections.d, kotlin.collections.b, java.util.Collection, java.lang.Iterable, java.util.List
    @NotNull
    public Iterator<T> iterator() {
        return listIterator(0);
    }

    @Override // kotlin.collections.d, java.util.List
    @NotNull
    public ListIterator<T> listIterator() {
        return listIterator(0);
    }

    @Override // kotlin.collections.d, java.util.List
    @NotNull
    public ListIterator<T> listIterator(int i10) {
        return new a(i10);
    }
}
