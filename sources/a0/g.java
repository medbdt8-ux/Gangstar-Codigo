package a0;

import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.engine.o;
import com.bumptech.glide.load.engine.s;
import com.bumptech.glide.util.Preconditions;

/* JADX INFO: loaded from: classes.dex */
public abstract class g implements s, o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final Drawable f3238a;

    public g(Drawable drawable) {
        this.f3238a = (Drawable) Preconditions.checkNotNull(drawable);
    }

    @Override // com.bumptech.glide.load.engine.s
    @NonNull
    public abstract /* synthetic */ Class getResourceClass();

    @Override // com.bumptech.glide.load.engine.s
    public abstract /* synthetic */ int getSize();

    @Override // com.bumptech.glide.load.engine.o
    public void initialize() {
        Drawable drawable = this.f3238a;
        if (drawable instanceof BitmapDrawable) {
            ((BitmapDrawable) drawable).getBitmap().prepareToDraw();
        } else if (drawable instanceof c0.c) {
            ((c0.c) drawable).getFirstFrame().prepareToDraw();
        }
    }

    @Override // com.bumptech.glide.load.engine.s
    public abstract /* synthetic */ void recycle();

    @Override // com.bumptech.glide.load.engine.s
    @NonNull
    public final Drawable get() {
        Drawable.ConstantState constantState = this.f3238a.getConstantState();
        return constantState == null ? this.f3238a : constantState.newDrawable();
    }
}
