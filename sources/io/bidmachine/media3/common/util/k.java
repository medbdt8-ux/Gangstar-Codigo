package io.bidmachine.media3.common.util;

/* JADX INFO: loaded from: classes9.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f58087a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f58088b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f58089c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f58090d;

    public k(int i10, int i11) {
        this(0, 0, i10, i11);
    }

    public k(int i10, int i11, int i12, int i13) {
        Assertions.checkArgument(i10 <= i12 && i11 <= i13);
        this.f58087a = i10;
        this.f58088b = i11;
        this.f58089c = i12;
        this.f58090d = i13;
    }
}
