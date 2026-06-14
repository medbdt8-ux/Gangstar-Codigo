package com.moloco.sdk.internal.services.bidtoken;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@StabilityInferred(parameters = 1)
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f49102a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f49103b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f49104c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f49105d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f49106e;

    public g(@NotNull String language, @NotNull String osVersion, @NotNull String make, @NotNull String model, @NotNull String hardwareVersion) {
        Intrinsics.checkNotNullParameter(language, "language");
        Intrinsics.checkNotNullParameter(osVersion, "osVersion");
        Intrinsics.checkNotNullParameter(make, "make");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(hardwareVersion, "hardwareVersion");
        this.f49102a = language;
        this.f49103b = osVersion;
        this.f49104c = make;
        this.f49105d = model;
        this.f49106e = hardwareVersion;
    }

    @NotNull
    public final String a() {
        return this.f49102a;
    }

    @NotNull
    public final String b() {
        return this.f49103b;
    }

    @NotNull
    public final String c() {
        return this.f49104c;
    }

    @NotNull
    public final String d() {
        return this.f49105d;
    }

    @NotNull
    public final String e() {
        return this.f49106e;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return Intrinsics.areEqual(this.f49102a, gVar.f49102a) && Intrinsics.areEqual(this.f49103b, gVar.f49103b) && Intrinsics.areEqual(this.f49104c, gVar.f49104c) && Intrinsics.areEqual(this.f49105d, gVar.f49105d) && Intrinsics.areEqual(this.f49106e, gVar.f49106e);
    }

    @NotNull
    public final String f() {
        return this.f49106e;
    }

    @NotNull
    public final String g() {
        return this.f49102a;
    }

    @NotNull
    public final String h() {
        return this.f49104c;
    }

    public int hashCode() {
        return (((((((this.f49102a.hashCode() * 31) + this.f49103b.hashCode()) * 31) + this.f49104c.hashCode()) * 31) + this.f49105d.hashCode()) * 31) + this.f49106e.hashCode();
    }

    @NotNull
    public final String i() {
        return this.f49105d;
    }

    @NotNull
    public final String j() {
        return this.f49103b;
    }

    @NotNull
    public String toString() {
        return "BidTokenDeviceRequestInfo(language=" + this.f49102a + ", osVersion=" + this.f49103b + ", make=" + this.f49104c + ", model=" + this.f49105d + ", hardwareVersion=" + this.f49106e + ')';
    }

    @NotNull
    public final g a(@NotNull String language, @NotNull String osVersion, @NotNull String make, @NotNull String model, @NotNull String hardwareVersion) {
        Intrinsics.checkNotNullParameter(language, "language");
        Intrinsics.checkNotNullParameter(osVersion, "osVersion");
        Intrinsics.checkNotNullParameter(make, "make");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(hardwareVersion, "hardwareVersion");
        return new g(language, osVersion, make, model, hardwareVersion);
    }

    public static /* synthetic */ g a(g gVar, String str, String str2, String str3, String str4, String str5, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = gVar.f49102a;
        }
        if ((i10 & 2) != 0) {
            str2 = gVar.f49103b;
        }
        String str6 = str2;
        if ((i10 & 4) != 0) {
            str3 = gVar.f49104c;
        }
        String str7 = str3;
        if ((i10 & 8) != 0) {
            str4 = gVar.f49105d;
        }
        String str8 = str4;
        if ((i10 & 16) != 0) {
            str5 = gVar.f49106e;
        }
        return gVar.a(str, str6, str7, str8, str5);
    }
}
