package com.audiomob.sdk.data.enums;

import com.ironsource.C3411b4;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import kc.a;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes3.dex */
public final class TrackingEvent {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ TrackingEvent[] $VALUES;
    private final int intValue;

    @NotNull
    private final String stringValue;
    public static final TrackingEvent Impression = new TrackingEvent("Impression", 0, 0, "impression");
    public static final TrackingEvent Start = new TrackingEvent("Start", 1, 1, "start");
    public static final TrackingEvent BannerView = new TrackingEvent("BannerView", 2, 2, "banner_view");
    public static final TrackingEvent FirstQuartile = new TrackingEvent("FirstQuartile", 3, 3, CampaignEx.JSON_NATIVE_VIDEO_FIRST_QUARTILE);
    public static final TrackingEvent Midpoint = new TrackingEvent("Midpoint", 4, 4, CampaignEx.JSON_NATIVE_VIDEO_MIDPOINT);
    public static final TrackingEvent ThirdQuartile = new TrackingEvent("ThirdQuartile", 5, 5, CampaignEx.JSON_NATIVE_VIDEO_THIRD_QUARTILE);
    public static final TrackingEvent Complete = new TrackingEvent("Complete", 6, 6, CampaignEx.JSON_NATIVE_VIDEO_COMPLETE);
    public static final TrackingEvent Pause = new TrackingEvent("Pause", 7, 7, CampaignEx.JSON_NATIVE_VIDEO_PAUSE);
    public static final TrackingEvent Resume = new TrackingEvent("Resume", 8, 8, CampaignEx.JSON_NATIVE_VIDEO_RESUME);
    public static final TrackingEvent Skip = new TrackingEvent("Skip", 9, 9, "skip");
    public static final TrackingEvent Stopped = new TrackingEvent("Stopped", 10, 10, C3411b4.i.f36657h0);
    public static final TrackingEvent Clickthrough = new TrackingEvent("Clickthrough", 11, 11, "clickthrough");
    public static final TrackingEvent Cancel = new TrackingEvent("Cancel", 12, 12, "canceled");
    public static final TrackingEvent Acknowledged = new TrackingEvent("Acknowledged", 13, 13, "acknowledged");
    public static final TrackingEvent AttemptStart = new TrackingEvent("AttemptStart", 14, 14, "attempt_start");
    public static final TrackingEvent Muted = new TrackingEvent("Muted", 15, 15, "muted");
    public static final TrackingEvent Unmuted = new TrackingEvent("Unmuted", 16, 16, "unmuted");

    private static final /* synthetic */ TrackingEvent[] $values() {
        return new TrackingEvent[]{Impression, Start, BannerView, FirstQuartile, Midpoint, ThirdQuartile, Complete, Pause, Resume, Skip, Stopped, Clickthrough, Cancel, Acknowledged, AttemptStart, Muted, Unmuted};
    }

    static {
        TrackingEvent[] trackingEventArr$values = $values();
        $VALUES = trackingEventArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(trackingEventArr$values);
    }

    private TrackingEvent(String str, int i10, int i11, String str2) {
        this.intValue = i11;
        this.stringValue = str2;
    }

    @NotNull
    public static a getEntries() {
        return $ENTRIES;
    }

    public static TrackingEvent valueOf(String str) {
        return (TrackingEvent) Enum.valueOf(TrackingEvent.class, str);
    }

    public static TrackingEvent[] values() {
        return (TrackingEvent[]) $VALUES.clone();
    }

    public final int getIntValue() {
        return this.intValue;
    }

    @NotNull
    public final String getStringValue() {
        return this.stringValue;
    }
}
