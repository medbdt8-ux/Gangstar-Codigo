package io.odeeo.sdk.advertisement.data;

import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class BidRequestData {

    @NotNull
    private final Application application;

    @SerializedName("custom_attrs")
    @NotNull
    private final Map<String, String> customAttrs;

    @NotNull
    private final Device device;

    @NotNull
    private final Geo geo;

    @NotNull
    private final Placement placement;

    @NotNull
    private final Regulations regulations;

    @NotNull
    private final Request request;

    @NotNull
    private final User user;

    @NotNull
    private final Volume volume;

    public BidRequestData(@NotNull User user, @NotNull Request request, @NotNull Application application, @NotNull Placement placement, @NotNull Device device, @NotNull Geo geo, @NotNull Volume volume, @NotNull Regulations regulations, @NotNull Map<String, String> customAttrs) {
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(placement, "placement");
        Intrinsics.checkNotNullParameter(device, "device");
        Intrinsics.checkNotNullParameter(geo, "geo");
        Intrinsics.checkNotNullParameter(volume, "volume");
        Intrinsics.checkNotNullParameter(regulations, "regulations");
        Intrinsics.checkNotNullParameter(customAttrs, "customAttrs");
        this.user = user;
        this.request = request;
        this.application = application;
        this.placement = placement;
        this.device = device;
        this.geo = geo;
        this.volume = volume;
        this.regulations = regulations;
        this.customAttrs = customAttrs;
    }

    @NotNull
    public final User component1() {
        return this.user;
    }

    @NotNull
    public final Request component2() {
        return this.request;
    }

    @NotNull
    public final Application component3() {
        return this.application;
    }

    @NotNull
    public final Placement component4() {
        return this.placement;
    }

    @NotNull
    public final Device component5() {
        return this.device;
    }

    @NotNull
    public final Geo component6() {
        return this.geo;
    }

    @NotNull
    public final Volume component7() {
        return this.volume;
    }

    @NotNull
    public final Regulations component8() {
        return this.regulations;
    }

    @NotNull
    public final Map<String, String> component9() {
        return this.customAttrs;
    }

    @NotNull
    public final BidRequestData copy(@NotNull User user, @NotNull Request request, @NotNull Application application, @NotNull Placement placement, @NotNull Device device, @NotNull Geo geo, @NotNull Volume volume, @NotNull Regulations regulations, @NotNull Map<String, String> customAttrs) {
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(placement, "placement");
        Intrinsics.checkNotNullParameter(device, "device");
        Intrinsics.checkNotNullParameter(geo, "geo");
        Intrinsics.checkNotNullParameter(volume, "volume");
        Intrinsics.checkNotNullParameter(regulations, "regulations");
        Intrinsics.checkNotNullParameter(customAttrs, "customAttrs");
        return new BidRequestData(user, request, application, placement, device, geo, volume, regulations, customAttrs);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BidRequestData)) {
            return false;
        }
        BidRequestData bidRequestData = (BidRequestData) obj;
        return Intrinsics.areEqual(this.user, bidRequestData.user) && Intrinsics.areEqual(this.request, bidRequestData.request) && Intrinsics.areEqual(this.application, bidRequestData.application) && Intrinsics.areEqual(this.placement, bidRequestData.placement) && Intrinsics.areEqual(this.device, bidRequestData.device) && Intrinsics.areEqual(this.geo, bidRequestData.geo) && Intrinsics.areEqual(this.volume, bidRequestData.volume) && Intrinsics.areEqual(this.regulations, bidRequestData.regulations) && Intrinsics.areEqual(this.customAttrs, bidRequestData.customAttrs);
    }

    @NotNull
    public final Application getApplication() {
        return this.application;
    }

    @NotNull
    public final Map<String, String> getCustomAttrs() {
        return this.customAttrs;
    }

    @NotNull
    public final Device getDevice() {
        return this.device;
    }

    @NotNull
    public final Geo getGeo() {
        return this.geo;
    }

    @NotNull
    public final Placement getPlacement() {
        return this.placement;
    }

    @NotNull
    public final Regulations getRegulations() {
        return this.regulations;
    }

    @NotNull
    public final Request getRequest() {
        return this.request;
    }

    @NotNull
    public final User getUser() {
        return this.user;
    }

    @NotNull
    public final Volume getVolume() {
        return this.volume;
    }

    public int hashCode() {
        return (((((((((((((((this.user.hashCode() * 31) + this.request.hashCode()) * 31) + this.application.hashCode()) * 31) + this.placement.hashCode()) * 31) + this.device.hashCode()) * 31) + this.geo.hashCode()) * 31) + this.volume.hashCode()) * 31) + this.regulations.hashCode()) * 31) + this.customAttrs.hashCode();
    }

    @NotNull
    public String toString() {
        return "BidRequestData(user=" + this.user + ", request=" + this.request + ", application=" + this.application + ", placement=" + this.placement + ", device=" + this.device + ", geo=" + this.geo + ", volume=" + this.volume + ", regulations=" + this.regulations + ", customAttrs=" + this.customAttrs + ')';
    }
}
