package io.didomi.sdk.consent.model;

import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Keep
public final class DcsBatchSignatureResponse {

    @SerializedName("data")
    @Nullable
    private final List<DcsBatchSignatureResponseItem> data;

    public DcsBatchSignatureResponse(@Nullable List<DcsBatchSignatureResponseItem> list) {
        this.data = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DcsBatchSignatureResponse copy$default(DcsBatchSignatureResponse dcsBatchSignatureResponse, List list, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            list = dcsBatchSignatureResponse.data;
        }
        return dcsBatchSignatureResponse.copy(list);
    }

    @Nullable
    public final List<DcsBatchSignatureResponseItem> component1() {
        return this.data;
    }

    @NotNull
    public final DcsBatchSignatureResponse copy(@Nullable List<DcsBatchSignatureResponseItem> list) {
        return new DcsBatchSignatureResponse(list);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof DcsBatchSignatureResponse) && Intrinsics.areEqual(this.data, ((DcsBatchSignatureResponse) obj).data);
    }

    @Nullable
    public final List<DcsBatchSignatureResponseItem> getData() {
        return this.data;
    }

    public int hashCode() {
        List<DcsBatchSignatureResponseItem> list = this.data;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public final boolean isValid() {
        List<DcsBatchSignatureResponseItem> list = this.data;
        if (list == null) {
            return false;
        }
        if (list.isEmpty()) {
            return true;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            if (!((DcsBatchSignatureResponseItem) it.next()).isValid()) {
                return false;
            }
        }
        return true;
    }

    @NotNull
    public String toString() {
        return "DcsBatchSignatureResponse(data=" + this.data + ")";
    }
}
