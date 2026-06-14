package com.vungle.ads.internal.util;

import java.util.concurrent.TimeUnit;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    @NotNull
    public static final C0764a Companion = new C0764a(null);
    private static final long OPERATION_TIMEOUT = TimeUnit.SECONDS.toMillis(4);

    /* JADX INFO: renamed from: com.vungle.ads.internal.util.a$a, reason: collision with other inner class name */
    public static final class C0764a {
        public /* synthetic */ C0764a(kotlin.jvm.internal.l lVar) {
            this();
        }

        private C0764a() {
        }
    }

    public final long getTimeout() {
        if (ThreadUtil.INSTANCE.isMainThread()) {
            return OPERATION_TIMEOUT;
        }
        return Long.MAX_VALUE;
    }
}
