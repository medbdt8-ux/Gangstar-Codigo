package kotlin.ranges;

import java.util.NoSuchElementException;
import kotlin.collections.k0;

/* JADX INFO: loaded from: classes10.dex */
public final class h extends k0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f78000a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f78001b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f78002c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f78003e;

    public h(int i10, int i11, int i12) {
        this.f78000a = i12;
        this.f78001b = i11;
        boolean z10 = false;
        if (i12 <= 0 ? i10 >= i11 : i10 <= i11) {
            z10 = true;
        }
        this.f78002c = z10;
        this.f78003e = z10 ? i10 : i11;
    }

    public final int getStep() {
        return this.f78000a;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f78002c;
    }

    @Override // kotlin.collections.k0
    public int nextInt() {
        int i10 = this.f78003e;
        if (i10 != this.f78001b) {
            this.f78003e = this.f78000a + i10;
        } else {
            if (!this.f78002c) {
                throw new NoSuchElementException();
            }
            this.f78002c = false;
        }
        return i10;
    }
}
