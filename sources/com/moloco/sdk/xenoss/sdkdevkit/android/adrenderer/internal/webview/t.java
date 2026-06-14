package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.webview;

import android.util.Base64;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class t implements u {
    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.webview.u
    @NotNull
    public String a(@NotNull String content) {
        Intrinsics.checkNotNullParameter(content, "content");
        byte[] bytes = kotlin.text.j.trimIndent(content).getBytes(kotlin.text.c.f78271b);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        String strEncodeToString = Base64.encodeToString(bytes, 1);
        Intrinsics.checkNotNullExpressionValue(strEncodeToString, "encodeToString(...)");
        return strEncodeToString;
    }
}
