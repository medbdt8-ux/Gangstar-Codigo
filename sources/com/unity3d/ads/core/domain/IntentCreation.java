package com.unity3d.ads.core.domain;

import android.content.Intent;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public interface IntentCreation {
    @NotNull
    Intent invoke(@NotNull String str, @Nullable String str2, @Nullable String str3, @Nullable Map<String, ? extends Object> map);
}
