package net.kidoz.sdk;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public interface KidozInitializationListener {
    void onInitError(@NotNull KidozError kidozError);

    void onInitSuccess();
}
