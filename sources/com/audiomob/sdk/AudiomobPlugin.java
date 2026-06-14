package com.audiomob.sdk;

import android.annotation.SuppressLint;
import android.app.Application;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.audiomob.sdk.data.callbacks.AdEcpm;
import com.audiomob.sdk.data.enums.AdStatus;
import com.audiomob.sdk.data.models.AdConfiguration;
import com.audiomob.sdk.data.models.Moment;
import com.audiomob.sdk.interfaces.managers.IAudiomobCallback;
import com.audiomob.sdk.interfaces.utility.IAMDebug;
import com.audiomob.sdk.managers.AudiomobPluginManager;
import com.audiomob.sdk.managers.ExoPlayerView;
import com.audiomob.sdk.utility.AMDebug;
import com.audiomob.sdk.utility.PermissionUtility;
import kotlin.ResultKt;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.c;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import kotlin.m;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.s;
import oc.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class AudiomobPlugin {

    @NotNull
    public static final Companion Companion = new Companion(null);

    @SuppressLint({"StaticFieldLeak"})
    @Nullable
    private static volatile AudiomobPlugin instance;
    private boolean _isInitialized;

    @NotNull
    private final IAMDebug amDebug;

    @NotNull
    private final Context context;

    @Nullable
    private Job initializationJob;

    @Nullable
    private IAudiomobCallback pendingCallback;

    @Nullable
    private AudiomobPluginManager pluginManager;

    @NotNull
    private final s scope;

    public static final class Companion {
        public /* synthetic */ Companion(l lVar) {
            this();
        }

        public static /* synthetic */ AudiomobPlugin initialize$default(Companion companion, Context context, String str, String str2, boolean z10, AudiomobConfig audiomobConfig, int i10, Object obj) {
            if ((i10 & 8) != 0) {
                z10 = false;
            }
            boolean z11 = z10;
            if ((i10 & 16) != 0) {
                audiomobConfig = null;
            }
            return companion.initialize(context, str, str2, z11, audiomobConfig);
        }

        /* JADX WARN: Multi-variable type inference failed */
        private final AudiomobPlugin initializeInternal(Context context, String str, String str2, boolean z10, AudiomobConfig audiomobConfig) {
            Context applicationContext;
            AudiomobPlugin audiomobPlugin = AudiomobPlugin.instance;
            if (audiomobPlugin != null) {
                return audiomobPlugin;
            }
            synchronized (this) {
                AudiomobPlugin audiomobPlugin2 = AudiomobPlugin.instance;
                if (audiomobPlugin2 != null) {
                    return audiomobPlugin2;
                }
                AMDebug aMDebug = new AMDebug();
                AudiomobPluginManager audiomobPluginManager = null;
                Object[] objArr = 0;
                Object[] objArr2 = 0;
                Object[] objArr3 = 0;
                try {
                    if (context instanceof Application) {
                        applicationContext = context;
                    } else {
                        applicationContext = context.getApplicationContext();
                        if (applicationContext == null) {
                            throw new IllegalArgumentException("Invalid Context: Unable to get Application Context");
                        }
                    }
                    AudiomobPlugin audiomobPlugin3 = new AudiomobPlugin(audiomobPluginManager, aMDebug, applicationContext, objArr3 == true ? 1 : 0);
                    audiomobPlugin3.startInitialization(str, str2, z10, audiomobConfig);
                    AudiomobPlugin.instance = audiomobPlugin3;
                    return audiomobPlugin3;
                } catch (Exception e10) {
                    aMDebug.print("Failed to initialize AudiomobPlugin: " + e10.getMessage());
                    Context applicationContext2 = context.getApplicationContext();
                    if (applicationContext2 != null) {
                        Intrinsics.checkNotNull(applicationContext2);
                        context = applicationContext2;
                    }
                    return new AudiomobPlugin(objArr2 == true ? 1 : 0, aMDebug, context, objArr == true ? 1 : 0);
                }
            }
        }

        static /* synthetic */ AudiomobPlugin initializeInternal$default(Companion companion, Context context, String str, String str2, boolean z10, AudiomobConfig audiomobConfig, int i10, Object obj) {
            if ((i10 & 8) != 0) {
                z10 = false;
            }
            boolean z11 = z10;
            if ((i10 & 16) != 0) {
                audiomobConfig = null;
            }
            return companion.initializeInternal(context, str, str2, z11, audiomobConfig);
        }

        @NotNull
        public final AudiomobPlugin getInstance() {
            AudiomobPlugin audiomobPlugin = AudiomobPlugin.instance;
            return audiomobPlugin == null ? new AudiomobPlugin(null) : audiomobPlugin;
        }

        @NotNull
        public final AudiomobPlugin initialize(@NotNull Context context, @NotNull String apiKey, @NotNull String bundleId, boolean z10, @Nullable AudiomobConfig audiomobConfig) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(apiKey, "apiKey");
            Intrinsics.checkNotNullParameter(bundleId, "bundleId");
            return initializeInternal(context, apiKey, bundleId, z10, audiomobConfig);
        }

        private Companion() {
        }

        public static /* synthetic */ AudiomobPlugin initialize$default(Companion companion, Context context, String str, boolean z10, AudiomobConfig audiomobConfig, int i10, Object obj) {
            if ((i10 & 4) != 0) {
                z10 = false;
            }
            if ((i10 & 8) != 0) {
                audiomobConfig = null;
            }
            return companion.initialize(context, str, z10, audiomobConfig);
        }

        @NotNull
        public final AudiomobPlugin initialize(@NotNull Context context, @NotNull String apiKey, boolean z10, @Nullable AudiomobConfig audiomobConfig) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(apiKey, "apiKey");
            return initializeInternal(context, apiKey, null, z10, audiomobConfig);
        }
    }

    /* JADX INFO: renamed from: com.audiomob.sdk.AudiomobPlugin$startInitialization$1, reason: invalid class name and case insensitive filesystem */
    @c(c = "com.audiomob.sdk.AudiomobPlugin$startInitialization$1", f = "AudiomobPlugin.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C14481 extends SuspendLambda implements p {
        final /* synthetic */ String $apiKey;
        final /* synthetic */ boolean $backgroundModeEnabled;
        final /* synthetic */ String $bundleId;
        final /* synthetic */ AudiomobConfig $config;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C14481(String str, String str2, boolean z10, AudiomobConfig audiomobConfig, jc.c<? super C14481> cVar) {
            super(2, cVar);
            this.$apiKey = str;
            this.$bundleId = str2;
            this.$backgroundModeEnabled = z10;
            this.$config = audiomobConfig;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final jc.c<m> create(@Nullable Object obj, @NotNull jc.c<?> cVar) {
            return AudiomobPlugin.this.new C14481(this.$apiKey, this.$bundleId, this.$backgroundModeEnabled, this.$config, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            a.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            try {
                ExoPlayerView exoPlayerView = new ExoPlayerView(AudiomobPlugin.this.context);
                Handler handler = new Handler(Looper.getMainLooper());
                PermissionUtility permissionUtility = new PermissionUtility();
                AudiomobPlugin audiomobPlugin = AudiomobPlugin.this;
                audiomobPlugin.pluginManager = AudiomobPluginManager.Companion.getInstance$default(AudiomobPluginManager.Companion, audiomobPlugin.context, exoPlayerView, handler, AudiomobPlugin.this.amDebug, permissionUtility, this.$apiKey, this.$bundleId, this.$backgroundModeEnabled, this.$config, null, null, null, null, null, null, null, null, 130560, null);
                AudiomobPlugin.this._isInitialized = true;
                IAudiomobCallback iAudiomobCallback = AudiomobPlugin.this.pendingCallback;
                if (iAudiomobCallback != null) {
                    AudiomobPlugin audiomobPlugin2 = AudiomobPlugin.this;
                    audiomobPlugin2.setCallbacks(iAudiomobCallback);
                    audiomobPlugin2.pendingCallback = null;
                }
            } catch (Exception e10) {
                AudiomobPlugin.this.amDebug.print("Failed to initialize AudiomobPlugin: " + e10.getMessage());
            }
            return m.f77947a;
        }

        @Override // oc.p
        @Nullable
        public final Object invoke(@NotNull s sVar, @Nullable jc.c<? super m> cVar) {
            return ((C14481) create(sVar, cVar)).invokeSuspend(m.f77947a);
        }
    }

    public /* synthetic */ AudiomobPlugin(AudiomobPluginManager audiomobPluginManager, IAMDebug iAMDebug, Context context, l lVar) {
        this(audiomobPluginManager, iAMDebug, context);
    }

    private final boolean isInitialized() {
        return this._isInitialized && this.pluginManager != null;
    }

    public static /* synthetic */ void playAd$default(AudiomobPlugin audiomobPlugin, AdConfiguration adConfiguration, String str, Moment moment, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            moment = null;
        }
        audiomobPlugin.playAd(adConfiguration, str, moment);
    }

    public static /* synthetic */ void playBackgroundAd$default(AudiomobPlugin audiomobPlugin, String str, Moment moment, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            moment = null;
        }
        audiomobPlugin.playBackgroundAd(str, moment);
    }

    private final <T> T safePluginMangerCall(oc.l lVar, T t10) {
        try {
            AudiomobPluginManager audiomobPluginManager = this.pluginManager;
            if (!isInitialized() || audiomobPluginManager == null) {
                throw new Exception("Plugin not initialized.");
            }
            return (T) lVar.invoke(audiomobPluginManager);
        } catch (Exception e10) {
            this.amDebug.print("Failed to call plugin manager function: " + e10.getMessage());
            return t10;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void startInitialization(String str, String str2, boolean z10, AudiomobConfig audiomobConfig) {
        this.initializationJob = BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new C14481(str, str2, z10, audiomobConfig, null), 3, null);
    }

    public final void addCustomAttribute(@NotNull final String key, @NotNull final String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        safePluginMangerCall(new oc.l() { // from class: com.audiomob.sdk.AudiomobPlugin.addCustomAttribute.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // oc.l
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((AudiomobPluginManager) obj);
                return m.f77947a;
            }

            public final void invoke(@NotNull AudiomobPluginManager safePluginMangerCall) {
                Intrinsics.checkNotNullParameter(safePluginMangerCall, "$this$safePluginMangerCall");
                safePluginMangerCall.getDeveloperUtility$Audiomob_android_sdk_release().addCustomAttribute(key, value);
            }
        }, m.f77947a);
    }

    @Nullable
    public final Object awaitInitialization(@NotNull jc.c<? super m> cVar) {
        Job job = this.initializationJob;
        if (job == null) {
            return m.f77947a;
        }
        Object objJoin = job.join(cVar);
        return objJoin == a.getCOROUTINE_SUSPENDED() ? objJoin : m.f77947a;
    }

    @NotNull
    public final AdEcpm getAdEcpm(@NotNull final String adUnitId) {
        Intrinsics.checkNotNullParameter(adUnitId, "adUnitId");
        return (AdEcpm) safePluginMangerCall(new oc.l() { // from class: com.audiomob.sdk.AudiomobPlugin.getAdEcpm.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // oc.l
            @NotNull
            public final AdEcpm invoke(@NotNull AudiomobPluginManager safePluginMangerCall) {
                Intrinsics.checkNotNullParameter(safePluginMangerCall, "$this$safePluginMangerCall");
                return safePluginMangerCall.getAdCPM(adUnitId);
            }
        }, new AdEcpm(0.0f, "USD"));
    }

    @NotNull
    public final AdStatus getAdStatus() {
        return (AdStatus) safePluginMangerCall(new oc.l() { // from class: com.audiomob.sdk.AudiomobPlugin.getAdStatus.1
            @Override // oc.l
            @NotNull
            public final AdStatus invoke(@NotNull AudiomobPluginManager safePluginMangerCall) {
                Intrinsics.checkNotNullParameter(safePluginMangerCall, "$this$safePluginMangerCall");
                return safePluginMangerCall.getAdStatus();
            }
        }, AdStatus.IDLE);
    }

    public final boolean getDoNotSendAnyDeviceIdsForNonConsentedUsers() {
        return ((Boolean) safePluginMangerCall(new oc.l() { // from class: com.audiomob.sdk.AudiomobPlugin$doNotSendAnyDeviceIdsForNonConsentedUsers$1
            @Override // oc.l
            @NotNull
            public final Boolean invoke(@NotNull AudiomobPluginManager safePluginMangerCall) {
                Intrinsics.checkNotNullParameter(safePluginMangerCall, "$this$safePluginMangerCall");
                return Boolean.valueOf(safePluginMangerCall.getDoNotSendAnyDeviceIdsForNonConsentedUsers$Audiomob_android_sdk_release());
            }
        }, Boolean.FALSE)).booleanValue();
    }

    public final boolean getForceTestAds() {
        return ((Boolean) safePluginMangerCall(new oc.l() { // from class: com.audiomob.sdk.AudiomobPlugin$forceTestAds$1
            @Override // oc.l
            @NotNull
            public final Boolean invoke(@NotNull AudiomobPluginManager safePluginMangerCall) {
                Intrinsics.checkNotNullParameter(safePluginMangerCall, "$this$safePluginMangerCall");
                return Boolean.valueOf(safePluginMangerCall.getForceTestAds$Audiomob_android_sdk_release());
            }
        }, Boolean.FALSE)).booleanValue();
    }

    public final boolean getOnlySendContextualSignals() {
        return ((Boolean) safePluginMangerCall(new oc.l() { // from class: com.audiomob.sdk.AudiomobPlugin$onlySendContextualSignals$1
            @Override // oc.l
            @NotNull
            public final Boolean invoke(@NotNull AudiomobPluginManager safePluginMangerCall) {
                Intrinsics.checkNotNullParameter(safePluginMangerCall, "$this$safePluginMangerCall");
                return Boolean.valueOf(safePluginMangerCall.getOnlySendContextualSignals$Audiomob_android_sdk_release());
            }
        }, Boolean.FALSE)).booleanValue();
    }

    public final boolean getSendAdvertisingId() {
        return ((Boolean) safePluginMangerCall(new oc.l() { // from class: com.audiomob.sdk.AudiomobPlugin$sendAdvertisingId$1
            @Override // oc.l
            @NotNull
            public final Boolean invoke(@NotNull AudiomobPluginManager safePluginMangerCall) {
                Intrinsics.checkNotNullParameter(safePluginMangerCall, "$this$safePluginMangerCall");
                return Boolean.valueOf(safePluginMangerCall.getSendAdvertisingId$Audiomob_android_sdk_release());
            }
        }, Boolean.FALSE)).booleanValue();
    }

    public final boolean getSendAndroidIdAsAFallback() {
        return ((Boolean) safePluginMangerCall(new oc.l() { // from class: com.audiomob.sdk.AudiomobPlugin$sendAndroidIdAsAFallback$1
            @Override // oc.l
            @NotNull
            public final Boolean invoke(@NotNull AudiomobPluginManager safePluginMangerCall) {
                Intrinsics.checkNotNullParameter(safePluginMangerCall, "$this$safePluginMangerCall");
                return Boolean.valueOf(safePluginMangerCall.getSendAndroidIdAsAFallback$Audiomob_android_sdk_release());
            }
        }, Boolean.FALSE)).booleanValue();
    }

    public final boolean getSendConsentStrings() {
        return ((Boolean) safePluginMangerCall(new oc.l() { // from class: com.audiomob.sdk.AudiomobPlugin$sendConsentStrings$1
            @Override // oc.l
            @NotNull
            public final Boolean invoke(@NotNull AudiomobPluginManager safePluginMangerCall) {
                Intrinsics.checkNotNullParameter(safePluginMangerCall, "$this$safePluginMangerCall");
                return Boolean.valueOf(safePluginMangerCall.getSendConsentStrings$Audiomob_android_sdk_release());
            }
        }, Boolean.FALSE)).booleanValue();
    }

    public final boolean getSendGeoLocation() {
        return ((Boolean) safePluginMangerCall(new oc.l() { // from class: com.audiomob.sdk.AudiomobPlugin$sendGeoLocation$1
            @Override // oc.l
            @NotNull
            public final Boolean invoke(@NotNull AudiomobPluginManager safePluginMangerCall) {
                Intrinsics.checkNotNullParameter(safePluginMangerCall, "$this$safePluginMangerCall");
                return Boolean.valueOf(safePluginMangerCall.getSendGeoLocation$Audiomob_android_sdk_release());
            }
        }, Boolean.FALSE)).booleanValue();
    }

    public final boolean isAdAvailable(@NotNull final String adUnit) {
        Intrinsics.checkNotNullParameter(adUnit, "adUnit");
        return ((Boolean) safePluginMangerCall(new oc.l() { // from class: com.audiomob.sdk.AudiomobPlugin.isAdAvailable.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // oc.l
            @NotNull
            public final Boolean invoke(@NotNull AudiomobPluginManager safePluginMangerCall) {
                Intrinsics.checkNotNullParameter(safePluginMangerCall, "$this$safePluginMangerCall");
                return Boolean.valueOf(safePluginMangerCall.getAdAvailability$Audiomob_android_sdk_release(adUnit));
            }
        }, Boolean.FALSE)).booleanValue();
    }

    public final void pauseAd() {
        safePluginMangerCall(new oc.l() { // from class: com.audiomob.sdk.AudiomobPlugin.pauseAd.1
            @Override // oc.l
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((AudiomobPluginManager) obj);
                return m.f77947a;
            }

            public final void invoke(@NotNull AudiomobPluginManager safePluginMangerCall) {
                Intrinsics.checkNotNullParameter(safePluginMangerCall, "$this$safePluginMangerCall");
                safePluginMangerCall.pauseAd$Audiomob_android_sdk_release();
            }
        }, m.f77947a);
    }

    public final void pauseLifeCycle() {
        safePluginMangerCall(new oc.l() { // from class: com.audiomob.sdk.AudiomobPlugin.pauseLifeCycle.1
            @Override // oc.l
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((AudiomobPluginManager) obj);
                return m.f77947a;
            }

            public final void invoke(@NotNull AudiomobPluginManager safePluginMangerCall) {
                Intrinsics.checkNotNullParameter(safePluginMangerCall, "$this$safePluginMangerCall");
                safePluginMangerCall.pauseLifeCycle$Audiomob_android_sdk_release();
            }
        }, m.f77947a);
    }

    public final <T extends AdConfiguration> void playAd(@NotNull final T configuration, @NotNull final String adUnitId, @Nullable final Moment moment) {
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        Intrinsics.checkNotNullParameter(adUnitId, "adUnitId");
        safePluginMangerCall(new oc.l() { // from class: com.audiomob.sdk.AudiomobPlugin.playAd.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Incorrect types in method signature: (Lcom/audiomob/sdk/AudiomobPlugin;Ljava/lang/String;TT;Lcom/audiomob/sdk/data/models/Moment;)V */
            {
                super(1);
            }

            @Override // oc.l
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((AudiomobPluginManager) obj);
                return m.f77947a;
            }

            public final void invoke(@NotNull AudiomobPluginManager safePluginMangerCall) {
                Intrinsics.checkNotNullParameter(safePluginMangerCall, "$this$safePluginMangerCall");
                safePluginMangerCall.requestAndPlayAd$Audiomob_android_sdk_release(AudiomobPlugin.this.context, adUnitId, configuration, moment);
            }
        }, m.f77947a);
    }

    public final void playBackgroundAd(@NotNull final String adUnitId, @Nullable final Moment moment) {
        Intrinsics.checkNotNullParameter(adUnitId, "adUnitId");
        safePluginMangerCall(new oc.l() { // from class: com.audiomob.sdk.AudiomobPlugin.playBackgroundAd.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // oc.l
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((AudiomobPluginManager) obj);
                return m.f77947a;
            }

            public final void invoke(@NotNull AudiomobPluginManager safePluginMangerCall) {
                Intrinsics.checkNotNullParameter(safePluginMangerCall, "$this$safePluginMangerCall");
                safePluginMangerCall.requestAndPlayAd$Audiomob_android_sdk_release(AudiomobPlugin.this.context, adUnitId, null, moment);
            }
        }, m.f77947a);
    }

    public final void release() {
        safePluginMangerCall(new oc.l() { // from class: com.audiomob.sdk.AudiomobPlugin.release.1
            @Override // oc.l
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((AudiomobPluginManager) obj);
                return m.f77947a;
            }

            public final void invoke(@NotNull AudiomobPluginManager safePluginMangerCall) {
                Intrinsics.checkNotNullParameter(safePluginMangerCall, "$this$safePluginMangerCall");
                safePluginMangerCall.release();
            }
        }, m.f77947a);
        CoroutineScopeKt.cancel$default(this.scope, null, 1, null);
        this.pluginManager = null;
        this._isInitialized = false;
        instance = null;
    }

    public final void removeAllCustomAttributes() {
        safePluginMangerCall(new oc.l() { // from class: com.audiomob.sdk.AudiomobPlugin.removeAllCustomAttributes.1
            @Override // oc.l
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((AudiomobPluginManager) obj);
                return m.f77947a;
            }

            public final void invoke(@NotNull AudiomobPluginManager safePluginMangerCall) {
                Intrinsics.checkNotNullParameter(safePluginMangerCall, "$this$safePluginMangerCall");
                safePluginMangerCall.getDeveloperUtility$Audiomob_android_sdk_release().removeAllCustomAttributes();
            }
        }, m.f77947a);
    }

    public final void removeCallbacks(@NotNull final IAudiomobCallback observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        safePluginMangerCall(new oc.l() { // from class: com.audiomob.sdk.AudiomobPlugin.removeCallbacks.1
            {
                super(1);
            }

            @Override // oc.l
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((AudiomobPluginManager) obj);
                return m.f77947a;
            }

            public final void invoke(@NotNull AudiomobPluginManager safePluginMangerCall) {
                Intrinsics.checkNotNullParameter(safePluginMangerCall, "$this$safePluginMangerCall");
                safePluginMangerCall.removeCallbacks(observer);
            }
        }, m.f77947a);
    }

    public final void removeCustomAttribute(@NotNull final String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        safePluginMangerCall(new oc.l() { // from class: com.audiomob.sdk.AudiomobPlugin.removeCustomAttribute.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // oc.l
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((AudiomobPluginManager) obj);
                return m.f77947a;
            }

            public final void invoke(@NotNull AudiomobPluginManager safePluginMangerCall) {
                Intrinsics.checkNotNullParameter(safePluginMangerCall, "$this$safePluginMangerCall");
                safePluginMangerCall.getDeveloperUtility$Audiomob_android_sdk_release().removeCustomAttribute(key);
            }
        }, m.f77947a);
    }

    public final void resumeLifeCycle() {
        safePluginMangerCall(new oc.l() { // from class: com.audiomob.sdk.AudiomobPlugin.resumeLifeCycle.1
            @Override // oc.l
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((AudiomobPluginManager) obj);
                return m.f77947a;
            }

            public final void invoke(@NotNull AudiomobPluginManager safePluginMangerCall) {
                Intrinsics.checkNotNullParameter(safePluginMangerCall, "$this$safePluginMangerCall");
                safePluginMangerCall.resumeLifeCycle$Audiomob_android_sdk_release();
            }
        }, m.f77947a);
    }

    public final void resumePausedAd() {
        safePluginMangerCall(new oc.l() { // from class: com.audiomob.sdk.AudiomobPlugin.resumePausedAd.1
            @Override // oc.l
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((AudiomobPluginManager) obj);
                return m.f77947a;
            }

            public final void invoke(@NotNull AudiomobPluginManager safePluginMangerCall) {
                Intrinsics.checkNotNullParameter(safePluginMangerCall, "$this$safePluginMangerCall");
                safePluginMangerCall.resumePausedAd$Audiomob_android_sdk_release();
            }
        }, m.f77947a);
    }

    public final void setCallbacks(@NotNull IAudiomobCallback observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        if (!isInitialized()) {
            this.pendingCallback = observer;
            return;
        }
        AudiomobPluginManager audiomobPluginManager = this.pluginManager;
        if (audiomobPluginManager != null) {
            audiomobPluginManager.setCallbacks(observer);
        }
    }

    public final void setCustomUser(@Nullable final String str, @Nullable final String str2) {
        safePluginMangerCall(new oc.l() { // from class: com.audiomob.sdk.AudiomobPlugin.setCustomUser.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // oc.l
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((AudiomobPluginManager) obj);
                return m.f77947a;
            }

            public final void invoke(@NotNull AudiomobPluginManager safePluginMangerCall) {
                Intrinsics.checkNotNullParameter(safePluginMangerCall, "$this$safePluginMangerCall");
                safePluginMangerCall.getDeveloperUtility$Audiomob_android_sdk_release().setCustomUser(str, str2);
            }
        }, m.f77947a);
    }

    public final void setDoNotSendAnyDeviceIdsForNonConsentedUsers(final boolean z10) {
        safePluginMangerCall(new oc.l() { // from class: com.audiomob.sdk.AudiomobPlugin$doNotSendAnyDeviceIdsForNonConsentedUsers$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // oc.l
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((AudiomobPluginManager) obj);
                return m.f77947a;
            }

            public final void invoke(@NotNull AudiomobPluginManager safePluginMangerCall) {
                Intrinsics.checkNotNullParameter(safePluginMangerCall, "$this$safePluginMangerCall");
                safePluginMangerCall.setDoNotSendAnyDeviceIdsForNonConsentedUsers$Audiomob_android_sdk_release(z10);
            }
        }, m.f77947a);
    }

    public final void setForceTestAds(final boolean z10) {
        safePluginMangerCall(new oc.l() { // from class: com.audiomob.sdk.AudiomobPlugin$forceTestAds$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // oc.l
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((AudiomobPluginManager) obj);
                return m.f77947a;
            }

            public final void invoke(@NotNull AudiomobPluginManager safePluginMangerCall) {
                Intrinsics.checkNotNullParameter(safePluginMangerCall, "$this$safePluginMangerCall");
                safePluginMangerCall.setForceTestAds$Audiomob_android_sdk_release(z10);
            }
        }, m.f77947a);
    }

    public final void setOnlySendContextualSignals(final boolean z10) {
        safePluginMangerCall(new oc.l() { // from class: com.audiomob.sdk.AudiomobPlugin$onlySendContextualSignals$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // oc.l
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((AudiomobPluginManager) obj);
                return m.f77947a;
            }

            public final void invoke(@NotNull AudiomobPluginManager safePluginMangerCall) {
                Intrinsics.checkNotNullParameter(safePluginMangerCall, "$this$safePluginMangerCall");
                safePluginMangerCall.setOnlySendContextualSignals$Audiomob_android_sdk_release(z10);
            }
        }, m.f77947a);
    }

    public final void setSendAdvertisingId(final boolean z10) {
        safePluginMangerCall(new oc.l() { // from class: com.audiomob.sdk.AudiomobPlugin$sendAdvertisingId$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // oc.l
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((AudiomobPluginManager) obj);
                return m.f77947a;
            }

            public final void invoke(@NotNull AudiomobPluginManager safePluginMangerCall) {
                Intrinsics.checkNotNullParameter(safePluginMangerCall, "$this$safePluginMangerCall");
                safePluginMangerCall.setSendAdvertisingId$Audiomob_android_sdk_release(z10);
            }
        }, m.f77947a);
    }

    public final void setSendAndroidIdAsAFallback(final boolean z10) {
        safePluginMangerCall(new oc.l() { // from class: com.audiomob.sdk.AudiomobPlugin$sendAndroidIdAsAFallback$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // oc.l
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((AudiomobPluginManager) obj);
                return m.f77947a;
            }

            public final void invoke(@NotNull AudiomobPluginManager safePluginMangerCall) {
                Intrinsics.checkNotNullParameter(safePluginMangerCall, "$this$safePluginMangerCall");
                safePluginMangerCall.setSendAndroidIdAsAFallback$Audiomob_android_sdk_release(z10);
            }
        }, m.f77947a);
    }

    public final void setSendConsentStrings(final boolean z10) {
        safePluginMangerCall(new oc.l() { // from class: com.audiomob.sdk.AudiomobPlugin$sendConsentStrings$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // oc.l
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((AudiomobPluginManager) obj);
                return m.f77947a;
            }

            public final void invoke(@NotNull AudiomobPluginManager safePluginMangerCall) {
                Intrinsics.checkNotNullParameter(safePluginMangerCall, "$this$safePluginMangerCall");
                safePluginMangerCall.setSendConsentStrings$Audiomob_android_sdk_release(z10);
            }
        }, m.f77947a);
    }

    public final void setSendGeoLocation(final boolean z10) {
        safePluginMangerCall(new oc.l() { // from class: com.audiomob.sdk.AudiomobPlugin$sendGeoLocation$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // oc.l
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((AudiomobPluginManager) obj);
                return m.f77947a;
            }

            public final void invoke(@NotNull AudiomobPluginManager safePluginMangerCall) {
                Intrinsics.checkNotNullParameter(safePluginMangerCall, "$this$safePluginMangerCall");
                safePluginMangerCall.setSendGeoLocation$Audiomob_android_sdk_release(z10);
            }
        }, m.f77947a);
    }

    public final void skipAd() {
        safePluginMangerCall(new oc.l() { // from class: com.audiomob.sdk.AudiomobPlugin.skipAd.1
            @Override // oc.l
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((AudiomobPluginManager) obj);
                return m.f77947a;
            }

            public final void invoke(@NotNull AudiomobPluginManager safePluginMangerCall) {
                Intrinsics.checkNotNullParameter(safePluginMangerCall, "$this$safePluginMangerCall");
                safePluginMangerCall.skipAd$Audiomob_android_sdk_release();
            }
        }, m.f77947a);
    }

    public final void stopAd() {
        safePluginMangerCall(new oc.l() { // from class: com.audiomob.sdk.AudiomobPlugin.stopAd.1
            @Override // oc.l
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((AudiomobPluginManager) obj);
                return m.f77947a;
            }

            public final void invoke(@NotNull AudiomobPluginManager safePluginMangerCall) {
                Intrinsics.checkNotNullParameter(safePluginMangerCall, "$this$safePluginMangerCall");
                safePluginMangerCall.stopAd$Audiomob_android_sdk_release();
            }
        }, m.f77947a);
    }

    public /* synthetic */ AudiomobPlugin(l lVar) {
        this();
    }

    public final void addCustomAttribute(@NotNull final String key, final float f10) {
        Intrinsics.checkNotNullParameter(key, "key");
        safePluginMangerCall(new oc.l() { // from class: com.audiomob.sdk.AudiomobPlugin.addCustomAttribute.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // oc.l
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((AudiomobPluginManager) obj);
                return m.f77947a;
            }

            public final void invoke(@NotNull AudiomobPluginManager safePluginMangerCall) {
                Intrinsics.checkNotNullParameter(safePluginMangerCall, "$this$safePluginMangerCall");
                safePluginMangerCall.getDeveloperUtility$Audiomob_android_sdk_release().addCustomAttribute(key, String.valueOf(f10));
            }
        }, m.f77947a);
    }

    private AudiomobPlugin(AudiomobPluginManager audiomobPluginManager, IAMDebug iAMDebug, Context context) {
        this.pluginManager = audiomobPluginManager;
        this.amDebug = iAMDebug;
        this.context = context;
        this.scope = CoroutineScopeKt.CoroutineScope(Dispatchers.getMain().plus(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null)));
    }

    public final void addCustomAttribute(@NotNull final String key, final boolean z10) {
        Intrinsics.checkNotNullParameter(key, "key");
        safePluginMangerCall(new oc.l() { // from class: com.audiomob.sdk.AudiomobPlugin.addCustomAttribute.3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // oc.l
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((AudiomobPluginManager) obj);
                return m.f77947a;
            }

            public final void invoke(@NotNull AudiomobPluginManager safePluginMangerCall) {
                Intrinsics.checkNotNullParameter(safePluginMangerCall, "$this$safePluginMangerCall");
                safePluginMangerCall.getDeveloperUtility$Audiomob_android_sdk_release().addCustomAttribute(key, String.valueOf(z10));
            }
        }, m.f77947a);
    }

    private AudiomobPlugin() {
        this(null, new AMDebug(), new Application());
    }
}
