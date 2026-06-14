package io.ktor.util;

import io.ktor.utils.io.ByteReadChannel;
import io.ktor.utils.io.ByteWriteChannel;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public interface Encoder {
    @NotNull
    ByteReadChannel decode(@NotNull ByteReadChannel byteReadChannel, @NotNull CoroutineContext coroutineContext);

    @NotNull
    ByteReadChannel encode(@NotNull ByteReadChannel byteReadChannel, @NotNull CoroutineContext coroutineContext);

    @NotNull
    ByteWriteChannel encode(@NotNull ByteWriteChannel byteWriteChannel, @NotNull CoroutineContext coroutineContext);

    public static final class DefaultImpls {
        public static /* synthetic */ ByteReadChannel decode$default(Encoder encoder, ByteReadChannel byteReadChannel, CoroutineContext coroutineContext, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: decode");
            }
            if ((i10 & 2) != 0) {
                coroutineContext = EmptyCoroutineContext.f77715a;
            }
            return encoder.decode(byteReadChannel, coroutineContext);
        }

        public static /* synthetic */ ByteReadChannel encode$default(Encoder encoder, ByteReadChannel byteReadChannel, CoroutineContext coroutineContext, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: encode");
            }
            if ((i10 & 2) != 0) {
                coroutineContext = EmptyCoroutineContext.f77715a;
            }
            return encoder.encode(byteReadChannel, coroutineContext);
        }

        public static /* synthetic */ ByteWriteChannel encode$default(Encoder encoder, ByteWriteChannel byteWriteChannel, CoroutineContext coroutineContext, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: encode");
            }
            if ((i10 & 2) != 0) {
                coroutineContext = EmptyCoroutineContext.f77715a;
            }
            return encoder.encode(byteWriteChannel, coroutineContext);
        }
    }
}
