package com.audiomob.sdk.interfaces.utility;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public interface ISharedPreferencesUtility {
    @Nullable
    Integer getSharedPreferencesNullableInt(@NotNull String str, int i10);

    @Nullable
    String getSharedPreferencesNullableString(@NotNull String str, @NotNull String str2);

    void revertToDefaultConfigurationForCriticalValues();

    void setSharedPreferencesInt(@NotNull String str, @Nullable Integer num);

    void setSharedPreferencesString(@NotNull String str, @Nullable String str2);
}
