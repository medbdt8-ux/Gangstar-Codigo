package kotlinx.coroutines;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
final class f1 extends kotlinx.coroutines.internal.s implements Runnable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f78620f;

    public f1(long j10, @NotNull jc.c<Object> cVar) {
        super(cVar.getContext(), cVar);
        this.f78620f = j10;
    }

    @Override // kotlinx.coroutines.AbstractCoroutine, kotlinx.coroutines.JobSupport
    @NotNull
    public String nameString$kotlinx_coroutines_core() {
        return super.nameString$kotlinx_coroutines_core() + "(timeMillis=" + this.f78620f + ')';
    }

    @Override // java.lang.Runnable
    public void run() {
        cancelCoroutine(TimeoutKt.TimeoutCancellationException(this.f78620f, DelayKt.getDelay(getContext()), this));
    }
}
