package kotlin.ranges;

import java.util.NoSuchElementException;
import kotlin.collections.a0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes10.dex */
public final class b extends a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f77984a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f77985b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f77986c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f77987e;

    public b(char c10, char c11, int i10) {
        this.f77984a = i10;
        this.f77985b = c11;
        boolean z10 = false;
        if (i10 <= 0 ? Intrinsics.compare((int) c10, (int) c11) >= 0 : Intrinsics.compare((int) c10, (int) c11) <= 0) {
            z10 = true;
        }
        this.f77986c = z10;
        this.f77987e = z10 ? c10 : c11;
    }

    public final int getStep() {
        return this.f77984a;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f77986c;
    }

    @Override // kotlin.collections.a0
    public char nextChar() {
        int i10 = this.f77987e;
        if (i10 != this.f77985b) {
            this.f77987e = this.f77984a + i10;
        } else {
            if (!this.f77986c) {
                throw new NoSuchElementException();
            }
            this.f77986c = false;
        }
        return (char) i10;
    }
}
