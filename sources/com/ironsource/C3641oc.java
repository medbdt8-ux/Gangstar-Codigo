package com.ironsource;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.ironsource.oc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
public final class C3641oc {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final We f38589a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final String f38590b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    private final T7 f38591c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    private final String f38592d;

    public C3641oc(@NotNull We recordType, @NotNull String advertiserBundleId, @NotNull T7 adProvider, @NotNull String adInstanceId) {
        Intrinsics.checkNotNullParameter(recordType, "recordType");
        Intrinsics.checkNotNullParameter(advertiserBundleId, "advertiserBundleId");
        Intrinsics.checkNotNullParameter(adProvider, "adProvider");
        Intrinsics.checkNotNullParameter(adInstanceId, "adInstanceId");
        this.f38589a = recordType;
        this.f38590b = advertiserBundleId;
        this.f38591c = adProvider;
        this.f38592d = adInstanceId;
    }

    @NotNull
    public final String a() {
        return this.f38592d;
    }

    @NotNull
    public final T7 b() {
        return this.f38591c;
    }

    @NotNull
    public final String c() {
        return this.f38590b;
    }

    @NotNull
    public final We d() {
        return this.f38589a;
    }

    @NotNull
    public final C3476f1 a(@NotNull Hb<C3641oc, C3476f1> mapper) {
        Intrinsics.checkNotNullParameter(mapper, "mapper");
        return mapper.a(this);
    }
}
