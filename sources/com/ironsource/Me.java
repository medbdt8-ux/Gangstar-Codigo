package com.ironsource;

import com.ironsource.C3411b4;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public final class Me {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private Ne f35344a;

    public Me(@NotNull JSONObject config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.f35344a = Ne.f35480b.a(config.optInt(C3411b4.a.f36543t, Ne.CurrentlyLoadedAds.b()));
    }

    @NotNull
    public final Ne a() {
        return this.f35344a;
    }
}
