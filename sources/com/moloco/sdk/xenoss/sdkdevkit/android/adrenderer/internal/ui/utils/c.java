package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.utils;

import android.content.res.Resources;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.layout.LayoutCoordinatesKt;
import androidx.compose.ui.unit.IntSize;
import com.moloco.sdk.xenoss.sdkdevkit.android.core.services.a;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f51062a = new c();

    public final float a(int i10) {
        return i10 / Resources.getSystem().getDisplayMetrics().density;
    }

    @NotNull
    public final a.AbstractC0733a.g b(@NotNull LayoutCoordinates layoutCoordinates) {
        Intrinsics.checkNotNullParameter(layoutCoordinates, "<this>");
        return new a.AbstractC0733a.g(a(IntSize.m4225getWidthimpl(layoutCoordinates.mo3329getSizeYbymL2g())), a(IntSize.m4224getHeightimpl(layoutCoordinates.mo3329getSizeYbymL2g())));
    }

    @NotNull
    public final a.AbstractC0733a.f a(@NotNull LayoutCoordinates layoutCoordinates) {
        Intrinsics.checkNotNullParameter(layoutCoordinates, "<this>");
        return new a.AbstractC0733a.f(a((int) Offset.m1595getXimpl(LayoutCoordinatesKt.positionInRoot(layoutCoordinates))), a((int) Offset.m1596getYimpl(LayoutCoordinatesKt.positionInRoot(layoutCoordinates))));
    }

    @NotNull
    public final a.AbstractC0733a.f a(long j10) {
        return new a.AbstractC0733a.f(a((int) Offset.m1595getXimpl(j10)), a((int) Offset.m1596getYimpl(j10)));
    }

    @NotNull
    public final a.AbstractC0733a.c a(@NotNull LayoutCoordinates layoutCoordinates, @NotNull a.AbstractC0733a.c.EnumC0735a buttonType) {
        Intrinsics.checkNotNullParameter(layoutCoordinates, "<this>");
        Intrinsics.checkNotNullParameter(buttonType, "buttonType");
        return new a.AbstractC0733a.c(buttonType, a(layoutCoordinates), b(layoutCoordinates));
    }

    public final boolean a(@NotNull a.AbstractC0733a.c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "<this>");
        return cVar.f().c() > 0.0f && cVar.f().d() > 0.0f;
    }
}
