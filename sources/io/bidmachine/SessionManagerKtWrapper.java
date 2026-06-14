package io.bidmachine;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class SessionManagerKtWrapper {

    @NotNull
    private final SessionManager sessionManager;

    public SessionManagerKtWrapper(@NotNull SessionManager sessionManager) {
        Intrinsics.checkNotNullParameter(sessionManager, "sessionManager");
        this.sessionManager = sessionManager;
    }

    public final /* synthetic */ long getSessionDurationMs() {
        return this.sessionManager.getSessionDurationMs();
    }

    public final /* synthetic */ long getSessionStartTime() {
        return this.sessionManager.getSessionStartTime();
    }
}
