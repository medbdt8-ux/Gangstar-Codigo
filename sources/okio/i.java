package okio;

import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public abstract class i implements x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final x f81164a;

    public i(@NotNull x delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.f81164a = delegate;
    }

    @NotNull
    /* JADX INFO: renamed from: -deprecated_delegate, reason: not valid java name */
    public final x m9067deprecated_delegate() {
        return this.f81164a;
    }

    @Override // okio.x, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f81164a.close();
    }

    @NotNull
    public final x delegate() {
        return this.f81164a;
    }

    @Override // okio.x, java.io.Flushable
    public void flush() throws IOException {
        this.f81164a.flush();
    }

    @Override // okio.x
    @NotNull
    public a0 timeout() {
        return this.f81164a.timeout();
    }

    @NotNull
    public String toString() {
        return getClass().getSimpleName() + '(' + this.f81164a + ')';
    }

    @Override // okio.x
    public void write(@NotNull Buffer source, long j10) throws IOException {
        Intrinsics.checkNotNullParameter(source, "source");
        this.f81164a.write(source, j10);
    }
}
