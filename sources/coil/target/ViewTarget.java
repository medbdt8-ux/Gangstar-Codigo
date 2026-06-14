package coil.target;

import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.annotation.MainThread;
import coil.target.Target;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public interface ViewTarget extends Target {

    public static final class DefaultImpls {
        @MainThread
        public static <T extends View> void onError(@NotNull ViewTarget viewTarget, @Nullable Drawable drawable) {
            Target.DefaultImpls.onError(viewTarget, drawable);
        }

        @MainThread
        public static <T extends View> void onStart(@NotNull ViewTarget viewTarget, @Nullable Drawable drawable) {
            Target.DefaultImpls.onStart(viewTarget, drawable);
        }

        @MainThread
        public static <T extends View> void onSuccess(@NotNull ViewTarget viewTarget, @NotNull Drawable drawable) {
            Target.DefaultImpls.onSuccess(viewTarget, drawable);
        }
    }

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
