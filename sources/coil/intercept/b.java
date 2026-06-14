package coil.intercept;

import coil.request.ImageRequest;
import coil.request.d;
import coil.size.Size;
import jc.c;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public interface b {

    public interface a {
        @NotNull
        ImageRequest getRequest();

        @NotNull
        Size getSize();

        @Nullable
        Object proceed(@NotNull ImageRequest imageRequest, @NotNull c<? super d> cVar);

        @NotNull
        a withSize(@NotNull Size size);
    }

    @Nullable
    Object intercept(@NotNull a aVar, @NotNull c<? super d> cVar);
}
