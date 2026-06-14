package com.audiomob.sdk.interfaces.managers;

import android.content.Context;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public interface ILocationManager {
    void getGeoLocations(@NotNull Context context);

    boolean getSendGeoLocation();

    void setSendGeoLocation(boolean z10);
}
