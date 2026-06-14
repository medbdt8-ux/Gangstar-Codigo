package com.ironsource;

import java.util.HashSet;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public final class C1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f34471a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    private final HashSet<String> f34472b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    private final String f34473c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    private final String f34474d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f34475e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f34476f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f34477g;

    public C1(@NotNull JSONObject applicationCrashReporterSettings) throws JSONException {
        Intrinsics.checkNotNullParameter(applicationCrashReporterSettings, "applicationCrashReporterSettings");
        this.f34471a = applicationCrashReporterSettings.optBoolean("enabled", false);
        List<String> listB = C3536ia.b(applicationCrashReporterSettings.optJSONArray(E1.f34674b));
        this.f34472b = listB != null ? kotlin.collections.b0.toHashSet(listB) : null;
        String strOptString = applicationCrashReporterSettings.optString(E1.f34675c);
        Intrinsics.checkNotNullExpressionValue(strOptString, "applicationCrashReporter…(CRASHREPORTER_URL_FIELD)");
        this.f34473c = strOptString;
        String strOptString2 = applicationCrashReporterSettings.optString(E1.f34676d);
        Intrinsics.checkNotNullExpressionValue(strOptString2, "applicationCrashReporter…SHREPORTER_KEYWORD_FIELD)");
        this.f34474d = strOptString2;
        this.f34475e = applicationCrashReporterSettings.optBoolean(E1.f34677e, false);
        this.f34476f = applicationCrashReporterSettings.optInt("timeout", 5000);
        this.f34477g = applicationCrashReporterSettings.optBoolean(E1.f34679g, false);
    }

    public final int a() {
        return this.f34476f;
    }

    @Nullable
    public final HashSet<String> b() {
        return this.f34472b;
    }

    @NotNull
    public final String c() {
        return this.f34474d;
    }

    @NotNull
    public final String d() {
        return this.f34473c;
    }

    public final boolean e() {
        return this.f34475e;
    }

    public final boolean f() {
        return this.f34471a;
    }

    public final boolean g() {
        return this.f34477g;
    }
}
