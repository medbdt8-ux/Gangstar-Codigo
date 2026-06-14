package i;

import coil.request.Options;
import java.io.File;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class a implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f55060a;

    public a(boolean z10) {
        this.f55060a = z10;
    }

    @Override // i.b
    @NotNull
    public String key(@NotNull File file, @NotNull Options options) {
        if (!this.f55060a) {
            return file.getPath();
        }
        return file.getPath() + ':' + file.lastModified();
    }
}
