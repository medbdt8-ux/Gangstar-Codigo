package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer;

import androidx.compose.runtime.Composable;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import kotlin.jvm.internal.Intrinsics;
import oc.b;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class q implements o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f52697a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final oc.w f52698b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f52699c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final oc.p f52700d;

    public static final class a implements oc.p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f52701a = new a();

        @Composable
        public final b a(Composer composer, int i10) {
            composer.startReplaceableGroup(1952438088);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1952438088, i10, -1, "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.AdWebViewOptions.<init>.<anonymous> (AdRenderingOptions.kt:25)");
            }
            b bVarA = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.q.a(null, null, 0L, 0L, 0L, null, null, null, composer, 0, 255);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            composer.endReplaceableGroup();
            return bVarA;
        }

        @Override // oc.p
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return a((Composer) obj, ((Number) obj2).intValue());
        }
    }

    public q() {
        this(0, null, 0, null, 15, null);
    }

    @NotNull
    public final oc.w a() {
        return this.f52698b;
    }

    public final int b() {
        return this.f52697a;
    }

    @NotNull
    public final oc.p c() {
        return this.f52700d;
    }

    public final int d() {
        return this.f52699c;
    }

    public q(int i10, @NotNull oc.w adWebViewRenderer, int i11, @NotNull oc.p decClose) {
        Intrinsics.checkNotNullParameter(adWebViewRenderer, "adWebViewRenderer");
        Intrinsics.checkNotNullParameter(decClose, "decClose");
        this.f52697a = i10;
        this.f52698b = adWebViewRenderer;
        this.f52699c = i11;
        this.f52700d = decClose;
    }

    public /* synthetic */ q(int i10, oc.w wVar, int i11, oc.p pVar, int i12, kotlin.jvm.internal.l lVar) {
        this((i12 & 1) != 0 ? 5 : i10, (i12 & 2) != 0 ? com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.webview.b.a(0L, null, 3, null) : wVar, (i12 & 4) != 0 ? 5 : i11, (i12 & 8) != 0 ? a.f52701a : pVar);
    }
}
