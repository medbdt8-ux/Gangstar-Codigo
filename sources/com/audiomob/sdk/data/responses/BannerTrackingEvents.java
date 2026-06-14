package com.audiomob.sdk.data.responses;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class BannerTrackingEvents {

    @SerializedName("click")
    @NotNull
    private final List<String> click;

    @SerializedName("impression")
    @NotNull
    private final List<String> impression;

    public BannerTrackingEvents(@NotNull List<String> impression, @NotNull List<String> click) {
        Intrinsics.checkNotNullParameter(impression, "impression");
        Intrinsics.checkNotNullParameter(click, "click");
        this.impression = impression;
        this.click = click;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ BannerTrackingEvents copy$default(BannerTrackingEvents bannerTrackingEvents, List list, List list2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            list = bannerTrackingEvents.impression;
        }
        if ((i10 & 2) != 0) {
            list2 = bannerTrackingEvents.click;
        }
        return bannerTrackingEvents.copy(list, list2);
    }

    @NotNull
    public final List<String> component1() {
        return this.impression;
    }

    @NotNull
    public final List<String> component2() {
        return this.click;
    }

    @NotNull
    public final BannerTrackingEvents copy(@NotNull List<String> impression, @NotNull List<String> click) {
        Intrinsics.checkNotNullParameter(impression, "impression");
        Intrinsics.checkNotNullParameter(click, "click");
        return new BannerTrackingEvents(impression, click);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BannerTrackingEvents)) {
            return false;
        }
        BannerTrackingEvents bannerTrackingEvents = (BannerTrackingEvents) obj;
        return Intrinsics.areEqual(this.impression, bannerTrackingEvents.impression) && Intrinsics.areEqual(this.click, bannerTrackingEvents.click);
    }

    @NotNull
    public final List<String> getClick() {
        return this.click;
    }

    @NotNull
    public final List<String> getImpression() {
        return this.impression;
    }

    public int hashCode() {
        return (this.impression.hashCode() * 31) + this.click.hashCode();
    }

    @NotNull
    public String toString() {
        return "BannerTrackingEvents(impression=" + this.impression + ", click=" + this.click + ')';
    }
}
