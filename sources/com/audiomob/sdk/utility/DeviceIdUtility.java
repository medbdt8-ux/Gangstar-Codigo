package com.audiomob.sdk.utility;

import com.audiomob.sdk.data.requests.ThirdPartyDeviceID;
import com.audiomob.sdk.interfaces.utility.IAMDebug;
import com.audiomob.sdk.interfaces.utility.IDeviceIdUtility;
import com.audiomob.sdk.managers.AudiomobSettings;
import com.unity3d.ads.core.data.datasource.AndroidStaticDeviceInfoDataSource;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class DeviceIdUtility implements IDeviceIdUtility {

    @NotNull
    private final IAMDebug amDebug;

    @NotNull
    private String encryptionSha1Key;

    @NotNull
    private String sdkName;

    public DeviceIdUtility(@NotNull IAMDebug amDebug) {
        Intrinsics.checkNotNullParameter(amDebug, "amDebug");
        this.amDebug = amDebug;
        this.sdkName = "Audiomob";
        this.encryptionSha1Key = AndroidStaticDeviceInfoDataSource.ALGORITHM_SHA1;
    }

    @Override // com.audiomob.sdk.interfaces.utility.IDeviceIdUtility
    @Nullable
    public String getDeviceId(@Nullable String str, @NotNull AudiomobSettings audiomobSettings, @Nullable ThirdPartyDeviceID thirdPartyDeviceID) {
        Intrinsics.checkNotNullParameter(audiomobSettings, "audiomobSettings");
        if (audiomobSettings.getOnlySendContextualSignals()) {
            return null;
        }
        if (audiomobSettings.getDoNotSendAnyDeviceIdsForNonConsentedUsers() && audiomobSettings.getSendAdvertisingId() && thirdPartyDeviceID == null) {
            return null;
        }
        String str2 = str + this.sdkName;
        try {
            return ApplicationUtility.Companion.hashString(this.encryptionSha1Key, str + this.sdkName, this.amDebug);
        } catch (Exception e10) {
            this.amDebug.log("Failed to encrypt the device id: " + e10.getMessage());
            return str2;
        }
    }
}
