package com.tapjoy;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public interface TJPlacementRequestListener {
    void onCachingCompleted();

    void onContentReady();

    void onContentRequestFailure(@NotNull TJError tJError);

    void onContentRequestSuccess(@NotNull TJPlacementData tJPlacementData);

    void onPlacementRequestSuccess();
}
