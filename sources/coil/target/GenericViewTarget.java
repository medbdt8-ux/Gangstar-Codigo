package coil.target;

import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import coil.transition.TransitionTarget;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public abstract class GenericViewTarget<T extends View> implements ViewTarget, TransitionTarget, DefaultLifecycleObserver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f5826a;

    protected final void a() {
        Object drawable = getDrawable();
        Animatable animatable = drawable instanceof Animatable ? (Animatable) drawable : null;
        if (animatable == null) {
            return;
        }
        if (this.f5826a) {
            animatable.start();
        } else {
            animatable.stop();
        }
    }

    protected final void b(Drawable drawable) {
        Object drawable2 = getDrawable();
        Animatable animatable = drawable2 instanceof Animatable ? (Animatable) drawable2 : null;
        if (animatable != null) {
            animatable.stop();
        }
        setDrawable(drawable);
        a();
    }

    @Override // coil.transition.TransitionTarget
    @Nullable
    public abstract Drawable getDrawable();

    @Override // coil.target.ViewTarget, coil.transition.TransitionTarget
    @NotNull
    public abstract /* synthetic */ View getView();

    @Override // coil.target.ViewTarget, coil.target.Target
    public void onError(@Nullable Drawable drawable) {
        b(drawable);
    }

    @Override // coil.target.ViewTarget, coil.target.Target
    public void onStart(@Nullable Drawable drawable) {
        b(drawable);
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public void onStop(@NotNull LifecycleOwner lifecycleOwner) {
        this.f5826a = false;
        a();
    }

    @Override // coil.target.ViewTarget, coil.target.Target
    public void onSuccess(@NotNull Drawable drawable) {
        b(drawable);
    }

    public abstract void setDrawable(@Nullable Drawable drawable);

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public void onStart(@NotNull LifecycleOwner lifecycleOwner) {
        this.f5826a = true;
        a();
    }
}
