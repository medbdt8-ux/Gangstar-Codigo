package com.ironsource;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.ironsource.i4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
public final class C3530i4 implements InterfaceC3754v7 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final String f37392a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final String f37393b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f37394c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    private final Zc f37395d;

    public C3530i4() {
        this(null, null, false, null, 15, null);
    }

    @Override // com.ironsource.InterfaceC3754v7
    @NotNull
    public String a() {
        return this.f37392a;
    }

    @Override // com.ironsource.InterfaceC3754v7
    public boolean b() {
        return this.f37394c;
    }

    @Override // com.ironsource.InterfaceC3754v7
    @NotNull
    public Zc c() {
        return this.f37395d;
    }

    @Override // com.ironsource.InterfaceC3754v7
    @NotNull
    public String d() {
        return this.f37393b;
    }

    public C3530i4(@NotNull String controllerUrl, @NotNull String cacheFolder, boolean z10, @NotNull Zc rootFolder) {
        Intrinsics.checkNotNullParameter(controllerUrl, "controllerUrl");
        Intrinsics.checkNotNullParameter(cacheFolder, "cacheFolder");
        Intrinsics.checkNotNullParameter(rootFolder, "rootFolder");
        this.f37392a = controllerUrl;
        this.f37393b = cacheFolder;
        this.f37394c = z10;
        this.f37395d = rootFolder;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C3530i4(String str, String str2, boolean z10, Zc zc2, int i10, kotlin.jvm.internal.l lVar) {
        str = (i10 & 1) != 0 ? "" : str;
        this(str, (i10 & 2) != 0 ? "" : str2, (i10 & 4) != 0 ? false : z10, (i10 & 8) != 0 ? new Zc(str) : zc2);
    }
}
