package com.ironsource;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class Y8 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final String f36162a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final String f36163b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    private V f36164c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f36165d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    private String f36166e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    private String f36167f;

    public Y8(@NotNull String appKey, @NotNull String userId) {
        Intrinsics.checkNotNullParameter(appKey, "appKey");
        Intrinsics.checkNotNullParameter(userId, "userId");
        this.f36162a = appKey;
        this.f36163b = userId;
    }

    @NotNull
    public final String a() {
        return this.f36162a;
    }

    @NotNull
    public final String b() {
        return this.f36163b;
    }

    public final boolean c() {
        return this.f36165d;
    }

    @NotNull
    public final String d() {
        return this.f36162a;
    }

    @Nullable
    public final V e() {
        return this.f36164c;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Y8)) {
            return false;
        }
        Y8 y82 = (Y8) obj;
        return Intrinsics.areEqual(this.f36162a, y82.f36162a) && Intrinsics.areEqual(this.f36163b, y82.f36163b);
    }

    @Nullable
    public final String f() {
        return this.f36167f;
    }

    @Nullable
    public final String g() {
        return this.f36166e;
    }

    @NotNull
    public final String h() {
        return this.f36163b;
    }

    public int hashCode() {
        return (this.f36162a.hashCode() * 31) + this.f36163b.hashCode();
    }

    @NotNull
    public String toString() {
        return "InitConfig(appKey=" + this.f36162a + ", userId=" + this.f36163b + ")";
    }

    @NotNull
    public final Y8 a(@NotNull String appKey, @NotNull String userId) {
        Intrinsics.checkNotNullParameter(appKey, "appKey");
        Intrinsics.checkNotNullParameter(userId, "userId");
        return new Y8(appKey, userId);
    }

    public final void b(@Nullable String str) {
        this.f36166e = str;
    }

    public static /* synthetic */ Y8 a(Y8 y82, String str, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = y82.f36162a;
        }
        if ((i10 & 2) != 0) {
            str2 = y82.f36163b;
        }
        return y82.a(str, str2);
    }

    public final void a(@Nullable V v10) {
        this.f36164c = v10;
    }

    public final void a(boolean z10) {
        this.f36165d = z10;
    }

    public final void a(@Nullable String str) {
        this.f36167f = str;
    }

    public final <T> T a(@NotNull Hb<Y8, T> mapper) {
        Intrinsics.checkNotNullParameter(mapper, "mapper");
        return mapper.a(this);
    }
}
