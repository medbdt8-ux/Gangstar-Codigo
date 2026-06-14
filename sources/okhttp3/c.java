package okhttp3;

import java.io.IOException;
import okio.a0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public interface c extends Cloneable {

    public interface a {
        @NotNull
        c newCall(@NotNull Request request);
    }

    void cancel();

    @NotNull
    c clone();

    void enqueue(@NotNull d dVar);

    @NotNull
    Response execute() throws IOException;

    boolean isCanceled();

    boolean isExecuted();

    @NotNull
    Request request();

    @NotNull
    a0 timeout();
}
