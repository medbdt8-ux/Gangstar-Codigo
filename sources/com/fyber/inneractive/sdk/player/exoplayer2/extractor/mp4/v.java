package com.fyber.inneractive.sdk.player.exoplayer2.extractor.mp4;

/* JADX INFO: loaded from: classes5.dex */
public final class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f17222a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long[] f17223b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int[] f17224c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f17225d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long[] f17226e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int[] f17227f;

    public v(long[] jArr, int[] iArr, int i10, long[] jArr2, int[] iArr2) {
        if (iArr.length != jArr2.length) {
            throw new IllegalArgumentException();
        }
        if (jArr.length != jArr2.length) {
            throw new IllegalArgumentException();
        }
        if (iArr2.length != jArr2.length) {
            throw new IllegalArgumentException();
        }
        this.f17223b = jArr;
        this.f17224c = iArr;
        this.f17225d = i10;
        this.f17226e = jArr2;
        this.f17227f = iArr2;
        this.f17222a = jArr.length;
    }
}
