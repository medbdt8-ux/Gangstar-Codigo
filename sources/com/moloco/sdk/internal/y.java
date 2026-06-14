package com.moloco.sdk.internal;

import com.moloco.sdk.service_locator.a;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final kotlin.f f49567a = kotlin.g.lazy(new oc.a() { // from class: com.moloco.sdk.internal.n0
        @Override // oc.a
        public final Object invoke() {
            return y.a();
        }
    });

    public static final m0 a() {
        return new m0(a.i.f49618a.c());
    }

    @NotNull
    public static final w b() {
        return c();
    }

    public static final m0 c() {
        return (m0) f49567a.getValue();
    }
}
