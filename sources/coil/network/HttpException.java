package coil.network;

import okhttp3.Response;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class HttpException extends RuntimeException {

    @NotNull
    private final Response response;

    public HttpException(@NotNull Response response) {
        super("HTTP " + response.code() + ": " + response.message());
        this.response = response;
    }

    @NotNull
    public final Response getResponse() {
        return this.response;
    }
}
