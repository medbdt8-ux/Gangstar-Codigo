package com.unity3d.ads.core.data.manager;

import jc.c;
import kotlin.m;
import kotlinx.coroutines.flow.e;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public interface OfferwallManager {
    @Nullable
    Object getVersion(@NotNull c<? super String> cVar);

    @Nullable
    Object isAdReady(@NotNull String str, @NotNull c<? super Boolean> cVar);

    @Nullable
    Object isConnected(@NotNull c<? super Boolean> cVar);

    @Nullable
    Object loadAd(@NotNull String str, @NotNull c<? super m> cVar);

    @NotNull
    e showAd(@NotNull String str);
}
