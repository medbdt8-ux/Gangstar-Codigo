package gadsme.support.resource;

import android.graphics.Bitmap;

/* JADX INFO: loaded from: classes8.dex */
public interface RenderBitmapResource {
    int getTargetBitmapFormat();

    void requestBitmapRender();

    Bitmap tryLockBitmap();

    void unlockBitmap(boolean z10);
}
