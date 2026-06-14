package io.didomi.sdk.user.sync.model;

import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Keep
public final class BatchSyncRequest {

    @SerializedName("regulation")
    @NotNull
    private final String regulation;

    @SerializedName("source")
    @NotNull
    private final RequestSource source;

    @SerializedName("users")
    @NotNull
    private final List<BatchRequestUser> users;

    public BatchSyncRequest(@NotNull RequestSource source, @NotNull String regulation, @NotNull List<BatchRequestUser> users) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(regulation, "regulation");
        Intrinsics.checkNotNullParameter(users, "users");
        this.source = source;
        this.regulation = regulation;
        this.users = users;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ BatchSyncRequest copy$default(BatchSyncRequest batchSyncRequest, RequestSource requestSource, String str, List list, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            requestSource = batchSyncRequest.source;
        }
        if ((i10 & 2) != 0) {
            str = batchSyncRequest.regulation;
        }
        if ((i10 & 4) != 0) {
            list = batchSyncRequest.users;
        }
        return batchSyncRequest.copy(requestSource, str, list);
    }

    @NotNull
    public final RequestSource component1() {
        return this.source;
    }

    @NotNull
    public final String component2() {
        return this.regulation;
    }

    @NotNull
    public final List<BatchRequestUser> component3() {
        return this.users;
    }

    @NotNull
    public final BatchSyncRequest copy(@NotNull RequestSource source, @NotNull String regulation, @NotNull List<BatchRequestUser> users) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(regulation, "regulation");
        Intrinsics.checkNotNullParameter(users, "users");
        return new BatchSyncRequest(source, regulation, users);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BatchSyncRequest)) {
            return false;
        }
        BatchSyncRequest batchSyncRequest = (BatchSyncRequest) obj;
        return Intrinsics.areEqual(this.source, batchSyncRequest.source) && Intrinsics.areEqual(this.regulation, batchSyncRequest.regulation) && Intrinsics.areEqual(this.users, batchSyncRequest.users);
    }

    @NotNull
    public final String getRegulation() {
        return this.regulation;
    }

    @NotNull
    public final RequestSource getSource() {
        return this.source;
    }

    @NotNull
    public final List<BatchRequestUser> getUsers() {
        return this.users;
    }

    public int hashCode() {
        return (((this.source.hashCode() * 31) + this.regulation.hashCode()) * 31) + this.users.hashCode();
    }

    @NotNull
    public String toString() {
        return "BatchSyncRequest(source=" + this.source + ", regulation=" + this.regulation + ", users=" + this.users + ")";
    }
}
