package io.didomi.sdk;

import io.didomi.sdk.models.InternalVendor;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public interface d8 {
    @NotNull
    Map<String, InternalVendor> a();

    void a(int i10);

    @NotNull
    Map<String, g0> b();

    @NotNull
    Map<String, g0> c();

    @NotNull
    Map<String, g0> d();

    @NotNull
    Map<String, g0> e();

    int f();

    @NotNull
    Map<String, g0> g();

    @Nullable
    String getLastUpdated();

    int getTcfPolicyVersion();

    int getVersion();
}
