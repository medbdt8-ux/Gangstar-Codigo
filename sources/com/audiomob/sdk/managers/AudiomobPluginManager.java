package com.audiomob.sdk.managers;

import android.annotation.SuppressLint;
import android.content.Context;
import android.media.AudioManager;
import android.os.Build;
import android.os.Handler;
import com.audiomob.sdk.AudiomobConfig;
import com.audiomob.sdk.data.callbacks.AdEcpm;
import com.audiomob.sdk.data.enums.AdStatus;
import com.audiomob.sdk.data.enums.InitializationStatus;
import com.audiomob.sdk.data.enums.PauseAdEnum;
import com.audiomob.sdk.data.models.AdConfiguration;
import com.audiomob.sdk.data.models.Ecpm;
import com.audiomob.sdk.data.models.InternalAudioAd;
import com.audiomob.sdk.data.models.Moment;
import com.audiomob.sdk.data.responses.SessionAdUnitConfig;
import com.audiomob.sdk.interfaces.managers.IAdPauseManager;
import com.audiomob.sdk.interfaces.managers.IAudiomobCallback;
import com.audiomob.sdk.interfaces.managers.IExoPlayerView;
import com.audiomob.sdk.interfaces.managers.IOutGoingSignalsGranularControlManager;
import com.audiomob.sdk.interfaces.utility.IAMDebug;
import com.audiomob.sdk.interfaces.utility.IAdvertisingIdUtility;
import com.audiomob.sdk.interfaces.utility.IDeviceUtility;
import com.audiomob.sdk.interfaces.utility.IPermissionUtility;
import com.audiomob.sdk.interfaces.utility.IRegulatoryService;
import com.audiomob.sdk.repositories.SessionRepository;
import com.audiomob.sdk.services.AdRequestCoordinator;
import com.audiomob.sdk.services.AdRequestCoordinatorResult;
import com.audiomob.sdk.services.AdStorageService;
import com.audiomob.sdk.services.FrequencyCapService;
import com.audiomob.sdk.services.VolumeService;
import com.audiomob.sdk.services.exceptionhandler.ErrorHandler;
import com.audiomob.sdk.services.exceptionhandler.ErrorHandlerFactory;
import com.audiomob.sdk.services.exceptionhandler.UnknownError;
import com.audiomob.sdk.services.openmeasurement.OpenMeasurementService;
import com.audiomob.sdk.utility.AdvertisingIdUtility;
import com.audiomob.sdk.utility.AudioFocusRequestBuilderWrapper;
import com.audiomob.sdk.utility.AudiomobAdvertisingIdClient;
import com.audiomob.sdk.utility.DefaultExoPlayerBuilderWrapper;
import com.audiomob.sdk.utility.DeveloperUtility;
import com.audiomob.sdk.utility.DeviceUtility;
import com.audiomob.sdk.utility.InternetCheckService;
import com.audiomob.sdk.utility.InternetCheckServiceImpl;
import com.audiomob.sdk.utility.LifecycleOwnerWrapperImpl;
import com.audiomob.sdk.utility.MediaItemImp;
import com.audiomob.sdk.utility.RegulatoryService;
import com.audiomob.sdk.utility.SharedPreferencesUtility;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.b0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class AudiomobPluginManager {

    @NotNull
    public static final Companion Companion = new Companion(null);

    @SuppressLint({"StaticFieldLeak"})
    @Nullable
    private static volatile AudiomobPluginManager instance;
    private AdManager adManager;
    private AdRequestCoordinator adRequestCoordinator;
    private AdRetrievalService adRetrievalService;
    private AdStorageService adStorageService;
    private UiManager adUiManager;

    @NotNull
    private final IAdvertisingIdUtility advertisingIdUtility;
    private boolean advertisingInfoRetrieved;

    @NotNull
    private final IAMDebug amDebug;

    @NotNull
    private final AudiomobSettings audiomobSettings;
    private final boolean backgroundModeEnabled;
    private AdCachingManager cacheManger;
    private CallbackManager callbackManager;
    private ClickthroughManager clickthroughManager;

    @Nullable
    private final AudiomobConfig config;

    @NotNull
    private final Context context;
    private DeveloperUtility developerUtility;

    @NotNull
    private final String deviceId;
    private DeviceManager deviceManager;
    private IDeviceUtility deviceUtility;

    @NotNull
    private final ErrorHandler errorHandler;

    @NotNull
    private final IExoPlayerView exoPlayerView;
    private FrequencyCapService frequencyCapService;
    private IOutGoingSignalsGranularControlManager granularControlManager;

    @NotNull
    private final Handler handler;

    @NotNull
    private final InternetCheckService internetCheckService;
    private boolean isTestAds;
    private AudiomobLocationManager locationManager;

    @NotNull
    private final NetworkModule networkModule;
    private OpenMeasurementManager openMeasurementManager;

    @NotNull
    private final IAdPauseManager pauseManager;

    @NotNull
    private final IPermissionUtility permissionUtility;
    private PlaybackManager playbackManager;

    @NotNull
    private final IRegulatoryService regulatoryService;

    @NotNull
    private final String sdkVersion;
    private SessionRequestBuilder sessionBuilder;

    @NotNull
    private final SessionRepository sessionRepository;

    @NotNull
    private final SharedPreferencesUtility sharedPreferencesUtility;
    private TrackingEventManager trackingEventManager;
    private VolumeService volumeService;

    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.l lVar) {
            this();
        }

        public static /* synthetic */ AudiomobPluginManager getInstance$default(Companion companion, Context context, IExoPlayerView iExoPlayerView, Handler handler, IAMDebug iAMDebug, IPermissionUtility iPermissionUtility, String str, String str2, boolean z10, AudiomobConfig audiomobConfig, IRegulatoryService iRegulatoryService, IAdPauseManager iAdPauseManager, String str3, NetworkModule networkModule, String str4, AudiomobSettings audiomobSettings, IAdvertisingIdUtility iAdvertisingIdUtility, SharedPreferencesUtility sharedPreferencesUtility, int i10, Object obj) {
            String str5;
            AudiomobSettings audiomobSettings2;
            boolean z11 = (i10 & 128) != 0 ? false : z10;
            IRegulatoryService regulatoryService = (i10 & 512) != 0 ? new RegulatoryService(context) : iRegulatoryService;
            IAdPauseManager adPauseManager = (i10 & 1024) != 0 ? new AdPauseManager() : iAdPauseManager;
            if ((i10 & 2048) != 0) {
                String deviceId$Audiomob_android_sdk_release = new DeviceSettingsUtils().getDeviceId$Audiomob_android_sdk_release(context, iAMDebug);
                if (deviceId$Audiomob_android_sdk_release == null) {
                    deviceId$Audiomob_android_sdk_release = "";
                }
                str5 = deviceId$Audiomob_android_sdk_release;
            } else {
                str5 = str3;
            }
            NetworkModule networkModule2 = (i10 & 4096) != 0 ? new NetworkModule(context, iAMDebug) : networkModule;
            String str6 = (i10 & 8192) != 0 ? "10.1.1" : str4;
            if ((i10 & 16384) != 0) {
                AudiomobSettings audiomobSettings3 = new AudiomobSettings();
                audiomobSettings3.setBundleId(str2);
                audiomobSettings3.setApiKey(str);
                audiomobSettings3.setBackgroundModeEnabled(z11);
                audiomobSettings2 = audiomobSettings3;
            } else {
                audiomobSettings2 = audiomobSettings;
            }
            return companion.getInstance(context, iExoPlayerView, handler, iAMDebug, iPermissionUtility, str, str2, z11, audiomobConfig, regulatoryService, adPauseManager, str5, networkModule2, str6, audiomobSettings2, (32768 & i10) != 0 ? new AdvertisingIdUtility(audiomobSettings2, iAMDebug) : iAdvertisingIdUtility, (i10 & 65536) != 0 ? new SharedPreferencesUtility(context) : sharedPreferencesUtility);
        }

        @NotNull
        public final AudiomobPluginManager getInstance(@NotNull Context context, @NotNull IExoPlayerView exoPlayerView, @NotNull Handler handler, @NotNull IAMDebug amDebug, @NotNull IPermissionUtility permissionUtility, @NotNull String apiKey, @Nullable String str, boolean z10, @Nullable AudiomobConfig audiomobConfig, @NotNull IRegulatoryService regulatoryService, @NotNull IAdPauseManager pauseManager, @NotNull String deviceId, @NotNull NetworkModule networkModule, @NotNull String sdkVersion, @NotNull AudiomobSettings audiomobSettings, @NotNull IAdvertisingIdUtility advertisingIdUtility, @NotNull SharedPreferencesUtility sharedPreferencesUtility) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(exoPlayerView, "exoPlayerView");
            Intrinsics.checkNotNullParameter(handler, "handler");
            Intrinsics.checkNotNullParameter(amDebug, "amDebug");
            Intrinsics.checkNotNullParameter(permissionUtility, "permissionUtility");
            Intrinsics.checkNotNullParameter(apiKey, "apiKey");
            Intrinsics.checkNotNullParameter(regulatoryService, "regulatoryService");
            Intrinsics.checkNotNullParameter(pauseManager, "pauseManager");
            Intrinsics.checkNotNullParameter(deviceId, "deviceId");
            Intrinsics.checkNotNullParameter(networkModule, "networkModule");
            Intrinsics.checkNotNullParameter(sdkVersion, "sdkVersion");
            Intrinsics.checkNotNullParameter(audiomobSettings, "audiomobSettings");
            Intrinsics.checkNotNullParameter(advertisingIdUtility, "advertisingIdUtility");
            Intrinsics.checkNotNullParameter(sharedPreferencesUtility, "sharedPreferencesUtility");
            AudiomobPluginManager audiomobPluginManager = AudiomobPluginManager.instance;
            if (audiomobPluginManager == null) {
                synchronized (this) {
                    audiomobPluginManager = AudiomobPluginManager.instance;
                    if (audiomobPluginManager == null) {
                        audiomobPluginManager = new AudiomobPluginManager(context, exoPlayerView, handler, amDebug, permissionUtility, z10, regulatoryService, pauseManager, deviceId, networkModule, sdkVersion, audiomobSettings, advertisingIdUtility, sharedPreferencesUtility, audiomobConfig, null, null, null, 229376, null);
                        AudiomobPluginManager.instance = audiomobPluginManager;
                    }
                }
            }
            return audiomobPluginManager;
        }

        private Companion() {
        }
    }

    private AudiomobPluginManager(Context context, IExoPlayerView iExoPlayerView, Handler handler, IAMDebug iAMDebug, IPermissionUtility iPermissionUtility, boolean z10, IRegulatoryService iRegulatoryService, IAdPauseManager iAdPauseManager, String str, NetworkModule networkModule, String str2, AudiomobSettings audiomobSettings, IAdvertisingIdUtility iAdvertisingIdUtility, SharedPreferencesUtility sharedPreferencesUtility, AudiomobConfig audiomobConfig, InternetCheckService internetCheckService, SessionRepository sessionRepository, ErrorHandler errorHandler) {
        this.context = context;
        this.exoPlayerView = iExoPlayerView;
        this.handler = handler;
        this.amDebug = iAMDebug;
        this.permissionUtility = iPermissionUtility;
        this.backgroundModeEnabled = z10;
        this.regulatoryService = iRegulatoryService;
        this.pauseManager = iAdPauseManager;
        this.deviceId = str;
        this.networkModule = networkModule;
        this.sdkVersion = str2;
        this.audiomobSettings = audiomobSettings;
        this.advertisingIdUtility = iAdvertisingIdUtility;
        this.sharedPreferencesUtility = sharedPreferencesUtility;
        this.config = audiomobConfig;
        this.internetCheckService = internetCheckService;
        this.sessionRepository = sessionRepository;
        this.errorHandler = errorHandler;
        try {
            initialize();
        } catch (Exception e10) {
            this.amDebug.log("[ERROR] Failed to initialize sdk: " + e10.getMessage());
            IAMDebug iAMDebug2 = this.amDebug;
            AudiomobSettings audiomobSettings2 = this.audiomobSettings;
            UiManager uiManager = this.adUiManager;
            if (uiManager == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adUiManager");
                uiManager = null;
            }
            CallbackManager callbackManager = new CallbackManager(iAMDebug2, null, null, audiomobSettings2, null, uiManager);
            this.callbackManager = callbackManager;
            callbackManager.fireOnSDKInitializedCallback(InitializationStatus.FAILED);
            ErrorHandler.DefaultImpls.recordError$default(this.errorHandler, new UnknownError(0, "Failed to initialize sdk: " + e10.getMessage(), 1, null), null, null, 6, null);
        }
    }

    private final void applyConfig(AudiomobConfig audiomobConfig) {
        Boolean sendConsentStrings;
        Boolean onlySendContextualSignals;
        Boolean doNotSendAnyDeviceIdsForNonConsentedUsers;
        Boolean sendAndroidIdAsAFallback;
        Boolean sendAdvertisingId;
        Boolean sendGeoLocation;
        Boolean forceTestAds;
        if (audiomobConfig != null && (forceTestAds = audiomobConfig.getForceTestAds()) != null) {
            setForceTestAds$Audiomob_android_sdk_release(forceTestAds.booleanValue());
        }
        if (audiomobConfig != null && (sendGeoLocation = audiomobConfig.getSendGeoLocation()) != null) {
            setSendGeoLocation$Audiomob_android_sdk_release(sendGeoLocation.booleanValue());
        }
        if (audiomobConfig != null && (sendAdvertisingId = audiomobConfig.getSendAdvertisingId()) != null) {
            setSendAdvertisingId$Audiomob_android_sdk_release(sendAdvertisingId.booleanValue());
        }
        if (audiomobConfig != null && (sendAndroidIdAsAFallback = audiomobConfig.getSendAndroidIdAsAFallback()) != null) {
            setSendAndroidIdAsAFallback$Audiomob_android_sdk_release(sendAndroidIdAsAFallback.booleanValue());
        }
        if (audiomobConfig != null && (doNotSendAnyDeviceIdsForNonConsentedUsers = audiomobConfig.getDoNotSendAnyDeviceIdsForNonConsentedUsers()) != null) {
            setDoNotSendAnyDeviceIdsForNonConsentedUsers$Audiomob_android_sdk_release(doNotSendAnyDeviceIdsForNonConsentedUsers.booleanValue());
        }
        if (audiomobConfig != null && (onlySendContextualSignals = audiomobConfig.getOnlySendContextualSignals()) != null) {
            setOnlySendContextualSignals$Audiomob_android_sdk_release(onlySendContextualSignals.booleanValue());
        }
        if (audiomobConfig == null || (sendConsentStrings = audiomobConfig.getSendConsentStrings()) == null) {
            return;
        }
        setSendConsentStrings$Audiomob_android_sdk_release(sendConsentStrings.booleanValue());
    }

    private final void determineAdvertisingInfo() {
        if (this.advertisingInfoRetrieved) {
            return;
        }
        this.advertisingInfoRetrieved = true;
        AudiomobAdvertisingIdClient audiomobAdvertisingIdClient = new AudiomobAdvertisingIdClient(this.context, this.amDebug);
        AdRequestCoordinator adRequestCoordinator = this.adRequestCoordinator;
        SessionRequestBuilder sessionRequestBuilder = null;
        if (adRequestCoordinator == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adRequestCoordinator");
            adRequestCoordinator = null;
        }
        audiomobAdvertisingIdClient.subscribeAdvertisingIdClient(adRequestCoordinator);
        SessionRequestBuilder sessionRequestBuilder2 = this.sessionBuilder;
        if (sessionRequestBuilder2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sessionBuilder");
        } else {
            sessionRequestBuilder = sessionRequestBuilder2;
        }
        audiomobAdvertisingIdClient.subscribeAdvertisingIdClient(sessionRequestBuilder);
        audiomobAdvertisingIdClient.start();
    }

    private final boolean hasBackgroundPermission(Context context) {
        return Build.VERSION.SDK_INT < 28 || this.permissionUtility.hasBackgroundPermission(context);
    }

    private final void initialize() throws Exception {
        VolumeService volumeService;
        FrequencyCapService frequencyCapService;
        VolumeService volumeService2;
        PlaybackManager playbackManager;
        ClickthroughManager clickthroughManager;
        VolumeService volumeService3;
        ClickthroughManager clickthroughManager2;
        PlaybackManager playbackManager2;
        UiManager uiManager;
        UiManager uiManager2;
        PlaybackManager playbackManager3;
        PlaybackManager playbackManager4;
        UiManager uiManager3;
        OpenMeasurementManager openMeasurementManager;
        FrequencyCapService frequencyCapService2;
        AdRetrievalService adRetrievalService;
        VolumeService volumeService4;
        TrackingEventManager trackingEventManager;
        PlaybackManager playbackManager5;
        AdManager adManager;
        ClickthroughManager clickthroughManager3;
        UiManager uiManager4;
        IDeviceUtility iDeviceUtility;
        VolumeService volumeService5;
        SessionRequestBuilder sessionRequestBuilder;
        AdRequestCoordinator adRequestCoordinator;
        AdStorageService adStorageService;
        AdManager adManager2;
        FrequencyCapService frequencyCapService3;
        TrackingEventManager trackingEventManager2;
        if (this.backgroundModeEnabled && !hasBackgroundPermission(this.context)) {
            throw new Exception("Your app's Gradle settings do not have the android.permission.FOREGROUND_SERVICE permission enabled.");
        }
        this.frequencyCapService = new FrequencyCapService(this.sessionRepository, null, null, 6, null);
        Object systemService = this.context.getSystemService("audio");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.media.AudioManager");
        this.volumeService = new VolumeService((AudioManager) systemService, this.amDebug);
        AudiomobLocationManager audiomobLocationManager = new AudiomobLocationManager(this.audiomobSettings);
        this.locationManager = audiomobLocationManager;
        DeviceUtility deviceUtility = new DeviceUtility(this.audiomobSettings, this.amDebug, audiomobLocationManager);
        this.deviceUtility = deviceUtility;
        AdRequestCoordinator.Companion companion = AdRequestCoordinator.Companion;
        Context context = this.context;
        NetworkModule networkModule = this.networkModule;
        SessionRepository sessionRepository = this.sessionRepository;
        AudiomobSettings audiomobSettings = this.audiomobSettings;
        String str = this.sdkVersion;
        String str2 = this.deviceId;
        IAdvertisingIdUtility iAdvertisingIdUtility = this.advertisingIdUtility;
        IRegulatoryService iRegulatoryService = this.regulatoryService;
        VolumeService volumeService6 = this.volumeService;
        if (volumeService6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("volumeService");
            volumeService = null;
        } else {
            volumeService = volumeService6;
        }
        FrequencyCapService frequencyCapService4 = this.frequencyCapService;
        if (frequencyCapService4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("frequencyCapService");
            frequencyCapService = null;
        } else {
            frequencyCapService = frequencyCapService4;
        }
        AdRequestCoordinatorResult adRequestCoordinatorResultCreate = companion.create(context, networkModule, sessionRepository, audiomobSettings, str, str2, iAdvertisingIdUtility, deviceUtility, iRegulatoryService, volumeService, frequencyCapService, this.errorHandler, this.amDebug, this.internetCheckService);
        this.adRequestCoordinator = adRequestCoordinatorResultCreate.getCoordinator();
        this.developerUtility = adRequestCoordinatorResultCreate.getDeveloperUtility();
        IExoPlayerView iExoPlayerView = this.exoPlayerView;
        IAMDebug iAMDebug = this.amDebug;
        LifecycleOwnerWrapperImpl lifecycleOwnerWrapperImpl = new LifecycleOwnerWrapperImpl();
        DefaultExoPlayerBuilderWrapper defaultExoPlayerBuilderWrapper = new DefaultExoPlayerBuilderWrapper();
        MediaItemImp mediaItemImp = new MediaItemImp();
        IAdPauseManager iAdPauseManager = this.pauseManager;
        AudiomobSettings audiomobSettings2 = this.audiomobSettings;
        VolumeService volumeService7 = this.volumeService;
        if (volumeService7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("volumeService");
            volumeService2 = null;
        } else {
            volumeService2 = volumeService7;
        }
        this.playbackManager = new PlaybackManager(iExoPlayerView, iAMDebug, lifecycleOwnerWrapperImpl, defaultExoPlayerBuilderWrapper, mediaItemImp, iAdPauseManager, audiomobSettings2, volumeService2, this.errorHandler);
        this.clickthroughManager = new ClickthroughManager(this.amDebug, this.errorHandler);
        Context context2 = this.context;
        PlaybackManager playbackManager6 = this.playbackManager;
        if (playbackManager6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("playbackManager");
            playbackManager = null;
        } else {
            playbackManager = playbackManager6;
        }
        IAMDebug iAMDebug2 = this.amDebug;
        ClickthroughManager clickthroughManager4 = this.clickthroughManager;
        if (clickthroughManager4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clickthroughManager");
            clickthroughManager = null;
        } else {
            clickthroughManager = clickthroughManager4;
        }
        IAdPauseManager iAdPauseManager2 = this.pauseManager;
        SessionRepository sessionRepository2 = this.sessionRepository;
        VolumeService volumeService8 = this.volumeService;
        if (volumeService8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("volumeService");
            volumeService3 = null;
        } else {
            volumeService3 = volumeService8;
        }
        this.adUiManager = new UiManager(context2, playbackManager, iAMDebug2, clickthroughManager, iAdPauseManager2, sessionRepository2, volumeService3, this.errorHandler, null, 256, null);
        AudiomobSettings audiomobSettings3 = this.audiomobSettings;
        ClickthroughManager clickthroughManager5 = this.clickthroughManager;
        if (clickthroughManager5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clickthroughManager");
            clickthroughManager2 = null;
        } else {
            clickthroughManager2 = clickthroughManager5;
        }
        NetworkModule networkModule2 = this.networkModule;
        PlaybackManager playbackManager7 = this.playbackManager;
        if (playbackManager7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("playbackManager");
            playbackManager2 = null;
        } else {
            playbackManager2 = playbackManager7;
        }
        UiManager uiManager5 = this.adUiManager;
        if (uiManager5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adUiManager");
            uiManager = null;
        } else {
            uiManager = uiManager5;
        }
        TrackingEventManager trackingEventManager3 = new TrackingEventManager(audiomobSettings3, clickthroughManager2, networkModule2, playbackManager2, uiManager, this.sessionRepository, null, null, 192, null);
        this.trackingEventManager = trackingEventManager3;
        Context context3 = this.context;
        IAMDebug iAMDebug3 = this.amDebug;
        OpenMeasurementService openMeasurementService = new OpenMeasurementService(this.context, this.amDebug);
        SessionRepository sessionRepository3 = this.sessionRepository;
        UiManager uiManager6 = this.adUiManager;
        if (uiManager6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adUiManager");
            uiManager2 = null;
        } else {
            uiManager2 = uiManager6;
        }
        this.openMeasurementManager = new OpenMeasurementManager(context3, iAMDebug3, trackingEventManager3, openMeasurementService, sessionRepository3, uiManager2, this.errorHandler, this.sdkVersion);
        this.granularControlManager = new OutGoingSignalsGranularControlManager(this.audiomobSettings);
        AdStorageService adStorageService2 = new AdStorageService(this.amDebug);
        this.adStorageService = adStorageService2;
        AdRequestCoordinator adRequestCoordinator2 = this.adRequestCoordinator;
        if (adRequestCoordinator2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adRequestCoordinator");
            adRequestCoordinator2 = null;
        }
        this.adRetrievalService = new AdRetrievalService(adStorageService2, adRequestCoordinator2);
        Context context4 = this.context;
        Handler handler = this.handler;
        IAMDebug iAMDebug4 = this.amDebug;
        AudioFocusRequestBuilderWrapper audioFocusRequestBuilderWrapper = new AudioFocusRequestBuilderWrapper();
        PlaybackManager playbackManager8 = this.playbackManager;
        if (playbackManager8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("playbackManager");
            playbackManager3 = null;
        } else {
            playbackManager3 = playbackManager8;
        }
        DeviceManager deviceManager = new DeviceManager(context4, handler, iAMDebug4, audioFocusRequestBuilderWrapper, playbackManager3, this.pauseManager, this.audiomobSettings, this.errorHandler);
        this.deviceManager = deviceManager;
        PlaybackManager playbackManager9 = this.playbackManager;
        if (playbackManager9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("playbackManager");
            playbackManager4 = null;
        } else {
            playbackManager4 = playbackManager9;
        }
        UiManager uiManager7 = this.adUiManager;
        if (uiManager7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adUiManager");
            uiManager3 = null;
        } else {
            uiManager3 = uiManager7;
        }
        OpenMeasurementManager openMeasurementManager2 = this.openMeasurementManager;
        if (openMeasurementManager2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("openMeasurementManager");
            openMeasurementManager = null;
        } else {
            openMeasurementManager = openMeasurementManager2;
        }
        FrequencyCapService frequencyCapService5 = this.frequencyCapService;
        if (frequencyCapService5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("frequencyCapService");
            frequencyCapService2 = null;
        } else {
            frequencyCapService2 = frequencyCapService5;
        }
        AudiomobSettings audiomobSettings4 = this.audiomobSettings;
        IAMDebug iAMDebug5 = this.amDebug;
        AdRetrievalService adRetrievalService2 = this.adRetrievalService;
        if (adRetrievalService2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adRetrievalService");
            adRetrievalService = null;
        } else {
            adRetrievalService = adRetrievalService2;
        }
        VolumeService volumeService9 = this.volumeService;
        if (volumeService9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("volumeService");
            volumeService4 = null;
        } else {
            volumeService4 = volumeService9;
        }
        TrackingEventManager trackingEventManager4 = this.trackingEventManager;
        if (trackingEventManager4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("trackingEventManager");
            trackingEventManager = null;
        } else {
            trackingEventManager = trackingEventManager4;
        }
        this.adManager = new AdManager(deviceManager, playbackManager4, uiManager3, openMeasurementManager, frequencyCapService2, audiomobSettings4, iAMDebug5, adRetrievalService, volumeService4, trackingEventManager, this.internetCheckService, this.pauseManager, null, null, 12288, null);
        IAMDebug iAMDebug6 = this.amDebug;
        PlaybackManager playbackManager10 = this.playbackManager;
        if (playbackManager10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("playbackManager");
            playbackManager5 = null;
        } else {
            playbackManager5 = playbackManager10;
        }
        AdManager adManager3 = this.adManager;
        if (adManager3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adManager");
            adManager = null;
        } else {
            adManager = adManager3;
        }
        AudiomobSettings audiomobSettings5 = this.audiomobSettings;
        ClickthroughManager clickthroughManager6 = this.clickthroughManager;
        if (clickthroughManager6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clickthroughManager");
            clickthroughManager3 = null;
        } else {
            clickthroughManager3 = clickthroughManager6;
        }
        UiManager uiManager8 = this.adUiManager;
        if (uiManager8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adUiManager");
            uiManager4 = null;
        } else {
            uiManager4 = uiManager8;
        }
        CallbackManager callbackManager = new CallbackManager(iAMDebug6, playbackManager5, adManager, audiomobSettings5, clickthroughManager3, uiManager4);
        this.callbackManager = callbackManager;
        callbackManager.fireOnSDKInitializedCallback(InitializationStatus.SUCCESS);
        applyConfig(this.config);
        IDeviceUtility iDeviceUtility2 = this.deviceUtility;
        if (iDeviceUtility2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("deviceUtility");
            iDeviceUtility = null;
        } else {
            iDeviceUtility = iDeviceUtility2;
        }
        IRegulatoryService iRegulatoryService2 = this.regulatoryService;
        AudiomobSettings audiomobSettings6 = this.audiomobSettings;
        String str3 = this.sdkVersion;
        IAdvertisingIdUtility iAdvertisingIdUtility2 = this.advertisingIdUtility;
        VolumeService volumeService10 = this.volumeService;
        if (volumeService10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("volumeService");
            volumeService5 = null;
        } else {
            volumeService5 = volumeService10;
        }
        this.sessionBuilder = new SessionRequestBuilder(iDeviceUtility, iRegulatoryService2, audiomobSettings6, str3, iAdvertisingIdUtility2, volumeService5, this.deviceId, null, 128, null);
        determineAdvertisingInfo();
        IAMDebug iAMDebug7 = this.amDebug;
        NetworkModule networkModule3 = this.networkModule;
        SessionRequestBuilder sessionRequestBuilder2 = this.sessionBuilder;
        if (sessionRequestBuilder2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sessionBuilder");
            sessionRequestBuilder = null;
        } else {
            sessionRequestBuilder = sessionRequestBuilder2;
        }
        SessionManager sessionManager = new SessionManager(iAMDebug7, networkModule3, sessionRequestBuilder, this.audiomobSettings.getApiKey(), this.sessionRepository, this.errorHandler, null, 64, null);
        SessionRequestBuilder sessionRequestBuilder3 = this.sessionBuilder;
        if (sessionRequestBuilder3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sessionBuilder");
            sessionRequestBuilder3 = null;
        }
        sessionRequestBuilder3.setSessionManager(sessionManager, this.context);
        AdRequestCoordinator adRequestCoordinator3 = this.adRequestCoordinator;
        if (adRequestCoordinator3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adRequestCoordinator");
            adRequestCoordinator = null;
        } else {
            adRequestCoordinator = adRequestCoordinator3;
        }
        SessionRepository sessionRepository4 = this.sessionRepository;
        AdStorageService adStorageService3 = this.adStorageService;
        if (adStorageService3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adStorageService");
            adStorageService = null;
        } else {
            adStorageService = adStorageService3;
        }
        Context context5 = this.context;
        AdManager adManager4 = this.adManager;
        if (adManager4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adManager");
            adManager2 = null;
        } else {
            adManager2 = adManager4;
        }
        FrequencyCapService frequencyCapService6 = this.frequencyCapService;
        if (frequencyCapService6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("frequencyCapService");
            frequencyCapService3 = null;
        } else {
            frequencyCapService3 = frequencyCapService6;
        }
        TrackingEventManager trackingEventManager5 = this.trackingEventManager;
        if (trackingEventManager5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("trackingEventManager");
            trackingEventManager2 = null;
        } else {
            trackingEventManager2 = trackingEventManager5;
        }
        this.cacheManger = new AdCachingManager(adRequestCoordinator, sessionRepository4, adStorageService, context5, adManager2, sessionManager, frequencyCapService3, trackingEventManager2, this.isTestAds, null, null, 1536, null);
    }

    public final boolean getAdAvailability$Audiomob_android_sdk_release(@NotNull String adUnitId) {
        AdStorageService adStorageService;
        Object next;
        Intrinsics.checkNotNullParameter(adUnitId, "adUnitId");
        Iterator<T> it = this.sessionRepository.getAdUnits().iterator();
        while (true) {
            adStorageService = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (Intrinsics.areEqual(((SessionAdUnitConfig) next).getId(), adUnitId)) {
                break;
            }
        }
        SessionAdUnitConfig sessionAdUnitConfig = (SessionAdUnitConfig) next;
        boolean available = sessionAdUnitConfig != null ? sessionAdUnitConfig.getAvailable() : true;
        AdStorageService adStorageService2 = this.adStorageService;
        if (adStorageService2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adStorageService");
        } else {
            adStorageService = adStorageService2;
        }
        return adStorageService.cachedAdSequenceExists(adUnitId) || available;
    }

    @NotNull
    public final AdEcpm getAdCPM(@NotNull String adUnitId) {
        Ecpm ecpm;
        Object next;
        String currency;
        InternalAudioAd internalAudioAd;
        Intrinsics.checkNotNullParameter(adUnitId, "adUnitId");
        Iterator<T> it = this.sessionRepository.getAdUnits().iterator();
        while (true) {
            ecpm = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (Intrinsics.areEqual(((SessionAdUnitConfig) next).getId(), adUnitId)) {
                break;
            }
        }
        SessionAdUnitConfig sessionAdUnitConfig = (SessionAdUnitConfig) next;
        Ecpm ecpm2 = sessionAdUnitConfig != null ? sessionAdUnitConfig.getEcpm() : null;
        AdStorageService adStorageService = this.adStorageService;
        if (adStorageService == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adStorageService");
            adStorageService = null;
        }
        List<InternalAudioAd> cachedAdSequence = adStorageService.getCachedAdSequence(adUnitId);
        if (cachedAdSequence != null && (internalAudioAd = (InternalAudioAd) b0.firstOrNull((List) cachedAdSequence)) != null) {
            ecpm = internalAudioAd.getEcpm();
        }
        int value = ecpm != null ? ecpm.getValue() : ecpm2 != null ? ecpm2.getValue() : 0;
        if ((ecpm == null || (currency = ecpm.getCurrency()) == null) && (ecpm2 == null || (currency = ecpm2.getCurrency()) == null)) {
            currency = "USD";
        }
        return new AdEcpm(value / 1000000.0f, currency);
    }

    @NotNull
    public final AdStatus getAdStatus() {
        AdManager adManager = this.adManager;
        if (adManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adManager");
            adManager = null;
        }
        return !adManager.getAdSegmentStarted() ? AdStatus.IDLE : this.pauseManager.getHasPauseReasons() ? AdStatus.PAUSED : AdStatus.PLAYING;
    }

    @NotNull
    public final DeveloperUtility getDeveloperUtility$Audiomob_android_sdk_release() {
        DeveloperUtility developerUtility = this.developerUtility;
        if (developerUtility != null) {
            return developerUtility;
        }
        Intrinsics.throwUninitializedPropertyAccessException("developerUtility");
        return null;
    }

    public final boolean getDoNotSendAnyDeviceIdsForNonConsentedUsers$Audiomob_android_sdk_release() {
        IOutGoingSignalsGranularControlManager iOutGoingSignalsGranularControlManager = this.granularControlManager;
        if (iOutGoingSignalsGranularControlManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("granularControlManager");
            iOutGoingSignalsGranularControlManager = null;
        }
        return iOutGoingSignalsGranularControlManager.getDoNotSendAnyDeviceIdsForNonConsentedUsers();
    }

    public final boolean getForceTestAds$Audiomob_android_sdk_release() {
        return this.isTestAds;
    }

    public final boolean getOnlySendContextualSignals$Audiomob_android_sdk_release() {
        IOutGoingSignalsGranularControlManager iOutGoingSignalsGranularControlManager = this.granularControlManager;
        if (iOutGoingSignalsGranularControlManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("granularControlManager");
            iOutGoingSignalsGranularControlManager = null;
        }
        return iOutGoingSignalsGranularControlManager.getOnlySendContextualSignals();
    }

    public final boolean getSendAdvertisingId$Audiomob_android_sdk_release() {
        IOutGoingSignalsGranularControlManager iOutGoingSignalsGranularControlManager = this.granularControlManager;
        if (iOutGoingSignalsGranularControlManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("granularControlManager");
            iOutGoingSignalsGranularControlManager = null;
        }
        return iOutGoingSignalsGranularControlManager.getSendAdvertisingId();
    }

    public final boolean getSendAndroidIdAsAFallback$Audiomob_android_sdk_release() {
        IOutGoingSignalsGranularControlManager iOutGoingSignalsGranularControlManager = this.granularControlManager;
        if (iOutGoingSignalsGranularControlManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("granularControlManager");
            iOutGoingSignalsGranularControlManager = null;
        }
        return iOutGoingSignalsGranularControlManager.getSendAndroidIdAsAFallback();
    }

    public final boolean getSendConsentStrings$Audiomob_android_sdk_release() {
        return this.regulatoryService.getSendConsentStrings();
    }

    public final boolean getSendGeoLocation$Audiomob_android_sdk_release() {
        AudiomobLocationManager audiomobLocationManager = this.locationManager;
        if (audiomobLocationManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("locationManager");
            audiomobLocationManager = null;
        }
        return audiomobLocationManager.getSendGeoLocation();
    }

    public final void pauseAd$Audiomob_android_sdk_release() {
        this.pauseManager.addPauseReason(PauseAdEnum.PauseMethodCalled);
    }

    public final void pauseLifeCycle$Audiomob_android_sdk_release() {
        if (this.audiomobSettings.getBackgroundModeEnabled()) {
            return;
        }
        PlaybackManager playbackManager = this.playbackManager;
        if (playbackManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("playbackManager");
            playbackManager = null;
        }
        playbackManager.setLifeCyclePaused(true);
        this.pauseManager.addPauseReason(PauseAdEnum.AppInBackground);
    }

    public final void release() {
        CallbackManager callbackManager = this.callbackManager;
        if (callbackManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("callbackManager");
            callbackManager = null;
        }
        callbackManager.unsubscribeInternalCallbacks$Audiomob_android_sdk_release();
        PlaybackManager playbackManager = this.playbackManager;
        if (playbackManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("playbackManager");
            playbackManager = null;
        }
        playbackManager.unsubscribeCallbacks();
        DeviceManager deviceManager = this.deviceManager;
        if (deviceManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("deviceManager");
            deviceManager = null;
        }
        deviceManager.unsubscribeCallbacks();
        UiManager uiManager = this.adUiManager;
        if (uiManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adUiManager");
            uiManager = null;
        }
        uiManager.unsubscribeCallbacks();
        TrackingEventManager trackingEventManager = this.trackingEventManager;
        if (trackingEventManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("trackingEventManager");
            trackingEventManager = null;
        }
        trackingEventManager.unsubscribeCallbacks();
        OpenMeasurementManager openMeasurementManager = this.openMeasurementManager;
        if (openMeasurementManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("openMeasurementManager");
            openMeasurementManager = null;
        }
        openMeasurementManager.unsubscribeCallbacks();
        AdManager adManager = this.adManager;
        if (adManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adManager");
            adManager = null;
        }
        adManager.unsubscribeCallback();
        FrequencyCapService frequencyCapService = this.frequencyCapService;
        if (frequencyCapService == null) {
            Intrinsics.throwUninitializedPropertyAccessException("frequencyCapService");
            frequencyCapService = null;
        }
        frequencyCapService.close();
        this.errorHandler.close();
        AdCachingManager adCachingManager = this.cacheManger;
        if (adCachingManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cacheManger");
            adCachingManager = null;
        }
        adCachingManager.cleanup();
        SessionRequestBuilder sessionRequestBuilder = this.sessionBuilder;
        if (sessionRequestBuilder == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sessionBuilder");
            sessionRequestBuilder = null;
        }
        sessionRequestBuilder.close();
        instance = null;
    }

    public final void removeCallbacks(@NotNull IAudiomobCallback observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        CallbackManager callbackManager = this.callbackManager;
        if (callbackManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("callbackManager");
            callbackManager = null;
        }
        callbackManager.unsubscribeCallbacks$Audiomob_android_sdk_release(observer);
    }

    public final <T extends AdConfiguration> void requestAndPlayAd$Audiomob_android_sdk_release(@NotNull Context context, @NotNull String adUnitId, @Nullable T t10, @Nullable Moment moment) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(adUnitId, "adUnitId");
        try {
            determineAdvertisingInfo();
        } catch (Exception e10) {
            this.amDebug.log("Failed to get Advertising id: " + e10.getMessage());
        }
        AdManager adManager = this.adManager;
        if (adManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adManager");
            adManager = null;
        }
        adManager.requestAndPlayAdSegment(context, t10, this.isTestAds, adUnitId, moment);
    }

    public final void resumeLifeCycle$Audiomob_android_sdk_release() {
        if (this.audiomobSettings.getBackgroundModeEnabled()) {
            return;
        }
        DeviceManager deviceManager = this.deviceManager;
        if (deviceManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("deviceManager");
            deviceManager = null;
        }
        deviceManager.onApplicationFocusRestored();
        this.pauseManager.removePauseReason(PauseAdEnum.AppInBackground);
    }

    public final void resumePausedAd$Audiomob_android_sdk_release() {
        this.pauseManager.removePauseReason(PauseAdEnum.PauseMethodCalled);
    }

    public final void setCallbacks(@NotNull IAudiomobCallback observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        CallbackManager callbackManager = this.callbackManager;
        if (callbackManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("callbackManager");
            callbackManager = null;
        }
        callbackManager.subscribePublicCallback$Audiomob_android_sdk_release(observer);
    }

    public final void setDoNotSendAnyDeviceIdsForNonConsentedUsers$Audiomob_android_sdk_release(boolean z10) {
        IOutGoingSignalsGranularControlManager iOutGoingSignalsGranularControlManager = this.granularControlManager;
        if (iOutGoingSignalsGranularControlManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("granularControlManager");
            iOutGoingSignalsGranularControlManager = null;
        }
        iOutGoingSignalsGranularControlManager.setDoNotSendAnyDeviceIdsForNonConsentedUsers(z10);
    }

    public final void setForceTestAds$Audiomob_android_sdk_release(boolean z10) {
        this.isTestAds = z10;
    }

    public final void setOnlySendContextualSignals$Audiomob_android_sdk_release(boolean z10) {
        IOutGoingSignalsGranularControlManager iOutGoingSignalsGranularControlManager = this.granularControlManager;
        AudiomobLocationManager audiomobLocationManager = null;
        if (iOutGoingSignalsGranularControlManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("granularControlManager");
            iOutGoingSignalsGranularControlManager = null;
        }
        iOutGoingSignalsGranularControlManager.setOnlySendContextualSignals(z10);
        if (z10) {
            AudiomobLocationManager audiomobLocationManager2 = this.locationManager;
            if (audiomobLocationManager2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("locationManager");
            } else {
                audiomobLocationManager = audiomobLocationManager2;
            }
            audiomobLocationManager.setSendGeoLocation(false);
        }
    }

    public final void setSendAdvertisingId$Audiomob_android_sdk_release(boolean z10) {
        IOutGoingSignalsGranularControlManager iOutGoingSignalsGranularControlManager = this.granularControlManager;
        if (iOutGoingSignalsGranularControlManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("granularControlManager");
            iOutGoingSignalsGranularControlManager = null;
        }
        iOutGoingSignalsGranularControlManager.setSendAdvertisingId(z10);
    }

    public final void setSendAndroidIdAsAFallback$Audiomob_android_sdk_release(boolean z10) {
        IOutGoingSignalsGranularControlManager iOutGoingSignalsGranularControlManager = this.granularControlManager;
        if (iOutGoingSignalsGranularControlManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("granularControlManager");
            iOutGoingSignalsGranularControlManager = null;
        }
        iOutGoingSignalsGranularControlManager.setSendAndroidIdAsAFallback(z10);
    }

    public final void setSendConsentStrings$Audiomob_android_sdk_release(boolean z10) {
        this.regulatoryService.setSendConsentStrings(z10);
    }

    public final void setSendGeoLocation$Audiomob_android_sdk_release(boolean z10) {
        AudiomobLocationManager audiomobLocationManager = this.locationManager;
        IOutGoingSignalsGranularControlManager iOutGoingSignalsGranularControlManager = null;
        if (audiomobLocationManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("locationManager");
            audiomobLocationManager = null;
        }
        audiomobLocationManager.setSendGeoLocation(z10);
        if (z10) {
            IOutGoingSignalsGranularControlManager iOutGoingSignalsGranularControlManager2 = this.granularControlManager;
            if (iOutGoingSignalsGranularControlManager2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("granularControlManager");
            } else {
                iOutGoingSignalsGranularControlManager = iOutGoingSignalsGranularControlManager2;
            }
            iOutGoingSignalsGranularControlManager.setOnlySendContextualSignals(false);
        }
    }

    public final void skipAd$Audiomob_android_sdk_release() {
        PlaybackManager playbackManager = this.playbackManager;
        AdManager adManager = null;
        if (playbackManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("playbackManager");
            playbackManager = null;
        }
        InternalAudioAd audioAd$Audiomob_android_sdk_release = playbackManager.getAudioAd$Audiomob_android_sdk_release();
        if (audioAd$Audiomob_android_sdk_release != null && !audioAd$Audiomob_android_sdk_release.isSkippable()) {
            this.amDebug.log("Skip request denied: Ad not yet eligible for skipping.");
            return;
        }
        AdManager adManager2 = this.adManager;
        if (adManager2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adManager");
        } else {
            adManager = adManager2;
        }
        adManager.skipAd();
    }

    public final void stopAd$Audiomob_android_sdk_release() {
        AdManager adManager = this.adManager;
        if (adManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adManager");
            adManager = null;
        }
        adManager.stopAd();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /* synthetic */ AudiomobPluginManager(Context context, IExoPlayerView iExoPlayerView, Handler handler, IAMDebug iAMDebug, IPermissionUtility iPermissionUtility, boolean z10, IRegulatoryService iRegulatoryService, IAdPauseManager iAdPauseManager, String str, NetworkModule networkModule, String str2, AudiomobSettings audiomobSettings, IAdvertisingIdUtility iAdvertisingIdUtility, SharedPreferencesUtility sharedPreferencesUtility, AudiomobConfig audiomobConfig, InternetCheckService internetCheckService, SessionRepository sessionRepository, ErrorHandler errorHandler, int i10, kotlin.jvm.internal.l lVar) {
        ErrorHandler errorHandlerCreate;
        InternetCheckService internetCheckServiceImpl = (i10 & 32768) != 0 ? new InternetCheckServiceImpl(context) : internetCheckService;
        SessionRepository sessionRepository2 = (i10 & 65536) != 0 ? new SessionRepository(sharedPreferencesUtility) : sessionRepository;
        if ((i10 & 131072) != 0) {
            String packageName = context.getPackageName();
            Intrinsics.checkNotNullExpressionValue(packageName, "getPackageName(...)");
            errorHandlerCreate = new ErrorHandlerFactory(iAMDebug, audiomobSettings, networkModule, sessionRepository2, packageName).create();
        } else {
            errorHandlerCreate = errorHandler;
        }
        this(context, iExoPlayerView, handler, iAMDebug, iPermissionUtility, z10, iRegulatoryService, iAdPauseManager, str, networkModule, str2, audiomobSettings, iAdvertisingIdUtility, sharedPreferencesUtility, audiomobConfig, internetCheckServiceImpl, sessionRepository2, errorHandlerCreate);
    }
}
