package okhttp3;

import java.io.IOException;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public interface d {
    void onFailure(@NotNull c cVar, @NotNull IOException iOException);

    void onResponse(@NotNull c cVar, @NotNull Response response) throws IOException;
}
