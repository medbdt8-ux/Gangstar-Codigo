package com.vungle.ads;

import com.vungle.ads.internal.protos.Sdk;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class WebViewRenderProcessUnresponsive extends VungleError {
    /* JADX WARN: Multi-variable type inference failed */
    public WebViewRenderProcessUnresponsive() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public /* synthetic */ WebViewRenderProcessUnresponsive(String str, int i10, kotlin.jvm.internal.l lVar) {
        this((i10 & 1) != 0 ? null : str);
    }

    public WebViewRenderProcessUnresponsive(@Nullable String str) {
        super(Sdk.SDKError.Reason.WEBVIEW_ERROR, "WebRenderProcessUnresponsive: " + str, null);
    }
}
