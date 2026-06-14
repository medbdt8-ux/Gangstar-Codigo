package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f51709a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f51710b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f51711c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f51712d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Integer f51713e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Integer f51714f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f51715g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Integer f51716h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Integer f51717i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Integer f51718j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Boolean f51719k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f51720l;

    public s(@NotNull String mediaFileUrl, @Nullable String str, boolean z10, @NotNull String type, @Nullable Integer num, @Nullable Integer num2, @Nullable String str2, @Nullable Integer num3, @Nullable Integer num4, @Nullable Integer num5, @Nullable Boolean bool, @Nullable String str3) {
        Intrinsics.checkNotNullParameter(mediaFileUrl, "mediaFileUrl");
        Intrinsics.checkNotNullParameter(type, "type");
        this.f51709a = mediaFileUrl;
        this.f51710b = str;
        this.f51711c = z10;
        this.f51712d = type;
        this.f51713e = num;
        this.f51714f = num2;
        this.f51715g = str2;
        this.f51716h = num3;
        this.f51717i = num4;
        this.f51718j = num5;
        this.f51719k = bool;
        this.f51720l = str3;
    }

    @Nullable
    public final String a() {
        return this.f51720l;
    }

    @Nullable
    public final Integer b() {
        return this.f51716h;
    }

    @Nullable
    public final String c() {
        return this.f51715g;
    }

    @Nullable
    public final Integer d() {
        return this.f51714f;
    }

    @Nullable
    public final String e() {
        return this.f51710b;
    }

    @Nullable
    public final Integer f() {
        return this.f51718j;
    }

    @NotNull
    public final String g() {
        return this.f51709a;
    }

    @Nullable
    public final Integer h() {
        return this.f51717i;
    }

    @NotNull
    public final String i() {
        return this.f51712d;
    }

    @Nullable
    public final Integer j() {
        return this.f51713e;
    }

    public final boolean k() {
        return this.f51711c;
    }

    @Nullable
    public final Boolean l() {
        return this.f51719k;
    }
}
