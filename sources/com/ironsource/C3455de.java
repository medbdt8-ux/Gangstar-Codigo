package com.ironsource;

import com.ironsource.Ee;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.ironsource.de, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
public class C3455de {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final C3607me f36964a;

    public C3455de(@NotNull C3607me sdkInitResponse) {
        Intrinsics.checkNotNullParameter(sdkInitResponse, "sdkInitResponse");
        this.f36964a = sdkInitResponse;
    }

    @NotNull
    public final J1 a() {
        return this.f36964a.a().b().c();
    }

    @NotNull
    public final C1 b() {
        return this.f36964a.a().b().b();
    }

    @NotNull
    public final N5 c() {
        return this.f36964a.b();
    }

    @NotNull
    public final Ee d() {
        return this.f36964a.c();
    }

    @NotNull
    public final Eb e() {
        return this.f36964a.a().b().e();
    }

    @NotNull
    public final Ee.a f() {
        Ee.a aVarI = this.f36964a.c().i();
        Intrinsics.checkNotNullExpressionValue(aVarI, "sdkInitResponse.fullResponse.origin");
        return aVarI;
    }

    @NotNull
    protected final C3607me g() {
        return this.f36964a;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C3455de(@NotNull C3455de sdkConfig) {
        this(sdkConfig.f36964a);
        Intrinsics.checkNotNullParameter(sdkConfig, "sdkConfig");
    }
}
