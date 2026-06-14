package com.unity3d.services.core.di;

import kotlin.f;
import kotlin.jvm.internal.Intrinsics;
import oc.a;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class ServiceFactoryKt {
    @NotNull
    public static final <T> f factoryOf(@NotNull a initializer) {
        Intrinsics.checkNotNullParameter(initializer, "initializer");
        return new Factory(initializer);
    }
}
