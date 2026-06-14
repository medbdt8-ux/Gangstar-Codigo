package kotlin.sequences;

import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class DropSequence<T> implements f, d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f f78032a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f78033b;

    public static final class a implements Iterator, pc.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Iterator f78034a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f78035b;

        a(DropSequence dropSequence) {
            this.f78034a = dropSequence.f78032a.iterator();
            this.f78035b = dropSequence.f78033b;
        }

        private final void a() {
            while (this.f78035b > 0 && this.f78034a.hasNext()) {
                this.f78034a.next();
                this.f78035b--;
            }
        }

        public final Iterator<T> getIterator() {
            return this.f78034a;
        }

        public final int getLeft() {
            return this.f78035b;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            a();
            return this.f78034a.hasNext();
        }

        @Override // java.util.Iterator
        public T next() {
            a();
            return (T) this.f78034a.next();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        public final void setLeft(int i10) {
            this.f78035b = i10;
        }
    }

    public DropSequence(@NotNull f sequence, int i10) {
        Intrinsics.checkNotNullParameter(sequence, "sequence");
        this.f78032a = sequence;
        this.f78033b = i10;
        if (i10 >= 0) {
            return;
        }
        throw new IllegalArgumentException(("count must be non-negative, but was " + i10 + '.').toString());
    }

    @Override // kotlin.sequences.d
    @NotNull
    public f drop(int i10) {
        int i11 = this.f78033b + i10;
        return i11 < 0 ? new DropSequence(this, i10) : new DropSequence(this.f78032a, i11);
    }

    @Override // kotlin.sequences.f
    @NotNull
    public Iterator<T> iterator() {
        return new a(this);
    }

    @Override // kotlin.sequences.d
    @NotNull
    public f take(int i10) {
        int i11 = this.f78033b;
        int i12 = i11 + i10;
        return i12 < 0 ? new TakeSequence(this, i10) : new SubSequence(this.f78032a, i11, i12);
    }
}
