package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.webview;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class x implements w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final y f52645a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final u f52646b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final v f52647c;

    public x(@NotNull y localAssetLoader, @NotNull u contentEncoder, @NotNull v cssMarginHandler) {
        Intrinsics.checkNotNullParameter(localAssetLoader, "localAssetLoader");
        Intrinsics.checkNotNullParameter(contentEncoder, "contentEncoder");
        Intrinsics.checkNotNullParameter(cssMarginHandler, "cssMarginHandler");
        this.f52645a = localAssetLoader;
        this.f52646b = contentEncoder;
        this.f52647c = cssMarginHandler;
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.webview.w
    @NotNull
    public String a(@NotNull String html) {
        Intrinsics.checkNotNullParameter(html, "html");
        String strA = this.f52645a.a("mraid.js");
        return kotlin.text.j.trimIndent("\n            <script>" + this.f52645a.a("mraid-bridge.js") + "</script>\n            <iframe id=\"adFrame\"\n                style=\"width:100vw; height:100vh; border:none;\"\n                src=\"data:text/html;base64," + this.f52646b.a(kotlin.text.j.replace$default(this.f52647c.a(html), "<script src=\"mraid.js\"></script>", "<script>" + strA + "</script>", false, 4, (Object) null)) + "\"\n                sandbox=\"allow-scripts allow-same-origin\"\n            >\n            </iframe>\n        ");
    }

    public /* synthetic */ x(y yVar, u uVar, v vVar, int i10, kotlin.jvm.internal.l lVar) {
        this(yVar, uVar, (i10 & 4) != 0 ? new v() : vVar);
    }
}
