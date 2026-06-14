package la;

import io.ktor.http.Headers;
import io.ktor.http.HttpStatusCode;
import io.ktor.http.content.OutgoingContent;
import io.ktor.utils.io.ByteReadChannel;
import kotlin.coroutines.CoroutineContext;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public interface y {
    @Nullable
    Object adapt(@NotNull u uVar, @NotNull HttpStatusCode httpStatusCode, @NotNull Headers headers, @NotNull ByteReadChannel byteReadChannel, @NotNull OutgoingContent outgoingContent, @NotNull CoroutineContext coroutineContext);
}
