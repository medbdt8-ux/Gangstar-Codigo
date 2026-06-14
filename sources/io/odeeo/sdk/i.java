package io.odeeo.sdk;

import android.graphics.Color;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public h f76785a = new h(null, null, null, null, null, 31, null);

    public final void applyConfigColors(@NotNull io.odeeo.internal.i1.c config) {
        Intrinsics.checkNotNullParameter(config, "config");
        try {
            if (config.hasAudioOnlyWaveColor$odeeoSdk_release() && !this.f76785a.getVisualizationMain().isSetByUser()) {
                this.f76785a = h.copy$default(this.f76785a, null, new io.odeeo.internal.h1.d(Integer.valueOf(Color.parseColor(config.getAudioOnlyWaveColor()))), null, null, null, 29, null);
            }
            if (config.hasDefaultBackgroundColor$odeeoSdk_release() && !this.f76785a.getVisualizationSecondaryFrom().isSetByUser() && !this.f76785a.getVisualizationSecondaryTo().isSetByUser()) {
                int color = Color.parseColor(config.getAudioOnlyBackgroundColor());
                this.f76785a = h.copy$default(this.f76785a, null, null, new io.odeeo.internal.h1.d(Integer.valueOf(color)), new io.odeeo.internal.h1.d(Integer.valueOf(color)), null, 19, null);
            }
            if (!config.hasProgressBarColor$odeeoSdk_release() || this.f76785a.getProgressBarColor().isSetByUser()) {
                return;
            }
            this.f76785a = h.copy$default(this.f76785a, new io.odeeo.internal.h1.d(Integer.valueOf(Color.parseColor(config.getProgressBarColor()))), null, null, null, null, 30, null);
        } catch (Exception e10) {
            io.odeeo.internal.w1.b.f76269a.w(Intrinsics.stringPlus("Error while parsing colors from config: ", e10.getMessage()));
        }
    }

    public final void applyTo(@NotNull AdUnitBase<?> adUnitBase) {
        Intrinsics.checkNotNullParameter(adUnitBase, "adUnitBase");
        adUnitBase.setVisualizationColor(this.f76785a.getVisualizationMain().getValue().intValue(), this.f76785a.getVisualizationSecondaryFrom().getValue().intValue(), this.f76785a.getVisualizationSecondaryTo().getValue().intValue());
    }

    @NotNull
    public final h getVisualizationData() {
        return this.f76785a;
    }

    public final void setAudioOnlyAnimationColor(@NotNull String mainColorHex) {
        Intrinsics.checkNotNullParameter(mainColorHex, "mainColorHex");
        try {
            this.f76785a = h.copy$default(this.f76785a, null, new io.odeeo.internal.h1.l(Integer.valueOf(Color.parseColor(mainColorHex))), null, null, null, 29, null);
        } catch (IllegalArgumentException unused) {
            io.odeeo.internal.w1.b.f76269a.w(Intrinsics.stringPlus("Invalid color format: ", mainColorHex));
        }
    }

    public final void setAudioOnlyBackgroundColor(@NotNull String backgroundColorHex) {
        Intrinsics.checkNotNullParameter(backgroundColorHex, "backgroundColorHex");
        try {
            int color = Color.parseColor(backgroundColorHex);
            this.f76785a = h.copy$default(this.f76785a, null, null, new io.odeeo.internal.h1.l(Integer.valueOf(color)), new io.odeeo.internal.h1.l(Integer.valueOf(color)), null, 19, null);
        } catch (IllegalArgumentException unused) {
            io.odeeo.internal.w1.b.f76269a.w(Intrinsics.stringPlus("Invalid color format: ", backgroundColorHex));
        }
    }

    public final void setIconSize(int i10) {
        this.f76785a = h.copy$default(this.f76785a, null, null, null, null, new io.odeeo.internal.h1.l(Integer.valueOf(i10)), 15, null);
    }

    public final void setProgressBarColor(@NotNull String colorHex) {
        Intrinsics.checkNotNullParameter(colorHex, "colorHex");
        try {
            this.f76785a = h.copy$default(this.f76785a, new io.odeeo.internal.h1.l(Integer.valueOf(Color.parseColor(colorHex))), null, null, null, null, 30, null);
        } catch (IllegalArgumentException unused) {
            io.odeeo.internal.w1.b.f76269a.w(Intrinsics.stringPlus("Invalid color format: ", colorHex));
        }
    }

    public final void setVisualizationData(@NotNull h hVar) {
        Intrinsics.checkNotNullParameter(hVar, "<set-?>");
        this.f76785a = hVar;
    }
}
