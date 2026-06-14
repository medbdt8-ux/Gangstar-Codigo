package com.ironsource;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public final class Xc {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    private final Boolean f36078a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    private final Integer f36079b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    private final M3 f36080c;

    public Xc(@NotNull JSONObject features) {
        Intrinsics.checkNotNullParameter(features, "features");
        this.f36078a = features.has("enabled") ? Boolean.valueOf(features.getBoolean("enabled")) : null;
        this.f36079b = features.has("numOfSeconds") ? Integer.valueOf(features.getInt("numOfSeconds")) : null;
        this.f36080c = M3.Second;
    }

    @Nullable
    public final Boolean a() {
        return this.f36078a;
    }

    @Nullable
    public final Integer b() {
        return this.f36079b;
    }

    @NotNull
    public final M3 c() {
        return this.f36080c;
    }
}
