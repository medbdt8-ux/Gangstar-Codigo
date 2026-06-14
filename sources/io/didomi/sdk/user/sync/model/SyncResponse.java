package io.didomi.sdk.user.sync.model;

import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Keep
public final class SyncResponse {

    @SerializedName("synced")
    @Nullable
    private final Boolean synced;

    @SerializedName("user")
    @Nullable
    private final ResponseUser user;

    /* JADX WARN: Multi-variable type inference failed */
    public SyncResponse() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ SyncResponse copy$default(SyncResponse syncResponse, Boolean bool, ResponseUser responseUser, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            bool = syncResponse.synced;
        }
        if ((i10 & 2) != 0) {
            responseUser = syncResponse.user;
        }
        return syncResponse.copy(bool, responseUser);
    }

    @Nullable
    public final Boolean component1() {
        return this.synced;
    }

    @Nullable
    public final ResponseUser component2() {
        return this.user;
    }

    @NotNull
    public final SyncResponse copy(@Nullable Boolean bool, @Nullable ResponseUser responseUser) {
        return new SyncResponse(bool, responseUser);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SyncResponse)) {
            return false;
        }
        SyncResponse syncResponse = (SyncResponse) obj;
        return Intrinsics.areEqual(this.synced, syncResponse.synced) && Intrinsics.areEqual(this.user, syncResponse.user);
    }

    @Nullable
    public final Boolean getSynced() {
        return this.synced;
    }

    @Nullable
    public final ResponseUser getUser() {
        return this.user;
    }

    public int hashCode() {
        Boolean bool = this.synced;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        ResponseUser responseUser = this.user;
        return iHashCode + (responseUser != null ? responseUser.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "SyncResponse(synced=" + this.synced + ", user=" + this.user + ")";
    }

    public SyncResponse(@Nullable Boolean bool, @Nullable ResponseUser responseUser) {
        this.synced = bool;
        this.user = responseUser;
    }

    public /* synthetic */ SyncResponse(Boolean bool, ResponseUser responseUser, int i10, l lVar) {
        this((i10 & 1) != 0 ? Boolean.FALSE : bool, (i10 & 2) != 0 ? null : responseUser);
    }
}
