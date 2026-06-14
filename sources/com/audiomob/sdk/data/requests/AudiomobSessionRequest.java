package com.audiomob.sdk.data.requests;

import com.google.gson.annotations.SerializedName;
import com.mbridge.msdk.MBridgeConstans;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class AudiomobSessionRequest {

    /* JADX INFO: renamed from: app, reason: collision with root package name */
    @SerializedName(MBridgeConstans.DYNAMIC_VIEW_WX_APP)
    @NotNull
    private final App f10337app;

    @SerializedName("device")
    @NotNull
    private final Device device;

    @SerializedName("regs")
    @Nullable
    private final Regs regs;

    @SerializedName("sdk")
    @NotNull
    private final Sdk sdk;

    public AudiomobSessionRequest(@NotNull App app2, @NotNull Device device, @NotNull Sdk sdk, @Nullable Regs regs) {
        Intrinsics.checkNotNullParameter(app2, "app");
        Intrinsics.checkNotNullParameter(device, "device");
        Intrinsics.checkNotNullParameter(sdk, "sdk");
        this.f10337app = app2;
        this.device = device;
        this.sdk = sdk;
        this.regs = regs;
    }

    public static /* synthetic */ AudiomobSessionRequest copy$default(AudiomobSessionRequest audiomobSessionRequest, App app2, Device device, Sdk sdk, Regs regs, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            app2 = audiomobSessionRequest.f10337app;
        }
        if ((i10 & 2) != 0) {
            device = audiomobSessionRequest.device;
        }
        if ((i10 & 4) != 0) {
            sdk = audiomobSessionRequest.sdk;
        }
        if ((i10 & 8) != 0) {
            regs = audiomobSessionRequest.regs;
        }
        return audiomobSessionRequest.copy(app2, device, sdk, regs);
    }

    @NotNull
    public final App component1() {
        return this.f10337app;
    }

    @NotNull
    public final Device component2() {
        return this.device;
    }

    @NotNull
    public final Sdk component3() {
        return this.sdk;
    }

    @Nullable
    public final Regs component4() {
        return this.regs;
    }

    @NotNull
    public final AudiomobSessionRequest copy(@NotNull App app2, @NotNull Device device, @NotNull Sdk sdk, @Nullable Regs regs) {
        Intrinsics.checkNotNullParameter(app2, "app");
        Intrinsics.checkNotNullParameter(device, "device");
        Intrinsics.checkNotNullParameter(sdk, "sdk");
        return new AudiomobSessionRequest(app2, device, sdk, regs);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AudiomobSessionRequest)) {
            return false;
        }
        AudiomobSessionRequest audiomobSessionRequest = (AudiomobSessionRequest) obj;
        return Intrinsics.areEqual(this.f10337app, audiomobSessionRequest.f10337app) && Intrinsics.areEqual(this.device, audiomobSessionRequest.device) && Intrinsics.areEqual(this.sdk, audiomobSessionRequest.sdk) && Intrinsics.areEqual(this.regs, audiomobSessionRequest.regs);
    }

    @NotNull
    public final App getApp() {
        return this.f10337app;
    }

    @NotNull
    public final Device getDevice() {
        return this.device;
    }

    @Nullable
    public final Regs getRegs() {
        return this.regs;
    }

    @NotNull
    public final Sdk getSdk() {
        return this.sdk;
    }

    public int hashCode() {
        int iHashCode = ((((this.f10337app.hashCode() * 31) + this.device.hashCode()) * 31) + this.sdk.hashCode()) * 31;
        Regs regs = this.regs;
        return iHashCode + (regs == null ? 0 : regs.hashCode());
    }

    @NotNull
    public String toString() {
        return "AudiomobSessionRequest(app=" + this.f10337app + ", device=" + this.device + ", sdk=" + this.sdk + ", regs=" + this.regs + ')';
    }
}
