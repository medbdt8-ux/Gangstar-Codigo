package com.audiomob.sdk.services;

import android.content.Context;
import android.webkit.WebSettings;
import com.audiomob.sdk.interfaces.utility.IAMDebug;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class WebUserAgentProvider {

    @NotNull
    public static final Companion Companion = new Companion(null);

    @Nullable
    private static String cachedUserAgent;

    public static final class Companion {
        public /* synthetic */ Companion(l lVar) {
            this();
        }

        @NotNull
        public final String getWebUserAgent(@NotNull Context context, @NotNull IAMDebug amDebug) {
            String defaultUserAgent;
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(amDebug, "amDebug");
            if (WebUserAgentProvider.cachedUserAgent == null) {
                try {
                    defaultUserAgent = WebSettings.getDefaultUserAgent(context);
                } catch (Exception e10) {
                    amDebug.log("Failed to get default user agent: " + e10.getMessage());
                    defaultUserAgent = "";
                }
                WebUserAgentProvider.cachedUserAgent = defaultUserAgent;
            }
            String str = WebUserAgentProvider.cachedUserAgent;
            return str == null ? "" : str;
        }

        private Companion() {
        }
    }
}
