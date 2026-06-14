package com.ironsource;

import com.ironsource.C3411b4;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public final class J1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final JSONObject f35155a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f35156b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    private final String f35157c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f35158d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f35159e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f35160f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f35161g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final boolean f35162h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f35163i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final boolean f35164j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final boolean f35165k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @Nullable
    private final JSONObject f35166l;

    public J1(@NotNull JSONObject config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.f35155a = config;
        this.f35156b = config.optBoolean("isExternalArmEventsEnabled", true);
        String strOptString = config.optString("externalArmEventsUrl", Q5.f35634j);
        Intrinsics.checkNotNullExpressionValue(strOptString, "config.optString(EXTERNA…AL_EVENTS_IMPRESSION_URL)");
        this.f35157c = strOptString;
        this.f35158d = config.optBoolean("sid", true);
        this.f35159e = config.optBoolean("radvid", false);
        this.f35160f = config.optInt("uaeh", 0);
        this.f35161g = config.optBoolean("sharedThreadPool", false);
        this.f35162h = config.optBoolean("sharedThreadPoolADP", true);
        this.f35163i = config.optInt(N6.T0, -1);
        this.f35164j = config.optBoolean("axal", false);
        this.f35165k = config.optBoolean("psrt", false);
        this.f35166l = config.optJSONObject(C3411b4.a.f36526c);
    }

    private final JSONObject a() {
        return this.f35155a;
    }

    public final int b() {
        return this.f35163i;
    }

    @Nullable
    public final JSONObject c() {
        return this.f35166l;
    }

    @NotNull
    public final String d() {
        return this.f35157c;
    }

    public final boolean e() {
        return this.f35165k;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof J1) && Intrinsics.areEqual(this.f35155a, ((J1) obj).f35155a);
    }

    public final boolean f() {
        return this.f35159e;
    }

    public final boolean g() {
        return this.f35158d;
    }

    public final boolean h() {
        return this.f35161g;
    }

    public int hashCode() {
        return this.f35155a.hashCode();
    }

    public final boolean i() {
        return this.f35162h;
    }

    public final int j() {
        return this.f35160f;
    }

    public final boolean k() {
        return this.f35164j;
    }

    public final boolean l() {
        return this.f35156b;
    }

    @NotNull
    public String toString() {
        return "ApplicationGeneralSettings(config=" + this.f35155a + ")";
    }

    @NotNull
    public final J1 a(@NotNull JSONObject config) {
        Intrinsics.checkNotNullParameter(config, "config");
        return new J1(config);
    }

    public static /* synthetic */ J1 a(J1 j12, JSONObject jSONObject, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            jSONObject = j12.f35155a;
        }
        return j12.a(jSONObject);
    }
}
