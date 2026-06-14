package io.ktor.utils.io;

import java.io.IOException;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.io.Source;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class SourceByteReadChannel implements ByteReadChannel {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Source f70057b;

    @Nullable
    private volatile CloseToken closed;

    public SourceByteReadChannel(@NotNull Source source) {
        Intrinsics.checkNotNullParameter(source, "source");
        this.f70057b = source;
    }

    public static /* synthetic */ void getReadBuffer$annotations() {
    }

    @Override // io.ktor.utils.io.ByteReadChannel
    @Nullable
    public Object awaitContent(int i10, @NotNull jc.c<? super Boolean> cVar) throws Throwable {
        Throwable closedCause = getClosedCause();
        if (closedCause == null) {
            return Boxing.boxBoolean(this.f70057b.request(i10));
        }
        throw closedCause;
    }

    @Override // io.ktor.utils.io.ByteReadChannel, io.ktor.utils.io.a, io.ktor.utils.io.ByteWriteChannel
    public void cancel(@Nullable Throwable th) {
        String message;
        if (this.closed != null) {
            return;
        }
        this.f70057b.close();
        if (th == null || (message = th.getMessage()) == null) {
            message = "Channel was cancelled";
        }
        this.closed = new CloseToken(new IOException(message, th));
    }

    @Override // io.ktor.utils.io.ByteReadChannel, io.ktor.utils.io.a, io.ktor.utils.io.ByteWriteChannel
    @Nullable
    public Throwable getClosedCause() {
        CloseToken closeToken = this.closed;
        if (closeToken != null) {
            return CloseToken.wrapCause$default(closeToken, null, 1, null);
        }
        return null;
    }

    @Override // io.ktor.utils.io.ByteReadChannel
    @NotNull
    public Source getReadBuffer() throws Throwable {
        Throwable closedCause = getClosedCause();
        if (closedCause == null) {
            return this.f70057b.getBuffer();
        }
        throw closedCause;
    }

    @Override // io.ktor.utils.io.ByteReadChannel
    public boolean isClosedForRead() {
        return this.f70057b.exhausted();
    }
}
