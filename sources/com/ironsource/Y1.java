package com.ironsource;

import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class Y1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final String f36121a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f36122b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f36123c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    private String f36124d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    private Map<String, ? extends Object> f36125e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    private com.ironsource.mediationsdk.h f36126f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    private Map<String, Object> f36127g;

    public Y1(@NotNull String name, boolean z10) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.f36121a = name;
        this.f36122b = z10;
        this.f36124d = "";
        this.f36125e = kotlin.collections.o0.emptyMap();
        this.f36127g = new HashMap();
    }

    @NotNull
    public final String a() {
        return this.f36121a;
    }

    public final boolean b() {
        return this.f36122b;
    }

    @NotNull
    public final Map<String, Object> c() {
        return this.f36127g;
    }

    @Nullable
    public final com.ironsource.mediationsdk.h d() {
        return this.f36126f;
    }

    public final boolean e() {
        return this.f36122b;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Y1)) {
            return false;
        }
        Y1 y12 = (Y1) obj;
        return Intrinsics.areEqual(this.f36121a, y12.f36121a) && this.f36122b == y12.f36122b;
    }

    @NotNull
    public final Map<String, Object> f() {
        return this.f36125e;
    }

    @NotNull
    public final String g() {
        return this.f36121a;
    }

    @NotNull
    public final String h() {
        return this.f36124d;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3 */
    public int hashCode() {
        int iHashCode = this.f36121a.hashCode() * 31;
        boolean z10 = this.f36122b;
        ?? r12 = z10;
        if (z10) {
            r12 = 1;
        }
        return iHashCode + r12;
    }

    public final boolean i() {
        return this.f36123c;
    }

    @NotNull
    public String toString() {
        return "AuctionInstanceInfo(name=" + this.f36121a + ", bidder=" + this.f36122b + ")";
    }

    @NotNull
    public final Y1 a(@NotNull String name, boolean z10) {
        Intrinsics.checkNotNullParameter(name, "name");
        return new Y1(name, z10);
    }

    public final void b(@NotNull Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.f36125e = map;
    }

    public static /* synthetic */ Y1 a(Y1 y12, String str, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = y12.f36121a;
        }
        if ((i10 & 2) != 0) {
            z10 = y12.f36122b;
        }
        return y12.a(str, z10);
    }

    public final void a(boolean z10) {
        this.f36123c = z10;
    }

    public final void a(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.f36124d = str;
    }

    public final void a(@Nullable com.ironsource.mediationsdk.h hVar) {
        this.f36126f = hVar;
    }

    public final void a(@NotNull Map<String, Object> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.f36127g = map;
    }
}
