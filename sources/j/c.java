package j;

import coil.request.Options;
import okhttp3.HttpUrl;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class c implements d {
    @Override // j.d
    @NotNull
    public String map(@NotNull HttpUrl httpUrl, @NotNull Options options) {
        return httpUrl.toString();
    }
}
