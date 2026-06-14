package com.ironsource;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class Ed implements InterfaceC3568k9 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final C3408b1 f34746a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final Rd f34747b;

    public Ed(@NotNull C3408b1 adapterConfig, @NotNull Rd adFormatConfigurations) {
        Intrinsics.checkNotNullParameter(adapterConfig, "adapterConfig");
        Intrinsics.checkNotNullParameter(adFormatConfigurations, "adFormatConfigurations");
        this.f34746a = adapterConfig;
        this.f34747b = adFormatConfigurations;
    }

    @Override // com.ironsource.InterfaceC3425c1
    public boolean a() {
        return true;
    }

    @Override // com.ironsource.InterfaceC3712t
    public long b() {
        return this.f34747b.i();
    }

    @Override // com.ironsource.InterfaceC3425c1
    @NotNull
    public String c() {
        String strF = this.f34746a.f();
        Intrinsics.checkNotNullExpressionValue(strF, "adapterConfig.providerName");
        return strF;
    }

    @Override // com.ironsource.InterfaceC3425c1
    public boolean d() {
        return !this.f34746a.j();
    }

    @Override // com.ironsource.InterfaceC3425c1
    @NotNull
    public String e() {
        String strA = this.f34746a.a();
        Intrinsics.checkNotNullExpressionValue(strA, "adapterConfig.adSourceNameForEvents");
        return strA;
    }

    @Override // com.ironsource.InterfaceC3425c1
    @NotNull
    public EnumC3602m9 f() {
        return EnumC3602m9.f37756b.a(this.f34746a.d());
    }
}
