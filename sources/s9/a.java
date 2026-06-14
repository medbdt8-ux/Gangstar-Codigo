package s9;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.os.Build;
import android.os.Handler;
import android.view.PixelCopy;
import android.view.View;
import android.view.Window;
import io.bidmachine.util.ViewUtilsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f82533a = new a();

    /* JADX INFO: renamed from: s9.a$a, reason: collision with other inner class name */
    public static final class PixelCopyOnPixelCopyFinishedListenerC1115a implements PixelCopy.OnPixelCopyFinishedListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ b f82534a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Bitmap f82535b;

        PixelCopyOnPixelCopyFinishedListenerC1115a(b bVar, Bitmap bitmap) {
            this.f82534a = bVar;
            this.f82535b = bitmap;
        }

        @Override // android.view.PixelCopy.OnPixelCopyFinishedListener
        public void onPixelCopyFinished(int i10) {
            if (i10 == 0) {
                this.f82534a.a(this.f82535b);
            } else {
                this.f82534a.a();
            }
        }
    }

    private a() {
    }

    public final void a(View view, Handler handler, Bitmap.Config config, b screenshotListener) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(handler, "handler");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(screenshotListener, "screenshotListener");
        if (Build.VERSION.SDK_INT < 26) {
            screenshotListener.a();
            return;
        }
        Window windowFindWindow = ViewUtilsKt.findWindow(view);
        if (windowFindWindow == null) {
            screenshotListener.a();
            return;
        }
        Rect locationInWindow = ViewUtilsKt.getLocationInWindow(view);
        try {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(locationInWindow.width(), locationInWindow.height(), config);
            Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "{\n            Bitmap.cre…ight(), config)\n        }");
            try {
                PixelCopy.request(windowFindWindow, locationInWindow, bitmapCreateBitmap, new PixelCopyOnPixelCopyFinishedListenerC1115a(screenshotListener, bitmapCreateBitmap), handler);
            } catch (Throwable unused) {
                screenshotListener.a();
            }
        } catch (Throwable unused2) {
            screenshotListener.a();
        }
    }
}
