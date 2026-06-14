package com.audiomob.sdk.data.responses;

import com.google.gson.annotations.SerializedName;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class AudioTrackingEvents {

    @SerializedName("attempt_start")
    @NotNull
    private final List<String> attemptStart;

    @SerializedName("cancel")
    @NotNull
    private final List<String> cancel;

    @SerializedName(CampaignEx.JSON_NATIVE_VIDEO_COMPLETE)
    @NotNull
    private final List<String> complete;

    @SerializedName(CampaignEx.JSON_NATIVE_VIDEO_FIRST_QUARTILE)
    @NotNull
    private final List<String> firstQuartile;

    @SerializedName("impression")
    @NotNull
    private final List<String> impression;

    @SerializedName(CampaignEx.JSON_NATIVE_VIDEO_MIDPOINT)
    @NotNull
    private final List<String> midpoint;

    @SerializedName(CampaignEx.JSON_NATIVE_VIDEO_MUTE)
    @NotNull
    private final List<String> mute;

    @SerializedName(CampaignEx.JSON_NATIVE_VIDEO_PAUSE)
    @NotNull
    private final List<String> pause;

    @SerializedName(CampaignEx.JSON_NATIVE_VIDEO_RESUME)
    @NotNull
    private final List<String> resume;

    @SerializedName("skip")
    @NotNull
    private final List<String> skip;

    @SerializedName("start")
    @NotNull
    private final List<String> start;

    @SerializedName("stop")
    @NotNull
    private final List<String> stop;

    @SerializedName(CampaignEx.JSON_NATIVE_VIDEO_THIRD_QUARTILE)
    @NotNull
    private final List<String> thirdQuartile;

    @SerializedName(CampaignEx.JSON_NATIVE_VIDEO_UNMUTE)
    @NotNull
    private final List<String> unmute;

    public AudioTrackingEvents(@NotNull List<String> attemptStart, @NotNull List<String> impression, @NotNull List<String> start, @NotNull List<String> firstQuartile, @NotNull List<String> midpoint, @NotNull List<String> thirdQuartile, @NotNull List<String> complete, @NotNull List<String> pause, @NotNull List<String> resume, @NotNull List<String> cancel, @NotNull List<String> skip, @NotNull List<String> stop, @NotNull List<String> mute, @NotNull List<String> unmute) {
        Intrinsics.checkNotNullParameter(attemptStart, "attemptStart");
        Intrinsics.checkNotNullParameter(impression, "impression");
        Intrinsics.checkNotNullParameter(start, "start");
        Intrinsics.checkNotNullParameter(firstQuartile, "firstQuartile");
        Intrinsics.checkNotNullParameter(midpoint, "midpoint");
        Intrinsics.checkNotNullParameter(thirdQuartile, "thirdQuartile");
        Intrinsics.checkNotNullParameter(complete, "complete");
        Intrinsics.checkNotNullParameter(pause, "pause");
        Intrinsics.checkNotNullParameter(resume, "resume");
        Intrinsics.checkNotNullParameter(cancel, "cancel");
        Intrinsics.checkNotNullParameter(skip, "skip");
        Intrinsics.checkNotNullParameter(stop, "stop");
        Intrinsics.checkNotNullParameter(mute, "mute");
        Intrinsics.checkNotNullParameter(unmute, "unmute");
        this.attemptStart = attemptStart;
        this.impression = impression;
        this.start = start;
        this.firstQuartile = firstQuartile;
        this.midpoint = midpoint;
        this.thirdQuartile = thirdQuartile;
        this.complete = complete;
        this.pause = pause;
        this.resume = resume;
        this.cancel = cancel;
        this.skip = skip;
        this.stop = stop;
        this.mute = mute;
        this.unmute = unmute;
    }

    @NotNull
    public final List<String> component1() {
        return this.attemptStart;
    }

    @NotNull
    public final List<String> component10() {
        return this.cancel;
    }

    @NotNull
    public final List<String> component11() {
        return this.skip;
    }

    @NotNull
    public final List<String> component12() {
        return this.stop;
    }

    @NotNull
    public final List<String> component13() {
        return this.mute;
    }

    @NotNull
    public final List<String> component14() {
        return this.unmute;
    }

    @NotNull
    public final List<String> component2() {
        return this.impression;
    }

    @NotNull
    public final List<String> component3() {
        return this.start;
    }

    @NotNull
    public final List<String> component4() {
        return this.firstQuartile;
    }

    @NotNull
    public final List<String> component5() {
        return this.midpoint;
    }

    @NotNull
    public final List<String> component6() {
        return this.thirdQuartile;
    }

    @NotNull
    public final List<String> component7() {
        return this.complete;
    }

    @NotNull
    public final List<String> component8() {
        return this.pause;
    }

    @NotNull
    public final List<String> component9() {
        return this.resume;
    }

    @NotNull
    public final AudioTrackingEvents copy(@NotNull List<String> attemptStart, @NotNull List<String> impression, @NotNull List<String> start, @NotNull List<String> firstQuartile, @NotNull List<String> midpoint, @NotNull List<String> thirdQuartile, @NotNull List<String> complete, @NotNull List<String> pause, @NotNull List<String> resume, @NotNull List<String> cancel, @NotNull List<String> skip, @NotNull List<String> stop, @NotNull List<String> mute, @NotNull List<String> unmute) {
        Intrinsics.checkNotNullParameter(attemptStart, "attemptStart");
        Intrinsics.checkNotNullParameter(impression, "impression");
        Intrinsics.checkNotNullParameter(start, "start");
        Intrinsics.checkNotNullParameter(firstQuartile, "firstQuartile");
        Intrinsics.checkNotNullParameter(midpoint, "midpoint");
        Intrinsics.checkNotNullParameter(thirdQuartile, "thirdQuartile");
        Intrinsics.checkNotNullParameter(complete, "complete");
        Intrinsics.checkNotNullParameter(pause, "pause");
        Intrinsics.checkNotNullParameter(resume, "resume");
        Intrinsics.checkNotNullParameter(cancel, "cancel");
        Intrinsics.checkNotNullParameter(skip, "skip");
        Intrinsics.checkNotNullParameter(stop, "stop");
        Intrinsics.checkNotNullParameter(mute, "mute");
        Intrinsics.checkNotNullParameter(unmute, "unmute");
        return new AudioTrackingEvents(attemptStart, impression, start, firstQuartile, midpoint, thirdQuartile, complete, pause, resume, cancel, skip, stop, mute, unmute);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AudioTrackingEvents)) {
            return false;
        }
        AudioTrackingEvents audioTrackingEvents = (AudioTrackingEvents) obj;
        return Intrinsics.areEqual(this.attemptStart, audioTrackingEvents.attemptStart) && Intrinsics.areEqual(this.impression, audioTrackingEvents.impression) && Intrinsics.areEqual(this.start, audioTrackingEvents.start) && Intrinsics.areEqual(this.firstQuartile, audioTrackingEvents.firstQuartile) && Intrinsics.areEqual(this.midpoint, audioTrackingEvents.midpoint) && Intrinsics.areEqual(this.thirdQuartile, audioTrackingEvents.thirdQuartile) && Intrinsics.areEqual(this.complete, audioTrackingEvents.complete) && Intrinsics.areEqual(this.pause, audioTrackingEvents.pause) && Intrinsics.areEqual(this.resume, audioTrackingEvents.resume) && Intrinsics.areEqual(this.cancel, audioTrackingEvents.cancel) && Intrinsics.areEqual(this.skip, audioTrackingEvents.skip) && Intrinsics.areEqual(this.stop, audioTrackingEvents.stop) && Intrinsics.areEqual(this.mute, audioTrackingEvents.mute) && Intrinsics.areEqual(this.unmute, audioTrackingEvents.unmute);
    }

    @NotNull
    public final List<String> getAttemptStart() {
        return this.attemptStart;
    }

    @NotNull
    public final List<String> getCancel() {
        return this.cancel;
    }

    @NotNull
    public final List<String> getComplete() {
        return this.complete;
    }

    @NotNull
    public final List<String> getFirstQuartile() {
        return this.firstQuartile;
    }

    @NotNull
    public final List<String> getImpression() {
        return this.impression;
    }

    @NotNull
    public final List<String> getMidpoint() {
        return this.midpoint;
    }

    @NotNull
    public final List<String> getMute() {
        return this.mute;
    }

    @NotNull
    public final List<String> getPause() {
        return this.pause;
    }

    @NotNull
    public final List<String> getResume() {
        return this.resume;
    }

    @NotNull
    public final List<String> getSkip() {
        return this.skip;
    }

    @NotNull
    public final List<String> getStart() {
        return this.start;
    }

    @NotNull
    public final List<String> getStop() {
        return this.stop;
    }

    @NotNull
    public final List<String> getThirdQuartile() {
        return this.thirdQuartile;
    }

    @NotNull
    public final List<String> getUnmute() {
        return this.unmute;
    }

    public int hashCode() {
        return (((((((((((((((((((((((((this.attemptStart.hashCode() * 31) + this.impression.hashCode()) * 31) + this.start.hashCode()) * 31) + this.firstQuartile.hashCode()) * 31) + this.midpoint.hashCode()) * 31) + this.thirdQuartile.hashCode()) * 31) + this.complete.hashCode()) * 31) + this.pause.hashCode()) * 31) + this.resume.hashCode()) * 31) + this.cancel.hashCode()) * 31) + this.skip.hashCode()) * 31) + this.stop.hashCode()) * 31) + this.mute.hashCode()) * 31) + this.unmute.hashCode();
    }

    @NotNull
    public String toString() {
        return "AudioTrackingEvents(attemptStart=" + this.attemptStart + ", impression=" + this.impression + ", start=" + this.start + ", firstQuartile=" + this.firstQuartile + ", midpoint=" + this.midpoint + ", thirdQuartile=" + this.thirdQuartile + ", complete=" + this.complete + ", pause=" + this.pause + ", resume=" + this.resume + ", cancel=" + this.cancel + ", skip=" + this.skip + ", stop=" + this.stop + ", mute=" + this.mute + ", unmute=" + this.unmute + ')';
    }
}
