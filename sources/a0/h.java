package a0;

import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.engine.s;

/* JADX INFO: loaded from: classes.dex */
final class h extends g {
    private h(Drawable drawable) {
        super(drawable);
    }

    static s a(Drawable drawable) {
        if (drawable != null) {
            return new h(drawable);
        }
        return null;
    }

    @Override // a0.g, com.bumptech.glide.load.engine.s
    @NonNull
    public Class<Drawable> getResourceClass() {
        return this.f3238a.getClass();
    }

    @Override // a0.g, com.bumptech.glide.load.engine.s
    public int getSize() {
        return Math.max(1, this.f3238a.getIntrinsicWidth() * this.f3238a.getIntrinsicHeight() * 4);
    }

    @Override // a0.g, com.bumptech.glide.load.engine.s
    public void recycle() {
    }
}
