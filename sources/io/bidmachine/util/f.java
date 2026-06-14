package io.bidmachine.util;

import androidx.annotation.NonNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public interface f {
    void execute(@NonNull Object obj);

    default boolean executeSafely(@Nullable Object obj) {
        if (obj == null) {
            return false;
        }
        execute(obj);
        return true;
    }
}
