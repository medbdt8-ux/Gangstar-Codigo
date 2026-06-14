package com.ironsource;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class Bb implements S5<Ab> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final String f34458a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final InterfaceC3692rd f34459b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    private final InterfaceC3442d1 f34460c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f34461d;

    public Bb(@NotNull String adm, @NotNull InterfaceC3692rd providerName, @NotNull InterfaceC3442d1 adapterConfigs, boolean z10) {
        Intrinsics.checkNotNullParameter(adm, "adm");
        Intrinsics.checkNotNullParameter(providerName, "providerName");
        Intrinsics.checkNotNullParameter(adapterConfigs, "adapterConfigs");
        this.f34458a = adm;
        this.f34459b = providerName;
        this.f34460c = adapterConfigs;
        this.f34461d = z10;
    }

    @Override // com.ironsource.S5
    @Nullable
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Ab a() throws Exception {
        InterfaceC3568k9 interfaceC3568k9A = this.f34460c.a(this.f34459b);
        new S(this.f34458a, interfaceC3568k9A, this.f34461d).a();
        if (interfaceC3568k9A != null) {
            return new Ab(interfaceC3568k9A.f(), interfaceC3568k9A.e(), interfaceC3568k9A.b(), interfaceC3568k9A.d(), false, 16, null);
        }
        return null;
    }
}
