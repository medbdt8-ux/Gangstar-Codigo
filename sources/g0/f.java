package g0;

import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.request.target.ViewTarget;
import com.bumptech.glide.request.transition.c;

/* JADX INFO: loaded from: classes.dex */
public abstract class f extends ViewTarget implements c.a {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private Animatable f54836j;

    public f(ImageView imageView) {
        super(imageView);
    }

    private void g(Object obj) {
        if (!(obj instanceof Animatable)) {
            this.f54836j = null;
            return;
        }
        Animatable animatable = (Animatable) obj;
        this.f54836j = animatable;
        animatable.start();
    }

    private void i(Object obj) {
        h(obj);
        g(obj);
    }

    @Override // com.bumptech.glide.request.transition.c.a
    @Nullable
    public Drawable getCurrentDrawable() {
        return ((ImageView) this.f11216b).getDrawable();
    }

    protected abstract void h(Object obj);

    @Override // com.bumptech.glide.request.target.ViewTarget, g0.a, g0.i
    public void onLoadCleared(@Nullable Drawable drawable) {
        super.onLoadCleared(drawable);
        Animatable animatable = this.f54836j;
        if (animatable != null) {
            animatable.stop();
        }
        i(null);
        setDrawable(drawable);
    }

    @Override // g0.a, g0.i
    public void onLoadFailed(@Nullable Drawable drawable) {
        super.onLoadFailed(drawable);
        i(null);
        setDrawable(drawable);
    }

    @Override // com.bumptech.glide.request.target.ViewTarget, g0.a, g0.i
    public void onLoadStarted(@Nullable Drawable drawable) {
        super.onLoadStarted(drawable);
        i(null);
        setDrawable(drawable);
    }

    @Override // com.bumptech.glide.request.target.ViewTarget, g0.a, g0.i
    public void onResourceReady(@NonNull Object obj, @Nullable com.bumptech.glide.request.transition.c cVar) {
        if (cVar == null || !cVar.transition(obj, this)) {
            i(obj);
        } else {
            g(obj);
        }
    }

    @Override // g0.a, g0.i, com.bumptech.glide.manager.m
    public void onStart() {
        Animatable animatable = this.f54836j;
        if (animatable != null) {
            animatable.start();
        }
    }

    @Override // g0.a, g0.i, com.bumptech.glide.manager.m
    public void onStop() {
        Animatable animatable = this.f54836j;
        if (animatable != null) {
            animatable.stop();
        }
    }

    @Override // com.bumptech.glide.request.transition.c.a
    public void setDrawable(Drawable drawable) {
        ((ImageView) this.f11216b).setImageDrawable(drawable);
    }

    @Deprecated
    public f(ImageView imageView, boolean z10) {
        super(imageView, z10);
    }
}
