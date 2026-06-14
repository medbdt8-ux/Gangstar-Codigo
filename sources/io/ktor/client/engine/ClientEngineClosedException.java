package io.ktor.client.engine;

import kotlin.jvm.internal.l;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class ClientEngineClosedException extends IllegalStateException {

    @Nullable
    private final Throwable cause;

    /* JADX WARN: Multi-variable type inference failed */
    public ClientEngineClosedException() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    @Override // java.lang.Throwable
    @Nullable
    public Throwable getCause() {
        return this.cause;
    }

    public /* synthetic */ ClientEngineClosedException(Throwable th, int i10, l lVar) {
        this((i10 & 1) != 0 ? null : th);
    }

    public ClientEngineClosedException(@Nullable Throwable th) {
        super("Client already closed");
        this.cause = th;
    }
}
