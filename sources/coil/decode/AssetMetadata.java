package coil.decode;

import coil.decode.ImageSource;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class AssetMetadata extends ImageSource.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f5444a;

    public AssetMetadata(@NotNull String str) {
        this.f5444a = str;
    }

    public static /* synthetic */ void getFileName$annotations() {
    }

    @NotNull
    public final String getFileName() {
        return kotlin.text.j.substringAfter$default(this.f5444a, '/', (String) null, 2, (Object) null);
    }

    @NotNull
    public final String getFilePath() {
        return this.f5444a;
    }
}
