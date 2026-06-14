package com.ironsource;

import com.ironsource.mediationsdk.ads.nativead.AdapterNativeAdData;
import com.ironsource.mediationsdk.adunit.adapter.internal.nativead.AdapterNativeAdViewBinder;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class Mb {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    private AdapterNativeAdViewBinder f35338a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    private AdapterNativeAdData f35339b;

    public final void a(@Nullable AdapterNativeAdViewBinder adapterNativeAdViewBinder) {
        this.f35338a = adapterNativeAdViewBinder;
    }

    @Nullable
    public final AdapterNativeAdViewBinder b() {
        return this.f35338a;
    }

    @Nullable
    public final AdapterNativeAdData a() {
        return this.f35339b;
    }

    public final void a(@Nullable AdapterNativeAdData adapterNativeAdData) {
        this.f35339b = adapterNativeAdData;
    }
}
