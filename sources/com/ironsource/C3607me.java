package com.ironsource;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.me, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
public final class C3607me {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final Ee f37767a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final C3709sd f37768b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    private final C3743ud f37769c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    private final T3 f37770d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    private final N5 f37771e;

    public C3607me(@NotNull Ee fullResponse) {
        Intrinsics.checkNotNullParameter(fullResponse, "fullResponse");
        this.f37767a = fullResponse;
        JSONObject jSONObjectOptJSONObject = fullResponse.j().optJSONObject(C3626ne.f38496a);
        this.f37768b = new C3709sd(jSONObjectOptJSONObject == null ? new JSONObject() : jSONObjectOptJSONObject);
        JSONObject jSONObjectOptJSONObject2 = fullResponse.j().optJSONObject(C3626ne.f38497b);
        this.f37769c = new C3743ud(jSONObjectOptJSONObject2 == null ? new JSONObject() : jSONObjectOptJSONObject2);
        JSONObject jSONObjectOptJSONObject3 = fullResponse.j().optJSONObject("configurations");
        this.f37770d = new T3(jSONObjectOptJSONObject3 == null ? new JSONObject() : jSONObjectOptJSONObject3);
        JSONObject jSONObjectOptJSONObject4 = fullResponse.j().optJSONObject(C3626ne.f38499d);
        this.f37771e = new N5(jSONObjectOptJSONObject4 == null ? new JSONObject() : jSONObjectOptJSONObject4);
    }

    @NotNull
    public final T3 a() {
        return this.f37770d;
    }

    @NotNull
    public final N5 b() {
        return this.f37771e;
    }

    @NotNull
    public final Ee c() {
        return this.f37767a;
    }

    @NotNull
    public final C3709sd d() {
        return this.f37768b;
    }

    @NotNull
    public final C3743ud e() {
        return this.f37769c;
    }
}
