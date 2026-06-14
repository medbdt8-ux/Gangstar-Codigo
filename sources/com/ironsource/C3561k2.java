package com.ironsource;

import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.k2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
public final class C3561k2 implements InterfaceC3578l2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final String f37474a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final InterfaceC3692rd f37475b;

    public C3561k2(@NotNull String encryptedAuctionResponse, @NotNull InterfaceC3692rd providerName) {
        Intrinsics.checkNotNullParameter(encryptedAuctionResponse, "encryptedAuctionResponse");
        Intrinsics.checkNotNullParameter(providerName, "providerName");
        this.f37474a = encryptedAuctionResponse;
        this.f37475b = providerName;
    }

    @Override // com.ironsource.InterfaceC3578l2
    @NotNull
    public Object a() {
        Object objM8231constructorimpl;
        String strC = C3598m5.b().c();
        Intrinsics.checkNotNullExpressionValue(strC, "getInstance().mediationKey");
        C3673qa c3673qa = new C3673qa(new G4(this.f37474a, strC));
        try {
            Result.a aVar = Result.f77513a;
            objM8231constructorimpl = Result.m8231constructorimpl(c3673qa.a());
        } catch (Throwable th) {
            Result.a aVar2 = Result.f77513a;
            objM8231constructorimpl = Result.m8231constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM8234exceptionOrNullimpl = Result.m8234exceptionOrNullimpl(objM8231constructorimpl);
        if (thM8234exceptionOrNullimpl == null) {
            return C3528i2.f37375h.a((JSONObject) objM8231constructorimpl, this.f37475b.value());
        }
        C3633o4.d().a(thM8234exceptionOrNullimpl);
        return thM8234exceptionOrNullimpl instanceof IllegalArgumentException ? Result.m8231constructorimpl(ResultKt.createFailure(new C3432c8(C3769w5.f39730a.d()))) : Result.m8231constructorimpl(ResultKt.createFailure(new C3432c8(C3769w5.f39730a.h())));
    }
}
