package gadsme.support;

import android.graphics.Bitmap;
import gadsme.bind.Support;
import gadsme.support.image.ImageResource;
import gadsme.support.resource.Resource;

/* JADX INFO: loaded from: classes8.dex */
public class Image {
    public static void load(int i10, String str, int i11, int i12, int i13, final Support.Func0<Void> func0, final Support.Func3<Integer, Integer, Integer, Void> func3, Support.Func1<String, Void> func1, final Support.Func2<String, Integer, Void> func2) {
        if (((ImageResource) Resource.getInstance(i10)) != null) {
            throw new RuntimeException("Cannot request the same image resource id: " + i10);
        }
        final ImageResource imageResource = new ImageResource(i10, i11, i12);
        Bitmap.Config config = Bitmap.Config.RGB_565;
        if (i13 != 1) {
            config = Bitmap.Config.ARGB_8888;
        }
        imageResource.initBitmap(config, i13);
        imageResource.requestBitmapRender();
        imageResource.load(str, new ImageResource.Listener() { // from class: gadsme.support.Image.1
            @Override // gadsme.support.image.ImageResource.Listener
            public void onBitmapReady(Bitmap.Config config2, int i14, int i15) {
                func3.run(Integer.valueOf(imageResource.getTargetBitmapFormat()), Integer.valueOf(i14), Integer.valueOf(i15));
            }

            @Override // gadsme.support.image.ImageResource.Listener
            public void onError(String str2, int i14) {
                func2.run(str2, Integer.valueOf(i14));
            }

            @Override // gadsme.support.image.ImageResource.Listener
            public void onImageLoaded() {
                func0.run();
            }
        });
    }

    public static void release(int i10, Support.Func2<Boolean, String, Void> func2) {
        ImageResource imageResource = (ImageResource) Resource.getInstance(i10);
        if (imageResource == null) {
            func2.run(Boolean.FALSE, "No image resource to release associated with resource id #" + i10);
            return;
        }
        try {
            imageResource.destroy();
            func2.run(Boolean.TRUE, null);
        } catch (Throwable th) {
            th.printStackTrace();
            func2.run(Boolean.FALSE, "Failed to release image resource #" + i10 + ": " + th);
        }
    }
}
