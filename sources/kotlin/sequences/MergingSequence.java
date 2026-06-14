package kotlin.sequences;

import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class MergingSequence<T1, T2, V> implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f f78064a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final f f78065b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final oc.p f78066c;

    public static final class a implements Iterator, pc.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Iterator f78067a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Iterator f78068b;

        a() {
            this.f78067a = MergingSequence.this.f78064a.iterator();
            this.f78068b = MergingSequence.this.f78065b.iterator();
        }

        public final Iterator<T1> getIterator1() {
            return this.f78067a;
        }

        public final Iterator<T2> getIterator2() {
            return this.f78068b;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f78067a.hasNext() && this.f78068b.hasNext();
        }

        @Override // java.util.Iterator
        public V next() {
            return (V) MergingSequence.this.f78066c.invoke(this.f78067a.next(), this.f78068b.next());
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public MergingSequence(@NotNull f sequence1, @NotNull f sequence2, @NotNull oc.p transform) {
        Intrinsics.checkNotNullParameter(sequence1, "sequence1");
        Intrinsics.checkNotNullParameter(sequence2, "sequence2");
        Intrinsics.checkNotNullParameter(transform, "transform");
        this.f78064a = sequence1;
        this.f78065b = sequence2;
        this.f78066c = transform;
    }

    @Override // kotlin.sequences.f
    @NotNull
    public Iterator<V> iterator() {
        return new a();
    }
}
