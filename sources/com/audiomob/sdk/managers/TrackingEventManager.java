package com.audiomob.sdk.managers;

import android.view.View;
import com.audiomob.sdk.data.enums.AdPlaybackResult;
import com.audiomob.sdk.data.enums.PauseAdEnum;
import com.audiomob.sdk.data.enums.TrackingEvent;
import com.audiomob.sdk.data.models.InternalAudioAd;
import com.audiomob.sdk.data.network.Resource;
import com.audiomob.sdk.data.responses.AdCompanionBanner;
import com.audiomob.sdk.data.responses.BannerTrackingEvents;
import com.audiomob.sdk.data.responses.PlayBackEventResponse;
import com.audiomob.sdk.interfaces.managers.ITrackingEventManager;
import com.audiomob.sdk.interfaces.utility.IAudiomobApi;
import com.audiomob.sdk.interfaces.utility.ISafeCall;
import com.audiomob.sdk.repositories.SessionRepository;
import com.audiomob.sdk.utility.ApplicationUtility;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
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
import retrofit2.Response;

/* JADX INFO: loaded from: classes3.dex */
public final class TrackingEventManager implements ISafeCall, ITrackingEventManager {

    @NotNull
    private final oc.l adMuteStateChangedListener;

    @NotNull
    private final oc.l adPausedListener;

    @NotNull
    private final p adPlaybackCompletedListener;

    @NotNull
    private final oc.l adPlaybackStartedListener;

    @NotNull
    private final oc.l adReadyToPlayListener;

    @NotNull
    private final oc.a adResumeListener;

    @NotNull
    private final AudiomobSettings audiomobSettings;

    @NotNull
    private final oc.b bannerDisplayedListener;

    @NotNull
    private final ClickthroughManager clickthroughManager;

    @NotNull
    private final oc.l clickthroughPerformedListener;

    @Nullable
    private InternalAudioAd internalAudioAd;

    @NotNull
    private final CoroutineDispatcher mainDispatcher;

    @NotNull
    private final NetworkModule networkModule;

    @NotNull
    private List<oc.l> onTrackingEventFired;

    @NotNull
    private final PlaybackManager playbackManager;

    @Nullable
    private TrackingEvent previousTrackingEvent;

    @NotNull
    private final s scope;

    @NotNull
    private final SessionRepository sessionRepository;

