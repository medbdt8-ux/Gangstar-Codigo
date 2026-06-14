package coil.memory;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import androidx.annotation.VisibleForTesting;
import coil.EventListener;
import coil.ImageLoader;
import coil.decode.DataSource;
import coil.decode.DecodeUtils;
import coil.intercept.EngineInterceptor;
import coil.intercept.b;
import coil.memory.MemoryCache;
import coil.request.ImageRequest;
import coil.request.Options;
import coil.request.SuccessResult;
import coil.request.g;
import coil.size.Scale;
import coil.size.Size;
import coil.size.Sizes;
import coil.size.a;
import coil.util.Bitmaps;
import coil.util.Requests;
import coil.util.Utils;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.o0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import kotlin.ranges.m;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class MemoryCacheService {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Companion f5598c = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ImageLoader f5599a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final g f5600b;

    public static final class Companion {
        public /* synthetic */ Companion(l lVar) {
            this();
        }

        @VisibleForTesting
        public static /* synthetic */ void getEXTRA_DISK_CACHE_KEY$coil_base_release$annotations() {
        }

        @VisibleForTesting
        public static /* synthetic */ void getEXTRA_IS_SAMPLED$coil_base_release$annotations() {
        }

        @VisibleForTesting
        public static /* synthetic */ void getEXTRA_TRANSFORMATION_INDEX$coil_base_release$annotations() {
        }

        @VisibleForTesting
        public static /* synthetic */ void getEXTRA_TRANSFORMATION_SIZE$coil_base_release$annotations() {
        }

        private Companion() {
        }
    }

    public MemoryCacheService(@NotNull ImageLoader imageLoader, @NotNull g gVar, @Nullable coil.util.g gVar2) {
        this.f5599a = imageLoader;
        this.f5600b = gVar;
    }

    private final String a(MemoryCache.Value value) {
        Object obj = value.getExtras().get("coil#disk_cache_key");
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }

    private final boolean b(MemoryCache.Value value) {
        Object obj = value.getExtras().get("coil#is_sampled");
        Boolean bool = obj instanceof Boolean ? (Boolean) obj : null;
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    private final boolean c(ImageRequest imageRequest, MemoryCache.Key key, MemoryCache.Value value, Size size, Scale scale) {
        boolean zB = b(value);
        if (Sizes.isOriginal(size)) {
            return !zB;
        }
        String str = key.getExtras().get("coil#transformation_size");
        if (str != null) {
            return Intrinsics.areEqual(str, size.toString());
        }
        int width = value.getBitmap().getWidth();
        int height = value.getBitmap().getHeight();
        a width2 = size.getWidth();
        int i10 = width2 instanceof a.C0125a ? ((a.C0125a) width2).f5820a : Integer.MAX_VALUE;
        a height2 = size.getHeight();
        int i11 = height2 instanceof a.C0125a ? ((a.C0125a) height2).f5820a : Integer.MAX_VALUE;
        double dComputeSizeMultiplier = DecodeUtils.computeSizeMultiplier(width, height, i10, i11, scale);
        boolean allowInexactSize = Requests.getAllowInexactSize(imageRequest);
        if (allowInexactSize) {
            double dCoerceAtMost = m.coerceAtMost(dComputeSizeMultiplier, 1.0d);
            if (Math.abs(((double) i10) - (((double) width) * dCoerceAtMost)) <= 1.0d || Math.abs(((double) i11) - (dCoerceAtMost * ((double) height))) <= 1.0d) {
                return true;
            }
        } else if ((Utils.isMinOrMax(i10) || Math.abs(i10 - width) <= 1) && (Utils.isMinOrMax(i11) || Math.abs(i11 - height) <= 1)) {
            return true;
        }
        if (dComputeSizeMultiplier == 1.0d || allowInexactSize) {
            return dComputeSizeMultiplier <= 1.0d || !zB;
        }
        return false;
    }

    @Nullable
    public final MemoryCache.Value getCacheValue(@NotNull ImageRequest imageRequest, @NotNull MemoryCache.Key key, @NotNull Size size, @NotNull Scale scale) {
        if (!imageRequest.getMemoryCachePolicy().getReadEnabled()) {
            return null;
        }
        MemoryCache memoryCache = this.f5599a.getMemoryCache();
        MemoryCache.Value value = memoryCache != null ? memoryCache.get(key) : null;
        if (value == null || !isCacheValueValid$coil_base_release(imageRequest, key, value, size, scale)) {
            return null;
        }
        return value;
    }

    @VisibleForTesting
    public final boolean isCacheValueValid$coil_base_release(@NotNull ImageRequest imageRequest, @NotNull MemoryCache.Key key, @NotNull MemoryCache.Value value, @NotNull Size size, @NotNull Scale scale) {
        if (this.f5600b.isConfigValidForHardware(imageRequest, Bitmaps.getSafeConfig(value.getBitmap()))) {
            return c(imageRequest, key, value, size, scale);
        }
        return false;
    }

    @Nullable
    public final MemoryCache.Key newCacheKey(@NotNull ImageRequest imageRequest, @NotNull Object obj, @NotNull Options options, @NotNull EventListener eventListener) {
        MemoryCache.Key memoryCacheKey = imageRequest.getMemoryCacheKey();
        if (memoryCacheKey != null) {
            return memoryCacheKey;
        }
        eventListener.keyStart(imageRequest, obj);
        String strKey = this.f5599a.getComponents().key(obj, options);
        eventListener.keyEnd(imageRequest, strKey);
        if (strKey == null) {
            return null;
        }
        List<l.a> transformations = imageRequest.getTransformations();
        Map<String, String> mapMemoryCacheKeys = imageRequest.getParameters().memoryCacheKeys();
        if (transformations.isEmpty() && mapMemoryCacheKeys.isEmpty()) {
            return new MemoryCache.Key(strKey, null, 2, null);
        }
        Map mutableMap = o0.toMutableMap(mapMemoryCacheKeys);
        if (!transformations.isEmpty()) {
            List<l.a> transformations2 = imageRequest.getTransformations();
            if (transformations2.size() > 0) {
                coil.intercept.a.a(transformations2.get(0));
                StringBuilder sb2 = new StringBuilder();
                sb2.append("coil#transformation_");
                sb2.append(0);
                throw null;
            }
            mutableMap.put("coil#transformation_size", options.getSize().toString());
        }
        return new MemoryCache.Key(strKey, mutableMap);
    }

    @NotNull
    public final SuccessResult newResult(@NotNull b.a aVar, @NotNull ImageRequest imageRequest, @NotNull MemoryCache.Key key, @NotNull MemoryCache.Value value) {
        return new SuccessResult(new BitmapDrawable(imageRequest.getContext().getResources(), value.getBitmap()), imageRequest, DataSource.MEMORY_CACHE, key, a(value), b(value), Utils.isPlaceholderCached(aVar));
    }

    public final boolean setCacheValue(@Nullable MemoryCache.Key key, @NotNull ImageRequest imageRequest, @NotNull EngineInterceptor.ExecuteResult executeResult) {
        MemoryCache memoryCache;
        Bitmap bitmap;
        if (imageRequest.getMemoryCachePolicy().getWriteEnabled() && (memoryCache = this.f5599a.getMemoryCache()) != null && key != null) {
            Drawable drawable = executeResult.getDrawable();
            BitmapDrawable bitmapDrawable = drawable instanceof BitmapDrawable ? (BitmapDrawable) drawable : null;
            if (bitmapDrawable != null && (bitmap = bitmapDrawable.getBitmap()) != null) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("coil#is_sampled", Boolean.valueOf(executeResult.isSampled()));
                String diskCacheKey = executeResult.getDiskCacheKey();
                if (diskCacheKey != null) {
                    linkedHashMap.put("coil#disk_cache_key", diskCacheKey);
                }
                memoryCache.set(key, new MemoryCache.Value(bitmap, linkedHashMap));
                return true;
            }
        }
        return false;
    }
}
