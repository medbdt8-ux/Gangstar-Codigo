package com.bumptech.glide.request;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import androidx.annotation.CheckResult;
import androidx.annotation.DrawableRes;
import androidx.annotation.FloatRange;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DecodeFormat;
import com.bumptech.glide.load.Option;
import com.bumptech.glide.load.resource.bitmap.DownsampleStrategy;
import com.google.android.material.color.utilities.Contrast;

/* JADX INFO: loaded from: classes.dex */
public class RequestOptions extends a {
    private static RequestOptions B;
    private static RequestOptions C;
    private static RequestOptions D;
    private static RequestOptions E;
    private static RequestOptions F;
    private static RequestOptions G;
    private static RequestOptions H;
    private static RequestOptions I;

    @NonNull
    @CheckResult
    public static RequestOptions bitmapTransform(@NonNull s.g gVar) {
        return (RequestOptions) new RequestOptions().transform(gVar);
    }

    @NonNull
    @CheckResult
    public static RequestOptions centerCropTransform() {
        if (F == null) {
            F = (RequestOptions) ((RequestOptions) new RequestOptions().centerCrop()).autoClone();
        }
        return F;
    }

    @NonNull
    @CheckResult
    public static RequestOptions centerInsideTransform() {
        if (E == null) {
            E = (RequestOptions) ((RequestOptions) new RequestOptions().centerInside()).autoClone();
        }
        return E;
    }

    @NonNull
    @CheckResult
    public static RequestOptions circleCropTransform() {
        if (G == null) {
            G = (RequestOptions) ((RequestOptions) new RequestOptions().circleCrop()).autoClone();
        }
        return G;
    }

    @NonNull
    @CheckResult
    public static RequestOptions decodeTypeOf(@NonNull Class<?> cls) {
        return (RequestOptions) new RequestOptions().decode(cls);
    }

    @NonNull
    @CheckResult
    public static RequestOptions diskCacheStrategyOf(@NonNull com.bumptech.glide.load.engine.h hVar) {
        return (RequestOptions) new RequestOptions().diskCacheStrategy(hVar);
    }

    @NonNull
    @CheckResult
    public static RequestOptions downsampleOf(@NonNull DownsampleStrategy downsampleStrategy) {
        return (RequestOptions) new RequestOptions().downsample(downsampleStrategy);
    }

    @NonNull
    @CheckResult
    public static RequestOptions encodeFormatOf(@NonNull Bitmap.CompressFormat compressFormat) {
        return (RequestOptions) new RequestOptions().encodeFormat(compressFormat);
    }

    @NonNull
    @CheckResult
    public static RequestOptions encodeQualityOf(@IntRange(from = 0, to = AndroidComposeViewAccessibilityDelegateCompat.SendRecurringAccessibilityEventsIntervalMillis) int i10) {
        return (RequestOptions) new RequestOptions().encodeQuality(i10);
    }

    @NonNull
    @CheckResult
    public static RequestOptions errorOf(@Nullable Drawable drawable) {
        return (RequestOptions) new RequestOptions().error(drawable);
    }

    @NonNull
    @CheckResult
    public static RequestOptions fitCenterTransform() {
        if (D == null) {
            D = (RequestOptions) ((RequestOptions) new RequestOptions().fitCenter()).autoClone();
        }
        return D;
    }

    @NonNull
    @CheckResult
    public static RequestOptions formatOf(@NonNull DecodeFormat decodeFormat) {
        return (RequestOptions) new RequestOptions().format(decodeFormat);
    }

    @NonNull
    @CheckResult
    public static RequestOptions frameOf(@IntRange(from = 0) long j10) {
        return (RequestOptions) new RequestOptions().frame(j10);
    }

    @NonNull
    @CheckResult
    public static RequestOptions noAnimation() {
        if (I == null) {
            I = (RequestOptions) ((RequestOptions) new RequestOptions().dontAnimate()).autoClone();
        }
        return I;
    }

    @NonNull
    @CheckResult
    public static RequestOptions noTransformation() {
        if (H == null) {
            H = (RequestOptions) ((RequestOptions) new RequestOptions().dontTransform()).autoClone();
        }
        return H;
    }

    @NonNull
    @CheckResult
    public static <T> RequestOptions option(@NonNull Option<T> option, @NonNull T t10) {
        return (RequestOptions) new RequestOptions().set(option, t10);
    }

    @NonNull
    @CheckResult
    public static RequestOptions overrideOf(int i10, int i11) {
        return (RequestOptions) new RequestOptions().override(i10, i11);
    }

    @NonNull
    @CheckResult
    public static RequestOptions placeholderOf(@Nullable Drawable drawable) {
        return (RequestOptions) new RequestOptions().placeholder(drawable);
    }

    @NonNull
    @CheckResult
    public static RequestOptions priorityOf(@NonNull Priority priority) {
        return (RequestOptions) new RequestOptions().priority(priority);
    }

    @NonNull
    @CheckResult
    public static RequestOptions signatureOf(@NonNull s.b bVar) {
        return (RequestOptions) new RequestOptions().signature(bVar);
    }

    @NonNull
    @CheckResult
    public static RequestOptions sizeMultiplierOf(@FloatRange(from = 0.0d, to = Contrast.RATIO_MIN) float f10) {
        return (RequestOptions) new RequestOptions().sizeMultiplier(f10);
    }

    @NonNull
    @CheckResult
    public static RequestOptions skipMemoryCacheOf(boolean z10) {
        if (z10) {
            if (B == null) {
                B = (RequestOptions) ((RequestOptions) new RequestOptions().skipMemoryCache(true)).autoClone();
            }
            return B;
        }
        if (C == null) {
            C = (RequestOptions) ((RequestOptions) new RequestOptions().skipMemoryCache(false)).autoClone();
        }
        return C;
    }

    @NonNull
    @CheckResult
    public static RequestOptions timeoutOf(@IntRange(from = 0) int i10) {
        return (RequestOptions) new RequestOptions().timeout(i10);
    }

    @Override // com.bumptech.glide.request.a
    public boolean equals(Object obj) {
        return (obj instanceof RequestOptions) && super.equals(obj);
    }

    @Override // com.bumptech.glide.request.a
    public int hashCode() {
        return super.hashCode();
    }

    @NonNull
    @CheckResult
    public static RequestOptions errorOf(@DrawableRes int i10) {
        return (RequestOptions) new RequestOptions().error(i10);
    }

    @NonNull
    @CheckResult
    public static RequestOptions overrideOf(int i10) {
        return overrideOf(i10, i10);
    }

    @NonNull
    @CheckResult
    public static RequestOptions placeholderOf(@DrawableRes int i10) {
        return (RequestOptions) new RequestOptions().placeholder(i10);
    }
}
