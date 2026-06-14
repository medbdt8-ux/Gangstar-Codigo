package kotlinx.coroutines.channels;

import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.internal.t;
import kotlinx.coroutines.j1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
final class q implements j1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CancellableContinuationImpl f78551a;

    public q(@NotNull CancellableContinuationImpl<? super ChannelResult<Object>> cancellableContinuationImpl) {
        this.f78551a = cancellableContinuationImpl;
    }

    @Override // kotlinx.coroutines.j1
    public void invokeOnCancellation(@NotNull t tVar, int i10) {
        this.f78551a.invokeOnCancellation(tVar, i10);
    }
}
