package io.odeeo.sdk.advertisement.data;

import com.google.gson.annotations.SerializedName;
import io.odeeo.sdk.config.data.ExtendedUserId;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class User {

    @SerializedName("extended_ids")
    @NotNull
    private final List<ExtendedUserId> extendedIds;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    @SerializedName("maid")
    @NotNull
    private final String f76686id;

    @NotNull
    private final String idfv;

    @SerializedName("odeeo_id")
    @NotNull
    private final String odeeoId;

    @SerializedName("player_id")
    @NotNull
    private final String playerId;

    public User(@NotNull String id2, @NotNull String odeeoId, @NotNull String playerId, @NotNull String idfv, @NotNull List<ExtendedUserId> extendedIds) {
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(odeeoId, "odeeoId");
        Intrinsics.checkNotNullParameter(playerId, "playerId");
        Intrinsics.checkNotNullParameter(idfv, "idfv");
        Intrinsics.checkNotNullParameter(extendedIds, "extendedIds");
        this.f76686id = id2;
        this.odeeoId = odeeoId;
        this.playerId = playerId;
        this.idfv = idfv;
        this.extendedIds = extendedIds;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ User copy$default(User user, String str, String str2, String str3, String str4, List list, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = user.f76686id;
        }
        if ((i10 & 2) != 0) {
            str2 = user.odeeoId;
        }
        String str5 = str2;
        if ((i10 & 4) != 0) {
            str3 = user.playerId;
        }
        String str6 = str3;
        if ((i10 & 8) != 0) {
            str4 = user.idfv;
        }
        String str7 = str4;
        if ((i10 & 16) != 0) {
            list = user.extendedIds;
        }
        return user.copy(str, str5, str6, str7, list);
    }

    @NotNull
    public final String component1() {
        return this.f76686id;
    }

    @NotNull
    public final String component2() {
        return this.odeeoId;
    }

    @NotNull
    public final String component3() {
        return this.playerId;
    }

    @NotNull
    public final String component4() {
        return this.idfv;
    }

    @NotNull
    public final List<ExtendedUserId> component5() {
        return this.extendedIds;
    }

    @NotNull
    public final User copy(@NotNull String id2, @NotNull String odeeoId, @NotNull String playerId, @NotNull String idfv, @NotNull List<ExtendedUserId> extendedIds) {
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(odeeoId, "odeeoId");
        Intrinsics.checkNotNullParameter(playerId, "playerId");
        Intrinsics.checkNotNullParameter(idfv, "idfv");
        Intrinsics.checkNotNullParameter(extendedIds, "extendedIds");
        return new User(id2, odeeoId, playerId, idfv, extendedIds);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof User)) {
            return false;
        }
        User user = (User) obj;
        return Intrinsics.areEqual(this.f76686id, user.f76686id) && Intrinsics.areEqual(this.odeeoId, user.odeeoId) && Intrinsics.areEqual(this.playerId, user.playerId) && Intrinsics.areEqual(this.idfv, user.idfv) && Intrinsics.areEqual(this.extendedIds, user.extendedIds);
    }

    @NotNull
    public final List<ExtendedUserId> getExtendedIds() {
        return this.extendedIds;
    }

    @NotNull
    public final String getId() {
        return this.f76686id;
    }

    @NotNull
    public final String getIdfv() {
        return this.idfv;
    }

    @NotNull
    public final String getOdeeoId() {
        return this.odeeoId;
    }

    @NotNull
    public final String getPlayerId() {
        return this.playerId;
    }

    public int hashCode() {
        return (((((((this.f76686id.hashCode() * 31) + this.odeeoId.hashCode()) * 31) + this.playerId.hashCode()) * 31) + this.idfv.hashCode()) * 31) + this.extendedIds.hashCode();
    }

    @NotNull
    public String toString() {
        return "User(id=" + this.f76686id + ", odeeoId=" + this.odeeoId + ", playerId=" + this.playerId + ", idfv=" + this.idfv + ", extendedIds=" + this.extendedIds + ')';
    }
}
