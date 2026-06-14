package com.moloco.sdk.acm;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f47699a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f47700b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f47701c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Map f47702d;

    public a(@NotNull String appId, @NotNull String postAnalyticsUrl, long j10, @NotNull Map<String, String> clientOptions) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(postAnalyticsUrl, "postAnalyticsUrl");
        Intrinsics.checkNotNullParameter(clientOptions, "clientOptions");
        this.f47699a = appId;
        this.f47700b = postAnalyticsUrl;
        this.f47701c = j10;
        this.f47702d = clientOptions;
    }

    @NotNull
    public final String a() {
        return this.f47699a;
    }

    @NotNull
    public final String b() {
        return this.f47700b;
    }

    public final long c() {
        return this.f47701c;
    }

    @NotNull
    public final Map<String, String> d() {
        return this.f47702d;
    }

    @NotNull
    public final String e() {
        return this.f47699a;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.areEqual(this.f47699a, aVar.f47699a) && Intrinsics.areEqual(this.f47700b, aVar.f47700b) && this.f47701c == aVar.f47701c && Intrinsics.areEqual(this.f47702d, aVar.f47702d);
    }

    @NotNull
    public final Map<String, String> f() {
        return this.f47702d;
    }

    @NotNull
    public final String g() {
        return this.f47700b;
    }

    public final long h() {
        return this.f47701c;
    }

    public int hashCode() {
        return (((((this.f47699a.hashCode() * 31) + this.f47700b.hashCode()) * 31) + Long.hashCode(this.f47701c)) * 31) + this.f47702d.hashCode();
    }

    @NotNull
    public String toString() {
        return "ACMConfig(appId=" + this.f47699a + ", postAnalyticsUrl=" + this.f47700b + ", requestPeriodSeconds=" + this.f47701c + ", clientOptions=" + this.f47702d + ')';
    }

    @NotNull
    public final a a(@NotNull String appId, @NotNull String postAnalyticsUrl, long j10, @NotNull Map<String, String> clientOptions) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(postAnalyticsUrl, "postAnalyticsUrl");
        Intrinsics.checkNotNullParameter(clientOptions, "clientOptions");
        return new a(appId, postAnalyticsUrl, j10, clientOptions);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ a a(a aVar, String str, String str2, long j10, Map map, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = aVar.f47699a;
        }
        if ((i10 & 2) != 0) {
            str2 = aVar.f47700b;
        }
        String str3 = str2;
        if ((i10 & 4) != 0) {
            j10 = aVar.f47701c;
        }
        long j11 = j10;
        if ((i10 & 8) != 0) {
            map = aVar.f47702d;
        }
        return aVar.a(str, str3, j11, map);
    }

    public final void a(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.f47700b = str;
    }

    public final void a(long j10) {
        this.f47701c = j10;
    }

    public /* synthetic */ a(String str, String str2, long j10, Map map, int i10, l lVar) {
        this(str, str2, (i10 & 4) != 0 ? 600L : j10, map);
    }
}
