package io.ktor.utils.io.core;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.io.Buffer;
import kotlinx.io.SourcesKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class BuffersKt {
    public static final boolean isEmpty(@NotNull Buffer buffer) {
        Intrinsics.checkNotNullParameter(buffer, "<this>");
        return buffer.getSize() == 0;
    }

    @NotNull
    public static final byte[] readBytes(@NotNull Buffer buffer, int i10) {
        Intrinsics.checkNotNullParameter(buffer, "<this>");
        return SourcesKt.readByteArray(buffer, i10);
    }

    public static /* synthetic */ byte[] readBytes$default(Buffer buffer, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = (int) buffer.getSize();
        }
        return readBytes(buffer, i10);
    }
}
