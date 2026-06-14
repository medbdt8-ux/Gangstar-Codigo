package v9;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final m f82932a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f82933b;

    public j(@NotNull m source, boolean z10) {
        Intrinsics.checkNotNullParameter(source, "source");
        this.f82932a = source;
        this.f82933b = z10;
    }

    @NotNull
    public final m getSource() {
        return this.f82932a;
    }

    public final boolean isContextBased() {
        return this.f82933b;
    }

    public /* synthetic */ j(m mVar, boolean z10, int i10, kotlin.jvm.internal.l lVar) {
        this(mVar, (i10 & 2) != 0 ? false : z10);
    }
}
