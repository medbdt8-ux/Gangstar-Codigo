package kotlin.sequences;

import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class TransformingIndexedSequence<T, R> implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f f78110a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final oc.p f78111b;

    public static final class a implements Iterator, pc.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Iterator f78112a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f78113b;

        a() {
            this.f78112a = TransformingIndexedSequence.this.f78110a.iterator();
        }

        public final int getIndex() {
            return this.f78113b;
        }

        public final Iterator<T> getIterator() {
            return this.f78112a;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f78112a.hasNext();
        }

        @Override // java.util.Iterator
        public R next() {
            oc.p pVar = TransformingIndexedSequence.this.f78111b;
            int i10 = this.f78113b;
            this.f78113b = i10 + 1;
            if (i10 < 0) {
                kotlin.collections.b0.throwIndexOverflow();
            }
            return (R) pVar.invoke(Integer.valueOf(i10), this.f78112a.next());
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        public final void setIndex(int i10) {
            this.f78113b = i10;
        }
    }

    public TransformingIndexedSequence(@NotNull f sequence, @NotNull oc.p transformer) {
        Intrinsics.checkNotNullParameter(sequence, "sequence");
        Intrinsics.checkNotNullParameter(transformer, "transformer");
        this.f78110a = sequence;
        this.f78111b = transformer;
    }

    @Override // kotlin.sequences.f
    @NotNull
    public Iterator<R> iterator() {
        return new a();
    }
}
