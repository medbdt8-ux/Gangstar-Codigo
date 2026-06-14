package com.moloco.sdk.internal.services.events;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f49332a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f49333b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f49334c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f49335d;

    public e(boolean z10, boolean z11, @NotNull String appForegroundUrl, @NotNull String appBackgroundUrl) {
        Intrinsics.checkNotNullParameter(appForegroundUrl, "appForegroundUrl");
        Intrinsics.checkNotNullParameter(appBackgroundUrl, "appBackgroundUrl");
        this.f49332a = z10;
        this.f49333b = z11;
        this.f49334c = appForegroundUrl;
        this.f49335d = appBackgroundUrl;
    }

    public final boolean a() {
        return this.f49332a;
    }

    public final boolean b() {
        return this.f49333b;
    }

    @NotNull
    public final String c() {
        return this.f49334c;
    }

    @NotNull
    public final String d() {
        return this.f49335d;
    }

    @NotNull
    public final String e() {
        return this.f49335d;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return this.f49332a == eVar.f49332a && this.f49333b == eVar.f49333b && Intrinsics.areEqual(this.f49334c, eVar.f49334c) && Intrinsics.areEqual(this.f49335d, eVar.f49335d);
    }

    @NotNull
    public final String f() {
        return this.f49334c;
    }

    public final boolean g() {
        return this.f49332a;
    }

    public final boolean h() {
        return this.f49333b;
    }

    public int hashCode() {
        return (((((Boolean.hashCode(this.f49332a) * 31) + Boolean.hashCode(this.f49333b)) * 31) + this.f49334c.hashCode()) * 31) + this.f49335d.hashCode();
    }

    @NotNull
    public String toString() {
        return "UserEventConfig(eventReportingEnabled=" + this.f49332a + ", userTrackingEnabled=" + this.f49333b + ", appForegroundUrl=" + this.f49334c + ", appBackgroundUrl=" + this.f49335d + ')';
    }

    @NotNull
    public final e a(boolean z10, boolean z11, @NotNull String appForegroundUrl, @NotNull String appBackgroundUrl) {
        Intrinsics.checkNotNullParameter(appForegroundUrl, "appForegroundUrl");
        Intrinsics.checkNotNullParameter(appBackgroundUrl, "appBackgroundUrl");
        return new e(z10, z11, appForegroundUrl, appBackgroundUrl);
    }

    public static /* synthetic */ e a(e eVar, boolean z10, boolean z11, String str, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = eVar.f49332a;
        }
        if ((i10 & 2) != 0) {
            z11 = eVar.f49333b;
        }
        if ((i10 & 4) != 0) {
            str = eVar.f49334c;
        }
        if ((i10 & 8) != 0) {
            str2 = eVar.f49335d;
        }
        return eVar.a(z10, z11, str, str2);
    }
}
