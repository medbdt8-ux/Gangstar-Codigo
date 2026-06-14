package com.ironsource;

import com.ironsource.mediationsdk.logger.IronSourceError;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.ironsource.he, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
public final class C3523he extends IllegalArgumentException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final IronSourceError f37319a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f37320b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3523he(@NotNull IronSourceError error) {
        super(error.getErrorMessage());
        Intrinsics.checkNotNullParameter(error, "error");
        this.f37319a = error;
        this.f37320b = error.getErrorCode();
    }

    @NotNull
    public final IronSourceError a() {
        return this.f37319a;
    }

    public final int b() {
        return this.f37320b;
    }
}
