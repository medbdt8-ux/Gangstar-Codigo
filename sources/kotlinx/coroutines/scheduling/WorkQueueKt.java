package kotlinx.coroutines.scheduling;

import org.jetbrains.annotations.NotNull;
import vc.g;

/* JADX INFO: loaded from: classes10.dex */
public final class WorkQueueKt {
    public static final int getMaskForStealingMode(@NotNull g gVar) {
        return gVar.f82995b ? 1 : 2;
    }
}
