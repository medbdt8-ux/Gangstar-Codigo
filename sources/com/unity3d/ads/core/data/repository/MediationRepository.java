package com.unity3d.ads.core.data.repository;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public interface MediationRepository {
    @NotNull
    oc.a getMediationProvider();

    @Nullable
    String getName();

    @Nullable
    String getVersion();
}
