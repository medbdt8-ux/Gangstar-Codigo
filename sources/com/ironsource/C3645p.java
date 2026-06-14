package com.ironsource;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.p, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
public final class C3645p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    private final Boolean f38609a;

    public C3645p(@NotNull JSONObject adFormatAuctionSettings) {
        Intrinsics.checkNotNullParameter(adFormatAuctionSettings, "adFormatAuctionSettings");
        this.f38609a = adFormatAuctionSettings.has(C3662q.f38693a) ? Boolean.valueOf(adFormatAuctionSettings.optBoolean(C3662q.f38693a)) : null;
    }

    @Nullable
    public final Boolean a() {
        return this.f38609a;
    }
}
