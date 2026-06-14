package com.unity3d.ads.injection;

import kotlin.f;
import kotlin.jvm.internal.Intrinsics;
import oc.a;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class Factory<T> implements f {

    @NotNull
    private final a initializer;

    public Factory(@NotNull a initializer) {
        Intrinsics.checkNotNullParameter(initializer, "initializer");
        this.initializer = initializer;
    }

    @Override // kotlin.f
    public T getValue() {
        return (T) this.initializer.invoke();
    }

    @Override // kotlin.f
    public boolean isInitialized() {
        return false;
    }
}
