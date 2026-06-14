package coil.request;

import kotlinx.coroutines.Deferred;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public interface a {
    void dispose();

    @NotNull
    Deferred getJob();

    boolean isDisposed();
}
