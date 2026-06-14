package kotlin.jvm.internal;

import java.util.NoSuchElementException;
import kotlin.collections.y;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
final class a extends y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean[] f77922a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f77923b;

    public a(@NotNull boolean[] array) {
        Intrinsics.checkNotNullParameter(array, "array");
        this.f77922a = array;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f77923b < this.f77922a.length;
    }

    @Override // kotlin.collections.y
    public boolean nextBoolean() {
        try {
            boolean[] zArr = this.f77922a;
            int i10 = this.f77923b;
            this.f77923b = i10 + 1;
            return zArr[i10];
        } catch (ArrayIndexOutOfBoundsException e10) {
            this.f77923b--;
            throw new NoSuchElementException(e10.getMessage());
        }
    }
}
