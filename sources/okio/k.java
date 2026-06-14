package okio;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public class k extends a0 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private a0 f81203g;

    public k(@NotNull a0 delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.f81203g = delegate;
    }

    @Override // okio.a0
    public void awaitSignal(@NotNull Condition condition) throws InterruptedIOException {
        Intrinsics.checkNotNullParameter(condition, "condition");
        this.f81203g.awaitSignal(condition);
    }

    @Override // okio.a0
    public void cancel() {
        this.f81203g.cancel();
    }

    @Override // okio.a0
    @NotNull
    public a0 clearDeadline() {
        return this.f81203g.clearDeadline();
    }

    @Override // okio.a0
    @NotNull
    public a0 clearTimeout() {
        return this.f81203g.clearTimeout();
    }

    @Override // okio.a0
    public long deadlineNanoTime() {
        return this.f81203g.deadlineNanoTime();
    }

    @NotNull
    public final a0 delegate() {
        return this.f81203g;
    }

    @Override // okio.a0
    public boolean hasDeadline() {
        return this.f81203g.hasDeadline();
    }

    /* JADX INFO: renamed from: setDelegate, reason: collision with other method in class */
    public final /* synthetic */ void m9069setDelegate(a0 a0Var) {
        Intrinsics.checkNotNullParameter(a0Var, "<set-?>");
        this.f81203g = a0Var;
    }

    @Override // okio.a0
    public void throwIfReached() throws IOException {
        this.f81203g.throwIfReached();
    }

    @Override // okio.a0
    @NotNull
    public a0 timeout(long j10, @NotNull TimeUnit unit) {
        Intrinsics.checkNotNullParameter(unit, "unit");
        return this.f81203g.timeout(j10, unit);
    }

    @Override // okio.a0
    public long timeoutNanos() {
        return this.f81203g.timeoutNanos();
    }

    @Override // okio.a0
    public void waitUntilNotified(@NotNull Object monitor) throws InterruptedIOException {
        Intrinsics.checkNotNullParameter(monitor, "monitor");
        this.f81203g.waitUntilNotified(monitor);
    }

    @Override // okio.a0
    @NotNull
    public a0 deadlineNanoTime(long j10) {
        return this.f81203g.deadlineNanoTime(j10);
    }

    @NotNull
    public final k setDelegate(@NotNull a0 delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.f81203g = delegate;
        return this;
    }
}
