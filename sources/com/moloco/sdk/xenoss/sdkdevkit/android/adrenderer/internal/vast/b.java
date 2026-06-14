package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast;

import java.util.Comparator;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class b implements Comparator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final double f51133a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Long f51134b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Integer f51135c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Integer f51136e;

    public b(double d10, @Nullable Long l10, @Nullable Integer num, @Nullable Integer num2) {
        this.f51133a = d10;
        this.f51134b = l10;
        this.f51135c = num;
        this.f51136e = num2;
    }

    @Override // java.util.Comparator
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compare(@NotNull com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.s mf1, @NotNull com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.s mf2) {
        Intrinsics.checkNotNullParameter(mf1, "mf1");
        Intrinsics.checkNotNullParameter(mf2, "mf2");
        Pair pairB = g.b(mf1, mf2, this.f51133a, this.f51134b, this.f51135c, this.f51136e);
        return Intrinsics.compare(((Number) pairB.component2()).intValue(), ((Number) pairB.component1()).intValue());
    }

    public /* synthetic */ b(double d10, Long l10, Integer num, Integer num2, int i10, kotlin.jvm.internal.l lVar) {
        this(d10, (i10 & 2) != 0 ? null : l10, (i10 & 4) != 0 ? null : num, (i10 & 8) != 0 ? null : num2);
    }
}
