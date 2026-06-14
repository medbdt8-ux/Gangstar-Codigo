package com.hyprmx.android.sdk.presentation;

import com.applovin.shadow.okhttp3.HttpUrl;
import com.koushikdutta.quack.JavaScriptObject;
import com.koushikdutta.quack.QuackContext;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public final class l implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.hyprmx.android.sdk.core.js.a f32208a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f32209b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f32210c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f32211d;

    public l(com.hyprmx.android.sdk.core.js.a jsEngine, String viewModelIdentifier, String str) {
        Intrinsics.checkNotNullParameter(jsEngine, "jsEngine");
        Intrinsics.checkNotNullParameter(viewModelIdentifier, "viewModelIdentifier");
        this.f32208a = jsEngine;
        this.f32209b = viewModelIdentifier;
        this.f32210c = str;
        this.f32211d = "";
    }

    @Override // com.hyprmx.android.sdk.presentation.s, com.hyprmx.android.sdk.core.u0
    public final String a() {
        return this.f32209b;
    }

    @Override // com.hyprmx.android.sdk.presentation.s
    public final void b(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.f32209b = str;
    }

    @Override // com.hyprmx.android.sdk.presentation.p
    public final Object c(String property) {
        Intrinsics.checkNotNullParameter(property, "property");
        return ((com.hyprmx.android.sdk.core.js.c) this.f32208a).b("ViewModelController.getViewModel('" + this.f32209b + "')." + property + ';');
    }

    @Override // com.hyprmx.android.sdk.presentation.p
    public final void destroy() {
        JavaScriptObject globalObject;
        com.hyprmx.android.sdk.core.js.a aVar = this.f32208a;
        String name = this.f32211d;
        com.hyprmx.android.sdk.core.js.c cVar = (com.hyprmx.android.sdk.core.js.c) aVar;
        cVar.getClass();
        Intrinsics.checkNotNullParameter(name, "name");
        QuackContext quackContext = cVar.f31704a;
        if (quackContext != null && (globalObject = quackContext.getGlobalObject()) != null) {
            globalObject.set(name, (Object) null);
        }
        if (this.f32210c != null) {
            ((com.hyprmx.android.sdk.core.js.c) this.f32208a).b(this.f32210c + "('" + this.f32209b + "');");
        }
    }

    @Override // com.hyprmx.android.sdk.presentation.p
    public final Object a(String eventName, Map map) {
        LinkedHashMap linkedHashMap;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        if (map != null) {
            linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry : map.entrySet()) {
                if (entry.getValue() != null) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
        } else {
            linkedHashMap = null;
        }
        String string = linkedHashMap != null ? new JSONArray().put(new JSONObject(linkedHashMap)).toString() : HttpUrl.PATH_SEGMENT_ENCODE_SET_URI;
        Intrinsics.checkNotNullExpressionValue(string, "if (filteredMap != null)…} else {\n      \"[]\"\n    }");
        return ((com.hyprmx.android.sdk.core.js.c) this.f32208a).b("ViewModelController.publishEvent('" + this.f32209b + "', '" + eventName + "', " + string + ");");
    }

    @Override // com.hyprmx.android.sdk.presentation.p
    public final void a(kotlinx.coroutines.s nativeObject) {
        Intrinsics.checkNotNullParameter(nativeObject, "nativeObject");
        String str = "HyprMXNative" + nativeObject.hashCode();
        this.f32211d = str;
        ((com.hyprmx.android.sdk.core.js.c) this.f32208a).a(str, nativeObject);
        ((com.hyprmx.android.sdk.core.js.c) this.f32208a).b("ViewModelController.getViewModel('" + this.f32209b + "').setPresenter(" + this.f32211d + ");");
    }

    @Override // com.hyprmx.android.sdk.presentation.p
    public final void a(Object nativeObject) {
        Intrinsics.checkNotNullParameter(nativeObject, "nativeObject");
        String str = "HyprMXNative" + nativeObject.hashCode();
        this.f32211d = str;
        ((com.hyprmx.android.sdk.core.js.c) this.f32208a).a(str, nativeObject);
        ((com.hyprmx.android.sdk.core.js.c) this.f32208a).b("ViewModelController.getViewModel('" + this.f32209b + "').setWebViewPresenter(" + this.f32211d + ");");
    }
}
