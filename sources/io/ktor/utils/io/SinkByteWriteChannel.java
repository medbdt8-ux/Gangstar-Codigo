package io.ktor.utils.io;

import java.io.IOException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.internal.Intrinsics;
import kotlin.m;
import kotlinx.io.CoreKt;
import kotlinx.io.Sink;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class SinkByteWriteChannel implements ByteWriteChannel {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final /* synthetic */ AtomicReferenceFieldUpdater f70055c = AtomicReferenceFieldUpdater.newUpdater(SinkByteWriteChannel.class, Object.class, "closed");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Sink f70056b;

    @NotNull
    volatile /* synthetic */ Object closed;

    public SinkByteWriteChannel(@NotNull yc.c origin) {
        Intrinsics.checkNotNullParameter(origin, "origin");
        this.closed = null;
        this.f70056b = CoreKt.buffered(origin);
    }

    public static /* synthetic */ void getWriteBuffer$annotations() {
    }

    @Override // io.ktor.utils.io.ByteWriteChannel
    public void cancel(@Nullable Throwable th) {
        androidx.concurrent.futures.a.a(f70055c, this, null, th == null ? CloseTokenKt.getCLOSED() : new CloseToken(th));
    }

    @Override // io.ktor.utils.io.ByteWriteChannel
    @Nullable
    public Object flush(@NotNull jc.c<? super m> cVar) {
        getWriteBuffer().flush();
        return m.f77947a;
    }

    @Override // io.ktor.utils.io.ByteWriteChannel
    @Nullable
    public Object flushAndClose(@NotNull jc.c<? super m> cVar) {
        getWriteBuffer().flush();
        return !androidx.concurrent.futures.a.a(f70055c, this, null, CloseTokenKt.getCLOSED()) ? m.f77947a : m.f77947a;
    }

    @Override // io.ktor.utils.io.ByteWriteChannel
    @Nullable
    public Throwable getClosedCause() {
        CloseToken closeToken = (CloseToken) this.closed;
        if (closeToken != null) {
            return CloseToken.wrapCause$default(closeToken, null, 1, null);
        }
        return null;
    }

    @Override // io.ktor.utils.io.ByteWriteChannel
    @NotNull
    public Sink getWriteBuffer() throws Throwable {
        if (!isClosedForWrite()) {
            return this.f70056b;
        }
        Throwable closedCause = getClosedCause();
        if (closedCause == null) {
            throw new IOException("Channel is closed for write");
        }
        throw closedCause;
    }

    @Override // io.ktor.utils.io.ByteWriteChannel
    public boolean isClosedForWrite() {
        return this.closed != null;
    }
}
