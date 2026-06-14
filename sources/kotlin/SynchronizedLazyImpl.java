package kotlin;

import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
final class SynchronizedLazyImpl<T> implements f, Serializable {

    @Nullable
    private volatile Object _value;

    @Nullable
    private oc.a initializer;

    @NotNull
    private final Object lock;

    public SynchronizedLazyImpl(@NotNull oc.a initializer, @Nullable Object obj) {
        Intrinsics.checkNotNullParameter(initializer, "initializer");
        this.initializer = initializer;
        this._value = l.f77946a;
        this.lock = obj == null ? this : obj;
    }

    private final Object writeReplace() {
        return new InitializedLazyImpl(getValue());
    }

    @Override // kotlin.f
    public T getValue() {
        T t10;
        T t11 = (T) this._value;
        l lVar = l.f77946a;
        if (t11 != lVar) {
            return t11;
        }
        synchronized (this.lock) {
            t10 = (T) this._value;
            if (t10 == lVar) {
                oc.a aVar = this.initializer;
                Intrinsics.checkNotNull(aVar);
                t10 = (T) aVar.invoke();
                this._value = t10;
                this.initializer = null;
            }
        }
        return t10;
    }

    @Override // kotlin.f
    public boolean isInitialized() {
        return this._value != l.f77946a;
    }

    @NotNull
    public String toString() {
        return isInitialized() ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }

    public /* synthetic */ SynchronizedLazyImpl(oc.a aVar, Object obj, int i10, kotlin.jvm.internal.l lVar) {
        this(aVar, (i10 & 2) != 0 ? null : obj);
    }
}
