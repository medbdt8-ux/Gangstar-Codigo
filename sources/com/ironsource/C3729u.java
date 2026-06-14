package com.ironsource;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.ironsource.u, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
public final class C3729u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final We f39557a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final String f39558b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    private final String f39559c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    private final String f39560d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    private final T7 f39561e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    private final String f39562f;

    public C3729u(@NotNull We recordType, @NotNull String advertiserBundleId, @NotNull String networkInstanceId, @NotNull String adUnitId, @NotNull T7 adProvider, @NotNull String adInstanceId) {
        Intrinsics.checkNotNullParameter(recordType, "recordType");
        Intrinsics.checkNotNullParameter(advertiserBundleId, "advertiserBundleId");
        Intrinsics.checkNotNullParameter(networkInstanceId, "networkInstanceId");
        Intrinsics.checkNotNullParameter(adUnitId, "adUnitId");
        Intrinsics.checkNotNullParameter(adProvider, "adProvider");
        Intrinsics.checkNotNullParameter(adInstanceId, "adInstanceId");
        this.f39557a = recordType;
        this.f39558b = advertiserBundleId;
        this.f39559c = networkInstanceId;
        this.f39560d = adUnitId;
        this.f39561e = adProvider;
        this.f39562f = adInstanceId;
    }

    @NotNull
    public final String a() {
        return this.f39562f;
    }

    @NotNull
    public final T7 b() {
        return this.f39561e;
    }

    @NotNull
    public final String c() {
        return this.f39560d;
    }

    @NotNull
    public final String d() {
        return this.f39558b;
    }

    @NotNull
    public final String e() {
        return this.f39559c;
    }

    @NotNull
    public final We f() {
        return this.f39557a;
    }

    @NotNull
    public final E0 a(@NotNull Hb<C3729u, E0> mapper) {
        Intrinsics.checkNotNullParameter(mapper, "mapper");
        return mapper.a(this);
    }
}
