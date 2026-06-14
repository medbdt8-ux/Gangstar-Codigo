package com.ironsource;

import com.ironsource.InterfaceC3670q7;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class P4 implements InterfaceC3670q7, InterfaceC3670q7.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final ConcurrentHashMap<String, M4> f35562a = new ConcurrentHashMap<>();

    @Override // com.ironsource.InterfaceC3670q7
    @NotNull
    public L3 a(@NotNull String identifier) {
        Intrinsics.checkNotNullParameter(identifier, "identifier");
        M4 m42 = this.f35562a.get(identifier);
        return (m42 == null || m42.a()) ? new L3(false, null, 2, null) : new L3(true, N3.Delivery);
    }

    @Override // com.ironsource.InterfaceC3670q7.a
    public void b(@NotNull String identifier) {
        Intrinsics.checkNotNullParameter(identifier, "identifier");
    }

    @Override // com.ironsource.InterfaceC3670q7.a
    @NotNull
    public Object a(@NotNull String identifier, @NotNull N3 cappingType, @NotNull InterfaceC3636o7 cappingConfig) {
        Intrinsics.checkNotNullParameter(identifier, "identifier");
        Intrinsics.checkNotNullParameter(cappingType, "cappingType");
        Intrinsics.checkNotNullParameter(cappingConfig, "cappingConfig");
        Object objA = cappingConfig.a();
        if (Result.m8237isSuccessimpl(objA)) {
            M4 m42 = (M4) objA;
            if (m42 != null) {
                this.f35562a.put(identifier, m42);
            }
            return Result.m8231constructorimpl(kotlin.m.f77947a);
        }
        Throwable thM8234exceptionOrNullimpl = Result.m8234exceptionOrNullimpl(objA);
        if (thM8234exceptionOrNullimpl != null) {
            return Result.m8231constructorimpl(ResultKt.createFailure(thM8234exceptionOrNullimpl));
        }
        return Result.m8231constructorimpl(kotlin.m.f77947a);
    }
}
