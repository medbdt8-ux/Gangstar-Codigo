package io.ktor.utils.io;

import kotlin.jvm.internal.Intrinsics;
import oc.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class CloseHookByteWriteChannelKt {
    @NotNull
    public static final ByteWriteChannel onClose(@NotNull ByteWriteChannel byteWriteChannel, @NotNull l onClose) {
        Intrinsics.checkNotNullParameter(byteWriteChannel, "<this>");
        Intrinsics.checkNotNullParameter(onClose, "onClose");
        return new CloseHookByteWriteChannel(byteWriteChannel, onClose);
    }
}
