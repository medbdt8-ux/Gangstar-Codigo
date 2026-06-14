package coil.decode;

import coil.ImageLoader;
import coil.fetch.SourceResult;
import coil.request.Options;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public interface d {

    public interface a {
        @Nullable
        d create(@NotNull SourceResult sourceResult, @NotNull Options options, @NotNull ImageLoader imageLoader);
    }

    @Nullable
    Object decode(@NotNull jc.c<? super DecodeResult> cVar);
}
