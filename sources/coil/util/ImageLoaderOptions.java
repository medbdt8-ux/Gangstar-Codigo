package coil.util;

import coil.decode.ExifOrientationPolicy;
import kotlin.jvm.internal.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class ImageLoaderOptions {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f5836a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f5837b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f5838c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f5839d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final ExifOrientationPolicy f5840e;

    public ImageLoaderOptions() {
        this(false, false, false, 0, null, 31, null);
    }

    public static /* synthetic */ ImageLoaderOptions copy$default(ImageLoaderOptions imageLoaderOptions, boolean z10, boolean z11, boolean z12, int i10, ExifOrientationPolicy exifOrientationPolicy, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z10 = imageLoaderOptions.f5836a;
        }
        if ((i11 & 2) != 0) {
            z11 = imageLoaderOptions.f5837b;
        }
        boolean z13 = z11;
        if ((i11 & 4) != 0) {
            z12 = imageLoaderOptions.f5838c;
        }
        boolean z14 = z12;
        if ((i11 & 8) != 0) {
            i10 = imageLoaderOptions.f5839d;
        }
        int i12 = i10;
        if ((i11 & 16) != 0) {
            exifOrientationPolicy = imageLoaderOptions.f5840e;
        }
        return imageLoaderOptions.copy(z10, z13, z14, i12, exifOrientationPolicy);
    }

    @NotNull
    public final ImageLoaderOptions copy(boolean z10, boolean z11, boolean z12, int i10, @NotNull ExifOrientationPolicy exifOrientationPolicy) {
        return new ImageLoaderOptions(z10, z11, z12, i10, exifOrientationPolicy);
    }

    public final boolean getAddLastModifiedToFileCacheKey() {
        return this.f5836a;
    }

    @NotNull
    public final ExifOrientationPolicy getBitmapFactoryExifOrientationPolicy() {
        return this.f5840e;
    }

    public final int getBitmapFactoryMaxParallelism() {
        return this.f5839d;
    }

    public final boolean getNetworkObserverEnabled() {
        return this.f5837b;
    }

    public final boolean getRespectCacheHeaders() {
        return this.f5838c;
    }

    public ImageLoaderOptions(boolean z10, boolean z11, boolean z12, int i10, @NotNull ExifOrientationPolicy exifOrientationPolicy) {
        this.f5836a = z10;
        this.f5837b = z11;
        this.f5838c = z12;
        this.f5839d = i10;
        this.f5840e = exifOrientationPolicy;
    }

    public /* synthetic */ ImageLoaderOptions(boolean z10, boolean z11, boolean z12, int i10, ExifOrientationPolicy exifOrientationPolicy, int i11, l lVar) {
        this((i11 & 1) != 0 ? true : z10, (i11 & 2) != 0 ? true : z11, (i11 & 4) == 0 ? z12 : true, (i11 & 8) != 0 ? 4 : i10, (i11 & 16) != 0 ? ExifOrientationPolicy.RESPECT_PERFORMANCE : exifOrientationPolicy);
    }
}
