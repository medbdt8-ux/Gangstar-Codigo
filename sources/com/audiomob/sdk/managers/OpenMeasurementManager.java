package com.audiomob.sdk.managers;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import com.audiomob.sdk.data.enums.TrackingEvent;
import com.audiomob.sdk.data.models.InternalAudioAd;
import com.audiomob.sdk.data.responses.OMVerification;
import com.audiomob.sdk.interfaces.utility.IAMDebug;
import com.audiomob.sdk.managers.exceptions.AudiomobOpenMeasurementException;
import com.audiomob.sdk.repositories.SessionRepository;
import com.audiomob.sdk.services.exceptionhandler.ErrorHandler;
import com.audiomob.sdk.services.exceptionhandler.UnknownError;
import com.audiomob.sdk.services.openmeasurement.OpenMeasurementService;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.b0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class OpenMeasurementManager {

    @Nullable
    private InternalAudioAd audioAd;

    @NotNull
    private final String audiomobExceptions;

    @NotNull
    private final oc.b bannerDisplayedListener;

    @NotNull
    private Context context;

    @NotNull
    private final ErrorHandler errorHandler;

    @NotNull
    private oc.l initiateEventRecording;
    private boolean isOMMeasuring;
    private boolean isOMStarted;

    @NotNull
    private IAMDebug logger;

    @NotNull
    private final Handler mainHandler;

    @NotNull
    private final OpenMeasurementService openMeasurementService;

    @NotNull
    private final List<TrackingEvent> pendingEvents;

    @NotNull
    private final String sdkVersion;

    @NotNull
    private final SessionRepository sessionRepository;

    @NotNull
    private final TrackingEventManager trackingEventManager;

    @NotNull
    private final UiManager uiManager;

    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[TrackingEvent.values().length];
            try {
                iArr[TrackingEvent.Impression.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TrackingEvent.Start.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[TrackingEvent.FirstQuartile.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[TrackingEvent.Midpoint.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[TrackingEvent.ThirdQuartile.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[TrackingEvent.Complete.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[TrackingEvent.Pause.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[TrackingEvent.Resume.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[TrackingEvent.Skip.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[TrackingEvent.Clickthrough.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public OpenMeasurementManager(@NotNull Context context, @NotNull IAMDebug logger, @NotNull TrackingEventManager trackingEventManager, @NotNull OpenMeasurementService openMeasurementService, @NotNull SessionRepository sessionRepository, @NotNull UiManager uiManager, @NotNull ErrorHandler errorHandler, @NotNull String sdkVersion) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(logger, "logger");
        Intrinsics.checkNotNullParameter(trackingEventManager, "trackingEventManager");
        Intrinsics.checkNotNullParameter(openMeasurementService, "openMeasurementService");
        Intrinsics.checkNotNullParameter(sessionRepository, "sessionRepository");
        Intrinsics.checkNotNullParameter(uiManager, "uiManager");
        Intrinsics.checkNotNullParameter(errorHandler, "errorHandler");
        Intrinsics.checkNotNullParameter(sdkVersion, "sdkVersion");
        this.context = context;
        this.logger = logger;
        this.trackingEventManager = trackingEventManager;
        this.openMeasurementService = openMeasurementService;
        this.sessionRepository = sessionRepository;
        this.uiManager = uiManager;
        this.errorHandler = errorHandler;
        this.sdkVersion = sdkVersion;
        this.audiomobExceptions = "Audiomob Exception Manager:";
        this.pendingEvents = new ArrayList();
        this.mainHandler = new Handler(Looper.getMainLooper());
        this.initiateEventRecording = new oc.l() { // from class: com.audiomob.sdk.managers.OpenMeasurementManager$initiateEventRecording$1
            {
                super(1);
            }

            @Override // oc.l
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((TrackingEvent) obj);
                return kotlin.m.f77947a;
            }

            public final void invoke(@NotNull TrackingEvent event) {
                Intrinsics.checkNotNullParameter(event, "event");
                this.this$0.recordEvents$Audiomob_android_sdk_release(event);
            }
        };
        oc.b bVar = new oc.b() { // from class: com.audiomob.sdk.managers.OpenMeasurementManager$bannerDisplayedListener$1
            {
                super(10);
            }

            @Override // oc.b
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9, Object obj10) {
                invoke(((Boolean) obj).booleanValue(), (View) obj2, (InternalAudioAd) obj3, (View) obj4, (View) obj5, (View) obj6, (View) obj7, (View) obj8, (View) obj9, (View) obj10);
                return kotlin.m.f77947a;
            }

            public final void invoke(boolean z10, @Nullable View view, @Nullable InternalAudioAd internalAudioAd, @Nullable View view2, @Nullable View view3, @Nullable View view4, @Nullable View view5, @Nullable View view6, @Nullable View view7, @Nullable View view8) {
                if (internalAudioAd == null || internalAudioAd.getVerification().getNodes().isEmpty()) {
                    return;
                }
                this.this$0.startMeasurement(internalAudioAd, view, view2, view3, view4, view5, view6, z10, view7, view8);
            }
        };
        this.bannerDisplayedListener = bVar;
        trackingEventManager.getOnTrackingEventFired().add(this.initiateEventRecording);
        uiManager.getOnBannerDisplayed().add(bVar);
        initializeOM();
    }

    private final void initializeOM() {
        runOnMainThread(new oc.a() { // from class: com.audiomob.sdk.managers.OpenMeasurementManager.initializeOM.1
            {
                super(0);
            }

            @Override // oc.a
            public /* bridge */ /* synthetic */ Object invoke() {
                m4600invoke();
                return kotlin.m.f77947a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m4600invoke() {
                try {
                    OpenMeasurementManager openMeasurementManager = OpenMeasurementManager.this;
                    openMeasurementManager.isOMStarted = openMeasurementManager.openMeasurementService.start(OpenMeasurementManager.this.sdkVersion);
                    if (OpenMeasurementManager.this.isOMStarted) {
                        return;
                    }
                    OpenMeasurementManager.this.logger.log("Failed to start Audiomob Open Measurement due to an error.");
                    throw new AudiomobOpenMeasurementException("Failed to start Audiomob Open Measurement due to an error.");
                } catch (Exception e10) {
                    OpenMeasurementManager.this.logger.log(OpenMeasurementManager.this.audiomobExceptions + ' ' + e10.getMessage());
                    ErrorHandler.DefaultImpls.recordError$default(OpenMeasurementManager.this.errorHandler, new UnknownError(0, "Failed to initialize OM " + e10.getMessage(), 1, null), null, null, 6, null);
                }
            }
        });
    }

    private final boolean isOMEvent(TrackingEvent trackingEvent) {
        switch (WhenMappings.$EnumSwitchMapping$0[trackingEvent.ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
                return true;
            default:
                return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void processPendingEvents() {
        if (this.pendingEvents.isEmpty()) {
            return;
        }
        List<TrackingEvent> list = b0.toList(this.pendingEvents);
        this.pendingEvents.clear();
        for (TrackingEvent trackingEvent : list) {
            try {
                if (!this.openMeasurementService.recordEvent(trackingEvent.getIntValue())) {
                    this.logger.log("Failed to record queued event: " + trackingEvent);
                }
            } catch (Exception e10) {
                ErrorHandler errorHandler = this.errorHandler;
                UnknownError unknownError = new UnknownError(0, "Failed to stop OM measuring " + e10.getMessage(), 1, null);
                InternalAudioAd internalAudioAd = this.audioAd;
                ErrorHandler.DefaultImpls.recordError$default(errorHandler, unknownError, internalAudioAd != null ? internalAudioAd.getId() : null, null, 4, null);
                this.logger.log(this.audiomobExceptions + ' ' + e10.getMessage());
            }
        }
    }

    private final void runOnMainThread(final oc.a aVar) {
        if (Intrinsics.areEqual(Looper.myLooper(), Looper.getMainLooper())) {
            aVar.invoke();
        } else {
            this.mainHandler.post(new Runnable() { // from class: com.audiomob.sdk.managers.e
                @Override // java.lang.Runnable
                public final void run() {
                    OpenMeasurementManager.runOnMainThread$lambda$0(aVar);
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
    public final void startMeasurement(final InternalAudioAd internalAudioAd, final View view, final View view2, final View view3, final View view4, final View view5, final View view6, final boolean z10, final View view7, final View view8) {
        runOnMainThread(new oc.a() { // from class: com.audiomob.sdk.managers.OpenMeasurementManager.startMeasurement.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // oc.a
            public /* bridge */ /* synthetic */ Object invoke() {
                m4602invoke();
                return kotlin.m.f77947a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m4602invoke() {
                long duration = internalAudioAd.getCreative().getDuration();
                this.audioAd = internalAudioAd;
                if (this.isOMMeasuring) {
                    this.logger.log("Can't start OM measurement, measurement already in progress.");
                    return;
                }
                if (this.isOMStarted) {
                    try {
                        for (OMVerification oMVerification : internalAudioAd.getVerification().getNodes()) {
                            this.openMeasurementService.registerVerificationNode(oMVerification.getVendor(), oMVerification.getResource(), oMVerification.getParameters());
                        }
                        OpenMeasurementManager openMeasurementManager = this;
                        openMeasurementManager.isOMMeasuring = openMeasurementManager.openMeasurementService.startMeasurement(duration, internalAudioAd.getFeatures().getSkip().getDelay(), internalAudioAd.isSkippable(), view, this.sessionRepository.getOmImpressionDelay(), view2, view3, view4, view5, view6, z10, view7, view8);
                        if (!this.isOMMeasuring) {
                            throw new AudiomobOpenMeasurementException("Failed to start Audiomob Open Measurement measuring due to an error.");
                        }
                        this.processPendingEvents();
                    } catch (Exception e10) {
                        this.logger.log(this.audiomobExceptions + ' ' + e10.getMessage());
                        ErrorHandler.DefaultImpls.recordError$default(this.errorHandler, new UnknownError(0, "Failed to start OM measuring " + e10.getMessage(), 1, null), internalAudioAd.getId(), null, 4, null);
                    }
                }
            }
        });
    }

    public final void recordEvents$Audiomob_android_sdk_release(@NotNull final TrackingEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (this.isOMStarted && isOMEvent(event)) {
            if (this.isOMMeasuring) {
                runOnMainThread(new oc.a() { // from class: com.audiomob.sdk.managers.OpenMeasurementManager$recordEvents$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // oc.a
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m4601invoke();
                        return kotlin.m.f77947a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m4601invoke() {
                        try {
                            if (this.this$0.openMeasurementService.recordEvent(event.getIntValue())) {
                                return;
                            }
                            throw new AudiomobOpenMeasurementException("Failed to record Audiomob Open Measurement event " + event + " due to an error.");
                        } catch (Exception e10) {
                            ErrorHandler errorHandler = this.this$0.errorHandler;
                            UnknownError unknownError = new UnknownError(0, "Failed to record OM measuring " + e10.getMessage(), 1, null);
                            InternalAudioAd internalAudioAd = this.this$0.audioAd;
                            ErrorHandler.DefaultImpls.recordError$default(errorHandler, unknownError, internalAudioAd != null ? internalAudioAd.getId() : null, null, 4, null);
                            this.this$0.logger.log(this.this$0.audiomobExceptions + ' ' + e10.getMessage());
                        }
                    }
                });
            } else {
                this.pendingEvents.add(event);
            }
        }
    }

    public final void stopMeasurement$Audiomob_android_sdk_release() {
        if (this.isOMStarted && this.isOMMeasuring) {
            runOnMainThread(new oc.a() { // from class: com.audiomob.sdk.managers.OpenMeasurementManager$stopMeasurement$1
                {
                    super(0);
                }

                @Override // oc.a
                public /* bridge */ /* synthetic */ Object invoke() {
                    m4603invoke();
                    return kotlin.m.f77947a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m4603invoke() {
                    try {
                        try {
                            this.this$0.isOMMeasuring = !r3.openMeasurementService.stopMeasurement();
                            if (this.this$0.isOMMeasuring) {
                                throw new AudiomobOpenMeasurementException("Failed to stop Audiomob Open Measurement measuring due to an error.");
                            }
                        } catch (Exception e10) {
                            this.this$0.logger.log(this.this$0.audiomobExceptions + ' ' + e10.getMessage());
                            ErrorHandler errorHandler = this.this$0.errorHandler;
                            UnknownError unknownError = new UnknownError(0, "Failed to stop Audiomob Open Measurement measuring  " + e10.getMessage(), 1, null);
                            InternalAudioAd internalAudioAd = this.this$0.audioAd;
                            ErrorHandler.DefaultImpls.recordError$default(errorHandler, unknownError, internalAudioAd != null ? internalAudioAd.getId() : null, null, 4, null);
                        }
                    } finally {
                        this.this$0.audioAd = null;
                    }
                }
            });
        } else {
            this.audioAd = null;
        }
    }

    public final void unsubscribeCallbacks() {
        this.trackingEventManager.getOnTrackingEventFired().remove(this.initiateEventRecording);
        this.uiManager.getOnBannerDisplayed().remove(this.bannerDisplayedListener);
    }

    public /* synthetic */ OpenMeasurementManager(Context context, IAMDebug iAMDebug, TrackingEventManager trackingEventManager, OpenMeasurementService openMeasurementService, SessionRepository sessionRepository, UiManager uiManager, ErrorHandler errorHandler, String str, int i10, kotlin.jvm.internal.l lVar) {
        this(context, iAMDebug, trackingEventManager, (i10 & 8) != 0 ? new OpenMeasurementService(context, iAMDebug) : openMeasurementService, sessionRepository, uiManager, errorHandler, str);
    }
}
