package coil.util;

import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlinx.coroutines.CancellableContinuationImpl;
import okhttp3.Response;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: coil.util.-Calls, reason: invalid class name */
/* JADX INFO: loaded from: classes3.dex */
public final class Calls {
    @Nullable
    public static final Object await(@NotNull okhttp3.c cVar, @NotNull jc.c<? super Response> cVar2) {
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(kotlin.coroutines.intrinsics.a.intercepted(cVar2), 1);
        cancellableContinuationImpl.initCancellability();
        a aVar = new a(cVar, cancellableContinuationImpl);
        cVar.enqueue(aVar);
        cancellableContinuationImpl.invokeOnCancellation(aVar);
        Object result = cancellableContinuationImpl.getResult();
        if (result == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(cVar2);
        }
        return result;
    }
}
