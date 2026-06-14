package com.kpadplayer.sdk;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public interface SDKInitializationListener {
    void onInitError(@NotNull String str);

    void onInitSuccess();
}
