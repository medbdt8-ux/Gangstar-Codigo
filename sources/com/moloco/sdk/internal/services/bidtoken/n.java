package com.moloco.sdk.internal.services.bidtoken;

import com.moloco.sdk.internal.MolocoLogger;
import oc.a;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final kotlin.f f49137a = kotlin.g.lazy(new a() { // from class: com.moloco.sdk.internal.services.bidtoken.q
        @Override // oc.a
        public final Object invoke() {
            return n.b();
        }
    });

    @NotNull
    public static final p a() {
        return c();
    }

    public static final m b() {
        MolocoLogger.info$default(MolocoLogger.INSTANCE, "BidTokenService", "Creating BidTokenService instance", null, false, 12, null);
        return new m(b0.f49078a.a(), u.f49247a.a());
    }

    public static final m c() {
        return (m) f49137a.getValue();
    }
}
