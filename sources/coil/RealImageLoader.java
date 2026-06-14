package coil;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import coil.EventListener;
import coil.ImageLoader;
import coil.decode.BitmapFactoryDecoder;
import coil.disk.DiskCache;
import coil.fetch.HttpUriFetcher;
import coil.fetch.a;
import coil.fetch.b;
import coil.fetch.c;
import coil.fetch.e;
import coil.fetch.f;
import coil.fetch.i;
import coil.fetch.j;
import coil.intercept.EngineInterceptor;
import coil.memory.MemoryCache;
import coil.request.DefaultRequestOptions;
import coil.request.ImageRequest;
import coil.request.d;
import coil.request.g;
import coil.target.ViewTarget;
import coil.util.ImageLoaderOptions;
import coil.util.SystemCallbacks;
import coil.util.Utils;
import j.e;
import java.io.File;
import java.nio.ByteBuffer;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.ResultKt;
import kotlin.collections.b0;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.c;
import kotlin.f;
import kotlin.jvm.internal.l;
import kotlin.m;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.s;
import oc.p;
import okhttp3.HttpUrl;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class RealImageLoader implements ImageLoader {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final a f5327q = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f5328a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final DefaultRequestOptions f5329b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final f f5330c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final f f5331d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final f f5332e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final EventListener.Factory f5333f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final ComponentRegistry f5334g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final ImageLoaderOptions f5335h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final s f5336i = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getMain().getImmediate()).plus(new b(CoroutineExceptionHandler.P8, this)));

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final SystemCallbacks f5337j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final g f5338k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final f f5339l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final f f5340m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final ComponentRegistry f5341n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final List f5342o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final AtomicBoolean f5343p;

    public static final class a {
        public /* synthetic */ a(l lVar) {
            this();
        }

        private a() {
        }
    }

    public static final class b extends kotlin.coroutines.a implements CoroutineExceptionHandler {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ RealImageLoader f5344e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(CoroutineExceptionHandler.a aVar, RealImageLoader realImageLoader) {
            super(aVar);
            this.f5344e = realImageLoader;
        }

        @Override // kotlinx.coroutines.CoroutineExceptionHandler
        public void handleException(@NotNull CoroutineContext coroutineContext, @NotNull Throwable th) {
            this.f5344e.getLogger();
        }
    }

    /* JADX INFO: renamed from: coil.RealImageLoader$execute$2, reason: invalid class name */
    @c(c = "coil.RealImageLoader$execute$2", f = "RealImageLoader.kt", i = {}, l = {146}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements p {
        final /* synthetic */ ImageRequest $request;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ RealImageLoader this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(ImageRequest imageRequest, RealImageLoader realImageLoader, jc.c cVar) {
            super(2, cVar);
            this.$request = imageRequest;
            this.this$0 = realImageLoader;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final jc.c<m> create(@Nullable Object obj, @NotNull jc.c<?> cVar) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$request, this.this$0, cVar);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                Deferred deferredAsync$default = BuildersKt__Builders_commonKt.async$default((s) this.L$0, Dispatchers.getMain().getImmediate(), null, new RealImageLoader$execute$2$job$1(this.this$0, this.$request, null), 2, null);
                if (this.$request.getTarget() instanceof ViewTarget) {
                    Utils.getRequestManager(((ViewTarget) this.$request.getTarget()).getView()).getDisposable(deferredAsync$default);
                }
                this.label = 1;
                obj = deferredAsync$default.await(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return obj;
        }

        @Override // oc.p
        @Nullable
        public final Object invoke(@NotNull s sVar, @Nullable jc.c<? super d> cVar) {
            return ((AnonymousClass2) create(sVar, cVar)).invokeSuspend(m.f77947a);
        }
    }

    public RealImageLoader(@NotNull Context context, @NotNull DefaultRequestOptions defaultRequestOptions, @NotNull f fVar, @NotNull f fVar2, @NotNull f fVar3, @NotNull EventListener.Factory factory, @NotNull ComponentRegistry componentRegistry, @NotNull ImageLoaderOptions imageLoaderOptions, @Nullable coil.util.g gVar) {
        this.f5328a = context;
        this.f5329b = defaultRequestOptions;
        this.f5330c = fVar;
        this.f5331d = fVar2;
        this.f5332e = fVar3;
        this.f5333f = factory;
        this.f5334g = componentRegistry;
        this.f5335h = imageLoaderOptions;
        SystemCallbacks systemCallbacks = new SystemCallbacks(this, context, imageLoaderOptions.getNetworkObserverEnabled());
        this.f5337j = systemCallbacks;
        g gVar2 = new g(this, systemCallbacks, null);
        this.f5338k = gVar2;
        this.f5339l = fVar;
        this.f5340m = fVar2;
        this.f5341n = componentRegistry.newBuilder().add(new j.c(), HttpUrl.class).add(new j.g(), String.class).add(new j.b(), Uri.class).add(new j.f(), Uri.class).add(new e(), Integer.class).add(new j.a(), byte[].class).add(new i.c(), Uri.class).add(new i.a(imageLoaderOptions.getAddLastModifiedToFileCacheKey()), File.class).add(new HttpUriFetcher.b(fVar3, fVar2, imageLoaderOptions.getRespectCacheHeaders()), Uri.class).add(new i.a(), File.class).add(new a.C0123a(), Uri.class).add(new e.a(), Uri.class).add(new j.b(), Uri.class).add(new f.a(), Drawable.class).add(new b.a(), Bitmap.class).add(new c.a(), ByteBuffer.class).add(new BitmapFactoryDecoder.c(imageLoaderOptions.getBitmapFactoryMaxParallelism(), imageLoaderOptions.getBitmapFactoryExifOrientationPolicy())).build();
        this.f5342o = b0.plus((Collection<? extends EngineInterceptor>) getComponents().getInterceptors(), new EngineInterceptor(this, gVar2, null));
        this.f5343p = new AtomicBoolean(false);
        systemCallbacks.register();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0117 A[Catch: all -> 0x0107, TryCatch #2 {all -> 0x0107, blocks: (B:44:0x00f6, B:46:0x00fc, B:48:0x0102, B:53:0x010f, B:56:0x0117, B:58:0x0129, B:60:0x012f, B:61:0x0132, B:63:0x013b, B:64:0x013e, B:57:0x0125), top: B:97:0x00f6 }] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0125 A[Catch: all -> 0x0107, TryCatch #2 {all -> 0x0107, blocks: (B:44:0x00f6, B:46:0x00fc, B:48:0x0102, B:53:0x010f, B:56:0x0117, B:58:0x0129, B:60:0x012f, B:61:0x0132, B:63:0x013b, B:64:0x013e, B:57:0x0125), top: B:97:0x00f6 }] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x012f A[Catch: all -> 0x0107, TryCatch #2 {all -> 0x0107, blocks: (B:44:0x00f6, B:46:0x00fc, B:48:0x0102, B:53:0x010f, B:56:0x0117, B:58:0x0129, B:60:0x012f, B:61:0x0132, B:63:0x013b, B:64:0x013e, B:57:0x0125), top: B:97:0x00f6 }] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x013b A[Catch: all -> 0x0107, TryCatch #2 {all -> 0x0107, blocks: (B:44:0x00f6, B:46:0x00fc, B:48:0x0102, B:53:0x010f, B:56:0x0117, B:58:0x0129, B:60:0x012f, B:61:0x0132, B:63:0x013b, B:64:0x013e, B:57:0x0125), top: B:97:0x00f6 }] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0157 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0189 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0194 A[Catch: all -> 0x004b, TryCatch #3 {all -> 0x004b, blocks: (B:14:0x0046, B:72:0x018e, B:74:0x0194, B:75:0x019f, B:77:0x01a3), top: B:99:0x0046 }] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x019f A[Catch: all -> 0x004b, TryCatch #3 {all -> 0x004b, blocks: (B:14:0x0046, B:72:0x018e, B:74:0x0194, B:75:0x019f, B:77:0x01a3), top: B:99:0x0046 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01bb A[Catch: all -> 0x01cc, TRY_LEAVE, TryCatch #4 {all -> 0x01cc, blocks: (B:82:0x01b7, B:84:0x01bb, B:89:0x01ce, B:90:0x01d1), top: B:100:0x01b7 }] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01ce A[Catch: all -> 0x01cc, TRY_ENTER, TryCatch #4 {all -> 0x01cc, blocks: (B:82:0x01b7, B:84:0x01bb, B:89:0x01ce, B:90:0x01d1), top: B:100:0x01b7 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(coil.request.ImageRequest r21, int r22, jc.c r23) {
        /*
            Method dump skipped, instruction units count: 470
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: coil.RealImageLoader.a(coil.request.ImageRequest, int, jc.c):java.lang.Object");
    }

    private final void b(ImageRequest imageRequest, EventListener eventListener) {
        eventListener.onCancel(imageRequest);
        ImageRequest.Listener listener = imageRequest.getListener();
        if (listener != null) {
            listener.onCancel(imageRequest);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x001e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void c(coil.request.ErrorResult r4, coil.target.Target r5, coil.EventListener r6) {
        /*
            r3 = this;
            coil.request.ImageRequest r0 = r4.getRequest()
            boolean r1 = r5 instanceof coil.transition.TransitionTarget
            if (r1 != 0) goto Lb
            if (r5 == 0) goto L37
            goto L1e
        Lb:
            coil.request.ImageRequest r1 = r4.getRequest()
            m.c$a r1 = r1.getTransitionFactory()
            r2 = r5
            coil.transition.TransitionTarget r2 = (coil.transition.TransitionTarget) r2
            m.c r1 = r1.create(r2, r4)
            boolean r2 = r1 instanceof m.b
            if (r2 == 0) goto L26
        L1e:
            android.graphics.drawable.Drawable r1 = r4.getDrawable()
            r5.onError(r1)
            goto L37
        L26:
            coil.request.ImageRequest r5 = r4.getRequest()
            r6.transitionStart(r5, r1)
            r1.transition()
            coil.request.ImageRequest r5 = r4.getRequest()
            r6.transitionEnd(r5, r1)
        L37:
            r6.onError(r0, r4)
            coil.request.ImageRequest$Listener r5 = r0.getListener()
            if (r5 == 0) goto L43
            r5.onError(r0, r4)
        L43:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: coil.RealImageLoader.c(coil.request.ErrorResult, coil.target.Target, coil.EventListener):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void d(coil.request.SuccessResult r4, coil.target.Target r5, coil.EventListener r6) {
        /*
            r3 = this;
            coil.request.ImageRequest r0 = r4.getRequest()
            r4.getDataSource()
            boolean r1 = r5 instanceof coil.transition.TransitionTarget
            if (r1 != 0) goto Le
            if (r5 == 0) goto L3a
            goto L21
        Le:
            coil.request.ImageRequest r1 = r4.getRequest()
            m.c$a r1 = r1.getTransitionFactory()
            r2 = r5
            coil.transition.TransitionTarget r2 = (coil.transition.TransitionTarget) r2
            m.c r1 = r1.create(r2, r4)
            boolean r2 = r1 instanceof m.b
            if (r2 == 0) goto L29
        L21:
            android.graphics.drawable.Drawable r1 = r4.getDrawable()
            r5.onSuccess(r1)
            goto L3a
        L29:
            coil.request.ImageRequest r5 = r4.getRequest()
            r6.transitionStart(r5, r1)
            r1.transition()
            coil.request.ImageRequest r5 = r4.getRequest()
            r6.transitionEnd(r5, r1)
        L3a:
            r6.onSuccess(r0, r4)
            coil.request.ImageRequest$Listener r5 = r0.getListener()
            if (r5 == 0) goto L46
            r5.onSuccess(r0, r4)
        L46:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: coil.RealImageLoader.d(coil.request.SuccessResult, coil.target.Target, coil.EventListener):void");
    }

    @Override // coil.ImageLoader
    @NotNull
    public coil.request.a enqueue(@NotNull ImageRequest imageRequest) {
        Deferred deferredAsync$default = BuildersKt__Builders_commonKt.async$default(this.f5336i, null, null, new RealImageLoader$enqueue$job$1(this, imageRequest, null), 3, null);
        return imageRequest.getTarget() instanceof ViewTarget ? Utils.getRequestManager(((ViewTarget) imageRequest.getTarget()).getView()).getDisposable(deferredAsync$default) : new coil.request.f(deferredAsync$default);
    }

    @Override // coil.ImageLoader
    @Nullable
    public Object execute(@NotNull ImageRequest imageRequest, @NotNull jc.c<? super d> cVar) {
        return CoroutineScopeKt.coroutineScope(new AnonymousClass2(imageRequest, this, null), cVar);
    }

    @NotNull
    public final kotlin.f getCallFactoryLazy() {
        return this.f5332e;
    }

    @NotNull
    public final ComponentRegistry getComponentRegistry() {
        return this.f5334g;
    }

    @Override // coil.ImageLoader
    @NotNull
    public ComponentRegistry getComponents() {
        return this.f5341n;
    }

    @NotNull
    public final Context getContext() {
        return this.f5328a;
    }

    @Override // coil.ImageLoader
    @NotNull
    public DefaultRequestOptions getDefaults() {
        return this.f5329b;
    }

    @Override // coil.ImageLoader
    @Nullable
    public DiskCache getDiskCache() {
        return (DiskCache) this.f5340m.getValue();
    }

    @NotNull
    public final kotlin.f getDiskCacheLazy() {
        return this.f5331d;
    }

    @NotNull
    public final EventListener.Factory getEventListenerFactory() {
        return this.f5333f;
    }

    @Nullable
    public final coil.util.g getLogger() {
        return null;
    }

    @Override // coil.ImageLoader
    @Nullable
    public MemoryCache getMemoryCache() {
        return (MemoryCache) this.f5339l.getValue();
    }

    @NotNull
    public final kotlin.f getMemoryCacheLazy() {
        return this.f5330c;
    }

    @NotNull
    public final ImageLoaderOptions getOptions() {
        return this.f5335h;
    }

    @Override // coil.ImageLoader
    @NotNull
    public ImageLoader.Builder newBuilder() {
        return new ImageLoader.Builder(this);
    }

    public final void onTrimMemory$coil_base_release(int i10) {
        MemoryCache memoryCache;
        kotlin.f fVar = this.f5330c;
        if (fVar == null || (memoryCache = (MemoryCache) fVar.getValue()) == null) {
            return;
        }
        memoryCache.trimMemory(i10);
    }

    @Override // coil.ImageLoader
    public void shutdown() {
        if (this.f5343p.getAndSet(true)) {
            return;
        }
        CoroutineScopeKt.cancel$default(this.f5336i, null, 1, null);
        this.f5337j.shutdown();
        MemoryCache memoryCache = getMemoryCache();
        if (memoryCache != null) {
            memoryCache.clear();
        }
    }
}
