package coil.transition;

import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.annotation.MainThread;
import coil.target.Target;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public interface TransitionTarget extends Target {

    public static final class DefaultImpls {
        @MainThread
        public static void onError(@NotNull TransitionTarget transitionTarget, @Nullable Drawable drawable) {
            Target.DefaultImpls.onError(transitionTarget, drawable);
        }

        @MainThread
        public static void onStart(@NotNull TransitionTarget transitionTarget, @Nullable Drawable drawable) {
            Target.DefaultImpls.onStart(transitionTarget, drawable);
        }

        @MainThread
        public static void onSuccess(@NotNull TransitionTarget transitionTarget, @NotNull Drawable drawable) {
            Target.DefaultImpls.onSuccess(transitionTarget, drawable);
        }
    }

    @Nullable
    Drawable getDrawable();

    @NotNull
    View getView();

    @Override // coil.target.Target
    @MainThread
    /* synthetic */ void onError(@Nullable Drawable drawable);

    @Override // coil.target.Target
    @MainThread
    /* synthetic */ void onStart(@Nullable Drawable drawable);

    @Override // coil.target.Target
    @MainThread
    /* synthetic */ void onSuccess(@NotNull Drawable drawable);
}
