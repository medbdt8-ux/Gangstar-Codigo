package io.ktor.utils.io.core;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.io.Source;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class InputKt {
    public static final boolean getEndOfInput(@NotNull Source source) {
        Intrinsics.checkNotNullParameter(source, "<this>");
        return source.exhausted();
    }

    public static final int readAvailable(@NotNull Source source, @NotNull byte[] buffer, int i10, int i11) {
        Intrinsics.checkNotNullParameter(source, "<this>");
        Intrinsics.checkNotNullParameter(buffer, "buffer");
        int atMostTo = source.readAtMostTo(buffer, i10, i11 + i10);
        if (atMostTo == -1) {
            return 0;
        }
        return atMostTo;
    }

    public static /* synthetic */ int readAvailable$default(Source source, byte[] bArr, int i10, int i11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            i10 = 0;
        }
        if ((i12 & 4) != 0) {
            i11 = bArr.length - i10;
        }
        return readAvailable(source, bArr, i10, i11);
    }
}
