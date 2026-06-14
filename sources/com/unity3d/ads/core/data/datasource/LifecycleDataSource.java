package com.unity3d.ads.core.data.datasource;

import kotlinx.coroutines.flow.u;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public interface LifecycleDataSource {
    boolean appIsForeground();

    @NotNull
    u getAppActive();
}
