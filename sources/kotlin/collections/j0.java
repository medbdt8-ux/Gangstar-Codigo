package kotlin.collections;

import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class j0 implements Iterator, pc.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Iterator f77661a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f77662b;

    public j0(@NotNull Iterator<Object> iterator) {
        Intrinsics.checkNotNullParameter(iterator, "iterator");
        this.f77661a = iterator;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f77661a.hasNext();
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Iterator
    @NotNull
    public final IndexedValue<Object> next() {
        int i10 = this.f77662b;
        this.f77662b = i10 + 1;
        if (i10 < 0) {
            b0.throwIndexOverflow();
        }
        return new IndexedValue<>(i10, this.f77661a.next());
    }
}
