package com.audiomob.sdk.data.responses;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class PlayBackEventResponse {

    @SerializedName("message")
    @NotNull
    private final String message;

    public PlayBackEventResponse(@NotNull String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        this.message = message;
    }

    public static /* synthetic */ PlayBackEventResponse copy$default(PlayBackEventResponse playBackEventResponse, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = playBackEventResponse.message;
        }
        return playBackEventResponse.copy(str);
    }

    @NotNull
    public final String component1() {
        return this.message;
    }

    @NotNull
    public final PlayBackEventResponse copy(@NotNull String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        return new PlayBackEventResponse(message);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof PlayBackEventResponse) && Intrinsics.areEqual(this.message, ((PlayBackEventResponse) obj).message);
    }

    @NotNull
    public final String getMessage() {
        return this.message;
    }

    public int hashCode() {
        return this.message.hashCode();
    }

    @NotNull
    public String toString() {
        return "PlayBackEventResponse(message=" + this.message + ')';
    }
}
