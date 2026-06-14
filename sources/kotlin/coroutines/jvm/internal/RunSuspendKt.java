package kotlin.coroutines.jvm.internal;

import kotlin.coroutines.ContinuationKt;
import kotlin.jvm.internal.Intrinsics;
import oc.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class RunSuspendKt {
    public static final void runSuspend(@NotNull l block) {
        Intrinsics.checkNotNullParameter(block, "block");
        e eVar = new e();
        ContinuationKt.startCoroutine(block, eVar);
        eVar.await();
    }
}
