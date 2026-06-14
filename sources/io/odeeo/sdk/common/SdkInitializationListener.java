package io.odeeo.sdk.common;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public interface SdkInitializationListener {
    void onInitializationFailed(int i10, @NotNull String str);

    void onInitializationSucceed();
}
