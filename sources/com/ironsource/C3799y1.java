package com.ironsource;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.y1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
public final class C3799y1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final Eb f39868a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f39869b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    private final C1 f39870c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    private final J1 f39871d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    private final C3765w1 f39872e;

    public C3799y1(@NotNull JSONObject applicationConfigurations) {
        Intrinsics.checkNotNullParameter(applicationConfigurations, "applicationConfigurations");
        JSONObject jSONObjectOptJSONObject = applicationConfigurations.optJSONObject(A1.f34180a);
        this.f39868a = new Eb(jSONObjectOptJSONObject == null ? new JSONObject() : jSONObjectOptJSONObject);
        this.f39869b = applicationConfigurations.optBoolean(A1.f34186g, false);
        JSONObject jSONObjectOptJSONObject2 = applicationConfigurations.optJSONObject(A1.f34187h);
        this.f39870c = new C1(jSONObjectOptJSONObject2 == null ? new JSONObject() : jSONObjectOptJSONObject2);
        JSONObject jSONObjectOptJSONObject3 = applicationConfigurations.optJSONObject("settings");
        this.f39871d = new J1(jSONObjectOptJSONObject3 == null ? new JSONObject() : jSONObjectOptJSONObject3);
        JSONObject jSONObjectOptJSONObject4 = applicationConfigurations.optJSONObject(A1.f34185f);
        this.f39872e = new C3765w1(jSONObjectOptJSONObject4 == null ? new JSONObject() : jSONObjectOptJSONObject4);
    }

    @NotNull
    public final C3765w1 a() {
        return this.f39872e;
    }

    @NotNull
    public final C1 b() {
        return this.f39870c;
    }

    @NotNull
    public final J1 c() {
        return this.f39871d;
    }

    public final boolean d() {
        return this.f39869b;
    }

    @NotNull
    public final Eb e() {
        return this.f39868a;
    }
}
