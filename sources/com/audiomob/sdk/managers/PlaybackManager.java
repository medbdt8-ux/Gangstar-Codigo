package com.audiomob.sdk.managers;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import androidx.lifecycle.Lifecycle;
import androidx.media3.common.MediaItem;
import androidx.media3.common.PlaybackException;
import androidx.media3.common.Player;
import androidx.media3.exoplayer.ExoPlayer;
import com.audiomob.sdk.data.enums.AdPlaybackResult;
import com.audiomob.sdk.data.enums.InternalBannerSize;
import com.audiomob.sdk.data.enums.PauseAdEnum;
import com.audiomob.sdk.data.models.InternalAudioAd;
import com.audiomob.sdk.data.responses.Features;
import com.audiomob.sdk.data.responses.Skip;
import com.audiomob.sdk.interfaces.managers.IAdPauseManager;
import com.audiomob.sdk.interfaces.managers.IExoPlayerView;
import com.audiomob.sdk.interfaces.managers.IPlaybackManager;
import com.audiomob.sdk.interfaces.utility.IAMDebug;
import com.audiomob.sdk.interfaces.utility.IExoPlayerBuilder;
import com.audiomob.sdk.interfaces.utility.ILifecycleOwner;
import com.audiomob.sdk.interfaces.utility.IMediaItem;
import com.audiomob.sdk.services.VolumeService;
import com.audiomob.sdk.services.exceptionhandler.ErrorHandler;
import com.audiomob.sdk.services.exceptionhandler.UnknownError;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import oc.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class PlaybackManager implements IPlaybackManager {
    private boolean adHasBegunPlaying;
    private boolean adReadyToPlay;

    @NotNull
    private final IAMDebug amDebug;

    @Nullable
    private InternalAudioAd audioAd;

    @NotNull
    private final AudiomobSettings audiomobSettings;

    @NotNull
    private InternalBannerSize bannerSize;
    private boolean canSkipAd;
    private int currentItem;

    @NotNull
    private final ErrorHandler errorHandler;

    @NotNull
    private final IExoPlayerBuilder exoPlayerBuilderWrapper;

    @NotNull
    private final IExoPlayerView exoPlayerView;
    private boolean isLifeCyclePaused;

    @NotNull
    private final ILifecycleOwner lifecycleOwnerWrapper;

    @NotNull
    private final Handler mainHandler;

    @NotNull
    private final IMediaItem mediaItem;

    @NotNull
    private List<oc.l> onAdPaused;

    @NotNull
    private List<p> onAdPlaybackCompleted;

    @NotNull
    private List<oc.l> onAdPlaybackStarted;

    @NotNull
    private List<oc.l> onAdReadyToPlay;

    @NotNull
    private List<oc.a> onAdResume;

    @NotNull
    private oc.a onAllPauseReasonsRemoved;

    @NotNull
    private oc.l onFirstPauseReasonAdded;

    @NotNull
    private List<oc.l> onMuteStateChanged;

    @NotNull
    private oc.l onPauseReasonAdded;

    @NotNull
    private final IAdPauseManager pauseManager;

    @Nullable
    private AdPlaybackResult pendingPlaybackResult;

    @NotNull
    private String playbackEventSent;

    @NotNull
    private final Player.Listener playbackStateListener;

    @Nullable
    private ExoPlayer player;

    @Nullable
    private Float previousVolume;

    @NotNull
    private final VolumeService volumeService;

    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[AdPlaybackResult.values().length];
            try {
                iArr[AdPlaybackResult.CANCELED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AdPlaybackResult.STOPPED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AdPlaybackResult.SKIPPED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[AdPlaybackResult.FINISHED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public PlaybackManager(@NotNull IExoPlayerView exoPlayerView, @NotNull IAMDebug amDebug, @NotNull ILifecycleOwner lifecycleOwnerWrapper, @NotNull IExoPlayerBuilder exoPlayerBuilderWrapper, @NotNull IMediaItem mediaItem, @NotNull IAdPauseManager pauseManager, @NotNull AudiomobSettings audiomobSettings, @NotNull VolumeService volumeService, @NotNull ErrorHandler errorHandler) {
        Intrinsics.checkNotNullParameter(exoPlayerView, "exoPlayerView");
        Intrinsics.checkNotNullParameter(amDebug, "amDebug");
        Intrinsics.checkNotNullParameter(lifecycleOwnerWrapper, "lifecycleOwnerWrapper");
        Intrinsics.checkNotNullParameter(exoPlayerBuilderWrapper, "exoPlayerBuilderWrapper");
        Intrinsics.checkNotNullParameter(mediaItem, "mediaItem");
        Intrinsics.checkNotNullParameter(pauseManager, "pauseManager");
        Intrinsics.checkNotNullParameter(audiomobSettings, "audiomobSettings");
        Intrinsics.checkNotNullParameter(volumeService, "volumeService");
        Intrinsics.checkNotNullParameter(errorHandler, "errorHandler");
        this.exoPlayerView = exoPlayerView;
        this.amDebug = amDebug;
        this.lifecycleOwnerWrapper = lifecycleOwnerWrapper;
        this.exoPlayerBuilderWrapper = exoPlayerBuilderWrapper;
        this.mediaItem = mediaItem;
        this.pauseManager = pauseManager;
        this.audiomobSettings = audiomobSettings;
        this.volumeService = volumeService;
        this.errorHandler = errorHandler;
        this.mainHandler = new Handler(Looper.getMainLooper());
        this.onAdReadyToPlay = new ArrayList();
        this.onAdPlaybackStarted = new ArrayList();
        this.onAdPlaybackCompleted = new ArrayList();
        this.onAdPaused = new ArrayList();
        this.onAdResume = new ArrayList();
        this.onMuteStateChanged = new ArrayList();
        this.playbackStateListener = playbackStateListener();
        this.bannerSize = InternalBannerSize.NO_BANNER;
        this.playbackEventSent = "";
        this.onPauseReasonAdded = new oc.l() { // from class: com.audiomob.sdk.managers.PlaybackManager$onPauseReasonAdded$1
            {
                super(1);
            }

            @Override // oc.l
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((PauseAdEnum) obj);
                return kotlin.m.f77947a;
            }

            public final void invoke(@NotNull PauseAdEnum pauseReason) {
                InternalAudioAd audioAd$Audiomob_android_sdk_release;
                Intrinsics.checkNotNullParameter(pauseReason, "pauseReason");
                try {
                    if (this.this$0.adHasBegunPlaying && (audioAd$Audiomob_android_sdk_release = this.this$0.getAudioAd$Audiomob_android_sdk_release()) != null && audioAd$Audiomob_android_sdk_release.isSkippable() && pauseReason == PauseAdEnum.PhoneVolumeLowered) {
                        this.this$0.canSkipAd = true;
                        this.this$0.skipAd$Audiomob_android_sdk_release();
                    }
                } catch (Exception e10) {
                    ErrorHandler errorHandler2 = this.this$0.errorHandler;
                    UnknownError unknownError = new UnknownError(0, "PlaybackManager: exception while pausing ad: " + e10.getMessage(), 1, null);
                    InternalAudioAd audioAd$Audiomob_android_sdk_release2 = this.this$0.getAudioAd$Audiomob_android_sdk_release();
                    ErrorHandler.DefaultImpls.recordError$default(errorHandler2, unknownError, audioAd$Audiomob_android_sdk_release2 != null ? audioAd$Audiomob_android_sdk_release2.getId() : null, null, 4, null);
                    this.this$0.getAmDebug().log("Caught exception while pausing ad: " + e10.getMessage());
                }
            }
        };
        this.onFirstPauseReasonAdded = new oc.l() { // from class: com.audiomob.sdk.managers.PlaybackManager$onFirstPauseReasonAdded$1
            {
                super(1);
            }

            @Override // oc.l
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((PauseAdEnum) obj);
                return kotlin.m.f77947a;
            }

            public final void invoke(@NotNull PauseAdEnum pauseAdEnum) {
                Intrinsics.checkNotNullParameter(pauseAdEnum, "pauseAdEnum");
                if (this.this$0.adHasBegunPlaying) {
                    InternalAudioAd audioAd$Audiomob_android_sdk_release = this.this$0.getAudioAd$Audiomob_android_sdk_release();
                    if (audioAd$Audiomob_android_sdk_release != null && audioAd$Audiomob_android_sdk_release.isSkippable() && pauseAdEnum == PauseAdEnum.PhoneVolumeLowered) {
                        return;
                    }
                    try {
                        this.this$0.getAmDebug().print("Ad is paused, reason: " + pauseAdEnum + '.');
                        this.this$0.pausePlayer$Audiomob_android_sdk_release(pauseAdEnum);
                    } catch (Exception e10) {
                        ErrorHandler errorHandler2 = this.this$0.errorHandler;
                        UnknownError unknownError = new UnknownError(0, "PlaybackManager: exception while pausing ad: " + e10.getMessage(), 1, null);
                        InternalAudioAd audioAd$Audiomob_android_sdk_release2 = this.this$0.getAudioAd$Audiomob_android_sdk_release();
                        ErrorHandler.DefaultImpls.recordError$default(errorHandler2, unknownError, audioAd$Audiomob_android_sdk_release2 != null ? audioAd$Audiomob_android_sdk_release2.getId() : null, null, 4, null);
                        this.this$0.getAmDebug().log("Caught exception while pausing ad: " + e10.getMessage());
                    }
                }
            }
        };
        this.onAllPauseReasonsRemoved = new oc.a() { // from class: com.audiomob.sdk.managers.PlaybackManager$onAllPauseReasonsRemoved$1
            {
                super(0);
            }

            @Override // oc.a
            public /* bridge */ /* synthetic */ Object invoke() {
                m4605invoke();
                return kotlin.m.f77947a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m4605invoke() {
                if (this.this$0.adHasBegunPlaying) {
                    this.this$0.getAmDebug().print("Ad is resumed.");
                }
                try {
                    this.this$0.resumeAdInternal();
                    this.this$0.resumePausedAd();
                } catch (Exception e10) {
                    ErrorHandler errorHandler2 = this.this$0.errorHandler;
                    UnknownError unknownError = new UnknownError(0, "PlaybackManager: exception while resuming ad: " + e10.getMessage(), 1, null);
                    InternalAudioAd audioAd$Audiomob_android_sdk_release = this.this$0.getAudioAd$Audiomob_android_sdk_release();
                    ErrorHandler.DefaultImpls.recordError$default(errorHandler2, unknownError, audioAd$Audiomob_android_sdk_release != null ? audioAd$Audiomob_android_sdk_release.getId() : null, null, 4, null);
                    this.this$0.getAmDebug().log("Caught exception while resuming ad: " + e10.getMessage());
                }
            }
        };
        pauseManager.getOnAllPauseReasonsRemoved().add(this.onAllPauseReasonsRemoved);
        pauseManager.getOnFirstPauseReasonAdded().add(this.onFirstPauseReasonAdded);
        pauseManager.getOnPauseReasonAdded().add(this.onPauseReasonAdded);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final long currentPlaybackPosition() {
        ExoPlayer player = getPlayer();
        if (player != null) {
            return player.getCurrentPosition();
        }
        return 0L;
    }

    private final void executePendingPlaybackCompletion() {
        AdPlaybackResult adPlaybackResult = this.pendingPlaybackResult;
        if (adPlaybackResult != null) {
            playbackCompleted(adPlaybackResult);
            this.pendingPlaybackResult = null;
        }
    }

    private final MediaItem getMediaItem(InternalAudioAd internalAudioAd) {
        return this.mediaItem.fromUriWithDuration(internalAudioAd.getCreative().getUrl(), internalAudioAd.getCreative().getDuration());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean getPlaybackEventSent(String str) {
        return Intrinsics.areEqual(this.playbackEventSent, str);
    }

    private final void initializePlayer(Context context, InternalAudioAd internalAudioAd) {
        this.audioAd = internalAudioAd;
        this.bannerSize = internalAudioAd.getBannerSize().toInternal$Audiomob_android_sdk_release();
        this.previousVolume = null;
        if (getPlayer() == null) {
            try {
                ExoPlayer exoPlayerBuild = this.exoPlayerBuilderWrapper.build(context);
                this.exoPlayerView.setPlayer(exoPlayerBuild);
                exoPlayerBuild.setMediaItem(getMediaItem(internalAudioAd));
                exoPlayerBuild.seekTo(this.currentItem, currentPlaybackPosition());
                exoPlayerBuild.addListener(this.playbackStateListener);
                exoPlayerBuild.prepare();
                setPlayer(exoPlayerBuild);
            } catch (Exception e10) {
                try {
                    ExoPlayer player = getPlayer();
                    if (player != null) {
                        player.removeListener(this.playbackStateListener);
                    }
                    ExoPlayer player2 = getPlayer();
                    if (player2 != null) {
                        player2.release();
                    }
                } catch (Exception unused) {
                }
                setPlayer(null);
                ErrorHandler.DefaultImpls.recordError$default(this.errorHandler, new UnknownError(0, "PlaybackManager: exception while initializing player: " + e10.getMessage(), 1, null), internalAudioAd.getId(), null, 4, null);
                this.amDebug.log("An error occurred while initializing audio manager: " + e10.getMessage());
            }
        }
        this.adReadyToPlay = true;
        Iterator<T> it = getOnAdReadyToPlay().iterator();
        while (it.hasNext()) {
            ((oc.l) it.next()).invoke(internalAudioAd);
        }
        if (this.volumeService.getCurrentVolume() < internalAudioAd.getFeatures().getPlayback().getVolumeThreshold()) {
            if (internalAudioAd.isSkippable() || internalAudioAd.isBackground()) {
                cancelAd$Audiomob_android_sdk_release();
                return;
            } else if (internalAudioAd.isRewarded()) {
                pausePlayer$Audiomob_android_sdk_release(PauseAdEnum.PhoneVolumeLowered);
                return;
            }
        }
        if (currentPlaybackPosition() == 0) {
            ExoPlayer player3 = getPlayer();
            if (player3 != null) {
                player3.setPlayWhenReady(false);
            }
            if (this.volumeService.getCurrentVolume() < internalAudioAd.getFeatures().getPlayback().getVolumeThreshold() && internalAudioAd.isSkippable()) {
                skipAd$Audiomob_android_sdk_release();
                return;
            }
            if (this.pauseManager.getHasPauseReasons()) {
                pausePlayer$Audiomob_android_sdk_release$default(this, null, 1, null);
                return;
            }
            this.adHasBegunPlaying = true;
            ExoPlayer player4 = getPlayer();
            if (player4 != null) {
                player4.play();
            }
        }
    }

    public static /* synthetic */ void pausePlayer$Audiomob_android_sdk_release$default(PlaybackManager playbackManager, PauseAdEnum pauseAdEnum, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            pauseAdEnum = PauseAdEnum.PauseMethodCalled;
        }
        playbackManager.pausePlayer$Audiomob_android_sdk_release(pauseAdEnum);
    }

    private final void playbackCompleted(AdPlaybackResult adPlaybackResult) {
        String id2;
        this.adHasBegunPlaying = false;
        this.canSkipAd = false;
        this.adReadyToPlay = false;
        setPlaybackEventSent(null);
        int i10 = WhenMappings.$EnumSwitchMapping$0[adPlaybackResult.ordinal()];
        if (i10 == 1) {
            this.amDebug.log("Ad canceled.");
        } else if (i10 == 2) {
            this.amDebug.log("Ad stopped.");
        } else if (i10 == 3) {
            this.amDebug.log("Ad skipped.");
        } else if (i10 == 4) {
            this.amDebug.log("Ad finished.");
        }
        for (p pVar : getOnAdPlaybackCompleted()) {
            InternalAudioAd internalAudioAd = this.audioAd;
            if (internalAudioAd == null || (id2 = internalAudioAd.getId()) == null) {
                id2 = "";
            }
            pVar.invoke(adPlaybackResult, id2);
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.audiomob.sdk.managers.PlaybackManager$playbackStateListener$1] */
    private final C14631 playbackStateListener() {
        return new Player.Listener() { // from class: com.audiomob.sdk.managers.PlaybackManager.playbackStateListener.1
            @Override // androidx.media3.common.Player.Listener
            public void onPlaybackStateChanged(int i10) {
                if (i10 != 1 && i10 != 2 && i10 != 3) {
                    if (i10 != 4) {
                        return;
                    }
                    PlaybackManager.this.releasePlayer$Audiomob_android_sdk_release();
                    return;
                }
                try {
                    if (!PlaybackManager.this.audiomobSettings.getBackgroundModeEnabled() && (!PlaybackManager.this.lifecycleOwnerWrapper.getCurrentState().isAtLeast(Lifecycle.State.STARTED) || PlaybackManager.this.isLifeCyclePaused())) {
                        ExoPlayer player = PlaybackManager.this.getPlayer();
                        if (player != null) {
                            player.setPlayWhenReady(false);
                        }
                    }
                    if (PlaybackManager.this.pauseManager.getHasPauseReasons() || !PlaybackManager.this.adHasBegunPlaying) {
                        return;
                    }
                    PlaybackManager playbackManager = PlaybackManager.this;
                    InternalAudioAd audioAd$Audiomob_android_sdk_release = playbackManager.getAudioAd$Audiomob_android_sdk_release();
                    if (playbackManager.getPlaybackEventSent(audioAd$Audiomob_android_sdk_release != null ? audioAd$Audiomob_android_sdk_release.getId() : null)) {
                        return;
                    }
                    PlaybackManager.this.getAmDebug().log("Ad playback started.");
                    InternalAudioAd audioAd$Audiomob_android_sdk_release2 = PlaybackManager.this.getAudioAd$Audiomob_android_sdk_release();
                    if (audioAd$Audiomob_android_sdk_release2 != null) {
                        Iterator<T> it = PlaybackManager.this.getOnAdPlaybackStarted().iterator();
                        while (it.hasNext()) {
                            ((oc.l) it.next()).invoke(audioAd$Audiomob_android_sdk_release2);
                        }
                    }
                    PlaybackManager playbackManager2 = PlaybackManager.this;
                    InternalAudioAd audioAd$Audiomob_android_sdk_release3 = playbackManager2.getAudioAd$Audiomob_android_sdk_release();
                    playbackManager2.setPlaybackEventSent(audioAd$Audiomob_android_sdk_release3 != null ? audioAd$Audiomob_android_sdk_release3.getId() : null);
                } catch (Exception e10) {
                    ErrorHandler errorHandler = PlaybackManager.this.errorHandler;
                    UnknownError unknownError = new UnknownError(0, "PlaybackManager: exception while exoPlayer state changed: " + e10.getMessage(), 1, null);
                    InternalAudioAd audioAd$Audiomob_android_sdk_release4 = PlaybackManager.this.getAudioAd$Audiomob_android_sdk_release();
                    ErrorHandler.DefaultImpls.recordError$default(errorHandler, unknownError, audioAd$Audiomob_android_sdk_release4 != null ? audioAd$Audiomob_android_sdk_release4.getId() : null, null, 4, null);
                    PlaybackManager.this.getAmDebug().log("Caught exception while exoPlayer state changed " + e10.getMessage());
                }
            }

            @Override // androidx.media3.common.Player.Listener
            public void onPlayerError(@NotNull PlaybackException error) {
                Intrinsics.checkNotNullParameter(error, "error");
                super.onPlayerError(error);
                ErrorHandler errorHandler = PlaybackManager.this.errorHandler;
                UnknownError unknownError = new UnknownError(0, "PlaybackManager: exception while exoPlayer error: " + error.getMessage() + " error code: " + error.errorCode, 1, null);
                InternalAudioAd audioAd$Audiomob_android_sdk_release = PlaybackManager.this.getAudioAd$Audiomob_android_sdk_release();
                ErrorHandler.DefaultImpls.recordError$default(errorHandler, unknownError, audioAd$Audiomob_android_sdk_release != null ? audioAd$Audiomob_android_sdk_release.getId() : null, null, 4, null);
                PlaybackManager.this.releasePlayerAndQueueCompletion(AdPlaybackResult.FAILED);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void releasePlayerAndQueueCompletion(AdPlaybackResult adPlaybackResult) {
        this.pendingPlaybackResult = adPlaybackResult;
        releasePlayer$Audiomob_android_sdk_release();
        executePendingPlaybackCompletion();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void resumeAdInternal() {
        if ((this.audiomobSettings.getBackgroundModeEnabled() || this.lifecycleOwnerWrapper.getCurrentState().isAtLeast(Lifecycle.State.STARTED)) && this.adHasBegunPlaying && this.playbackEventSent.length() > 0) {
            Iterator<T> it = getOnAdResume().iterator();
            while (it.hasNext()) {
                ((oc.a) it.next()).invoke();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void resumePausedAd() {
        this.isLifeCyclePaused = false;
        if (this.adHasBegunPlaying || this.adReadyToPlay) {
            startPlayer();
        }
    }

    private final void runOnMainThread(final oc.a aVar) {
        if (Intrinsics.areEqual(Looper.myLooper(), Looper.getMainLooper())) {
            aVar.invoke();
        } else {
            this.mainHandler.post(new Runnable() { // from class: com.audiomob.sdk.managers.f
                @Override // java.lang.Runnable
                public final void run() {
                    PlaybackManager.runOnMainThread$lambda$0(aVar);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void runOnMainThread$lambda$0(oc.a tmp0) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setPlaybackEventSent(String str) {
        if (str == null) {
            str = "";
        }
        this.playbackEventSent = str;
    }

    private final void startPlayer() {
        runOnMainThread(new oc.a() { // from class: com.audiomob.sdk.managers.PlaybackManager.startPlayer.1
            {
                super(0);
            }

            @Override // oc.a
            public /* bridge */ /* synthetic */ Object invoke() {
                m4608invoke();
                return kotlin.m.f77947a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m4608invoke() {
                ExoPlayer player = PlaybackManager.this.getPlayer();
                if (player != null) {
                    PlaybackManager playbackManager = PlaybackManager.this;
                    player.seekTo(playbackManager.currentItem, playbackManager.currentPlaybackPosition());
                    player.play();
                    if (playbackManager.adHasBegunPlaying) {
                        return;
                    }
                    playbackManager.adHasBegunPlaying = true;
                }
            }
        });
    }

    public final void adFinishedPlayback(@NotNull AdPlaybackResult adPlaybackResult) {
        Intrinsics.checkNotNullParameter(adPlaybackResult, "adPlaybackResult");
        releasePlayerAndQueueCompletion(adPlaybackResult);
    }

    public final void cancelAd$Audiomob_android_sdk_release() {
        releasePlayerAndQueueCompletion(AdPlaybackResult.CANCELED);
    }

    public final boolean getAdReadyToPlay$Audiomob_android_sdk_release() {
        return this.adReadyToPlay;
    }

    @NotNull
    public final IAMDebug getAmDebug() {
        return this.amDebug;
    }

    @Nullable
    public final InternalAudioAd getAudioAd$Audiomob_android_sdk_release() {
        return this.audioAd;
    }

    @Override // com.audiomob.sdk.interfaces.managers.IPlaybackManager
    @NotNull
    public List<oc.l> getOnAdPaused() {
        return this.onAdPaused;
    }

    @Override // com.audiomob.sdk.interfaces.managers.IPlaybackManager
    @NotNull
    public List<p> getOnAdPlaybackCompleted() {
        return this.onAdPlaybackCompleted;
    }

    @Override // com.audiomob.sdk.interfaces.managers.IPlaybackManager
    @NotNull
    public List<oc.l> getOnAdPlaybackStarted() {
        return this.onAdPlaybackStarted;
    }

    @Override // com.audiomob.sdk.interfaces.managers.IPlaybackManager
    @NotNull
    public List<oc.l> getOnAdReadyToPlay() {
        return this.onAdReadyToPlay;
    }

    @Override // com.audiomob.sdk.interfaces.managers.IPlaybackManager
    @NotNull
    public List<oc.a> getOnAdResume() {
        return this.onAdResume;
    }

    @NotNull
    public final List<oc.l> getOnMuteStateChanged() {
        return this.onMuteStateChanged;
    }

    @Override // com.audiomob.sdk.interfaces.managers.IPlaybackManager
    @Nullable
    public ExoPlayer getPlayer() {
        return this.player;
    }

    public final float getTimeRemaining$Audiomob_android_sdk_release() {
        if (getPlayer() != null) {
            return (r0.getContentDuration() - r0.getCurrentPosition()) / 1000.0f;
        }
        return 0.0f;
    }

    public final boolean isLifeCyclePaused() {
        return this.isLifeCyclePaused;
    }

    public final boolean isPaused$Audiomob_android_sdk_release() {
        if (getPlayer() != null) {
            return !r0.getPlayWhenReady();
        }
        return false;
    }

    @Override // com.audiomob.sdk.interfaces.managers.IPlaybackManager
    public void muteAd() {
        runOnMainThread(new oc.a() { // from class: com.audiomob.sdk.managers.PlaybackManager.muteAd.1
            {
                super(0);
            }

            @Override // oc.a
            public /* bridge */ /* synthetic */ Object invoke() {
                m4604invoke();
                return kotlin.m.f77947a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m4604invoke() {
                ExoPlayer player = PlaybackManager.this.getPlayer();
                if (player != null) {
                    PlaybackManager playbackManager = PlaybackManager.this;
                    if (playbackManager.previousVolume == null) {
                        playbackManager.previousVolume = Float.valueOf(player.getVolume());
                    }
                    player.setVolume(0.0f);
                    Iterator<T> it = playbackManager.getOnMuteStateChanged().iterator();
                    while (it.hasNext()) {
                        ((oc.l) it.next()).invoke(Boolean.TRUE);
                    }
                }
            }
        });
    }

    public final void pausePlayer$Audiomob_android_sdk_release(@NotNull final PauseAdEnum reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        runOnMainThread(new oc.a() { // from class: com.audiomob.sdk.managers.PlaybackManager$pausePlayer$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // oc.a
            public /* bridge */ /* synthetic */ Object invoke() {
                m4606invoke();
                return kotlin.m.f77947a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m4606invoke() {
                if (!this.this$0.adHasBegunPlaying || this.this$0.isPaused$Audiomob_android_sdk_release()) {
                    return;
                }
                ExoPlayer player = this.this$0.getPlayer();
                if (player != null) {
                    player.pause();
                }
                List<oc.l> onAdPaused = this.this$0.getOnAdPaused();
                PauseAdEnum pauseAdEnum = reason;
                Iterator<T> it = onAdPaused.iterator();
                while (it.hasNext()) {
                    ((oc.l) it.next()).invoke(pauseAdEnum);
                }
            }
        });
    }

    @Override // com.audiomob.sdk.interfaces.managers.IPlaybackManager
    public void playAd(@NotNull Context context, @NotNull InternalAudioAd audioAd) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(audioAd, "audioAd");
        initializePlayer(context, audioAd);
    }

    public final void releasePlayer$Audiomob_android_sdk_release() {
        runOnMainThread(new oc.a() { // from class: com.audiomob.sdk.managers.PlaybackManager$releasePlayer$1
            {
                super(0);
            }

            @Override // oc.a
            public /* bridge */ /* synthetic */ Object invoke() {
                m4607invoke();
                return kotlin.m.f77947a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m4607invoke() {
                try {
                    ExoPlayer player = this.this$0.getPlayer();
                    if (player != null) {
                        PlaybackManager playbackManager = this.this$0;
                        player.release();
                        playbackManager.setPlayer(null);
                    }
                } catch (Exception e10) {
                    ErrorHandler errorHandler = this.this$0.errorHandler;
                    UnknownError unknownError = new UnknownError(0, "PlaybackManager: exception while releasing player: " + e10.getMessage(), 1, null);
                    InternalAudioAd audioAd$Audiomob_android_sdk_release = this.this$0.getAudioAd$Audiomob_android_sdk_release();
                    ErrorHandler.DefaultImpls.recordError$default(errorHandler, unknownError, audioAd$Audiomob_android_sdk_release != null ? audioAd$Audiomob_android_sdk_release.getId() : null, null, 4, null);
                    this.this$0.getAmDebug().log("Caught exception while releasing exoPlayer: " + e10.getMessage());
                }
            }
        });
    }

    public final void resetPlayer() {
        this.audioAd = null;
    }

    public final void setAdReadyToPlay$Audiomob_android_sdk_release(boolean z10) {
        this.adReadyToPlay = z10;
    }

    public final void setAudioAd$Audiomob_android_sdk_release(@Nullable InternalAudioAd internalAudioAd) {
        this.audioAd = internalAudioAd;
    }

    public final void setLifeCyclePaused(boolean z10) {
        this.isLifeCyclePaused = z10;
    }

    @Override // com.audiomob.sdk.interfaces.managers.IPlaybackManager
    public void setOnAdPaused(@NotNull List<oc.l> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.onAdPaused = list;
    }

    @Override // com.audiomob.sdk.interfaces.managers.IPlaybackManager
    public void setOnAdPlaybackCompleted(@NotNull List<p> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.onAdPlaybackCompleted = list;
    }

    @Override // com.audiomob.sdk.interfaces.managers.IPlaybackManager
    public void setOnAdPlaybackStarted(@NotNull List<oc.l> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.onAdPlaybackStarted = list;
    }

    @Override // com.audiomob.sdk.interfaces.managers.IPlaybackManager
    public void setOnAdReadyToPlay(@NotNull List<oc.l> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.onAdReadyToPlay = list;
    }

    @Override // com.audiomob.sdk.interfaces.managers.IPlaybackManager
    public void setOnAdResume(@NotNull List<oc.a> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.onAdResume = list;
    }

    public final void setOnMuteStateChanged(@NotNull List<oc.l> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.onMuteStateChanged = list;
    }

    @Override // com.audiomob.sdk.interfaces.managers.IPlaybackManager
    public void setPlayer(@Nullable ExoPlayer exoPlayer) {
        this.player = exoPlayer;
    }

    public final void skipAd$Audiomob_android_sdk_release() {
        Features features;
        Skip skip;
        try {
            if (!this.adHasBegunPlaying) {
                this.amDebug.log("Can't skip ad, there is no ad playing.");
                return;
            }
            InternalAudioAd internalAudioAd = this.audioAd;
            if (internalAudioAd == null || !internalAudioAd.isSkippable()) {
                this.amDebug.log("Ad is not skippable.");
                return;
            }
            InternalAudioAd internalAudioAd2 = this.audioAd;
            if (currentPlaybackPosition() < ((internalAudioAd2 == null || (features = internalAudioAd2.getFeatures()) == null || (skip = features.getSkip()) == null) ? 0L : skip.getDelay()) && !this.canSkipAd) {
                this.amDebug.log("Can't skip ad, the skip button hasn't appeared yet.");
                return;
            }
            releasePlayerAndQueueCompletion(AdPlaybackResult.SKIPPED);
        } catch (Exception e10) {
            this.amDebug.log("An error occurred while skipping the ad: " + e10.getMessage());
            ErrorHandler errorHandler = this.errorHandler;
            UnknownError unknownError = new UnknownError(0, e10.getMessage(), 1, null);
            InternalAudioAd internalAudioAd3 = this.audioAd;
            ErrorHandler.DefaultImpls.recordError$default(errorHandler, unknownError, internalAudioAd3 != null ? internalAudioAd3.getId() : null, null, 4, null);
        }
    }

    public final void stopAd$Audiomob_android_sdk_release() {
        if (!this.adHasBegunPlaying || this.playbackEventSent.length() <= 0) {
            cancelAd$Audiomob_android_sdk_release();
        } else {
            releasePlayerAndQueueCompletion(AdPlaybackResult.STOPPED);
        }
    }

    public final void unmuteAd() {
        runOnMainThread(new oc.a() { // from class: com.audiomob.sdk.managers.PlaybackManager.unmuteAd.1
            {
                super(0);
            }

            @Override // oc.a
            public /* bridge */ /* synthetic */ Object invoke() {
                m4609invoke();
                return kotlin.m.f77947a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m4609invoke() {
                ExoPlayer player = PlaybackManager.this.getPlayer();
                if (player != null) {
                    PlaybackManager playbackManager = PlaybackManager.this;
                    Float f10 = playbackManager.previousVolume;
                    player.setVolume(f10 != null ? f10.floatValue() : 1.0f);
                    playbackManager.previousVolume = null;
                    Iterator<T> it = playbackManager.getOnMuteStateChanged().iterator();
                    while (it.hasNext()) {
                        ((oc.l) it.next()).invoke(Boolean.FALSE);
                    }
                }
            }
        });
    }

    public final void unsubscribeCallbacks() {
        this.pauseManager.getOnAllPauseReasonsRemoved().remove(this.onAllPauseReasonsRemoved);
        this.pauseManager.getOnFirstPauseReasonAdded().remove(this.onFirstPauseReasonAdded);
        this.pauseManager.getOnPauseReasonAdded().remove(this.onPauseReasonAdded);
        releasePlayer$Audiomob_android_sdk_release();
    }
}
