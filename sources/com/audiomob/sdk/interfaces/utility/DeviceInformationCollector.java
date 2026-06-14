package com.audiomob.sdk.interfaces.utility;

import com.audiomob.sdk.data.requests.Bandwidth;
import com.audiomob.sdk.data.requests.Orientation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public interface DeviceInformationCollector {
    @Nullable
    String getCarrierName();

    @Nullable
    String getDeviceModel();

    @NotNull
    Orientation getDeviceOrientation();

    @Nullable
    Bandwidth getNetworkType();
}
