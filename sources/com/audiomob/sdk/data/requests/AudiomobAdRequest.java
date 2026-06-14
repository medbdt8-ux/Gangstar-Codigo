package com.audiomob.sdk.data.requests;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class AudiomobAdRequest {

    /* JADX INFO: renamed from: app, reason: collision with root package name */
    @NotNull
    private final App f10336app;

    @SerializedName("developer_data")
    @Nullable
    private final DeveloperData developerData;

    @NotNull
    private final Device device;

    @NotNull
    private final Impression impression;

    @Nullable
    private final Regs regs;

    @NotNull
    private final AdRequestSdk sdk;

    @NotNull
    private final Session session;

    public AudiomobAdRequest(@NotNull Session session, @NotNull App app2, @NotNull Device device, @NotNull Impression impression, @NotNull AdRequestSdk sdk, @Nullable Regs regs, @Nullable DeveloperData developerData) {
        Intrinsics.checkNotNullParameter(session, "session");
        Intrinsics.checkNotNullParameter(app2, "app");
        Intrinsics.checkNotNullParameter(device, "device");
        Intrinsics.checkNotNullParameter(impression, "impression");
        Intrinsics.checkNotNullParameter(sdk, "sdk");
        this.session = session;
        this.f10336app = app2;
        this.device = device;
        this.impression = impression;
        this.sdk = sdk;
        this.regs = regs;
        this.developerData = developerData;
    }

    public static /* synthetic */ AudiomobAdRequest copy$default(AudiomobAdRequest audiomobAdRequest, Session session, App app2, Device device, Impression impression, AdRequestSdk adRequestSdk, Regs regs, DeveloperData developerData, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            session = audiomobAdRequest.session;
        }
        if ((i10 & 2) != 0) {
            app2 = audiomobAdRequest.f10336app;
        }
        App app3 = app2;
        if ((i10 & 4) != 0) {
            device = audiomobAdRequest.device;
        }
        Device device2 = device;
        if ((i10 & 8) != 0) {
            impression = audiomobAdRequest.impression;
        }
        Impression impression2 = impression;
        if ((i10 & 16) != 0) {
            adRequestSdk = audiomobAdRequest.sdk;
        }
        AdRequestSdk adRequestSdk2 = adRequestSdk;
        if ((i10 & 32) != 0) {
            regs = audiomobAdRequest.regs;
        }
        Regs regs2 = regs;
        if ((i10 & 64) != 0) {
            developerData = audiomobAdRequest.developerData;
        }
        return audiomobAdRequest.copy(session, app3, device2, impression2, adRequestSdk2, regs2, developerData);
    }

    @NotNull
    public final Session component1() {
        return this.session;
    }

    @NotNull
    public final App component2() {
        return this.f10336app;
    }

    @NotNull
    public final Device component3() {
        return this.device;
    }

    @NotNull
    public final Impression component4() {
        return this.impression;
    }

    @NotNull
    public final AdRequestSdk component5() {
        return this.sdk;
    }

    @Nullable
    public final Regs component6() {
        return this.regs;
    }

    @Nullable
    public final DeveloperData component7() {
        return this.developerData;
    }

    @NotNull
    public final AudiomobAdRequest copy(@NotNull Session session, @NotNull App app2, @NotNull Device device, @NotNull Impression impression, @NotNull AdRequestSdk sdk, @Nullable Regs regs, @Nullable DeveloperData developerData) {
        Intrinsics.checkNotNullParameter(session, "session");
        Intrinsics.checkNotNullParameter(app2, "app");
        Intrinsics.checkNotNullParameter(device, "device");
        Intrinsics.checkNotNullParameter(impression, "impression");
        Intrinsics.checkNotNullParameter(sdk, "sdk");
        return new AudiomobAdRequest(session, app2, device, impression, sdk, regs, developerData);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AudiomobAdRequest)) {
            return false;
        }
        AudiomobAdRequest audiomobAdRequest = (AudiomobAdRequest) obj;
        return Intrinsics.areEqual(this.session, audiomobAdRequest.session) && Intrinsics.areEqual(this.f10336app, audiomobAdRequest.f10336app) && Intrinsics.areEqual(this.device, audiomobAdRequest.device) && Intrinsics.areEqual(this.impression, audiomobAdRequest.impression) && Intrinsics.areEqual(this.sdk, audiomobAdRequest.sdk) && Intrinsics.areEqual(this.regs, audiomobAdRequest.regs) && Intrinsics.areEqual(this.developerData, audiomobAdRequest.developerData);
    }

    @NotNull
    public final App getApp() {
        return this.f10336app;
    }

    @Nullable
    public final DeveloperData getDeveloperData() {
        return this.developerData;
    }

    @NotNull
    public final Device getDevice() {
        return this.device;
    }

    @NotNull
    public final Impression getImpression() {
        return this.impression;
    }

    @Nullable
    public final Regs getRegs() {
        return this.regs;
    }

    @NotNull
    public final AdRequestSdk getSdk() {
        return this.sdk;
    }

    @NotNull
    public final Session getSession() {
        return this.session;
    }

    public int hashCode() {
        int iHashCode = ((((((((this.session.hashCode() * 31) + this.f10336app.hashCode()) * 31) + this.device.hashCode()) * 31) + this.impression.hashCode()) * 31) + this.sdk.hashCode()) * 31;
        Regs regs = this.regs;
        int iHashCode2 = (iHashCode + (regs == null ? 0 : regs.hashCode())) * 31;
        DeveloperData developerData = this.developerData;
        return iHashCode2 + (developerData != null ? developerData.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "AudiomobAdRequest(session=" + this.session + ", app=" + this.f10336app + ", device=" + this.device + ", impression=" + this.impression + ", sdk=" + this.sdk + ", regs=" + this.regs + ", developerData=" + this.developerData + ')';
    }
}
