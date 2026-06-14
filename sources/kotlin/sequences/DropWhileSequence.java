package kotlin.sequences;

import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class DropWhileSequence<T> implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f f78036a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final oc.l f78037b;

    public static final class a implements Iterator, pc.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Iterator f78038a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f78039b = -1;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Object f78040c;

        a() {
            this.f78038a = DropWhileSequence.this.f78036a.iterator();
        }

        private final void a() {
            while (this.f78038a.hasNext()) {
                Object next = this.f78038a.next();
                if (!((Boolean) DropWhileSequence.this.f78037b.invoke(next)).booleanValue()) {
                    this.f78040c = next;
                    this.f78039b = 1;
                    return;
                }
            }
            this.f78039b = 0;
        }

        public final int getDropState() {
            return this.f78039b;
        }

        public final Iterator<T> getIterator() {
            return this.f78038a;
        }

        public final T getNextItem() {
            return (T) this.f78040c;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f78039b == -1) {
                a();
            }
            return this.f78039b == 1 || this.f78038a.hasNext();
        }

        @Override // java.util.Iterator
        public T next() {
            if (this.f78039b == -1) {
                a();
            }
            if (this.f78039b != 1) {
                return (T) this.f78038a.next();
            }
            T t10 = (T) this.f78040c;
            this.f78040c = null;
            this.f78039b = 0;
            return t10;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        public final void setDropState(int i10) {
            this.f78039b = i10;
        }

        public final void setNextItem(T t10) {
            this.f78040c = t10;
        }
    }

    public DropWhileSequence(@NotNull f sequence, @NotNull oc.l predicate) {
        Intrinsics.checkNotNullParameter(sequence, "sequence");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        this.f78036a = sequence;
        this.f78037b = predicate;
    }

    @Override // kotlin.sequences.f
    @NotNull
    public Iterator<T> iterator() {
        return new a();
    }
}
