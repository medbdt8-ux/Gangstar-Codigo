package com.audiomob.sdk.data.requests;

import com.google.gson.annotations.SerializedName;
import com.ironsource.N6;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class Network {

    @SerializedName("bandwidth")
    @Nullable
    private final Bandwidth bandwidth;

    @SerializedName(N6.Q0)
    @Nullable
    private final String carrier;

    public Network(@Nullable Bandwidth bandwidth, @Nullable String str) {
        this.bandwidth = bandwidth;
        this.carrier = str;
    }

    public static /* synthetic */ Network copy$default(Network network, Bandwidth bandwidth, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            bandwidth = network.bandwidth;
        }
        if ((i10 & 2) != 0) {
            str = network.carrier;
        }
        return network.copy(bandwidth, str);
    }

    @Nullable
    public final Bandwidth component1() {
        return this.bandwidth;
    }

    @Nullable
    public final String component2() {
        return this.carrier;
    }

    @NotNull
    public final Network copy(@Nullable Bandwidth bandwidth, @Nullable String str) {
        return new Network(bandwidth, str);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Network)) {
            return false;
        }
        Network network = (Network) obj;
        return this.bandwidth == network.bandwidth && Intrinsics.areEqual(this.carrier, network.carrier);
    }

    @Nullable
    public final Bandwidth getBandwidth() {
        return this.bandwidth;
    }

    @Nullable
    public final String getCarrier() {
        return this.carrier;
    }

    public int hashCode() {
        Bandwidth bandwidth = this.bandwidth;
        int iHashCode = (bandwidth == null ? 0 : bandwidth.hashCode()) * 31;
        String str = this.carrier;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "Network(bandwidth=" + this.bandwidth + ", carrier=" + this.carrier + ')';
    }
}
