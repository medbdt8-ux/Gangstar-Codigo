package kotlin.sequences;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class FlatteningSequence<T, R, E> implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f f78049a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final oc.l f78050b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final oc.l f78051c;

    public static final class a implements Iterator, pc.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Iterator f78052a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Iterator f78053b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f78054c;

        a() {
            this.f78052a = FlatteningSequence.this.f78049a.iterator();
        }

        private final boolean a() {
            Iterator it = this.f78053b;
            if (it != null && it.hasNext()) {
                this.f78054c = 1;
                return true;
            }
            while (this.f78052a.hasNext()) {
                Iterator it2 = (Iterator) FlatteningSequence.this.f78051c.invoke(FlatteningSequence.this.f78050b.invoke(this.f78052a.next()));
                if (it2.hasNext()) {
                    this.f78053b = it2;
                    this.f78054c = 1;
                    return true;
                }
            }
            this.f78054c = 2;
            this.f78053b = null;
            return false;
        }

        public final Iterator<E> getItemIterator() {
            return this.f78053b;
        }

        public final Iterator<T> getIterator() {
            return this.f78052a;
        }

        public final int getState() {
            return this.f78054c;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            int i10 = this.f78054c;
            if (i10 == 1) {
                return true;
            }
            if (i10 == 2) {
                return false;
            }
            return a();
        }

        @Override // java.util.Iterator
        public E next() {
            int i10 = this.f78054c;
            if (i10 == 2) {
                throw new NoSuchElementException();
            }
            if (i10 == 0 && !a()) {
                throw new NoSuchElementException();
            }
            this.f78054c = 0;
            Iterator it = this.f78053b;
            Intrinsics.checkNotNull(it);
            return (E) it.next();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        public final void setItemIterator(Iterator<? extends E> it) {
            this.f78053b = it;
        }

        public final void setState(int i10) {
            this.f78054c = i10;
        }
    }

    public FlatteningSequence(@NotNull f sequence, @NotNull oc.l transformer, @NotNull oc.l iterator) {
        Intrinsics.checkNotNullParameter(sequence, "sequence");
        Intrinsics.checkNotNullParameter(transformer, "transformer");
        Intrinsics.checkNotNullParameter(iterator, "iterator");
        this.f78049a = sequence;
        this.f78050b = transformer;
        this.f78051c = iterator;
    }

    @Override // kotlin.sequences.f
    @NotNull
    public Iterator<E> iterator() {
        return new a();
    }
}
