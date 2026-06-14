package com.audiomob.sdk.utility;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import androidx.core.content.ContextCompat;
import com.audiomob.sdk.R;
import com.audiomob.sdk.data.enums.InternalBannerSize;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class FallbackBitmapProvider {

    @NotNull
    public static final FallbackBitmapProvider INSTANCE = new FallbackBitmapProvider();

    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[InternalBannerSize.values().length];
            try {
                iArr[InternalBannerSize.MOBILE_LEADERBOARD.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[InternalBannerSize.MEDIUM_RECTANGLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private FallbackBitmapProvider() {
    }

    private final Bitmap drawableToBitmap(Drawable drawable) {
        Bitmap bitmapCreateBitmap;
        if (drawable == null) {
            return null;
        }
        if (drawable instanceof BitmapDrawable) {
            BitmapDrawable bitmapDrawable = (BitmapDrawable) drawable;
            if (bitmapDrawable.getBitmap() != null) {
                return bitmapDrawable.getBitmap();
            }
        }
        if (drawable.getIntrinsicWidth() <= 0 || drawable.getIntrinsicHeight() <= 0) {
            bitmapCreateBitmap = Bitmap.createBitmap(1, 1, Bitmap.Config.ARGB_8888);
            Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(width, height, config)");
        } else {
            bitmapCreateBitmap = Bitmap.createBitmap(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight(), Bitmap.Config.ARGB_8888);
            Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(width, height, config)");
        }
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
        drawable.draw(canvas);
        return bitmapCreateBitmap;
    }

    @Nullable
    public final Bitmap getFallbackBitmap(@NotNull Context context, @Nullable InternalBannerSize internalBannerSize) {
        Intrinsics.checkNotNullParameter(context, "context");
        int i10 = internalBannerSize == null ? -1 : WhenMappings.$EnumSwitchMapping$0[internalBannerSize.ordinal()];
        try {
            return drawableToBitmap(ContextCompat.getDrawable(context, i10 != 1 ? i10 != 2 ? R.drawable.fallback_banner_rectangle : R.drawable.fallback_banner_rectangle : R.drawable.fallback_banner_leaderboard));
        } catch (Exception unused) {
            return null;
        }
    }
}
