package com.ironsource;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.h9, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
public final class C3518h9 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final String f37293a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final String f37294b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    private final EnumC3551j9 f37295c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    private final JSONObject f37296d;

    public C3518h9(@NotNull String url, @NotNull String storePackage, @NotNull EnumC3551j9 strategy, @Nullable JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(storePackage, "storePackage");
        Intrinsics.checkNotNullParameter(strategy, "strategy");
        this.f37293a = url;
        this.f37294b = storePackage;
        this.f37295c = strategy;
        this.f37296d = jSONObject;
    }

    @NotNull
    public final String a() {
        return this.f37293a;
    }

    @NotNull
    public final String b() {
        return this.f37294b;
    }

    @NotNull
    public final EnumC3551j9 c() {
        return this.f37295c;
    }

    @Nullable
    public final JSONObject d() {
        return this.f37296d;
    }

    @Nullable
    public final JSONObject e() {
        return this.f37296d;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3518h9)) {
            return false;
        }
        C3518h9 c3518h9 = (C3518h9) obj;
        return Intrinsics.areEqual(this.f37293a, c3518h9.f37293a) && Intrinsics.areEqual(this.f37294b, c3518h9.f37294b) && this.f37295c == c3518h9.f37295c && Intrinsics.areEqual(this.f37296d, c3518h9.f37296d);
    }

    @NotNull
    public final String f() {
        return this.f37294b;
    }

    @NotNull
    public final EnumC3551j9 g() {
        return this.f37295c;
    }

    @NotNull
    public final String h() {
        return this.f37293a;
    }

    public int hashCode() {
        int iHashCode = ((((this.f37293a.hashCode() * 31) + this.f37294b.hashCode()) * 31) + this.f37295c.hashCode()) * 31;
        JSONObject jSONObject = this.f37296d;
        return iHashCode + (jSONObject == null ? 0 : jSONObject.hashCode());
    }

    @NotNull
    public String toString() {
        return "InlineStoreRequest(url=" + this.f37293a + ", storePackage=" + this.f37294b + ", strategy=" + this.f37295c + ", extras=" + this.f37296d + ")";
    }

    @NotNull
    public final C3518h9 a(@NotNull String url, @NotNull String storePackage, @NotNull EnumC3551j9 strategy, @Nullable JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(storePackage, "storePackage");
        Intrinsics.checkNotNullParameter(strategy, "strategy");
        return new C3518h9(url, storePackage, strategy, jSONObject);
    }

    public static /* synthetic */ C3518h9 a(C3518h9 c3518h9, String str, String str2, EnumC3551j9 enumC3551j9, JSONObject jSONObject, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = c3518h9.f37293a;
        }
        if ((i10 & 2) != 0) {
            str2 = c3518h9.f37294b;
        }
        if ((i10 & 4) != 0) {
            enumC3551j9 = c3518h9.f37295c;
        }
        if ((i10 & 8) != 0) {
            jSONObject = c3518h9.f37296d;
        }
        return c3518h9.a(str, str2, enumC3551j9, jSONObject);
    }

    public /* synthetic */ C3518h9(String str, String str2, EnumC3551j9 enumC3551j9, JSONObject jSONObject, int i10, kotlin.jvm.internal.l lVar) {
        this(str, str2, (i10 & 4) != 0 ? EnumC3551j9.APP_ACTIVITY : enumC3551j9, (i10 & 8) != 0 ? null : jSONObject);
    }
}
