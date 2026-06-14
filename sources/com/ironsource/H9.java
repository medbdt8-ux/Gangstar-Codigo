package com.ironsource;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class H9 implements InterfaceC3568k9 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final C3408b1 f35059a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final E9 f35060b;

    public H9(@NotNull C3408b1 adapterConfig, @NotNull E9 adFormatConfigurations) {
        Intrinsics.checkNotNullParameter(adapterConfig, "adapterConfig");
        Intrinsics.checkNotNullParameter(adFormatConfigurations, "adFormatConfigurations");
        this.f35059a = adapterConfig;
        this.f35060b = adFormatConfigurations;
    }

    @Override // com.ironsource.InterfaceC3425c1
    public boolean a() {
        return true;
    }

    @Override // com.ironsource.InterfaceC3712t
    public long b() {
        return this.f35060b.e();
    }

    @Override // com.ironsource.InterfaceC3425c1
    @NotNull
    public String c() {
        String strF = this.f35059a.f();
        Intrinsics.checkNotNullExpressionValue(strF, "adapterConfig.providerName");
        return strF;
    }

    @Override // com.ironsource.InterfaceC3425c1
    public boolean d() {
        return !this.f35059a.j();
    }

    @Override // com.ironsource.InterfaceC3425c1
    @NotNull
    public String e() {
        String strA = this.f35059a.a();
        Intrinsics.checkNotNullExpressionValue(strA, "adapterConfig.adSourceNameForEvents");
        return strA;
    }

    @Override // com.ironsource.InterfaceC3425c1
    @NotNull
    public EnumC3602m9 f() {
        return EnumC3602m9.f37756b.a(this.f35059a.d());
    }
}
