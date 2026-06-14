package io.bidmachine.rendering.model;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import v9.h;

/* JADX INFO: loaded from: classes9.dex */
public final class BrokenCreativeEvent {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final double f64542a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f64543b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f64544c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f64545d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final List f64546e;

    public BrokenCreativeEvent(double d10, int i10, @NotNull String adElementName, long j10, @NotNull List<h> algorithmResults) {
        Intrinsics.checkNotNullParameter(adElementName, "adElementName");
        Intrinsics.checkNotNullParameter(algorithmResults, "algorithmResults");
        this.f64542a = d10;
        this.f64543b = i10;
        this.f64544c = adElementName;
        this.f64545d = j10;
        this.f64546e = algorithmResults;
    }

    public final double component1() {
        return this.f64542a;
    }

    public final int component2() {
        return this.f64543b;
    }

    @NotNull
    public final String component3() {
        return this.f64544c;
    }

    public final long component4() {
        return this.f64545d;
    }

    @NotNull
    public final List<h> component5() {
        return this.f64546e;
    }

    @NotNull
    public final BrokenCreativeEvent copy(double d10, int i10, @NotNull String adElementName, long j10, @NotNull List<h> algorithmResults) {
        Intrinsics.checkNotNullParameter(adElementName, "adElementName");
        Intrinsics.checkNotNullParameter(algorithmResults, "algorithmResults");
        return new BrokenCreativeEvent(d10, i10, adElementName, j10, algorithmResults);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!Intrinsics.areEqual(BrokenCreativeEvent.class, obj != null ? obj.getClass() : null)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type io.bidmachine.rendering.model.BrokenCreativeEvent");
        BrokenCreativeEvent brokenCreativeEvent = (BrokenCreativeEvent) obj;
        return this.f64542a == brokenCreativeEvent.f64542a && this.f64543b == brokenCreativeEvent.f64543b && Intrinsics.areEqual(this.f64544c, brokenCreativeEvent.f64544c);
    }

    @NotNull
    public final String getAdElementName() {
        return this.f64544c;
    }

    public final int getAdPhaseSequence() {
        return this.f64543b;
    }

    @NotNull
    public final List<h> getAlgorithmResults() {
        return this.f64546e;
    }

    public final long getDurationMs() {
        return this.f64545d;
    }

    public int hashCode() {
        return (((Double.hashCode(this.f64542a) * 31) + this.f64543b) * 31) + this.f64544c.hashCode();
    }

    public final double isBroken() {
        return this.f64542a;
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("isBroken - ");
        sb2.append(this.f64542a);
        sb2.append(" (");
        sb2.append(this.f64542a == 1.0d);
        sb2.append("), adPhaseSequence - ");
        sb2.append(this.f64543b);
        sb2.append(", adElementName - ");
        sb2.append(this.f64544c);
        sb2.append(", durationMs - ");
        sb2.append(this.f64545d);
        return sb2.toString();
    }
}
