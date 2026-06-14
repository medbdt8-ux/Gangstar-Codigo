package g0;

import android.graphics.Bitmap;
import android.widget.ImageView;

/* JADX INFO: loaded from: classes.dex */
public class b extends f {
    public b(ImageView imageView) {
        super(imageView);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // g0.f
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public void h(Bitmap bitmap) {
        ((ImageView) this.f11216b).setImageBitmap(bitmap);
    }

    @Deprecated
    public b(ImageView imageView, boolean z10) {
        super(imageView, z10);
    }
}
