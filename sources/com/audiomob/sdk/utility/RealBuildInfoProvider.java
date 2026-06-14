package com.audiomob.sdk.utility;

import android.os.Build;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class RealBuildInfoProvider implements BuildInfoProvider {

    @NotNull
    public static final RealBuildInfoProvider INSTANCE = new RealBuildInfoProvider();

    private RealBuildInfoProvider() {
    }

    @Override // com.audiomob.sdk.utility.BuildInfoProvider
    @Nullable
    public String getModel() {
        return Build.MODEL;
    }
}
