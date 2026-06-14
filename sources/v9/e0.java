package v9;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class e0 implements c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f82909a;

    public e0(@NotNull List<String> urls) {
        Intrinsics.checkNotNullParameter(urls, "urls");
        this.f82909a = urls;
    }

    @NotNull
    public final List<String> getUrls() {
        return this.f82909a;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public e0(@NotNull String url) {
        this((List<String>) kotlin.collections.b0.listOf(url));
        Intrinsics.checkNotNullParameter(url, "url");
    }
}
