package io.ktor.network.selector;

import java.nio.channels.SelectableChannel;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CancellableContinuation;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public abstract class c implements b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f69703c = AtomicIntegerFieldUpdater.newUpdater(c.class, "_interestedOps");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AtomicBoolean f69704a = new AtomicBoolean(false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final InterestSuspensionsMap f69705b = new InterestSuspensionsMap();

    @NotNull
    private volatile /* synthetic */ int _interestedOps = 0;

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.f69704a.compareAndSet(false, true)) {
            this._interestedOps = 0;
            InterestSuspensionsMap suspensions = getSuspensions();
            for (SelectInterest selectInterest : SelectInterest.f69688a.getAllInterests()) {
                CancellableContinuation cancellableContinuationRemoveSuspension = suspensions.removeSuspension(selectInterest);
                if (cancellableContinuationRemoveSuspension != null) {
                    Result.a aVar = Result.f77513a;
                    cancellableContinuationRemoveSuspension.resumeWith(Result.m8231constructorimpl(ResultKt.createFailure(new ClosedChannelCancellationException())));
                }
            }
        }
    }

    @Override // io.ktor.network.selector.b, kotlinx.coroutines.z
    public abstract /* synthetic */ void dispose();

    @Override // io.ktor.network.selector.b
    @NotNull
    public abstract /* synthetic */ SelectableChannel getChannel();

    @Override // io.ktor.network.selector.b
    public int getInterestedOps() {
        return this._interestedOps;
    }

    @Override // io.ktor.network.selector.b
    @NotNull
    public InterestSuspensionsMap getSuspensions() {
        return this.f69705b;
    }

    @Override // io.ktor.network.selector.b
    public void interestOp(@NotNull SelectInterest interest, boolean z10) {
        int i10;
        Intrinsics.checkNotNullParameter(interest, "interest");
        int flag = interest.getFlag();
        do {
            i10 = this._interestedOps;
        } while (!f69703c.compareAndSet(this, i10, z10 ? i10 | flag : (~flag) & i10));
    }

    @Override // io.ktor.network.selector.b
    public boolean isClosed() {
        return this.f69704a.get();
    }
}
