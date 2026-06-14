package com.hyprmx.android.sdk.webview;

import android.webkit.JsResult;
import android.webkit.PermissionRequest;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceResponse;
import com.hyprmx.android.sdk.utility.HyprMXLog;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.util.ArrayList;
import kotlin.TuplesKt;
import kotlin.collections.o0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class b0 implements c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.hyprmx.android.sdk.presentation.p f32303a;

    public b0(com.hyprmx.android.sdk.presentation.p eventPublisher) {
        Intrinsics.checkNotNullParameter(eventPublisher, "eventPublisher");
        this.f32303a = eventPublisher;
    }

    @Override // com.hyprmx.android.sdk.core.u0
    public final String a() {
        return this.f32303a.a();
    }

    @Override // com.hyprmx.android.sdk.core.u0
    public final void b(Object nativeObject) {
        Intrinsics.checkNotNullParameter(nativeObject, "nativeObject");
        this.f32303a.a(nativeObject);
    }

    @Override // com.hyprmx.android.sdk.webview.c0
    public final void d(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        this.f32303a.a("onPageStarted", o0.mapOf(TuplesKt.to("url", url)));
    }

    @Override // com.hyprmx.android.sdk.webview.c0
    public final void e() {
        this.f32303a.a("onLoadData", null);
    }

    @Override // com.hyprmx.android.sdk.webview.c0
    public final void f(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        this.f32303a.a("onPageFinished", o0.mapOf(TuplesKt.to("url", url)));
    }

    @Override // com.hyprmx.android.sdk.webview.c0
    public final String h() {
        Object objA = this.f32303a.a("getWebViewConfigurationString", null);
        Intrinsics.checkNotNull(objA, "null cannot be cast to non-null type kotlin.String");
        return (String) objA;
    }

    @Override // com.hyprmx.android.sdk.webview.c0
    public final boolean u() {
        Object objA = this.f32303a.a("shouldLoadAboutBlank", null);
        return Intrinsics.areEqual(objA instanceof Boolean ? (Boolean) objA : null, Boolean.TRUE);
    }

    @Override // com.hyprmx.android.sdk.webview.c0
    public final boolean x() {
        return Boolean.parseBoolean(String.valueOf(this.f32303a.a("onWebViewCrash", null)));
    }

    @Override // com.hyprmx.android.sdk.webview.c0
    public final void a(boolean z10, boolean z11, int i10, String str, String str2, String str3, ArrayList history) {
        Intrinsics.checkNotNullParameter(history, "history");
        this.f32303a.a("onHistoryChanged", o0.mapOf(TuplesKt.to("canNavigateBack", Boolean.valueOf(z10)), TuplesKt.to("canNavigateForward", Boolean.valueOf(z11)), TuplesKt.to("currentIndex", Integer.valueOf(i10)), TuplesKt.to("currentUrl", str), TuplesKt.to("currentHost", str2), TuplesKt.to("currentTitle", str3), TuplesKt.to("history", history.toArray(new String[0]))));
    }

    @Override // com.hyprmx.android.sdk.core.u0
    public final void b(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.f32303a.b(value);
    }

    @Override // com.hyprmx.android.sdk.webview.c0
    public final boolean f() {
        Object objA = this.f32303a.a("shouldTakeFocus", null);
        return Intrinsics.areEqual(objA instanceof Boolean ? (Boolean) objA : null, Boolean.TRUE);
    }

    @Override // com.hyprmx.android.sdk.webview.c0
    public final boolean a(boolean z10, String url, String message, JsResult jsResult) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(jsResult, "jsResult");
        Object objA = this.f32303a.a("javaScriptAlertAttempt", o0.mapOf(TuplesKt.to("url", url), TuplesKt.to("message", message), TuplesKt.to("showCancel", Boolean.valueOf(z10))));
        Intrinsics.checkNotNull(objA, "null cannot be cast to non-null type kotlin.Boolean");
        return ((Boolean) objA).booleanValue();
    }

    @Override // com.hyprmx.android.sdk.webview.c
    public final void a(String methodName, String str) {
        Intrinsics.checkNotNullParameter(methodName, "methodName");
        HyprMXLog.d("onJSMessage(" + methodName + ", " + str);
        this.f32303a.a("onJSMessage", o0.mapOf(TuplesKt.to("name", methodName), TuplesKt.to("body", str)));
    }

    @Override // com.hyprmx.android.sdk.webview.c0
    public final void a(PermissionRequest request, int i10) {
        Intrinsics.checkNotNullParameter(request, "request");
        this.f32303a.a("permissionRequest", o0.mapOf(TuplesKt.to("permissions", request.getResources()), TuplesKt.to("permissionId", Integer.valueOf(i10))));
    }

    @Override // com.hyprmx.android.sdk.webview.c0
    public final void a(String description, String errorCode, String url) {
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(errorCode, "errorCode");
        Intrinsics.checkNotNullParameter(url, "url");
        this.f32303a.a("onReceivedError", o0.mapOf(TuplesKt.to("errorMessage", description), TuplesKt.to(IronSourceConstants.EVENTS_ERROR_CODE, errorCode), TuplesKt.to("url", url)));
    }

    @Override // com.hyprmx.android.sdk.webview.c0
    public final boolean a(WebChromeClient.FileChooserParams fileChooserParams) {
        Intrinsics.checkNotNullParameter(fileChooserParams, "fileChooserParams");
        Object objA = this.f32303a.a("openFileChooser", o0.mapOf(TuplesKt.to("acceptTypes", fileChooserParams.getAcceptTypes())));
        Intrinsics.checkNotNull(objA, "null cannot be cast to non-null type kotlin.Boolean");
        return ((Boolean) objA).booleanValue();
    }

    @Override // com.hyprmx.android.sdk.webview.c0
    public final void a(float f10, float f11) {
        this.f32303a.a("webViewSizeChange", o0.mapOf(TuplesKt.to("height", Float.valueOf(f11)), TuplesKt.to("width", Float.valueOf(f10))));
    }

    @Override // com.hyprmx.android.sdk.webview.c0
    public final WebResourceResponse a(String url, String str, boolean z10) {
        Intrinsics.checkNotNullParameter(url, "url");
        this.f32303a.a("shouldInterceptRequest", o0.mapOf(TuplesKt.to("url", url), TuplesKt.to("isMainFrame", Boolean.valueOf(z10)), TuplesKt.to("scheme", str)));
        return null;
    }
}
