package com.ironsource;

import com.ironsource.mediationsdk.model.NetworkSettings;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import com.unity3d.mediation.LevelPlay;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.vc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
public final class C3759vc {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final String f39676a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final String f39677b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    private final String f39678c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    private final String f39679d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    private final String f39680e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    private final JSONObject f39681f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    private final Map<String, JSONObject> f39682g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    private final String f39683h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    private final String f39684i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final boolean f39685j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    private C3759vc f39686k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @NotNull
    private final kotlin.f f39687l;

    /* JADX INFO: renamed from: com.ironsource.vc$a */
    static final class a extends Lambda implements oc.a {
        a() {
            super(0);
        }

        @Override // oc.a
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final NetworkSettings invoke() {
            String strJ = C3759vc.this.j();
            String strL = C3759vc.this.l();
            String strH = C3759vc.this.h();
            String strK = C3759vc.this.k();
            JSONObject jSONObjectC = C3759vc.this.c();
            C3759vc c3759vc = C3759vc.this.f39686k;
            JSONObject jSONObjectB = IronSourceUtils.b(jSONObjectC, c3759vc != null ? c3759vc.c() : null);
            JSONObject jSONObjectM = C3759vc.this.m();
            C3759vc c3759vc2 = C3759vc.this.f39686k;
            JSONObject jSONObjectB2 = IronSourceUtils.b(jSONObjectM, c3759vc2 != null ? c3759vc2.m() : null);
            JSONObject jSONObjectE = C3759vc.this.e();
            C3759vc c3759vc3 = C3759vc.this.f39686k;
            JSONObject jSONObjectB3 = IronSourceUtils.b(jSONObjectE, c3759vc3 != null ? c3759vc3.e() : null);
            JSONObject jSONObjectD = C3759vc.this.d();
            C3759vc c3759vc4 = C3759vc.this.f39686k;
            JSONObject jSONObjectB4 = IronSourceUtils.b(jSONObjectD, c3759vc4 != null ? c3759vc4.d() : null);
            JSONObject jSONObjectG = C3759vc.this.g();
            C3759vc c3759vc5 = C3759vc.this.f39686k;
            NetworkSettings networkSettings = new NetworkSettings(strJ, strL, strH, strK, jSONObjectB, jSONObjectB2, jSONObjectB3, jSONObjectB4, IronSourceUtils.b(jSONObjectG, c3759vc5 != null ? c3759vc5.g() : null));
            networkSettings.setIsMultipleInstances(C3759vc.this.o());
            networkSettings.setSubProviderId(C3759vc.this.n());
            networkSettings.setAdSourceNameForEvents(C3759vc.this.b());
            return networkSettings;
        }
    }

    public C3759vc(@NotNull String providerName, @NotNull JSONObject networkSettings) {
        Intrinsics.checkNotNullParameter(providerName, "providerName");
        Intrinsics.checkNotNullParameter(networkSettings, "networkSettings");
        this.f39676a = providerName;
        this.f39677b = providerName;
        String strOptString = networkSettings.optString(C3776wc.f39759d, providerName);
        Intrinsics.checkNotNullExpressionValue(strOptString, "networkSettings.optStrin…,\n          providerName)");
        this.f39678c = strOptString;
        String strOptString2 = networkSettings.optString(C3776wc.f39760e, strOptString);
        Intrinsics.checkNotNullExpressionValue(strOptString2, "networkSettings.optStrin…roviderTypeForReflection)");
        this.f39679d = strOptString2;
        Object objOpt = networkSettings.opt(C3776wc.f39761f);
        this.f39680e = objOpt instanceof String ? (String) objOpt : null;
        this.f39681f = networkSettings.optJSONObject("application");
        LevelPlay.AdFormat[] adFormatArrValues = LevelPlay.AdFormat.values();
        ArrayList arrayList = new ArrayList(adFormatArrValues.length);
        for (LevelPlay.AdFormat adFormat : adFormatArrValues) {
            arrayList.add(C3627nf.a(adFormat));
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(kotlin.ranges.m.coerceAtLeast(kotlin.collections.o0.mapCapacity(kotlin.collections.b0.collectionSizeOrDefault(arrayList, 10)), 16));
        for (Object obj : arrayList) {
            String str = (String) obj;
            JSONObject jSONObjectOptJSONObject = networkSettings.optJSONObject("adFormats");
            JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optJSONObject(str) : null;
            if (jSONObjectOptJSONObject2 == null) {
                jSONObjectOptJSONObject2 = new JSONObject();
            }
            linkedHashMap.put(obj, jSONObjectOptJSONObject2);
        }
        this.f39682g = linkedHashMap;
        String strOptString3 = networkSettings.optString("spId", "0");
        Intrinsics.checkNotNullExpressionValue(strOptString3, "networkSettings.optStrin…B_PROVIDER_ID_FIELD, \"0\")");
        this.f39683h = strOptString3;
        String strOptString4 = networkSettings.optString(C3776wc.f39756a);
        Intrinsics.checkNotNullExpressionValue(strOptString4, "networkSettings.optString(AD_SOURCE_NAME_FIELD)");
        this.f39684i = strOptString4;
        this.f39685j = networkSettings.optBoolean(C3776wc.f39758c, false);
        this.f39687l = kotlin.g.lazy(new a());
    }

    @NotNull
    public final String b() {
        return this.f39684i;
    }

    @Nullable
    public final JSONObject c() {
        return this.f39681f;
    }

    @NotNull
    public final JSONObject d() {
        JSONObject jSONObjectB = IronSourceUtils.b(this.f39682g.get("banner"), this.f39681f);
        Intrinsics.checkNotNullExpressionValue(jSONObjectB, "mergeJsons(\n            …EY], applicationSettings)");
        return jSONObjectB;
    }

    @NotNull
    public final JSONObject e() {
        JSONObject jSONObjectB = IronSourceUtils.b(this.f39682g.get("interstitial"), this.f39681f);
        Intrinsics.checkNotNullExpressionValue(jSONObjectB, "mergeJsons(\n            …EY], applicationSettings)");
        return jSONObjectB;
    }

    @NotNull
    public final NetworkSettings f() {
        return (NetworkSettings) this.f39687l.getValue();
    }

    @NotNull
    public final JSONObject g() {
        JSONObject jSONObjectB = IronSourceUtils.b(this.f39682g.get("nativeAd"), this.f39681f);
        Intrinsics.checkNotNullExpressionValue(jSONObjectB, "mergeJsons(\n            …EY], applicationSettings)");
        return jSONObjectB;
    }

    @NotNull
    public final String h() {
        return this.f39679d;
    }

    @NotNull
    public final String i() {
        return this.f39677b;
    }

    @NotNull
    public final String j() {
        return this.f39676a;
    }

    @Nullable
    public final String k() {
        return this.f39680e;
    }

    @NotNull
    public final String l() {
        return this.f39678c;
    }

    @NotNull
    public final JSONObject m() {
        JSONObject jSONObjectB = IronSourceUtils.b(this.f39682g.get("rewarded"), this.f39681f);
        Intrinsics.checkNotNullExpressionValue(jSONObjectB, "mergeJsons(\n            …     applicationSettings)");
        return jSONObjectB;
    }

    @NotNull
    public final String n() {
        return this.f39683h;
    }

    public final boolean o() {
        return this.f39685j;
    }

    @NotNull
    public final Map<String, JSONObject> a() {
        return this.f39682g;
    }

    public final void b(@Nullable C3759vc c3759vc) {
        this.f39686k = c3759vc;
    }
}
