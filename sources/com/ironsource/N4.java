package com.ironsource;

import kotlin.Result;
import kotlin.ResultKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class N4 implements InterfaceC3653p7 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    private final Boolean f35377a;

    public N4(@Nullable Boolean bool) {
        this.f35377a = bool;
    }

    @Override // com.ironsource.InterfaceC3653p7
    @NotNull
    public Object a() {
        Boolean bool = this.f35377a;
        if (bool != null) {
            return Result.m8231constructorimpl(bool);
        }
        Result.a aVar = Result.f77513a;
        return Result.m8231constructorimpl(ResultKt.createFailure(new Exception("enabled flag is not provided or invalid")));
    }
}
