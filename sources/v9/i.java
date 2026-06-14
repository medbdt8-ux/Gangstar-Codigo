package v9;

import io.bidmachine.rendering.model.StopDetectorAfter;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f82925a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final double f82926b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f82927c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f82928d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final StopDetectorAfter f82929e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final double f82930f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final List f82931g;

    public i(long j10, double d10, boolean z10, boolean z11, @NotNull StopDetectorAfter stopAfter, double d11, @NotNull List<g> algorithms) {
        Intrinsics.checkNotNullParameter(stopAfter, "stopAfter");
        Intrinsics.checkNotNullParameter(algorithms, "algorithms");
        this.f82925a = j10;
        this.f82926b = d10;
        this.f82927c = z10;
        this.f82928d = z11;
        this.f82929e = stopAfter;
        this.f82930f = d11;
        this.f82931g = algorithms;
    }

    @NotNull
    public final List<g> getAlgorithms() {
        return this.f82931g;
    }

    public final double getDownscaleFactor() {
        return this.f82926b;
    }

    @NotNull
    public final StopDetectorAfter getStopAfter() {
        return this.f82929e;
    }

    public final long getTimeout() {
        return this.f82925a;
    }

    public final double getWeightThreshold() {
        return this.f82930f;
    }

    public final boolean isAllowDuplicate() {
        return this.f82928d;
    }

    public final boolean isErrorOnly() {
        return this.f82927c;
    }
}
