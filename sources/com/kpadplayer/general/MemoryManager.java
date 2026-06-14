package com.kpadplayer.general;

import android.app.Activity;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public interface MemoryManager {
    void onActivityDestroyed(@NotNull Activity activity);

    void resetSession();
}
