package com.audiomob.sdk.interfaces.utility;

import com.audiomob.sdk.data.requests.ThirdPartyDeviceID;
import jc.c;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public interface IAdvertisingIdUtility {
    @Nullable
    Object fetchAdvertisingId(@NotNull String str, @Nullable String str2, @Nullable Boolean bool, @NotNull c<? super ThirdPartyDeviceID> cVar);
}
