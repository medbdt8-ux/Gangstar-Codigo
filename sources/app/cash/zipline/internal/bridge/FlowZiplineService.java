package app.cash.zipline.internal.bridge;

import app.cash.zipline.ZiplineService;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public interface FlowZiplineService extends ZiplineService {

    public static final class DefaultImpls {
        public static <T> void close(@NotNull FlowZiplineService flowZiplineService) {
            ZiplineService.DefaultImpls.close(flowZiplineService);
        }
    }

    @Override // app.cash.zipline.ZiplineService, java.lang.AutoCloseable
    /* synthetic */ void close();

    @Nullable
    Object collect(@NotNull FlowZiplineCollector flowZiplineCollector, @NotNull jc.c<? super kotlin.m> cVar);
}
