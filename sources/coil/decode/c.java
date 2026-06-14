package coil.decode;

import android.net.Uri;
import coil.decode.ImageSource;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class c extends ImageSource.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Uri f5466a;

    public c(@NotNull Uri uri) {
        this.f5466a = uri;
    }

    @NotNull
    public final Uri getUri() {
        return this.f5466a;
    }
}
