package t;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes.dex */
public class e implements d {
    @Override // t.d
    @NonNull
    public Bitmap get(int i10, int i11, Bitmap.Config config) {
        return Bitmap.createBitmap(i10, i11, config);
    }

    @Override // t.d
    @NonNull
    public Bitmap getDirty(int i10, int i11, Bitmap.Config config) {
        return get(i10, i11, config);
    }

    @Override // t.d
    public long getMaxSize() {
        return 0L;
    }

    @Override // t.d
    public void put(Bitmap bitmap) {
        bitmap.recycle();
    }

    @Override // t.d
    public void clearMemory() {
    }

    @Override // t.d
    public void setSizeMultiplier(float f10) {
    }

    @Override // t.d
    public void trimMemory(int i10) {
    }
}
