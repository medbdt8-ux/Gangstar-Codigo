package com.audiomob.sdk.services.openmeasurement.util;

import android.os.Handler;
import android.os.Looper;
import com.audiomob.sdk.data.enums.TrackingEvent;
import com.audiomob.sdk.interfaces.utility.IAMDebug;
import com.audiomob.sdk.services.openmeasurement.util.MeasurementSession;
import com.iab.omid.library.audiomob.adsession.AdEvents;
import com.iab.omid.library.audiomob.adsession.AdSession;
import com.iab.omid.library.audiomob.adsession.media.InteractionType;
import com.iab.omid.library.audiomob.adsession.media.MediaEvents;
import com.iab.omid.library.audiomob.adsession.media.VastProperties;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class MeasurementSession {
    private final long adDuration;

    @NotNull
    private final AdEvents adEvents;

    @NotNull
    private final AdSession adSession;

    @NotNull
    private final IAMDebug amDebug;
    private final long delayInMills;

    @NotNull
    private final MediaEvents mediaEvents;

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

    public MeasurementSession(@NotNull AdSession adSession, long j10, long j11, @NotNull IAMDebug amDebug) {
        Intrinsics.checkNotNullParameter(adSession, "adSession");
        Intrinsics.checkNotNullParameter(amDebug, "amDebug");
        this.adSession = adSession;
        this.adDuration = j10;
        this.delayInMills = j11;
        this.amDebug = amDebug;
        MediaEvents mediaEventsCreateMediaEvents = MediaEvents.createMediaEvents(adSession);
        Intrinsics.checkNotNullExpressionValue(mediaEventsCreateMediaEvents, "createMediaEvents(...)");
        this.mediaEvents = mediaEventsCreateMediaEvents;
        AdEvents adEventsCreateAdEvents = AdEvents.createAdEvents(adSession);
        Intrinsics.checkNotNullExpressionValue(adEventsCreateAdEvents, "createAdEvents(...)");
        this.adEvents = adEventsCreateAdEvents;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void recordEvent$lambda$0(MeasurementSession this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        try {
            this$0.adEvents.impressionOccurred();
        } catch (Exception e10) {
            this$0.amDebug.log("Open Measurement failed to record event (impression): " + e10.getMessage());
        }
    }

    public final void adEventsLoaded(@NotNull VastProperties vastProps) {
        Intrinsics.checkNotNullParameter(vastProps, "vastProps");
        this.adEvents.loaded(vastProps);
    }

    public final void finishAdSession() {
        this.adSession.finish();
    }

    public final void recordEvent(@NotNull TrackingEvent trackingEvent) throws Exception {
        Intrinsics.checkNotNullParameter(trackingEvent, "trackingEvent");
        switch (WhenMappings.$EnumSwitchMapping$0[trackingEvent.ordinal()]) {
            case 1:
                new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: p.b
                    @Override // java.lang.Runnable
                    public final void run() {
                        MeasurementSession.recordEvent$lambda$0(this.f81515a);
                    }
                }, this.delayInMills);
                return;
            case 2:
                long j10 = this.adDuration;
                if (j10 > 0) {
                    this.mediaEvents.start(j10, 1.0f);
                    return;
                }
                throw new Exception("Invalid ad duration: " + this.adDuration);
            case 3:
                this.mediaEvents.firstQuartile();
                return;
            case 4:
                this.mediaEvents.midpoint();
                return;
            case 5:
                this.mediaEvents.thirdQuartile();
                return;
            case 6:
                this.mediaEvents.complete();
                return;
            case 7:
                this.mediaEvents.pause();
                return;
            case 8:
                this.mediaEvents.resume();
                return;
            case 9:
                this.mediaEvents.skipped();
                return;
            case 10:
                this.mediaEvents.adUserInteraction(InteractionType.CLICK);
                return;
            default:
                throw new Exception("Invalid tracking event: " + trackingEvent);
        }
    }

    public final void startAdSession() {
        this.adSession.start();
    }
}
