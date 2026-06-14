package kotlin.jvm.internal;

import java.util.Iterator;
import java.util.NoSuchElementException;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
final class g implements Iterator, pc.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object[] f77934a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f77935b;

    public g(@NotNull Object[] array) {
        Intrinsics.checkNotNullParameter(array, "array");
        this.f77934a = array;
    }

    @NotNull
    public final Object[] getArray() {
        return this.f77934a;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f77935b < this.f77934a.length;
    }

    @Override // java.util.Iterator
    public Object next() {
        try {
            Object[] objArr = this.f77934a;
            int i10 = this.f77935b;
            this.f77935b = i10 + 1;
            return objArr[i10];
        } catch (ArrayIndexOutOfBoundsException e10) {
            this.f77935b--;
            throw new NoSuchElementException(e10.getMessage());
        }
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
