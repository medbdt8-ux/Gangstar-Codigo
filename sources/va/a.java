package va;

import kotlin.KotlinNothingValueException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class a implements CharSequence {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final char[] f82982a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f82983b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f82984c;

    public a(@NotNull char[] array, int i10, int i11) {
        Intrinsics.checkNotNullParameter(array, "array");
        this.f82982a = array;
        this.f82983b = i10;
        this.f82984c = i11;
    }

    private final Void a(int i10) {
        throw new IndexOutOfBoundsException("String index out of bounds: " + i10 + " > " + this.f82984c);
    }

    @Override // java.lang.CharSequence
    public final /* bridge */ char charAt(int i10) {
        return get(i10);
    }

    public final char get(int i10) {
        if (i10 < this.f82984c) {
            return this.f82982a[i10 + this.f82983b];
        }
        a(i10);
        throw new KotlinNothingValueException();
    }

    public final int getLength() {
        return this.f82984c;
    }

    @Override // java.lang.CharSequence
    public final /* bridge */ int length() {
        return this.f82984c;
    }

    @Override // java.lang.CharSequence
    @NotNull
    public final CharSequence subSequence(int i10, int i11) {
        if (i10 < 0) {
            throw new IllegalArgumentException(("startIndex shouldn't be negative: " + i10).toString());
        }
        int i12 = this.f82984c;
        if (i10 > i12) {
            throw new IllegalArgumentException(("startIndex is too large: " + i10 + " > " + this.f82984c).toString());
        }
        if (i10 + i11 > i12) {
            throw new IllegalArgumentException(("endIndex is too large: " + i11 + " > " + this.f82984c).toString());
        }
        if (i11 >= i10) {
            return new a(this.f82982a, this.f82983b + i10, i11 - i10);
        }
        throw new IllegalArgumentException(("endIndex should be greater or equal to startIndex: " + i10 + " > " + i11).toString());
    }
}
