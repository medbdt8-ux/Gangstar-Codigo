package com.ironsource;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class cg implements Y5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final Zc f36874a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final String f36875b;

    public cg(@NotNull Zc folderRootUrl, @NotNull String version) {
        Intrinsics.checkNotNullParameter(folderRootUrl, "folderRootUrl");
        Intrinsics.checkNotNullParameter(version, "version");
        this.f36874a = folderRootUrl;
        this.f36875b = version;
    }

    @NotNull
    public final String a() {
        return this.f36875b;
    }

    @Override // com.ironsource.Y5
    @NotNull
    public String value() {
        return this.f36874a.a() + "/versions/" + this.f36875b + "/mobileController.html";
    }
}
