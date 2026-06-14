package com.audiomob.sdk.interfaces.managers;

import java.util.List;
import oc.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public interface ITrackingEventManager {
    @NotNull
    List<l> getOnTrackingEventFired();

    void setOnTrackingEventFired(@NotNull List<l> list);
}
