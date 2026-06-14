package io.didomi.sdk;

import com.google.gson.annotations.SerializedName;
import com.ironsource.C3411b4;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class zc {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @SerializedName(C3411b4.j.f36697b0)
    @NotNull
    private final xc f68593a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @SerializedName("legitimate_interest")
    @NotNull
    private final xc f68594b;

    public zc(@NotNull xc consent, @NotNull xc legInt) {
        Intrinsics.checkNotNullParameter(consent, "consent");
        Intrinsics.checkNotNullParameter(legInt, "legInt");
        this.f68593a = consent;
        this.f68594b = legInt;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zc)) {
            return false;
        }
        zc zcVar = (zc) obj;
        return Intrinsics.areEqual(this.f68593a, zcVar.f68593a) && Intrinsics.areEqual(this.f68594b, zcVar.f68594b);
    }

    public int hashCode() {
        return (this.f68593a.hashCode() * 31) + this.f68594b.hashCode();
    }

    @NotNull
    public String toString() {
        return "QueryStringStatus(consent=" + this.f68593a + ", legInt=" + this.f68594b + ")";
    }
}
