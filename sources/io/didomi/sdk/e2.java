package io.didomi.sdk;

import com.google.gson.annotations.SerializedName;
import io.didomi.sdk.consent.model.DcsUser;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class e2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @SerializedName("dcs")
    @NotNull
    private String f65597a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @SerializedName("dcs_user")
    @NotNull
    private DcsUser f65598b;

    public e2(@NotNull String dcs, @NotNull DcsUser user) {
        Intrinsics.checkNotNullParameter(dcs, "dcs");
        Intrinsics.checkNotNullParameter(user, "user");
        this.f65597a = dcs;
        this.f65598b = user;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e2)) {
            return false;
        }
        e2 e2Var = (e2) obj;
        return Intrinsics.areEqual(this.f65597a, e2Var.f65597a) && Intrinsics.areEqual(this.f65598b, e2Var.f65598b);
    }

    public int hashCode() {
        return (this.f65597a.hashCode() * 31) + this.f65598b.hashCode();
    }

    @NotNull
    public String toString() {
        return "DcsBatchSignatureRequestItem(dcs=" + this.f65597a + ", user=" + this.f65598b + ")";
    }
}
