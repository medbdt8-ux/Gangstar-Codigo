package app.cash.zipline.internal.bridge;

import java.util.concurrent.CancellationException;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class ThrowablesKt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final CancellationException f4786a = new CancellationException("canceled");

    @NotNull
    public static final CancellationException getTheOnlyCancellationException() {
        return f4786a;
    }
}
