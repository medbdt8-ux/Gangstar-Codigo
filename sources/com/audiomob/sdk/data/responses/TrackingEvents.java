package com.audiomob.sdk.data.responses;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class TrackingEvents {

    @SerializedName("acknowledged")
    @NotNull
    private final List<String> acknowledged;

    public TrackingEvents(@NotNull List<String> acknowledged) {
        Intrinsics.checkNotNullParameter(acknowledged, "acknowledged");
        this.acknowledged = acknowledged;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TrackingEvents copy$default(TrackingEvents trackingEvents, List list, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            list = trackingEvents.acknowledged;
        }
        return trackingEvents.copy(list);
    }

    @NotNull
    public final List<String> component1() {
        return this.acknowledged;
    }

    @NotNull
    public final TrackingEvents copy(@NotNull List<String> acknowledged) {
        Intrinsics.checkNotNullParameter(acknowledged, "acknowledged");
        return new TrackingEvents(acknowledged);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof TrackingEvents) && Intrinsics.areEqual(this.acknowledged, ((TrackingEvents) obj).acknowledged);
    }

    @NotNull
    public final List<String> getAcknowledged() {
        return this.acknowledged;
    }

    public int hashCode() {
        return this.acknowledged.hashCode();
    }

    @NotNull
    public String toString() {
        return "TrackingEvents(acknowledged=" + this.acknowledged + ')';
    }
}
