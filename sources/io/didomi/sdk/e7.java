package io.didomi.sdk;

import io.didomi.sdk.events.IntegrationErrorEvent;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public interface e7 {

    public static final class a {
        public static /* synthetic */ void a(e7 e7Var, String str, Throwable th, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onError");
            }
            if ((i10 & 2) != 0) {
                th = null;
            }
            e7Var.a(str, th);
        }

        public static void a(@NotNull e7 e7Var, @NotNull String message, @Nullable Throwable th) {
            Intrinsics.checkNotNullParameter(message, "message");
            Log.w(e7Var.b() + ": " + message, th);
            e7Var.a().c(new IntegrationErrorEvent(e7Var.b(), message));
        }
    }

    @NotNull
    d7 a();

    void a(@NotNull ua uaVar, boolean z10);

    void a(@NotNull String str, @Nullable Throwable th);

    void a(boolean z10);

    @NotNull
    String b();

    boolean isEnabled();
}
