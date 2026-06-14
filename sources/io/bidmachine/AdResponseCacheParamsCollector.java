package io.bidmachine;

import io.bidmachine.cache.AdaptiveResourcesCacheParamsAdapter;
import io.bidmachine.rendering.Rendering;
import io.bidmachine.util.SdkDispatchers;
import io.bidmachine.util.taskmanager.coroutine.CoroutineTaskManager;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class AdResponseCacheParamsCollector {

    @NotNull
    public static final Companion Companion = new Companion(null);

    @NotNull
    public static final List<TrackEventType> DEFAULT_ADAPTIVE_RESOURCES_CACHE_EVENTS;

    @NotNull
    public static final List<TrackEventType> DEFAULT_AD_RESPONSE_CACHE_EVENTS;

    @NotNull
    private static final String TAG = "AdResponseCacheParamsCollector";

    @NotNull
    private final List<TrackEventType> adResponseCacheEnabledEvents;

    @NotNull
    private final io.bidmachine.cache.b adResponseCacheParamsAdapter;

    @NotNull
    private final List<TrackEventType> adaptiveResourcesCacheEnabledEvents;

    @NotNull
    private final io.bidmachine.cache.b adaptiveResourcesCacheParamsAdapter;

    @NotNull
    private final CoroutineDispatcher ioDispatcher;

    @NotNull
    private final ha.j logger;

    @NotNull
    private final CoroutineDispatcher mainDispatcher;

    @NotNull
    private final kotlin.f taskManager$delegate;

    public interface Callback {
        void onCollected(@NotNull Map<String, ? extends Object> map);
    }

    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.l lVar) {
            this();
        }

        private Companion() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    final class Task extends ca.c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final TrackEventType f55361b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final t f55362c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final Callback f55363e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ AdResponseCacheParamsCollector f55364f;

        public Task(@NotNull AdResponseCacheParamsCollector adResponseCacheParamsCollector, @Nullable TrackEventType trackEventType, @NotNull t tVar, Callback callback) {
            Intrinsics.checkNotNullParameter(trackEventType, "trackEventType");
            Intrinsics.checkNotNullParameter(callback, "callback");
            this.f55364f = adResponseCacheParamsCollector;
            this.f55361b = trackEventType;
            this.f55362c = tVar;
            this.f55363e = callback;
        }

        /* JADX WARN: Removed duplicated region for block: B:57:0x0122 A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:66:0x00b6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        @Override // ca.c
        @org.jetbrains.annotations.Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public java.lang.Object runTask(@org.jetbrains.annotations.NotNull kotlin.coroutines.CoroutineContext r10, @org.jetbrains.annotations.NotNull jc.c<? super kotlin.m> r11) {
            /*
                Method dump skipped, instruction units count: 294
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: io.bidmachine.AdResponseCacheParamsCollector.Task.runTask(kotlin.coroutines.CoroutineContext, jc.c):java.lang.Object");
        }
    }

    static {
        TrackEventType trackEventType = TrackEventType.AuctionRequest;
        TrackEventType trackEventType2 = TrackEventType.AuctionRequestExpired;
        TrackEventType trackEventType3 = TrackEventType.Click;
        TrackEventType trackEventType4 = TrackEventType.Close;
        TrackEventType trackEventType5 = TrackEventType.Destroy;
        TrackEventType trackEventType6 = TrackEventType.Expired;
        TrackEventType trackEventType7 = TrackEventType.FillAd;
        TrackEventType trackEventType8 = TrackEventType.ImpressionOpportunity;
        TrackEventType trackEventType9 = TrackEventType.Show;
        DEFAULT_AD_RESPONSE_CACHE_EVENTS = kotlin.collections.b0.listOf((Object[]) new TrackEventType[]{trackEventType, trackEventType2, trackEventType3, trackEventType4, trackEventType5, trackEventType6, trackEventType7, trackEventType8, trackEventType9});
        DEFAULT_ADAPTIVE_RESOURCES_CACHE_EVENTS = kotlin.collections.b0.listOf((Object[]) new TrackEventType[]{trackEventType, trackEventType2, TrackEventType.BrokenCreativeDetector, trackEventType3, trackEventType4, trackEventType5, trackEventType6, trackEventType7, TrackEventType.Load, trackEventType9});
    }

    public AdResponseCacheParamsCollector() {
        this(null, null, null, null, null, null, 63, null);
    }

    private final ca.d getTaskManager() {
        return (ca.d) this.taskManager$delegate.getValue();
    }

    public final void collect(@NotNull TrackEventType trackEventType, @Nullable t tVar, @NotNull Callback callback) throws Throwable {
        Intrinsics.checkNotNullParameter(trackEventType, "trackEventType");
        Intrinsics.checkNotNullParameter(callback, "callback");
        getTaskManager().execute(new Task(this, trackEventType, tVar, callback));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AdResponseCacheParamsCollector(@NotNull CoroutineDispatcher mainDispatcher) {
        this(mainDispatcher, null, null, null, null, null, 62, null);
        Intrinsics.checkNotNullParameter(mainDispatcher, "mainDispatcher");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AdResponseCacheParamsCollector(@NotNull CoroutineDispatcher mainDispatcher, @NotNull CoroutineDispatcher ioDispatcher) {
        this(mainDispatcher, ioDispatcher, null, null, null, null, 60, null);
        Intrinsics.checkNotNullParameter(mainDispatcher, "mainDispatcher");
        Intrinsics.checkNotNullParameter(ioDispatcher, "ioDispatcher");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AdResponseCacheParamsCollector(@NotNull CoroutineDispatcher mainDispatcher, @NotNull CoroutineDispatcher ioDispatcher, @NotNull List<? extends TrackEventType> adResponseCacheEnabledEvents) {
        this(mainDispatcher, ioDispatcher, adResponseCacheEnabledEvents, null, null, null, 56, null);
        Intrinsics.checkNotNullParameter(mainDispatcher, "mainDispatcher");
        Intrinsics.checkNotNullParameter(ioDispatcher, "ioDispatcher");
        Intrinsics.checkNotNullParameter(adResponseCacheEnabledEvents, "adResponseCacheEnabledEvents");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AdResponseCacheParamsCollector(@NotNull CoroutineDispatcher mainDispatcher, @NotNull CoroutineDispatcher ioDispatcher, @NotNull List<? extends TrackEventType> adResponseCacheEnabledEvents, @NotNull List<? extends TrackEventType> adaptiveResourcesCacheEnabledEvents) {
        this(mainDispatcher, ioDispatcher, adResponseCacheEnabledEvents, adaptiveResourcesCacheEnabledEvents, null, null, 48, null);
        Intrinsics.checkNotNullParameter(mainDispatcher, "mainDispatcher");
        Intrinsics.checkNotNullParameter(ioDispatcher, "ioDispatcher");
        Intrinsics.checkNotNullParameter(adResponseCacheEnabledEvents, "adResponseCacheEnabledEvents");
        Intrinsics.checkNotNullParameter(adaptiveResourcesCacheEnabledEvents, "adaptiveResourcesCacheEnabledEvents");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AdResponseCacheParamsCollector(@NotNull CoroutineDispatcher mainDispatcher, @NotNull CoroutineDispatcher ioDispatcher, @NotNull List<? extends TrackEventType> adResponseCacheEnabledEvents, @NotNull List<? extends TrackEventType> adaptiveResourcesCacheEnabledEvents, @NotNull io.bidmachine.cache.b adResponseCacheParamsAdapter) {
        this(mainDispatcher, ioDispatcher, adResponseCacheEnabledEvents, adaptiveResourcesCacheEnabledEvents, adResponseCacheParamsAdapter, null, 32, null);
        Intrinsics.checkNotNullParameter(mainDispatcher, "mainDispatcher");
        Intrinsics.checkNotNullParameter(ioDispatcher, "ioDispatcher");
        Intrinsics.checkNotNullParameter(adResponseCacheEnabledEvents, "adResponseCacheEnabledEvents");
        Intrinsics.checkNotNullParameter(adaptiveResourcesCacheEnabledEvents, "adaptiveResourcesCacheEnabledEvents");
        Intrinsics.checkNotNullParameter(adResponseCacheParamsAdapter, "adResponseCacheParamsAdapter");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AdResponseCacheParamsCollector(@NotNull CoroutineDispatcher mainDispatcher, @NotNull CoroutineDispatcher ioDispatcher, @NotNull List<? extends TrackEventType> adResponseCacheEnabledEvents, @NotNull List<? extends TrackEventType> adaptiveResourcesCacheEnabledEvents, @NotNull io.bidmachine.cache.b adResponseCacheParamsAdapter, @NotNull io.bidmachine.cache.b adaptiveResourcesCacheParamsAdapter) {
        Intrinsics.checkNotNullParameter(mainDispatcher, "mainDispatcher");
        Intrinsics.checkNotNullParameter(ioDispatcher, "ioDispatcher");
        Intrinsics.checkNotNullParameter(adResponseCacheEnabledEvents, "adResponseCacheEnabledEvents");
        Intrinsics.checkNotNullParameter(adaptiveResourcesCacheEnabledEvents, "adaptiveResourcesCacheEnabledEvents");
        Intrinsics.checkNotNullParameter(adResponseCacheParamsAdapter, "adResponseCacheParamsAdapter");
        Intrinsics.checkNotNullParameter(adaptiveResourcesCacheParamsAdapter, "adaptiveResourcesCacheParamsAdapter");
        this.mainDispatcher = mainDispatcher;
        this.ioDispatcher = ioDispatcher;
        this.adResponseCacheEnabledEvents = adResponseCacheEnabledEvents;
        this.adaptiveResourcesCacheEnabledEvents = adaptiveResourcesCacheEnabledEvents;
        this.adResponseCacheParamsAdapter = adResponseCacheParamsAdapter;
        this.adaptiveResourcesCacheParamsAdapter = adaptiveResourcesCacheParamsAdapter;
        this.taskManager$delegate = kotlin.g.lazy(new oc.a() { // from class: io.bidmachine.AdResponseCacheParamsCollector$taskManager$2
            {
                super(0);
            }

            @Override // oc.a
            @NotNull
            public final CoroutineTaskManager invoke() {
                return new CoroutineTaskManager(this.this$0.ioDispatcher);
            }
        });
        this.logger = new ha.j();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ AdResponseCacheParamsCollector(CoroutineDispatcher coroutineDispatcher, CoroutineDispatcher coroutineDispatcher2, List list, List list2, io.bidmachine.cache.b bVar, io.bidmachine.cache.b bVar2, int i10, kotlin.jvm.internal.l lVar) {
        coroutineDispatcher = (i10 & 1) != 0 ? SdkDispatchers.f64802g.getDefault().getMain() : coroutineDispatcher;
        CoroutineDispatcher io2 = (i10 & 2) != 0 ? SdkDispatchers.f64802g.getDefault().getIo() : coroutineDispatcher2;
        List list3 = (i10 & 4) != 0 ? DEFAULT_AD_RESPONSE_CACHE_EVENTS : list;
        List list4 = (i10 & 8) != 0 ? DEFAULT_ADAPTIVE_RESOURCES_CACHE_EVENTS : list2;
        if ((i10 & 16) != 0) {
            AdResponseManager adResponseManager = AdResponseManager.get();
            Intrinsics.checkNotNullExpressionValue(adResponseManager, "get()");
            bVar = new AdResponseCacheParamsAdapter(adResponseManager);
        }
        this(coroutineDispatcher, io2, list3, list4, bVar, (i10 & 32) != 0 ? new AdaptiveResourcesCacheParamsAdapter(null, Rendering.getMediaFileCacheManagerProvider(), 1, 0 == true ? 1 : 0) : bVar2);
    }
}
