package io.ktor.network.sockets;

import io.ktor.utils.io.ByteReadChannel;
import io.ktor.utils.io.ByteWriteChannel;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Socket f69748a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ByteReadChannel f69749b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ByteWriteChannel f69750c;

    public g(@NotNull Socket socket, @NotNull ByteReadChannel input, @NotNull ByteWriteChannel output) {
        Intrinsics.checkNotNullParameter(socket, "socket");
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(output, "output");
        this.f69748a = socket;
        this.f69749b = input;
        this.f69750c = output;
    }

    @NotNull
    public final ByteReadChannel getInput() {
        return this.f69749b;
    }

    @NotNull
    public final ByteWriteChannel getOutput() {
        return this.f69750c;
    }

    @NotNull
    public final Socket getSocket() {
        return this.f69748a;
    }
}
