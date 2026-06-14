package com.hyprmx.android.sdk.preferences;

import android.content.Context;
import android.content.SharedPreferences;
import com.hyprmx.android.sdk.annotation.RetainMethodSignature;
import java.util.HashMap;
import kotlin.coroutines.CoroutineContext;
import kotlin.g;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineName;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.s;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public final class e implements f, SharedPreferences.OnSharedPreferenceChangeListener, s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.hyprmx.android.sdk.core.js.a f32160a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ s f32161b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final kotlin.f f32162c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final HashMap f32163d;

    public e(Context appContext, com.hyprmx.android.sdk.core.js.a jsEngine, s scope) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(jsEngine, "jsEngine");
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.f32160a = jsEngine;
        this.f32161b = CoroutineScopeKt.plus(scope, new CoroutineName("PreferencesController"));
        this.f32162c = g.lazy(new d(appContext));
        this.f32163d = new HashMap();
        ((com.hyprmx.android.sdk.core.js.c) jsEngine).a("HYPRSharedDataController", this);
        BuildersKt__Builders_commonKt.launch$default(this, Dispatchers.getIO(), null, new c(this, null), 2, null);
    }

    public final SharedPreferences a() {
        Object value = this.f32162c.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-preferences>(...)");
        return (SharedPreferences) value;
    }

    @Override // kotlinx.coroutines.s
    public final CoroutineContext getCoroutineContext() {
        return this.f32161b.getCoroutineContext();
    }

    @RetainMethodSignature
    @NotNull
    public String getSharedValue(@NotNull String key) throws JSONException {
        Intrinsics.checkNotNullParameter(key, "key");
        JSONObject jSONObject = new JSONObject();
        Object obj = a().getAll().get(key);
        jSONObject.put("value", obj instanceof Boolean ? Boolean.valueOf(a().getBoolean(key, false)) : obj instanceof String ? a().getString(key, "") : obj instanceof Integer ? Integer.valueOf(a().getInt(key, 0)) : obj instanceof Float ? Float.valueOf(a().getFloat(key, 0.0f)) : obj instanceof Long ? Long.valueOf(a().getLong(key, 0L)) : null);
        String string = jSONObject.toString();
        Intrinsics.checkNotNullExpressionValue(string, "jsonObject.toString()");
        return string;
    }

    @RetainMethodSignature
    public void monitorSharedValue(@NotNull String listener, @NotNull String key) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(key, "key");
        this.f32163d.put(key, listener);
    }

    @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
    public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) throws JSONException {
        if (!this.f32163d.containsKey(str) || sharedPreferences == null) {
            return;
        }
        Object obj = sharedPreferences.getAll().get(str);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("key", str);
        jSONObject.put("value", obj);
        String string = jSONObject.toString();
        Intrinsics.checkNotNullExpressionValue(string, "jsonObject.toString()");
        ((com.hyprmx.android.sdk.core.js.c) this.f32160a).a(((String) this.f32163d.get(str)) + ".onValueChanged(" + string + ");");
    }
}
