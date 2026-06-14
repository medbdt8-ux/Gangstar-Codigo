package kotlin.sequences;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class FilteringSequence<T> implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f f78042a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f78043b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final oc.l f78044c;

    public static final class a implements Iterator, pc.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Iterator f78045a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f78046b = -1;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Object f78047c;

        a() {
            this.f78045a = FilteringSequence.this.f78042a.iterator();
        }

        private final void a() {
            while (this.f78045a.hasNext()) {
                Object next = this.f78045a.next();
                if (((Boolean) FilteringSequence.this.f78044c.invoke(next)).booleanValue() == FilteringSequence.this.f78043b) {
                    this.f78047c = next;
                    this.f78046b = 1;
                    return;
                }
            }
            this.f78046b = 0;
        }

        public final Iterator<T> getIterator() {
            return this.f78045a;
        }

        public final T getNextItem() {
            return (T) this.f78047c;
        }

        public final int getNextState() {
            return this.f78046b;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f78046b == -1) {
                a();
            }
            return this.f78046b == 1;
        }

        @Override // java.util.Iterator
        public T next() {
            if (this.f78046b == -1) {
                a();
            }
            if (this.f78046b == 0) {
                throw new NoSuchElementException();
            }
            T t10 = (T) this.f78047c;
            this.f78047c = null;
            this.f78046b = -1;
            return t10;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        public final void setNextItem(T t10) {
            this.f78047c = t10;
        }

        public final void setNextState(int i10) {
            this.f78046b = i10;
        }
    }

    public FilteringSequence(@NotNull f sequence, boolean z10, @NotNull oc.l predicate) {
        Intrinsics.checkNotNullParameter(sequence, "sequence");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        this.f78042a = sequence;
        this.f78043b = z10;
        this.f78044c = predicate;
    }

    @Override // kotlin.sequences.f
    @NotNull
    public Iterator<T> iterator() {
        return new a();
    }

    public /* synthetic */ FilteringSequence(f fVar, boolean z10, oc.l lVar, int i10, kotlin.jvm.internal.l lVar2) {
        this(fVar, (i10 & 2) != 0 ? true : z10, lVar);
    }
}
