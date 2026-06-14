package io.odeeo.sdk;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final io.odeeo.internal.h1.k<Integer> f76778a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final io.odeeo.internal.h1.k<Integer> f76779b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final io.odeeo.internal.h1.k<Integer> f76780c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final io.odeeo.internal.h1.k<Integer> f76781d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final io.odeeo.internal.h1.k<Integer> f76782e;

    public h() {
        this(null, null, null, null, null, 31, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ h copy$default(h hVar, io.odeeo.internal.h1.k kVar, io.odeeo.internal.h1.k kVar2, io.odeeo.internal.h1.k kVar3, io.odeeo.internal.h1.k kVar4, io.odeeo.internal.h1.k kVar5, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            kVar = hVar.f76778a;
        }
        if ((i10 & 2) != 0) {
            kVar2 = hVar.f76779b;
        }
        io.odeeo.internal.h1.k kVar6 = kVar2;
        if ((i10 & 4) != 0) {
            kVar3 = hVar.f76780c;
        }
        io.odeeo.internal.h1.k kVar7 = kVar3;
        if ((i10 & 8) != 0) {
            kVar4 = hVar.f76781d;
        }
        io.odeeo.internal.h1.k kVar8 = kVar4;
        if ((i10 & 16) != 0) {
            kVar5 = hVar.f76782e;
        }
        return hVar.copy(kVar, kVar6, kVar7, kVar8, kVar5);
    }

    @NotNull
    public final io.odeeo.internal.h1.k<Integer> component1() {
        return this.f76778a;
    }

    @NotNull
    public final io.odeeo.internal.h1.k<Integer> component2() {
        return this.f76779b;
    }

    @NotNull
    public final io.odeeo.internal.h1.k<Integer> component3() {
        return this.f76780c;
    }

    @NotNull
    public final io.odeeo.internal.h1.k<Integer> component4() {
        return this.f76781d;
    }

    @NotNull
    public final io.odeeo.internal.h1.k<Integer> component5() {
        return this.f76782e;
    }

    @NotNull
    public final h copy(@NotNull io.odeeo.internal.h1.k<Integer> progressBarColor, @NotNull io.odeeo.internal.h1.k<Integer> visualizationMain, @NotNull io.odeeo.internal.h1.k<Integer> visualizationSecondaryFrom, @NotNull io.odeeo.internal.h1.k<Integer> visualizationSecondaryTo, @NotNull io.odeeo.internal.h1.k<Integer> sizeIcon) {
        Intrinsics.checkNotNullParameter(progressBarColor, "progressBarColor");
        Intrinsics.checkNotNullParameter(visualizationMain, "visualizationMain");
        Intrinsics.checkNotNullParameter(visualizationSecondaryFrom, "visualizationSecondaryFrom");
        Intrinsics.checkNotNullParameter(visualizationSecondaryTo, "visualizationSecondaryTo");
        Intrinsics.checkNotNullParameter(sizeIcon, "sizeIcon");
        return new h(progressBarColor, visualizationMain, visualizationSecondaryFrom, visualizationSecondaryTo, sizeIcon);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return Intrinsics.areEqual(this.f76778a, hVar.f76778a) && Intrinsics.areEqual(this.f76779b, hVar.f76779b) && Intrinsics.areEqual(this.f76780c, hVar.f76780c) && Intrinsics.areEqual(this.f76781d, hVar.f76781d) && Intrinsics.areEqual(this.f76782e, hVar.f76782e);
    }

    @NotNull
    public final io.odeeo.internal.h1.k<Integer> getProgressBarColor() {
        return this.f76778a;
    }

    @NotNull
    public final io.odeeo.internal.h1.k<Integer> getSizeIcon() {
        return this.f76782e;
    }

    @NotNull
    public final io.odeeo.internal.h1.k<Integer> getVisualizationMain() {
        return this.f76779b;
    }

    @NotNull
    public final io.odeeo.internal.h1.k<Integer> getVisualizationSecondaryFrom() {
        return this.f76780c;
    }

    @NotNull
    public final io.odeeo.internal.h1.k<Integer> getVisualizationSecondaryTo() {
        return this.f76781d;
    }

    public int hashCode() {
        return (((((((this.f76778a.hashCode() * 31) + this.f76779b.hashCode()) * 31) + this.f76780c.hashCode()) * 31) + this.f76781d.hashCode()) * 31) + this.f76782e.hashCode();
    }

    @NotNull
    public String toString() {
        return "AudioAdVisualizationData(progressBarColor=" + this.f76778a + ", visualizationMain=" + this.f76779b + ", visualizationSecondaryFrom=" + this.f76780c + ", visualizationSecondaryTo=" + this.f76781d + ", sizeIcon=" + this.f76782e + ')';
    }

    public h(@NotNull io.odeeo.internal.h1.k<Integer> progressBarColor, @NotNull io.odeeo.internal.h1.k<Integer> visualizationMain, @NotNull io.odeeo.internal.h1.k<Integer> visualizationSecondaryFrom, @NotNull io.odeeo.internal.h1.k<Integer> visualizationSecondaryTo, @NotNull io.odeeo.internal.h1.k<Integer> sizeIcon) {
        Intrinsics.checkNotNullParameter(progressBarColor, "progressBarColor");
        Intrinsics.checkNotNullParameter(visualizationMain, "visualizationMain");
        Intrinsics.checkNotNullParameter(visualizationSecondaryFrom, "visualizationSecondaryFrom");
        Intrinsics.checkNotNullParameter(visualizationSecondaryTo, "visualizationSecondaryTo");
        Intrinsics.checkNotNullParameter(sizeIcon, "sizeIcon");
        this.f76778a = progressBarColor;
        this.f76779b = visualizationMain;
        this.f76780c = visualizationSecondaryFrom;
        this.f76781d = visualizationSecondaryTo;
        this.f76782e = sizeIcon;
    }

    public /* synthetic */ h(io.odeeo.internal.h1.k kVar, io.odeeo.internal.h1.k kVar2, io.odeeo.internal.h1.k kVar3, io.odeeo.internal.h1.k kVar4, io.odeeo.internal.h1.k kVar5, int i10, kotlin.jvm.internal.l lVar) {
        this((i10 & 1) != 0 ? new io.odeeo.internal.h1.d(-1) : kVar, (i10 & 2) != 0 ? new io.odeeo.internal.h1.d(-1) : kVar2, (i10 & 4) != 0 ? new io.odeeo.internal.h1.d(Integer.valueOf(io.odeeo.internal.l2.c.f73155p.getCOLOR_DEFAULT_FROM$odeeoSdk_release())) : kVar3, (i10 & 8) != 0 ? new io.odeeo.internal.h1.d(Integer.valueOf(io.odeeo.internal.l2.c.f73155p.getCOLOR_DEFAULT_TO$odeeoSdk_release())) : kVar4, (i10 & 16) != 0 ? new io.odeeo.internal.h1.d(70) : kVar5);
    }
}
