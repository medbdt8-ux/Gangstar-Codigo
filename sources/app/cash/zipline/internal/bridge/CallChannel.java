package app.cash.zipline.internal.bridge;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public interface CallChannel {
    @NotNull
    String call(@NotNull String str);

    boolean disconnect(@NotNull String str);
}
