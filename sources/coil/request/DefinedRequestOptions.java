package coil.request;

import android.graphics.Bitmap;
import androidx.lifecycle.Lifecycle;
import coil.size.Precision;
import coil.size.Scale;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;
import m.c;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class DefinedRequestOptions {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Lifecycle f5660a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final coil.size.e f5661b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Scale f5662c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final CoroutineDispatcher f5663d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final CoroutineDispatcher f5664e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final CoroutineDispatcher f5665f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final CoroutineDispatcher f5666g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final c.a f5667h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Precision f5668i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Bitmap.Config f5669j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final Boolean f5670k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final Boolean f5671l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final CachePolicy f5672m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final CachePolicy f5673n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final CachePolicy f5674o;

    public DefinedRequestOptions(@Nullable Lifecycle lifecycle, @Nullable coil.size.e eVar, @Nullable Scale scale, @Nullable CoroutineDispatcher coroutineDispatcher, @Nullable CoroutineDispatcher coroutineDispatcher2, @Nullable CoroutineDispatcher coroutineDispatcher3, @Nullable CoroutineDispatcher coroutineDispatcher4, @Nullable c.a aVar, @Nullable Precision precision, @Nullable Bitmap.Config config, @Nullable Boolean bool, @Nullable Boolean bool2, @Nullable CachePolicy cachePolicy, @Nullable CachePolicy cachePolicy2, @Nullable CachePolicy cachePolicy3) {
        this.f5660a = lifecycle;
        this.f5661b = eVar;
        this.f5662c = scale;
        this.f5663d = coroutineDispatcher;
        this.f5664e = coroutineDispatcher2;
        this.f5665f = coroutineDispatcher3;
        this.f5666g = coroutineDispatcher4;
        this.f5667h = aVar;
        this.f5668i = precision;
        this.f5669j = config;
        this.f5670k = bool;
        this.f5671l = bool2;
        this.f5672m = cachePolicy;
        this.f5673n = cachePolicy2;
        this.f5674o = cachePolicy3;
    }

    @NotNull
    public final DefinedRequestOptions copy(@Nullable Lifecycle lifecycle, @Nullable coil.size.e eVar, @Nullable Scale scale, @Nullable CoroutineDispatcher coroutineDispatcher, @Nullable CoroutineDispatcher coroutineDispatcher2, @Nullable CoroutineDispatcher coroutineDispatcher3, @Nullable CoroutineDispatcher coroutineDispatcher4, @Nullable c.a aVar, @Nullable Precision precision, @Nullable Bitmap.Config config, @Nullable Boolean bool, @Nullable Boolean bool2, @Nullable CachePolicy cachePolicy, @Nullable CachePolicy cachePolicy2, @Nullable CachePolicy cachePolicy3) {
        return new DefinedRequestOptions(lifecycle, eVar, scale, coroutineDispatcher, coroutineDispatcher2, coroutineDispatcher3, coroutineDispatcher4, aVar, precision, config, bool, bool2, cachePolicy, cachePolicy2, cachePolicy3);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof DefinedRequestOptions) {
            DefinedRequestOptions definedRequestOptions = (DefinedRequestOptions) obj;
            if (Intrinsics.areEqual(this.f5660a, definedRequestOptions.f5660a) && Intrinsics.areEqual(this.f5661b, definedRequestOptions.f5661b) && this.f5662c == definedRequestOptions.f5662c && Intrinsics.areEqual(this.f5663d, definedRequestOptions.f5663d) && Intrinsics.areEqual(this.f5664e, definedRequestOptions.f5664e) && Intrinsics.areEqual(this.f5665f, definedRequestOptions.f5665f) && Intrinsics.areEqual(this.f5666g, definedRequestOptions.f5666g) && Intrinsics.areEqual(this.f5667h, definedRequestOptions.f5667h) && this.f5668i == definedRequestOptions.f5668i && this.f5669j == definedRequestOptions.f5669j && Intrinsics.areEqual(this.f5670k, definedRequestOptions.f5670k) && Intrinsics.areEqual(this.f5671l, definedRequestOptions.f5671l) && this.f5672m == definedRequestOptions.f5672m && this.f5673n == definedRequestOptions.f5673n && this.f5674o == definedRequestOptions.f5674o) {
                return true;
            }
        }
        return false;
    }

    @Nullable
    public final Boolean getAllowHardware() {
        return this.f5670k;
    }

    @Nullable
    public final Boolean getAllowRgb565() {
        return this.f5671l;
    }

    @Nullable
    public final Bitmap.Config getBitmapConfig() {
        return this.f5669j;
    }

    @Nullable
    public final CoroutineDispatcher getDecoderDispatcher() {
        return this.f5665f;
    }

    @Nullable
    public final CachePolicy getDiskCachePolicy() {
        return this.f5673n;
    }

    @Nullable
    public final CoroutineDispatcher getFetcherDispatcher() {
        return this.f5664e;
    }

    @Nullable
    public final CoroutineDispatcher getInterceptorDispatcher() {
        return this.f5663d;
    }

    @Nullable
    public final Lifecycle getLifecycle() {
        return this.f5660a;
    }

    @Nullable
    public final CachePolicy getMemoryCachePolicy() {
        return this.f5672m;
    }

    @Nullable
    public final CachePolicy getNetworkCachePolicy() {
        return this.f5674o;
    }

    @Nullable
    public final Precision getPrecision() {
        return this.f5668i;
    }

    @Nullable
    public final Scale getScale() {
        return this.f5662c;
    }

    @Nullable
    public final coil.size.e getSizeResolver() {
        return this.f5661b;
    }

    @Nullable
    public final CoroutineDispatcher getTransformationDispatcher() {
        return this.f5666g;
    }

    @Nullable
    public final c.a getTransitionFactory() {
        return this.f5667h;
    }

    public int hashCode() {
        Lifecycle lifecycle = this.f5660a;
        int iHashCode = (lifecycle != null ? lifecycle.hashCode() : 0) * 31;
        coil.size.e eVar = this.f5661b;
        int iHashCode2 = (iHashCode + (eVar != null ? eVar.hashCode() : 0)) * 31;
        Scale scale = this.f5662c;
        int iHashCode3 = (iHashCode2 + (scale != null ? scale.hashCode() : 0)) * 31;
        CoroutineDispatcher coroutineDispatcher = this.f5663d;
        int iHashCode4 = (iHashCode3 + (coroutineDispatcher != null ? coroutineDispatcher.hashCode() : 0)) * 31;
        CoroutineDispatcher coroutineDispatcher2 = this.f5664e;
        int iHashCode5 = (iHashCode4 + (coroutineDispatcher2 != null ? coroutineDispatcher2.hashCode() : 0)) * 31;
        CoroutineDispatcher coroutineDispatcher3 = this.f5665f;
        int iHashCode6 = (iHashCode5 + (coroutineDispatcher3 != null ? coroutineDispatcher3.hashCode() : 0)) * 31;
        CoroutineDispatcher coroutineDispatcher4 = this.f5666g;
        int iHashCode7 = (iHashCode6 + (coroutineDispatcher4 != null ? coroutineDispatcher4.hashCode() : 0)) * 31;
        c.a aVar = this.f5667h;
        int iHashCode8 = (iHashCode7 + (aVar != null ? aVar.hashCode() : 0)) * 31;
        Precision precision = this.f5668i;
        int iHashCode9 = (iHashCode8 + (precision != null ? precision.hashCode() : 0)) * 31;
        Bitmap.Config config = this.f5669j;
        int iHashCode10 = (iHashCode9 + (config != null ? config.hashCode() : 0)) * 31;
        Boolean bool = this.f5670k;
        int iHashCode11 = (iHashCode10 + (bool != null ? bool.hashCode() : 0)) * 31;
        Boolean bool2 = this.f5671l;
        int iHashCode12 = (iHashCode11 + (bool2 != null ? bool2.hashCode() : 0)) * 31;
        CachePolicy cachePolicy = this.f5672m;
        int iHashCode13 = (iHashCode12 + (cachePolicy != null ? cachePolicy.hashCode() : 0)) * 31;
        CachePolicy cachePolicy2 = this.f5673n;
        int iHashCode14 = (iHashCode13 + (cachePolicy2 != null ? cachePolicy2.hashCode() : 0)) * 31;
        CachePolicy cachePolicy3 = this.f5674o;
        return iHashCode14 + (cachePolicy3 != null ? cachePolicy3.hashCode() : 0);
    }
}
