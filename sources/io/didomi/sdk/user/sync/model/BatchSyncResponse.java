package io.didomi.sdk.user.sync.model;

import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Keep
public final class BatchSyncResponse {

    @SerializedName("data")
    @Nullable
    private final List<BatchResponseItem> data;

    public BatchSyncResponse(@Nullable List<BatchResponseItem> list) {
        this.data = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ BatchSyncResponse copy$default(BatchSyncResponse batchSyncResponse, List list, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            list = batchSyncResponse.data;
        }
        return batchSyncResponse.copy(list);
    }

    @Nullable
    public final List<BatchResponseItem> component1() {
        return this.data;
    }

    @NotNull
    public final BatchSyncResponse copy(@Nullable List<BatchResponseItem> list) {
        return new BatchSyncResponse(list);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof BatchSyncResponse) && Intrinsics.areEqual(this.data, ((BatchSyncResponse) obj).data);
    }

    @Nullable
    public final List<BatchResponseItem> getData() {
        return this.data;
    }

    public int hashCode() {
        List<BatchResponseItem> list = this.data;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    @NotNull
    public String toString() {
        return "BatchSyncResponse(data=" + this.data + ")";
    }
}
