package coil;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import androidx.annotation.DrawableRes;
import androidx.annotation.FloatRange;
import coil.ComponentRegistry;
import coil.EventListener;
import coil.decode.ExifOrientationPolicy;
import coil.disk.DiskCache;
import coil.memory.MemoryCache;
import coil.request.CachePolicy;
import coil.request.DefaultRequestOptions;
import coil.request.ImageRequest;
import coil.request.d;
import coil.size.Precision;
import coil.util.Contexts;
import coil.util.ImageLoaderOptions;
import coil.util.Requests;
import coil.util.Utils;
import coil.util.h;
import com.google.android.material.color.utilities.Contrast;
import kotlin.KotlinNothingValueException;
import kotlin.f;
import kotlin.g;
import kotlinx.coroutines.CoroutineDispatcher;
import m.a;
import m.c;
import oc.l;
import okhttp3.OkHttpClient;
import okhttp3.c;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public interface ImageLoader {

    public static final class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f5317a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private DefaultRequestOptions f5318b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private f f5319c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private f f5320d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private f f5321e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private EventListener.Factory f5322f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private ComponentRegistry f5323g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private ImageLoaderOptions f5324h;

        static final class a implements EventListener.Factory {

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ EventListener f5325c;

            a(EventListener eventListener) {
                this.f5325c = eventListener;
            }

            @Override // coil.EventListener.Factory
            @NotNull
            public final EventListener create(@NotNull ImageRequest imageRequest) {
                return this.f5325c;
            }
        }

        public Builder(@NotNull Context context) {
            this.f5317a = context.getApplicationContext();
            this.f5318b = Requests.getDEFAULT_REQUEST_OPTIONS();
            this.f5319c = null;
            this.f5320d = null;
            this.f5321e = null;
            this.f5322f = null;
            this.f5323g = null;
            this.f5324h = new ImageLoaderOptions(false, false, false, 0, null, 31, null);
        }

        @NotNull
        public final Builder addLastModifiedToFileCacheKey(boolean z10) {
            this.f5324h = ImageLoaderOptions.copy$default(this.f5324h, z10, false, false, 0, null, 30, null);
            return this;
        }

        @NotNull
        public final Builder allowHardware(boolean z10) {
            DefaultRequestOptions defaultRequestOptions = this.f5318b;
            this.f5318b = defaultRequestOptions.copy((32639 & 1) != 0 ? defaultRequestOptions.f5645a : null, (32639 & 2) != 0 ? defaultRequestOptions.f5646b : null, (32639 & 4) != 0 ? defaultRequestOptions.f5647c : null, (32639 & 8) != 0 ? defaultRequestOptions.f5648d : null, (32639 & 16) != 0 ? defaultRequestOptions.f5649e : null, (32639 & 32) != 0 ? defaultRequestOptions.f5650f : null, (32639 & 64) != 0 ? defaultRequestOptions.f5651g : null, (32639 & 128) != 0 ? defaultRequestOptions.f5652h : z10, (32639 & 256) != 0 ? defaultRequestOptions.f5653i : false, (32639 & 512) != 0 ? defaultRequestOptions.f5654j : null, (32639 & 1024) != 0 ? defaultRequestOptions.f5655k : null, (32639 & 2048) != 0 ? defaultRequestOptions.f5656l : null, (32639 & 4096) != 0 ? defaultRequestOptions.f5657m : null, (32639 & 8192) != 0 ? defaultRequestOptions.f5658n : null, (32639 & 16384) != 0 ? defaultRequestOptions.f5659o : null);
            return this;
        }

        @NotNull
        public final Builder allowRgb565(boolean z10) {
            DefaultRequestOptions defaultRequestOptions = this.f5318b;
            this.f5318b = defaultRequestOptions.copy((32639 & 1) != 0 ? defaultRequestOptions.f5645a : null, (32639 & 2) != 0 ? defaultRequestOptions.f5646b : null, (32639 & 4) != 0 ? defaultRequestOptions.f5647c : null, (32639 & 8) != 0 ? defaultRequestOptions.f5648d : null, (32639 & 16) != 0 ? defaultRequestOptions.f5649e : null, (32639 & 32) != 0 ? defaultRequestOptions.f5650f : null, (32639 & 64) != 0 ? defaultRequestOptions.f5651g : null, (32639 & 128) != 0 ? defaultRequestOptions.f5652h : false, (32639 & 256) != 0 ? defaultRequestOptions.f5653i : z10, (32639 & 512) != 0 ? defaultRequestOptions.f5654j : null, (32639 & 1024) != 0 ? defaultRequestOptions.f5655k : null, (32639 & 2048) != 0 ? defaultRequestOptions.f5656l : null, (32639 & 4096) != 0 ? defaultRequestOptions.f5657m : null, (32639 & 8192) != 0 ? defaultRequestOptions.f5658n : null, (32639 & 16384) != 0 ? defaultRequestOptions.f5659o : null);
            return this;
        }

        @NotNull
        public final Builder availableMemoryPercentage(@FloatRange(from = 0.0d, to = Contrast.RATIO_MIN) double d10) {
            Utils.unsupported();
            throw new KotlinNothingValueException();
        }

        @NotNull
        public final Builder bitmapConfig(@NotNull Bitmap.Config config) {
            DefaultRequestOptions defaultRequestOptions = this.f5318b;
            this.f5318b = defaultRequestOptions.copy((32639 & 1) != 0 ? defaultRequestOptions.f5645a : null, (32639 & 2) != 0 ? defaultRequestOptions.f5646b : null, (32639 & 4) != 0 ? defaultRequestOptions.f5647c : null, (32639 & 8) != 0 ? defaultRequestOptions.f5648d : null, (32639 & 16) != 0 ? defaultRequestOptions.f5649e : null, (32639 & 32) != 0 ? defaultRequestOptions.f5650f : null, (32639 & 64) != 0 ? defaultRequestOptions.f5651g : config, (32639 & 128) != 0 ? defaultRequestOptions.f5652h : false, (32639 & 256) != 0 ? defaultRequestOptions.f5653i : false, (32639 & 512) != 0 ? defaultRequestOptions.f5654j : null, (32639 & 1024) != 0 ? defaultRequestOptions.f5655k : null, (32639 & 2048) != 0 ? defaultRequestOptions.f5656l : null, (32639 & 4096) != 0 ? defaultRequestOptions.f5657m : null, (32639 & 8192) != 0 ? defaultRequestOptions.f5658n : null, (32639 & 16384) != 0 ? defaultRequestOptions.f5659o : null);
            return this;
        }

        @NotNull
        public final Builder bitmapFactoryExifOrientationPolicy(@NotNull ExifOrientationPolicy exifOrientationPolicy) {
            this.f5324h = ImageLoaderOptions.copy$default(this.f5324h, false, false, false, 0, exifOrientationPolicy, 15, null);
            return this;
        }

        @NotNull
        public final Builder bitmapFactoryMaxParallelism(int i10) {
            if (i10 <= 0) {
                throw new IllegalArgumentException("maxParallelism must be > 0.");
            }
            this.f5324h = ImageLoaderOptions.copy$default(this.f5324h, false, false, false, i10, null, 23, null);
            return this;
        }

        @NotNull
        public final ImageLoader build() {
            Context context = this.f5317a;
            DefaultRequestOptions defaultRequestOptions = this.f5318b;
            f fVarLazy = this.f5319c;
            if (fVarLazy == null) {
                fVarLazy = g.lazy(new oc.a() { // from class: coil.ImageLoader$Builder$build$1
                    {
                        super(0);
                    }

                    @Override // oc.a
                    @NotNull
                    public final MemoryCache invoke() {
                        return new MemoryCache.a(this.this$0.f5317a).build();
                    }
                });
            }
            f fVar = fVarLazy;
            f fVarLazy2 = this.f5320d;
            if (fVarLazy2 == null) {
                fVarLazy2 = g.lazy(new oc.a() { // from class: coil.ImageLoader$Builder$build$2
                    {
                        super(0);
                    }

                    @Override // oc.a
                    @NotNull
                    public final DiskCache invoke() {
                        return h.f5861a.get(this.this$0.f5317a);
                    }
                });
            }
            f fVar2 = fVarLazy2;
            f fVarLazy3 = this.f5321e;
            if (fVarLazy3 == null) {
                fVarLazy3 = g.lazy(new oc.a() { // from class: coil.ImageLoader$Builder$build$3
                    @Override // oc.a
                    @NotNull
                    public final OkHttpClient invoke() {
                        return new OkHttpClient();
                    }
                });
            }
            f fVar3 = fVarLazy3;
            EventListener.Factory factory = this.f5322f;
            if (factory == null) {
                factory = EventListener.Factory.f5314b;
            }
            EventListener.Factory factory2 = factory;
            ComponentRegistry componentRegistry = this.f5323g;
            if (componentRegistry == null) {
                componentRegistry = new ComponentRegistry();
            }
            return new RealImageLoader(context, defaultRequestOptions, fVar, fVar2, fVar3, factory2, componentRegistry, this.f5324h, null);
        }

        @NotNull
        public final Builder callFactory(@NotNull c.a aVar) {
            this.f5321e = g.lazyOf(aVar);
            return this;
        }

        public final /* synthetic */ Builder componentRegistry(l lVar) {
            Utils.unsupported();
            throw new KotlinNothingValueException();
        }

        public final /* synthetic */ Builder components(l lVar) {
            ComponentRegistry.a aVar = new ComponentRegistry.a();
            lVar.invoke(aVar);
            return components(aVar.build());
        }

        @NotNull
        public final Builder crossfade(boolean z10) {
            return crossfade(z10 ? 100 : 0);
        }

        @NotNull
        public final Builder decoderDispatcher(@NotNull CoroutineDispatcher coroutineDispatcher) {
            DefaultRequestOptions defaultRequestOptions = this.f5318b;
            this.f5318b = defaultRequestOptions.copy((32639 & 1) != 0 ? defaultRequestOptions.f5645a : null, (32639 & 2) != 0 ? defaultRequestOptions.f5646b : null, (32639 & 4) != 0 ? defaultRequestOptions.f5647c : coroutineDispatcher, (32639 & 8) != 0 ? defaultRequestOptions.f5648d : null, (32639 & 16) != 0 ? defaultRequestOptions.f5649e : null, (32639 & 32) != 0 ? defaultRequestOptions.f5650f : null, (32639 & 64) != 0 ? defaultRequestOptions.f5651g : null, (32639 & 128) != 0 ? defaultRequestOptions.f5652h : false, (32639 & 256) != 0 ? defaultRequestOptions.f5653i : false, (32639 & 512) != 0 ? defaultRequestOptions.f5654j : null, (32639 & 1024) != 0 ? defaultRequestOptions.f5655k : null, (32639 & 2048) != 0 ? defaultRequestOptions.f5656l : null, (32639 & 4096) != 0 ? defaultRequestOptions.f5657m : null, (32639 & 8192) != 0 ? defaultRequestOptions.f5658n : null, (32639 & 16384) != 0 ? defaultRequestOptions.f5659o : null);
            return this;
        }

        @NotNull
        public final Builder diskCache(@Nullable DiskCache diskCache) {
            this.f5320d = g.lazyOf(diskCache);
            return this;
        }

        @NotNull
        public final Builder diskCachePolicy(@NotNull CachePolicy cachePolicy) {
            DefaultRequestOptions defaultRequestOptions = this.f5318b;
            this.f5318b = defaultRequestOptions.copy((32639 & 1) != 0 ? defaultRequestOptions.f5645a : null, (32639 & 2) != 0 ? defaultRequestOptions.f5646b : null, (32639 & 4) != 0 ? defaultRequestOptions.f5647c : null, (32639 & 8) != 0 ? defaultRequestOptions.f5648d : null, (32639 & 16) != 0 ? defaultRequestOptions.f5649e : null, (32639 & 32) != 0 ? defaultRequestOptions.f5650f : null, (32639 & 64) != 0 ? defaultRequestOptions.f5651g : null, (32639 & 128) != 0 ? defaultRequestOptions.f5652h : false, (32639 & 256) != 0 ? defaultRequestOptions.f5653i : false, (32639 & 512) != 0 ? defaultRequestOptions.f5654j : null, (32639 & 1024) != 0 ? defaultRequestOptions.f5655k : null, (32639 & 2048) != 0 ? defaultRequestOptions.f5656l : null, (32639 & 4096) != 0 ? defaultRequestOptions.f5657m : null, (32639 & 8192) != 0 ? defaultRequestOptions.f5658n : cachePolicy, (32639 & 16384) != 0 ? defaultRequestOptions.f5659o : null);
            return this;
        }

        @NotNull
        public final Builder dispatcher(@NotNull CoroutineDispatcher coroutineDispatcher) {
            DefaultRequestOptions defaultRequestOptions = this.f5318b;
            this.f5318b = defaultRequestOptions.copy((32639 & 1) != 0 ? defaultRequestOptions.f5645a : null, (32639 & 2) != 0 ? defaultRequestOptions.f5646b : coroutineDispatcher, (32639 & 4) != 0 ? defaultRequestOptions.f5647c : coroutineDispatcher, (32639 & 8) != 0 ? defaultRequestOptions.f5648d : coroutineDispatcher, (32639 & 16) != 0 ? defaultRequestOptions.f5649e : null, (32639 & 32) != 0 ? defaultRequestOptions.f5650f : null, (32639 & 64) != 0 ? defaultRequestOptions.f5651g : null, (32639 & 128) != 0 ? defaultRequestOptions.f5652h : false, (32639 & 256) != 0 ? defaultRequestOptions.f5653i : false, (32639 & 512) != 0 ? defaultRequestOptions.f5654j : null, (32639 & 1024) != 0 ? defaultRequestOptions.f5655k : null, (32639 & 2048) != 0 ? defaultRequestOptions.f5656l : null, (32639 & 4096) != 0 ? defaultRequestOptions.f5657m : null, (32639 & 8192) != 0 ? defaultRequestOptions.f5658n : null, (32639 & 16384) != 0 ? defaultRequestOptions.f5659o : null);
            return this;
        }

        @NotNull
        public final Builder error(@DrawableRes int i10) {
            return error(Contexts.getDrawableCompat(this.f5317a, i10));
        }

        @NotNull
        public final Builder eventListener(@NotNull EventListener eventListener) {
            return eventListenerFactory(new a(eventListener));
        }

        @NotNull
        public final Builder eventListenerFactory(@NotNull EventListener.Factory factory) {
            this.f5322f = factory;
            return this;
        }

        @NotNull
        public final Builder fallback(@DrawableRes int i10) {
            return fallback(Contexts.getDrawableCompat(this.f5317a, i10));
        }

        @NotNull
        public final Builder fetcherDispatcher(@NotNull CoroutineDispatcher coroutineDispatcher) {
            DefaultRequestOptions defaultRequestOptions = this.f5318b;
            this.f5318b = defaultRequestOptions.copy((32639 & 1) != 0 ? defaultRequestOptions.f5645a : null, (32639 & 2) != 0 ? defaultRequestOptions.f5646b : coroutineDispatcher, (32639 & 4) != 0 ? defaultRequestOptions.f5647c : null, (32639 & 8) != 0 ? defaultRequestOptions.f5648d : null, (32639 & 16) != 0 ? defaultRequestOptions.f5649e : null, (32639 & 32) != 0 ? defaultRequestOptions.f5650f : null, (32639 & 64) != 0 ? defaultRequestOptions.f5651g : null, (32639 & 128) != 0 ? defaultRequestOptions.f5652h : false, (32639 & 256) != 0 ? defaultRequestOptions.f5653i : false, (32639 & 512) != 0 ? defaultRequestOptions.f5654j : null, (32639 & 1024) != 0 ? defaultRequestOptions.f5655k : null, (32639 & 2048) != 0 ? defaultRequestOptions.f5656l : null, (32639 & 4096) != 0 ? defaultRequestOptions.f5657m : null, (32639 & 8192) != 0 ? defaultRequestOptions.f5658n : null, (32639 & 16384) != 0 ? defaultRequestOptions.f5659o : null);
            return this;
        }

        @NotNull
        public final Builder interceptorDispatcher(@NotNull CoroutineDispatcher coroutineDispatcher) {
            DefaultRequestOptions defaultRequestOptions = this.f5318b;
            this.f5318b = defaultRequestOptions.copy((32639 & 1) != 0 ? defaultRequestOptions.f5645a : coroutineDispatcher, (32639 & 2) != 0 ? defaultRequestOptions.f5646b : null, (32639 & 4) != 0 ? defaultRequestOptions.f5647c : null, (32639 & 8) != 0 ? defaultRequestOptions.f5648d : null, (32639 & 16) != 0 ? defaultRequestOptions.f5649e : null, (32639 & 32) != 0 ? defaultRequestOptions.f5650f : null, (32639 & 64) != 0 ? defaultRequestOptions.f5651g : null, (32639 & 128) != 0 ? defaultRequestOptions.f5652h : false, (32639 & 256) != 0 ? defaultRequestOptions.f5653i : false, (32639 & 512) != 0 ? defaultRequestOptions.f5654j : null, (32639 & 1024) != 0 ? defaultRequestOptions.f5655k : null, (32639 & 2048) != 0 ? defaultRequestOptions.f5656l : null, (32639 & 4096) != 0 ? defaultRequestOptions.f5657m : null, (32639 & 8192) != 0 ? defaultRequestOptions.f5658n : null, (32639 & 16384) != 0 ? defaultRequestOptions.f5659o : null);
            return this;
        }

        @NotNull
        public final Builder launchInterceptorChainOnMainThread(boolean z10) {
            Utils.unsupported();
            throw new KotlinNothingValueException();
        }

        @NotNull
        public final Builder logger(@Nullable coil.util.g gVar) {
            return this;
        }

        @NotNull
        public final Builder memoryCache(@Nullable MemoryCache memoryCache) {
            this.f5319c = g.lazyOf(memoryCache);
            return this;
        }

        @NotNull
        public final Builder memoryCachePolicy(@NotNull CachePolicy cachePolicy) {
            DefaultRequestOptions defaultRequestOptions = this.f5318b;
            this.f5318b = defaultRequestOptions.copy((32639 & 1) != 0 ? defaultRequestOptions.f5645a : null, (32639 & 2) != 0 ? defaultRequestOptions.f5646b : null, (32639 & 4) != 0 ? defaultRequestOptions.f5647c : null, (32639 & 8) != 0 ? defaultRequestOptions.f5648d : null, (32639 & 16) != 0 ? defaultRequestOptions.f5649e : null, (32639 & 32) != 0 ? defaultRequestOptions.f5650f : null, (32639 & 64) != 0 ? defaultRequestOptions.f5651g : null, (32639 & 128) != 0 ? defaultRequestOptions.f5652h : false, (32639 & 256) != 0 ? defaultRequestOptions.f5653i : false, (32639 & 512) != 0 ? defaultRequestOptions.f5654j : null, (32639 & 1024) != 0 ? defaultRequestOptions.f5655k : null, (32639 & 2048) != 0 ? defaultRequestOptions.f5656l : null, (32639 & 4096) != 0 ? defaultRequestOptions.f5657m : cachePolicy, (32639 & 8192) != 0 ? defaultRequestOptions.f5658n : null, (32639 & 16384) != 0 ? defaultRequestOptions.f5659o : null);
            return this;
        }

        @NotNull
        public final Builder networkCachePolicy(@NotNull CachePolicy cachePolicy) {
            DefaultRequestOptions defaultRequestOptions = this.f5318b;
            this.f5318b = defaultRequestOptions.copy((32639 & 1) != 0 ? defaultRequestOptions.f5645a : null, (32639 & 2) != 0 ? defaultRequestOptions.f5646b : null, (32639 & 4) != 0 ? defaultRequestOptions.f5647c : null, (32639 & 8) != 0 ? defaultRequestOptions.f5648d : null, (32639 & 16) != 0 ? defaultRequestOptions.f5649e : null, (32639 & 32) != 0 ? defaultRequestOptions.f5650f : null, (32639 & 64) != 0 ? defaultRequestOptions.f5651g : null, (32639 & 128) != 0 ? defaultRequestOptions.f5652h : false, (32639 & 256) != 0 ? defaultRequestOptions.f5653i : false, (32639 & 512) != 0 ? defaultRequestOptions.f5654j : null, (32639 & 1024) != 0 ? defaultRequestOptions.f5655k : null, (32639 & 2048) != 0 ? defaultRequestOptions.f5656l : null, (32639 & 4096) != 0 ? defaultRequestOptions.f5657m : null, (32639 & 8192) != 0 ? defaultRequestOptions.f5658n : null, (32639 & 16384) != 0 ? defaultRequestOptions.f5659o : cachePolicy);
            return this;
        }

        @NotNull
        public final Builder networkObserverEnabled(boolean z10) {
            this.f5324h = ImageLoaderOptions.copy$default(this.f5324h, false, z10, false, 0, null, 29, null);
            return this;
        }

        @NotNull
        public final Builder okHttpClient(@NotNull OkHttpClient okHttpClient) {
            return callFactory(okHttpClient);
        }

        @NotNull
        public final Builder placeholder(@DrawableRes int i10) {
            return placeholder(Contexts.getDrawableCompat(this.f5317a, i10));
        }

        @NotNull
        public final Builder precision(@NotNull Precision precision) {
            DefaultRequestOptions defaultRequestOptions = this.f5318b;
            this.f5318b = defaultRequestOptions.copy((32639 & 1) != 0 ? defaultRequestOptions.f5645a : null, (32639 & 2) != 0 ? defaultRequestOptions.f5646b : null, (32639 & 4) != 0 ? defaultRequestOptions.f5647c : null, (32639 & 8) != 0 ? defaultRequestOptions.f5648d : null, (32639 & 16) != 0 ? defaultRequestOptions.f5649e : null, (32639 & 32) != 0 ? defaultRequestOptions.f5650f : precision, (32639 & 64) != 0 ? defaultRequestOptions.f5651g : null, (32639 & 128) != 0 ? defaultRequestOptions.f5652h : false, (32639 & 256) != 0 ? defaultRequestOptions.f5653i : false, (32639 & 512) != 0 ? defaultRequestOptions.f5654j : null, (32639 & 1024) != 0 ? defaultRequestOptions.f5655k : null, (32639 & 2048) != 0 ? defaultRequestOptions.f5656l : null, (32639 & 4096) != 0 ? defaultRequestOptions.f5657m : null, (32639 & 8192) != 0 ? defaultRequestOptions.f5658n : null, (32639 & 16384) != 0 ? defaultRequestOptions.f5659o : null);
            return this;
        }

        @NotNull
        public final Builder respectCacheHeaders(boolean z10) {
            this.f5324h = ImageLoaderOptions.copy$default(this.f5324h, false, false, z10, 0, null, 27, null);
            return this;
        }

        @NotNull
        public final Builder trackWeakReferences(boolean z10) {
            Utils.unsupported();
            throw new KotlinNothingValueException();
        }

        @NotNull
        public final Builder transformationDispatcher(@NotNull CoroutineDispatcher coroutineDispatcher) {
            DefaultRequestOptions defaultRequestOptions = this.f5318b;
            this.f5318b = defaultRequestOptions.copy((32639 & 1) != 0 ? defaultRequestOptions.f5645a : null, (32639 & 2) != 0 ? defaultRequestOptions.f5646b : null, (32639 & 4) != 0 ? defaultRequestOptions.f5647c : null, (32639 & 8) != 0 ? defaultRequestOptions.f5648d : coroutineDispatcher, (32639 & 16) != 0 ? defaultRequestOptions.f5649e : null, (32639 & 32) != 0 ? defaultRequestOptions.f5650f : null, (32639 & 64) != 0 ? defaultRequestOptions.f5651g : null, (32639 & 128) != 0 ? defaultRequestOptions.f5652h : false, (32639 & 256) != 0 ? defaultRequestOptions.f5653i : false, (32639 & 512) != 0 ? defaultRequestOptions.f5654j : null, (32639 & 1024) != 0 ? defaultRequestOptions.f5655k : null, (32639 & 2048) != 0 ? defaultRequestOptions.f5656l : null, (32639 & 4096) != 0 ? defaultRequestOptions.f5657m : null, (32639 & 8192) != 0 ? defaultRequestOptions.f5658n : null, (32639 & 16384) != 0 ? defaultRequestOptions.f5659o : null);
            return this;
        }

        @NotNull
        public final Builder transition(@NotNull m.c cVar) {
            Utils.unsupported();
            throw new KotlinNothingValueException();
        }

        @NotNull
        public final Builder transitionFactory(@NotNull c.a aVar) {
            DefaultRequestOptions defaultRequestOptions = this.f5318b;
            this.f5318b = defaultRequestOptions.copy((32639 & 1) != 0 ? defaultRequestOptions.f5645a : null, (32639 & 2) != 0 ? defaultRequestOptions.f5646b : null, (32639 & 4) != 0 ? defaultRequestOptions.f5647c : null, (32639 & 8) != 0 ? defaultRequestOptions.f5648d : null, (32639 & 16) != 0 ? defaultRequestOptions.f5649e : aVar, (32639 & 32) != 0 ? defaultRequestOptions.f5650f : null, (32639 & 64) != 0 ? defaultRequestOptions.f5651g : null, (32639 & 128) != 0 ? defaultRequestOptions.f5652h : false, (32639 & 256) != 0 ? defaultRequestOptions.f5653i : false, (32639 & 512) != 0 ? defaultRequestOptions.f5654j : null, (32639 & 1024) != 0 ? defaultRequestOptions.f5655k : null, (32639 & 2048) != 0 ? defaultRequestOptions.f5656l : null, (32639 & 4096) != 0 ? defaultRequestOptions.f5657m : null, (32639 & 8192) != 0 ? defaultRequestOptions.f5658n : null, (32639 & 16384) != 0 ? defaultRequestOptions.f5659o : null);
            return this;
        }

        @NotNull
        public final Builder callFactory(@NotNull oc.a aVar) {
            this.f5321e = g.lazy(aVar);
            return this;
        }

        @NotNull
        public final Builder componentRegistry(@NotNull ComponentRegistry componentRegistry) {
            Utils.unsupported();
            throw new KotlinNothingValueException();
        }

        @NotNull
        public final Builder components(@NotNull ComponentRegistry componentRegistry) {
            this.f5323g = componentRegistry;
            return this;
        }

        @NotNull
        public final Builder crossfade(int i10) {
            transitionFactory(i10 > 0 ? new a.C1083a(i10, false, 2, null) : c.a.f79869b);
            return this;
        }

        @NotNull
        public final Builder diskCache(@NotNull oc.a aVar) {
            this.f5320d = g.lazy(aVar);
            return this;
        }

        @NotNull
        public final Builder error(@Nullable Drawable drawable) {
            DefaultRequestOptions defaultRequestOptions = this.f5318b;
            this.f5318b = defaultRequestOptions.copy((32639 & 1) != 0 ? defaultRequestOptions.f5645a : null, (32639 & 2) != 0 ? defaultRequestOptions.f5646b : null, (32639 & 4) != 0 ? defaultRequestOptions.f5647c : null, (32639 & 8) != 0 ? defaultRequestOptions.f5648d : null, (32639 & 16) != 0 ? defaultRequestOptions.f5649e : null, (32639 & 32) != 0 ? defaultRequestOptions.f5650f : null, (32639 & 64) != 0 ? defaultRequestOptions.f5651g : null, (32639 & 128) != 0 ? defaultRequestOptions.f5652h : false, (32639 & 256) != 0 ? defaultRequestOptions.f5653i : false, (32639 & 512) != 0 ? defaultRequestOptions.f5654j : null, (32639 & 1024) != 0 ? defaultRequestOptions.f5655k : drawable != null ? drawable.mutate() : null, (32639 & 2048) != 0 ? defaultRequestOptions.f5656l : null, (32639 & 4096) != 0 ? defaultRequestOptions.f5657m : null, (32639 & 8192) != 0 ? defaultRequestOptions.f5658n : null, (32639 & 16384) != 0 ? defaultRequestOptions.f5659o : null);
            return this;
        }

        @NotNull
        public final Builder fallback(@Nullable Drawable drawable) {
            DefaultRequestOptions defaultRequestOptions = this.f5318b;
            this.f5318b = defaultRequestOptions.copy((32639 & 1) != 0 ? defaultRequestOptions.f5645a : null, (32639 & 2) != 0 ? defaultRequestOptions.f5646b : null, (32639 & 4) != 0 ? defaultRequestOptions.f5647c : null, (32639 & 8) != 0 ? defaultRequestOptions.f5648d : null, (32639 & 16) != 0 ? defaultRequestOptions.f5649e : null, (32639 & 32) != 0 ? defaultRequestOptions.f5650f : null, (32639 & 64) != 0 ? defaultRequestOptions.f5651g : null, (32639 & 128) != 0 ? defaultRequestOptions.f5652h : false, (32639 & 256) != 0 ? defaultRequestOptions.f5653i : false, (32639 & 512) != 0 ? defaultRequestOptions.f5654j : null, (32639 & 1024) != 0 ? defaultRequestOptions.f5655k : null, (32639 & 2048) != 0 ? defaultRequestOptions.f5656l : drawable != null ? drawable.mutate() : null, (32639 & 4096) != 0 ? defaultRequestOptions.f5657m : null, (32639 & 8192) != 0 ? defaultRequestOptions.f5658n : null, (32639 & 16384) != 0 ? defaultRequestOptions.f5659o : null);
            return this;
        }

        @NotNull
        public final Builder memoryCache(@NotNull oc.a aVar) {
            this.f5319c = g.lazy(aVar);
            return this;
        }

        @NotNull
        public final Builder okHttpClient(@NotNull oc.a aVar) {
            return callFactory(aVar);
        }

        @NotNull
        public final Builder placeholder(@Nullable Drawable drawable) {
            DefaultRequestOptions defaultRequestOptions = this.f5318b;
            this.f5318b = defaultRequestOptions.copy((32639 & 1) != 0 ? defaultRequestOptions.f5645a : null, (32639 & 2) != 0 ? defaultRequestOptions.f5646b : null, (32639 & 4) != 0 ? defaultRequestOptions.f5647c : null, (32639 & 8) != 0 ? defaultRequestOptions.f5648d : null, (32639 & 16) != 0 ? defaultRequestOptions.f5649e : null, (32639 & 32) != 0 ? defaultRequestOptions.f5650f : null, (32639 & 64) != 0 ? defaultRequestOptions.f5651g : null, (32639 & 128) != 0 ? defaultRequestOptions.f5652h : false, (32639 & 256) != 0 ? defaultRequestOptions.f5653i : false, (32639 & 512) != 0 ? defaultRequestOptions.f5654j : drawable != null ? drawable.mutate() : null, (32639 & 1024) != 0 ? defaultRequestOptions.f5655k : null, (32639 & 2048) != 0 ? defaultRequestOptions.f5656l : null, (32639 & 4096) != 0 ? defaultRequestOptions.f5657m : null, (32639 & 8192) != 0 ? defaultRequestOptions.f5658n : null, (32639 & 16384) != 0 ? defaultRequestOptions.f5659o : null);
            return this;
        }

        public Builder(@NotNull RealImageLoader realImageLoader) {
            this.f5317a = realImageLoader.getContext().getApplicationContext();
            this.f5318b = realImageLoader.getDefaults();
            this.f5319c = realImageLoader.getMemoryCacheLazy();
            this.f5320d = realImageLoader.getDiskCacheLazy();
            this.f5321e = realImageLoader.getCallFactoryLazy();
            this.f5322f = realImageLoader.getEventListenerFactory();
            this.f5323g = realImageLoader.getComponentRegistry();
            this.f5324h = realImageLoader.getOptions();
            realImageLoader.getLogger();
        }
    }

    @NotNull
    coil.request.a enqueue(@NotNull ImageRequest imageRequest);

    @Nullable
    Object execute(@NotNull ImageRequest imageRequest, @NotNull jc.c<? super d> cVar);

    @NotNull
    ComponentRegistry getComponents();

    @NotNull
    DefaultRequestOptions getDefaults();

    @Nullable
    DiskCache getDiskCache();

    @Nullable
    MemoryCache getMemoryCache();

    @NotNull
    Builder newBuilder();

    void shutdown();
}
