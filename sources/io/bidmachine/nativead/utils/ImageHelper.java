package io.bidmachine.nativead.utils;

import android.content.Context;
import android.graphics.BitmapFactory;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Size;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.ironsource.Sd;
import io.bidmachine.core.Logger;
import io.bidmachine.core.Utils;
import java.io.InputStream;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes9.dex */
public class ImageHelper {

    class a implements c {
        a() {
        }

        @Override // io.bidmachine.nativead.utils.ImageHelper.c
        public void onError(@NonNull String str) {
            Logger.d(str);
        }

        @Override // io.bidmachine.nativead.utils.ImageHelper.c
        public void onImagePrepared(@NonNull ImageView imageView, @NonNull Drawable drawable) {
            imageView.setImageDrawable(drawable);
        }
    }

    private static class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Uri f63432a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Context f63433b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final WeakReference f63434c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final c f63435e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private Drawable f63436f;

        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                ImageView imageView = (ImageView) b.this.f63434c.get();
                if (imageView == null || b.this.f63436f == null) {
                    b.this.f63435e.onError("Target ImageView or Bitmap is invalid");
                } else {
                    b.this.f63435e.onImagePrepared(imageView, b.this.f63436f);
                }
            }
        }

        b(Context context, Uri uri, ImageView imageView, c cVar) {
            this.f63433b = context;
            this.f63432a = uri;
            this.f63434c = new WeakReference(imageView);
            this.f63435e = cVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inJustDecodeBounds = true;
                InputStream inputStreamOpenInputStream = this.f63433b.getContentResolver().openInputStream(this.f63432a);
                try {
                    BitmapFactory.decodeStream(inputStreamOpenInputStream, null, options);
                    Utils.close(inputStreamOpenInputStream);
                    if (options.outWidth != 0 && options.outHeight != 0) {
                        int iCalculateReqWidth = ImageHelper.calculateReqWidth(this.f63433b);
                        options.inSampleSize = ImageHelper.calculateInSamplesSize(options, iCalculateReqWidth, ImageHelper.calculateReqHeight(iCalculateReqWidth));
                        options.inJustDecodeBounds = false;
                        inputStreamOpenInputStream = this.f63433b.getContentResolver().openInputStream(this.f63432a);
                        try {
                            this.f63436f = new BitmapDrawable(this.f63433b.getResources(), BitmapFactory.decodeStream(inputStreamOpenInputStream, null, options));
                            Utils.close(inputStreamOpenInputStream);
                            Utils.onUiThread(new a());
                            return;
                        } finally {
                        }
                    }
                    this.f63435e.onError("Image size is (0;0)");
                } finally {
                }
            } catch (Throwable th) {
                String message = th.getMessage();
                c cVar = this.f63435e;
                if (message == null) {
                    message = "ImagePreparation error";
                }
                cVar.onError(message);
            }
        }
    }

    public interface c {
        void onError(@NonNull String str);

        void onImagePrepared(@NonNull ImageView imageView, @NonNull Drawable drawable);
    }

    private static void a(Context context, Uri uri, ImageView imageView, c cVar) {
        if (cVar == null) {
            return;
        }
        if (uri == null || TextUtils.isEmpty(uri.getPath())) {
            cVar.onError("ImagePath is invalid");
        } else if (imageView == null) {
            cVar.onError("Target ImageView is null");
        } else {
            NativeNetworkExecutor.getInstance().execute(new b(context, uri, imageView, cVar));
        }
    }

    public static int calculateInSamplesSize(@NonNull BitmapFactory.Options options, int i10, int i11) {
        int i12 = options.outWidth;
        int i13 = options.outHeight;
        int i14 = 1;
        while (true) {
            if (i12 / i14 <= i10 && i13 / i14 <= i11) {
                return i14;
            }
            i14 *= 2;
        }
    }

    public static int calculateReqHeight(int i10) {
        if (i10 > 700) {
            return 700;
        }
        return i10;
    }

    public static int calculateReqWidth(@NonNull Context context) {
        Size screenSize = Utils.getScreenSize(context);
        return Math.min(Sd.c.f35770d, Math.min(screenSize.getWidth(), screenSize.getHeight()));
    }

    public static void fillImageView(@NonNull Context context, @NonNull ImageView imageView, @Nullable Uri uri, @Nullable Drawable drawable) {
        if (drawable != null) {
            imageView.setImageDrawable(drawable);
        } else {
            a(context, uri, imageView, new a());
        }
    }
}
