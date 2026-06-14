package okhttp3;

import java.net.Socket;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public interface f {
    @Nullable
    Handshake handshake();

    @NotNull
    Protocol protocol();

    @NotNull
    n route();

    @NotNull
    Socket socket();
}
