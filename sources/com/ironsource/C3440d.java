package com.ironsource;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.ironsource.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
public final class C3440d implements Y5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final Zc f36890a;

    public C3440d(@NotNull Zc folderRootUrl) {
        Intrinsics.checkNotNullParameter(folderRootUrl, "folderRootUrl");
        this.f36890a = folderRootUrl;
    }

    @Override // com.ironsource.Y5
    @NotNull
    public String value() {
        return this.f36890a.a() + "/abTestMap.json";
    }
}
