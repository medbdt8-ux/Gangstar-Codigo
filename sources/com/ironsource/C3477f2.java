package com.ironsource;

import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.ironsource.f2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
public final class C3477f2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final String f37117a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f37118b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f37119c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    private String f37120d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    private Map<String, ? extends Object> f37121e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    private com.ironsource.mediationsdk.h f37122f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    private Map<String, Object> f37123g;

    public C3477f2(@NotNull String name, boolean z10) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.f37117a = name;
        this.f37118b = z10;
        this.f37120d = "";
        this.f37121e = kotlin.collections.o0.emptyMap();
        this.f37123g = new HashMap();
    }

    @NotNull
    public final String a() {
        return this.f37117a;
    }

    public final boolean b() {
        return this.f37118b;
    }

    @NotNull
    public final Map<String, Object> c() {
        return this.f37123g;
    }

    @Nullable
    public final com.ironsource.mediationsdk.h d() {
        return this.f37122f;
    }

    public final boolean e() {
        return this.f37118b;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3477f2)) {
            return false;
        }
        C3477f2 c3477f2 = (C3477f2) obj;
        return Intrinsics.areEqual(this.f37117a, c3477f2.f37117a) && this.f37118b == c3477f2.f37118b;
    }

    @NotNull
    public final Map<String, Object> f() {
        return this.f37121e;
    }

    @NotNull
    public final String g() {
        return this.f37117a;
    }

    @NotNull
    public final String h() {
        return this.f37120d;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3 */
    public int hashCode() {
        int iHashCode = this.f37117a.hashCode() * 31;
        boolean z10 = this.f37118b;
        ?? r12 = z10;
        if (z10) {
            r12 = 1;
        }
        return iHashCode + r12;
    }

    public final boolean i() {
        return this.f37119c;
    }

    @NotNull
    public String toString() {
        return "AuctionRequestInstanceInfo(name=" + this.f37117a + ", bidder=" + this.f37118b + ")";
    }

    @NotNull
    public final C3477f2 a(@NotNull String name, boolean z10) {
        Intrinsics.checkNotNullParameter(name, "name");
        return new C3477f2(name, z10);
    }

    public final void b(@NotNull Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.f37121e = map;
    }

    public static /* synthetic */ C3477f2 a(C3477f2 c3477f2, String str, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = c3477f2.f37117a;
        }
        if ((i10 & 2) != 0) {
            z10 = c3477f2.f37118b;
        }
        return c3477f2.a(str, z10);
    }

    public final void a(boolean z10) {
        this.f37119c = z10;
    }

    public final void a(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.f37120d = str;
    }

    public final void a(@Nullable com.ironsource.mediationsdk.h hVar) {
        this.f37122f = hVar;
    }

    public final void a(@NotNull Map<String, Object> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.f37123g = map;
    }
}
