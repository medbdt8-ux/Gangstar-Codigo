package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final t f51702a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final e f51703b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Long f51704c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f51705d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final List f51706e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final a f51707f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final List f51708g;

    public r(@Nullable t tVar, @Nullable e eVar, @Nullable Long l10, @NotNull List<s> mediaFiles, @NotNull List<u> trackingList, @Nullable a aVar, @NotNull List<n> icons) {
        Intrinsics.checkNotNullParameter(mediaFiles, "mediaFiles");
        Intrinsics.checkNotNullParameter(trackingList, "trackingList");
        Intrinsics.checkNotNullParameter(icons, "icons");
        this.f51702a = tVar;
        this.f51703b = eVar;
        this.f51704c = l10;
        this.f51705d = mediaFiles;
        this.f51706e = trackingList;
        this.f51707f = aVar;
        this.f51708g = icons;
    }

    @Nullable
    public final e a() {
        return this.f51703b;
    }

    @Nullable
    public final Long b() {
        return this.f51704c;
    }

    @NotNull
    public final List<n> c() {
        return this.f51708g;
    }

    @NotNull
    public final List<s> d() {
        return this.f51705d;
    }

    @Nullable
    public final t e() {
        return this.f51702a;
    }

    @NotNull
    public final List<u> f() {
        return this.f51706e;
    }

    @Nullable
    public final a g() {
        return this.f51707f;
    }
}
