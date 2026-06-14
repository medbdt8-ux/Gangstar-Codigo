package gadsme.support.resource;

import android.graphics.Bitmap;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes8.dex */
public class Resource {
    public static final int GADSME_BITMAP_FORMAT_ABGR_8888 = 5;
    public static final int GADSME_BITMAP_FORMAT_ARGB_8888 = 4;
    public static final int GADSME_BITMAP_FORMAT_BGRA_8888 = 3;
    public static final int GADSME_BITMAP_FORMAT_RGBA_8888 = 2;
    public static final int GADSME_BITMAP_FORMAT_RGB_565 = 1;
    public static final int GADSME_DECODING_ERROR = 2;
    public static final int GADSME_NETWORK_ERROR = 1;
    public static final int GADSME_RESOURCE_UNAVAILABLE_ERROR = 3;
    private static ConcurrentHashMap<Integer, Resource> sInstances = new ConcurrentHashMap<>();
    protected int mResourceId;

    public Resource(int i10) {
        this.mResourceId = i10;
        if (addInstance(i10, this) == null) {
            return;
        }
        throw new RuntimeException("An instance already exists for resource id: " + i10);
    }

    public static Resource addInstance(int i10, Resource resource) {
        return sInstances.put(Integer.valueOf(i10), resource);
    }

    public static Resource getInstance(int i10) {
        return sInstances.get(Integer.valueOf(i10));
    }

    public static int getTargetBitmapFormat(int i10) {
        Object resource = getInstance(i10);
        if (resource == null || !(resource instanceof RenderBitmapResource)) {
            return 0;
        }
        return ((RenderBitmapResource) resource).getTargetBitmapFormat();
    }

    public static Resource removeInstance(int i10) {
        return sInstances.remove(Integer.valueOf(i10));
    }

    public static Bitmap tryLockBitmap(int i10) {
        Object resource = getInstance(i10);
        if (resource == null || !(resource instanceof RenderBitmapResource)) {
            return null;
        }
        return ((RenderBitmapResource) resource).tryLockBitmap();
    }

    public static void unlockBitmap(int i10, boolean z10) {
        Object resource = getInstance(i10);
        if (resource == null || !(resource instanceof RenderBitmapResource)) {
            return;
        }
        ((RenderBitmapResource) resource).unlockBitmap(z10);
    }

    public int getResourceId() {
        return this.mResourceId;
    }
}
