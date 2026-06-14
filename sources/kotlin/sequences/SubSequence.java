package kotlin.sequences;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class SubSequence<T> implements f, d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f f78094a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f78095b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f78096c;

    public static final class a implements Iterator, pc.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Iterator f78097a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f78098b;

        a() {
            this.f78097a = SubSequence.this.f78094a.iterator();
        }

        private final void a() {
            while (this.f78098b < SubSequence.this.f78095b && this.f78097a.hasNext()) {
                this.f78097a.next();
                this.f78098b++;
            }
        }

        public final Iterator<T> getIterator() {
            return this.f78097a;
        }

        public final int getPosition() {
            return this.f78098b;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            a();
            return this.f78098b < SubSequence.this.f78096c && this.f78097a.hasNext();
        }

        @Override // java.util.Iterator
        public T next() {
            a();
            if (this.f78098b >= SubSequence.this.f78096c) {
                throw new NoSuchElementException();
            }
            this.f78098b++;
            return (T) this.f78097a.next();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        public final void setPosition(int i10) {
            this.f78098b = i10;
        }
    }

    public SubSequence(@NotNull f sequence, int i10, int i11) {
        Intrinsics.checkNotNullParameter(sequence, "sequence");
        this.f78094a = sequence;
        this.f78095b = i10;
        this.f78096c = i11;
        if (i10 < 0) {
            throw new IllegalArgumentException(("startIndex should be non-negative, but is " + i10).toString());
        }
        if (i11 < 0) {
            throw new IllegalArgumentException(("endIndex should be non-negative, but is " + i11).toString());
        }
        if (i11 >= i10) {
            return;
        }
        throw new IllegalArgumentException(("endIndex should be not less than startIndex, but was " + i11 + " < " + i10).toString());
    }

    private final int a() {
        return this.f78096c - this.f78095b;
    }

    @Override // kotlin.sequences.d
    @NotNull
    public f drop(int i10) {
        return i10 >= a() ? i.emptySequence() : new SubSequence(this.f78094a, this.f78095b + i10, this.f78096c);
    }

    @Override // kotlin.sequences.f
    @NotNull
    public Iterator<T> iterator() {
        return new a();
    }

    @Override // kotlin.sequences.d
    @NotNull
    public f take(int i10) {
        if (i10 >= a()) {
            return this;
        }
        f fVar = this.f78094a;
        int i11 = this.f78095b;
        return new SubSequence(fVar, i11, i10 + i11);
    }
}
