package com.unity3d.ads.core.domain;

import java.io.File;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public interface CreateFile {
    @NotNull
    File invoke(@NotNull File file, @NotNull String str);

    @NotNull
    File invoke(@NotNull String str);
}
