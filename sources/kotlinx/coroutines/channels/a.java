package kotlinx.coroutines.channels;

import java.util.concurrent.CancellationException;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineExceptionHandlerKt;
import kotlinx.coroutines.DebugStringsKt;
import kotlinx.coroutines.ExceptionsKt;
import kotlinx.coroutines.Job;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
class a extends g implements ActorScope {
    public a(@NotNull CoroutineContext coroutineContext, @NotNull Channel channel, boolean z10) {
        super(coroutineContext, channel, false, z10);
        s((Job) coroutineContext.get(Job.Q8));
    }

    @Override // kotlinx.coroutines.JobSupport
    protected void C(Throwable th) {
        Channel channelS = S();
        if (th != null) {
            CancellationException = th instanceof CancellationException ? (CancellationException) th : null;
            if (CancellationException == null) {
                CancellationException = ExceptionsKt.CancellationException(DebugStringsKt.getClassSimpleName(this) + " was cancelled", th);
            }
        }
        channelS.cancel(CancellationException);
    }

    @Override // kotlinx.coroutines.JobSupport
    protected boolean r(Throwable th) {
        CoroutineExceptionHandlerKt.handleCoroutineException(getContext(), th);
        return true;
    }
}
