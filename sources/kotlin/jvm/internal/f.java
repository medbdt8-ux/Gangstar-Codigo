package kotlin.jvm.internal;

import java.util.NoSuchElementException;
import kotlin.collections.k0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
final class f extends k0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int[] f77932a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f77933b;

    public f(@NotNull int[] array) {
        Intrinsics.checkNotNullParameter(array, "array");
        this.f77932a = array;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f77933b < this.f77932a.length;
    }

    @Override // kotlin.collections.k0
    public int nextInt() {
        try {
            int[] iArr = this.f77932a;
            int i10 = this.f77933b;
            this.f77933b = i10 + 1;
            return iArr[i10];
        } catch (ArrayIndexOutOfBoundsException e10) {
            this.f77933b--;
            throw new NoSuchElementException(e10.getMessage());
        }
    }
}
