package io.bidmachine.iab.mraid;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes9.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f56648a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f56649b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f56650c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f56651d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ViewPosition f56652e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f56653f;

    public k() {
        this(0, 0, 0, 0, ViewPosition.TopRight, true);
    }

    @NonNull
    public String toString() {
        return "MRAIDResizeProperties{width=" + this.f56648a + ", height=" + this.f56649b + ", offsetX=" + this.f56650c + ", offsetY=" + this.f56651d + ", customClosePosition=" + this.f56652e + ", allowOffscreen=" + this.f56653f + '}';
    }

    public k(int i10, int i11, int i12, int i13, @NonNull ViewPosition viewPosition, boolean z10) {
        this.f56648a = i10;
        this.f56649b = i11;
        this.f56650c = i12;
        this.f56651d = i13;
        this.f56652e = viewPosition;
        this.f56653f = z10;
    }
}
