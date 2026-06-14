package com.ironsource;

import com.unity3d.mediation.LevelPlay;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public final class T3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final C3695s f35803a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final C3695s f35804b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    private final S2 f35805c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    private final Ob f35806d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    private final C3799y1 f35807e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    private final Map<LevelPlay.AdFormat, C3695s> f35808f;

    public T3(@NotNull JSONObject configurations) {
        Intrinsics.checkNotNullParameter(configurations, "configurations");
        C3695s c3695s = new C3695s(a(configurations, "rewarded"));
        this.f35803a = c3695s;
        C3695s c3695s2 = new C3695s(a(configurations, "interstitial"));
        this.f35804b = c3695s2;
        this.f35805c = new S2(a(configurations, "banner"));
        this.f35806d = new Ob(a(configurations, "nativeAd"));
        JSONObject jSONObjectOptJSONObject = configurations.optJSONObject("application");
        this.f35807e = new C3799y1(jSONObjectOptJSONObject == null ? new JSONObject() : jSONObjectOptJSONObject);
        this.f35808f = kotlin.collections.o0.mapOf(TuplesKt.to(LevelPlay.AdFormat.INTERSTITIAL, c3695s2), TuplesKt.to(LevelPlay.AdFormat.REWARDED, c3695s));
    }

    @NotNull
    public final Map<LevelPlay.AdFormat, C3695s> a() {
        return this.f35808f;
    }

    @NotNull
    public final C3799y1 b() {
        return this.f35807e;
    }

    @NotNull
    public final S2 c() {
        return this.f35805c;
    }

    @NotNull
    public final Ob d() {
        return this.f35806d;
    }

    private final JSONObject a(JSONObject jSONObject, String str) {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("adFormats");
        JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optJSONObject(str) : null;
        return jSONObjectOptJSONObject2 == null ? new JSONObject() : jSONObjectOptJSONObject2;
    }
}
