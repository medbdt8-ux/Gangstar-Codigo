package okhttp3;

import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.concurrent.TaskRunner;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final okhttp3.internal.connection.e f80500a;

    public g(@NotNull okhttp3.internal.connection.e delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.f80500a = delegate;
    }

    public final int connectionCount() {
        return this.f80500a.connectionCount();
    }

    public final void evictAll() {
        this.f80500a.evictAll();
    }

    @NotNull
    public final okhttp3.internal.connection.e getDelegate$okhttp() {
        return this.f80500a;
    }

    public final int idleConnectionCount() {
        return this.f80500a.idleConnectionCount();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public g(int i10, long j10, @NotNull TimeUnit timeUnit) {
        this(new okhttp3.internal.connection.e(TaskRunner.f80626i, i10, j10, timeUnit));
        Intrinsics.checkNotNullParameter(timeUnit, "timeUnit");
    }

    public g() {
        this(5, 5L, TimeUnit.MINUTES);
    }
}
