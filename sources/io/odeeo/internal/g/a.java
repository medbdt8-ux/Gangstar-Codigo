package io.odeeo.internal.g;

/* JADX INFO: loaded from: classes10.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f72021a;

    public final boolean a(int i10) {
        return (this.f72021a & i10) == i10;
    }

    public final void addFlag(int i10) {
        this.f72021a = i10 | this.f72021a;
    }

    public void clear() {
        this.f72021a = 0;
    }

    public final void clearFlag(int i10) {
        this.f72021a = (~i10) & this.f72021a;
    }

    public final boolean hasSupplementalData() {
        return a(268435456);
    }

    public final boolean isDecodeOnly() {
        return a(Integer.MIN_VALUE);
    }

    public final boolean isEndOfStream() {
        return a(4);
    }

    public final boolean isKeyFrame() {
        return a(1);
    }

    public final void setFlags(int i10) {
        this.f72021a = i10;
    }
}
