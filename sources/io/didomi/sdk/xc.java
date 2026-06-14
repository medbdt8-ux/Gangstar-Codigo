package io.didomi.sdk;

import com.google.gson.JsonArray;
import com.google.gson.annotations.SerializedName;
import com.ironsource.X1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class xc {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @SerializedName("enabled")
    @NotNull
    private final JsonArray f68445a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @SerializedName(X1.f36027e)
    @NotNull
    private final JsonArray f68446b;

    public xc(@NotNull JsonArray enabledList, @NotNull JsonArray disabledList) {
        Intrinsics.checkNotNullParameter(enabledList, "enabledList");
        Intrinsics.checkNotNullParameter(disabledList, "disabledList");
        this.f68445a = enabledList;
        this.f68446b = disabledList;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xc)) {
            return false;
        }
        xc xcVar = (xc) obj;
        return Intrinsics.areEqual(this.f68445a, xcVar.f68445a) && Intrinsics.areEqual(this.f68446b, xcVar.f68446b);
    }

    public int hashCode() {
        return (this.f68445a.hashCode() * 31) + this.f68446b.hashCode();
    }

    @NotNull
    public String toString() {
        return "QueryStringItemsList(enabledList=" + this.f68445a + ", disabledList=" + this.f68446b + ")";
    }
}
