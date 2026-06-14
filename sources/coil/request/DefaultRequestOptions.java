package coil.request;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import coil.size.Precision;
import coil.util.Utils;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.Dispatchers;
import m.c;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class DefaultRequestOptions {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final CoroutineDispatcher f5645a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final CoroutineDispatcher f5646b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final CoroutineDispatcher f5647c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final CoroutineDispatcher f5648d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final c.a f5649e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Precision f5650f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Bitmap.Config f5651g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final boolean f5652h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final boolean f5653i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Drawable f5654j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final Drawable f5655k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final Drawable f5656l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final CachePolicy f5657m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final CachePolicy f5658n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final CachePolicy f5659o;

    public DefaultRequestOptions() {
        this(null, null, null, null, null, null, null, false, false, null, null, null, null, null, null, 32767, null);
    }

    @NotNull
    public final DefaultRequestOptions copy(@NotNull CoroutineDispatcher coroutineDispatcher, @NotNull CoroutineDispatcher coroutineDispatcher2, @NotNull CoroutineDispatcher coroutineDispatcher3, @NotNull CoroutineDispatcher coroutineDispatcher4, @NotNull c.a aVar, @NotNull Precision precision, @NotNull Bitmap.Config config, boolean z10, boolean z11, @Nullable Drawable drawable, @Nullable Drawable drawable2, @Nullable Drawable drawable3, @NotNull CachePolicy cachePolicy, @NotNull CachePolicy cachePolicy2, @NotNull CachePolicy cachePolicy3) {
        return new DefaultRequestOptions(coroutineDispatcher, coroutineDispatcher2, coroutineDispatcher3, coroutineDispatcher4, aVar, precision, config, z10, z11, drawable, drawable2, drawable3, cachePolicy, cachePolicy2, cachePolicy3);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof DefaultRequestOptions) {
            DefaultRequestOptions defaultRequestOptions = (DefaultRequestOptions) obj;
            if (Intrinsics.areEqual(this.f5645a, defaultRequestOptions.f5645a) && Intrinsics.areEqual(this.f5646b, defaultRequestOptions.f5646b) && Intrinsics.areEqual(this.f5647c, defaultRequestOptions.f5647c) && Intrinsics.areEqual(this.f5648d, defaultRequestOptions.f5648d) && Intrinsics.areEqual(this.f5649e, defaultRequestOptions.f5649e) && this.f5650f == defaultRequestOptions.f5650f && this.f5651g == defaultRequestOptions.f5651g && this.f5652h == defaultRequestOptions.f5652h && this.f5653i == defaultRequestOptions.f5653i && Intrinsics.areEqual(this.f5654j, defaultRequestOptions.f5654j) && Intrinsics.areEqual(this.f5655k, defaultRequestOptions.f5655k) && Intrinsics.areEqual(this.f5656l, defaultRequestOptions.f5656l) && this.f5657m == defaultRequestOptions.f5657m && this.f5658n == defaultRequestOptions.f5658n && this.f5659o == defaultRequestOptions.f5659o) {
                return true;
            }
        }
        return false;
    }

    public final boolean getAllowHardware() {
        return this.f5652h;
    }

    public final boolean getAllowRgb565() {
        return this.f5653i;
    }

    @NotNull
    public final Bitmap.Config getBitmapConfig() {
        return this.f5651g;
    }

    @NotNull
    public final CoroutineDispatcher getDecoderDispatcher() {
        return this.f5647c;
    }

    @NotNull
    public final CachePolicy getDiskCachePolicy() {
        return this.f5658n;
    }

    @Nullable
    public final Drawable getError() {
        return this.f5655k;
    }

    @Nullable
    public final Drawable getFallback() {
        return this.f5656l;
    }

    @NotNull
    public final CoroutineDispatcher getFetcherDispatcher() {
        return this.f5646b;
    }

    @NotNull
    public final CoroutineDispatcher getInterceptorDispatcher() {
        return this.f5645a;
    }

    @NotNull
    public final CachePolicy getMemoryCachePolicy() {
        return this.f5657m;
    }

    @NotNull
    public final CachePolicy getNetworkCachePolicy() {
        return this.f5659o;
    }

    @Nullable
    public final Drawable getPlaceholder() {
        return this.f5654j;
    }

    @NotNull
    public final Precision getPrecision() {
        return this.f5650f;
    }

    @NotNull
    public final CoroutineDispatcher getTransformationDispatcher() {
        return this.f5648d;
    }

    @NotNull
    public final c.a getTransitionFactory() {
        return this.f5649e;
    }

    public int hashCode() {
        int iHashCode = ((((((((((((((((this.f5645a.hashCode() * 31) + this.f5646b.hashCode()) * 31) + this.f5647c.hashCode()) * 31) + this.f5648d.hashCode()) * 31) + this.f5649e.hashCode()) * 31) + this.f5650f.hashCode()) * 31) + this.f5651g.hashCode()) * 31) + Boolean.hashCode(this.f5652h)) * 31) + Boolean.hashCode(this.f5653i)) * 31;
        Drawable drawable = this.f5654j;
        int iHashCode2 = (iHashCode + (drawable != null ? drawable.hashCode() : 0)) * 31;
        Drawable drawable2 = this.f5655k;
        int iHashCode3 = (iHashCode2 + (drawable2 != null ? drawable2.hashCode() : 0)) * 31;
        Drawable drawable3 = this.f5656l;
        return ((((((iHashCode3 + (drawable3 != null ? drawable3.hashCode() : 0)) * 31) + this.f5657m.hashCode()) * 31) + this.f5658n.hashCode()) * 31) + this.f5659o.hashCode();
    }

    public DefaultRequestOptions(@NotNull CoroutineDispatcher coroutineDispatcher, @NotNull CoroutineDispatcher coroutineDispatcher2, @NotNull CoroutineDispatcher coroutineDispatcher3, @NotNull CoroutineDispatcher coroutineDispatcher4, @NotNull c.a aVar, @NotNull Precision precision, @NotNull Bitmap.Config config, boolean z10, boolean z11, @Nullable Drawable drawable, @Nullable Drawable drawable2, @Nullable Drawable drawable3, @NotNull CachePolicy cachePolicy, @NotNull CachePolicy cachePolicy2, @NotNull CachePolicy cachePolicy3) {
        this.f5645a = coroutineDispatcher;
        this.f5646b = coroutineDispatcher2;
        this.f5647c = coroutineDispatcher3;
        this.f5648d = coroutineDispatcher4;
        this.f5649e = aVar;
        this.f5650f = precision;
        this.f5651g = config;
        this.f5652h = z10;
        this.f5653i = z11;
        this.f5654j = drawable;
        this.f5655k = drawable2;
        this.f5656l = drawable3;
        this.f5657m = cachePolicy;
        this.f5658n = cachePolicy2;
        this.f5659o = cachePolicy3;
    }

    public /* synthetic */ DefaultRequestOptions(CoroutineDispatcher coroutineDispatcher, CoroutineDispatcher coroutineDispatcher2, CoroutineDispatcher coroutineDispatcher3, CoroutineDispatcher coroutineDispatcher4, c.a aVar, Precision precision, Bitmap.Config config, boolean z10, boolean z11, Drawable drawable, Drawable drawable2, Drawable drawable3, CachePolicy cachePolicy, CachePolicy cachePolicy2, CachePolicy cachePolicy3, int i10, l lVar) {
        this((i10 & 1) != 0 ? Dispatchers.getMain().getImmediate() : coroutineDispatcher, (i10 & 2) != 0 ? Dispatchers.getIO() : coroutineDispatcher2, (i10 & 4) != 0 ? Dispatchers.getIO() : coroutineDispatcher3, (i10 & 8) != 0 ? Dispatchers.getIO() : coroutineDispatcher4, (i10 & 16) != 0 ? c.a.f79869b : aVar, (i10 & 32) != 0 ? Precision.AUTOMATIC : precision, (i10 & 64) != 0 ? Utils.getDEFAULT_BITMAP_CONFIG() : config, (i10 & 128) != 0 ? true : z10, (i10 & 256) != 0 ? false : z11, (i10 & 512) != 0 ? null : drawable, (i10 & 1024) != 0 ? null : drawable2, (i10 & 2048) == 0 ? drawable3 : null, (i10 & 4096) != 0 ? CachePolicy.ENABLED : cachePolicy, (i10 & 8192) != 0 ? CachePolicy.ENABLED : cachePolicy2, (i10 & 16384) != 0 ? CachePolicy.ENABLED : cachePolicy3);
    }
}
