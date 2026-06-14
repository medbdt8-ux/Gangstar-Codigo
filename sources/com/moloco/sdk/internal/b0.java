package com.moloco.sdk.internal;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f47893a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f47894b;

    public b0(@NotNull String description, int i10) {
        Intrinsics.checkNotNullParameter(description, "description");
        this.f47893a = description;
        this.f47894b = i10;
    }

    @NotNull
    public final String a() {
        return this.f47893a;
    }

    public final int b() {
        return this.f47894b;
    }
}
