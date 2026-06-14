package g0;

import android.graphics.drawable.Drawable;
import android.widget.ImageView;

/* JADX INFO: loaded from: classes.dex */
public class e extends f {
    public e(ImageView imageView) {
        super(imageView);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // g0.f
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public void h(Drawable drawable) {
        ((ImageView) this.f11216b).setImageDrawable(drawable);
    }

    @Deprecated
    public e(ImageView imageView, boolean z10) {
        super(imageView, z10);
    }
}
