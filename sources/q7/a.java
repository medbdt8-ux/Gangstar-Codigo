package q7;

import androidx.annotation.CallSuper;
import androidx.core.view.accessibility.AccessibilityEventCompat;
import androidx.media3.common.C;

/* JADX INFO: loaded from: classes9.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f81916a;

    protected final boolean a(int i10) {
        return (this.f81916a & i10) == i10;
    }

    public final void addFlag(int i10) {
        this.f81916a = i10 | this.f81916a;
    }

    @CallSuper
    public void clear() {
        this.f81916a = 0;
    }

    public final void clearFlag(int i10) {
        this.f81916a = (~i10) & this.f81916a;
    }

    public final boolean hasSupplementalData() {
        return a(268435456);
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

    public final boolean isLastSample() {
        return a(536870912);
    }

    public final boolean notDependedOn() {
        return a(AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL);
    }

    public final void setFlags(int i10) {
        this.f81916a = i10;
    }
}
