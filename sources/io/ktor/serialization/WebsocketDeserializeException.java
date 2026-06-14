package io.ktor.serialization;

import io.ktor.websocket.Frame;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class WebsocketDeserializeException extends WebsocketContentConvertException {

    @NotNull
    private final Frame frame;

    public /* synthetic */ WebsocketDeserializeException(String str, Throwable th, Frame frame, int i10, l lVar) {
        this(str, (i10 & 2) != 0 ? null : th, frame);
    }

    @NotNull
    public final Frame getFrame() {
        return this.frame;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WebsocketDeserializeException(@NotNull String message, @Nullable Throwable th, @NotNull Frame frame) {
        super(message, th);
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(frame, "frame");
        this.frame = frame;
    }
}
