package kotlin.sequences;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class TakeSequence<T> implements f, d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f f78100a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f78101b;

    public static final class a implements Iterator, pc.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f78102a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Iterator f78103b;

        a(TakeSequence takeSequence) {
            this.f78102a = takeSequence.f78101b;
            this.f78103b = takeSequence.f78100a.iterator();
        }

        public final Iterator<T> getIterator() {
            return this.f78103b;
        }

        public final int getLeft() {
            return this.f78102a;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f78102a > 0 && this.f78103b.hasNext();
        }

        @Override // java.util.Iterator
        public T next() {
            int i10 = this.f78102a;
            if (i10 == 0) {
                throw new NoSuchElementException();
            }
            this.f78102a = i10 - 1;
            return (T) this.f78103b.next();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        public final void setLeft(int i10) {
            this.f78102a = i10;
        }
    }

    public TakeSequence(@NotNull f sequence, int i10) {
        Intrinsics.checkNotNullParameter(sequence, "sequence");
        this.f78100a = sequence;
        this.f78101b = i10;
        if (i10 >= 0) {
            return;
        }
        throw new IllegalArgumentException(("count must be non-negative, but was " + i10 + '.').toString());
    }

    @Override // kotlin.sequences.d
    @NotNull
    public f drop(int i10) {
        int i11 = this.f78101b;
        return i10 >= i11 ? i.emptySequence() : new SubSequence(this.f78100a, i10, i11);
    }

    @Override // kotlin.sequences.f
    @NotNull
    public Iterator<T> iterator() {
        return new a(this);
    }

    @Override // kotlin.sequences.d
    @NotNull
    public f take(int i10) {
        return i10 >= this.f78101b ? this : new TakeSequence(this.f78100a, i10);
    }
}
