package com.moloco.sdk.internal.services.bidtoken.providers;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@StabilityInferred(parameters = 1)
public final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Integer f49207a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Integer f49208b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Boolean f49209c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.moloco.sdk.internal.services.a f49210d;

    public t() {
        this(null, null, null, null, 15, null);
    }

    @Nullable
    public final Integer a() {
        return this.f49207a;
    }

    @Nullable
    public final Integer b() {
        return this.f49208b;
    }

    @Nullable
    public final Boolean c() {
        return this.f49209c;
    }

    @Nullable
    public final com.moloco.sdk.internal.services.a d() {
        return this.f49210d;
    }

    @Nullable
    public final Integer e() {
        return this.f49207a;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t)) {
            return false;
        }
        t tVar = (t) obj;
        return Intrinsics.areEqual(this.f49207a, tVar.f49207a) && Intrinsics.areEqual(this.f49208b, tVar.f49208b) && Intrinsics.areEqual(this.f49209c, tVar.f49209c) && Intrinsics.areEqual(this.f49210d, tVar.f49210d);
    }

    @Nullable
    public final Integer f() {
        return this.f49208b;
    }

    @Nullable
    public final Boolean g() {
        return this.f49209c;
    }

    @Nullable
    public final com.moloco.sdk.internal.services.a h() {
        return this.f49210d;
    }

    public int hashCode() {
        Integer num = this.f49207a;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.f49208b;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Boolean bool = this.f49209c;
        int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        com.moloco.sdk.internal.services.a aVar = this.f49210d;
        return iHashCode3 + (aVar != null ? aVar.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "NetworkInfoSignal(mobileCountryCode=" + this.f49207a + ", mobileNetworkCode=" + this.f49208b + ", networkRestricted=" + this.f49209c + ", networkType=" + this.f49210d + ')';
    }

    public t(@Nullable Integer num, @Nullable Integer num2, @Nullable Boolean bool, @Nullable com.moloco.sdk.internal.services.a aVar) {
        this.f49207a = num;
        this.f49208b = num2;
        this.f49209c = bool;
        this.f49210d = aVar;
    }

    @NotNull
    public final t a(@Nullable Integer num, @Nullable Integer num2, @Nullable Boolean bool, @Nullable com.moloco.sdk.internal.services.a aVar) {
        return new t(num, num2, bool, aVar);
    }

    public static /* synthetic */ t a(t tVar, Integer num, Integer num2, Boolean bool, com.moloco.sdk.internal.services.a aVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            num = tVar.f49207a;
        }
        if ((i10 & 2) != 0) {
            num2 = tVar.f49208b;
        }
        if ((i10 & 4) != 0) {
            bool = tVar.f49209c;
        }
        if ((i10 & 8) != 0) {
            aVar = tVar.f49210d;
        }
        return tVar.a(num, num2, bool, aVar);
    }

    public /* synthetic */ t(Integer num, Integer num2, Boolean bool, com.moloco.sdk.internal.services.a aVar, int i10, kotlin.jvm.internal.l lVar) {
        this((i10 & 1) != 0 ? null : num, (i10 & 2) != 0 ? null : num2, (i10 & 4) != 0 ? null : bool, (i10 & 8) != 0 ? null : aVar);
    }
}
