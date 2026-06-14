package v9;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class r implements c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f82971a;

    public r(@NotNull String html) {
        Intrinsics.checkNotNullParameter(html, "html");
        this.f82971a = html;
    }

    @NotNull
    public final String getHtml() {
        return this.f82971a;
    }
}
