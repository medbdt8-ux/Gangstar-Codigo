package k2;

import androidx.media3.common.C;

/* JADX INFO: loaded from: classes5.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f77363a;

    protected final boolean a(int i10) {
        return (this.f77363a & i10) == i10;
    }

    public final void addFlag(int i10) {
        this.f77363a = i10 | this.f77363a;
    }

    public void clear() {
        this.f77363a = 0;
    }

    public final void clearFlag(int i10) {
        this.f77363a = (~i10) & this.f77363a;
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

    public final boolean isFirstSample() {
        return a(C.BUFFER_FLAG_FIRST_SAMPLE);
    }

    public final boolean isKeyFrame() {
        return a(1);
    }

    public final void setFlags(int i10) {
        this.f77363a = i10;
    }
}
