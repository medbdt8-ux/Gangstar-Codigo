package com.ironsource;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.ironsource.t3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
public abstract class AbstractC3716t3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f39505a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final String f39506b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f39507c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    private final C3471ed f39508d;

    public AbstractC3716t3(int i10, @NotNull String placementName, boolean z10, @Nullable C3471ed c3471ed) {
        Intrinsics.checkNotNullParameter(placementName, "placementName");
        this.f39505a = i10;
        this.f39506b = placementName;
        this.f39507c = z10;
        this.f39508d = c3471ed;
    }

    @Nullable
    public final C3471ed a() {
        return this.f39508d;
    }

    public final int b() {
        return this.f39505a;
    }

    @NotNull
    public final String c() {
        return this.f39506b;
    }

    public final boolean d() {
        return this.f39507c;
    }

    @NotNull
    public String toString() {
        return "placement name: " + this.f39506b;
    }

    public final boolean a(int i10) {
        return this.f39505a == i10;
    }

    public /* synthetic */ AbstractC3716t3(int i10, String str, boolean z10, C3471ed c3471ed, int i11, kotlin.jvm.internal.l lVar) {
        this((i11 & 1) != 0 ? 0 : i10, str, (i11 & 4) != 0 ? false : z10, (i11 & 8) != 0 ? null : c3471ed);
    }
}
