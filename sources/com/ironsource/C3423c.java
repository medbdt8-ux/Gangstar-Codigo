package com.ironsource;

import com.ironsource.sdk.utils.IronSourceStorageUtils;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
public final class C3423c implements InterfaceC3514h5<JSONObject> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final Y5 f36829a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final String f36830b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    private final InterfaceC3822z7 f36831c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    private final oc.l f36832d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    private C3823z8 f36833e;

    public C3423c(@NotNull Y5 fileUrl, @NotNull String destinationPath, @NotNull InterfaceC3822z7 downloadManager, @NotNull oc.l onFinish) {
        Intrinsics.checkNotNullParameter(fileUrl, "fileUrl");
        Intrinsics.checkNotNullParameter(destinationPath, "destinationPath");
        Intrinsics.checkNotNullParameter(downloadManager, "downloadManager");
        Intrinsics.checkNotNullParameter(onFinish, "onFinish");
        this.f36829a = fileUrl;
        this.f36830b = destinationPath;
        this.f36831c = downloadManager;
        this.f36832d = onFinish;
        this.f36833e = new C3823z8(c(), C3411b4.f36507h);
    }

    @Override // com.ironsource.Lc
    public void a(@NotNull C3823z8 file) {
        Intrinsics.checkNotNullParameter(file, "file");
        if (Intrinsics.areEqual(file.getName(), C3411b4.f36507h)) {
            try {
                i().invoke(Result.m8230boximpl(Result.m8231constructorimpl(c(file))));
            } catch (Exception e10) {
                C3633o4.d().a(e10);
                oc.l lVarI = i();
                Result.a aVar = Result.f77513a;
                lVarI.invoke(Result.m8230boximpl(Result.m8231constructorimpl(ResultKt.createFailure(e10))));
            }
        }
    }

    @Override // com.ironsource.InterfaceC3514h5
    public void b(@NotNull C3823z8 c3823z8) {
        Intrinsics.checkNotNullParameter(c3823z8, "<set-?>");
        this.f36833e = c3823z8;
    }

    @Override // com.ironsource.InterfaceC3514h5
    @NotNull
    public String c() {
        return this.f36830b;
    }

    @Override // com.ironsource.InterfaceC3514h5
    @NotNull
    public Y5 d() {
        return this.f36829a;
    }

    @Override // com.ironsource.InterfaceC3514h5
    @NotNull
    public oc.l i() {
        return this.f36832d;
    }

    @Override // com.ironsource.InterfaceC3514h5
    @NotNull
    public C3823z8 k() {
        return this.f36833e;
    }

    @Override // com.ironsource.InterfaceC3514h5
    @NotNull
    public InterfaceC3822z7 l() {
        return this.f36831c;
    }

    private final JSONObject c(C3823z8 c3823z8) {
        return new JSONObject(IronSourceStorageUtils.readFile(c3823z8));
    }

    @Override // com.ironsource.Lc
    public void a(@Nullable C3823z8 c3823z8, @NotNull C3687r8 error) {
        Intrinsics.checkNotNullParameter(error, "error");
        oc.l lVarI = i();
        Result.a aVar = Result.f77513a;
        lVarI.invoke(Result.m8230boximpl(Result.m8231constructorimpl(ResultKt.createFailure(new Exception("Unable to download abTestMap.json: " + error.b())))));
    }
}
