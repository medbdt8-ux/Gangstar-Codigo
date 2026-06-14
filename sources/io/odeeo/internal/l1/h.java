package io.odeeo.internal.l1;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public interface h {
    @NotNull
    kotlinx.coroutines.flow.u getApplicationStateFlow();

    void startTracking(@NotNull kotlinx.coroutines.s sVar, @NotNull oc.l lVar);

    void stopTracking();
}
