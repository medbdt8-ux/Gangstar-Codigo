package kotlin.sequences;

import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class TransformingSequence<T, R> implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f f78115a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final oc.l f78116b;

    public static final class a implements Iterator, pc.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Iterator f78117a;

        a() {
            this.f78117a = TransformingSequence.this.f78115a.iterator();
        }

        public final Iterator<T> getIterator() {
            return this.f78117a;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f78117a.hasNext();
        }

        @Override // java.util.Iterator
        public R next() {
            return (R) TransformingSequence.this.f78116b.invoke(this.f78117a.next());
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public TransformingSequence(@NotNull f sequence, @NotNull oc.l transformer) {
        Intrinsics.checkNotNullParameter(sequence, "sequence");
        Intrinsics.checkNotNullParameter(transformer, "transformer");
        this.f78115a = sequence;
        this.f78116b = transformer;
    }

    @NotNull
    public final <E> f flatten$kotlin_stdlib(@NotNull oc.l iterator) {
        Intrinsics.checkNotNullParameter(iterator, "iterator");
        return new FlatteningSequence(this.f78115a, this.f78116b, iterator);
    }

    @Override // kotlin.sequences.f
    @NotNull
    public Iterator<R> iterator() {
        return new a();
    }
}
