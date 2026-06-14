package coil.request;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.annotation.WorkerThread;
import androidx.lifecycle.Lifecycle;
import coil.ImageLoader;
import coil.size.Scale;
import coil.size.Size;
import coil.size.a;
import coil.target.Target;
import coil.target.ViewTarget;
import coil.util.Bitmaps;
import coil.util.HardwareBitmaps;
import coil.util.Requests;
import coil.util.SystemCallbacks;
import coil.util.Utils;
import kotlin.collections.n;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Job;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ImageLoader f5789a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final SystemCallbacks f5790b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final coil.util.d f5791c;

    public g(@NotNull ImageLoader imageLoader, @NotNull SystemCallbacks systemCallbacks, @Nullable coil.util.g gVar) {
        this.f5789a = imageLoader;
        this.f5790b = systemCallbacks;
        this.f5791c = HardwareBitmaps.HardwareBitmapService(gVar);
    }

    private final boolean a(ImageRequest imageRequest, Size size) {
        return isConfigValidForHardware(imageRequest, imageRequest.getBitmapConfig()) && this.f5791c.allowHardwareMainThread(size);
    }

    private final boolean b(ImageRequest imageRequest) {
        return imageRequest.getTransformations().isEmpty() || n.contains(Utils.getVALID_TRANSFORMATION_CONFIGS(), imageRequest.getBitmapConfig());
    }

    @WorkerThread
    public final boolean allowHardwareWorkerThread(@NotNull Options options) {
        return !Bitmaps.isHardware(options.getConfig()) || this.f5791c.allowHardwareWorkerThread();
    }

    @NotNull
    public final ErrorResult errorResult(@NotNull ImageRequest imageRequest, @NotNull Throwable th) {
        Drawable error;
        if (!(th instanceof NullRequestDataException) || (error = imageRequest.getFallback()) == null) {
            error = imageRequest.getError();
        }
        return new ErrorResult(error, imageRequest, th);
    }

    public final boolean isConfigValidForHardware(@NotNull ImageRequest imageRequest, @NotNull Bitmap.Config config) {
        if (!Bitmaps.isHardware(config)) {
            return true;
        }
        if (!imageRequest.getAllowHardware()) {
            return false;
        }
        Target target = imageRequest.getTarget();
        if (target instanceof ViewTarget) {
            View view = ((ViewTarget) target).getView();
            if (view.isAttachedToWindow() && !view.isHardwareAccelerated()) {
                return false;
            }
        }
        return true;
    }

    @NotNull
    public final Options options(@NotNull ImageRequest imageRequest, @NotNull Size size) {
        Bitmap.Config bitmapConfig = (b(imageRequest) && a(imageRequest, size)) ? imageRequest.getBitmapConfig() : Bitmap.Config.ARGB_8888;
        CachePolicy networkCachePolicy = this.f5790b.isOnline() ? imageRequest.getNetworkCachePolicy() : CachePolicy.DISABLED;
        boolean z10 = imageRequest.getAllowRgb565() && imageRequest.getTransformations().isEmpty() && bitmapConfig != Bitmap.Config.ALPHA_8;
        coil.size.a width = size.getWidth();
        a.b bVar = a.b.f5821a;
        return new Options(imageRequest.getContext(), bitmapConfig, imageRequest.getColorSpace(), size, (Intrinsics.areEqual(width, bVar) || Intrinsics.areEqual(size.getHeight(), bVar)) ? Scale.FIT : imageRequest.getScale(), Requests.getAllowInexactSize(imageRequest), z10, imageRequest.getPremultipliedAlpha(), imageRequest.getDiskCacheKey(), imageRequest.getHeaders(), imageRequest.getTags(), imageRequest.getParameters(), imageRequest.getMemoryCachePolicy(), imageRequest.getDiskCachePolicy(), networkCachePolicy);
    }

    @NotNull
    public final RequestDelegate requestDelegate(@NotNull ImageRequest imageRequest, @NotNull Job job) {
        Lifecycle lifecycle = imageRequest.getLifecycle();
        Target target = imageRequest.getTarget();
        return target instanceof ViewTarget ? new ViewTargetRequestDelegate(this.f5789a, imageRequest, (ViewTarget) target, lifecycle, job) : new BaseRequestDelegate(lifecycle, job);
    }
}
