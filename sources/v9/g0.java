package v9;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class g0 implements c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f82921a;

    public g0(@NotNull String xml) {
        Intrinsics.checkNotNullParameter(xml, "xml");
        this.f82921a = xml;
    }

    @NotNull
    public final String getXml() {
        return this.f82921a;
    }
}
