package kotlinx.coroutines.flow.internal;

import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.SharedFlowImpl;
import kotlinx.coroutines.flow.u;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
final class m extends SharedFlowImpl implements u {
    public m(int i10) {
        super(1, Integer.MAX_VALUE, BufferOverflow.f78472b);
        tryEmit(Integer.valueOf(i10));
    }

    public final boolean increment(int i10) {
        boolean zTryEmit;
        synchronized (this) {
            zTryEmit = tryEmit(Integer.valueOf(((Number) s()).intValue() + i10));
        }
        return zTryEmit;
    }

    @Override // kotlinx.coroutines.flow.u
    @NotNull
    public Integer getValue() {
        Integer numValueOf;
        synchronized (this) {
            numValueOf = Integer.valueOf(((Number) s()).intValue());
        }
        return numValueOf;
    }
}
