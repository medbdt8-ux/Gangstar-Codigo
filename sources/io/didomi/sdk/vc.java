package io.didomi.sdk;

import android.graphics.Bitmap;
import androidx.core.view.ViewCompat;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.WriterException;
import com.google.zxing.common.BitMatrix;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class vc {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final vc f68230a = new vc();

    private vc() {
    }

    @Nullable
    public final Bitmap a(@Nullable String str, int i10) throws WriterException {
        try {
            BitMatrix bitMatrixEncode = new com.google.zxing.d().encode(str, BarcodeFormat.QR_CODE, i10, i10, null);
            Intrinsics.checkNotNull(bitMatrixEncode);
            int width = bitMatrixEncode.getWidth();
            int height = bitMatrixEncode.getHeight();
            int[] iArr = new int[width * height];
            for (int i11 = 0; i11 < height; i11++) {
                int i12 = i11 * width;
                for (int i13 = 0; i13 < width; i13++) {
                    iArr[i12 + i13] = bitMatrixEncode.get(i13, i11) ? ViewCompat.MEASURED_STATE_MASK : -1;
                }
            }
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
            bitmapCreateBitmap.setPixels(iArr, 0, i10, 0, 0, width, height);
            return bitmapCreateBitmap;
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }
}
