package kotlin.sequences;

import java.util.Iterator;
import kotlin.collections.IndexedValue;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class IndexingSequence<T> implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f f78061a;

    public static final class a implements Iterator, pc.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Iterator f78062a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f78063b;

        a(IndexingSequence indexingSequence) {
            this.f78062a = indexingSequence.f78061a.iterator();
        }

        public final int getIndex() {
            return this.f78063b;
        }

        public final Iterator<T> getIterator() {
            return this.f78062a;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f78062a.hasNext();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        public final void setIndex(int i10) {
            this.f78063b = i10;
        }

        @Override // java.util.Iterator
        public IndexedValue<T> next() {
            int i10 = this.f78063b;
            this.f78063b = i10 + 1;
            if (i10 < 0) {
                kotlin.collections.b0.throwIndexOverflow();
            }
            return new IndexedValue<>(i10, this.f78062a.next());
        }
    }

    public IndexingSequence(@NotNull f sequence) {
        Intrinsics.checkNotNullParameter(sequence, "sequence");
        this.f78061a = sequence;
    }

    @Override // kotlin.sequences.f
    @NotNull
    public Iterator<IndexedValue<T>> iterator() {
        return new a(this);
    }
}
