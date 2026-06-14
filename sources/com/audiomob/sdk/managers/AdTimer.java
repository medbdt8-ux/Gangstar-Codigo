package com.audiomob.sdk.managers;

import android.os.Handler;
import android.os.Looper;
import com.audiomob.sdk.data.enums.TrackingEvent;
import com.audiomob.sdk.data.models.InternalAudioAd;
import com.audiomob.sdk.data.responses.TimeValue;
import com.audiomob.sdk.interfaces.utility.IAMDebug;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class AdTimer implements Runnable {

    @NotNull
    private final IAMDebug amDebug;

    @Nullable
    private InternalAudioAd currentAd;
    private long elapsedTimeWhenPaused;

    @NotNull
    private final Set<TrackingEvent> firedQuartiles;

    @NotNull
    private final Handler handler;
    private boolean isPaused;
    private boolean isRunning;
    private int milliSecondsDivisor;
    private boolean muteDelayTriggered;

    @Nullable
    private oc.l onCountdownUpdate;

    @Nullable
    private oc.a onMuteDelayReached;

    @Nullable
    private oc.l onProgressUpdate;

    @Nullable
    private oc.l onQuartileEvent;

    @Nullable
    private oc.a onSkipDelayReached;

    @Nullable
    private oc.a onTimerCompleted;
    private boolean skipDelayTriggered;
    private long startTime;

    public AdTimer(@NotNull IAMDebug amDebug, @NotNull Handler handler) {
        Intrinsics.checkNotNullParameter(amDebug, "amDebug");
        Intrinsics.checkNotNullParameter(handler, "handler");
        this.amDebug = amDebug;
        this.handler = handler;
        this.firedQuartiles = new LinkedHashSet();
        this.milliSecondsDivisor = 60;
    }

    private final void checkAndFireDelayEvents(long j10, InternalAudioAd internalAudioAd) {
        long delay = internalAudioAd.getFeatures().getSkip().getDelay();
        if (!this.skipDelayTriggered && j10 >= delay) {
            this.skipDelayTriggered = true;
            oc.a aVar = this.onSkipDelayReached;
            if (aVar != null) {
                aVar.invoke();
            }
            this.amDebug.log("Skip delay reached: " + delay + TimeValue.UNIT_MILLISECOND);
        }
        long delay2 = internalAudioAd.getFeatures().getMute().getDelay();
        if (this.muteDelayTriggered || j10 < delay2) {
            return;
        }
        this.muteDelayTriggered = true;
        oc.a aVar2 = this.onMuteDelayReached;
        if (aVar2 != null) {
            aVar2.invoke();
        }
        this.amDebug.log("Mute delay reached: " + delay2 + TimeValue.UNIT_MILLISECOND);
    }

    private final void checkAndFireQuartileEvent(long j10, long j11) {
        long j12 = 4;
        int i10 = this.milliSecondsDivisor;
        long j13 = (j11 / j12) / ((long) i10);
        long j14 = (j11 / ((long) 2)) / ((long) i10);
        long j15 = ((((long) 3) * j11) / j12) / ((long) i10);
        long j16 = j10 / ((long) i10);
        if (j13 <= j16 && j16 < j13 + ((long) 6)) {
            Set<TrackingEvent> set = this.firedQuartiles;
            TrackingEvent trackingEvent = TrackingEvent.FirstQuartile;
            if (!set.contains(trackingEvent)) {
                this.firedQuartiles.add(trackingEvent);
                oc.l lVar = this.onQuartileEvent;
                if (lVar != null) {
                    lVar.invoke(trackingEvent);
                }
            }
        } else if (j14 <= j16 && j16 < j14 + ((long) 6)) {
            Set<TrackingEvent> set2 = this.firedQuartiles;
            TrackingEvent trackingEvent2 = TrackingEvent.Midpoint;
            if (!set2.contains(trackingEvent2)) {
                this.firedQuartiles.add(trackingEvent2);
                oc.l lVar2 = this.onQuartileEvent;
                if (lVar2 != null) {
                    lVar2.invoke(trackingEvent2);
                }
            }
        } else if (j15 <= j16 && j16 < j15 + ((long) 6)) {
            Set<TrackingEvent> set3 = this.firedQuartiles;
            TrackingEvent trackingEvent3 = TrackingEvent.ThirdQuartile;
            if (!set3.contains(trackingEvent3)) {
                this.firedQuartiles.add(trackingEvent3);
                oc.l lVar3 = this.onQuartileEvent;
                if (lVar3 != null) {
                    lVar3.invoke(trackingEvent3);
                }
            }
        }
        if (j10 < j11 - ((long) 11) || j10 == 0) {
            return;
        }
        Set<TrackingEvent> set4 = this.firedQuartiles;
        TrackingEvent trackingEvent4 = TrackingEvent.Complete;
        if (set4.contains(trackingEvent4)) {
            return;
        }
        this.firedQuartiles.add(trackingEvent4);
        oc.l lVar4 = this.onQuartileEvent;
        if (lVar4 != null) {
            lVar4.invoke(trackingEvent4);
        }
    }

    private final void completeTimer() {
        try {
            stopTimer();
            oc.a aVar = this.onTimerCompleted;
            if (aVar != null) {
                aVar.invoke();
            }
            this.amDebug.log("AdTimer completed");
        } catch (Exception e10) {
            this.amDebug.log("Error completing AdTimer: " + e10.getMessage());
        }
    }

    private final long getCurrentElapsedTime() {
        return this.isPaused ? this.elapsedTimeWhenPaused : System.currentTimeMillis() - this.startTime;
    }

    public final void cleanup() {
        try {
            stopTimer();
        } catch (Exception e10) {
            this.amDebug.log("Error during AdTimer cleanup: " + e10.getMessage());
        }
    }

    @Nullable
    public final oc.l getOnCountdownUpdate() {
        return this.onCountdownUpdate;
    }

    @Nullable
    public final oc.a getOnMuteDelayReached() {
        return this.onMuteDelayReached;
    }

    @Nullable
    public final oc.l getOnProgressUpdate() {
        return this.onProgressUpdate;
    }

    @Nullable
    public final oc.l getOnQuartileEvent() {
        return this.onQuartileEvent;
    }

    @Nullable
    public final oc.a getOnSkipDelayReached() {
        return this.onSkipDelayReached;
    }

    @Nullable
    public final oc.a getOnTimerCompleted() {
        return this.onTimerCompleted;
    }

    public final void pauseTimer() {
        if (!this.isRunning || this.isPaused) {
            return;
        }
        this.elapsedTimeWhenPaused = getCurrentElapsedTime();
        this.isPaused = true;
        this.handler.removeCallbacks(this);
        this.amDebug.log("AdTimer paused");
    }

    public final void resumeTimer() {
        if (this.isRunning && this.isPaused) {
            this.startTime = System.currentTimeMillis() - this.elapsedTimeWhenPaused;
            this.isPaused = false;
            this.handler.post(this);
            this.amDebug.log("AdTimer resumed");
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        InternalAudioAd internalAudioAd;
        if (!this.isRunning || this.isPaused || (internalAudioAd = this.currentAd) == null) {
            return;
        }
        try {
            long currentElapsedTime = getCurrentElapsedTime();
            long duration = internalAudioAd.getCreative().getDuration();
            if (currentElapsedTime >= duration) {
                completeTimer();
                return;
            }
            long initialValue = internalAudioAd.getFeatures().getCountdown().getInitialValue();
            if (initialValue > 0 && !this.skipDelayTriggered && !this.muteDelayTriggered) {
                long jCoerceAtLeast = kotlin.ranges.m.coerceAtLeast((initialValue - currentElapsedTime) / ((long) 1000), 0L);
                oc.l lVar = this.onCountdownUpdate;
                if (lVar != null) {
                    lVar.invoke(Long.valueOf(jCoerceAtLeast));
                }
            }
            long duration2 = internalAudioAd.getFeatures().getProgressBar().getDuration();
            float fCoerceIn = duration2 > 0 ? kotlin.ranges.m.coerceIn((kotlin.ranges.m.coerceAtLeast(internalAudioAd.getFeatures().getProgressBar().getInitialValue() - currentElapsedTime, 0L) / duration2) * 100.0f, 0.0f, 100.0f) : 0.0f;
            oc.l lVar2 = this.onProgressUpdate;
            if (lVar2 != null) {
                lVar2.invoke(Float.valueOf(fCoerceIn));
            }
            checkAndFireQuartileEvent(currentElapsedTime, duration);
            checkAndFireDelayEvents(currentElapsedTime, internalAudioAd);
            this.handler.postDelayed(this, 16L);
        } catch (Exception e10) {
            this.amDebug.log("Error in AdTimer run: " + e10.getMessage());
        }
    }

    public final void setAd(@NotNull InternalAudioAd ad2) {
        Intrinsics.checkNotNullParameter(ad2, "ad");
        this.currentAd = ad2;
    }

    public final void setOnCountdownUpdate(@Nullable oc.l lVar) {
        this.onCountdownUpdate = lVar;
    }

    public final void setOnMuteDelayReached(@Nullable oc.a aVar) {
        this.onMuteDelayReached = aVar;
    }

    public final void setOnProgressUpdate(@Nullable oc.l lVar) {
        this.onProgressUpdate = lVar;
    }

    public final void setOnQuartileEvent(@Nullable oc.l lVar) {
        this.onQuartileEvent = lVar;
    }

    public final void setOnSkipDelayReached(@Nullable oc.a aVar) {
        this.onSkipDelayReached = aVar;
    }

    public final void setOnTimerCompleted(@Nullable oc.a aVar) {
        this.onTimerCompleted = aVar;
    }

    public final void startTimer() {
        try {
            this.startTime = System.currentTimeMillis();
            this.elapsedTimeWhenPaused = 0L;
            this.isRunning = true;
            this.isPaused = false;
            this.firedQuartiles.clear();
            this.skipDelayTriggered = false;
            this.muteDelayTriggered = false;
            this.handler.post(this);
            IAMDebug iAMDebug = this.amDebug;
            StringBuilder sb2 = new StringBuilder();
            sb2.append("AdTimer started for ad: ");
            InternalAudioAd internalAudioAd = this.currentAd;
            sb2.append(internalAudioAd != null ? internalAudioAd.getId() : null);
            iAMDebug.log(sb2.toString());
        } catch (Exception e10) {
            this.amDebug.log("Error starting AdTimer: " + e10.getMessage());
        }
    }

    public final void stopTimer() {
        try {
            this.isRunning = false;
            this.isPaused = false;
            this.handler.removeCallbacks(this);
            this.currentAd = null;
            this.firedQuartiles.clear();
            this.amDebug.log("AdTimer stopped");
        } catch (Exception e10) {
            this.amDebug.log("Error stopping AdTimer: " + e10.getMessage());
        }
    }

    public /* synthetic */ AdTimer(IAMDebug iAMDebug, Handler handler, int i10, kotlin.jvm.internal.l lVar) {
        this(iAMDebug, (i10 & 2) != 0 ? new Handler(Looper.getMainLooper()) : handler);
    }
}
