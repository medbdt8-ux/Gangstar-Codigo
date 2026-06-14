package coil.request;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.View;
import android.widget.ImageView;
import androidx.annotation.DrawableRes;
import androidx.annotation.MainThread;
import androidx.annotation.Px;
import androidx.annotation.RequiresApi;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import coil.decode.d;
import coil.fetch.h;
import coil.memory.MemoryCache;
import coil.request.Parameters;
import coil.size.Precision;
import coil.size.Scale;
import coil.size.Size;
import coil.size.SizeResolvers;
import coil.size.Sizes;
import coil.size.ViewSizeResolver;
import coil.size.ViewSizeResolvers;
import coil.target.ImageViewTarget;
import coil.target.Target;
import coil.target.ViewTarget;
import coil.util.Collections;
import coil.util.Contexts;
import coil.util.Requests;
import coil.util.Utils;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.KotlinNothingValueException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.b0;
import kotlin.collections.n;
import kotlin.collections.o0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.m;
import kotlinx.coroutines.CoroutineDispatcher;
import m.a;
import m.c;
import oc.l;
import oc.p;
import okhttp3.Headers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class ImageRequest {
    private final Lifecycle A;
    private final coil.size.e B;
    private final Scale C;
    private final Parameters D;
    private final MemoryCache.Key E;
    private final Integer F;
    private final Drawable G;
    private final Integer H;
    private final Drawable I;
    private final Integer J;
    private final Drawable K;
    private final DefinedRequestOptions L;
    private final DefaultRequestOptions M;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f5678a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f5679b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Target f5680c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Listener f5681d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final MemoryCache.Key f5682e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f5683f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Bitmap.Config f5684g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final ColorSpace f5685h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Precision f5686i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Pair f5687j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final d.a f5688k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final List f5689l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final c.a f5690m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final Headers f5691n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final Tags f5692o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final boolean f5693p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final boolean f5694q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final boolean f5695r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final boolean f5696s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final CachePolicy f5697t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final CachePolicy f5698u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final CachePolicy f5699v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final CoroutineDispatcher f5700w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final CoroutineDispatcher f5701x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final CoroutineDispatcher f5702y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final CoroutineDispatcher f5703z;

    public static final class Builder {
        private CoroutineDispatcher A;
        private Parameters.Builder B;
        private MemoryCache.Key C;
        private Integer D;
        private Drawable E;
        private Integer F;
        private Drawable G;
        private Integer H;
        private Drawable I;
        private Lifecycle J;
        private coil.size.e K;
        private Scale L;
        private Lifecycle M;
        private coil.size.e N;
        private Scale O;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f5704a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private DefaultRequestOptions f5705b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Object f5706c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Target f5707d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Listener f5708e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private MemoryCache.Key f5709f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private String f5710g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private Bitmap.Config f5711h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private ColorSpace f5712i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private Precision f5713j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private Pair f5714k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private d.a f5715l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private List f5716m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private c.a f5717n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private Headers.a f5718o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private Map f5719p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private boolean f5720q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private Boolean f5721r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private Boolean f5722s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private boolean f5723t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private CachePolicy f5724u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private CachePolicy f5725v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private CachePolicy f5726w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private CoroutineDispatcher f5727x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private CoroutineDispatcher f5728y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        private CoroutineDispatcher f5729z;

        public static final class a implements Listener {

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ l f5730c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ l f5731d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ p f5732e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            final /* synthetic */ p f5733f;

            public a(l lVar, l lVar2, p pVar, p pVar2) {
                this.f5730c = lVar;
                this.f5731d = lVar2;
                this.f5732e = pVar;
                this.f5733f = pVar2;
            }

            @Override // coil.request.ImageRequest.Listener
            public void onCancel(@NotNull ImageRequest imageRequest) {
                this.f5731d.invoke(imageRequest);
            }

            @Override // coil.request.ImageRequest.Listener
            public void onError(@NotNull ImageRequest imageRequest, @NotNull ErrorResult errorResult) {
                this.f5732e.invoke(imageRequest, errorResult);
            }

            @Override // coil.request.ImageRequest.Listener
            public void onStart(@NotNull ImageRequest imageRequest) {
                this.f5730c.invoke(imageRequest);
            }

            @Override // coil.request.ImageRequest.Listener
            public void onSuccess(@NotNull ImageRequest imageRequest, @NotNull SuccessResult successResult) {
                this.f5733f.invoke(imageRequest, successResult);
            }
        }

        public static final class b implements Target {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ l f5734a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ l f5735b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ l f5736c;

            public b(l lVar, l lVar2, l lVar3) {
                this.f5734a = lVar;
                this.f5735b = lVar2;
                this.f5736c = lVar3;
            }

            @Override // coil.target.Target
            public void onError(@Nullable Drawable drawable) {
                this.f5735b.invoke(drawable);
            }

            @Override // coil.target.Target
            public void onStart(@Nullable Drawable drawable) {
                this.f5734a.invoke(drawable);
            }

            @Override // coil.target.Target
            public void onSuccess(@NotNull Drawable drawable) {
                this.f5736c.invoke(drawable);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public Builder(@NotNull ImageRequest imageRequest) {
            this(imageRequest, null, 2, 0 == true ? 1 : 0);
        }

        private final void a() {
            this.O = null;
        }

        private final void b() {
            this.M = null;
            this.N = null;
            this.O = null;
        }

        private final Lifecycle c() {
            Target target = this.f5707d;
            Lifecycle lifecycle = Contexts.getLifecycle(target instanceof ViewTarget ? ((ViewTarget) target).getView().getContext() : this.f5704a);
            return lifecycle == null ? c.f5785a : lifecycle;
        }

        private final Scale d() {
            View view;
            coil.size.e eVar = this.K;
            View view2 = null;
            ViewSizeResolver viewSizeResolver = eVar instanceof ViewSizeResolver ? (ViewSizeResolver) eVar : null;
            if (viewSizeResolver == null || (view = viewSizeResolver.getView()) == null) {
                Target target = this.f5707d;
                ViewTarget viewTarget = target instanceof ViewTarget ? (ViewTarget) target : null;
                if (viewTarget != null) {
                    view2 = viewTarget.getView();
                }
            } else {
                view2 = view;
            }
            return view2 instanceof ImageView ? Utils.getScale((ImageView) view2) : Scale.FIT;
        }

        private final coil.size.e e() {
            ImageView.ScaleType scaleType;
            Target target = this.f5707d;
            if (!(target instanceof ViewTarget)) {
                return new coil.size.b(this.f5704a);
            }
            View view = ((ViewTarget) target).getView();
            return ((view instanceof ImageView) && ((scaleType = ((ImageView) view).getScaleType()) == ImageView.ScaleType.CENTER || scaleType == ImageView.ScaleType.MATRIX)) ? SizeResolvers.create(Size.f5813d) : ViewSizeResolvers.create$default(view, false, 2, null);
        }

        public static /* synthetic */ Builder listener$default(Builder builder, l lVar, l lVar2, p pVar, p pVar2, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                lVar = new l() { // from class: coil.request.ImageRequest$Builder$listener$1
                    public final void invoke(@NotNull ImageRequest imageRequest) {
                    }

                    @Override // oc.l
                    public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                        invoke((ImageRequest) obj2);
                        return m.f77947a;
                    }
                };
            }
            if ((i10 & 2) != 0) {
                lVar2 = new l() { // from class: coil.request.ImageRequest$Builder$listener$2
                    public final void invoke(@NotNull ImageRequest imageRequest) {
                    }

                    @Override // oc.l
                    public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                        invoke((ImageRequest) obj2);
                        return m.f77947a;
                    }
                };
            }
            if ((i10 & 4) != 0) {
                pVar = new p() { // from class: coil.request.ImageRequest$Builder$listener$3
                    public final void invoke(@NotNull ImageRequest imageRequest, @NotNull ErrorResult errorResult) {
                    }

                    @Override // oc.p
                    public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                        invoke((ImageRequest) obj2, (ErrorResult) obj3);
                        return m.f77947a;
                    }
                };
            }
            if ((i10 & 8) != 0) {
                pVar2 = new p() { // from class: coil.request.ImageRequest$Builder$listener$4
                    public final void invoke(@NotNull ImageRequest imageRequest, @NotNull SuccessResult successResult) {
                    }

                    @Override // oc.p
                    public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                        invoke((ImageRequest) obj2, (SuccessResult) obj3);
                        return m.f77947a;
                    }
                };
            }
            return builder.listener(new a(lVar, lVar2, pVar, pVar2));
        }

        public static /* synthetic */ Builder setParameter$default(Builder builder, String str, Object obj, String str2, int i10, Object obj2) {
            if ((i10 & 4) != 0) {
                str2 = obj != null ? obj.toString() : null;
            }
            return builder.setParameter(str, obj, str2);
        }

        public static /* synthetic */ Builder target$default(Builder builder, l lVar, l lVar2, l lVar3, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                lVar = new l() { // from class: coil.request.ImageRequest$Builder$target$1
                    public final void invoke(@Nullable Drawable drawable) {
                    }

                    @Override // oc.l
                    public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                        invoke((Drawable) obj2);
                        return m.f77947a;
                    }
                };
            }
            if ((i10 & 2) != 0) {
                lVar2 = new l() { // from class: coil.request.ImageRequest$Builder$target$2
                    public final void invoke(@Nullable Drawable drawable) {
                    }

                    @Override // oc.l
                    public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                        invoke((Drawable) obj2);
                        return m.f77947a;
                    }
                };
            }
            if ((i10 & 4) != 0) {
                lVar3 = new l() { // from class: coil.request.ImageRequest$Builder$target$3
                    public final void invoke(@NotNull Drawable drawable) {
                    }

                    @Override // oc.l
                    public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                        invoke((Drawable) obj2);
                        return m.f77947a;
                    }
                };
            }
            return builder.target(new b(lVar, lVar2, lVar3));
        }

        @NotNull
        public final Builder addHeader(@NotNull String str, @NotNull String str2) {
            Headers.a aVar = this.f5718o;
            if (aVar == null) {
                aVar = new Headers.a();
                this.f5718o = aVar;
            }
            aVar.add(str, str2);
            return this;
        }

        @NotNull
        public final Builder allowConversionToBitmap(boolean z10) {
            this.f5720q = z10;
            return this;
        }

        @NotNull
        public final Builder allowHardware(boolean z10) {
            this.f5721r = Boolean.valueOf(z10);
            return this;
        }

        @NotNull
        public final Builder allowRgb565(boolean z10) {
            this.f5722s = Boolean.valueOf(z10);
            return this;
        }

        @NotNull
        public final Builder bitmapConfig(@NotNull Bitmap.Config config) {
            this.f5711h = config;
            return this;
        }

        @NotNull
        public final ImageRequest build() {
            Context context = this.f5704a;
            Object obj = this.f5706c;
            if (obj == null) {
                obj = e.f5787a;
            }
            Object obj2 = obj;
            Target target = this.f5707d;
            Listener listener = this.f5708e;
            MemoryCache.Key key = this.f5709f;
            String str = this.f5710g;
            Bitmap.Config bitmapConfig = this.f5711h;
            if (bitmapConfig == null) {
                bitmapConfig = this.f5705b.getBitmapConfig();
            }
            Bitmap.Config config = bitmapConfig;
            ColorSpace colorSpace = this.f5712i;
            Precision precision = this.f5713j;
            if (precision == null) {
                precision = this.f5705b.getPrecision();
            }
            Precision precision2 = precision;
            Pair pair = this.f5714k;
            d.a aVar = this.f5715l;
            List list = this.f5716m;
            c.a transitionFactory = this.f5717n;
            if (transitionFactory == null) {
                transitionFactory = this.f5705b.getTransitionFactory();
            }
            c.a aVar2 = transitionFactory;
            Headers.a aVar3 = this.f5718o;
            Headers headersOrEmpty = Utils.orEmpty(aVar3 != null ? aVar3.build() : null);
            Map<Class<?>, ? extends Object> map = this.f5719p;
            Tags tagsOrEmpty = Utils.orEmpty(map != null ? Tags.f5772b.from(map) : null);
            boolean z10 = this.f5720q;
            Boolean bool = this.f5721r;
            boolean zBooleanValue = bool != null ? bool.booleanValue() : this.f5705b.getAllowHardware();
            Boolean bool2 = this.f5722s;
            boolean zBooleanValue2 = bool2 != null ? bool2.booleanValue() : this.f5705b.getAllowRgb565();
            boolean z11 = this.f5723t;
            CachePolicy memoryCachePolicy = this.f5724u;
            if (memoryCachePolicy == null) {
                memoryCachePolicy = this.f5705b.getMemoryCachePolicy();
            }
            CachePolicy cachePolicy = memoryCachePolicy;
            CachePolicy diskCachePolicy = this.f5725v;
            if (diskCachePolicy == null) {
                diskCachePolicy = this.f5705b.getDiskCachePolicy();
            }
            CachePolicy cachePolicy2 = diskCachePolicy;
            CachePolicy networkCachePolicy = this.f5726w;
            if (networkCachePolicy == null) {
                networkCachePolicy = this.f5705b.getNetworkCachePolicy();
            }
            CachePolicy cachePolicy3 = networkCachePolicy;
            CoroutineDispatcher interceptorDispatcher = this.f5727x;
            if (interceptorDispatcher == null) {
                interceptorDispatcher = this.f5705b.getInterceptorDispatcher();
            }
            CoroutineDispatcher coroutineDispatcher = interceptorDispatcher;
            CoroutineDispatcher fetcherDispatcher = this.f5728y;
            if (fetcherDispatcher == null) {
                fetcherDispatcher = this.f5705b.getFetcherDispatcher();
            }
            CoroutineDispatcher coroutineDispatcher2 = fetcherDispatcher;
            CoroutineDispatcher decoderDispatcher = this.f5729z;
            if (decoderDispatcher == null) {
                decoderDispatcher = this.f5705b.getDecoderDispatcher();
            }
            CoroutineDispatcher coroutineDispatcher3 = decoderDispatcher;
            CoroutineDispatcher transformationDispatcher = this.A;
            if (transformationDispatcher == null) {
                transformationDispatcher = this.f5705b.getTransformationDispatcher();
            }
            CoroutineDispatcher coroutineDispatcher4 = transformationDispatcher;
            Lifecycle lifecycleC = this.J;
            if (lifecycleC == null && (lifecycleC = this.M) == null) {
                lifecycleC = c();
            }
            Lifecycle lifecycle = lifecycleC;
            coil.size.e eVarE = this.K;
            if (eVarE == null && (eVarE = this.N) == null) {
                eVarE = e();
            }
            coil.size.e eVar = eVarE;
            Scale scaleD = this.L;
            if (scaleD == null && (scaleD = this.O) == null) {
                scaleD = d();
            }
            Scale scale = scaleD;
            Parameters.Builder builder = this.B;
            return new ImageRequest(context, obj2, target, listener, key, str, config, colorSpace, precision2, pair, aVar, list, aVar2, headersOrEmpty, tagsOrEmpty, z10, zBooleanValue, zBooleanValue2, z11, cachePolicy, cachePolicy2, cachePolicy3, coroutineDispatcher, coroutineDispatcher2, coroutineDispatcher3, coroutineDispatcher4, lifecycle, eVar, scale, Utils.orEmpty(builder != null ? builder.build() : null), this.C, this.D, this.E, this.F, this.G, this.H, this.I, new DefinedRequestOptions(this.J, this.K, this.L, this.f5727x, this.f5728y, this.f5729z, this.A, this.f5717n, this.f5713j, this.f5711h, this.f5721r, this.f5722s, this.f5724u, this.f5725v, this.f5726w), this.f5705b, null);
        }

        @RequiresApi(26)
        @NotNull
        public final Builder colorSpace(@NotNull ColorSpace colorSpace) {
            this.f5712i = colorSpace;
            return this;
        }

        @NotNull
        public final Builder crossfade(boolean z10) {
            return crossfade(z10 ? 100 : 0);
        }

        @NotNull
        public final Builder data(@Nullable Object obj) {
            this.f5706c = obj;
            return this;
        }

        @NotNull
        public final Builder decoder(@NotNull coil.decode.d dVar) {
            Utils.unsupported();
            throw new KotlinNothingValueException();
        }

        @NotNull
        public final Builder decoderDispatcher(@NotNull CoroutineDispatcher coroutineDispatcher) {
            this.f5729z = coroutineDispatcher;
            return this;
        }

        @NotNull
        public final Builder decoderFactory(@NotNull d.a aVar) {
            this.f5715l = aVar;
            return this;
        }

        @NotNull
        public final Builder defaults(@NotNull DefaultRequestOptions defaultRequestOptions) {
            this.f5705b = defaultRequestOptions;
            a();
            return this;
        }

        @NotNull
        public final Builder diskCacheKey(@Nullable String str) {
            this.f5710g = str;
            return this;
        }

        @NotNull
        public final Builder diskCachePolicy(@NotNull CachePolicy cachePolicy) {
            this.f5725v = cachePolicy;
            return this;
        }

        @NotNull
        public final Builder dispatcher(@NotNull CoroutineDispatcher coroutineDispatcher) {
            this.f5728y = coroutineDispatcher;
            this.f5729z = coroutineDispatcher;
            this.A = coroutineDispatcher;
            return this;
        }

        @NotNull
        public final Builder error(@DrawableRes int i10) {
            this.F = Integer.valueOf(i10);
            this.G = null;
            return this;
        }

        @NotNull
        public final Builder fallback(@DrawableRes int i10) {
            this.H = Integer.valueOf(i10);
            this.I = null;
            return this;
        }

        @NotNull
        public final Builder fetcher(@NotNull coil.fetch.h hVar) {
            Utils.unsupported();
            throw new KotlinNothingValueException();
        }

        @NotNull
        public final Builder fetcherDispatcher(@NotNull CoroutineDispatcher coroutineDispatcher) {
            this.f5728y = coroutineDispatcher;
            return this;
        }

        public final /* synthetic */ <T> Builder fetcherFactory(h.a aVar) {
            Intrinsics.reifiedOperationMarker(4, "T");
            return fetcherFactory(aVar, Object.class);
        }

        @NotNull
        public final Builder headers(@NotNull Headers headers) {
            this.f5718o = headers.newBuilder();
            return this;
        }

        @NotNull
        public final Builder interceptorDispatcher(@NotNull CoroutineDispatcher coroutineDispatcher) {
            this.f5727x = coroutineDispatcher;
            return this;
        }

        @NotNull
        public final Builder lifecycle(@Nullable LifecycleOwner lifecycleOwner) {
            return lifecycle(lifecycleOwner != null ? lifecycleOwner.getLifecycle() : null);
        }

        @NotNull
        public final Builder listener(@NotNull l lVar, @NotNull l lVar2, @NotNull p pVar, @NotNull p pVar2) {
            return listener(new a(lVar, lVar2, pVar, pVar2));
        }

        @NotNull
        public final Builder memoryCacheKey(@Nullable String str) {
            return memoryCacheKey(str != null ? new MemoryCache.Key(str, null, 2, null) : null);
        }

        @NotNull
        public final Builder memoryCachePolicy(@NotNull CachePolicy cachePolicy) {
            this.f5724u = cachePolicy;
            return this;
        }

        @NotNull
        public final Builder networkCachePolicy(@NotNull CachePolicy cachePolicy) {
            this.f5726w = cachePolicy;
            return this;
        }

        @NotNull
        public final Builder parameters(@NotNull Parameters parameters) {
            this.B = parameters.newBuilder();
            return this;
        }

        @NotNull
        public final Builder placeholder(@DrawableRes int i10) {
            this.D = Integer.valueOf(i10);
            this.E = null;
            return this;
        }

        @NotNull
        public final Builder placeholderMemoryCacheKey(@Nullable String str) {
            return placeholderMemoryCacheKey(str != null ? new MemoryCache.Key(str, null, 2, null) : null);
        }

        @NotNull
        public final Builder precision(@NotNull Precision precision) {
            this.f5713j = precision;
            return this;
        }

        @NotNull
        public final Builder premultipliedAlpha(boolean z10) {
            this.f5723t = z10;
            return this;
        }

        @NotNull
        public final Builder removeHeader(@NotNull String str) {
            Headers.a aVar = this.f5718o;
            if (aVar != null) {
                aVar.removeAll(str);
            }
            return this;
        }

        @NotNull
        public final Builder removeParameter(@NotNull String str) {
            Parameters.Builder builder = this.B;
            if (builder != null) {
                builder.remove(str);
            }
            return this;
        }

        @NotNull
        public final Builder scale(@NotNull Scale scale) {
            this.L = scale;
            return this;
        }

        @NotNull
        public final Builder setHeader(@NotNull String str, @NotNull String str2) {
            Headers.a aVar = this.f5718o;
            if (aVar == null) {
                aVar = new Headers.a();
                this.f5718o = aVar;
            }
            aVar.set(str, str2);
            return this;
        }

        @NotNull
        public final Builder setParameter(@NotNull String str, @Nullable Object obj) {
            return setParameter$default(this, str, obj, null, 4, null);
        }

        @NotNull
        public final Builder size(@Px int i10) {
            return size(i10, i10);
        }

        public final /* synthetic */ <T> Builder tag(T t10) {
            Intrinsics.reifiedOperationMarker(4, "T");
            return tag(Object.class, t10);
        }

        @NotNull
        public final Builder tags(@NotNull Tags tags) {
            this.f5719p = o0.toMutableMap(tags.asMap());
            return this;
        }

        @NotNull
        public final Builder target(@NotNull ImageView imageView) {
            return target(new ImageViewTarget(imageView));
        }

        @NotNull
        public final Builder transformationDispatcher(@NotNull CoroutineDispatcher coroutineDispatcher) {
            this.A = coroutineDispatcher;
            return this;
        }

        @NotNull
        public final Builder transformations(@NotNull l.a... aVarArr) {
            return transformations(n.toList(aVarArr));
        }

        @NotNull
        public final Builder transition(@NotNull m.c cVar) {
            Utils.unsupported();
            throw new KotlinNothingValueException();
        }

        @NotNull
        public final Builder transitionFactory(@NotNull c.a aVar) {
            this.f5717n = aVar;
            return this;
        }

        public Builder(@NotNull Context context) {
            this.f5704a = context;
            this.f5705b = Requests.getDEFAULT_REQUEST_OPTIONS();
            this.f5706c = null;
            this.f5707d = null;
            this.f5708e = null;
            this.f5709f = null;
            this.f5710g = null;
            this.f5711h = null;
            if (Build.VERSION.SDK_INT >= 26) {
                this.f5712i = null;
            }
            this.f5713j = null;
            this.f5714k = null;
            this.f5715l = null;
            this.f5716m = b0.emptyList();
            this.f5717n = null;
            this.f5718o = null;
            this.f5719p = null;
            this.f5720q = true;
            this.f5721r = null;
            this.f5722s = null;
            this.f5723t = true;
            this.f5724u = null;
            this.f5725v = null;
            this.f5726w = null;
            this.f5727x = null;
            this.f5728y = null;
            this.f5729z = null;
            this.A = null;
            this.B = null;
            this.C = null;
            this.D = null;
            this.E = null;
            this.F = null;
            this.G = null;
            this.H = null;
            this.I = null;
            this.J = null;
            this.K = null;
            this.L = null;
            this.M = null;
            this.N = null;
            this.O = null;
        }

        @NotNull
        public final Builder crossfade(int i10) {
            c.a c1083a;
            if (i10 > 0) {
                c1083a = new a.C1083a(i10, false, 2, null);
            } else {
                c1083a = c.a.f79869b;
            }
            transitionFactory(c1083a);
            return this;
        }

        @NotNull
        public final <T> Builder fetcherFactory(@NotNull h.a aVar, @NotNull Class<T> cls) {
            this.f5714k = TuplesKt.to(aVar, cls);
            return this;
        }

        @NotNull
        public final Builder lifecycle(@Nullable Lifecycle lifecycle) {
            this.J = lifecycle;
            return this;
        }

        @NotNull
        public final Builder listener(@Nullable Listener listener) {
            this.f5708e = listener;
            return this;
        }

        @NotNull
        public final Builder memoryCacheKey(@Nullable MemoryCache.Key key) {
            this.f5709f = key;
            return this;
        }

        @NotNull
        public final Builder placeholderMemoryCacheKey(@Nullable MemoryCache.Key key) {
            this.C = key;
            return this;
        }

        @NotNull
        public final Builder setParameter(@NotNull String str, @Nullable Object obj, @Nullable String str2) {
            Parameters.Builder builder = this.B;
            if (builder == null) {
                builder = new Parameters.Builder();
                this.B = builder;
            }
            builder.set(str, obj, str2);
            return this;
        }

        @NotNull
        public final Builder size(@Px int i10, @Px int i11) {
            return size(Sizes.Size(i10, i11));
        }

        @NotNull
        public final <T> Builder tag(@NotNull Class<? super T> cls, @Nullable T t10) {
            if (t10 == null) {
                Map map = this.f5719p;
                if (map != null) {
                    map.remove(cls);
                }
            } else {
                Map linkedHashMap = this.f5719p;
                if (linkedHashMap == null) {
                    linkedHashMap = new LinkedHashMap();
                    this.f5719p = linkedHashMap;
                }
                T tCast = cls.cast(t10);
                Intrinsics.checkNotNull(tCast);
                linkedHashMap.put(cls, tCast);
            }
            return this;
        }

        @NotNull
        public final Builder target(@NotNull l lVar, @NotNull l lVar2, @NotNull l lVar3) {
            return target(new b(lVar, lVar2, lVar3));
        }

        @NotNull
        public final Builder transformations(@NotNull List<? extends l.a> list) {
            this.f5716m = Collections.toImmutableList(list);
            return this;
        }

        @NotNull
        public final Builder error(@Nullable Drawable drawable) {
            this.G = drawable;
            this.F = 0;
            return this;
        }

        @NotNull
        public final Builder fallback(@Nullable Drawable drawable) {
            this.I = drawable;
            this.H = 0;
            return this;
        }

        @NotNull
        public final Builder placeholder(@Nullable Drawable drawable) {
            this.E = drawable;
            this.D = 0;
            return this;
        }

        @NotNull
        public final Builder size(@NotNull coil.size.a aVar, @NotNull coil.size.a aVar2) {
            return size(new Size(aVar, aVar2));
        }

        @NotNull
        public final Builder target(@Nullable Target target) {
            this.f5707d = target;
            b();
            return this;
        }

        @NotNull
        public final Builder size(@NotNull Size size) {
            return size(SizeResolvers.create(size));
        }

        @NotNull
        public final Builder size(@NotNull coil.size.e eVar) {
            this.K = eVar;
            b();
            return this;
        }

        public Builder(@NotNull ImageRequest imageRequest, @NotNull Context context) {
            this.f5704a = context;
            this.f5705b = imageRequest.getDefaults();
            this.f5706c = imageRequest.getData();
            this.f5707d = imageRequest.getTarget();
            this.f5708e = imageRequest.getListener();
            this.f5709f = imageRequest.getMemoryCacheKey();
            this.f5710g = imageRequest.getDiskCacheKey();
            this.f5711h = imageRequest.getDefined().getBitmapConfig();
            if (Build.VERSION.SDK_INT >= 26) {
                this.f5712i = imageRequest.getColorSpace();
            }
            this.f5713j = imageRequest.getDefined().getPrecision();
            this.f5714k = imageRequest.getFetcherFactory();
            this.f5715l = imageRequest.getDecoderFactory();
            this.f5716m = imageRequest.getTransformations();
            this.f5717n = imageRequest.getDefined().getTransitionFactory();
            this.f5718o = imageRequest.getHeaders().newBuilder();
            this.f5719p = o0.toMutableMap(imageRequest.getTags().asMap());
            this.f5720q = imageRequest.getAllowConversionToBitmap();
            this.f5721r = imageRequest.getDefined().getAllowHardware();
            this.f5722s = imageRequest.getDefined().getAllowRgb565();
            this.f5723t = imageRequest.getPremultipliedAlpha();
            this.f5724u = imageRequest.getDefined().getMemoryCachePolicy();
            this.f5725v = imageRequest.getDefined().getDiskCachePolicy();
            this.f5726w = imageRequest.getDefined().getNetworkCachePolicy();
            this.f5727x = imageRequest.getDefined().getInterceptorDispatcher();
            this.f5728y = imageRequest.getDefined().getFetcherDispatcher();
            this.f5729z = imageRequest.getDefined().getDecoderDispatcher();
            this.A = imageRequest.getDefined().getTransformationDispatcher();
            this.B = imageRequest.getParameters().newBuilder();
            this.C = imageRequest.getPlaceholderMemoryCacheKey();
            this.D = imageRequest.F;
            this.E = imageRequest.G;
            this.F = imageRequest.H;
            this.G = imageRequest.I;
            this.H = imageRequest.J;
            this.I = imageRequest.K;
            this.J = imageRequest.getDefined().getLifecycle();
            this.K = imageRequest.getDefined().getSizeResolver();
            this.L = imageRequest.getDefined().getScale();
            if (imageRequest.getContext() == context) {
                this.M = imageRequest.getLifecycle();
                this.N = imageRequest.getSizeResolver();
                this.O = imageRequest.getScale();
            } else {
                this.M = null;
                this.N = null;
                this.O = null;
            }
        }

        public /* synthetic */ Builder(ImageRequest imageRequest, Context context, int i10, kotlin.jvm.internal.l lVar) {
            this(imageRequest, (i10 & 2) != 0 ? imageRequest.getContext() : context);
        }
    }

    public interface Listener {

        public static final class DefaultImpls {
            @MainThread
            public static void onCancel(@NotNull Listener listener, @NotNull ImageRequest imageRequest) {
            }

            @MainThread
            public static void onError(@NotNull Listener listener, @NotNull ImageRequest imageRequest, @NotNull ErrorResult errorResult) {
            }

            @MainThread
            public static void onStart(@NotNull Listener listener, @NotNull ImageRequest imageRequest) {
            }

            @MainThread
            public static void onSuccess(@NotNull Listener listener, @NotNull ImageRequest imageRequest, @NotNull SuccessResult successResult) {
            }
        }

        @MainThread
        void onCancel(@NotNull ImageRequest imageRequest);

        @MainThread
        void onError(@NotNull ImageRequest imageRequest, @NotNull ErrorResult errorResult);

        @MainThread
        void onStart(@NotNull ImageRequest imageRequest);

        @MainThread
        void onSuccess(@NotNull ImageRequest imageRequest, @NotNull SuccessResult successResult);
    }

    public /* synthetic */ ImageRequest(Context context, Object obj, Target target, Listener listener, MemoryCache.Key key, String str, Bitmap.Config config, ColorSpace colorSpace, Precision precision, Pair pair, d.a aVar, List list, c.a aVar2, Headers headers, Tags tags, boolean z10, boolean z11, boolean z12, boolean z13, CachePolicy cachePolicy, CachePolicy cachePolicy2, CachePolicy cachePolicy3, CoroutineDispatcher coroutineDispatcher, CoroutineDispatcher coroutineDispatcher2, CoroutineDispatcher coroutineDispatcher3, CoroutineDispatcher coroutineDispatcher4, Lifecycle lifecycle, coil.size.e eVar, Scale scale, Parameters parameters, MemoryCache.Key key2, Integer num, Drawable drawable, Integer num2, Drawable drawable2, Integer num3, Drawable drawable3, DefinedRequestOptions definedRequestOptions, DefaultRequestOptions defaultRequestOptions, kotlin.jvm.internal.l lVar) {
        this(context, obj, target, listener, key, str, config, colorSpace, precision, pair, aVar, list, aVar2, headers, tags, z10, z11, z12, z13, cachePolicy, cachePolicy2, cachePolicy3, coroutineDispatcher, coroutineDispatcher2, coroutineDispatcher3, coroutineDispatcher4, lifecycle, eVar, scale, parameters, key2, num, drawable, num2, drawable2, num3, drawable3, definedRequestOptions, defaultRequestOptions);
    }

    public static /* synthetic */ Builder newBuilder$default(ImageRequest imageRequest, Context context, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            context = imageRequest.f5678a;
        }
        return imageRequest.newBuilder(context);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ImageRequest) {
            ImageRequest imageRequest = (ImageRequest) obj;
            if (Intrinsics.areEqual(this.f5678a, imageRequest.f5678a) && Intrinsics.areEqual(this.f5679b, imageRequest.f5679b) && Intrinsics.areEqual(this.f5680c, imageRequest.f5680c) && Intrinsics.areEqual(this.f5681d, imageRequest.f5681d) && Intrinsics.areEqual(this.f5682e, imageRequest.f5682e) && Intrinsics.areEqual(this.f5683f, imageRequest.f5683f) && this.f5684g == imageRequest.f5684g && ((Build.VERSION.SDK_INT < 26 || Intrinsics.areEqual(this.f5685h, imageRequest.f5685h)) && this.f5686i == imageRequest.f5686i && Intrinsics.areEqual(this.f5687j, imageRequest.f5687j) && Intrinsics.areEqual(this.f5688k, imageRequest.f5688k) && Intrinsics.areEqual(this.f5689l, imageRequest.f5689l) && Intrinsics.areEqual(this.f5690m, imageRequest.f5690m) && Intrinsics.areEqual(this.f5691n, imageRequest.f5691n) && Intrinsics.areEqual(this.f5692o, imageRequest.f5692o) && this.f5693p == imageRequest.f5693p && this.f5694q == imageRequest.f5694q && this.f5695r == imageRequest.f5695r && this.f5696s == imageRequest.f5696s && this.f5697t == imageRequest.f5697t && this.f5698u == imageRequest.f5698u && this.f5699v == imageRequest.f5699v && Intrinsics.areEqual(this.f5700w, imageRequest.f5700w) && Intrinsics.areEqual(this.f5701x, imageRequest.f5701x) && Intrinsics.areEqual(this.f5702y, imageRequest.f5702y) && Intrinsics.areEqual(this.f5703z, imageRequest.f5703z) && Intrinsics.areEqual(this.E, imageRequest.E) && Intrinsics.areEqual(this.F, imageRequest.F) && Intrinsics.areEqual(this.G, imageRequest.G) && Intrinsics.areEqual(this.H, imageRequest.H) && Intrinsics.areEqual(this.I, imageRequest.I) && Intrinsics.areEqual(this.J, imageRequest.J) && Intrinsics.areEqual(this.K, imageRequest.K) && Intrinsics.areEqual(this.A, imageRequest.A) && Intrinsics.areEqual(this.B, imageRequest.B) && this.C == imageRequest.C && Intrinsics.areEqual(this.D, imageRequest.D) && Intrinsics.areEqual(this.L, imageRequest.L) && Intrinsics.areEqual(this.M, imageRequest.M))) {
                return true;
            }
        }
        return false;
    }

    public final boolean getAllowConversionToBitmap() {
        return this.f5693p;
    }

    public final boolean getAllowHardware() {
        return this.f5694q;
    }

    public final boolean getAllowRgb565() {
        return this.f5695r;
    }

    @NotNull
    public final Bitmap.Config getBitmapConfig() {
        return this.f5684g;
    }

    @Nullable
    public final ColorSpace getColorSpace() {
        return this.f5685h;
    }

    @NotNull
    public final Context getContext() {
        return this.f5678a;
    }

    @NotNull
    public final Object getData() {
        return this.f5679b;
    }

    @NotNull
    public final CoroutineDispatcher getDecoderDispatcher() {
        return this.f5702y;
    }

    @Nullable
    public final d.a getDecoderFactory() {
        return this.f5688k;
    }

    @NotNull
    public final DefaultRequestOptions getDefaults() {
        return this.M;
    }

    @NotNull
    public final DefinedRequestOptions getDefined() {
        return this.L;
    }

    @Nullable
    public final String getDiskCacheKey() {
        return this.f5683f;
    }

    @NotNull
    public final CachePolicy getDiskCachePolicy() {
        return this.f5698u;
    }

    @Nullable
    public final Drawable getError() {
        return Requests.getDrawableCompat(this, this.I, this.H, this.M.getError());
    }

    @Nullable
    public final Drawable getFallback() {
        return Requests.getDrawableCompat(this, this.K, this.J, this.M.getFallback());
    }

    @NotNull
    public final CoroutineDispatcher getFetcherDispatcher() {
        return this.f5701x;
    }

    @Nullable
    public final Pair<h.a, Class<?>> getFetcherFactory() {
        return this.f5687j;
    }

    @NotNull
    public final Headers getHeaders() {
        return this.f5691n;
    }

    @NotNull
    public final CoroutineDispatcher getInterceptorDispatcher() {
        return this.f5700w;
    }

    @NotNull
    public final Lifecycle getLifecycle() {
        return this.A;
    }

    @Nullable
    public final Listener getListener() {
        return this.f5681d;
    }

    @Nullable
    public final MemoryCache.Key getMemoryCacheKey() {
        return this.f5682e;
    }

    @NotNull
    public final CachePolicy getMemoryCachePolicy() {
        return this.f5697t;
    }

    @NotNull
    public final CachePolicy getNetworkCachePolicy() {
        return this.f5699v;
    }

    @NotNull
    public final Parameters getParameters() {
        return this.D;
    }

    @Nullable
    public final Drawable getPlaceholder() {
        return Requests.getDrawableCompat(this, this.G, this.F, this.M.getPlaceholder());
    }

    @Nullable
    public final MemoryCache.Key getPlaceholderMemoryCacheKey() {
        return this.E;
    }

    @NotNull
    public final Precision getPrecision() {
        return this.f5686i;
    }

    public final boolean getPremultipliedAlpha() {
        return this.f5696s;
    }

    @NotNull
    public final Scale getScale() {
        return this.C;
    }

    @NotNull
    public final coil.size.e getSizeResolver() {
        return this.B;
    }

    @NotNull
    public final Tags getTags() {
        return this.f5692o;
    }

    @Nullable
    public final Target getTarget() {
        return this.f5680c;
    }

    @NotNull
    public final CoroutineDispatcher getTransformationDispatcher() {
        return this.f5703z;
    }

    @NotNull
    public final List<l.a> getTransformations() {
        return this.f5689l;
    }

    @NotNull
    public final c.a getTransitionFactory() {
        return this.f5690m;
    }

    public int hashCode() {
        int iHashCode = ((this.f5678a.hashCode() * 31) + this.f5679b.hashCode()) * 31;
        Target target = this.f5680c;
        int iHashCode2 = (iHashCode + (target != null ? target.hashCode() : 0)) * 31;
        Listener listener = this.f5681d;
        int iHashCode3 = (iHashCode2 + (listener != null ? listener.hashCode() : 0)) * 31;
        MemoryCache.Key key = this.f5682e;
        int iHashCode4 = (iHashCode3 + (key != null ? key.hashCode() : 0)) * 31;
        String str = this.f5683f;
        int iHashCode5 = (((iHashCode4 + (str != null ? str.hashCode() : 0)) * 31) + this.f5684g.hashCode()) * 31;
        ColorSpace colorSpace = this.f5685h;
        int iHashCode6 = (((iHashCode5 + (colorSpace != null ? colorSpace.hashCode() : 0)) * 31) + this.f5686i.hashCode()) * 31;
        Pair pair = this.f5687j;
        int iHashCode7 = (iHashCode6 + (pair != null ? pair.hashCode() : 0)) * 31;
        d.a aVar = this.f5688k;
        int iHashCode8 = (((((((((((((((((((((((((((((((((((((((iHashCode7 + (aVar != null ? aVar.hashCode() : 0)) * 31) + this.f5689l.hashCode()) * 31) + this.f5690m.hashCode()) * 31) + this.f5691n.hashCode()) * 31) + this.f5692o.hashCode()) * 31) + Boolean.hashCode(this.f5693p)) * 31) + Boolean.hashCode(this.f5694q)) * 31) + Boolean.hashCode(this.f5695r)) * 31) + Boolean.hashCode(this.f5696s)) * 31) + this.f5697t.hashCode()) * 31) + this.f5698u.hashCode()) * 31) + this.f5699v.hashCode()) * 31) + this.f5700w.hashCode()) * 31) + this.f5701x.hashCode()) * 31) + this.f5702y.hashCode()) * 31) + this.f5703z.hashCode()) * 31) + this.A.hashCode()) * 31) + this.B.hashCode()) * 31) + this.C.hashCode()) * 31) + this.D.hashCode()) * 31;
        MemoryCache.Key key2 = this.E;
        int iHashCode9 = (iHashCode8 + (key2 != null ? key2.hashCode() : 0)) * 31;
        Integer num = this.F;
        int iHashCode10 = (iHashCode9 + (num != null ? num.hashCode() : 0)) * 31;
        Drawable drawable = this.G;
        int iHashCode11 = (iHashCode10 + (drawable != null ? drawable.hashCode() : 0)) * 31;
        Integer num2 = this.H;
        int iHashCode12 = (iHashCode11 + (num2 != null ? num2.hashCode() : 0)) * 31;
        Drawable drawable2 = this.I;
        int iHashCode13 = (iHashCode12 + (drawable2 != null ? drawable2.hashCode() : 0)) * 31;
        Integer num3 = this.J;
        int iHashCode14 = (iHashCode13 + (num3 != null ? num3.hashCode() : 0)) * 31;
        Drawable drawable3 = this.K;
        return ((((iHashCode14 + (drawable3 != null ? drawable3.hashCode() : 0)) * 31) + this.L.hashCode()) * 31) + this.M.hashCode();
    }

    @NotNull
    public final Builder newBuilder() {
        return newBuilder$default(this, null, 1, null);
    }

    private ImageRequest(Context context, Object obj, Target target, Listener listener, MemoryCache.Key key, String str, Bitmap.Config config, ColorSpace colorSpace, Precision precision, Pair pair, d.a aVar, List list, c.a aVar2, Headers headers, Tags tags, boolean z10, boolean z11, boolean z12, boolean z13, CachePolicy cachePolicy, CachePolicy cachePolicy2, CachePolicy cachePolicy3, CoroutineDispatcher coroutineDispatcher, CoroutineDispatcher coroutineDispatcher2, CoroutineDispatcher coroutineDispatcher3, CoroutineDispatcher coroutineDispatcher4, Lifecycle lifecycle, coil.size.e eVar, Scale scale, Parameters parameters, MemoryCache.Key key2, Integer num, Drawable drawable, Integer num2, Drawable drawable2, Integer num3, Drawable drawable3, DefinedRequestOptions definedRequestOptions, DefaultRequestOptions defaultRequestOptions) {
        this.f5678a = context;
        this.f5679b = obj;
        this.f5680c = target;
        this.f5681d = listener;
        this.f5682e = key;
        this.f5683f = str;
        this.f5684g = config;
        this.f5685h = colorSpace;
        this.f5686i = precision;
        this.f5687j = pair;
        this.f5688k = aVar;
        this.f5689l = list;
        this.f5690m = aVar2;
        this.f5691n = headers;
        this.f5692o = tags;
        this.f5693p = z10;
        this.f5694q = z11;
        this.f5695r = z12;
        this.f5696s = z13;
        this.f5697t = cachePolicy;
        this.f5698u = cachePolicy2;
        this.f5699v = cachePolicy3;
        this.f5700w = coroutineDispatcher;
        this.f5701x = coroutineDispatcher2;
        this.f5702y = coroutineDispatcher3;
        this.f5703z = coroutineDispatcher4;
        this.A = lifecycle;
        this.B = eVar;
        this.C = scale;
        this.D = parameters;
        this.E = key2;
        this.F = num;
        this.G = drawable;
        this.H = num2;
        this.I = drawable2;
        this.J = num3;
        this.K = drawable3;
        this.L = definedRequestOptions;
        this.M = defaultRequestOptions;
    }

    @NotNull
    public final Builder newBuilder(@NotNull Context context) {
        return new Builder(this, context);
    }
}
