package com.ironsource;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.ironsource.bf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
public final class C3422bf {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final String f36803a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final String f36804b;

    public C3422bf(@NotNull String identifier, @NotNull String baseConst) {
        Intrinsics.checkNotNullParameter(identifier, "identifier");
        Intrinsics.checkNotNullParameter(baseConst, "baseConst");
        this.f36803a = identifier;
        this.f36804b = baseConst;
    }

    @NotNull
    public final String a() {
        return this.f36803a + "_" + this.f36804b;
    }
}
