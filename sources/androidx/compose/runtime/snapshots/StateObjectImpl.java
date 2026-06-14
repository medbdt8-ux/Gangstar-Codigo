package androidx.compose.runtime.snapshots;

import androidx.compose.runtime.AtomicInt;
import androidx.compose.runtime.internal.StabilityInferred;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@StabilityInferred(parameters = 1)
public abstract class StateObjectImpl implements StateObject {
    public static final int $stable = 0;

    @NotNull
    private final AtomicInt readerKind = new AtomicInt(0);

    /* JADX INFO: renamed from: isReadIn-h_f27i8$runtime_release, reason: not valid java name */
    public final boolean m1496isReadInh_f27i8$runtime_release(int i10) {
        return (i10 & ReaderKind.m1480constructorimpl(this.readerKind.get())) != 0;
    }

    /* JADX INFO: renamed from: recordReadIn-h_f27i8$runtime_release, reason: not valid java name */
    public final void m1497recordReadInh_f27i8$runtime_release(int i10) {
        int iM1480constructorimpl;
        do {
            iM1480constructorimpl = ReaderKind.m1480constructorimpl(this.readerKind.get());
            if ((iM1480constructorimpl & i10) != 0) {
                return;
            }
        } while (!this.readerKind.compareAndSet(iM1480constructorimpl, ReaderKind.m1480constructorimpl(iM1480constructorimpl | i10)));
    }
}
