package com.moloco.sdk.internal.ortb;

import com.moloco.sdk.internal.q;
import kotlin.f;
import kotlin.g;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f f48213a = g.lazy(new oc.a() { // from class: com.moloco.sdk.internal.ortb.e
        @Override // oc.a
        public final Object invoke() {
            return c.b();
        }
    });

    @NotNull
    public static final a a() {
        return c();
    }

    public static final b b() {
        return new b(q.b());
    }

    public static final a c() {
        return (a) f48213a.getValue();
    }
}
