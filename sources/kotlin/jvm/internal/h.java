package kotlin.jvm.internal;

import java.util.NoSuchElementException;
import kotlin.collections.l0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
final class h extends l0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long[] f77936a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f77937b;

    public h(@NotNull long[] array) {
        Intrinsics.checkNotNullParameter(array, "array");
        this.f77936a = array;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f77937b < this.f77936a.length;
    }

    @Override // kotlin.collections.l0
    public long nextLong() {
        try {
            long[] jArr = this.f77936a;
            int i10 = this.f77937b;
            this.f77937b = i10 + 1;
            return jArr[i10];
        } catch (ArrayIndexOutOfBoundsException e10) {
            this.f77937b--;
            throw new NoSuchElementException(e10.getMessage());
        }
    }
}
