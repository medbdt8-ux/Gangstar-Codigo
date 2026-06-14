package kotlin.sequences;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class TakeWhileSequence<T> implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f f78104a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final oc.l f78105b;

    public static final class a implements Iterator, pc.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Iterator f78106a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f78107b = -1;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Object f78108c;

        a() {
            this.f78106a = TakeWhileSequence.this.f78104a.iterator();
        }

        private final void a() {
            if (this.f78106a.hasNext()) {
                Object next = this.f78106a.next();
                if (((Boolean) TakeWhileSequence.this.f78105b.invoke(next)).booleanValue()) {
                    this.f78107b = 1;
                    this.f78108c = next;
                    return;
                }
            }
            this.f78107b = 0;
        }

        public final Iterator<T> getIterator() {
            return this.f78106a;
        }

        public final T getNextItem() {
            return (T) this.f78108c;
        }

        public final int getNextState() {
            return this.f78107b;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f78107b == -1) {
                a();
            }
            return this.f78107b == 1;
        }

        @Override // java.util.Iterator
        public T next() {
            if (this.f78107b == -1) {
                a();
            }
            if (this.f78107b == 0) {
                throw new NoSuchElementException();
            }
            T t10 = (T) this.f78108c;
            this.f78108c = null;
            this.f78107b = -1;
            return t10;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        public final void setNextItem(T t10) {
            this.f78108c = t10;
        }

        public final void setNextState(int i10) {
            this.f78107b = i10;
        }
    }

    public TakeWhileSequence(@NotNull f sequence, @NotNull oc.l predicate) {
        Intrinsics.checkNotNullParameter(sequence, "sequence");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        this.f78104a = sequence;
        this.f78105b = predicate;
    }

    @Override // kotlin.sequences.f
    @NotNull
    public Iterator<T> iterator() {
        return new a();
    }
}
