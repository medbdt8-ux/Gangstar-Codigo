package io.ktor.utils.io;

import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.s;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class i implements s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ByteReadChannel f70072a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final CoroutineContext f70073b;

    public i(@NotNull ByteReadChannel channel, @NotNull CoroutineContext coroutineContext) {
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(coroutineContext, "coroutineContext");
        this.f70072a = channel;
        this.f70073b = coroutineContext;
    }

    @NotNull
    public final ByteReadChannel getChannel() {
        return this.f70072a;
    }

    @Override // kotlinx.coroutines.s
    @NotNull
    public CoroutineContext getCoroutineContext() {
        return this.f70073b;
    }
}
