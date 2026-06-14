package com.ironsource;

import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public final class S2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final b f35718a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final Map<String, b> f35719b;

    static final class a extends Lambda implements oc.l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f35720a = new a();

        a() {
            super(1);
        }

        @Override // oc.l
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final b invoke(@NotNull JSONObject it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return new b(it);
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @Nullable
        private final JSONObject f35721a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f35722b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final boolean f35723c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final long f35724d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final float f35725e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @NotNull
        private final List<String> f35726f;

        public b(@NotNull JSONObject features) {
            Intrinsics.checkNotNullParameter(features, "features");
            JSONObject jSONObject = features.has(U2.f35843a) ? features : null;
            JSONObject jSONObjectOptJSONObject = jSONObject != null ? jSONObject.optJSONObject(U2.f35843a) : null;
            this.f35721a = jSONObjectOptJSONObject;
            int iOptInt = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optInt(U2.f35844b, 25000) : 25000;
            this.f35722b = iOptInt;
            this.f35723c = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optBoolean("enabled", true) : true;
            this.f35724d = (jSONObjectOptJSONObject == null || !jSONObjectOptJSONObject.has(U2.f35846d) || jSONObjectOptJSONObject.isNull(U2.f35846d)) ? iOptInt : jSONObjectOptJSONObject.optLong(U2.f35846d);
            this.f35725e = features.has(U2.f35847e) ? features.optInt(U2.f35847e) / 100.0f : 0.15f;
            List<String> listB = features.has(U2.f35848f) ? C3536ia.b(features.getJSONArray(U2.f35848f)) : kotlin.collections.b0.listOf((Object[]) new String[]{com.ironsource.mediationsdk.l.f38098a, com.ironsource.mediationsdk.l.f38101d});
            Intrinsics.checkNotNullExpressionValue(listB, "BANNER_CONFIGURATIONS_AD…ZE_LEADERBOARD)\n        }");
            this.f35726f = listB;
        }

        @NotNull
        public final List<String> a() {
            return this.f35726f;
        }

        public final float b() {
            return this.f35725e;
        }

        public final int c() {
            return this.f35722b;
        }

        public final long d() {
            return this.f35724d;
        }

        public final boolean e() {
            return this.f35723c;
        }
    }

    public S2(@NotNull JSONObject bannerConfigurations) {
        Intrinsics.checkNotNullParameter(bannerConfigurations, "bannerConfigurations");
        this.f35718a = new b(bannerConfigurations);
        this.f35719b = new X0(bannerConfigurations).a(a.f35720a);
    }

    @NotNull
    public final Map<String, b> a() {
        return this.f35719b;
    }

    @NotNull
    public final b b() {
        return this.f35718a;
    }
}
