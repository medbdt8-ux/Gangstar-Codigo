package com.ironsource;

import kotlin.Result;
import kotlin.ResultKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class F3 implements InterfaceC3653p7 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    private final Boolean f34872a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    private final Integer f34873b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    private final M3 f34874c;

    public F3(@Nullable Boolean bool, @Nullable Integer num, @Nullable M3 m32) {
        this.f34872a = bool;
        this.f34873b = num;
        this.f34874c = m32;
    }

    @Override // com.ironsource.InterfaceC3653p7
    @NotNull
    public Object a() {
        Boolean bool = this.f34872a;
        if (bool == null) {
            Result.a aVar = Result.f77513a;
            return Result.m8231constructorimpl(ResultKt.createFailure(new Exception("enabled flag is not provided or invalid")));
        }
        if (!bool.booleanValue()) {
            Result.a aVar2 = Result.f77513a;
            return Result.m8231constructorimpl(Boolean.FALSE);
        }
        Integer num = this.f34873b;
        if (num == null || num.intValue() <= 0) {
            Result.a aVar3 = Result.f77513a;
            return Result.m8231constructorimpl(ResultKt.createFailure(new Exception("limit flag is not provided or invalid")));
        }
        if (this.f34874c == null) {
            Result.a aVar4 = Result.f77513a;
            return Result.m8231constructorimpl(ResultKt.createFailure(new Exception("unit flag is not provided or invalid")));
        }
        Result.a aVar5 = Result.f77513a;
        return Result.m8231constructorimpl(Boolean.TRUE);
    }
}
