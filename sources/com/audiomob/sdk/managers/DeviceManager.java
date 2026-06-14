package com.audiomob.sdk.managers;

import android.content.Context;
import android.database.ContentObserver;
import android.media.AudioDeviceCallback;
import android.media.AudioDeviceInfo;
import android.media.AudioManager;
import android.os.Handler;
import android.provider.Settings;
import com.audiomob.sdk.data.enums.PauseAdEnum;
import com.audiomob.sdk.data.models.InternalAudioAd;
import com.audiomob.sdk.data.responses.Features;
import com.audiomob.sdk.data.responses.Playback;
import com.audiomob.sdk.interfaces.managers.IAdPauseManager;
import com.audiomob.sdk.interfaces.managers.IDeviceManager;
import com.audiomob.sdk.interfaces.managers.IPlaybackManager;
import com.audiomob.sdk.interfaces.utility.IAMDebug;
import com.audiomob.sdk.interfaces.utility.IAudioFocusRequestBuilder;
import com.audiomob.sdk.services.exceptionhandler.ErrorHandler;
import com.audiomob.sdk.services.exceptionhandler.UnknownError;
import com.audiomob.sdk.utility.AudioFocusHandlerFactory;
import com.audiomob.sdk.utility.IAudioFocusHandler;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class DeviceManager extends ContentObserver implements IDeviceManager {

    @NotNull
    public static final Companion Companion = new Companion(null);
    private static boolean isHeadphonesConnected;

    @NotNull
    private final IAMDebug amDebug;

    @Nullable
    private InternalAudioAd audioAd;

    @Nullable
    private AudioDeviceCallback audioDeviceCallback;

    @Nullable
    private IAudioFocusHandler audioFocusHandler;

    @NotNull
    private final IAudioFocusRequestBuilder audioFocusRequestBuilder;

    @Nullable
    private AudioManager audioManager;

    @NotNull
    private final AudiomobSettings audiomobSettings;

    @Nullable
    private AudioManager.OnAudioFocusChangeListener changeListener;

    @NotNull
    private final Context context;

    @NotNull
    private final ErrorHandler errorHandler;

    @NotNull
    private final Handler handler;
    private boolean hasAudioFocus;
    private boolean isAdSequencePlaying;
    private boolean isInitialised;
    private int maxVolume;

    @NotNull
    private oc.l onAdPauseReasonAdded;

    @NotNull
    private oc.l onAdPauseReasonRemoved;

    @NotNull
    private oc.l onAdPlaybackStarted;

    @NotNull
    private List<oc.l> onCurrentVolumeUpdated;

    @NotNull
    private IAdPauseManager pauseManager;

    @NotNull
    private final IPlaybackManager playbackManager;
    private float volumeThresholdForCurrentAd;

    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.l lVar) {
            this();
        }

        public final boolean isHeadphonesConnected() {
            return DeviceManager.isHeadphonesConnected;
        }

        public final void setHeadphonesConnected(boolean z10) {
            DeviceManager.isHeadphonesConnected = z10;
        }

        private Companion() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeviceManager(@NotNull Context context, @NotNull Handler handler, @NotNull IAMDebug amDebug, @NotNull IAudioFocusRequestBuilder audioFocusRequestBuilder, @NotNull IPlaybackManager playbackManager, @NotNull IAdPauseManager pauseManager, @NotNull AudiomobSettings audiomobSettings, @NotNull ErrorHandler errorHandler) {
        super(handler);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(handler, "handler");
        Intrinsics.checkNotNullParameter(amDebug, "amDebug");
        Intrinsics.checkNotNullParameter(audioFocusRequestBuilder, "audioFocusRequestBuilder");
        Intrinsics.checkNotNullParameter(playbackManager, "playbackManager");
        Intrinsics.checkNotNullParameter(pauseManager, "pauseManager");
        Intrinsics.checkNotNullParameter(audiomobSettings, "audiomobSettings");
        Intrinsics.checkNotNullParameter(errorHandler, "errorHandler");
        this.context = context;
        this.handler = handler;
        this.amDebug = amDebug;
        this.audioFocusRequestBuilder = audioFocusRequestBuilder;
        this.playbackManager = playbackManager;
        this.pauseManager = pauseManager;
        this.audiomobSettings = audiomobSettings;
        this.errorHandler = errorHandler;
        this.onCurrentVolumeUpdated = new ArrayList();
        this.onAdPlaybackStarted = new oc.l() { // from class: com.audiomob.sdk.managers.DeviceManager$onAdPlaybackStarted$1
            {
                super(1);
            }

            @Override // oc.l
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((InternalAudioAd) obj);
                return kotlin.m.f77947a;
            }

            public final void invoke(@NotNull InternalAudioAd ad2) {
                Intrinsics.checkNotNullParameter(ad2, "ad");
                this.this$0.isAdSequencePlaying = true;
                this.this$0.requestAudioFocusForAds();
            }
        };
        this.onAdPauseReasonRemoved = new oc.l() { // from class: com.audiomob.sdk.managers.DeviceManager$onAdPauseReasonRemoved$1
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
                PauseAdEnum pauseAdEnum2 = PauseAdEnum.AppInBackground;
                if (pauseAdEnum == pauseAdEnum2) {
                    this.this$0.updateVolumeParameters();
                }
                if (pauseAdEnum == PauseAdEnum.PauseMethodCalled && this.this$0.audiomobSettings.getBackgroundModeEnabled()) {
                    DeviceManager deviceManager = this.this$0;
                    deviceManager.requestAudioFocus(deviceManager.changeListener);
                } else if (this.this$0.isAdSequencePlaying && pauseAdEnum == pauseAdEnum2) {
                    DeviceManager deviceManager2 = this.this$0;
                    deviceManager2.requestAudioFocus(deviceManager2.changeListener);
                }
            }
        };
        this.onAdPauseReasonAdded = new oc.l() { // from class: com.audiomob.sdk.managers.DeviceManager$onAdPauseReasonAdded$1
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
                if (pauseAdEnum == PauseAdEnum.AppInBackground && this.this$0.isAdSequencePlaying && this.this$0.hasAudioFocus) {
                    DeviceManager deviceManager = this.this$0;
                    deviceManager.abandonAudioFocus(deviceManager.changeListener);
                }
            }
        };
        this.pauseManager.getOnPauseReasonRemoved().add(this.onAdPauseReasonRemoved);
        this.pauseManager.getOnPauseReasonAdded().add(this.onAdPauseReasonAdded);
        playbackManager.getOnAdPlaybackStarted().add(this.onAdPlaybackStarted);
        getVolume();
    }

    private final float getCurrentVolumeAndUpdateCallbacks() {
        try {
            float volume = getVolume();
            Iterator<T> it = getOnCurrentVolumeUpdated().iterator();
            while (it.hasNext()) {
                ((oc.l) it.next()).invoke(Float.valueOf(volume));
            }
            return volume;
        } catch (Exception e10) {
            ErrorHandler errorHandler = this.errorHandler;
            UnknownError unknownError = new UnknownError(0, "DeviceManager: error occurred while detecting ad and volume state: " + e10.getMessage(), 1, null);
            InternalAudioAd internalAudioAd = this.audioAd;
            ErrorHandler.DefaultImpls.recordError$default(errorHandler, unknownError, internalAudioAd != null ? internalAudioAd.getId() : null, null, 4, null);
            this.amDebug.log("An error occurred while detecting ad and volume state: " + e10.getMessage());
            return 0.0f;
        }
    }

    private final int getDeviceVolume() {
        try {
            AudioManager audioManager = this.audioManager;
            if (audioManager != null) {
                return audioManager.getStreamVolume(3);
            }
            return 1;
        } catch (Exception e10) {
            ErrorHandler errorHandler = this.errorHandler;
            UnknownError unknownError = new UnknownError(0, "DeviceManager: error occurred while getting device volume: " + e10.getMessage(), 1, null);
            InternalAudioAd internalAudioAd = this.audioAd;
            ErrorHandler.DefaultImpls.recordError$default(errorHandler, unknownError, internalAudioAd != null ? internalAudioAd.getId() : null, null, 4, null);
            this.amDebug.log("Failed to get device volume: " + e10.getMessage());
            return 1;
        }
    }

    private final int getMaxVolume() {
        try {
            AudioManager audioManager = this.audioManager;
            return audioManager != null ? audioManager.getStreamMaxVolume(3) : this.maxVolume;
        } catch (Exception e10) {
            ErrorHandler errorHandler = this.errorHandler;
            UnknownError unknownError = new UnknownError(0, "DeviceManager: error occurred while getting device max volume: " + e10.getMessage(), 1, null);
            InternalAudioAd internalAudioAd = this.audioAd;
            ErrorHandler.DefaultImpls.recordError$default(errorHandler, unknownError, internalAudioAd != null ? internalAudioAd.getId() : null, null, 4, null);
            this.amDebug.log("Failed to get volume: " + e10.getMessage());
            return this.maxVolume;
        }
    }

    private final float getVolume() {
        try {
            return getDeviceVolume() / getMaxVolume();
        } catch (Exception e10) {
            ErrorHandler errorHandler = this.errorHandler;
            UnknownError unknownError = new UnknownError(0, "DeviceManager: error occurred while getting device volume: " + e10.getMessage(), 1, null);
            InternalAudioAd internalAudioAd = this.audioAd;
            ErrorHandler.DefaultImpls.recordError$default(errorHandler, unknownError, internalAudioAd != null ? internalAudioAd.getId() : null, null, 4, null);
            this.amDebug.log("Failed to get volume: " + e10.getMessage());
            return 1.0f;
        }
    }

    private final void handleInitialVolumeCheck(float f10) {
        if (isVolumeAboveThreshold(f10)) {
            this.pauseManager.removePauseReason(PauseAdEnum.PhoneVolumeLowered);
        }
    }

    private final void handleVolumeThresholdLogic(float f10) {
        if (isVolumeBelowThreshold(f10)) {
            this.pauseManager.addPauseReason(PauseAdEnum.PhoneVolumeLowered);
        } else if (wasVolumeRestoredAboveThreshold(f10)) {
            this.pauseManager.removePauseReason(PauseAdEnum.PhoneVolumeLowered);
        }
    }

    private final void initializeAudioManagerIfNeeded() {
        try {
            if (this.audioManager == null) {
                Object systemService = this.context.getSystemService("audio");
                Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.media.AudioManager");
                AudioManager audioManager = (AudioManager) systemService;
                this.audioManager = audioManager;
                if (this.audioFocusHandler == null) {
                    this.audioFocusHandler = AudioFocusHandlerFactory.INSTANCE.createHandler(audioManager, this.audioFocusRequestBuilder);
                }
            }
        } catch (Exception e10) {
            ErrorHandler errorHandler = this.errorHandler;
            UnknownError unknownError = new UnknownError(0, "DeviceManager: error occurred while trying to get system-level service AUDIO_SERVICE: " + e10.getMessage(), 1, null);
            InternalAudioAd internalAudioAd = this.audioAd;
            ErrorHandler.DefaultImpls.recordError$default(errorHandler, unknownError, internalAudioAd != null ? internalAudioAd.getId() : null, null, 4, null);
            this.amDebug.log("error while trying to get system-level service AUDIO_SERVICE: " + e10.getMessage());
        }
    }

    private final boolean isVolumeAboveThreshold(float f10) {
        return f10 >= this.volumeThresholdForCurrentAd;
    }

    private final boolean isVolumeBelowThreshold(float f10) {
        return f10 < this.volumeThresholdForCurrentAd;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onAudioFocusChange$lambda$3(int i10, DeviceManager this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (i10 == -2) {
            if (this$0.isAdSequencePlaying) {
                this$0.pauseManager.addPauseReason(PauseAdEnum.PauseMethodCalled);
            }
        } else if (i10 == -1) {
            if (this$0.isAdSequencePlaying) {
                this$0.pauseManager.addPauseReason(PauseAdEnum.PauseMethodCalled);
            }
        } else if (i10 == 1 && this$0.isAdSequencePlaying) {
            this$0.pauseManager.removePauseReason(PauseAdEnum.PauseMethodCalled);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void requestAudioFocusForAds() {
        AudioManager.OnAudioFocusChangeListener onAudioFocusChangeListener = this.changeListener;
        if (onAudioFocusChangeListener != null) {
            requestAudioFocus(onAudioFocusChangeListener);
        } else {
            this.amDebug.log("Change listener is null.");
        }
    }

    private final void setupAudioDeviceCallback() {
        try {
            this.audioDeviceCallback = new AudioDeviceCallback() { // from class: com.audiomob.sdk.managers.DeviceManager.setupAudioDeviceCallback.1
                @Override // android.media.AudioDeviceCallback
                public void onAudioDevicesAdded(@NotNull AudioDeviceInfo[] addedDevices) {
                    Intrinsics.checkNotNullParameter(addedDevices, "addedDevices");
                    for (AudioDeviceInfo audioDeviceInfo : addedDevices) {
                        if (audioDeviceInfo.getType() == 4 || audioDeviceInfo.getType() == 8) {
                            DeviceManager.Companion.setHeadphonesConnected(true);
                        }
                    }
                }

                @Override // android.media.AudioDeviceCallback
                public void onAudioDevicesRemoved(@NotNull AudioDeviceInfo[] removedDevices) {
                    Intrinsics.checkNotNullParameter(removedDevices, "removedDevices");
                    for (AudioDeviceInfo audioDeviceInfo : removedDevices) {
                        if (audioDeviceInfo.getType() == 4 || audioDeviceInfo.getType() == 8) {
                            DeviceManager.Companion.setHeadphonesConnected(false);
                        }
                    }
                }
            };
        } catch (Exception e10) {
            ErrorHandler errorHandler = this.errorHandler;
            UnknownError unknownError = new UnknownError(0, "DeviceManager: error occurred while setting up audio device callback: " + e10.getMessage(), 1, null);
            InternalAudioAd internalAudioAd = this.audioAd;
            ErrorHandler.DefaultImpls.recordError$default(errorHandler, unknownError, internalAudioAd != null ? internalAudioAd.getId() : null, null, 4, null);
            this.amDebug.log("Failed to find an audio device: " + e10.getMessage());
        }
    }

    private final boolean shouldProcessVolumeChanges() {
        if (!this.audiomobSettings.getBackgroundModeEnabled()) {
            InternalAudioAd internalAudioAd = this.audioAd;
            if (internalAudioAd != null && internalAudioAd.isSkippable()) {
                return true;
            }
            InternalAudioAd internalAudioAd2 = this.audioAd;
            if (internalAudioAd2 != null && internalAudioAd2.isRewarded()) {
                return true;
            }
        }
        return false;
    }

    private final void startObservingVolumeChanges() {
        if (this.isInitialised) {
            return;
        }
        try {
            if (this.audioManager == null) {
                Object systemService = this.context.getSystemService("audio");
                Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.media.AudioManager");
                AudioManager audioManager = (AudioManager) systemService;
                this.audioManager = audioManager;
                this.audioFocusHandler = AudioFocusHandlerFactory.INSTANCE.createHandler(audioManager, this.audioFocusRequestBuilder);
            }
            this.context.getContentResolver().registerContentObserver(Settings.System.CONTENT_URI, true, this);
            AudioManager audioManager2 = this.audioManager;
            this.maxVolume = audioManager2 != null ? audioManager2.getStreamMaxVolume(3) : 1;
            this.changeListener = new AudioManager.OnAudioFocusChangeListener() { // from class: com.audiomob.sdk.managers.d
                @Override // android.media.AudioManager.OnAudioFocusChangeListener
                public final void onAudioFocusChange(int i10) {
                    DeviceManager.startObservingVolumeChanges$lambda$1(this.f10357a, i10);
                }
            };
            try {
                setupAudioDeviceCallback();
                AudioManager audioManager3 = this.audioManager;
                if (audioManager3 != null) {
                    audioManager3.registerAudioDeviceCallback(this.audioDeviceCallback, null);
                }
                this.isInitialised = true;
            } catch (Exception e10) {
                ErrorHandler errorHandler = this.errorHandler;
                UnknownError unknownError = new UnknownError(0, "DeviceManager: Failed to register device callback: " + e10.getMessage(), 1, null);
                InternalAudioAd internalAudioAd = this.audioAd;
                ErrorHandler.DefaultImpls.recordError$default(errorHandler, unknownError, internalAudioAd != null ? internalAudioAd.getId() : null, null, 4, null);
                this.amDebug.log("Failed to register device callback: " + e10.getMessage());
            }
        } catch (Exception e11) {
            ErrorHandler errorHandler2 = this.errorHandler;
            UnknownError unknownError2 = new UnknownError(0, "DeviceManager: error occurred while initializing audio manager: " + e11.getMessage(), 1, null);
            InternalAudioAd internalAudioAd2 = this.audioAd;
            ErrorHandler.DefaultImpls.recordError$default(errorHandler2, unknownError2, internalAudioAd2 != null ? internalAudioAd2.getId() : null, null, 4, null);
            this.amDebug.log("An error occurred while initializing audio manager: " + e11.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void startObservingVolumeChanges$lambda$1(DeviceManager this$0, int i10) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.onAudioFocusChange(i10);
    }

    private final void updatePauseStateBasedOnVolume(float f10) {
        if (shouldProcessVolumeChanges()) {
            handleVolumeThresholdLogic(f10);
        } else {
            handleInitialVolumeCheck(f10);
        }
    }

    private final boolean wasVolumeRestoredAboveThreshold(float f10) {
        return f10 >= this.volumeThresholdForCurrentAd;
    }

    @Override // com.audiomob.sdk.interfaces.managers.IDeviceManager
    public void abandonAudioFocus(@Nullable AudioManager.OnAudioFocusChangeListener onAudioFocusChangeListener) {
        try {
            if (this.audiomobSettings.getBackgroundModeEnabled() || !this.hasAudioFocus) {
                return;
            }
            if (onAudioFocusChangeListener == null) {
                this.amDebug.log("Cannot abandon audio focus: changeListener is null");
                return;
            }
            IAudioFocusHandler iAudioFocusHandler = this.audioFocusHandler;
            if (iAudioFocusHandler == null) {
                this.amDebug.log("Cannot abandon audio focus: audioFocusHandler is null");
                return;
            }
            int iAbandonAudioFocus = iAudioFocusHandler != null ? iAudioFocusHandler.abandonAudioFocus(onAudioFocusChangeListener) : 0;
            if (iAbandonAudioFocus == 1) {
                this.hasAudioFocus = false;
                return;
            }
            this.amDebug.log("Failed to abandon audio focus, result: " + iAbandonAudioFocus);
        } catch (Exception e10) {
            ErrorHandler errorHandler = this.errorHandler;
            UnknownError unknownError = new UnknownError(0, "DeviceManager: error occurred while abandoning audio focus: " + e10.getMessage(), 1, null);
            InternalAudioAd internalAudioAd = this.audioAd;
            ErrorHandler.DefaultImpls.recordError$default(errorHandler, unknownError, internalAudioAd != null ? internalAudioAd.getId() : null, null, 4, null);
            IAMDebug iAMDebug = this.amDebug;
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Failed to abandon audio focus: ");
            String message = e10.getMessage();
            if (message == null) {
                message = "Unknown error";
            }
            sb2.append(message);
            iAMDebug.log(sb2.toString());
        }
    }

    @Override // com.audiomob.sdk.interfaces.managers.IDeviceManager
    @NotNull
    public List<oc.l> getOnCurrentVolumeUpdated() {
        return this.onCurrentVolumeUpdated;
    }

    public final void onApplicationFocusRestored() {
        updateVolumeParameters();
    }

    @Override // com.audiomob.sdk.interfaces.managers.IDeviceManager
    public void onAudioFocusChange(final int i10) {
        if (this.audiomobSettings.getBackgroundModeEnabled()) {
            this.handler.post(new Runnable() { // from class: com.audiomob.sdk.managers.c
                @Override // java.lang.Runnable
                public final void run() {
                    DeviceManager.onAudioFocusChange$lambda$3(i10, this);
                }
            });
        }
    }

    @Override // android.database.ContentObserver
    public void onChange(boolean z10) {
        super.onChange(z10);
        if (this.audiomobSettings.getBackgroundModeEnabled()) {
            return;
        }
        updateVolumeParameters();
    }

    public final void releaseAudioFocusForAds() {
        this.isAdSequencePlaying = false;
        abandonAudioFocus(this.changeListener);
    }

    @Override // com.audiomob.sdk.interfaces.managers.IDeviceManager
    public void requestAudioFocus(@Nullable AudioManager.OnAudioFocusChangeListener onAudioFocusChangeListener) {
        try {
            if (onAudioFocusChangeListener == null) {
                this.amDebug.log("Cannot request audio focus: changeListener is null");
                return;
            }
            if (this.audioFocusHandler == null) {
                if (this.audioManager == null) {
                    Object systemService = this.context.getSystemService("audio");
                    Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.media.AudioManager");
                    this.audioManager = (AudioManager) systemService;
                }
                this.audioFocusHandler = AudioFocusHandlerFactory.INSTANCE.createHandler(this.audioManager, this.audioFocusRequestBuilder);
            }
            IAudioFocusHandler iAudioFocusHandler = this.audioFocusHandler;
            int iRequestAudioFocus = iAudioFocusHandler != null ? iAudioFocusHandler.requestAudioFocus(onAudioFocusChangeListener, 3, 2) : 0;
            if (iRequestAudioFocus == 1) {
                this.hasAudioFocus = true;
                return;
            }
            this.amDebug.log("Failed to request audio focus, result: " + iRequestAudioFocus);
        } catch (Exception e10) {
            ErrorHandler errorHandler = this.errorHandler;
            UnknownError unknownError = new UnknownError(0, "DeviceManager: error occurred while requesting audio focus: " + e10.getMessage(), 1, null);
            InternalAudioAd internalAudioAd = this.audioAd;
            ErrorHandler.DefaultImpls.recordError$default(errorHandler, unknownError, internalAudioAd != null ? internalAudioAd.getId() : null, null, 4, null);
            IAMDebug iAMDebug = this.amDebug;
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Failed to set audio focus: ");
            String message = e10.getMessage();
            if (message == null) {
                message = "Unknown error";
            }
            sb2.append(message);
            iAMDebug.log(sb2.toString());
            this.hasAudioFocus = false;
        }
    }

    public final void setAd(@Nullable InternalAudioAd internalAudioAd) {
        Features features;
        Playback playback;
        this.audioAd = internalAudioAd;
        this.volumeThresholdForCurrentAd = (internalAudioAd == null || (features = internalAudioAd.getFeatures()) == null || (playback = features.getPlayback()) == null) ? 0.0f : playback.getVolumeThreshold();
        updateVolumeParameters();
        startObservingVolumeChanges();
    }

    @Override // com.audiomob.sdk.interfaces.managers.IDeviceManager
    public void setOnCurrentVolumeUpdated(@NotNull List<oc.l> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.onCurrentVolumeUpdated = list;
    }

    public final void unsubscribeCallbacks() {
        AudioManager audioManager;
        this.pauseManager.getOnPauseReasonRemoved().remove(this.onAdPauseReasonRemoved);
        this.pauseManager.getOnPauseReasonAdded().remove(this.onAdPauseReasonAdded);
        this.playbackManager.getOnAdPlaybackStarted().remove(this.onAdPlaybackStarted);
        try {
            this.context.getContentResolver().unregisterContentObserver(this);
            AudioDeviceCallback audioDeviceCallback = this.audioDeviceCallback;
            if (audioDeviceCallback != null && (audioManager = this.audioManager) != null) {
                audioManager.unregisterAudioDeviceCallback(audioDeviceCallback);
            }
        } catch (Exception e10) {
            this.amDebug.log("DeviceManager: error unregistering observers: " + e10.getMessage());
        }
        this.isInitialised = false;
    }

    @Override // com.audiomob.sdk.interfaces.managers.IDeviceManager
    public void updateVolumeParameters() {
        initializeAudioManagerIfNeeded();
        updatePauseStateBasedOnVolume(getCurrentVolumeAndUpdateCallbacks());
    }
}
