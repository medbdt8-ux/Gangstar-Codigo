package okhttp3;

import java.io.IOException;
import java.util.concurrent.TimeUnit;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public interface m {

    public interface a {
        @NotNull
        c call();

        int connectTimeoutMillis();

        @Nullable
        f connection();

        @NotNull
        Response proceed(@NotNull Request request) throws IOException;

        int readTimeoutMillis();

        @NotNull
        Request request();

        @NotNull
        a withConnectTimeout(int i10, @NotNull TimeUnit timeUnit);

        @NotNull
        a withReadTimeout(int i10, @NotNull TimeUnit timeUnit);

        @NotNull
        a withWriteTimeout(int i10, @NotNull TimeUnit timeUnit);

        int writeTimeoutMillis();
    }

    @NotNull
    Response intercept(@NotNull a aVar) throws IOException;
}
