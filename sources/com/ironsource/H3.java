package com.ironsource;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public final class H3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    private final Boolean f35048a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    private final Integer f35049b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    private final M3 f35050c;

    public H3(@NotNull JSONObject features) {
        Intrinsics.checkNotNullParameter(features, "features");
        this.f35048a = features.has("enabled") ? Boolean.valueOf(features.getBoolean("enabled")) : null;
        this.f35049b = features.has("maxImpressions") ? Integer.valueOf(features.getInt("maxImpressions")) : null;
        this.f35050c = features.has("unit") ? M3.f35316c.a(features.optString("unit")) : null;
    }

    @Nullable
    public final Boolean a() {
        return this.f35048a;
    }

    @Nullable
    public final Integer b() {
        return this.f35049b;
    }

    @Nullable
    public final M3 c() {
        return this.f35050c;
    }
}
