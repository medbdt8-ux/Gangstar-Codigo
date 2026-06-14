package app.cash.zipline.internal.bridge;

import app.cash.zipline.ZiplineService;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public interface SuspendCallback extends ZiplineService {

    public static final class DefaultImpls {
        public static <T> void close(@NotNull SuspendCallback suspendCallback) {
            ZiplineService.DefaultImpls.close(suspendCallback);
        }
    }

    @Override // app.cash.zipline.ZiplineService, java.lang.AutoCloseable
    /* synthetic */ void close();

    void failure(@NotNull Throwable th);

    void success(Object obj);
}
