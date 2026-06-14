package com.audiomob.sdk.managers;

import android.annotation.SuppressLint;
import android.content.Context;
import android.provider.Settings;
import com.audiomob.sdk.interfaces.utility.IAMDebug;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class DeviceSettingsUtils {
    @SuppressLint({"HardwareIds"})
    @Nullable
    public final String getDeviceId$Audiomob_android_sdk_release(@NotNull Context context, @NotNull IAMDebug amDebug) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(amDebug, "amDebug");
        try {
            return Settings.Secure.getString(context.getContentResolver(), "android_id");
        } catch (Exception e10) {
            amDebug.log("An error occurred while fetching device id: " + e10.getMessage());
            return null;
        }
    }
}
