package com.hyprmx.android.sdk.jsinterface;

import android.webkit.JavascriptInterface;
import com.hyprmx.android.sdk.webview.c;
import com.hyprmx.android.sdk.webview.h;
import com.vungle.ads.internal.presenter.MRAIDPresenter;
import kotlin.TuplesKt;
import kotlin.collections.o0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f31971a;

    public b(h onJSMessageHandler) {
        Intrinsics.checkNotNullParameter(onJSMessageHandler, "onJSMessageHandler");
        this.f31971a = onJSMessageHandler;
    }

    @JavascriptInterface
    public final void close() {
        this.f31971a.a("close", null);
    }

    @JavascriptInterface
    public final void createCalendarEvent(@NotNull String params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.f31971a.a("createCalendarEvent", params);
    }

    @JavascriptInterface
    public final void open(@NotNull String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        this.f31971a.a("open", url);
    }

    @JavascriptInterface
    public final void playVideo(@NotNull String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        this.f31971a.a("playVideo", url);
    }

    @JavascriptInterface
    public final void setOrientationProperties(boolean z10, @NotNull String forceOrientation) {
        Intrinsics.checkNotNullParameter(forceOrientation, "forceOrientation");
        this.f31971a.a(MRAIDPresenter.SET_ORIENTATION_PROPERTIES, new JSONObject(o0.mapOf(TuplesKt.to("allowOrientationChange", String.valueOf(z10)), TuplesKt.to("forceOrientationChange", forceOrientation))).toString());
    }

    @JavascriptInterface
    public final void storePicture(@NotNull String uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        this.f31971a.a("storePicture", uri);
    }

    @JavascriptInterface
    public final void useCustomClose(boolean z10) {
        this.f31971a.a("useCustomClose", String.valueOf(z10));
    }
}
