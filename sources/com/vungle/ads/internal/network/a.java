package com.vungle.ads.internal.network;

import java.io.IOException;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public interface a {
    void cancel();

    void enqueue(@NotNull b bVar);

    @Nullable
    c execute() throws IOException;

    boolean isCanceled();
}
