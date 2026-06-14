package com.ironsource;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class D3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private String f34550a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private String f34551b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    private String f34552c;

    public D3(@NotNull String cachedAppKey, @NotNull String cachedUserId, @NotNull String cachedSettings) {
        Intrinsics.checkNotNullParameter(cachedAppKey, "cachedAppKey");
        Intrinsics.checkNotNullParameter(cachedUserId, "cachedUserId");
        Intrinsics.checkNotNullParameter(cachedSettings, "cachedSettings");
        this.f34550a = cachedAppKey;
        this.f34551b = cachedUserId;
        this.f34552c = cachedSettings;
    }

    @NotNull
    public final String a() {
        return this.f34550a;
    }

    @NotNull
    public final String b() {
        return this.f34551b;
    }

    @NotNull
    public final String c() {
        return this.f34552c;
    }

    @NotNull
    public final String d() {
        return this.f34550a;
    }

    @NotNull
    public final String e() {
        return this.f34552c;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof D3)) {
            return false;
        }
        D3 d32 = (D3) obj;
        return Intrinsics.areEqual(this.f34550a, d32.f34550a) && Intrinsics.areEqual(this.f34551b, d32.f34551b) && Intrinsics.areEqual(this.f34552c, d32.f34552c);
    }

    @NotNull
    public final String f() {
        return this.f34551b;
    }

    public int hashCode() {
        return (((this.f34550a.hashCode() * 31) + this.f34551b.hashCode()) * 31) + this.f34552c.hashCode();
    }

    @NotNull
    public String toString() {
        return "CachedResponse(cachedAppKey=" + this.f34550a + ", cachedUserId=" + this.f34551b + ", cachedSettings=" + this.f34552c + ")";
    }

    @NotNull
    public final D3 a(@NotNull String cachedAppKey, @NotNull String cachedUserId, @NotNull String cachedSettings) {
        Intrinsics.checkNotNullParameter(cachedAppKey, "cachedAppKey");
        Intrinsics.checkNotNullParameter(cachedUserId, "cachedUserId");
        Intrinsics.checkNotNullParameter(cachedSettings, "cachedSettings");
        return new D3(cachedAppKey, cachedUserId, cachedSettings);
    }

    public final void b(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.f34552c = str;
    }

    public final void c(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.f34551b = str;
    }

    public static /* synthetic */ D3 a(D3 d32, String str, String str2, String str3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = d32.f34550a;
        }
        if ((i10 & 2) != 0) {
            str2 = d32.f34551b;
        }
        if ((i10 & 4) != 0) {
            str3 = d32.f34552c;
        }
        return d32.a(str, str2, str3);
    }

    public final void a(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.f34550a = str;
    }
}
