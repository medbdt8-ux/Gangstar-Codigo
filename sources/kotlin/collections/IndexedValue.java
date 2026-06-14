package kotlin.collections;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class IndexedValue<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f77597a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f77598b;

    public IndexedValue(int i10, T t10) {
        this.f77597a = i10;
        this.f77598b = t10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ IndexedValue copy$default(IndexedValue indexedValue, int i10, Object obj, int i11, Object obj2) {
        if ((i11 & 1) != 0) {
            i10 = indexedValue.f77597a;
        }
        if ((i11 & 2) != 0) {
            obj = indexedValue.f77598b;
        }
        return indexedValue.copy(i10, obj);
    }

    public final int component1() {
        return this.f77597a;
    }

    public final T component2() {
        return (T) this.f77598b;
    }

    @NotNull
    public final IndexedValue<T> copy(int i10, T t10) {
        return new IndexedValue<>(i10, t10);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof IndexedValue)) {
            return false;
        }
        IndexedValue indexedValue = (IndexedValue) obj;
        return this.f77597a == indexedValue.f77597a && Intrinsics.areEqual(this.f77598b, indexedValue.f77598b);
    }

    public final int getIndex() {
        return this.f77597a;
    }

    public final T getValue() {
        return (T) this.f77598b;
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.f77597a) * 31;
        Object obj = this.f77598b;
        return iHashCode + (obj == null ? 0 : obj.hashCode());
    }

    @NotNull
    public String toString() {
        return "IndexedValue(index=" + this.f77597a + ", value=" + this.f77598b + ')';
    }
}
