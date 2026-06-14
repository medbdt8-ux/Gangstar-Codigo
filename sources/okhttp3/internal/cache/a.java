package okhttp3.internal.cache;

import java.io.IOException;
import okio.x;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public interface a {
    void abort();

    @NotNull
    x body() throws IOException;
}
