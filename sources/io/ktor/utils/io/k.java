package io.ktor.utils.io;

import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.s;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class k implements s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ByteWriteChannel f70087a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final CoroutineContext f70088b;

    public k(@NotNull ByteWriteChannel channel, @NotNull CoroutineContext coroutineContext) {
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(coroutineContext, "coroutineContext");
        this.f70087a = channel;
        this.f70088b = coroutineContext;
    }

    @NotNull
    public final ByteWriteChannel getChannel() {
        return this.f70087a;
    }

    @Override // kotlinx.coroutines.s
    @NotNull
    public CoroutineContext getCoroutineContext() {
        return this.f70088b;
    }
}
