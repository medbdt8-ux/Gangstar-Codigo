package io.didomi.sdk.consent.model;

import com.google.gson.annotations.SerializedName;
import io.didomi.sdk.consent.model.DcsSignatureRequest;
import io.didomi.sdk.e2;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @SerializedName("source")
    @NotNull
    private DcsSignatureRequest.a f65506a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @SerializedName("data")
    @NotNull
    private List<e2> f65507b;

    public a(@NotNull DcsSignatureRequest.a source, @NotNull List<e2> data) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(data, "data");
        this.f65506a = source;
        this.f65507b = data;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.areEqual(this.f65506a, aVar.f65506a) && Intrinsics.areEqual(this.f65507b, aVar.f65507b);
    }

    public int hashCode() {
        return (this.f65506a.hashCode() * 31) + this.f65507b.hashCode();
    }

    @NotNull
    public String toString() {
        return "DcsBatchSignatureRequest(source=" + this.f65506a + ", data=" + this.f65507b + ")";
    }
}
