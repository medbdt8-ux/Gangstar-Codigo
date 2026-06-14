package io.ktor.util;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public interface ContentEncoder extends Encoder {

    public static final class DefaultImpls {
        @Nullable
        public static Long predictCompressedLength(@NotNull ContentEncoder contentEncoder, long j10) {
            return null;
        }
    }
}
