package kotlin.collections;

import java.util.List;
import java.util.RandomAccess;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class p0 extends d implements RandomAccess {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f77674a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f77675b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f77676c;

    public p0(@NotNull List<Object> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        this.f77674a = list;
    }

    @Override // kotlin.collections.d, java.util.List
    public Object get(int i10) {
        d.Companion.checkElementIndex$kotlin_stdlib(i10, this.f77676c);
        return this.f77674a.get(this.f77675b + i10);
    }

    @Override // kotlin.collections.d, kotlin.collections.b
    public int getSize() {
        return this.f77676c;
    }

    public final void move(int i10, int i11) {
        d.Companion.checkRangeIndexes$kotlin_stdlib(i10, i11, this.f77674a.size());
        this.f77675b = i10;
        this.f77676c = i11 - i10;
    }
}
