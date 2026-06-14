package com.ironsource;

import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.ironsource.ue, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
public final class C3744ue {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    private static Boolean f39590b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final C3744ue f39589a = new C3744ue();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    private static EnumC3727te f39591c = EnumC3727te.NOT_INIT;

    private C3744ue() {
    }

    @NotNull
    public final synchronized EnumC3727te a() {
        return f39591c;
    }

    @NotNull
    public final EnumC3727te b() {
        Boolean bool = f39590b;
        if (bool == null ? true : Intrinsics.areEqual(bool, Boolean.FALSE)) {
            return EnumC3727te.NOT_INIT;
        }
        if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
            return f39591c;
        }
        throw new NoWhenBranchMatchedException();
    }

    public final synchronized void a(@NotNull EnumC3727te enumC3727te) {
        Intrinsics.checkNotNullParameter(enumC3727te, "<set-?>");
        f39591c = enumC3727te;
    }

    public final void a(boolean z10) {
        f39590b = Boolean.valueOf(z10);
    }
}
