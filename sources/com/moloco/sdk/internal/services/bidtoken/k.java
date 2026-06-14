package com.moloco.sdk.internal.services.bidtoken;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@StabilityInferred(parameters = 1)
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f49121a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f49122b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final f f49123c;

    public k(@NotNull String bidToken, @NotNull String publicKey, @NotNull f bidTokenConfig) {
        Intrinsics.checkNotNullParameter(bidToken, "bidToken");
        Intrinsics.checkNotNullParameter(publicKey, "publicKey");
        Intrinsics.checkNotNullParameter(bidTokenConfig, "bidTokenConfig");
        this.f49121a = bidToken;
        this.f49122b = publicKey;
        this.f49123c = bidTokenConfig;
    }

    @NotNull
    public final String a() {
        return this.f49121a;
    }

    @NotNull
    public final String b() {
        return this.f49122b;
    }

    @NotNull
    public final f c() {
        return this.f49123c;
    }

    @NotNull
    public final String d() {
        return this.f49121a;
    }

    @NotNull
    public final f e() {
        return this.f49123c;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return Intrinsics.areEqual(this.f49121a, kVar.f49121a) && Intrinsics.areEqual(this.f49122b, kVar.f49122b) && Intrinsics.areEqual(this.f49123c, kVar.f49123c);
    }

    @NotNull
    public final String f() {
        return this.f49122b;
    }

    public int hashCode() {
        return (((this.f49121a.hashCode() * 31) + this.f49122b.hashCode()) * 31) + this.f49123c.hashCode();
    }

    @NotNull
    public String toString() {
        return "BidTokenResponseComponents(bidToken=" + this.f49121a + ", publicKey=" + this.f49122b + ", bidTokenConfig=" + this.f49123c + ')';
    }

    @NotNull
    public final k a(@NotNull String bidToken, @NotNull String publicKey, @NotNull f bidTokenConfig) {
        Intrinsics.checkNotNullParameter(bidToken, "bidToken");
        Intrinsics.checkNotNullParameter(publicKey, "publicKey");
        Intrinsics.checkNotNullParameter(bidTokenConfig, "bidTokenConfig");
        return new k(bidToken, publicKey, bidTokenConfig);
    }

    public static /* synthetic */ k a(k kVar, String str, String str2, f fVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = kVar.f49121a;
        }
        if ((i10 & 2) != 0) {
            str2 = kVar.f49122b;
        }
        if ((i10 & 4) != 0) {
            fVar = kVar.f49123c;
        }
        return kVar.a(str, str2, fVar);
    }
}
