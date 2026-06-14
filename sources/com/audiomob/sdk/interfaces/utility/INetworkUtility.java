package com.audiomob.sdk.interfaces.utility;

import android.telephony.TelephonyManager;
import com.audiomob.sdk.data.requests.Bandwidth;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public interface INetworkUtility {
    @Nullable
    Bandwidth getNetworkTypeName(@NotNull TelephonyManager telephonyManager);
}
