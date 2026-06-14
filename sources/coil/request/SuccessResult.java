package coil.request;

import android.graphics.drawable.Drawable;
import coil.decode.DataSource;
import coil.memory.MemoryCache;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class SuccessResult extends d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Drawable f5765a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ImageRequest f5766b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final DataSource f5767c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final MemoryCache.Key f5768d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f5769e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f5770f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f5771g;

    public /* synthetic */ SuccessResult(Drawable drawable, ImageRequest imageRequest, DataSource dataSource, MemoryCache.Key key, String str, boolean z10, boolean z11, int i10, l lVar) {
        this(drawable, imageRequest, dataSource, (i10 & 8) != 0 ? null : key, (i10 & 16) != 0 ? null : str, (i10 & 32) != 0 ? false : z10, (i10 & 64) != 0 ? false : z11);
    }

    public static /* synthetic */ SuccessResult copy$default(SuccessResult successResult, Drawable drawable, ImageRequest imageRequest, DataSource dataSource, MemoryCache.Key key, String str, boolean z10, boolean z11, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            drawable = successResult.getDrawable();
        }
        if ((i10 & 2) != 0) {
            imageRequest = successResult.getRequest();
        }
        ImageRequest imageRequest2 = imageRequest;
        if ((i10 & 4) != 0) {
            dataSource = successResult.f5767c;
        }
        DataSource dataSource2 = dataSource;
        if ((i10 & 8) != 0) {
            key = successResult.f5768d;
        }
        MemoryCache.Key key2 = key;
        if ((i10 & 16) != 0) {
            str = successResult.f5769e;
        }
        String str2 = str;
        if ((i10 & 32) != 0) {
            z10 = successResult.f5770f;
        }
        boolean z12 = z10;
        if ((i10 & 64) != 0) {
            z11 = successResult.f5771g;
        }
        return successResult.copy(drawable, imageRequest2, dataSource2, key2, str2, z12, z11);
    }

    @NotNull
    public final SuccessResult copy(@NotNull Drawable drawable, @NotNull ImageRequest imageRequest, @NotNull DataSource dataSource, @Nullable MemoryCache.Key key, @Nullable String str, boolean z10, boolean z11) {
        return new SuccessResult(drawable, imageRequest, dataSource, key, str, z10, z11);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof SuccessResult) {
            SuccessResult successResult = (SuccessResult) obj;
            if (Intrinsics.areEqual(getDrawable(), successResult.getDrawable()) && Intrinsics.areEqual(getRequest(), successResult.getRequest()) && this.f5767c == successResult.f5767c && Intrinsics.areEqual(this.f5768d, successResult.f5768d) && Intrinsics.areEqual(this.f5769e, successResult.f5769e) && this.f5770f == successResult.f5770f && this.f5771g == successResult.f5771g) {
                return true;
            }
        }
        return false;
    }

    @NotNull
    public final DataSource getDataSource() {
        return this.f5767c;
    }

    @Nullable
    public final String getDiskCacheKey() {
        return this.f5769e;
    }

    @Override // coil.request.d
    @NotNull
    public Drawable getDrawable() {
        return this.f5765a;
    }

    @Nullable
    public final MemoryCache.Key getMemoryCacheKey() {
        return this.f5768d;
    }

    @Override // coil.request.d
    @NotNull
    public ImageRequest getRequest() {
        return this.f5766b;
    }

    public int hashCode() {
        int iHashCode = ((((getDrawable().hashCode() * 31) + getRequest().hashCode()) * 31) + this.f5767c.hashCode()) * 31;
        MemoryCache.Key key = this.f5768d;
        int iHashCode2 = (iHashCode + (key != null ? key.hashCode() : 0)) * 31;
        String str = this.f5769e;
        return ((((iHashCode2 + (str != null ? str.hashCode() : 0)) * 31) + Boolean.hashCode(this.f5770f)) * 31) + Boolean.hashCode(this.f5771g);
    }

    public final boolean isPlaceholderCached() {
        return this.f5771g;
    }

    public final boolean isSampled() {
        return this.f5770f;
    }

    public SuccessResult(@NotNull Drawable drawable, @NotNull ImageRequest imageRequest, @NotNull DataSource dataSource, @Nullable MemoryCache.Key key, @Nullable String str, boolean z10, boolean z11) {
        super(null);
        this.f5765a = drawable;
        this.f5766b = imageRequest;
        this.f5767c = dataSource;
        this.f5768d = key;
        this.f5769e = str;
        this.f5770f = z10;
        this.f5771g = z11;
    }
}
