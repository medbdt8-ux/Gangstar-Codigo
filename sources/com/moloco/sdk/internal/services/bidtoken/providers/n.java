package com.moloco.sdk.internal.services.bidtoken.providers;

import androidx.compose.runtime.internal.StabilityInferred;
import com.moloco.sdk.internal.services.H;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@StabilityInferred(parameters = 1)
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final H f49181a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f49182b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f49183c;

    public n() {
        this(null, null, null, 7, null);
    }

    @Nullable
    public final H a() {
        return this.f49181a;
    }

    @Nullable
    public final String b() {
        return this.f49182b;
    }

    @Nullable
    public final String c() {
        return this.f49183c;
    }

    @Nullable
    public final String d() {
        return this.f49183c;
    }

    @Nullable
    public final String e() {
        return this.f49182b;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        return this.f49181a == nVar.f49181a && Intrinsics.areEqual(this.f49182b, nVar.f49182b) && Intrinsics.areEqual(this.f49183c, nVar.f49183c);
    }

    @Nullable
    public final H f() {
        return this.f49181a;
    }

    public int hashCode() {
        H h10 = this.f49181a;
        int iHashCode = (h10 == null ? 0 : h10.hashCode()) * 31;
        String str = this.f49182b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f49183c;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "DeviceSignalInfo(orientation=" + this.f49181a + ", locale=" + this.f49182b + ", keyboardLocale=" + this.f49183c + ')';
    }

    public n(@Nullable H h10, @Nullable String str, @Nullable String str2) {
        this.f49181a = h10;
        this.f49182b = str;
        this.f49183c = str2;
    }

    @NotNull
    public final n a(@Nullable H h10, @Nullable String str, @Nullable String str2) {
        return new n(h10, str, str2);
    }

    public static /* synthetic */ n a(n nVar, H h10, String str, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            h10 = nVar.f49181a;
        }
        if ((i10 & 2) != 0) {
            str = nVar.f49182b;
        }
        if ((i10 & 4) != 0) {
            str2 = nVar.f49183c;
        }
        return nVar.a(h10, str, str2);
    }

    public /* synthetic */ n(H h10, String str, String str2, int i10, kotlin.jvm.internal.l lVar) {
        this((i10 & 1) != 0 ? null : h10, (i10 & 2) != 0 ? null : str, (i10 & 4) != 0 ? null : str2);
    }
}
