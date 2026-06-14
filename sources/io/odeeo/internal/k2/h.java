package io.odeeo.internal.k2;

import io.odeeo.sdk.AdUnit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final h f72878a = new h();

    @NotNull
    public final AdUnit.CloseReason map(@NotNull io.odeeo.internal.f1.e error) {
        Intrinsics.checkNotNullParameter(error, "error");
        switch (error.getErrorCode()) {
            case AdUnit.ERROR_STOPPED_MANUALLY /* 8010 */:
                return AdUnit.CloseReason.AdRemovedByDev;
            case AdUnit.ERROR_PAUSE_EXPIRED /* 8011 */:
                return AdUnit.CloseReason.AdExpired;
            case AdUnit.ERROR_STOPPED_CLOSEBTN /* 8012 */:
                return AdUnit.CloseReason.UserClose;
            default:
                return AdUnit.CloseReason.Other;
        }
    }
}
