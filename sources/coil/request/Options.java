package coil.request;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import android.os.Build;
import coil.size.Scale;
import coil.size.Size;
import coil.util.Utils;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import okhttp3.Headers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class Options {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f5744a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Bitmap.Config f5745b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ColorSpace f5746c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Size f5747d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Scale f5748e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f5749f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f5750g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final boolean f5751h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final String f5752i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Headers f5753j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final Tags f5754k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final Parameters f5755l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final CachePolicy f5756m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final CachePolicy f5757n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final CachePolicy f5758o;

    public Options(@NotNull Context context, @NotNull Bitmap.Config config, @Nullable ColorSpace colorSpace, @NotNull Size size, @NotNull Scale scale, boolean z10, boolean z11, boolean z12, @Nullable String str, @NotNull Headers headers, @NotNull Tags tags, @NotNull Parameters parameters, @NotNull CachePolicy cachePolicy, @NotNull CachePolicy cachePolicy2, @NotNull CachePolicy cachePolicy3) {
        this.f5744a = context;
        this.f5745b = config;
        this.f5746c = colorSpace;
        this.f5747d = size;
        this.f5748e = scale;
        this.f5749f = z10;
        this.f5750g = z11;
        this.f5751h = z12;
        this.f5752i = str;
        this.f5753j = headers;
        this.f5754k = tags;
        this.f5755l = parameters;
        this.f5756m = cachePolicy;
        this.f5757n = cachePolicy2;
        this.f5758o = cachePolicy3;
    }

    @NotNull
    public final Options copy(@NotNull Context context, @NotNull Bitmap.Config config, @Nullable ColorSpace colorSpace, @NotNull Size size, @NotNull Scale scale, boolean z10, boolean z11, boolean z12, @Nullable String str, @NotNull Headers headers, @NotNull Tags tags, @NotNull Parameters parameters, @NotNull CachePolicy cachePolicy, @NotNull CachePolicy cachePolicy2, @NotNull CachePolicy cachePolicy3) {
        return new Options(context, config, colorSpace, size, scale, z10, z11, z12, str, headers, tags, parameters, cachePolicy, cachePolicy2, cachePolicy3);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Options) {
            Options options = (Options) obj;
            if (Intrinsics.areEqual(this.f5744a, options.f5744a) && this.f5745b == options.f5745b && ((Build.VERSION.SDK_INT < 26 || Intrinsics.areEqual(this.f5746c, options.f5746c)) && Intrinsics.areEqual(this.f5747d, options.f5747d) && this.f5748e == options.f5748e && this.f5749f == options.f5749f && this.f5750g == options.f5750g && this.f5751h == options.f5751h && Intrinsics.areEqual(this.f5752i, options.f5752i) && Intrinsics.areEqual(this.f5753j, options.f5753j) && Intrinsics.areEqual(this.f5754k, options.f5754k) && Intrinsics.areEqual(this.f5755l, options.f5755l) && this.f5756m == options.f5756m && this.f5757n == options.f5757n && this.f5758o == options.f5758o)) {
                return true;
            }
        }
        return false;
    }

    public final boolean getAllowInexactSize() {
        return this.f5749f;
    }

    public final boolean getAllowRgb565() {
        return this.f5750g;
    }

    @Nullable
    public final ColorSpace getColorSpace() {
        return this.f5746c;
    }

    @NotNull
    public final Bitmap.Config getConfig() {
        return this.f5745b;
    }

    @NotNull
    public final Context getContext() {
        return this.f5744a;
    }

    @Nullable
    public final String getDiskCacheKey() {
        return this.f5752i;
    }

    @NotNull
    public final CachePolicy getDiskCachePolicy() {
        return this.f5757n;
    }

    @NotNull
    public final Headers getHeaders() {
        return this.f5753j;
    }

    @NotNull
    public final CachePolicy getMemoryCachePolicy() {
        return this.f5756m;
    }

    @NotNull
    public final CachePolicy getNetworkCachePolicy() {
        return this.f5758o;
    }

    @NotNull
    public final Parameters getParameters() {
        return this.f5755l;
    }

    public final boolean getPremultipliedAlpha() {
        return this.f5751h;
    }

    @NotNull
    public final Scale getScale() {
        return this.f5748e;
    }

    @NotNull
    public final Size getSize() {
        return this.f5747d;
    }

    @NotNull
    public final Tags getTags() {
        return this.f5754k;
    }

    public int hashCode() {
        int iHashCode = ((this.f5744a.hashCode() * 31) + this.f5745b.hashCode()) * 31;
        ColorSpace colorSpace = this.f5746c;
        int iHashCode2 = (((((((((((iHashCode + (colorSpace != null ? colorSpace.hashCode() : 0)) * 31) + this.f5747d.hashCode()) * 31) + this.f5748e.hashCode()) * 31) + Boolean.hashCode(this.f5749f)) * 31) + Boolean.hashCode(this.f5750g)) * 31) + Boolean.hashCode(this.f5751h)) * 31;
        String str = this.f5752i;
        return ((((((((((((iHashCode2 + (str != null ? str.hashCode() : 0)) * 31) + this.f5753j.hashCode()) * 31) + this.f5754k.hashCode()) * 31) + this.f5755l.hashCode()) * 31) + this.f5756m.hashCode()) * 31) + this.f5757n.hashCode()) * 31) + this.f5758o.hashCode();
    }

    public /* synthetic */ Options(Context context, Bitmap.Config config, ColorSpace colorSpace, Size size, Scale scale, boolean z10, boolean z11, boolean z12, String str, Headers headers, Tags tags, Parameters parameters, CachePolicy cachePolicy, CachePolicy cachePolicy2, CachePolicy cachePolicy3, int i10, l lVar) {
        this(context, (i10 & 2) != 0 ? Bitmap.Config.ARGB_8888 : config, (i10 & 4) != 0 ? Utils.getNULL_COLOR_SPACE() : colorSpace, (i10 & 8) != 0 ? Size.f5813d : size, (i10 & 16) != 0 ? Scale.FIT : scale, (i10 & 32) != 0 ? false : z10, (i10 & 64) == 0 ? z11 : false, (i10 & 128) != 0 ? true : z12, (i10 & 256) != 0 ? null : str, (i10 & 512) != 0 ? Utils.getEMPTY_HEADERS() : headers, (i10 & 1024) != 0 ? Tags.f5773c : tags, (i10 & 2048) != 0 ? Parameters.f5760c : parameters, (i10 & 4096) != 0 ? CachePolicy.ENABLED : cachePolicy, (i10 & 8192) != 0 ? CachePolicy.ENABLED : cachePolicy2, (i10 & 16384) != 0 ? CachePolicy.ENABLED : cachePolicy3);
    }
}
