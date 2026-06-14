package androidx.compose.runtime.collection;

import android.util.SparseArray;
import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.jvm.internal.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
@StabilityInferred(parameters = 0)
public final class IntMap<E> {
    public static final int $stable = 8;

    @NotNull
    private final SparseArray<E> sparseArray;

    private IntMap(SparseArray<E> sparseArray) {
        this.sparseArray = sparseArray;
    }

    public final void clear() {
        this.sparseArray.clear();
    }

    public final boolean contains(int i10) {
        return this.sparseArray.indexOfKey(i10) >= 0;
    }

    @Nullable
    public final E get(int i10) {
        return this.sparseArray.get(i10);
    }

    public final int getSize() {
        return this.sparseArray.size();
    }

    public final void remove(int i10) {
        this.sparseArray.remove(i10);
    }

    public final void set(int i10, E e10) {
        this.sparseArray.put(i10, e10);
    }

    public final E get(int i10, E e10) {
        return this.sparseArray.get(i10, e10);
    }

    public IntMap(int i10) {
        this(new SparseArray(i10));
    }

    public /* synthetic */ IntMap(int i10, int i11, l lVar) {
        this((i11 & 1) != 0 ? 10 : i10);
    }
}
