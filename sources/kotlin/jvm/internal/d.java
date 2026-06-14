package kotlin.jvm.internal;

import java.util.NoSuchElementException;
import kotlin.collections.e0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
final class d extends e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final double[] f77928a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f77929b;

    public d(@NotNull double[] array) {
        Intrinsics.checkNotNullParameter(array, "array");
        this.f77928a = array;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f77929b < this.f77928a.length;
    }

    @Override // kotlin.collections.e0
    public double nextDouble() {
        try {
            double[] dArr = this.f77928a;
            int i10 = this.f77929b;
            this.f77929b = i10 + 1;
            return dArr[i10];
        } catch (ArrayIndexOutOfBoundsException e10) {
            this.f77929b--;
            throw new NoSuchElementException(e10.getMessage());
        }
    }
}
