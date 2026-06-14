package com.moloco.sdk.internal;

import com.moloco.sdk.service_locator.a;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final kotlin.f f48005a = kotlin.g.lazy(new oc.a() { // from class: com.moloco.sdk.internal.a0
        @Override // oc.a
        public final Object invoke() {
            return h.b();
        }
    });

    @NotNull
    public static final v a() {
        return c();
    }

    public static final x b() {
        return new x(a.i.f49618a.c());
    }

    public static final x c() {
        return (x) f48005a.getValue();
    }
}
