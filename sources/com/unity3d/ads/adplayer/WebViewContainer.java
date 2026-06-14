package com.unity3d.ads.adplayer;

import kotlin.m;
import kotlinx.coroutines.flow.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public interface WebViewContainer {
    @Nullable
    Object addJavascriptInterface(@NotNull WebViewBridge webViewBridge, @NotNull String str, @NotNull jc.c<? super m> cVar);

    @Nullable
    Object destroy(@NotNull jc.c<? super m> cVar);

    @Nullable
    Object evaluateJavascript(@NotNull String str, @NotNull jc.c<? super m> cVar);

    @NotNull
    u getLastInputEvent();

    @Nullable
    Object loadUrl(@NotNull String str, @NotNull jc.c<? super m> cVar);
}
