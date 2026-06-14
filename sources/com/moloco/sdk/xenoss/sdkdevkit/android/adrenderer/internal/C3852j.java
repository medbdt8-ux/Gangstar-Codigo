package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes8.dex */
@StabilityInferred(parameters = 0)
public final class C3852j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Integer f50074a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f50075b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C3853k f50076c;

    public C3852j(@Nullable Integer num, @Nullable String str, @Nullable C3853k c3853k) {
        this.f50074a = num;
        this.f50075b = str;
        this.f50076c = c3853k;
    }

    @Nullable
    public final Integer a() {
        return this.f50074a;
    }

    @Nullable
    public final String b() {
        return this.f50075b;
    }

    @Nullable
    public final C3853k c() {
        return this.f50076c;
    }

    @Nullable
    public final String d() {
        return this.f50075b;
    }

    @Nullable
    public final C3853k e() {
        return this.f50076c;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3852j)) {
            return false;
        }
        C3852j c3852j = (C3852j) obj;
        return Intrinsics.areEqual(this.f50074a, c3852j.f50074a) && Intrinsics.areEqual(this.f50075b, c3852j.f50075b) && Intrinsics.areEqual(this.f50076c, c3852j.f50076c);
    }

    @Nullable
    public final Integer f() {
        return this.f50074a;
    }

    public int hashCode() {
        Integer num = this.f50074a;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.f50075b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        C3853k c3853k = this.f50076c;
        return iHashCode2 + (c3853k != null ? c3853k.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "DECAppIcon(size=" + this.f50074a + ", appIconUri=" + this.f50075b + ", border=" + this.f50076c + ')';
    }

    @NotNull
    public final C3852j a(@Nullable Integer num, @Nullable String str, @Nullable C3853k c3853k) {
        return new C3852j(num, str, c3853k);
    }

    public static /* synthetic */ C3852j a(C3852j c3852j, Integer num, String str, C3853k c3853k, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            num = c3852j.f50074a;
        }
        if ((i10 & 2) != 0) {
            str = c3852j.f50075b;
        }
        if ((i10 & 4) != 0) {
            c3853k = c3852j.f50076c;
        }
        return c3852j.a(num, str, c3853k);
    }
}
