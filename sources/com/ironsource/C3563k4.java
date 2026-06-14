package com.ironsource;

import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.ironsource.k4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
public final class C3563k4 implements InterfaceC3514h5<C3823z8> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final Y5 f37479a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final String f37480b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    private final InterfaceC3822z7 f37481c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    private final oc.l f37482d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    private C3823z8 f37483e;

    public C3563k4(@NotNull Y5 fileUrl, @NotNull String destinationPath, @NotNull InterfaceC3822z7 downloadManager, @NotNull oc.l onFinish) {
        Intrinsics.checkNotNullParameter(fileUrl, "fileUrl");
        Intrinsics.checkNotNullParameter(destinationPath, "destinationPath");
        Intrinsics.checkNotNullParameter(downloadManager, "downloadManager");
        Intrinsics.checkNotNullParameter(onFinish, "onFinish");
        this.f37479a = fileUrl;
        this.f37480b = destinationPath;
        this.f37481c = downloadManager;
        this.f37482d = onFinish;
        this.f37483e = new C3823z8(c());
    }

    @Override // com.ironsource.Lc
    public void a(@NotNull C3823z8 file) {
        Intrinsics.checkNotNullParameter(file, "file");
        i().invoke(Result.m8230boximpl(Result.m8231constructorimpl(file)));
    }

    @Override // com.ironsource.InterfaceC3514h5
    public void b(@NotNull C3823z8 c3823z8) {
        Intrinsics.checkNotNullParameter(c3823z8, "<set-?>");
        this.f37483e = c3823z8;
    }

    @Override // com.ironsource.InterfaceC3514h5
    @NotNull
    public String c() {
        return this.f37480b;
    }

    @Override // com.ironsource.InterfaceC3514h5
    @NotNull
    public Y5 d() {
        return this.f37479a;
    }

    @Override // com.ironsource.InterfaceC3514h5
    @NotNull
    public oc.l i() {
        return this.f37482d;
    }

    @Override // com.ironsource.InterfaceC3514h5
    @NotNull
    public C3823z8 k() {
        return this.f37483e;
    }

    @Override // com.ironsource.InterfaceC3514h5
    @NotNull
    public InterfaceC3822z7 l() {
        return this.f37481c;
    }

    @Override // com.ironsource.Lc
    public void a(@Nullable C3823z8 c3823z8, @NotNull C3687r8 error) {
        Intrinsics.checkNotNullParameter(error, "error");
        oc.l lVarI = i();
        Result.a aVar = Result.f77513a;
        lVarI.invoke(Result.m8230boximpl(Result.m8231constructorimpl(ResultKt.createFailure(new Exception("Unable to download mobileController.html: " + error.b())))));
    }
}
