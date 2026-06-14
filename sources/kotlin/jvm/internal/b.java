package kotlin.jvm.internal;

import java.util.NoSuchElementException;
import kotlin.collections.z;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
final class b extends z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f77924a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f77925b;

    public b(@NotNull byte[] array) {
        Intrinsics.checkNotNullParameter(array, "array");
        this.f77924a = array;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f77925b < this.f77924a.length;
    }

    @Override // kotlin.collections.z
    public byte nextByte() {
        try {
            byte[] bArr = this.f77924a;
            int i10 = this.f77925b;
            this.f77925b = i10 + 1;
            return bArr[i10];
        } catch (ArrayIndexOutOfBoundsException e10) {
            this.f77925b--;
            throw new NoSuchElementException(e10.getMessage());
        }
    }
}
