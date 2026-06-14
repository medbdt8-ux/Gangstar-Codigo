package gadsme.support.image;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Handler;
import android.os.Looper;
import gadsme.support.resource.RenderBitmapResource;
import gadsme.support.resource.Resource;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes8.dex */
public class ImageResource extends Resource implements RenderBitmapResource {
    private static ExecutorService sExecutor;
    private Bitmap mBitmap;
    private AtomicBoolean mBitmapBusy;
    private Bitmap.Config mBitmapConfig;
    private AtomicBoolean mBitmapReady;
    private boolean mDestroyed;
    private boolean mDidRequestLoad;
    private Handler mHandler;
    private Listener mListener;
    private int mMaxHeight;
    private int mMaxWidth;
    private int mTargetBitmapFormat;

    public interface Listener {
        void onBitmapReady(Bitmap.Config config, int i10, int i11);

        void onError(String str, int i10);

        void onImageLoaded();
    }

    public ImageResource(int i10, int i11, int i12) {
        super(i10);
        this.mMaxWidth = i11;
        this.mMaxHeight = i12;
        this.mBitmap = null;
        this.mBitmapBusy = new AtomicBoolean(false);
        this.mBitmapReady = new AtomicBoolean(false);
        this.mTargetBitmapFormat = 0;
        this.mDidRequestLoad = false;
        this.mListener = null;
        this.mDestroyed = false;
        this.mHandler = new Handler(Looper.getMainLooper());
    }

    public void destroy() {
        if (this.mDestroyed) {
            return;
        }
        this.mDestroyed = true;
        Resource.removeInstance(this.mResourceId);
        destroyBitmap();
        this.mListener = null;
    }

    public void destroyBitmap() {
        if (this.mBitmap == null) {
            return;
        }
        if (this.mBitmapBusy.get()) {
            this.mHandler.postDelayed(new Runnable() { // from class: gadsme.support.image.ImageResource.2
                @Override // java.lang.Runnable
                public void run() {
                    ImageResource.this.destroyBitmap();
                }
            }, 100L);
        } else {
            this.mBitmap.recycle();
            this.mBitmap = null;
        }
    }

