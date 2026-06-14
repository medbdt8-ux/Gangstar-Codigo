package com.audiomob.sdk.data.responses;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class RedirectTokenResponse {

    @SerializedName("redirect_token")
    @NotNull
    private String redirectToken;

    public RedirectTokenResponse(@NotNull String redirectToken) {
        Intrinsics.checkNotNullParameter(redirectToken, "redirectToken");
        this.redirectToken = redirectToken;
    }

    public static /* synthetic */ RedirectTokenResponse copy$default(RedirectTokenResponse redirectTokenResponse, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = redirectTokenResponse.redirectToken;
        }
        return redirectTokenResponse.copy(str);
    }

    @NotNull
    public final String component1() {
        return this.redirectToken;
    }

    @NotNull
    public final RedirectTokenResponse copy(@NotNull String redirectToken) {
        Intrinsics.checkNotNullParameter(redirectToken, "redirectToken");
        return new RedirectTokenResponse(redirectToken);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof RedirectTokenResponse) && Intrinsics.areEqual(this.redirectToken, ((RedirectTokenResponse) obj).redirectToken);
    }

    @NotNull
    public final String getRedirectToken() {
        return this.redirectToken;
    }

    public int hashCode() {
        return this.redirectToken.hashCode();
    }

    public final void setRedirectToken(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.redirectToken = str;
    }

    @NotNull
    public String toString() {
        return "RedirectTokenResponse(redirectToken=" + this.redirectToken + ')';
    }
}
