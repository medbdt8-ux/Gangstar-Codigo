package com.audiomob.sdk.data.requests;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class AudiomobEventRequest {

    @SerializedName("device")
    @NotNull
    private EventDevice device;

    @SerializedName("session")
    @NotNull
    private Session session;

    @SerializedName("type")
    @NotNull
    private String type;

    public AudiomobEventRequest(@NotNull Session session, @NotNull String type, @NotNull EventDevice device) {
        Intrinsics.checkNotNullParameter(session, "session");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(device, "device");
        this.session = session;
        this.type = type;
        this.device = device;
    }

    public static /* synthetic */ AudiomobEventRequest copy$default(AudiomobEventRequest audiomobEventRequest, Session session, String str, EventDevice eventDevice, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            session = audiomobEventRequest.session;
        }
        if ((i10 & 2) != 0) {
            str = audiomobEventRequest.type;
        }
        if ((i10 & 4) != 0) {
            eventDevice = audiomobEventRequest.device;
        }
        return audiomobEventRequest.copy(session, str, eventDevice);
    }

    @NotNull
    public final Session component1() {
        return this.session;
    }

    @NotNull
    public final String component2() {
        return this.type;
    }

    @NotNull
    public final EventDevice component3() {
        return this.device;
    }

    @NotNull
    public final AudiomobEventRequest copy(@NotNull Session session, @NotNull String type, @NotNull EventDevice device) {
        Intrinsics.checkNotNullParameter(session, "session");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(device, "device");
        return new AudiomobEventRequest(session, type, device);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AudiomobEventRequest)) {
            return false;
        }
        AudiomobEventRequest audiomobEventRequest = (AudiomobEventRequest) obj;
        return Intrinsics.areEqual(this.session, audiomobEventRequest.session) && Intrinsics.areEqual(this.type, audiomobEventRequest.type) && Intrinsics.areEqual(this.device, audiomobEventRequest.device);
    }

    @NotNull
    public final EventDevice getDevice() {
        return this.device;
    }

    @NotNull
    public final Session getSession() {
        return this.session;
    }

    @NotNull
    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        return (((this.session.hashCode() * 31) + this.type.hashCode()) * 31) + this.device.hashCode();
    }

    public final void setDevice(@NotNull EventDevice eventDevice) {
        Intrinsics.checkNotNullParameter(eventDevice, "<set-?>");
        this.device = eventDevice;
    }

    public final void setSession(@NotNull Session session) {
        Intrinsics.checkNotNullParameter(session, "<set-?>");
        this.session = session;
    }

    public final void setType(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.type = str;
    }

    @NotNull
    public String toString() {
        return "AudiomobEventRequest(session=" + this.session + ", type=" + this.type + ", device=" + this.device + ')';
    }
}
