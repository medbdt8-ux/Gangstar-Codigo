package coil.fetch;

import coil.ImageLoader;
import coil.request.Options;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public interface h {

    public interface a {
        @Nullable
        h create(@NotNull Object obj, @NotNull Options options, @NotNull ImageLoader imageLoader);
    }

    @Nullable
    Object fetch(@NotNull jc.c<? super g> cVar);
}
