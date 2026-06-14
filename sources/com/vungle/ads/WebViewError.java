package com.vungle.ads;

import com.vungle.ads.internal.protos.Sdk;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class WebViewError extends VungleError {
    /* JADX WARN: Multi-variable type inference failed */
    public WebViewError() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public /* synthetic */ WebViewError(String str, int i10, kotlin.jvm.internal.l lVar) {
        this((i10 & 1) != 0 ? null : str);
    }

    public WebViewError(@Nullable String str) {
        super(Sdk.SDKError.Reason.WEBVIEW_ERROR, "WebViewError: " + str, null);
    }
}
