package kotlin.jvm.internal;

import java.util.NoSuchElementException;
import kotlin.collections.t0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
final class i extends t0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final short[] f77938a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f77939b;

    public i(@NotNull short[] array) {
        Intrinsics.checkNotNullParameter(array, "array");
        this.f77938a = array;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f77939b < this.f77938a.length;
    }

    @Override // kotlin.collections.t0
    public short nextShort() {
        try {
            short[] sArr = this.f77938a;
            int i10 = this.f77939b;
            this.f77939b = i10 + 1;
            return sArr[i10];
        } catch (ArrayIndexOutOfBoundsException e10) {
            this.f77939b--;
            throw new NoSuchElementException(e10.getMessage());
        }
    }
}
