package com.hyprmx.android.sdk.webview;

import android.content.Context;
import android.webkit.JsResult;
import android.webkit.PermissionRequest;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import com.hyprmx.android.sdk.utility.HyprMXLog;
import com.hyprmx.android.sdk.utility.d1;
import com.hyprmx.android.sdk.utility.q0;
import com.hyprmx.android.sdk.utility.r0;
import com.tapjoy.TJAdUnitConstants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public final class w implements h, d1, com.hyprmx.android.sdk.mvp.c, kotlinx.coroutines.s, a0, c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public i f32333a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final kotlinx.coroutines.s f32334b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final d1 f32335c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final c0 f32336d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.hyprmx.android.sdk.mvp.c f32337e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final LinkedHashMap f32338f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f32339g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ValueCallback f32340h;

    public w(i iVar, String viewModelIdentifier, com.hyprmx.android.sdk.core.js.a jsEngine, kotlinx.coroutines.s scope, com.hyprmx.android.sdk.presentation.p eventPublisher, d1 urlFilter, com.hyprmx.android.sdk.mvp.c lifecycleHandler, c0 sharedInterface) {
        Intrinsics.checkNotNullParameter(viewModelIdentifier, "viewModelIdentifier");
        Intrinsics.checkNotNullParameter(jsEngine, "jsEngine");
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(eventPublisher, "eventPublisher");
        Intrinsics.checkNotNullParameter(urlFilter, "urlFilter");
        Intrinsics.checkNotNullParameter(lifecycleHandler, "lifecycleHandler");
        Intrinsics.checkNotNullParameter(sharedInterface, "sharedInterface");
        this.f32333a = iVar;
        this.f32334b = scope;
        this.f32335c = urlFilter;
        this.f32336d = sharedInterface;
        this.f32337e = lifecycleHandler;
        b(this);
        updateWebViewConfiguration(h());
        this.f32338f = new LinkedHashMap();
    }

    @Override // com.hyprmx.android.sdk.presentation.s, com.hyprmx.android.sdk.core.u0
    public final String a() {
        return this.f32336d.a();
    }

    @Override // com.hyprmx.android.sdk.webview.a0
    public final void addJavascriptInterface() {
        BuildersKt__Builders_commonKt.launch$default(this, null, null, new k(this, null), 3, null);
    }

    @Override // com.hyprmx.android.sdk.core.u0
    public final void b(Object nativeObject) {
        Intrinsics.checkNotNullParameter(nativeObject, "nativeObject");
        this.f32336d.b(nativeObject);
    }

    @Override // com.hyprmx.android.sdk.webview.c0
    public final void d(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        this.f32336d.d(url);
    }

    @Override // com.hyprmx.android.sdk.mvp.c
    public final void e(String event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.f32337e.e(event);
    }

    @Override // com.hyprmx.android.sdk.webview.c0
    public final void f(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        this.f32336d.f(url);
    }

    @Override // kotlinx.coroutines.s
    public final CoroutineContext getCoroutineContext() {
        return this.f32334b.getCoroutineContext();
    }

    @Override // com.hyprmx.android.sdk.webview.c0
    public final String h() {
        return this.f32336d.h();
    }

    @Override // com.hyprmx.android.sdk.webview.a0
    public final void imageCaptured(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        BuildersKt__Builders_commonKt.launch$default(this, null, null, new l(this, url, null), 3, null);
    }

    @Override // com.hyprmx.android.sdk.webview.a0
    public final void navigateBack() {
        BuildersKt__Builders_commonKt.launch$default(this, null, null, new m(this, null), 3, null);
    }

    @Override // com.hyprmx.android.sdk.webview.a0
    public final void navigateForward() {
        BuildersKt__Builders_commonKt.launch$default(this, null, null, new n(this, null), 3, null);
    }

    @Override // android.webkit.DownloadListener
    public final void onDownloadStart(String url, String userAgent, String contentDisposition, String mimeType, long j10) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(userAgent, "userAgent");
        Intrinsics.checkNotNullParameter(contentDisposition, "contentDisposition");
        Intrinsics.checkNotNullParameter(mimeType, "mimetype");
        HyprMXLog.d("onDownloadStart " + url + " with type " + mimeType);
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(mimeType, "mimeType");
        r0 r0VarB = this.f32335c.b(url, mimeType);
        if (r0VarB instanceof q0) {
            String str = ((q0) r0VarB).f32274b;
            i iVar = this.f32333a;
            if (iVar != null) {
                ((d) iVar).b(str, null);
            }
        }
    }

    @Override // com.hyprmx.android.sdk.webview.a0
    public final void pauseJSExecution() {
        BuildersKt__Builders_commonKt.launch$default(this, null, null, new o(this, null), 3, null);
    }

    @Override // com.hyprmx.android.sdk.webview.a0
    public final void permissionResponse(String data) throws JSONException {
        StringBuilder sb2;
        Intrinsics.checkNotNullParameter(data, "data");
        JSONObject jSONObject = new JSONObject(data);
        int i10 = jSONObject.getInt("permissionId");
        JSONArray jSONArray = jSONObject.getJSONArray("permissions");
        HashMap map = new HashMap();
        int length = jSONArray.length();
        for (int i11 = 0; i11 < length; i11++) {
            JSONObject jSONObject2 = jSONArray.getJSONObject(i11);
            String string = jSONObject2.getString(TJAdUnitConstants.String.PERMISSION);
            Intrinsics.checkNotNullExpressionValue(string, "entry.getString(WebViewE…_RESPONSE_ARG_PERMISSION)");
            map.put(string, Boolean.valueOf(jSONObject2.getBoolean("granted")));
        }
        PermissionRequest permissionRequest = (PermissionRequest) this.f32338f.remove(Integer.valueOf(i10));
        try {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry : map.entrySet()) {
                if (((Boolean) entry.getValue()).booleanValue()) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            ArrayList arrayList = new ArrayList(linkedHashMap.size());
            Iterator it = linkedHashMap.entrySet().iterator();
            while (it.hasNext()) {
                arrayList.add((String) ((Map.Entry) it.next()).getKey());
            }
            if (arrayList.isEmpty()) {
                if (permissionRequest != null) {
                    permissionRequest.deny();
                }
            } else if (permissionRequest != null) {
                permissionRequest.grant((String[]) arrayList.toArray(new String[0]));
            }
        } catch (Error e10) {
            e = e10;
            sb2 = new StringBuilder("Error while adjusting permissions: ");
            sb2.append(e.getLocalizedMessage());
            HyprMXLog.e(sb2.toString());
        } catch (Exception e11) {
            e = e11;
            sb2 = new StringBuilder("Exception while adjusting permissions: ");
            sb2.append(e.getLocalizedMessage());
            HyprMXLog.e(sb2.toString());
        }
    }

    @Override // com.hyprmx.android.sdk.webview.a0
    public final void postUrl(String url, String postParams) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(postParams, "postParams");
        BuildersKt__Builders_commonKt.launch$default(this, null, null, new p(this, url, postParams, null), 3, null);
    }

    @Override // com.hyprmx.android.sdk.webview.a0
    public final void removeJavascriptInterface() {
        BuildersKt__Builders_commonKt.launch$default(this, null, null, new q(this, null), 3, null);
    }

    @Override // com.hyprmx.android.sdk.webview.a0
    public final void resumeJSExecution() {
        BuildersKt__Builders_commonKt.launch$default(this, null, null, new r(this, null), 3, null);
    }

    @Override // com.hyprmx.android.sdk.webview.a0
    public final void runScript(String script) {
        Intrinsics.checkNotNullParameter(script, "script");
        BuildersKt__Builders_commonKt.launch$default(this, null, null, new s(this, script, null), 3, null);
    }

    @Override // com.hyprmx.android.sdk.webview.a0
    public final void setAdHtml(String data) {
        Intrinsics.checkNotNullParameter(data, "data");
        BuildersKt__Builders_commonKt.launch$default(this, null, null, new t(this, data, null), 3, null);
    }

    @Override // com.hyprmx.android.sdk.webview.a0
    public final void setCatalogFramePost(String data) {
        Intrinsics.checkNotNullParameter(data, "data");
        BuildersKt__Builders_commonKt.launch$default(this, null, null, new u(this, data, null), 3, null);
    }

    @Override // com.hyprmx.android.sdk.webview.a0
    public final void setUrl(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        BuildersKt__Builders_commonKt.launch$default(this, null, null, new v(this, url, null), 3, null);
    }

    @Override // com.hyprmx.android.sdk.webview.c0
    public final boolean u() {
        return this.f32336d.u();
    }

    @Override // com.hyprmx.android.sdk.webview.a0
    public final void updateWebViewConfiguration(String data) {
        x xVar;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(data, "data");
        try {
            JSONObject jSONObject = new JSONObject(data);
            boolean z10 = jSONObject.getBoolean("isWebViewScrollable");
            boolean z11 = jSONObject.getBoolean("isWebViewScrollBounceEnabled");
            boolean z12 = jSONObject.getBoolean("allowsPinchGesture");
            boolean z13 = jSONObject.getBoolean("allowsLinkPreview");
            boolean z14 = jSONObject.getBoolean("javaScriptEnabled");
            boolean z15 = jSONObject.getBoolean("domStorageEnabled");
            boolean z16 = jSONObject.getBoolean("loadWithOverviewMode");
            boolean z17 = jSONObject.getBoolean("useWideViewPort");
            boolean z18 = jSONObject.getBoolean("displayZoomControls");
            boolean z19 = jSONObject.getBoolean("builtInZoomControls");
            boolean z20 = jSONObject.getBoolean("supportsMultipleWindows");
            String str = jSONObject.getString("alpha") + jSONObject.getString("backgroundColor");
            String customUserAgent = jSONObject.getString("customUserAgent");
            boolean z21 = jSONObject.getBoolean("playbackRequiresUserAction");
            Intrinsics.checkNotNullExpressionValue(customUserAgent, "customUserAgent");
            xVar = new x(z10, z11, z12, z13, z14, z15, z16, z17, z18, z19, z20, str, customUserAgent, z21);
        } catch (Exception e10) {
            HyprMXLog.e("Exception parsing config " + e10.getLocalizedMessage());
            xVar = null;
        }
        if (xVar == null) {
            HyprMXLog.d("Error parsing webview configuration update event");
            return;
        }
        i iVar = this.f32333a;
        if (iVar != null) {
            boolean z22 = xVar.f32341a;
            boolean z23 = xVar.f32342b;
            boolean z24 = xVar.f32343c;
            boolean z25 = xVar.f32344d;
            boolean z26 = xVar.f32345e;
            boolean z27 = xVar.f32346f;
            boolean z28 = xVar.f32347g;
            boolean z29 = xVar.f32349i;
            boolean z30 = xVar.f32350j;
            boolean z31 = xVar.f32351k;
            boolean z32 = xVar.f32348h;
            String backgroundColor = xVar.f32352l;
            String str2 = xVar.f32353m;
            boolean z33 = xVar.f32354n;
            d dVar = (d) iVar;
            Intrinsics.checkNotNullParameter(backgroundColor, "backgroundColor");
            dVar.f32309f = new y(z22, z23, z24, z25, z26, z27, z28, z32, z29, z30, z31, backgroundColor, str2, z33);
            dVar.e();
        }
    }

    @Override // com.hyprmx.android.sdk.webview.c0
    public final boolean x() {
        HyprMXLog.e("onRenderProcessGone - The webview has reported a crash");
        boolean zX = this.f32336d.x();
        i iVar = this.f32333a;
        if (iVar != null) {
            d dVar = (d) iVar;
            HyprMXLog.d("Removing webview {" + dVar.f32304a.hashCode());
            dVar.removeAllViews();
            if (zX) {
                Context context = dVar.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "context");
                dVar.f32304a = j.a(context);
                dVar.e();
                w wVar = dVar.f32305b;
                if (wVar != null) {
                    dVar.f32304a.setWebViewClient(new g(wVar));
                    dVar.f32304a.setWebChromeClient(new f(wVar, 0));
                    dVar.f32304a.setDownloadListener(wVar);
                }
                dVar.a(dVar.f32304a);
            }
        }
        return zX;
    }

    @Override // com.hyprmx.android.sdk.webview.c0
    public final void a(boolean z10, boolean z11, int i10, String str, String str2, String str3, ArrayList history) {
        Intrinsics.checkNotNullParameter(history, "history");
        this.f32336d.a(z10, z11, i10, str, str2, str3, history);
    }

    @Override // com.hyprmx.android.sdk.presentation.s
    public final void b(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.f32336d.b(str);
    }

    @Override // com.hyprmx.android.sdk.webview.c0
    public final void e() {
        this.f32336d.e();
    }

    @Override // com.hyprmx.android.sdk.webview.c0
    public final boolean f() {
        return this.f32336d.f();
    }

    @Override // com.hyprmx.android.sdk.webview.c0
    public final boolean a(boolean z10, String url, String message, JsResult jsResult) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(jsResult, "jsResult");
        if (this.f32336d.a(z10, url, message, jsResult)) {
            i iVar = this.f32333a;
            if (iVar == null) {
                return true;
            }
            ((d) iVar).a(z10, message, jsResult);
            return true;
        }
        if (z10) {
            jsResult.cancel();
            return true;
        }
        jsResult.confirm();
        return true;
    }

    @Override // com.hyprmx.android.sdk.utility.d1
    public final r0 b(String url, String mimeType) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(mimeType, "mimeType");
        return this.f32335c.b(url, mimeType);
    }

    @Override // com.hyprmx.android.sdk.webview.c
    public final void a(String methodName, String str) {
        Intrinsics.checkNotNullParameter(methodName, "methodName");
        this.f32336d.a(methodName, str);
    }

    @Override // com.hyprmx.android.sdk.webview.c0
    public final void a(PermissionRequest request, int i10) {
        Intrinsics.checkNotNullParameter(request, "request");
        this.f32336d.a(request, i10);
    }

    @Override // com.hyprmx.android.sdk.webview.c0
    public final void a(String description, String errorCode, String url) {
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(errorCode, "errorCode");
        Intrinsics.checkNotNullParameter(url, "url");
        this.f32336d.a(description, errorCode, url);
    }

    @Override // com.hyprmx.android.sdk.webview.c0
    public final boolean a(WebChromeClient.FileChooserParams fileChooserParams) {
        Intrinsics.checkNotNullParameter(fileChooserParams, "fileChooserParams");
        return this.f32336d.a(fileChooserParams);
    }

    public final boolean a(WebView webView, ValueCallback filePathCallback, WebChromeClient.FileChooserParams fileChooserParams) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(filePathCallback, "filePathCallback");
        Intrinsics.checkNotNullParameter(fileChooserParams, "fileChooserParams");
        HyprMXLog.d("onShowFileChooser");
        ValueCallback valueCallback = this.f32340h;
        if (valueCallback != null) {
            valueCallback.onReceiveValue(null);
        }
        this.f32340h = filePathCallback;
        Intrinsics.checkNotNullParameter(fileChooserParams, "fileChooserParams");
        return this.f32336d.a(fileChooserParams);
    }

    @Override // com.hyprmx.android.sdk.webview.c0
    public final void a(float f10, float f11) {
        this.f32336d.a(f10, f11);
    }

    @Override // com.hyprmx.android.sdk.webview.c0
    public final WebResourceResponse a(String url, String str, boolean z10) {
        Intrinsics.checkNotNullParameter(url, "url");
        return this.f32336d.a(url, str, z10);
    }

    @Override // com.hyprmx.android.sdk.utility.d1
    public final r0 a(boolean z10, String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        return this.f32335c.a(z10, url);
    }

    @Override // com.hyprmx.android.sdk.utility.d1
    public final String a(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        return this.f32335c.a(url);
    }
}
