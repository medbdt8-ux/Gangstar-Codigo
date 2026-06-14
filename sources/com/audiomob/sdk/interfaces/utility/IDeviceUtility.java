package com.audiomob.sdk.interfaces.utility;

import android.content.Context;
import com.audiomob.sdk.data.requests.Device;
import com.audiomob.sdk.data.requests.ThirdPartyDeviceID;
import jc.c;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public interface IDeviceUtility {
    @Nullable
    Object createDevice(@NotNull Context context, @Nullable ThirdPartyDeviceID thirdPartyDeviceID, @Nullable String str, float f10, @Nullable Boolean bool, @NotNull c<? super Device> cVar);
}
