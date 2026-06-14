package io.didomi.sdk;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class n8 {
    public static final void a(@NotNull m8 m8Var, @NotNull al userChoicesInfoProvider) {
        Intrinsics.checkNotNullParameter(m8Var, "<this>");
        Intrinsics.checkNotNullParameter(userChoicesInfoProvider, "userChoicesInfoProvider");
        userChoicesInfoProvider.g(kotlin.collections.b0.toMutableSet(m8Var.d()));
        userChoicesInfoProvider.c(kotlin.collections.b0.toMutableSet(m8Var.b()));
        userChoicesInfoProvider.i(kotlin.collections.b0.toMutableSet(m8Var.c()));
        userChoicesInfoProvider.e(kotlin.collections.b0.toMutableSet(m8Var.a()));
    }
}
