package io.didomi.sdk;

import com.google.gson.annotations.SerializedName;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class ua {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @SerializedName("analytics")
    private final boolean f68041a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @SerializedName("ad")
    private final boolean f68042b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @SerializedName("ad_user_data")
    private final boolean f68043c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @SerializedName("ad_personalization")
    private final boolean f68044d;

    public ua() {
        this(false, false, false, false, 15, null);
    }

    public final boolean a() {
        return this.f68042b;
    }

    public final boolean b() {
        return this.f68044d;
    }

    public final boolean c() {
        return this.f68043c;
    }

    public final boolean d() {
        return this.f68041a;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ua)) {
            return false;
        }
        ua uaVar = (ua) obj;
        return this.f68041a == uaVar.f68041a && this.f68042b == uaVar.f68042b && this.f68043c == uaVar.f68043c && this.f68044d == uaVar.f68044d;
    }

    public int hashCode() {
        return (((((Boolean.hashCode(this.f68041a) * 31) + Boolean.hashCode(this.f68042b)) * 31) + Boolean.hashCode(this.f68043c)) * 31) + Boolean.hashCode(this.f68044d);
    }

    @NotNull
    public String toString() {
        return "PrivacySignals(analytics=" + this.f68041a + ", ad=" + this.f68042b + ", adUserData=" + this.f68043c + ", adPersonalization=" + this.f68044d + ")";
    }

    public ua(boolean z10, boolean z11, boolean z12, boolean z13) {
        this.f68041a = z10;
        this.f68042b = z11;
        this.f68043c = z12;
        this.f68044d = z13;
    }

    public /* synthetic */ ua(boolean z10, boolean z11, boolean z12, boolean z13, int i10, kotlin.jvm.internal.l lVar) {
        this((i10 & 1) != 0 ? false : z10, (i10 & 2) != 0 ? false : z11, (i10 & 4) != 0 ? false : z12, (i10 & 8) != 0 ? false : z13);
    }
}
