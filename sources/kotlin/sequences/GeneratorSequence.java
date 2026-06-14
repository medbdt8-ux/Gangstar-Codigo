package kotlin.sequences;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
final class GeneratorSequence<T> implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final oc.a f78056a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final oc.l f78057b;

    public static final class a implements Iterator, pc.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Object f78058a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f78059b = -2;

        a() {
        }

        private final void a() {
            Object objInvoke;
            if (this.f78059b == -2) {
                objInvoke = GeneratorSequence.this.f78056a.invoke();
            } else {
                oc.l lVar = GeneratorSequence.this.f78057b;
                Object obj = this.f78058a;
                Intrinsics.checkNotNull(obj);
                objInvoke = lVar.invoke(obj);
            }
            this.f78058a = objInvoke;
            this.f78059b = objInvoke == null ? 0 : 1;
        }

        public final T getNextItem() {
            return (T) this.f78058a;
        }

        public final int getNextState() {
            return this.f78059b;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f78059b < 0) {
                a();
            }
            return this.f78059b == 1;
        }

        @Override // java.util.Iterator
        public T next() {
            if (this.f78059b < 0) {
                a();
            }
            if (this.f78059b == 0) {
                throw new NoSuchElementException();
            }
            T t10 = (T) this.f78058a;
            Intrinsics.checkNotNull(t10, "null cannot be cast to non-null type T of kotlin.sequences.GeneratorSequence");
            this.f78059b = -1;
            return t10;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        public final void setNextItem(T t10) {
            this.f78058a = t10;
        }

        public final void setNextState(int i10) {
            this.f78059b = i10;
        }
    }

    public GeneratorSequence(@NotNull oc.a getInitialValue, @NotNull oc.l getNextValue) {
        Intrinsics.checkNotNullParameter(getInitialValue, "getInitialValue");
        Intrinsics.checkNotNullParameter(getNextValue, "getNextValue");
        this.f78056a = getInitialValue;
        this.f78057b = getNextValue;
    }

    @Override // kotlin.sequences.f
    @NotNull
    public Iterator<T> iterator() {
        return new a();
    }
}
