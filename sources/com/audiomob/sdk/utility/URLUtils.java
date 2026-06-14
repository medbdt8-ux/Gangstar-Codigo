package com.audiomob.sdk.utility;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class URLUtils {

    @NotNull
    public static final URLUtils INSTANCE = new URLUtils();

    private URLUtils() {
    }

    public final void openURL(@NotNull Context context, @NotNull String urlString) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(urlString, "urlString");
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(urlString));
        intent.addFlags(268435456);
        context.startActivity(intent);
    }
}
