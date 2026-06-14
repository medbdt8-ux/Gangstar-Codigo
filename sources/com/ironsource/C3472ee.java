package com.ironsource;

import com.ironsource.I8;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.ironsource.ee, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
public final class C3472ee implements I8, I8.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    private C3455de f37055a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f37056b;

    @Override // com.ironsource.I8
    @Nullable
    public Xa a() {
        C3455de c3455de = this.f37055a;
        if (c3455de != null) {
            return new Xa(c3455de);
        }
        return null;
    }

    @Override // com.ironsource.I8
    @Nullable
    public N9 b() {
        C3455de c3455de = this.f37055a;
        if (c3455de != null) {
            return new N9(c3455de);
        }
        return null;
    }

    @Override // com.ironsource.I8
    public boolean c() {
        return this.f37056b;
    }

    @Override // com.ironsource.I8.a
    public void d() {
        this.f37056b = true;
    }

    @Override // com.ironsource.I8.a
    public void a(@NotNull C3455de sdkConfig) {
        Intrinsics.checkNotNullParameter(sdkConfig, "sdkConfig");
        this.f37055a = sdkConfig;
    }
}
