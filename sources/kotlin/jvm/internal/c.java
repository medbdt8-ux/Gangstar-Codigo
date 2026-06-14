package kotlin.jvm.internal;

import java.util.NoSuchElementException;
import kotlin.collections.a0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
final class c extends a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final char[] f77926a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f77927b;

    public c(@NotNull char[] array) {
        Intrinsics.checkNotNullParameter(array, "array");
        this.f77926a = array;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f77927b < this.f77926a.length;
    }

    @Override // kotlin.collections.a0
    public char nextChar() {
        try {
            char[] cArr = this.f77926a;
            int i10 = this.f77927b;
            this.f77927b = i10 + 1;
            return cArr[i10];
        } catch (ArrayIndexOutOfBoundsException e10) {
            this.f77927b--;
            throw new NoSuchElementException(e10.getMessage());
        }
    }
}
