package com.ironsource;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class E0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final We f34668a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final String f34669b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    private final String f34670c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    private final T7 f34671d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    private final String f34672e;

    public E0(@NotNull We recordType, @NotNull String advertiserBundleId, @NotNull String networkInstanceId, @NotNull T7 adProvider, @NotNull String adInstanceId) {
        Intrinsics.checkNotNullParameter(recordType, "recordType");
        Intrinsics.checkNotNullParameter(advertiserBundleId, "advertiserBundleId");
        Intrinsics.checkNotNullParameter(networkInstanceId, "networkInstanceId");
        Intrinsics.checkNotNullParameter(adProvider, "adProvider");
        Intrinsics.checkNotNullParameter(adInstanceId, "adInstanceId");
        this.f34668a = recordType;
        this.f34669b = advertiserBundleId;
        this.f34670c = networkInstanceId;
        this.f34671d = adProvider;
        this.f34672e = adInstanceId;
    }

    @NotNull
    public final String a() {
        return this.f34672e;
    }

    @NotNull
    public final T7 b() {
        return this.f34671d;
    }

    @NotNull
    public final String c() {
        return this.f34669b;
    }

    @NotNull
    public final String d() {
        return this.f34670c;
    }

    @NotNull
    public final We e() {
        return this.f34668a;
    }

    @NotNull
    public final C3641oc a(@NotNull Hb<E0, C3641oc> mapper) {
        Intrinsics.checkNotNullParameter(mapper, "mapper");
        return mapper.a(this);
    }
}
