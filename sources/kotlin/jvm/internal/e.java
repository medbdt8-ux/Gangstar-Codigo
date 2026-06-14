package kotlin.jvm.internal;

import java.util.NoSuchElementException;
import kotlin.collections.g0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
final class e extends g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float[] f77930a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f77931b;

    public e(@NotNull float[] array) {
        Intrinsics.checkNotNullParameter(array, "array");
        this.f77930a = array;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f77931b < this.f77930a.length;
    }

    @Override // kotlin.collections.g0
    public float nextFloat() {
        try {
            float[] fArr = this.f77930a;
            int i10 = this.f77931b;
            this.f77931b = i10 + 1;
            return fArr[i10];
        } catch (ArrayIndexOutOfBoundsException e10) {
            this.f77931b--;
            throw new NoSuchElementException(e10.getMessage());
        }
    }
}
