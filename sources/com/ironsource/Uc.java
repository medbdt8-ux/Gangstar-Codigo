package com.ironsource;

import com.ironsource.InterfaceC3670q7;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class Uc implements InterfaceC3670q7, InterfaceC3670q7.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final InterfaceC3667q4 f35859a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final J7 f35860b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    private final Map<String, Tc> f35861c;

    public Uc(@NotNull InterfaceC3667q4 currentTimeProvider, @NotNull J7 repository) {
        Intrinsics.checkNotNullParameter(currentTimeProvider, "currentTimeProvider");
        Intrinsics.checkNotNullParameter(repository, "repository");
        this.f35859a = currentTimeProvider;
        this.f35860b = repository;
        this.f35861c = new LinkedHashMap();
    }

    @NotNull
    public final Map<String, Tc> a() {
        return this.f35861c;
    }

    @Override // com.ironsource.InterfaceC3670q7.a
    public void b(@NotNull String identifier) {
        Intrinsics.checkNotNullParameter(identifier, "identifier");
        if (this.f35861c.get(identifier) == null) {
            return;
        }
        this.f35860b.a(this.f35859a.a(), identifier);
    }

    private final boolean a(Tc tc2, String str) {
        Long lA = this.f35860b.a(str);
        return lA != null && this.f35859a.a() - lA.longValue() < tc2.a();
    }

    @Override // com.ironsource.InterfaceC3670q7
    @NotNull
    public L3 a(@NotNull String identifier) {
        Intrinsics.checkNotNullParameter(identifier, "identifier");
        Tc tc2 = this.f35861c.get(identifier);
        if (tc2 == null) {
            return new L3(false, null, 2, null);
        }
        if (a(tc2, identifier)) {
            return new L3(true, N3.Pacing);
        }
        return new L3(false, null, 2, null);
    }

    @Override // com.ironsource.InterfaceC3670q7.a
    @NotNull
    public Object a(@NotNull String identifier, @NotNull N3 cappingType, @NotNull InterfaceC3636o7 cappingConfig) {
        Intrinsics.checkNotNullParameter(identifier, "identifier");
        Intrinsics.checkNotNullParameter(cappingType, "cappingType");
        Intrinsics.checkNotNullParameter(cappingConfig, "cappingConfig");
        Object objB = cappingConfig.b();
        if (Result.m8237isSuccessimpl(objB)) {
            Tc tc2 = (Tc) objB;
            if (tc2 != null) {
                this.f35861c.put(identifier, tc2);
            }
            return Result.m8231constructorimpl(kotlin.m.f77947a);
        }
        Throwable thM8234exceptionOrNullimpl = Result.m8234exceptionOrNullimpl(objB);
        if (thM8234exceptionOrNullimpl != null) {
            return Result.m8231constructorimpl(ResultKt.createFailure(thM8234exceptionOrNullimpl));
        }
        return Result.m8231constructorimpl(kotlin.m.f77947a);
    }
}
