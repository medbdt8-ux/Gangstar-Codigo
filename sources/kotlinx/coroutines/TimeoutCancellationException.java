package kotlinx.coroutines;

import java.util.concurrent.CancellationException;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class TimeoutCancellationException extends CancellationException implements n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final transient Job f78452a;

    public TimeoutCancellationException(@NotNull String str, @Nullable Job job) {
        super(str);
        this.f78452a = job;
    }

    @Override // kotlinx.coroutines.n
    @NotNull
    public TimeoutCancellationException createCopy() {
        String message = getMessage();
        if (message == null) {
            message = "";
        }
        TimeoutCancellationException timeoutCancellationException = new TimeoutCancellationException(message, this.f78452a);
        timeoutCancellationException.initCause(this);
        return timeoutCancellationException;
    }

    public TimeoutCancellationException(@NotNull String str) {
        this(str, null);
    }
}
