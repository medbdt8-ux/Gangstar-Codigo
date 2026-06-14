package com.ironsource;

import com.ironsource.C3411b4;
import com.ironsource.InterfaceC3637o8;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.p8, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
public final class C3654p8 implements InterfaceC3637o8, InterfaceC3637o8.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private JSONObject f38665a = new JSONObject();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private JSONObject f38666b = new JSONObject();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    private JSONObject f38667c = new JSONObject();

    private final Object e(String str) {
        if (this.f38667c.has(str)) {
            return this.f38667c.get(str);
        }
        if (this.f38666b.has(str)) {
            return this.f38666b.get(str);
        }
        if (this.f38665a.has(str)) {
            return this.f38665a.get(str);
        }
        return null;
    }

    @Override // com.ironsource.InterfaceC3637o8
    @Nullable
    public JSONObject a(@NotNull String configKey) {
        Intrinsics.checkNotNullParameter(configKey, "configKey");
        Object objE = e(configKey);
        if (objE instanceof JSONObject) {
            return (JSONObject) objE;
        }
        return null;
    }

    @Override // com.ironsource.InterfaceC3637o8
    @Nullable
    public Integer b(@NotNull String configKey) {
        Intrinsics.checkNotNullParameter(configKey, "configKey");
        Object objE = e(configKey);
        if (objE instanceof Integer) {
            return (Integer) objE;
        }
        return null;
    }

    @Override // com.ironsource.InterfaceC3637o8
    @Nullable
    public Boolean c(@NotNull String configKey) {
        Intrinsics.checkNotNullParameter(configKey, "configKey");
        Object objE = e(configKey);
        if (objE instanceof Boolean) {
            return (Boolean) objE;
        }
        return null;
    }

    @Override // com.ironsource.InterfaceC3637o8
    @Nullable
    public String d(@NotNull String configKey) {
        Intrinsics.checkNotNullParameter(configKey, "configKey");
        Object objE = e(configKey);
        if (objE instanceof String) {
            return (String) objE;
        }
        return null;
    }

    @Override // com.ironsource.InterfaceC3637o8.a
    public void a(@NotNull JSONObject controllerConfig) {
        Intrinsics.checkNotNullParameter(controllerConfig, "controllerConfig");
        this.f38665a = controllerConfig;
        JSONObject jSONObjectOptJSONObject = controllerConfig.optJSONObject(C3411b4.a.f36525b);
        if (jSONObjectOptJSONObject == null) {
            jSONObjectOptJSONObject = new JSONObject();
        }
        this.f38666b = jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2 = this.f38665a.optJSONObject(C3411b4.a.f36526c);
        if (jSONObjectOptJSONObject2 == null) {
            jSONObjectOptJSONObject2 = new JSONObject();
        }
        this.f38667c = jSONObjectOptJSONObject2;
    }
}
