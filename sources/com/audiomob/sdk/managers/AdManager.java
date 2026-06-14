package com.audiomob.sdk.managers;

import android.content.Context;
import com.audiomob.sdk.data.callbacks.AdPlaybackStatus;
import com.audiomob.sdk.data.callbacks.AudiomobAdSequence;
import com.audiomob.sdk.data.enums.AdPlaybackResult;
import com.audiomob.sdk.data.enums.FailureReason;
import com.audiomob.sdk.data.enums.PauseAdEnum;
import com.audiomob.sdk.data.enums.TrackingEvent;
import com.audiomob.sdk.data.models.AdConfiguration;
import com.audiomob.sdk.data.models.InternalAudioAd;
import com.audiomob.sdk.data.models.Moment;
import com.audiomob.sdk.interfaces.managers.IAdPauseManager;
import com.audiomob.sdk.interfaces.utility.IAMDebug;
import com.audiomob.sdk.services.FrequencyCapService;
import com.audiomob.sdk.services.VolumeService;
import com.audiomob.sdk.utility.InternetCheckService;
import com.vungle.ads.internal.protos.Sdk;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.ResultKt;
import kotlin.collections.b0;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.s;
import oc.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class AdManager {

    @NotNull
    private final Queue<InternalAudioAd> adQueue;

    @NotNull
    private final AdRetrievalService adRetrievalService;
    private boolean adSegmentStarted;

    @Nullable
    private AudiomobAdSequence adSequence;

    @Nullable
    private AdTimer adTimer;

    @NotNull
    private final IAMDebug amDebug;

    @NotNull
    private final AudiomobSettings audiomobSettings;

    @Nullable
    private Context currentContext;

    @NotNull
    private final DeviceManager deviceManager;

    @Nullable
    private AdPlaybackStatus finalPlaybackStatus;

    @NotNull
    private final FrequencyCapService frequencyCapService;

    @NotNull
    private final InternetCheckService internetCheckService;
    private boolean isCurrentAdMuted;

    @NotNull
    private final CoroutineDispatcher mainDispatcher;

    @NotNull
    private List<p> onAdCycleCompleted;

    @NotNull
    private List<p> onAdCycleFail;

    @NotNull
    private List<p> onAdCycleStatusChanged;

    @NotNull
    private final oc.a onAllPauseReasonsRemoved;

    @NotNull
    private final oc.l onFirstPauseReasonAdded;

    @NotNull
    private final oc.l onMuteStateChanged;

    @NotNull
    private final oc.l onPauseReasonAdded;

    @NotNull
    private List<oc.a> onSuccessfulAdRequest;

    @NotNull
    private final OpenMeasurementManager openMeasurementManager;

    @NotNull
    private final IAdPauseManager pauseManager;

    @NotNull
    private final PlaybackManager playbackManager;

    @NotNull
    private final AtomicBoolean requestInProgress;

    @NotNull
    private final s scope;
    private long totalSegmentDuration;

    @NotNull
    private final TrackingEventManager trackingEventManager;

    @NotNull
    private final UiManager uiManager;

    @NotNull
    private final VolumeService volumeService;

    /* JADX INFO: renamed from: com.audiomob.sdk.managers.AdManager$1, reason: invalid class name */
    /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements p {
        AnonymousClass1(Object obj) {
            super(2, obj, AdManager.class, "handleAdPlaybackResult", "handleAdPlaybackResult(Lcom/audiomob/sdk/data/enums/AdPlaybackResult;Ljava/lang/String;)V", 0);
        }

        @Override // oc.p
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke((AdPlaybackResult) obj, (String) obj2);
            return kotlin.m.f77947a;
        }

        public final void invoke(@NotNull AdPlaybackResult p02, @NotNull String p12) {
            Intrinsics.checkNotNullParameter(p02, "p0");
            Intrinsics.checkNotNullParameter(p12, "p1");
            ((AdManager) this.receiver).handleAdPlaybackResult(p02, p12);
        }
    }

    /* JADX INFO: renamed from: com.audiomob.sdk.managers.AdManager$2, reason: invalid class name */
    /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements oc.l {
        AnonymousClass2(Object obj) {
            super(1, obj, AdManager.class, "handleAdPlaybackStarted", "handleAdPlaybackStarted(Lcom/audiomob/sdk/data/models/InternalAudioAd;)V", 0);
        }

        @Override // oc.l
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((InternalAudioAd) obj);
            return kotlin.m.f77947a;
        }

        public final void invoke(@NotNull InternalAudioAd p02) {
            Intrinsics.checkNotNullParameter(p02, "p0");
            ((AdManager) this.receiver).handleAdPlaybackStarted(p02);
        }
    }

    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[AdPlaybackResult.values().length];
            try {
                iArr[AdPlaybackResult.FINISHED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AdPlaybackResult.FAILED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AdPlaybackResult.SKIPPED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[AdPlaybackResult.STOPPED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[AdPlaybackResult.CANCELED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[AdPlaybackResult.FINISHED_MUTED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.audiomob.sdk.managers.AdManager$requestAdAndPlay$1, reason: invalid class name and case insensitive filesystem */
    @kotlin.coroutines.jvm.internal.c(c = "com.audiomob.sdk.managers.AdManager", f = "AdManager.kt", i = {0, 0, 0}, l = {143}, m = "requestAdAndPlay", n = {"this", "configuration", "adUnitId"}, s = {"L$0", "L$1", "L$2"})
    static final class C14571 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C14571(jc.c<? super C14571> cVar) {
            super(cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AdManager.this.requestAdAndPlay(null, null, false, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.audiomob.sdk.managers.AdManager$requestAndPlayAdSegment$1, reason: invalid class name and case insensitive filesystem */
    @kotlin.coroutines.jvm.internal.c(c = "com.audiomob.sdk.managers.AdManager$requestAndPlayAdSegment$1", f = "AdManager.kt", i = {}, l = {Sdk.SDKError.Reason.INVALID_RI_ENDPOINT_VALUE}, m = "invokeSuspend", n = {}, s = {})
    static final class C14581 extends SuspendLambda implements p {
        final /* synthetic */ String $adUnitId;
        final /* synthetic */ AdConfiguration $configuration;
        final /* synthetic */ Context $context;
        final /* synthetic */ boolean $isTestAds;
        final /* synthetic */ Moment $moment;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C14581(Context context, AdConfiguration adConfiguration, boolean z10, String str, Moment moment, jc.c<? super C14581> cVar) {
            super(2, cVar);
            this.$context = context;
            this.$configuration = adConfiguration;
            this.$isTestAds = z10;
            this.$adUnitId = str;
            this.$moment = moment;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final jc.c<kotlin.m> create(@Nullable Object obj, @NotNull jc.c<?> cVar) {
            return AdManager.this.new C14581(this.$context, this.$configuration, this.$isTestAds, this.$adUnitId, this.$moment, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                AdManager.this.initializeAdTimer();
                AdManager adManager = AdManager.this;
                Context context = this.$context;
                AdConfiguration adConfiguration = this.$configuration;
                boolean z10 = this.$isTestAds;
                String str = this.$adUnitId;
                Moment moment = this.$moment;
                this.label = 1;
                if (adManager.requestAdAndPlay(context, adConfiguration, z10, str, moment, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return kotlin.m.f77947a;
        }

        @Override // oc.p
        @Nullable
        public final Object invoke(@NotNull s sVar, @Nullable jc.c<? super kotlin.m> cVar) {
            return ((C14581) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
        }
    }

    /* JADX INFO: renamed from: com.audiomob.sdk.managers.AdManager$unsubscribeCallback$1, reason: invalid class name and case insensitive filesystem */
    /* synthetic */ class C14591 extends FunctionReferenceImpl implements p {
        C14591(Object obj) {
            super(2, obj, AdManager.class, "handleAdPlaybackResult", "handleAdPlaybackResult(Lcom/audiomob/sdk/data/enums/AdPlaybackResult;Ljava/lang/String;)V", 0);
        }

        @Override // oc.p
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke((AdPlaybackResult) obj, (String) obj2);
            return kotlin.m.f77947a;
        }

        public final void invoke(@NotNull AdPlaybackResult p02, @NotNull String p12) {
            Intrinsics.checkNotNullParameter(p02, "p0");
            Intrinsics.checkNotNullParameter(p12, "p1");
            ((AdManager) this.receiver).handleAdPlaybackResult(p02, p12);
        }
    }

    /* JADX INFO: renamed from: com.audiomob.sdk.managers.AdManager$unsubscribeCallback$2, reason: invalid class name and case insensitive filesystem */
    /* synthetic */ class C14602 extends FunctionReferenceImpl implements oc.l {
        C14602(Object obj) {
            super(1, obj, AdManager.class, "handleAdPlaybackStarted", "handleAdPlaybackStarted(Lcom/audiomob/sdk/data/models/InternalAudioAd;)V", 0);
        }

        @Override // oc.l
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((InternalAudioAd) obj);
            return kotlin.m.f77947a;
        }

        public final void invoke(@NotNull InternalAudioAd p02) {
            Intrinsics.checkNotNullParameter(p02, "p0");
            ((AdManager) this.receiver).handleAdPlaybackStarted(p02);
        }
    }

    public AdManager(@NotNull DeviceManager deviceManager, @NotNull PlaybackManager playbackManager, @NotNull UiManager uiManager, @NotNull OpenMeasurementManager openMeasurementManager, @NotNull FrequencyCapService frequencyCapService, @NotNull AudiomobSettings audiomobSettings, @NotNull IAMDebug amDebug, @NotNull AdRetrievalService adRetrievalService, @NotNull VolumeService volumeService, @NotNull TrackingEventManager trackingEventManager, @NotNull InternetCheckService internetCheckService, @NotNull IAdPauseManager pauseManager, @NotNull CoroutineDispatcher mainDispatcher, @NotNull s scope) {
        Intrinsics.checkNotNullParameter(deviceManager, "deviceManager");
        Intrinsics.checkNotNullParameter(playbackManager, "playbackManager");
        Intrinsics.checkNotNullParameter(uiManager, "uiManager");
        Intrinsics.checkNotNullParameter(openMeasurementManager, "openMeasurementManager");
        Intrinsics.checkNotNullParameter(frequencyCapService, "frequencyCapService");
        Intrinsics.checkNotNullParameter(audiomobSettings, "audiomobSettings");
        Intrinsics.checkNotNullParameter(amDebug, "amDebug");
        Intrinsics.checkNotNullParameter(adRetrievalService, "adRetrievalService");
        Intrinsics.checkNotNullParameter(volumeService, "volumeService");
        Intrinsics.checkNotNullParameter(trackingEventManager, "trackingEventManager");
        Intrinsics.checkNotNullParameter(internetCheckService, "internetCheckService");
        Intrinsics.checkNotNullParameter(pauseManager, "pauseManager");
        Intrinsics.checkNotNullParameter(mainDispatcher, "mainDispatcher");
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.deviceManager = deviceManager;
        this.playbackManager = playbackManager;
        this.uiManager = uiManager;
        this.openMeasurementManager = openMeasurementManager;
        this.frequencyCapService = frequencyCapService;
        this.audiomobSettings = audiomobSettings;
        this.amDebug = amDebug;
        this.adRetrievalService = adRetrievalService;
        this.volumeService = volumeService;
        this.trackingEventManager = trackingEventManager;
        this.internetCheckService = internetCheckService;
        this.pauseManager = pauseManager;
        this.mainDispatcher = mainDispatcher;
        this.scope = scope;
        this.adQueue = new ConcurrentLinkedQueue();
        this.onAdCycleStatusChanged = new ArrayList();
        this.onAdCycleFail = new ArrayList();
        this.onAdCycleCompleted = new ArrayList();
        this.onSuccessfulAdRequest = new ArrayList();
        this.requestInProgress = new AtomicBoolean(false);
        oc.l lVar = new oc.l() { // from class: com.audiomob.sdk.managers.AdManager$onMuteStateChanged$1
            {
                super(1);
            }

            @Override // oc.l
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke(((Boolean) obj).booleanValue());
                return kotlin.m.f77947a;
            }

            public final void invoke(boolean z10) {
                this.this$0.isCurrentAdMuted = z10;
                IAMDebug iAMDebug = this.this$0.amDebug;
                StringBuilder sb2 = new StringBuilder();
                sb2.append("Ad mute state changed: ");
                sb2.append(z10 ? "muted" : "unmuted");
                iAMDebug.log(sb2.toString());
            }
        };
        this.onMuteStateChanged = lVar;
        oc.l lVar2 = new oc.l() { // from class: com.audiomob.sdk.managers.AdManager$onFirstPauseReasonAdded$1
            {
                super(1);
            }

            @Override // oc.l
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((PauseAdEnum) obj);
                return kotlin.m.f77947a;
            }

            public final void invoke(@NotNull PauseAdEnum it) {
                Intrinsics.checkNotNullParameter(it, "it");
                AdTimer adTimer = this.this$0.adTimer;
                if (adTimer != null) {
                    adTimer.pauseTimer();
                }
            }
        };
        this.onFirstPauseReasonAdded = lVar2;
        oc.l lVar3 = new oc.l() { // from class: com.audiomob.sdk.managers.AdManager$onPauseReasonAdded$1
            {
                super(1);
            }

            @Override // oc.l
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((PauseAdEnum) obj);
                return kotlin.m.f77947a;
            }

            public final void invoke(@NotNull PauseAdEnum pauseReason) {
                Intrinsics.checkNotNullParameter(pauseReason, "pauseReason");
                PauseAdEnum pauseAdEnum = PauseAdEnum.PauseMethodCalled;
                if (pauseReason != pauseAdEnum || this.this$0.getAdSegmentStarted()) {
                    return;
                }
                this.this$0.pauseManager.removePauseReason(pauseAdEnum);
                this.this$0.amDebug.log("Can't pause ad, no ad is playing.");
            }
        };
        this.onPauseReasonAdded = lVar3;
        oc.a aVar = new oc.a() { // from class: com.audiomob.sdk.managers.AdManager$onAllPauseReasonsRemoved$1
            {
                super(0);
            }

            @Override // oc.a
            public /* bridge */ /* synthetic */ Object invoke() {
                m4598invoke();
                return kotlin.m.f77947a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m4598invoke() {
                AdTimer adTimer = this.this$0.adTimer;
                if (adTimer != null) {
                    adTimer.resumeTimer();
                }
            }
        };
        this.onAllPauseReasonsRemoved = aVar;
        playbackManager.getOnAdPlaybackCompleted().add(new AnonymousClass1(this));
        playbackManager.getOnAdPlaybackStarted().add(new AnonymousClass2(this));
        playbackManager.getOnMuteStateChanged().add(lVar);
        pauseManager.getOnFirstPauseReasonAdded().add(lVar2);
        pauseManager.getOnPauseReasonAdded().add(lVar3);
        pauseManager.getOnAllPauseReasonsRemoved().add(aVar);
    }

    private final void finishAdSegment() {
        AudiomobAdSequence audiomobAdSequence;
        this.deviceManager.releaseAudioFocusForAds();
        this.deviceManager.setAd(null);
        this.adQueue.clear();
        this.adSegmentStarted = false;
        this.uiManager.onAdPlaybackCompleted();
        this.openMeasurementManager.stopMeasurement$Audiomob_android_sdk_release();
        this.playbackManager.resetPlayer();
        AdPlaybackStatus adPlaybackStatus = this.finalPlaybackStatus;
        AdPlaybackStatus adPlaybackStatus2 = adPlaybackStatus == null ? AdPlaybackStatus.FINISHED : adPlaybackStatus;
        if (adPlaybackStatus == AdPlaybackStatus.FAILED && (audiomobAdSequence = this.adSequence) != null) {
            Iterator<T> it = this.onAdCycleFail.iterator();
            while (it.hasNext()) {
                ((p) it.next()).invoke(audiomobAdSequence.getAdUnit(), FailureReason.PLAYBACK_FAILED);
            }
        }
        Iterator<T> it2 = this.onAdCycleCompleted.iterator();
        while (it2.hasNext()) {
            ((p) it2.next()).invoke(adPlaybackStatus2, this.adSequence);
        }
        this.adSequence = null;
        this.finalPlaybackStatus = null;
        this.amDebug.log("Ad segment playback completed.");
        this.requestInProgress.set(false);
        IAdPauseManager iAdPauseManager = this.pauseManager;
        PauseAdEnum pauseAdEnum = PauseAdEnum.PauseMethodCalled;
        if (iAdPauseManager.hasPauseReason(pauseAdEnum)) {
            this.pauseManager.removePauseReason(pauseAdEnum);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleAdPlaybackResult(AdPlaybackResult adPlaybackResult, String str) {
        AdTimer adTimer = this.adTimer;
        if (adTimer != null) {
            adTimer.stopTimer();
        }
        switch (WhenMappings.$EnumSwitchMapping$0[adPlaybackResult.ordinal()]) {
            case 1:
            case 2:
                handleFinishedOrFailed(adPlaybackResult);
                break;
            case 3:
            case 4:
            case 5:
            case 6:
                handleInterruptedOrMuted(adPlaybackResult, str);
                break;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleAdPlaybackStarted(InternalAudioAd internalAudioAd) {
        AdTimer adTimer = this.adTimer;
        if (adTimer != null) {
            adTimer.startTimer();
        }
        if (this.adSegmentStarted) {
            return;
        }
        Iterator<T> it = this.onAdCycleStatusChanged.iterator();
        while (it.hasNext()) {
            ((p) it.next()).invoke(AdPlaybackStatus.STARTED, this.adSequence);
        }
        this.frequencyCapService.updateImpressions(internalAudioAd.getAdUnitId());
        this.adSegmentStarted = true;
    }

    private final void handleFinishedOrFailed(AdPlaybackResult adPlaybackResult) {
        AdPlaybackStatus adPlaybackStatus;
        if (!this.adQueue.isEmpty()) {
            this.openMeasurementManager.stopMeasurement$Audiomob_android_sdk_release();
            playNextAd();
            return;
        }
        if (adPlaybackResult == AdPlaybackResult.FINISHED) {
            Iterator<T> it = this.onAdCycleStatusChanged.iterator();
            while (it.hasNext()) {
                ((p) it.next()).invoke(AdPlaybackStatus.FINISHED, this.adSequence);
            }
            adPlaybackStatus = AdPlaybackStatus.FINISHED;
        } else {
            Iterator<T> it2 = this.onAdCycleStatusChanged.iterator();
            while (it2.hasNext()) {
                ((p) it2.next()).invoke(AdPlaybackStatus.FAILED, this.adSequence);
            }
            adPlaybackStatus = AdPlaybackStatus.FAILED;
        }
        this.finalPlaybackStatus = adPlaybackStatus;
        finishAdSegment();
    }

    private final void handleInterruptedOrMuted(AdPlaybackResult adPlaybackResult, String str) {
        AdPlaybackStatus adPlaybackStatus;
        int i10 = WhenMappings.$EnumSwitchMapping$0[adPlaybackResult.ordinal()];
        if (i10 == 3) {
            adPlaybackStatus = AdPlaybackStatus.SKIPPED;
        } else if (i10 == 4) {
            adPlaybackStatus = AdPlaybackStatus.STOPPED;
        } else if (i10 == 5) {
            adPlaybackStatus = AdPlaybackStatus.CANCELED;
        } else if (i10 != 6) {
            this.amDebug.log("Unexpected AdPlaybackResult in handleInterruptedOrMuted: " + adPlaybackResult);
            adPlaybackStatus = AdPlaybackStatus.FAILED;
        } else {
            adPlaybackStatus = AdPlaybackStatus.FINISHED;
        }
        this.finalPlaybackStatus = adPlaybackStatus;
        AudiomobAdSequence audiomobAdSequence = this.adSequence;
        if (audiomobAdSequence == null) {
            audiomobAdSequence = new AudiomobAdSequence(str, b0.emptyList(), 0.0f);
        }
        this.adSequence = audiomobAdSequence;
        Iterator<T> it = this.onAdCycleStatusChanged.iterator();
        while (it.hasNext()) {
            ((p) it.next()).invoke(adPlaybackStatus, this.adSequence);
        }
        finishAdSegment();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void initializeAdTimer() {
        AdTimer adTimer = this.adTimer;
        if (adTimer != null) {
            adTimer.cleanup();
        }
        this.isCurrentAdMuted = false;
        AdTimer adTimer2 = new AdTimer(this.amDebug, null, 2, null);
        adTimer2.setOnTimerCompleted(new oc.a() { // from class: com.audiomob.sdk.managers.AdManager$initializeAdTimer$1$1
            {
                super(0);
            }

            @Override // oc.a
            public /* bridge */ /* synthetic */ Object invoke() {
                m4595invoke();
                return kotlin.m.f77947a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m4595invoke() {
                this.this$0.playbackManager.adFinishedPlayback(this.this$0.isCurrentAdMuted ? AdPlaybackResult.FINISHED_MUTED : AdPlaybackResult.FINISHED);
            }
        });
        adTimer2.setOnCountdownUpdate(new oc.l() { // from class: com.audiomob.sdk.managers.AdManager$initializeAdTimer$1$2
            {
                super(1);
            }

            @Override // oc.l
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke(((Number) obj).longValue());
                return kotlin.m.f77947a;
            }

            public final void invoke(long j10) {
                if (this.this$0.audiomobSettings.getBackgroundModeEnabled()) {
                    return;
                }
                this.this$0.uiManager.updateCountdownFromTimer(j10);
            }
        });
        adTimer2.setOnProgressUpdate(new oc.l() { // from class: com.audiomob.sdk.managers.AdManager$initializeAdTimer$1$3
            {
                super(1);
            }

            @Override // oc.l
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke(((Number) obj).floatValue());
                return kotlin.m.f77947a;
            }

            public final void invoke(float f10) {
                if (this.this$0.audiomobSettings.getBackgroundModeEnabled()) {
                    return;
                }
                this.this$0.uiManager.updateProgressFromTimer(f10);
            }
        });
        adTimer2.setOnQuartileEvent(new oc.l() { // from class: com.audiomob.sdk.managers.AdManager$initializeAdTimer$1$4
            {
                super(1);
            }

            @Override // oc.l
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((TrackingEvent) obj);
                return kotlin.m.f77947a;
            }

            public final void invoke(@NotNull TrackingEvent trackingEvent) {
                Intrinsics.checkNotNullParameter(trackingEvent, "trackingEvent");
                this.this$0.trackingEventManager.adProgressUpdate(trackingEvent);
            }
        });
        adTimer2.setOnSkipDelayReached(new oc.a() { // from class: com.audiomob.sdk.managers.AdManager$initializeAdTimer$1$5
            {
                super(0);
            }

            @Override // oc.a
            public /* bridge */ /* synthetic */ Object invoke() {
                m4596invoke();
                return kotlin.m.f77947a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m4596invoke() {
                if (this.this$0.audiomobSettings.getBackgroundModeEnabled()) {
                    return;
                }
                this.this$0.uiManager.showSkipButton();
            }
        });
        adTimer2.setOnMuteDelayReached(new oc.a() { // from class: com.audiomob.sdk.managers.AdManager$initializeAdTimer$1$6
            {
                super(0);
            }

            @Override // oc.a
            public /* bridge */ /* synthetic */ Object invoke() {
                m4597invoke();
                return kotlin.m.f77947a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m4597invoke() {
                if (this.this$0.audiomobSettings.getBackgroundModeEnabled()) {
                    return;
                }
                this.this$0.uiManager.showMuteButton();
            }
        });
        this.adTimer = adTimer2;
    }

    private final boolean isCurrentVolumeBelowThreshold(InternalAudioAd internalAudioAd) {
        return this.volumeService.getCurrentVolume() < internalAudioAd.getFeatures().getPlayback().getVolumeThreshold();
    }

    private final void playNextAd() {
        Context context = this.currentContext;
        if (context == null) {
            this.amDebug.print("Context is null, cannot play next ad.");
            finishAdSegment();
            return;
        }
        InternalAudioAd internalAudioAdPoll = this.adQueue.poll();
        if (internalAudioAdPoll == null) {
            finishAdSegment();
            return;
        }
        if (isCurrentVolumeBelowThreshold(internalAudioAdPoll) && internalAudioAdPoll.isSkippable()) {
            this.amDebug.print("Current volume is below threshold for " + internalAudioAdPoll.getAdUnitId());
            handleAdPlaybackResult(AdPlaybackResult.SKIPPED, internalAudioAdPoll.getAdUnitId());
            return;
        }
        this.deviceManager.setAd(internalAudioAdPoll);
        AdTimer adTimer = this.adTimer;
        if (adTimer != null) {
            adTimer.setAd(internalAudioAdPoll);
        }
        if (!this.audiomobSettings.getBackgroundModeEnabled()) {
            this.uiManager.setProgressBarMaxValue(internalAudioAdPoll.getFeatures().getProgressBar().getDuration());
        }
        this.playbackManager.playAd(context, internalAudioAdPoll);
        this.uiManager.playAd(internalAudioAdPoll);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object requestAdAndPlay(android.content.Context r10, com.audiomob.sdk.data.models.AdConfiguration r11, boolean r12, java.lang.String r13, com.audiomob.sdk.data.models.Moment r14, jc.c<? super kotlin.m> r15) {
        /*
            Method dump skipped, instruction units count: 444
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.audiomob.sdk.managers.AdManager.requestAdAndPlay(android.content.Context, com.audiomob.sdk.data.models.AdConfiguration, boolean, java.lang.String, com.audiomob.sdk.data.models.Moment, jc.c):java.lang.Object");
    }

    static /* synthetic */ Object requestAdAndPlay$default(AdManager adManager, Context context, AdConfiguration adConfiguration, boolean z10, String str, Moment moment, jc.c cVar, int i10, Object obj) {
        if ((i10 & 16) != 0) {
            moment = null;
        }
        return adManager.requestAdAndPlay(context, adConfiguration, z10, str, moment, cVar);
    }

    public static /* synthetic */ void requestAndPlayAdSegment$default(AdManager adManager, Context context, AdConfiguration adConfiguration, boolean z10, String str, Moment moment, int i10, Object obj) {
        if ((i10 & 16) != 0) {
            moment = null;
        }
        adManager.requestAndPlayAdSegment(context, adConfiguration, z10, str, moment);
    }

    public final boolean getAdSegmentStarted() {
        return this.adSegmentStarted;
    }

    @Nullable
    public final AudiomobAdSequence getAdSequence() {
        return this.adSequence;
    }

    @NotNull
    public final List<p> getOnAdCycleCompleted() {
        return this.onAdCycleCompleted;
    }

    @NotNull
    public final List<p> getOnAdCycleFail() {
        return this.onAdCycleFail;
    }

    @NotNull
    public final List<p> getOnAdCycleStatusChanged() {
        return this.onAdCycleStatusChanged;
    }

    @NotNull
    public final List<oc.a> getOnSuccessfulAdRequest() {
        return this.onSuccessfulAdRequest;
    }

    public final void requestAndPlayAdSegment(@NotNull Context context, @Nullable AdConfiguration adConfiguration, boolean z10, @NotNull String adUnitId, @Nullable Moment moment) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(adUnitId, "adUnitId");
        if (!this.requestInProgress.compareAndSet(false, true)) {
            this.amDebug.print("Ad request already in progress. Ignoring new request.");
            return;
        }
        this.currentContext = context;
        this.adSequence = new AudiomobAdSequence(adUnitId, b0.emptyList(), 0.0f);
        BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new C14581(context, adConfiguration, z10, adUnitId, moment, null), 3, null);
    }

    public final void setAdSegmentStarted(boolean z10) {
        this.adSegmentStarted = z10;
    }

    public final void setAdSequence(@Nullable AudiomobAdSequence audiomobAdSequence) {
        this.adSequence = audiomobAdSequence;
    }

    public final void setOnAdCycleCompleted(@NotNull List<p> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.onAdCycleCompleted = list;
    }

    public final void setOnAdCycleFail(@NotNull List<p> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.onAdCycleFail = list;
    }

    public final void setOnAdCycleStatusChanged(@NotNull List<p> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.onAdCycleStatusChanged = list;
    }

    public final void setOnSuccessfulAdRequest(@NotNull List<oc.a> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.onSuccessfulAdRequest = list;
    }

    public final void skipAd() {
        this.playbackManager.skipAd$Audiomob_android_sdk_release();
    }

    public final void stopAd() {
        this.playbackManager.stopAd$Audiomob_android_sdk_release();
    }

    public final void unsubscribeCallback() {
        this.playbackManager.getOnAdPlaybackCompleted().remove(new C14591(this));
        this.playbackManager.getOnAdPlaybackStarted().remove(new C14602(this));
        this.playbackManager.getOnMuteStateChanged().remove(this.onMuteStateChanged);
        this.pauseManager.getOnFirstPauseReasonAdded().remove(this.onFirstPauseReasonAdded);
        this.pauseManager.getOnAllPauseReasonsRemoved().remove(this.onAllPauseReasonsRemoved);
        this.pauseManager.getOnPauseReasonAdded().remove(this.onPauseReasonAdded);
        AdTimer adTimer = this.adTimer;
        if (adTimer != null) {
            adTimer.cleanup();
        }
        CoroutineScopeKt.cancel$default(this.scope, null, 1, null);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ AdManager(DeviceManager deviceManager, PlaybackManager playbackManager, UiManager uiManager, OpenMeasurementManager openMeasurementManager, FrequencyCapService frequencyCapService, AudiomobSettings audiomobSettings, IAMDebug iAMDebug, AdRetrievalService adRetrievalService, VolumeService volumeService, TrackingEventManager trackingEventManager, InternetCheckService internetCheckService, IAdPauseManager iAdPauseManager, CoroutineDispatcher coroutineDispatcher, s sVar, int i10, kotlin.jvm.internal.l lVar) {
        CoroutineDispatcher main = (i10 & 4096) != 0 ? Dispatchers.getMain() : coroutineDispatcher;
        this(deviceManager, playbackManager, uiManager, openMeasurementManager, frequencyCapService, audiomobSettings, iAMDebug, adRetrievalService, volumeService, trackingEventManager, internetCheckService, iAdPauseManager, main, (i10 & 8192) != 0 ? CoroutineScopeKt.CoroutineScope(main.plus(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null))) : sVar);
    }
}
