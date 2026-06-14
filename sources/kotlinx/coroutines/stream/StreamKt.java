package kotlinx.coroutines.stream;

import java.util.stream.Stream;
import kotlinx.coroutines.flow.e;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class StreamKt {
    @NotNull
    public static final <T> e consumeAsFlow(@NotNull Stream<T> stream) {
        return new StreamFlow(stream);
    }
}
