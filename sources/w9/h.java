package w9;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import io.bidmachine.util.ImageUtilsKt;
import io.bidmachine.util.UtilsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h f83167a = new h();

    private h() {
    }

    @Nullable
    public final Drawable convertToRepeatedDrawable(@NotNull Context context, @Nullable String str) {
        byte[] bArrDecodeBase64;
        Bitmap bitmapDecodeBytesToBitmapSafely$default;
        BitmapDrawable bitmapDrawable;
        Intrinsics.checkNotNullParameter(context, "context");
        if (str == null) {
            return null;
        }
        try {
            String strNotEmptyOrNull = UtilsKt.notEmptyOrNull(str);
            if (strNotEmptyOrNull == null || (bArrDecodeBase64 = UtilsKt.decodeBase64(strNotEmptyOrNull, 0)) == null || (bitmapDecodeBytesToBitmapSafely$default = ImageUtilsKt.decodeBytesToBitmapSafely$default(bArrDecodeBase64, null, 1, null)) == null || (bitmapDrawable = ImageUtilsKt.toBitmapDrawable(bitmapDecodeBytesToBitmapSafely$default, context)) == null) {
                return null;
            }
            Shader.TileMode tileMode = Shader.TileMode.REPEAT;
            bitmapDrawable.setTileModeXY(tileMode, tileMode);
            return bitmapDrawable;
        } catch (Throwable unused) {
            return null;
        }
    }
}
