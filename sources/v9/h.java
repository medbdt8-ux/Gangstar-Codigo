package v9;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f82922a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final g f82923b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f82924c;

    public h(boolean z10, @NotNull g algorithmParams, long j10) {
        Intrinsics.checkNotNullParameter(algorithmParams, "algorithmParams");
        this.f82922a = z10;
        this.f82923b = algorithmParams;
        this.f82924c = j10;
    }

    @NotNull
    public final g getAlgorithmParams() {
        return this.f82923b;
    }

    public final long getDurationMs() {
        return this.f82924c;
    }

    public final boolean isBroken() {
        return this.f82922a;
    }
}
