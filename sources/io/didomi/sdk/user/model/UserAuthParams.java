package io.didomi.sdk.user.model;

import androidx.annotation.Keep;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Keep
public interface UserAuthParams extends UserAuth {
    @NotNull
    String getAlgorithm();

    @Nullable
    Long getExpiration();

    @NotNull
    String getSecretId();
}
