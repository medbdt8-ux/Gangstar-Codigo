package com.audiomob.sdk.managers;

import android.graphics.Bitmap;
import com.audiomob.sdk.data.callbacks.AdPlaybackStatus;
import com.audiomob.sdk.data.callbacks.AudiomobAdData;
import com.audiomob.sdk.data.callbacks.AudiomobAdEcpm;
import com.audiomob.sdk.data.callbacks.AudiomobAdSequence;
import com.audiomob.sdk.data.enums.FailureReason;
import com.audiomob.sdk.data.enums.InitializationStatus;
import com.audiomob.sdk.data.enums.PauseAdEnum;
import com.audiomob.sdk.data.models.AudiomobBannerData;
import com.audiomob.sdk.data.models.InternalAudioAd;
import com.audiomob.sdk.interfaces.managers.IAudiomobCallback;
import com.audiomob.sdk.interfaces.managers.IPlaybackManager;
import com.audiomob.sdk.interfaces.utility.IAMDebug;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.b0;
import kotlin.jvm.internal.Intrinsics;
import oc.p;
import oc.s;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class CallbackManager {

    @Nullable
    private final AdManager adManager;

    @NotNull
    private final oc.l adPausedListener;

    @NotNull
    private final oc.a adResumeListener;

    @NotNull
    private final UiManager adUiManager;

    @NotNull
    private final IAMDebug amDebug;

    @NotNull
    private final AudiomobSettings audiomobSettings;

    @Nullable
    private final ClickthroughManager clickthroughManager;

    @NotNull
    private final oc.l clickthroughPerformedListener;

    @Nullable
    private InitializationStatus lastInitializationStatus;

    @NotNull
    private p onAdCycleStatusChanged;

    @NotNull
    private final p onAdFailed;

    @NotNull
    private final oc.l onAdPaid;

    @NotNull
    private final s onBannerContentDisplayedListener;

    @Nullable
    private final IPlaybackManager playbackManager;

    @NotNull
    private final List<IAudiomobCallback> publicCallbacks;

    public CallbackManager(@NotNull IAMDebug amDebug, @Nullable IPlaybackManager iPlaybackManager, @Nullable AdManager adManager, @NotNull AudiomobSettings audiomobSettings, @Nullable ClickthroughManager clickthroughManager, @NotNull UiManager adUiManager) {
        List<oc.l> onClickthroughPerformed;
        List<oc.a> onAdResume;
        List<oc.l> onAdPaused;
        List<oc.l> onAdPlaybackStarted;
        List<p> onAdCycleFail;
        List<p> onAdCycleStatusChanged;
        Intrinsics.checkNotNullParameter(amDebug, "amDebug");
        Intrinsics.checkNotNullParameter(audiomobSettings, "audiomobSettings");
        Intrinsics.checkNotNullParameter(adUiManager, "adUiManager");
        this.amDebug = amDebug;
        this.playbackManager = iPlaybackManager;
        this.adManager = adManager;
        this.audiomobSettings = audiomobSettings;
        this.clickthroughManager = clickthroughManager;
        this.adUiManager = adUiManager;
        this.publicCallbacks = new ArrayList();
        this.onAdCycleStatusChanged = new p() { // from class: com.audiomob.sdk.managers.CallbackManager$onAdCycleStatusChanged$1
            {
                super(2);
            }

            @Override // oc.p
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                invoke((AdPlaybackStatus) obj, (AudiomobAdSequence) obj2);
                return kotlin.m.f77947a;
            }

            public final void invoke(@NotNull final AdPlaybackStatus adPlaybackResult, @Nullable final AudiomobAdSequence audiomobAdSequence) {
                Intrinsics.checkNotNullParameter(adPlaybackResult, "adPlaybackResult");
                this.this$0.safeCallbackInvoke(new oc.l() { // from class: com.audiomob.sdk.managers.CallbackManager$onAdCycleStatusChanged$1.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // oc.l
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((IAudiomobCallback) obj);
                        return kotlin.m.f77947a;
                    }

                    public final void invoke(@NotNull IAudiomobCallback it) {
                        Intrinsics.checkNotNullParameter(it, "it");
                        AudiomobAdSequence audiomobAdSequence2 = audiomobAdSequence;
                        if (audiomobAdSequence2 == null) {
                            audiomobAdSequence2 = new AudiomobAdSequence("no ad unit available", b0.emptyList(), 0.0f);
                        }
                        it.onAdPlaybackStatusChanged(audiomobAdSequence2, adPlaybackResult);
                    }
                });
            }
        };
        oc.l lVar = new oc.l() { // from class: com.audiomob.sdk.managers.CallbackManager$adPausedListener$1
            {
                super(1);
            }

            @Override // oc.l
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((PauseAdEnum) obj);
                return kotlin.m.f77947a;
            }

            public final void invoke(@NotNull final PauseAdEnum pauseReason) {
                Intrinsics.checkNotNullParameter(pauseReason, "pauseReason");
                AdManager adManager2 = this.this$0.adManager;
                this.this$0.onAdCycleStatusChanged.invoke(AdPlaybackStatus.PAUSED, adManager2 != null ? adManager2.getAdSequence() : null);
                this.this$0.safeCallbackInvoke(new oc.l() { // from class: com.audiomob.sdk.managers.CallbackManager$adPausedListener$1.1
                    {
                        super(1);
                    }

                    @Override // oc.l
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((IAudiomobCallback) obj);
                        return kotlin.m.f77947a;
                    }

                    public final void invoke(@NotNull IAudiomobCallback it) {
                        Intrinsics.checkNotNullParameter(it, "it");
                        it.onAdPlaybackPaused(pauseReason);
                    }
                });
            }
        };
        this.adPausedListener = lVar;
        oc.a aVar = new oc.a() { // from class: com.audiomob.sdk.managers.CallbackManager$adResumeListener$1
            {
                super(0);
            }

            @Override // oc.a
            public /* bridge */ /* synthetic */ Object invoke() {
                m4599invoke();
                return kotlin.m.f77947a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m4599invoke() {
                AdManager adManager2 = this.this$0.adManager;
                this.this$0.onAdCycleStatusChanged.invoke(AdPlaybackStatus.RESUMED, adManager2 != null ? adManager2.getAdSequence() : null);
            }
        };
        this.adResumeListener = aVar;
        oc.l lVar2 = new oc.l() { // from class: com.audiomob.sdk.managers.CallbackManager$onAdPaid$1
            {
                super(1);
            }

            @Override // oc.l
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((InternalAudioAd) obj);
                return kotlin.m.f77947a;
            }

            public final void invoke(@NotNull final InternalAudioAd audioAd) {
                Intrinsics.checkNotNullParameter(audioAd, "audioAd");
                if (audioAd.getEcpm().getValue() > 0) {
                    this.this$0.safeCallbackInvoke(new oc.l() { // from class: com.audiomob.sdk.managers.CallbackManager$onAdPaid$1.1
                        {
                            super(1);
                        }

                        @Override // oc.l
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((IAudiomobCallback) obj);
                            return kotlin.m.f77947a;
                        }

                        public final void invoke(@NotNull IAudiomobCallback it) {
                            Intrinsics.checkNotNullParameter(it, "it");
                            it.onAdPaid(new AudiomobAdEcpm(audioAd.getAdUnitId(), audioAd.getId(), audioAd.getEcpm().getValue() / 1000000.0f, audioAd.getEcpm().getCurrency()));
                        }
                    });
                }
            }
        };
        this.onAdPaid = lVar2;
        oc.l lVar3 = new oc.l() { // from class: com.audiomob.sdk.managers.CallbackManager$clickthroughPerformedListener$1
            {
                super(1);
            }

            @Override // oc.l
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((String) obj);
                return kotlin.m.f77947a;
            }

            public final void invoke(@Nullable final String str) {
                this.this$0.safeCallbackInvoke(new oc.l() { // from class: com.audiomob.sdk.managers.CallbackManager$clickthroughPerformedListener$1.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // oc.l
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((IAudiomobCallback) obj);
                        return kotlin.m.f77947a;
                    }

                    public final void invoke(@NotNull IAudiomobCallback it) {
                        Intrinsics.checkNotNullParameter(it, "it");
                        String str2 = str;
                        if (str2 != null) {
                            it.onAdClicked(str2);
                        }
                    }
                });
            }
        };
        this.clickthroughPerformedListener = lVar3;
        p pVar = new p() { // from class: com.audiomob.sdk.managers.CallbackManager$onAdFailed$1
            {
                super(2);
            }

            @Override // oc.p
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                invoke((String) obj, (FailureReason) obj2);
                return kotlin.m.f77947a;
            }

            public final void invoke(@NotNull final String adUnitId, @NotNull final FailureReason failureReason) {
                Intrinsics.checkNotNullParameter(adUnitId, "adUnitId");
                Intrinsics.checkNotNullParameter(failureReason, "failureReason");
                this.this$0.safeCallbackInvoke(new oc.l() { // from class: com.audiomob.sdk.managers.CallbackManager$onAdFailed$1.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // oc.l
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((IAudiomobCallback) obj);
                        return kotlin.m.f77947a;
                    }

                    public final void invoke(@NotNull IAudiomobCallback it) {
                        Intrinsics.checkNotNullParameter(it, "it");
                        it.onAdFailed(adUnitId, failureReason);
                    }
                });
            }
        };
        this.onAdFailed = pVar;
        s sVar = new s() { // from class: com.audiomob.sdk.managers.CallbackManager$onBannerContentDisplayedListener$1
            {
                super(5);
            }

            @Override // oc.s
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
                invoke((String) obj, (String) obj2, ((Boolean) obj3).booleanValue(), (Bitmap) obj4, (String) obj5);
                return kotlin.m.f77947a;
            }

            public final void invoke(@NotNull final String adUnitId, @NotNull final String adId, final boolean z10, @Nullable final Bitmap bitmap, @Nullable final String str) {
                Intrinsics.checkNotNullParameter(adUnitId, "adUnitId");
                Intrinsics.checkNotNullParameter(adId, "adId");
                if (this.this$0.audiomobSettings.getBackgroundModeEnabled()) {
                    AdManager adManager2 = this.this$0.adManager;
                    if ((adManager2 != null ? adManager2.getAdSequence() : null) != null) {
                        this.this$0.safeCallbackInvoke(new oc.l() { // from class: com.audiomob.sdk.managers.CallbackManager$onBannerContentDisplayedListener$1.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // oc.l
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((IAudiomobCallback) obj);
                                return kotlin.m.f77947a;
                            }

                            public final void invoke(@NotNull IAudiomobCallback it) {
                                Intrinsics.checkNotNullParameter(it, "it");
                                it.onAdDataAvailable(new AudiomobAdData(adUnitId, adId, new AudiomobBannerData(Boolean.valueOf(z10), bitmap, str)));
                            }
                        });
                    }
                }
            }
        };
        this.onBannerContentDisplayedListener = sVar;
        if (adManager != null && (onAdCycleStatusChanged = adManager.getOnAdCycleStatusChanged()) != null) {
            onAdCycleStatusChanged.add(this.onAdCycleStatusChanged);
        }
        if (adManager != null && (onAdCycleFail = adManager.getOnAdCycleFail()) != null) {
            onAdCycleFail.add(pVar);
        }
        if (iPlaybackManager != null && (onAdPlaybackStarted = iPlaybackManager.getOnAdPlaybackStarted()) != null) {
            onAdPlaybackStarted.add(lVar2);
        }
        if (iPlaybackManager != null && (onAdPaused = iPlaybackManager.getOnAdPaused()) != null) {
            onAdPaused.add(lVar);
        }
        if (iPlaybackManager != null && (onAdResume = iPlaybackManager.getOnAdResume()) != null) {
            onAdResume.add(aVar);
        }
        if (clickthroughManager != null && (onClickthroughPerformed = clickthroughManager.getOnClickthroughPerformed()) != null) {
            onClickthroughPerformed.add(lVar3);
        }
        adUiManager.getOnBannerContentDisplayed().add(sVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void safeCallbackInvoke(oc.l lVar) {
        Iterator<T> it = this.publicCallbacks.iterator();
        while (it.hasNext()) {
            try {
                lVar.invoke((IAudiomobCallback) it.next());
            } catch (Exception e10) {
                this.amDebug.log("Caught error while invoking public callback: " + e10);
            }
        }
    }

    public final void fireOnSDKInitializedCallback(@NotNull final InitializationStatus status) {
        Intrinsics.checkNotNullParameter(status, "status");
        this.lastInitializationStatus = status;
        safeCallbackInvoke(new oc.l() { // from class: com.audiomob.sdk.managers.CallbackManager.fireOnSDKInitializedCallback.1
            {
                super(1);
            }

            @Override // oc.l
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((IAudiomobCallback) obj);
                return kotlin.m.f77947a;
            }

            public final void invoke(@NotNull IAudiomobCallback it) {
                Intrinsics.checkNotNullParameter(it, "it");
                it.onSDKInitialized(status);
            }
        });
    }

    public final void subscribePublicCallback$Audiomob_android_sdk_release(@NotNull IAudiomobCallback observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.publicCallbacks.add(observer);
        InitializationStatus initializationStatus = this.lastInitializationStatus;
        if (initializationStatus != null) {
            try {
                observer.onSDKInitialized(initializationStatus);
            } catch (Exception e10) {
                this.amDebug.log("Caught error while invoking delayed (publicCallback.onSDKInitialized): " + e10);
            }
        }
    }

    public final void unsubscribeCallbacks$Audiomob_android_sdk_release(@NotNull IAudiomobCallback observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.publicCallbacks.remove(observer);
    }

    public final void unsubscribeInternalCallbacks$Audiomob_android_sdk_release() {
        List<oc.l> onClickthroughPerformed;
        List<oc.a> onAdResume;
        List<oc.l> onAdPaused;
        List<oc.l> onAdPlaybackStarted;
        List<p> onAdCycleFail;
        List<p> onAdCycleStatusChanged;
        AdManager adManager = this.adManager;
        if (adManager != null && (onAdCycleStatusChanged = adManager.getOnAdCycleStatusChanged()) != null) {
            onAdCycleStatusChanged.remove(this.onAdCycleStatusChanged);
        }
        AdManager adManager2 = this.adManager;
        if (adManager2 != null && (onAdCycleFail = adManager2.getOnAdCycleFail()) != null) {
            onAdCycleFail.remove(this.onAdFailed);
        }
        IPlaybackManager iPlaybackManager = this.playbackManager;
        if (iPlaybackManager != null && (onAdPlaybackStarted = iPlaybackManager.getOnAdPlaybackStarted()) != null) {
            onAdPlaybackStarted.remove(this.onAdPaid);
        }
        IPlaybackManager iPlaybackManager2 = this.playbackManager;
        if (iPlaybackManager2 != null && (onAdPaused = iPlaybackManager2.getOnAdPaused()) != null) {
            onAdPaused.remove(this.adPausedListener);
        }
        IPlaybackManager iPlaybackManager3 = this.playbackManager;
        if (iPlaybackManager3 != null && (onAdResume = iPlaybackManager3.getOnAdResume()) != null) {
            onAdResume.remove(this.adResumeListener);
        }
        ClickthroughManager clickthroughManager = this.clickthroughManager;
        if (clickthroughManager != null && (onClickthroughPerformed = clickthroughManager.getOnClickthroughPerformed()) != null) {
            onClickthroughPerformed.remove(this.clickthroughPerformedListener);
        }
        this.adUiManager.getOnBannerContentDisplayed().remove(this.onBannerContentDisplayedListener);
    }
}
