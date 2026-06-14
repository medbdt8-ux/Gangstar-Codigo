package com.audiomob.sdk.managers;

import android.content.Context;
import com.audiomob.sdk.data.callbacks.AdPlaybackStatus;
import com.audiomob.sdk.data.callbacks.AudiomobAdSequence;
import com.audiomob.sdk.data.enums.AdRequestResult;
import com.audiomob.sdk.data.models.InternalAudioAd;
import com.audiomob.sdk.data.responses.AdCache;
import com.audiomob.sdk.data.responses.SessionAdUnitConfig;
import com.audiomob.sdk.managers.CacheResult;
import com.audiomob.sdk.repositories.SessionRepository;
import com.audiomob.sdk.services.AdRequestCoordinator;
import com.audiomob.sdk.services.AdStorageService;
import com.audiomob.sdk.services.FrequencyCapService;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.ResultKt;
import kotlin.collections.b0;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.s;
import oc.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class AdCachingManager implements CacheManagerProtocol {

    @NotNull
    private final AdManager adManager;

    @NotNull
    private final AdRequestCoordinator adRequestCoordinator;

    @NotNull
    private final AdStorageService adStorageService;

    @NotNull
    private final Context context;

    @NotNull
    private final CoroutineDispatcher dispatcher;

    @NotNull
    private final FrequencyCapService frequencyCapService;

    @NotNull
    private Set<String> frequencyCappedUnits;
    private final boolean isTestAd;

    @NotNull
    private List<oc.l> onCachedAdDownloaded;
    private int retryAttempts;

    @NotNull
    private final s scope;

    @NotNull
    private final SessionManager sessionManager;

    @NotNull
    private final SessionRepository sessionRepository;

    @NotNull
    private CacheState state;

    @Nullable
    private Job timerJob;

    @NotNull
    private final TrackingEventManager trackingEventManager;

    /* JADX INFO: renamed from: com.audiomob.sdk.managers.AdCachingManager$1, reason: invalid class name */
    /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements oc.a {
        AnonymousClass1(Object obj) {
            super(0, obj, AdCachingManager.class, "onSessionUpdateSuccess", "onSessionUpdateSuccess()V", 0);
        }

        @Override // oc.a
        public /* bridge */ /* synthetic */ Object invoke() {
            m4591invoke();
            return kotlin.m.f77947a;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m4591invoke() {
            ((AdCachingManager) this.receiver).onSessionUpdateSuccess();
        }
    }

    /* JADX INFO: renamed from: com.audiomob.sdk.managers.AdCachingManager$2, reason: invalid class name */
    /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements p {
        AnonymousClass2(Object obj) {
            super(2, obj, AdCachingManager.class, "onAdCycleCompleted", "onAdCycleCompleted(Lcom/audiomob/sdk/data/callbacks/AdPlaybackStatus;Lcom/audiomob/sdk/data/callbacks/AudiomobAdSequence;)V", 0);
        }

        @Override // oc.p
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke((AdPlaybackStatus) obj, (AudiomobAdSequence) obj2);
            return kotlin.m.f77947a;
        }

        public final void invoke(@NotNull AdPlaybackStatus p02, @Nullable AudiomobAdSequence audiomobAdSequence) {
            Intrinsics.checkNotNullParameter(p02, "p0");
            ((AdCachingManager) this.receiver).onAdCycleCompleted(p02, audiomobAdSequence);
        }
    }

    /* JADX INFO: renamed from: com.audiomob.sdk.managers.AdCachingManager$3, reason: invalid class name */
    /* synthetic */ class AnonymousClass3 extends FunctionReferenceImpl implements p {
        AnonymousClass3(Object obj) {
            super(2, obj, AdCachingManager.class, "onAdCycleStatusChanged", "onAdCycleStatusChanged(Lcom/audiomob/sdk/data/callbacks/AdPlaybackStatus;Lcom/audiomob/sdk/data/callbacks/AudiomobAdSequence;)V", 0);
        }

        @Override // oc.p
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke((AdPlaybackStatus) obj, (AudiomobAdSequence) obj2);
            return kotlin.m.f77947a;
        }

        public final void invoke(@NotNull AdPlaybackStatus p02, @Nullable AudiomobAdSequence audiomobAdSequence) {
            Intrinsics.checkNotNullParameter(p02, "p0");
            ((AdCachingManager) this.receiver).onAdCycleStatusChanged(p02, audiomobAdSequence);
        }
    }

    /* JADX INFO: renamed from: com.audiomob.sdk.managers.AdCachingManager$4, reason: invalid class name */
    /* synthetic */ class AnonymousClass4 extends FunctionReferenceImpl implements oc.a {
        AnonymousClass4(Object obj) {
            super(0, obj, AdCachingManager.class, "onFrequencyCapReset", "onFrequencyCapReset()V", 0);
        }

        @Override // oc.a
        public /* bridge */ /* synthetic */ Object invoke() {
            m4592invoke();
            return kotlin.m.f77947a;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m4592invoke() {
            ((AdCachingManager) this.receiver).onFrequencyCapReset();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    private static final class CacheState {
        private static final /* synthetic */ kc.a $ENTRIES;
        private static final /* synthetic */ CacheState[] $VALUES;
        public static final CacheState Idle = new CacheState("Idle", 0);
        public static final CacheState Caching = new CacheState("Caching", 1);
        public static final CacheState Retrying = new CacheState("Retrying", 2);
        public static final CacheState Dormant = new CacheState("Dormant", 3);

        private static final /* synthetic */ CacheState[] $values() {
            return new CacheState[]{Idle, Caching, Retrying, Dormant};
        }

        static {
            CacheState[] cacheStateArr$values = $values();
            $VALUES = cacheStateArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(cacheStateArr$values);
        }

        private CacheState(String str, int i10) {
        }

        @NotNull
        public static kc.a getEntries() {
            return $ENTRIES;
        }

        public static CacheState valueOf(String str) {
            return (CacheState) Enum.valueOf(CacheState.class, str);
        }

        public static CacheState[] values() {
            return (CacheState[]) $VALUES.clone();
        }
    }

    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;
        public static final /* synthetic */ int[] $EnumSwitchMapping$2;

        static {
            int[] iArr = new int[AdPlaybackStatus.values().length];
            try {
                iArr[AdPlaybackStatus.STARTED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[CacheState.values().length];
            try {
                iArr2[CacheState.Idle.ordinal()] = 1;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr2[CacheState.Caching.ordinal()] = 2;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[CacheState.Retrying.ordinal()] = 3;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[CacheState.Dormant.ordinal()] = 4;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$1 = iArr2;
            int[] iArr3 = new int[AdRequestResult.values().length];
            try {
                iArr3[AdRequestResult.FREQUENCY_CAP_REACHED.ordinal()] = 1;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr3[AdRequestResult.FINISHED.ordinal()] = 2;
            } catch (NoSuchFieldError unused7) {
            }
            $EnumSwitchMapping$2 = iArr3;
        }
    }

    /* JADX INFO: renamed from: com.audiomob.sdk.managers.AdCachingManager$cleanup$1, reason: invalid class name and case insensitive filesystem */
    /* synthetic */ class C14501 extends FunctionReferenceImpl implements oc.a {
        C14501(Object obj) {
            super(0, obj, AdCachingManager.class, "onSessionUpdateSuccess", "onSessionUpdateSuccess()V", 0);
        }

        @Override // oc.a
        public /* bridge */ /* synthetic */ Object invoke() {
            m4593invoke();
            return kotlin.m.f77947a;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m4593invoke() {
            ((AdCachingManager) this.receiver).onSessionUpdateSuccess();
        }
    }

    /* JADX INFO: renamed from: com.audiomob.sdk.managers.AdCachingManager$cleanup$2, reason: invalid class name and case insensitive filesystem */
    /* synthetic */ class C14512 extends FunctionReferenceImpl implements p {
        C14512(Object obj) {
            super(2, obj, AdCachingManager.class, "onAdCycleCompleted", "onAdCycleCompleted(Lcom/audiomob/sdk/data/callbacks/AdPlaybackStatus;Lcom/audiomob/sdk/data/callbacks/AudiomobAdSequence;)V", 0);
        }

        @Override // oc.p
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke((AdPlaybackStatus) obj, (AudiomobAdSequence) obj2);
            return kotlin.m.f77947a;
        }

        public final void invoke(@NotNull AdPlaybackStatus p02, @Nullable AudiomobAdSequence audiomobAdSequence) {
            Intrinsics.checkNotNullParameter(p02, "p0");
            ((AdCachingManager) this.receiver).onAdCycleCompleted(p02, audiomobAdSequence);
        }
    }

    /* JADX INFO: renamed from: com.audiomob.sdk.managers.AdCachingManager$cleanup$3, reason: invalid class name and case insensitive filesystem */
    /* synthetic */ class C14523 extends FunctionReferenceImpl implements p {
        C14523(Object obj) {
            super(2, obj, AdCachingManager.class, "onAdCycleStatusChanged", "onAdCycleStatusChanged(Lcom/audiomob/sdk/data/callbacks/AdPlaybackStatus;Lcom/audiomob/sdk/data/callbacks/AudiomobAdSequence;)V", 0);
        }

        @Override // oc.p
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke((AdPlaybackStatus) obj, (AudiomobAdSequence) obj2);
            return kotlin.m.f77947a;
        }

        public final void invoke(@NotNull AdPlaybackStatus p02, @Nullable AudiomobAdSequence audiomobAdSequence) {
            Intrinsics.checkNotNullParameter(p02, "p0");
            ((AdCachingManager) this.receiver).onAdCycleStatusChanged(p02, audiomobAdSequence);
        }
    }

    /* JADX INFO: renamed from: com.audiomob.sdk.managers.AdCachingManager$cleanup$4, reason: invalid class name and case insensitive filesystem */
    /* synthetic */ class C14534 extends FunctionReferenceImpl implements oc.a {
        C14534(Object obj) {
            super(0, obj, AdCachingManager.class, "onFrequencyCapReset", "onFrequencyCapReset()V", 0);
        }

        @Override // oc.a
        public /* bridge */ /* synthetic */ Object invoke() {
            m4594invoke();
            return kotlin.m.f77947a;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m4594invoke() {
            ((AdCachingManager) this.receiver).onFrequencyCapReset();
        }
    }

    /* JADX INFO: renamed from: com.audiomob.sdk.managers.AdCachingManager$onCachingEntry$1, reason: invalid class name and case insensitive filesystem */
    @kotlin.coroutines.jvm.internal.c(c = "com.audiomob.sdk.managers.AdCachingManager$onCachingEntry$1", f = "AdCachingManager.kt", i = {}, l = {197}, m = "invokeSuspend", n = {}, s = {})
    static final class C14541 extends SuspendLambda implements p {
        private /* synthetic */ Object L$0;
        int label;

        C14541(jc.c<? super C14541> cVar) {
            super(2, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final jc.c<kotlin.m> create(@Nullable Object obj, @NotNull jc.c<?> cVar) {
            C14541 c14541 = AdCachingManager.this.new C14541(cVar);
            c14541.L$0 = obj;
            return c14541;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                s sVar = (s) this.L$0;
                List listIdentifyAdUnitsToCache = AdCachingManager.this.identifyAdUnitsToCache();
                if (listIdentifyAdUnitsToCache.isEmpty()) {
                    AdCachingManager.this.transitionTo(CacheState.Idle);
                    return kotlin.m.f77947a;
                }
                List list = listIdentifyAdUnitsToCache;
                AdCachingManager adCachingManager = AdCachingManager.this;
                ArrayList arrayList = new ArrayList(b0.collectionSizeOrDefault(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(BuildersKt__Builders_commonKt.async$default(sVar, null, null, new AdCachingManager$onCachingEntry$1$results$1$1(adCachingManager, (String) it.next(), null), 3, null));
                }
                this.label = 1;
                obj = AwaitKt.awaitAll(arrayList, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            if (AdCachingManager.this.evaluateCachingResults((List) obj)) {
                AdCachingManager.this.transitionTo(CacheState.Idle);
            } else {
                AdCachingManager.this.transitionTo(CacheState.Retrying);
            }
            return kotlin.m.f77947a;
        }

        @Override // oc.p
        @Nullable
        public final Object invoke(@NotNull s sVar, @Nullable jc.c<? super kotlin.m> cVar) {
            return ((C14541) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
        }
    }

    /* JADX INFO: renamed from: com.audiomob.sdk.managers.AdCachingManager$onRetryingEntry$1, reason: invalid class name and case insensitive filesystem */
    @kotlin.coroutines.jvm.internal.c(c = "com.audiomob.sdk.managers.AdCachingManager$onRetryingEntry$1", f = "AdCachingManager.kt", i = {}, l = {230}, m = "invokeSuspend", n = {}, s = {})
    static final class C14551 extends SuspendLambda implements p {
        final /* synthetic */ Double $retryInterval;
        int label;
        final /* synthetic */ AdCachingManager this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C14551(Double d10, AdCachingManager adCachingManager, jc.c<? super C14551> cVar) {
            super(2, cVar);
            this.$retryInterval = d10;
            this.this$0 = adCachingManager;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final jc.c<kotlin.m> create(@Nullable Object obj, @NotNull jc.c<?> cVar) {
            return new C14551(this.$retryInterval, this.this$0, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                long jDoubleValue = (long) this.$retryInterval.doubleValue();
                this.label = 1;
                if (DelayKt.delay(jDoubleValue, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            this.this$0.retryAttempts++;
            this.this$0.transitionTo(CacheState.Caching);
            return kotlin.m.f77947a;
        }

        @Override // oc.p
        @Nullable
        public final Object invoke(@NotNull s sVar, @Nullable jc.c<? super kotlin.m> cVar) {
            return ((C14551) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
        }
    }

    /* JADX INFO: renamed from: com.audiomob.sdk.managers.AdCachingManager$requestAdForUnit$1, reason: invalid class name and case insensitive filesystem */
    @kotlin.coroutines.jvm.internal.c(c = "com.audiomob.sdk.managers.AdCachingManager", f = "AdCachingManager.kt", i = {0}, l = {261}, m = "requestAdForUnit", n = {"adUnitId"}, s = {"L$0"})
    static final class C14561 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C14561(jc.c<? super C14561> cVar) {
            super(cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AdCachingManager.this.requestAdForUnit(null, this);
        }
    }

    public AdCachingManager(@NotNull AdRequestCoordinator adRequestCoordinator, @NotNull SessionRepository sessionRepository, @NotNull AdStorageService adStorageService, @NotNull Context context, @NotNull AdManager adManager, @NotNull SessionManager sessionManager, @NotNull FrequencyCapService frequencyCapService, @NotNull TrackingEventManager trackingEventManager, boolean z10, @NotNull CoroutineDispatcher dispatcher, @NotNull s scope) {
        Intrinsics.checkNotNullParameter(adRequestCoordinator, "adRequestCoordinator");
        Intrinsics.checkNotNullParameter(sessionRepository, "sessionRepository");
        Intrinsics.checkNotNullParameter(adStorageService, "adStorageService");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(adManager, "adManager");
        Intrinsics.checkNotNullParameter(sessionManager, "sessionManager");
        Intrinsics.checkNotNullParameter(frequencyCapService, "frequencyCapService");
        Intrinsics.checkNotNullParameter(trackingEventManager, "trackingEventManager");
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.adRequestCoordinator = adRequestCoordinator;
        this.sessionRepository = sessionRepository;
        this.adStorageService = adStorageService;
        this.context = context;
        this.adManager = adManager;
        this.sessionManager = sessionManager;
        this.frequencyCapService = frequencyCapService;
        this.trackingEventManager = trackingEventManager;
        this.isTestAd = z10;
        this.dispatcher = dispatcher;
        this.scope = scope;
        this.onCachedAdDownloaded = new ArrayList();
        this.state = CacheState.Idle;
        this.frequencyCappedUnits = new LinkedHashSet();
        sessionManager.getOnSessionUpdateSuccess().add(new AnonymousClass1(this));
        adManager.getOnAdCycleCompleted().add(new AnonymousClass2(this));
        adManager.getOnAdCycleStatusChanged().add(new AnonymousClass3(this));
        frequencyCapService.getOnFrequencyCapResetCallbacks().add(new AnonymousClass4(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean evaluateCachingResults(List<? extends CacheResult> list) {
        boolean z10 = false;
        for (CacheResult cacheResult : list) {
            if (cacheResult instanceof CacheResult.Success) {
                CacheResult.Success success = (CacheResult.Success) cacheResult;
                List<InternalAudioAd> audioAds = success.getAudioAds();
                List<InternalAudioAd> list2 = audioAds;
                if (list2 == null || list2.isEmpty()) {
                    z10 = true;
                } else {
                    this.adStorageService.updateCachedAdUnit(success.getAdUnit(), audioAds);
                    Iterator<T> it = audioAds.iterator();
                    while (it.hasNext()) {
                        this.trackingEventManager.sendTrackingRequests(((InternalAudioAd) it.next()).getTrackingEvents().getAcknowledged());
                    }
                    onSuccessfulAdRequest();
                }
            } else if (cacheResult instanceof CacheResult.FrequencyCapReached) {
                this.frequencyCappedUnits.add(((CacheResult.FrequencyCapReached) cacheResult).getAdUnit());
            } else if (cacheResult instanceof CacheResult.Failure) {
                z10 = true;
            }
        }
        return !z10;
    }

    private final List<String> getAdUnits() {
        return b0.toList(this.adStorageService.getCachedAdSequences().keySet());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<String> identifyAdUnitsToCache() {
        List<String> adUnits = getAdUnits();
        ArrayList arrayList = new ArrayList();
        for (Object obj : adUnits) {
            String str = (String) obj;
            boolean zExists = this.adStorageService.exists(str);
            boolean zContains = this.frequencyCappedUnits.contains(str);
            if (!zExists && !zContains) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onAdCycleCompleted(AdPlaybackStatus adPlaybackStatus, AudiomobAdSequence audiomobAdSequence) {
        transitionTo(CacheState.Caching);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onAdCycleStatusChanged(AdPlaybackStatus adPlaybackStatus, AudiomobAdSequence audiomobAdSequence) {
        String adUnit;
        if (WhenMappings.$EnumSwitchMapping$0[adPlaybackStatus.ordinal()] != 1 || audiomobAdSequence == null || (adUnit = audiomobAdSequence.getAdUnit()) == null || !this.adStorageService.exists(adUnit)) {
            return;
        }
        this.adStorageService.updateCachedAdUnit(adUnit, b0.emptyList());
    }

    private final void onCachingEntry() {
        Job job = this.timerJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new C14541(null), 3, null);
    }

    private final void onDormantEntry() {
        Job job = this.timerJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onFrequencyCapReset() {
        this.frequencyCappedUnits.clear();
    }

    private final void onIdleEntry() {
        this.retryAttempts = 0;
        this.frequencyCappedUnits.clear();
    }

    private final void onRetryingEntry() {
        AdCache adCache = this.sessionRepository.getAdCache();
        if (this.retryAttempts >= (adCache != null ? adCache.getMaxRetries() : 8)) {
            transitionTo(CacheState.Dormant);
            return;
        }
        Double dValueOf = this.sessionRepository.getAdCache() != null ? Double.valueOf(r0.getRetryInterval()) : null;
        if (dValueOf == null) {
            transitionTo(CacheState.Dormant);
            return;
        }
        Job job = this.timerJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.timerJob = BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new C14551(dValueOf, this, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onSessionUpdateSuccess() {
        List<SessionAdUnitConfig> adUnits = this.sessionRepository.getAdUnits();
        ArrayList arrayList = new ArrayList();
        for (Object obj : adUnits) {
            if (((SessionAdUnitConfig) obj).getCachingEnabled()) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(b0.collectionSizeOrDefault(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((SessionAdUnitConfig) it.next()).getId());
        }
        if (arrayList2.isEmpty()) {
            arrayList2 = null;
        }
        if (arrayList2 == null) {
            return;
        }
        this.adStorageService.setCachedAdUnits(arrayList2);
        if (this.state == CacheState.Idle) {
            transitionTo(CacheState.Caching);
        }
    }

    private final void onSuccessfulAdRequest() {
        this.retryAttempts = 0;
        this.frequencyCappedUnits.clear();
        if (this.state == CacheState.Dormant) {
            transitionTo(CacheState.Idle);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object requestAdForUnit(java.lang.String r10, jc.c<? super com.audiomob.sdk.managers.CacheResult> r11) {
        /*
            r9 = this;
            boolean r0 = r11 instanceof com.audiomob.sdk.managers.AdCachingManager.C14561
            if (r0 == 0) goto L14
            r0 = r11
            com.audiomob.sdk.managers.AdCachingManager$requestAdForUnit$1 r0 = (com.audiomob.sdk.managers.AdCachingManager.C14561) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.label = r1
        L12:
            r7 = r0
            goto L1a
        L14:
            com.audiomob.sdk.managers.AdCachingManager$requestAdForUnit$1 r0 = new com.audiomob.sdk.managers.AdCachingManager$requestAdForUnit$1
            r0.<init>(r11)
            goto L12
        L1a:
            java.lang.Object r11 = r7.result
            java.lang.Object r0 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
            int r1 = r7.label
            r8 = 1
            if (r1 == 0) goto L37
            if (r1 != r8) goto L2f
            java.lang.Object r10 = r7.L$0
            java.lang.String r10 = (java.lang.String) r10
            kotlin.ResultKt.throwOnFailure(r11)     // Catch: java.lang.Exception -> L7c
            goto L4e
        L2f:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L37:
            kotlin.ResultKt.throwOnFailure(r11)
            com.audiomob.sdk.services.AdRequestCoordinator r1 = r9.adRequestCoordinator     // Catch: java.lang.Exception -> L7c
            android.content.Context r2 = r9.context     // Catch: java.lang.Exception -> L7c
            boolean r3 = r9.isTestAd     // Catch: java.lang.Exception -> L7c
            r7.L$0 = r10     // Catch: java.lang.Exception -> L7c
            r7.label = r8     // Catch: java.lang.Exception -> L7c
            r4 = 1
            r6 = 0
            r5 = r10
            java.lang.Object r11 = r1.requestAd(r2, r3, r4, r5, r6, r7)     // Catch: java.lang.Exception -> L7c
            if (r11 != r0) goto L4e
            return r0
        L4e:
            kotlin.Pair r11 = (kotlin.Pair) r11     // Catch: java.lang.Exception -> L7c
            java.lang.Object r0 = r11.getFirst()     // Catch: java.lang.Exception -> L7c
            com.audiomob.sdk.data.enums.AdRequestResult r0 = (com.audiomob.sdk.data.enums.AdRequestResult) r0     // Catch: java.lang.Exception -> L7c
            int[] r1 = com.audiomob.sdk.managers.AdCachingManager.WhenMappings.$EnumSwitchMapping$2     // Catch: java.lang.Exception -> L7c
            int r0 = r0.ordinal()     // Catch: java.lang.Exception -> L7c
            r0 = r1[r0]     // Catch: java.lang.Exception -> L7c
            if (r0 == r8) goto L76
            r1 = 2
            if (r0 == r1) goto L69
            com.audiomob.sdk.managers.CacheResult$Failure r11 = new com.audiomob.sdk.managers.CacheResult$Failure     // Catch: java.lang.Exception -> L7c
            r11.<init>(r10)     // Catch: java.lang.Exception -> L7c
            goto L81
        L69:
            com.audiomob.sdk.managers.CacheResult$Success r0 = new com.audiomob.sdk.managers.CacheResult$Success     // Catch: java.lang.Exception -> L7c
            java.lang.Object r11 = r11.getSecond()     // Catch: java.lang.Exception -> L7c
            java.util.List r11 = (java.util.List) r11     // Catch: java.lang.Exception -> L7c
            r0.<init>(r10, r11)     // Catch: java.lang.Exception -> L7c
            r11 = r0
            goto L81
        L76:
            com.audiomob.sdk.managers.CacheResult$FrequencyCapReached r11 = new com.audiomob.sdk.managers.CacheResult$FrequencyCapReached     // Catch: java.lang.Exception -> L7c
            r11.<init>(r10)     // Catch: java.lang.Exception -> L7c
            goto L81
        L7c:
            com.audiomob.sdk.managers.CacheResult$Failure r11 = new com.audiomob.sdk.managers.CacheResult$Failure
            r11.<init>(r10)
        L81:
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.audiomob.sdk.managers.AdCachingManager.requestAdForUnit(java.lang.String, jc.c):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void transitionTo(CacheState cacheState) {
        this.state = cacheState;
        int i10 = WhenMappings.$EnumSwitchMapping$1[cacheState.ordinal()];
        if (i10 == 1) {
            onIdleEntry();
            return;
        }
        if (i10 == 2) {
            onCachingEntry();
        } else if (i10 == 3) {
            onRetryingEntry();
        } else {
            if (i10 != 4) {
                return;
            }
            onDormantEntry();
        }
    }

    public final void cleanup() {
        this.sessionManager.getOnSessionUpdateSuccess().remove(new C14501(this));
        this.adManager.getOnAdCycleCompleted().remove(new C14512(this));
        this.adManager.getOnAdCycleStatusChanged().remove(new C14523(this));
        this.frequencyCapService.getOnFrequencyCapResetCallbacks().remove(new C14534(this));
        this.sessionManager.close();
        Job job = this.timerJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        CoroutineScopeKt.cancel$default(this.scope, null, 1, null);
    }

    @Override // com.audiomob.sdk.managers.CacheManagerProtocol
    @NotNull
    public List<oc.l> getOnCachedAdDownloaded() {
        return this.onCachedAdDownloaded;
    }

    @Override // com.audiomob.sdk.managers.CacheManagerProtocol
    public void setOnCachedAdDownloaded(@NotNull List<oc.l> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.onCachedAdDownloaded = list;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ AdCachingManager(AdRequestCoordinator adRequestCoordinator, SessionRepository sessionRepository, AdStorageService adStorageService, Context context, AdManager adManager, SessionManager sessionManager, FrequencyCapService frequencyCapService, TrackingEventManager trackingEventManager, boolean z10, CoroutineDispatcher coroutineDispatcher, s sVar, int i10, kotlin.jvm.internal.l lVar) {
        boolean z11 = (i10 & 256) != 0 ? false : z10;
        CoroutineDispatcher io2 = (i10 & 512) != 0 ? Dispatchers.getIO() : coroutineDispatcher;
        this(adRequestCoordinator, sessionRepository, adStorageService, context, adManager, sessionManager, frequencyCapService, trackingEventManager, z11, io2, (i10 & 1024) != 0 ? CoroutineScopeKt.CoroutineScope(io2.plus(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null))) : sVar);
    }
}