    @NotNull
    private final UiManager uiManager;

    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[AdPlaybackResult.values().length];
            try {
                iArr[AdPlaybackResult.FINISHED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AdPlaybackResult.SKIPPED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AdPlaybackResult.STOPPED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[AdPlaybackResult.CANCELED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[AdPlaybackResult.FINISHED_MUTED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[TrackingEvent.values().length];
            try {
                iArr2[TrackingEvent.Stopped.ordinal()] = 1;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[TrackingEvent.Cancel.ordinal()] = 2;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[TrackingEvent.Impression.ordinal()] = 3;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr2[TrackingEvent.Start.ordinal()] = 4;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr2[TrackingEvent.BannerView.ordinal()] = 5;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr2[TrackingEvent.FirstQuartile.ordinal()] = 6;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr2[TrackingEvent.Midpoint.ordinal()] = 7;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr2[TrackingEvent.ThirdQuartile.ordinal()] = 8;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr2[TrackingEvent.Complete.ordinal()] = 9;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr2[TrackingEvent.Pause.ordinal()] = 10;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr2[TrackingEvent.Resume.ordinal()] = 11;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr2[TrackingEvent.Skip.ordinal()] = 12;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr2[TrackingEvent.Clickthrough.ordinal()] = 13;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr2[TrackingEvent.Acknowledged.ordinal()] = 14;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr2[TrackingEvent.AttemptStart.ordinal()] = 15;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                iArr2[TrackingEvent.Muted.ordinal()] = 16;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                iArr2[TrackingEvent.Unmuted.ordinal()] = 17;
            } catch (NoSuchFieldError unused22) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    /* JADX INFO: renamed from: com.audiomob.sdk.managers.TrackingEventManager$doFireTrackingEvent$2, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "com.audiomob.sdk.managers.TrackingEventManager$doFireTrackingEvent$2", f = "TrackingEventManager.kt", i = {}, l = {181}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements oc.l {
        final /* synthetic */ String $baseUrl;
        final /* synthetic */ String $pathUrl;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(String str, String str2, jc.c<? super AnonymousClass2> cVar) {
            super(1, cVar);
            this.$baseUrl = str;
            this.$pathUrl = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final jc.c<kotlin.m> create(@NotNull jc.c<?> cVar) {
            return TrackingEventManager.this.new AnonymousClass2(this.$baseUrl, this.$pathUrl, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                if (TrackingEventManager.this.getAudiomobSettings().getApiKey() == null) {
                    return null;
                }
                TrackingEventManager trackingEventManager = TrackingEventManager.this;
                String str = this.$baseUrl;
                String str2 = this.$pathUrl;
                IAudiomobApi iAudiomobApiProvideAdsApi = trackingEventManager.networkModule.provideAdsApi(str, trackingEventManager.sessionRepository.getRequestTimeout());
                this.label = 1;
                obj = iAudiomobApiProvideAdsApi.sendPlaybackIntervalEvents(str2, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return (Response) obj;
        }

        @Override // oc.l
        @Nullable
        public final Object invoke(@Nullable jc.c<? super Response<PlayBackEventResponse>> cVar) {
            return ((AnonymousClass2) create(cVar)).invokeSuspend(kotlin.m.f77947a);
        }
    }

    /* JADX INFO: renamed from: com.audiomob.sdk.managers.TrackingEventManager$fireAdPausedTrackingEvent$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "com.audiomob.sdk.managers.TrackingEventManager$fireAdPausedTrackingEvent$1", f = "TrackingEventManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements p {
        int label;

        AnonymousClass1(jc.c<? super AnonymousClass1> cVar) {
            super(2, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final jc.c<kotlin.m> create(@Nullable Object obj, @NotNull jc.c<?> cVar) {
            return TrackingEventManager.this.new AnonymousClass1(cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            TrackingEventManager.this.fireTrackingEvent(TrackingEvent.Pause);
            return kotlin.m.f77947a;
        }

        @Override // oc.p
        @Nullable
        public final Object invoke(@NotNull s sVar, @Nullable jc.c<? super kotlin.m> cVar) {
            return ((AnonymousClass1) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
        }
    }

    public TrackingEventManager(@NotNull AudiomobSettings audiomobSettings, @NotNull ClickthroughManager clickthroughManager, @NotNull NetworkModule networkModule, @NotNull PlaybackManager playbackManager, @NotNull UiManager uiManager, @NotNull SessionRepository sessionRepository, @NotNull s scope, @NotNull CoroutineDispatcher mainDispatcher) {
        Intrinsics.checkNotNullParameter(audiomobSettings, "audiomobSettings");
        Intrinsics.checkNotNullParameter(clickthroughManager, "clickthroughManager");
        Intrinsics.checkNotNullParameter(networkModule, "networkModule");
        Intrinsics.checkNotNullParameter(playbackManager, "playbackManager");
        Intrinsics.checkNotNullParameter(uiManager, "uiManager");
        Intrinsics.checkNotNullParameter(sessionRepository, "sessionRepository");
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(mainDispatcher, "mainDispatcher");
        this.audiomobSettings = audiomobSettings;
        this.clickthroughManager = clickthroughManager;
        this.networkModule = networkModule;
        this.playbackManager = playbackManager;
        this.uiManager = uiManager;
        this.sessionRepository = sessionRepository;
        this.scope = scope;
        this.mainDispatcher = mainDispatcher;
        this.onTrackingEventFired = new ArrayList();
        oc.b bVar = new oc.b() { // from class: com.audiomob.sdk.managers.TrackingEventManager$bannerDisplayedListener$1
            {
                super(10);
            }

            @Override // oc.b
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9, Object obj10) {
                invoke(((Boolean) obj).booleanValue(), (View) obj2, (InternalAudioAd) obj3, (View) obj4, (View) obj5, (View) obj6, (View) obj7, (View) obj8, (View) obj9, (View) obj10);
                return kotlin.m.f77947a;
            }

            public final void invoke(boolean z10, @Nullable View view, @Nullable InternalAudioAd internalAudioAd, @Nullable View view2, @Nullable View view3, @Nullable View view4, @Nullable View view5, @Nullable View view6, @Nullable View view7, @Nullable View view8) {
                this.this$0.onBannerImageDisplayed(z10);
            }
        };
        this.bannerDisplayedListener = bVar;
        oc.l lVar = new oc.l() { // from class: com.audiomob.sdk.managers.TrackingEventManager$adPlaybackStartedListener$1
            {
                super(1);
            }

            @Override // oc.l
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((InternalAudioAd) obj);
                return kotlin.m.f77947a;
            }

            public final void invoke(@NotNull InternalAudioAd it) {
                Intrinsics.checkNotNullParameter(it, "it");
                this.this$0.previousTrackingEvent = null;
                this.this$0.onTrackingEventReceived(TrackingEvent.Start);
                this.this$0.onTrackingEventReceived(TrackingEvent.Impression);
            }
        };
        this.adPlaybackStartedListener = lVar;
        p pVar = new p() { // from class: com.audiomob.sdk.managers.TrackingEventManager$adPlaybackCompletedListener$1
            {
                super(2);
            }

            @Override // oc.p
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                invoke((AdPlaybackResult) obj, (String) obj2);
                return kotlin.m.f77947a;
            }

            public final void invoke(@NotNull AdPlaybackResult adPlaybackResult, @NotNull String str) {
                Intrinsics.checkNotNullParameter(adPlaybackResult, "adPlaybackResult");
                Intrinsics.checkNotNullParameter(str, "<anonymous parameter 1>");
                this.this$0.fireAdPlaybackCompleted(adPlaybackResult);
            }
        };
        this.adPlaybackCompletedListener = pVar;
        oc.a aVar = new oc.a() { // from class: com.audiomob.sdk.managers.TrackingEventManager$adResumeListener$1
            {
                super(0);
            }

            @Override // oc.a
            public /* bridge */ /* synthetic */ Object invoke() {
                m4610invoke();
                return kotlin.m.f77947a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m4610invoke() {
                this.this$0.onTrackingEventReceived(TrackingEvent.Resume);
            }
        };
        this.adResumeListener = aVar;
        oc.l lVar2 = new oc.l() { // from class: com.audiomob.sdk.managers.TrackingEventManager$adPausedListener$1
            {
                super(1);
            }

            @Override // oc.l
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((PauseAdEnum) obj);
                return kotlin.m.f77947a;
            }

            public final void invoke(@NotNull PauseAdEnum pauseAdType) {
                Intrinsics.checkNotNullParameter(pauseAdType, "pauseAdType");
                this.this$0.fireAdPausedTrackingEvent(pauseAdType);
            }
        };
        this.adPausedListener = lVar2;
        oc.l lVar3 = new oc.l() { // from class: com.audiomob.sdk.managers.TrackingEventManager$clickthroughPerformedListener$1
            {
                super(1);
            }

            @Override // oc.l
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((String) obj);
                return kotlin.m.f77947a;
            }

            public final void invoke(@Nullable String str) {
                this.this$0.onTrackingEventReceived(TrackingEvent.Clickthrough);
            }
        };
        this.clickthroughPerformedListener = lVar3;
        oc.l lVar4 = new oc.l() { // from class: com.audiomob.sdk.managers.TrackingEventManager$adReadyToPlayListener$1
            {
                super(1);
            }

            @Override // oc.l
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((InternalAudioAd) obj);
                return kotlin.m.f77947a;
            }

            public final void invoke(@NotNull InternalAudioAd it) {
                Intrinsics.checkNotNullParameter(it, "it");
                this.this$0.internalAudioAd = it;
            }
        };
        this.adReadyToPlayListener = lVar4;
        oc.l lVar5 = new oc.l() { // from class: com.audiomob.sdk.managers.TrackingEventManager$adMuteStateChangedListener$1
            {
                super(1);
            }

            @Override // oc.l
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke(((Boolean) obj).booleanValue());
                return kotlin.m.f77947a;
            }

            public final void invoke(boolean z10) {
                if (z10) {
                    this.this$0.onTrackingEventReceived(TrackingEvent.Muted);
                } else {
                    this.this$0.onTrackingEventReceived(TrackingEvent.Unmuted);
                }
            }
        };
        this.adMuteStateChangedListener = lVar5;
        uiManager.getOnBannerDisplayed().add(bVar);
        playbackManager.getOnAdPlaybackStarted().add(lVar);
        playbackManager.getOnAdPlaybackCompleted().add(pVar);
        playbackManager.getOnAdResume().add(aVar);
        playbackManager.getOnAdPaused().add(lVar2);
        clickthroughManager.getOnClickthroughPerformed().add(lVar3);
        playbackManager.getOnAdReadyToPlay().add(lVar4);
        playbackManager.getOnMuteStateChanged().add(lVar5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object doFireTrackingEvent(String str, String str2, jc.c<? super Resource<Response<PlayBackEventResponse>>> cVar) {
        return safeApiCall(new AnonymousClass2(str, str2, null), cVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void fireAdPausedTrackingEvent(PauseAdEnum pauseAdEnum) {
        if (this.playbackManager.getAudioAd$Audiomob_android_sdk_release() == null) {
            return;
        }
        InternalAudioAd audioAd$Audiomob_android_sdk_release = this.playbackManager.getAudioAd$Audiomob_android_sdk_release();
        if (audioAd$Audiomob_android_sdk_release != null && audioAd$Audiomob_android_sdk_release.isStandard() && pauseAdEnum == PauseAdEnum.PhoneVolumeLowered) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(this.scope, this.mainDispatcher, null, new AnonymousClass1(null), 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void fireAdPlaybackCompleted(AdPlaybackResult adPlaybackResult) {
        int i10 = WhenMappings.$EnumSwitchMapping$0[adPlaybackResult.ordinal()];
        if (i10 == 1) {
            onTrackingEventReceived(TrackingEvent.Complete);
            return;
        }
        if (i10 == 2) {
            onTrackingEventReceived(TrackingEvent.Skip);
            return;
        }
        if (i10 == 3) {
            onTrackingEventReceived(TrackingEvent.Stopped);
        } else if (i10 == 4) {
            onTrackingEventReceived(TrackingEvent.Cancel);
        } else {
            if (i10 != 5) {
                return;
            }
            onTrackingEventReceived(TrackingEvent.Complete);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void fireTrackingEvent(TrackingEvent trackingEvent) {
        if (trackingEvent == this.previousTrackingEvent) {
            return;
        }
        notifyTrackingEventListeners(trackingEvent);
        updatePreviousTrackingEvent(trackingEvent);
        List<String> trackingUrls = getTrackingUrls(trackingEvent);
        if (trackingUrls != null) {
            Iterator<T> it = trackingUrls.iterator();
            while (it.hasNext()) {
                Pair<String, String> pairSplitURL = ApplicationUtility.Companion.splitURL((String) it.next());
                BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new TrackingEventManager$fireTrackingEvent$1$1(this, pairSplitURL.component1(), pairSplitURL.component2(), null), 3, null);
            }
        }
        if (isPlaybackCompletionEvent(trackingEvent)) {
            this.internalAudioAd = null;
        }
    }

    private final List<String> getTrackingUrls(TrackingEvent trackingEvent) {
        BannerTrackingEvents trackingEvents;
        BannerTrackingEvents trackingEvents2;
        InternalAudioAd internalAudioAd = this.internalAudioAd;
        if (internalAudioAd == null) {
            return null;
        }
        switch (WhenMappings.$EnumSwitchMapping$1[trackingEvent.ordinal()]) {
            case 1:
                return internalAudioAd.getCreative().getTrackingEvents().getStop();
            case 2:
                return internalAudioAd.getCreative().getTrackingEvents().getCancel();
            case 3:
                return internalAudioAd.getCreative().getTrackingEvents().getImpression();
            case 4:
                return internalAudioAd.getCreative().getTrackingEvents().getStart();
            case 5:
                AdCompanionBanner companionBanner = internalAudioAd.getCreative().getCompanionBanner();
                if (companionBanner == null || (trackingEvents = companionBanner.getTrackingEvents()) == null) {
                    return null;
                }
                return trackingEvents.getImpression();
            case 6:
                return internalAudioAd.getCreative().getTrackingEvents().getFirstQuartile();
            case 7:
                return internalAudioAd.getCreative().getTrackingEvents().getMidpoint();
            case 8:
                return internalAudioAd.getCreative().getTrackingEvents().getThirdQuartile();
            case 9:
                return internalAudioAd.getCreative().getTrackingEvents().getComplete();
            case 10:
                return internalAudioAd.getCreative().getTrackingEvents().getPause();
            case 11:
                return internalAudioAd.getCreative().getTrackingEvents().getResume();
            case 12:
                return internalAudioAd.getCreative().getTrackingEvents().getSkip();
            case 13:
                AdCompanionBanner companionBanner2 = internalAudioAd.getCreative().getCompanionBanner();
                if (companionBanner2 == null || (trackingEvents2 = companionBanner2.getTrackingEvents()) == null) {
                    return null;
                }
                return trackingEvents2.getClick();
            case 14:
                return internalAudioAd.getTrackingEvents().getAcknowledged();
            case 15:
                return internalAudioAd.getCreative().getTrackingEvents().getAttemptStart();
            case 16:
                return internalAudioAd.getCreative().getTrackingEvents().getMute();
            case 17:
                return internalAudioAd.getCreative().getTrackingEvents().getUnmute();
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    private final boolean isPlaybackCompletionEvent(TrackingEvent trackingEvent) {
        int i10 = WhenMappings.$EnumSwitchMapping$1[trackingEvent.ordinal()];
        return i10 == 1 || i10 == 2 || i10 == 9 || i10 == 12;
    }

    private final void notifyTrackingEventListeners(TrackingEvent trackingEvent) {
        Iterator<T> it = getOnTrackingEventFired().iterator();
        while (it.hasNext()) {
            ((oc.l) it.next()).invoke(trackingEvent);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onBannerImageDisplayed(boolean z10) {
        if (z10) {
            onTrackingEventReceived(TrackingEvent.BannerView);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onTrackingEventReceived(TrackingEvent trackingEvent) {
        fireTrackingEvent(trackingEvent);
    }

    private final void updatePreviousTrackingEvent(TrackingEvent trackingEvent) {
        int i10 = WhenMappings.$EnumSwitchMapping$1[trackingEvent.ordinal()];
        if (i10 == 1 || i10 == 2) {
            trackingEvent = null;
        }
        this.previousTrackingEvent = trackingEvent;
    }

    public final void adProgressUpdate(@NotNull TrackingEvent trackingEvent) {
        Intrinsics.checkNotNullParameter(trackingEvent, "trackingEvent");
        onTrackingEventReceived(trackingEvent);
    }

    @NotNull
    public final AudiomobSettings getAudiomobSettings() {
        return this.audiomobSettings;
    }

    @Override // com.audiomob.sdk.interfaces.managers.ITrackingEventManager
    @NotNull
    public List<oc.l> getOnTrackingEventFired() {
        return this.onTrackingEventFired;
    }

    @Override // com.audiomob.sdk.interfaces.utility.ISafeCall
    @Nullable
    public <T> Object safeApiCall(@NotNull oc.l lVar, @NotNull jc.c<? super Resource<? extends T>> cVar) {
        return ISafeCall.DefaultImpls.safeApiCall(this, lVar, cVar);
    }

    public final void sendTrackingRequests(@NotNull List<String> urls) {
        Intrinsics.checkNotNullParameter(urls, "urls");
        Iterator<T> it = urls.iterator();
        while (it.hasNext()) {
            Pair<String, String> pairSplitURL = ApplicationUtility.Companion.splitURL((String) it.next());
            BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new TrackingEventManager$sendTrackingRequests$1$1(this, pairSplitURL.component1(), pairSplitURL.component2(), null), 3, null);
        }
    }

    @Override // com.audiomob.sdk.interfaces.managers.ITrackingEventManager
    public void setOnTrackingEventFired(@NotNull List<oc.l> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.onTrackingEventFired = list;
    }

    public final void unsubscribeCallbacks() {
        CoroutineScopeKt.cancel$default(this.scope, null, 1, null);
        this.uiManager.getOnBannerDisplayed().remove(this.bannerDisplayedListener);
        this.playbackManager.getOnAdPlaybackStarted().remove(this.adPlaybackStartedListener);
        this.playbackManager.getOnAdPlaybackCompleted().remove(this.adPlaybackCompletedListener);
        this.playbackManager.getOnAdResume().remove(this.adResumeListener);
        this.playbackManager.getOnAdPaused().remove(this.adPausedListener);
        this.clickthroughManager.getOnClickthroughPerformed().remove(this.clickthroughPerformedListener);
        this.playbackManager.getOnMuteStateChanged().remove(this.adMuteStateChangedListener);
        this.playbackManager.getOnAdReadyToPlay().remove(this.adReadyToPlayListener);
    }

    public /* synthetic */ TrackingEventManager(AudiomobSettings audiomobSettings, ClickthroughManager clickthroughManager, NetworkModule networkModule, PlaybackManager playbackManager, UiManager uiManager, SessionRepository sessionRepository, s sVar, CoroutineDispatcher coroutineDispatcher, int i10, kotlin.jvm.internal.l lVar) {
        this(audiomobSettings, clickthroughManager, networkModule, playbackManager, uiManager, sessionRepository, (i10 & 64) != 0 ? CoroutineScopeKt.CoroutineScope(Dispatchers.getIO().plus(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null))) : sVar, (i10 & 128) != 0 ? Dispatchers.getMain() : coroutineDispatcher);
    }
}