    public Bitmap ensureBitmapConfig(Bitmap bitmap, Bitmap.Config config) {
        try {
            return bitmap.getConfig() != config ? bitmap.copy(config, false) : bitmap;
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    public Bitmap ensureBitmapWithinSize(Bitmap bitmap, int i10, int i11) {
        try {
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            if (width <= i10 && height <= i11) {
                return bitmap;
            }
            float f10 = width;
            float f11 = height;
            float fMin = Math.min((i10 * 1.0f) / f10, (i11 * 1.0f) / f11);
            return Bitmap.createScaledBitmap(bitmap, Math.round(f10 * fMin), Math.round(f11 * fMin), true);
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    @Override // gadsme.support.resource.RenderBitmapResource
    public int getTargetBitmapFormat() {
        return this.mTargetBitmapFormat;
    }

    public void initBitmap(Bitmap.Config config, int i10) {
        this.mTargetBitmapFormat = i10;
        this.mBitmapConfig = config;
    }

    public void load(final String str, Listener listener) {
        if (this.mDidRequestLoad) {
            throw new RuntimeException("Trying to load an image multiple times for the same resource id: " + this.mResourceId);
        }
        this.mListener = listener;
        this.mDidRequestLoad = true;
        this.mBitmapBusy.set(true);
        if (sExecutor == null) {
            sExecutor = Executors.newCachedThreadPool();
        }
        sExecutor.execute(new Runnable() { // from class: gadsme.support.image.ImageResource.1
            @Override // java.lang.Runnable
            public void run() {
                Bitmap bitmapLoadInBackground = ImageResource.this.loadInBackground(str);
                if (bitmapLoadInBackground == null) {
                    ImageResource.this.mHandler.post(new Runnable() { // from class: gadsme.support.image.ImageResource.1.1
                        @Override // java.lang.Runnable
                        public void run() {
                            if (ImageResource.this.mListener != null) {
                                ImageResource.this.mListener.onError("Failed to download bitmap from url: " + str, 1);
                            }
                            ImageResource.this.mBitmapBusy.set(false);
                        }
                    });
                    return;
                }
                ImageResource imageResource = ImageResource.this;
                Bitmap bitmapEnsureBitmapWithinSize = imageResource.ensureBitmapWithinSize(bitmapLoadInBackground, imageResource.mMaxWidth, ImageResource.this.mMaxHeight);
                if (bitmapEnsureBitmapWithinSize == null) {
                    ImageResource.this.mHandler.post(new Runnable() { // from class: gadsme.support.image.ImageResource.1.2
                        @Override // java.lang.Runnable
                        public void run() {
                            if (ImageResource.this.mListener != null) {
                                ImageResource.this.mListener.onError("Failed to resize bitmap downloaded from url: " + str, 2);
                            }
                            ImageResource.this.mBitmapBusy.set(false);
                        }
                    });
                    return;
                }
                if (bitmapEnsureBitmapWithinSize != bitmapLoadInBackground) {
                    bitmapLoadInBackground.recycle();
                }
                ImageResource imageResource2 = ImageResource.this;
                final Bitmap bitmapEnsureBitmapConfig = imageResource2.ensureBitmapConfig(bitmapEnsureBitmapWithinSize, imageResource2.mBitmapConfig);
                if (bitmapEnsureBitmapConfig == null) {
                    ImageResource.this.mHandler.post(new Runnable() { // from class: gadsme.support.image.ImageResource.1.3
                        @Override // java.lang.Runnable
                        public void run() {
                            if (ImageResource.this.mListener != null) {
                                ImageResource.this.mListener.onError("Failed to resize bitmap downloaded from url: " + str, 2);
                            }
                            ImageResource.this.mBitmapBusy.set(false);
                        }
                    });
                    return;
                }
                if (bitmapEnsureBitmapConfig != bitmapEnsureBitmapWithinSize) {
                    bitmapEnsureBitmapWithinSize.recycle();
                }
                ImageResource.this.mHandler.post(new Runnable() { // from class: gadsme.support.image.ImageResource.1.4
                    @Override // java.lang.Runnable
                    public void run() {
                        ImageResource.this.mBitmap = bitmapEnsureBitmapConfig;
                        ImageResource.this.mBitmapReady.set(true);
                        ImageResource.this.mBitmapBusy.set(false);
                        if (ImageResource.this.mListener != null) {
                            ImageResource.this.mListener.onImageLoaded();
                            ImageResource.this.mListener.onBitmapReady(ImageResource.this.mBitmap.getConfig(), ImageResource.this.mBitmap.getWidth(), ImageResource.this.mBitmap.getHeight());
                        }
                    }
                });
            }
        });
    }

    public Bitmap loadInBackground(String str) {
        Bitmap bitmapDecodeStream = null;
        try {
            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
            httpURLConnection.setRequestMethod("GET");
            httpURLConnection.setDoInput(true);
            httpURLConnection.connect();
            InputStream inputStream = httpURLConnection.getInputStream();
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inPreferredConfig = this.mBitmapConfig;
            bitmapDecodeStream = BitmapFactory.decodeStream(inputStream, null, options);
            inputStream.close();
            httpURLConnection.disconnect();
            return bitmapDecodeStream;
        } catch (Throwable th) {
            th.printStackTrace();
            return bitmapDecodeStream;
        }
    }

    @Override // gadsme.support.resource.RenderBitmapResource
    public void requestBitmapRender() {
    }

    @Override // gadsme.support.resource.RenderBitmapResource
    public Bitmap tryLockBitmap() {
        if (!this.mBitmapReady.get() || this.mBitmapBusy.getAndSet(true)) {
            return null;
        }
        return this.mBitmap;
    }

    @Override // gadsme.support.resource.RenderBitmapResource
    public void unlockBitmap(boolean z10) {
        this.mBitmapBusy.set(false);
    }
}
