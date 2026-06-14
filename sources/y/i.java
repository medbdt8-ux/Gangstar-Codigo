package y;

import android.graphics.ColorSpace;
import android.graphics.ImageDecoder;
import android.graphics.ImageDecoder$OnHeaderDecodedListener;
import android.graphics.ImageDecoder$OnPartialImageListener;
import android.os.Build;
import android.util.Log;
import android.util.Size;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.DecodeFormat;
import com.bumptech.glide.load.Option;
import com.bumptech.glide.load.PreferredColorSpace;
import com.bumptech.glide.load.resource.bitmap.DownsampleStrategy;
import com.bumptech.glide.load.resource.bitmap.HardwareConfigState;
import com.bumptech.glide.load.resource.bitmap.p;

/* JADX INFO: loaded from: classes.dex */
public final class i implements ImageDecoder$OnHeaderDecodedListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final HardwareConfigState f83281a = HardwareConfigState.getInstance();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f83282b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f83283c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final DecodeFormat f83284d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final DownsampleStrategy f83285e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f83286f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final PreferredColorSpace f83287g;

    class a implements ImageDecoder$OnPartialImageListener {
        a() {
        }

        public boolean onPartialImage(@NonNull ImageDecoder.DecodeException decodeException) {
            return false;
        }
    }

    public i(int i10, int i11, @NonNull s.d dVar) {
        this.f83282b = i10;
        this.f83283c = i11;
        this.f83284d = (DecodeFormat) dVar.get(p.f11020f);
        this.f83285e = (DownsampleStrategy) dVar.get(DownsampleStrategy.f10962h);
        Option option = p.f11024j;
        this.f83286f = dVar.get(option) != null && ((Boolean) dVar.get(option)).booleanValue();
        this.f83287g = (PreferredColorSpace) dVar.get(p.f11021g);
    }

    public void onHeaderDecoded(@NonNull ImageDecoder imageDecoder, @NonNull ImageDecoder.ImageInfo imageInfo, @NonNull ImageDecoder.Source source) {
        if (this.f83281a.isHardwareConfigAllowed(this.f83282b, this.f83283c, this.f83286f, false)) {
            imageDecoder.setAllocator(3);
        } else {
            imageDecoder.setAllocator(1);
        }
        if (this.f83284d == DecodeFormat.PREFER_RGB_565) {
            imageDecoder.setMemorySizePolicy(0);
        }
        imageDecoder.setOnPartialImageListener(new a());
        Size size = imageInfo.getSize();
        int width = this.f83282b;
        if (width == Integer.MIN_VALUE) {
            width = size.getWidth();
        }
        int height = this.f83283c;
        if (height == Integer.MIN_VALUE) {
            height = size.getHeight();
        }
        float scaleFactor = this.f83285e.getScaleFactor(size.getWidth(), size.getHeight(), width, height);
        int iRound = Math.round(size.getWidth() * scaleFactor);
        int iRound2 = Math.round(size.getHeight() * scaleFactor);
        if (Log.isLoggable("ImageDecoder", 2)) {
            Log.v("ImageDecoder", "Resizing from [" + size.getWidth() + "x" + size.getHeight() + "] to [" + iRound + "x" + iRound2 + "] scaleFactor: " + scaleFactor);
        }
        imageDecoder.setTargetSize(iRound, iRound2);
        PreferredColorSpace preferredColorSpace = this.f83287g;
        if (preferredColorSpace != null) {
            int i10 = Build.VERSION.SDK_INT;
            if (i10 >= 28) {
                imageDecoder.setTargetColorSpace(ColorSpace.get((preferredColorSpace == PreferredColorSpace.DISPLAY_P3 && imageInfo.getColorSpace() != null && imageInfo.getColorSpace().isWideGamut()) ? ColorSpace.Named.DISPLAY_P3 : ColorSpace.Named.SRGB));
            } else if (i10 >= 26) {
                imageDecoder.setTargetColorSpace(ColorSpace.get(ColorSpace.Named.SRGB));
            }
        }
    }
}
