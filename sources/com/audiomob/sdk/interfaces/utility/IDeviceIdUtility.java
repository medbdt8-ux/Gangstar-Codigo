package com.audiomob.sdk.interfaces.utility;

import com.audiomob.sdk.data.requests.ThirdPartyDeviceID;
import com.audiomob.sdk.managers.AudiomobSettings;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public interface IDeviceIdUtility {
    @Nullable
    String getDeviceId(@Nullable String str, @NotNull AudiomobSettings audiomobSettings, @Nullable ThirdPartyDeviceID thirdPartyDeviceID);
}
