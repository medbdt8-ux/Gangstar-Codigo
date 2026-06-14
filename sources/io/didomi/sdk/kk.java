package io.didomi.sdk;

import io.didomi.sdk.user.model.UserAuth;
import io.didomi.sdk.user.model.UserAuthParams;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class kk {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    private UserAuthParams f66403a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    private final Boolean f66404b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    private final UserAuth f66405c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f66406d;

    public kk(@Nullable UserAuthParams userAuthParams, @Nullable Boolean bool, @Nullable UserAuth userAuth, boolean z10) {
        this.f66403a = userAuthParams;
        this.f66404b = bool;
        this.f66405c = userAuth;
        this.f66406d = z10;
    }

    @Nullable
    public final UserAuthParams a() {
        return this.f66403a;
    }

    @Nullable
    public final Boolean b() {
        return this.f66404b;
    }

    @Nullable
    public final UserAuth c() {
        return this.f66405c;
    }

    public final boolean d() {
        return this.f66406d;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kk)) {
            return false;
        }
        kk kkVar = (kk) obj;
        return Intrinsics.areEqual(this.f66403a, kkVar.f66403a) && Intrinsics.areEqual(this.f66404b, kkVar.f66404b) && Intrinsics.areEqual(this.f66405c, kkVar.f66405c) && this.f66406d == kkVar.f66406d;
    }

    public int hashCode() {
        UserAuthParams userAuthParams = this.f66403a;
        int iHashCode = (userAuthParams == null ? 0 : userAuthParams.hashCode()) * 31;
        Boolean bool = this.f66404b;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        UserAuth userAuth = this.f66405c;
        return ((iHashCode2 + (userAuth != null ? userAuth.hashCode() : 0)) * 31) + Boolean.hashCode(this.f66406d);
    }

    @NotNull
    public String toString() {
        return "TempUserParameters(dcsUserAuth=" + this.f66403a + ", overrideMainStorage=" + this.f66404b + ", userAuth=" + this.f66405c + ", userIsUnderage=" + this.f66406d + ")";
    }
}
