package com.audiomob.sdk.managers;

import java.util.List;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public interface CacheManagerProtocol {
    @NotNull
    List<oc.l> getOnCachedAdDownloaded();

    void setOnCachedAdDownloaded(@NotNull List<oc.l> list);
}
