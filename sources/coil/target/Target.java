package coil.target;

import android.graphics.drawable.Drawable;
import androidx.annotation.MainThread;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public interface Target {

    public static final class DefaultImpls {
        @MainThread
        public static void onError(@NotNull Target target, @Nullable Drawable drawable) {
        }

        @MainThread
        public static void onStart(@NotNull Target target, @Nullable Drawable drawable) {
        }

        @MainThread
        public static void onSuccess(@NotNull Target target, @NotNull Drawable drawable) {
        }
    }

    @MainThread
    void onError(@Nullable Drawable drawable);

    @MainThread
    void onStart(@Nullable Drawable drawable);

    @MainThread
    void onSuccess(@NotNull Drawable drawable);
}
